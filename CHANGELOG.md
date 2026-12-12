## [3.3.2](https://github.com/Silvia-Ty/rakuyomi_bridge/compare/v3.3.1...v3.3.2) (2026-12-12)

### Bug Fixes

* update the RakuYomi backend to fc08387 ([1a47447](https://github.com/Silvia-Ty/rakuyomi_bridge/commit/1a47447aa4b5862f3b3e2b9e5380371be7c2c796))

## [3.3.1](https://github.com/Silvia-Ty/rakuyomi_bridge/compare/v3.3.0...v3.3.1) (2026-12-12)

### Bug Fixes

* start the server by link without bringing the app to the front ([6e6ed2c](https://github.com/Silvia-Ty/rakuyomi_bridge/commit/6e6ed2c274ffa2940876e940d668906e911f07bd))

# [3.3.0](https://github.com/Silvia-Ty/rakuyomi_bridge/compare/v3.2.1...v3.3.0) (2026-12-07)

### Features

* show how reliably each source works ([acd8ee1](https://github.com/Silvia-Ty/rakuyomi_bridge/commit/acd8ee13662df4425f31b1533bf5e905592e820a))

## [3.2.1](https://github.com/Silvia-Ty/rakuyomi_bridge/compare/v3.2.0...v3.2.1) (2026-12-07)

### Bug Fixes

* build with the current rakuyomi backend ([f820d13](https://github.com/Silvia-Ty/rakuyomi_bridge/commit/f820d134edbeb51c246e0b5ea6cd29297108142a))

# [3.2.0](https://github.com/Silvia-Ty/rakuyomi_bridge/compare/v3.1.0...v3.2.0) (2026-12-06)

### Bug Fixes

* **i18n:** translate the Cloudflare check window for ja, vi and zh ([8333d9b](https://github.com/Silvia-Ty/rakuyomi_bridge/commit/8333d9ba3dca53f584087e82f37f7cd536dab03a))

### Features

* pass Cloudflare checks in a window over other apps ([b105555](https://github.com/Silvia-Ty/rakuyomi_bridge/commit/b1055553dec59d7a7cd7d0c943def1b55475e14c))

# [3.1.0](https://github.com/Silvia-Ty/rakuyomi_bridge/compare/v3.0.3...v3.1.0) (2026-12-06)

### Features

* write the app version for the plugin update check ([a4b24b6](https://github.com/Silvia-Ty/rakuyomi_bridge/commit/a4b24b6eb367edb65382c54b311cd5c2b5d19d62))

## [3.0.3](https://github.com/Silvia-Ty/rakuyomi_bridge/compare/v3.0.2...v3.0.3) (2026-12-05)

### Bug Fixes

* update the server from the rakuyomi fork ([c1795b6](https://github.com/Silvia-Ty/rakuyomi_bridge/commit/c1795b62088ba26abe96adcad0668f8dec7d96ad))

## [3.0.2](https://github.com/Silvia-Ty/rakuyomi_bridge/compare/v3.0.1...v3.0.2) (2026-12-04)

### Bug Fixes

* **update:** check for updates in the Silvia-Ty fork and allow starting releases manually ([992bf37](https://github.com/Silvia-Ty/rakuyomi_bridge/commit/992bf374888e94d353dd00ac44cc83cb819f74e7))

## [3.0.1](https://github.com/yuuki-kagura/rakuyomi_bridge/compare/v3.0.0...v3.0.1) (2026-11-15)


### Bug Fixes

* **release:** attach the AABs to the release ([dc9e511](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/dc9e511590de79d2717633a9850484adc1b0b924))

# [3.0.0](https://github.com/yuuki-kagura/rakuyomi_bridge/compare/v2.0.0...v3.0.0) (2026-11-15)


* feat!: release 3.0.0 ([b22ad17](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/b22ad17f4bdd3404c2b44730193ecf1cbdf57f7f))


### Bug Fixes

* **release:** stop semantic-release pushing git notes ([daa9748](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/daa97482db6cda1ea519b8f05dc8fe2e8b07bb78))


### BREAKING CHANGES

* the project moved to the yuuki-kagura repositories after
the previous account was suspended. Builds are produced from
yuuki-kagura/rakuyomi_bridge against yuuki-kagura/rakuyomi, and installed
copies must take updates from the new repository.

# [2.0.0](https://github.com/yuuki-kagura/rakuyomi_bridge/compare/v1.2.1...v2.0.0) (2026-11-15)


* feat!: move project to the yuuki-kagura repositories ([e134360](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/e134360b2a1b098028b38101a0467cadc521cc81))


### Bug Fixes

* **ci:** bump setup-android to v4 ([c43cd38](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/c43cd38f51a85fba73fee7773d6182e875ae8181))
* make rakuyomi checkout reliable and align toolchain ([74de293](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/74de2934e8128c344c81de3359203ad706e47bc9))
* point workflows and update checks at yuuki-kagura ([85ced78](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/85ced78c09735de6342814f9d6703f68beeadac0))
* release ([b076dc9](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/b076dc98628bd0702d7fc12ff90d9aff22d0fef7))
* repair Android CI rust build ([f744a6a](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/f744a6a5f636a4ab38dddaadba1a61f3f454899c))
* update rust version ([096affa](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/096affa36661de2c68c85a615497c01d077482e0))


### BREAKING CHANGES

* the GitHub account hosting rakuyomi and rakuyomi_bridge
was suspended. Sources, workflows, the update check endpoint and the
in-app links now point at yuuki-kagura, so installed copies must pull the
next build from the new repository to keep receiving updates.

# 1.0.0 (2026-11-15)


### Bug Fixes

* **bridge:** change BaseServerService property visibility to public for Hilt injection ([8368234](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/83682341e8b990f53d1a634e1267d3439bd67c62))
* **ci:** bump setup-android to v4 ([c43cd38](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/c43cd38f51a85fba73fee7773d6182e875ae8181))
* make rakuyomi checkout reliable and align toolchain ([74de293](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/74de2934e8128c344c81de3359203ad706e47bc9))
* missing .so in outpuy ([6537467](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/65374672795bd884173fca1c2933539ba2f69459))
* point workflows and update checks at yuuki-kagura ([85ced78](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/85ced78c09735de6342814f9d6703f68beeadac0))
* release ([b076dc9](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/b076dc98628bd0702d7fc12ff90d9aff22d0fef7))
* release ([adfd859](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/adfd859a20298527165e78a5a724db0d593c7fd6))
* repair Android CI rust build ([f744a6a](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/f744a6a5f636a4ab38dddaadba1a61f3f454899c))
* resolve unresolved references and update apk naming logic in repositories ([a8e1bdf](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/a8e1bdfcb3b3938ed79faec97384eb120f45bb2e))
* update rust version ([096affa](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/096affa36661de2c68c85a615497c01d077482e0))


### Features

* add app icons and update notification support in ServerService ([9d657e1](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/9d657e19a5a821aad016d9945ce2cbe357b5187c))
* add app update check, integrity checker and ui components ([c5fbe20](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/c5fbe20bbefff4363e203bb5d6ac83b489f88542))
* add dark mode support and fix status bar appearance ([d2d66a7](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/d2d66a74f2020c3b51ea5e802bc844f9f3e05176))
* android headless support for Android 4.3+ ([a49b8b5](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/a49b8b581e9800f1166dcaae7caf8a499f18be74))
* **browser:** add in-app web browser ([a65deb2](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/a65deb2b8833d10a357d2dc9f7cdacf5548a2801))
* **headless:** add about screen, browser close button and sync hints with compose app ([1620c0e](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/1620c0e9582a37cd291eff31ef2704c1f1d39382))
* **headless:** allow changing data directory ([d32c559](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/d32c55964e98848c70d19c61ca4b217f2710df8a))
* release ([160e2ba](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/160e2baac7a405a93cd176ceaa43427f4fae1d33))
* release ([3a178a4](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/3a178a4c0e4f4652cdf7127c5cc09d94c410eff6))
* release [#5](https://github.com/yuuki-kagura/rakuyomi_bridge/issues/5) ([8d21af1](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/8d21af1b7e33bf7a35b0d3c3fc1c863af8c5e6e1))


### Performance Improvements

* release ([d3f85e8](https://github.com/yuuki-kagura/rakuyomi_bridge/commit/d3f85e897e52158f15db6e45cd11c2f8d494e388))

## [1.2.1](https://github.com/tachibana-shin/rakuyomi_bridge/compare/v1.2.0...v1.2.1) (2026-09-06)


### Bug Fixes

* release ([adfd859](https://github.com/tachibana-shin/rakuyomi_bridge/commit/adfd859a20298527165e78a5a724db0d593c7fd6))

# [1.2.0](https://github.com/tachibana-shin/rakuyomi_bridge/compare/v1.1.0...v1.2.0) (2026-08-26)


### Features

* release ([160e2ba](https://github.com/tachibana-shin/rakuyomi_bridge/commit/160e2baac7a405a93cd176ceaa43427f4fae1d33))
* release [#5](https://github.com/tachibana-shin/rakuyomi_bridge/issues/5) ([8d21af1](https://github.com/tachibana-shin/rakuyomi_bridge/commit/8d21af1b7e33bf7a35b0d3c3fc1c863af8c5e6e1))

# [1.1.0](https://github.com/tachibana-shin/rakuyomi_bridge/compare/v1.0.2...v1.1.0) (2026-07-19)


### Features

* release ([3a178a4](https://github.com/tachibana-shin/rakuyomi_bridge/commit/3a178a4c0e4f4652cdf7127c5cc09d94c410eff6))

## [1.0.2](https://github.com/tachibana-shin/rakuyomi_bridge/compare/v1.0.1...v1.0.2) (2026-06-28)


### Performance Improvements

* release ([d3f85e8](https://github.com/tachibana-shin/rakuyomi_bridge/commit/d3f85e897e52158f15db6e45cd11c2f8d494e388))

## [1.0.1](https://github.com/tachibana-shin/rakuyomi_bridge/compare/v1.0.0...v1.0.1) (2026-06-11)


### Bug Fixes

* missing .so in outpuy ([6537467](https://github.com/tachibana-shin/rakuyomi_bridge/commit/65374672795bd884173fca1c2933539ba2f69459))

# 1.0.0 (2026-06-09)


### Bug Fixes

* **bridge:** change BaseServerService property visibility to public for Hilt injection ([8368234](https://github.com/tachibana-shin/rakuyomi_bridge/commit/83682341e8b990f53d1a634e1267d3439bd67c62))
* resolve unresolved references and update apk naming logic in repositories ([a8e1bdf](https://github.com/tachibana-shin/rakuyomi_bridge/commit/a8e1bdfcb3b3938ed79faec97384eb120f45bb2e))


### Features

* add app icons and update notification support in ServerService ([9d657e1](https://github.com/tachibana-shin/rakuyomi_bridge/commit/9d657e19a5a821aad016d9945ce2cbe357b5187c))
* add app update check, integrity checker and ui components ([c5fbe20](https://github.com/tachibana-shin/rakuyomi_bridge/commit/c5fbe20bbefff4363e203bb5d6ac83b489f88542))
* add dark mode support and fix status bar appearance ([d2d66a7](https://github.com/tachibana-shin/rakuyomi_bridge/commit/d2d66a74f2020c3b51ea5e802bc844f9f3e05176))
* android headless support for Android 4.3+ ([a49b8b5](https://github.com/tachibana-shin/rakuyomi_bridge/commit/a49b8b581e9800f1166dcaae7caf8a499f18be74))
* **browser:** add in-app web browser ([a65deb2](https://github.com/tachibana-shin/rakuyomi_bridge/commit/a65deb2b8833d10a357d2dc9f7cdacf5548a2801))
* **headless:** add about screen, browser close button and sync hints with compose app ([1620c0e](https://github.com/tachibana-shin/rakuyomi_bridge/commit/1620c0e9582a37cd291eff31ef2704c1f1d39382))
* **headless:** allow changing data directory ([d32c559](https://github.com/tachibana-shin/rakuyomi_bridge/commit/d32c55964e98848c70d19c61ca4b217f2710df8a))
