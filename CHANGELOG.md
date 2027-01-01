# Changelog

## HMA-TS v1.1.3

- Synced with HMA-OSS `future` (35 commits). The manager install and launch logic now lives in a shared `manager.sh` used by `action.sh` and the installer, with fixes for devices with headless system user mode (HSUM).
- Added: `DeviceIdleControllerHook`, plus cross-user and local services helpers.
- Fixed: a package existence side-channel with `MODE_INHERIT_EXISTING`, a gap in oplus ROMs, Googlebook OS compatibility, late-load mode issues, and fragment crashes in the backup and restore screen.
- Improved: backups now ignore `disabledHooks` and edit the default config on restore.
- Improved: performance work in logging, hooks and `common` (fewer allocations and less aggressive inlining), and the hook no longer runs the original method when a throwable was already captured.

## HMA-TS v1.1.2

- Synced with HMA-OSS `future` (35 commits, up to December 24, 2026).
- Added: spoof for `ENABLED_NOTIFICATION_ASSISTANT`, an `AWSImplHook`, and a `removeClient` hook for Android 12+.
- Improved: more detection fixes in the Accessibility and input method (subtype) hooks, fake user id and shared-uid checks, and enabled notification listeners leaks.
- Improved: system packages that should not be hidden are now detected dynamically (new `PackageSettingsUtils`), plus a larger system app blacklist.
- Fixed: a foreground service crash, an infinite memory filling issue, truncation of PMN results, and a `ComputerLocked` related issue.
- Improved: less log spam, and support work for Android 17 QPR2 and Android 18 B2.

## HMA-TS v1.1.1

- Added: "Use the banking apps profile" in the bulk config wizard menu. It loads blacklist mode with every app preset and every settings preset, to configure banking and wallet apps in one go.
- Added: a weekly check that opens an issue when HMA-OSS has new commits to sync (needs Issues enabled in the repository).

## HMA-TS v1.1.0

- Synced with HMA-OSS `future` (December 2026): new version preparation with Android 17 and 18 support, an expanded `HMAService`, and updated translations.
- Added: spoof for `TOUCH_EXPLORATION_ENABLED` in the Accessibility settings preset.
- Improved: fixes for more ContentProvider detections, and several hooks moved from before to after the original call.
- Updated: build tools and libraries (AGP, Kotlin, Coil, kotlinx-serialization, ZygoteLoader).
- Kept: Spanish strings for the logging settings and the log buffer size, which the translation sync had reverted to English.

## HMA-TS v1.0.9

- Fixed: the "additional settings applied" counter in the per-app configuration screen was still in English in the Spanish translation.

## HMA-TS v1.0.8

- Removed: the translated READMEs inherited from HMA-OSS (fr, id, ja, pt, tr, zh_CN), which described the original project. English and Spanish remain.

## HMA-TS v1.0.7

- Changed: the default app icon is now a padlock over a grid of dissolving apps. The hooded girl icons (violet and teal) are now selectable alternatives in Settings.
- Added: Spanish README (`README_es.md`) and the Spanish strings that were still missing (logging settings).

## HMA-TS v1.0.6

- Synced with HMA-OSS `future`: enable APP_ZYGOTE_GID on Android 12 and lower, remove synthetic `_id` generation and other anomalies, and add hashes to the ENABLED_INPUT_METHODS spoof.

## HMA-TS v1.0.5

- Changed: new original app icon (a hooded girl peeking over her collar), in violet and cyan.
- Added: a second icon in teal and gold, selectable in Settings.

## HMA-TS v1.0.4

- Fixed: the "About this fork" text in translated languages still told the HMA-OSS story; it now describes HMA-TS (Spanish updated, other languages fall back to English).
- Note: the About screen icon is the new HMA-TS icon (visible since 1.0.2).

## HMA-TS v1.0.3

- Changed: the About screen now lists Tsukiinome as developer and Claude as collaborator. The HMA-OSS and HMA credits are kept under the expandable arrow as the base project.
- Removed: the alternative icon designer credit, since the alternative icons are gone.

## HMA-TS v1.0.2

- Changed: the "?" button and the in-app help links now open the HMA-TS documentation (English and Spanish) instead of the HMA-OSS wiki.
- Added: new original HMA-TS app icon (adaptive, with themed monochrome layer).
- Removed: the alternative launcher icons and their selector in Settings.

## HMA-TS v1.0.1

- Fixed: after a reboot the module description stayed on "Loading" until the Action button was pressed. The boot script now waits for the system service to finish loading before refreshing the status.

## HMA-TS v1.0.0

First release of HMA-TS, a fork of HMA-OSS (itself a continuation of Hide My Applist) built from the HMA-OSS `future` branch.

- Rebranded: package `io.github.tsukiinome.hma_ts`, module id `hma_ts_zygisk`, its own update channel
- Includes the unreleased HMA-OSS `future` work: new `checkPermission` and `getAppStandbyBucket(s)` hooks, more PackageManagerNative hooks, literal parsing in ContentProviderHook, universal init for SystemServerHook
- Includes ImmHook and DpmHook (`getActiveAdmins`) fixes from the same branch
- Latest HMA-OSS work: ContentProviderHook improvements, new id generation algorithm, `setDeliveryState` fix, ProcessParams wrapper for Android 18
