# RakuYomi Bridge

**RakuYomi Bridge** is the Android companion app for the [rakuyomi](https://github.com/Silvia-Ty/rakuyomi) KOReader plugin.

> [!WARNING]
> **This is a personal, unofficial fork** of [yuuki-kagura/rakuyomi_bridge](https://github.com/yuuki-kagura/rakuyomi_bridge), maintained by [@Silvia-Ty](https://github.com/Silvia-Ty). For the official version, use the [upstream project](https://github.com/yuuki-kagura/rakuyomi_bridge).

## About this fork

Fork of [yuuki-kagura/rakuyomi_bridge](https://github.com/yuuki-kagura/rakuyomi_bridge). It is meant to be used together with the matching [rakuyomi fork](https://github.com/Silvia-Ty/rakuyomi).

Changes:
- Built for the rakuyomi fork
- Updates come from this fork
- Tells rakuyomi when the Bridge is outdated
- Passes Cloudflare checks for rakuyomi
- More sources work, clearer network errors

For details, see the commits.

## Installation

See the [installation steps](https://github.com/Silvia-Ty/rakuyomi#installation-android) in the rakuyomi fork. The plugin and this Bridge are installed together.

## Building

Linux, needs Rust (stable), Android SDK with NDK 23.1.7779620, `cargo-ndk`, JDK 21 and `clang`.

```sh
git clone https://github.com/Silvia-Ty/rakuyomi_bridge
cd rakuyomi_bridge
git clone https://github.com/Silvia-Ty/rakuyomi
rustup target add aarch64-linux-android armv7-linux-androideabi x86_64-linux-android
bash rakuyomi/scripts/build-rust-android.sh
./gradlew :androidApp:assembleDebug
```

The APK ends up in `androidApp/build/outputs/apk/debug/`.

Licensed under the [AGPL-3.0](LICENSE), like upstream.
