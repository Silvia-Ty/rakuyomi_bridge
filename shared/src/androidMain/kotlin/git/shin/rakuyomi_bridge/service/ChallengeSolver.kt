package git.shin.rakuyomi_bridge.service

import android.annotation.SuppressLint
import android.app.Notification
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.net.Uri
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import android.view.Gravity
import android.view.ViewGroup
import android.view.WindowManager
import android.webkit.CookieManager
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import git.shin.rakuyomi_bridge.RakuyomiServer

/**
 * Passes Cloudflare browser checks for rakuyomi: opens the checked page at
 * once in a visible window over other apps (KOReader), so the user can
 * click when the check asks for it. The window closes by itself as soon as
 * a page that is not a check page has loaded; then the
 * cookies and the User-Agent of the WebView go back to rakuyomi, which
 * sends the request again with them.
 *
 * Showing the window needs the "Display over other apps" permission (an
 * activity cannot be started from the background on current Android).
 */
class ChallengeSolver(
  private val context: Context,
  private val notificationIconRes: Int,
) {
  private val main = Handler(Looper.getMainLooper())

  /** Closes the open window of each check by its id; used on the main thread only. */
  private val windows = HashMap<Long, () -> Unit>()

  fun start() {
    RakuyomiServer.setChallengeHandler(object : RakuyomiServer.ChallengeHandler {
      override fun open(id: Long, url: String) {
        main.post { this@ChallengeSolver.open(id, url) }
      }

      override fun close(id: Long) {
        main.post { windows[id]?.invoke() }
      }
    })
  }

  fun stop() {
    RakuyomiServer.setChallengeHandler(null)
  }

  private fun string(name: String, fallback: String, vararg args: Any): String {
    val resId = context.resources.getIdentifier(name, "string", context.packageName)
    return if (resId != 0) context.getString(resId, *args) else String.format(fallback, *args)
  }

  private fun canShowWindow(): Boolean =
    Build.VERSION.SDK_INT < Build.VERSION_CODES.M || Settings.canDrawOverlays(context)

  @SuppressLint("SetJavaScriptEnabled")
  private fun open(id: Long, url: String) {
    if (!canShowWindow()) {
      notifyPermissionMissing()
      RakuyomiServer.nativeSendChallengeResult(
        id, null, null,
        "the Bridge may not show its window over other apps; allow \"Display over other apps\" for the Bridge in the Android settings"
      )
      return
    }

    val windowManager = context.getSystemService(Context.WINDOW_SERVICE) as WindowManager
    val cookieManager = CookieManager.getInstance()
    val host = Uri.parse(url).host ?: url

    val webView = WebView(context)
    webView.settings.javaScriptEnabled = true
    webView.settings.domStorageEnabled = true
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
      cookieManager.setAcceptThirdPartyCookies(webView, true)
    }
    // Set once the first page (the checked page or the page behind it) has
    // finished loading, so the blank WebView before `loadUrl` never counts.
    var pageLoaded = false
    webView.webViewClient = object : WebViewClient() {
      override fun onPageFinished(view: WebView?, url: String?) {
        if (url != null && url != "about:blank") pageLoaded = true
      }
    }
    webView.webChromeClient = WebChromeClient()

    val padding = (12 * context.resources.displayMetrics.density).toInt()
    val title = TextView(context).apply {
      text = string("challenge_window_text", "Cloudflare check for %1\$s. If it asks for a click, click it; this window closes by itself.", host)
      setTextColor(Color.BLACK)
      layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
    }
    val cancel = Button(context).apply {
      text = string("challenge_window_cancel", "Cancel")
    }
    val bar = LinearLayout(context).apply {
      orientation = LinearLayout.HORIZONTAL
      gravity = Gravity.CENTER_VERTICAL
      setPadding(padding, padding, padding, padding)
      setBackgroundColor(Color.WHITE)
      addView(title)
      addView(cancel)
    }
    val root = LinearLayout(context).apply {
      orientation = LinearLayout.VERTICAL
      setBackgroundColor(Color.WHITE)
      addView(bar)
      addView(
        webView,
        LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f)
      )
    }

    @Suppress("DEPRECATION")
    val type = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
      WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
    } else {
      WindowManager.LayoutParams.TYPE_PHONE
    }
    val params = WindowManager.LayoutParams(
      ViewGroup.LayoutParams.MATCH_PARENT,
      ViewGroup.LayoutParams.MATCH_PARENT,
      type,
      0,
      PixelFormat.OPAQUE
    )

    var finished = false
    lateinit var poll: Runnable
    lateinit var timeout: Runnable
    fun done(cookies: String?, userAgent: String?, error: String?) {
      if (finished) return
      finished = true
      windows.remove(id)
      main.removeCallbacks(poll)
      main.removeCallbacks(timeout)
      if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
        cookieManager.flush()
      }
      runCatching { windowManager.removeView(root) }
      webView.destroy()
      RakuyomiServer.nativeSendChallengeResult(id, cookies, userAgent, error)
    }
    fun passed() = done(cookieManager.getCookie(url), webView.settings.userAgentString, null)

    timeout = Runnable {
      done(null, null, "the Cloudflare check was not passed within ${WINDOW_LIMIT_MS / 60000} minutes")
    }
    // The window is done as soon as a page that is not a check page has
    // loaded. Many sites check only rakuyomi's own requests and let the
    // WebView through without a check; then no clearance cookie is ever set,
    // and waiting for one would keep the window open until the time limit.
    poll = Runnable {
      if (finished) return@Runnable
      if (!pageLoaded || webView.progress < 100) {
        main.postDelayed(poll, POLL_MS)
      } else if (Build.VERSION.SDK_INT < Build.VERSION_CODES.KITKAT) {
        val cookies = cookieManager.getCookie(url)
        val hasClearance = cookies?.split(";")?.any { it.trim().startsWith("cf_clearance=") } == true
        if (hasClearance) passed() else main.postDelayed(poll, POLL_MS)
      } else {
        // The check page defines `_cf_chl_opt`; the page behind it does not.
        webView.evaluateJavascript("typeof window._cf_chl_opt === 'undefined'") { result ->
          if (finished) return@evaluateJavascript
          if (result == "true") passed() else main.postDelayed(poll, POLL_MS)
        }
      }
    }
    cancel.setOnClickListener { done(null, null, "the Cloudflare check was cancelled") }

    try {
      windowManager.addView(root, params)
    } catch (e: Exception) {
      webView.destroy()
      RakuyomiServer.nativeSendChallengeResult(
        id, null, null, "the Bridge could not show its window: ${e.message}"
      )
      return
    }
    windows[id] = { done(null, null, "the Cloudflare window was closed because nobody waits for it any more") }
    webView.loadUrl(url)
    main.postDelayed(poll, POLL_MS)
    main.postDelayed(timeout, WINDOW_LIMIT_MS)
  }

  /** A notification that opens the settings page where the permission is granted. */
  private fun notifyPermissionMissing() {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) return
    val intent = Intent(
      Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
      Uri.parse("package:${context.packageName}")
    ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    val pending = PendingIntent.getActivity(
      context, 0, intent,
      PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
    )
    @Suppress("DEPRECATION")
    val builder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
      Notification.Builder(context, BaseServerService.CHANNEL_ID)
    } else {
      Notification.Builder(context)
    }
    val notification = builder
      .setContentTitle(string("challenge_permission_title", "Cloudflare check needs a window"))
      .setContentText(string("challenge_permission_text", "Tap to allow \"Display over other apps\" for the Bridge."))
      .setSmallIcon(notificationIconRes)
      .setContentIntent(pending)
      .setAutoCancel(true)
      .build()
    val nm = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
    nm.notify(PERMISSION_NOTIFICATION_ID, notification)
  }

  private companion object {
    const val POLL_MS = 500L
    const val WINDOW_LIMIT_MS = 2 * 60 * 1000L
    const val PERMISSION_NOTIFICATION_ID = 2
  }
}
