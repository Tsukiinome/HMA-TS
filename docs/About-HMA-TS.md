# About HMA-TS

[Español](About-HMA-TS.es.md)

HMA-TS is a Zygisk module (plus a manager app) that hides apps from other apps and rejects app list requests, so that apps cannot detect root-related tools, custom ROM apps or anything else you do not want them to see.

It is a fork of [HMA-OSS](https://github.com/frknkrc44/HMA-OSS) by frknkrc44, which continues the open-source [Hide My Applist](https://github.com/Dr-TSNG/Hide-My-Applist) by Dr-TSNG (AGPL-3.0). HMA-TS stays open source under the same license and adds its own fixes and improvements.

- Source code, releases and issues: https://github.com/Tsukiinome/HMA-TS
- Release notes: [CHANGELOG.md](../CHANGELOG.md)

## What is different in HMA-TS compared to HMA-OSS?

| | HMA-OSS | HMA-TS |
|---|---|---|
| Base | `master` branch, stable releases | HMA-OSS `future` branch, which already includes work not yet released there |
| Package name | `org.frknkrc44.hma_oss` | `io.github.tsukiinome.hma_ts` |
| Module id | `hma_oss_zygisk` | `hma_ts_zygisk` |
| Updates | Checked against the HMA-OSS releases | Checked against the HMA-TS releases |
| Release notes | The message of the last commit | The matching section of [CHANGELOG.md](../CHANGELOG.md), written for each version |
| Launcher icon | Several alternative icons | Three original HMA-TS icons, selectable in Settings |
| Module status after a reboot | Can stay on "Loading" until the Action button is pressed | Refreshes by itself once the service finishes loading |

### Changes that come from the HMA-OSS `future` branch

- New `checkPermission` and `getAppStandbyBucket(s)` hooks
- More PackageManagerNative hooks
- Literal parsing in ContentProviderHook, plus later improvements to it
- A new id generation algorithm
- A fix for the `setDeliveryState` call
- A ProcessParams wrapper for Android 18
- Universal init for SystemServerHook
- Fixes for ImmHook and for DpmHook (`getActiveAdmins`)

### Changes made in HMA-TS

- Own package name, module id, update channel and signing key
- Boot status fix: the module description no longer stays on "Loading" after a reboot
- Own original app icons (a padlock over an app grid, plus two alternative character icons, selectable in Settings) instead of the HMA-OSS ones
- This documentation page, linked from the **?** button in the app

The full list per version is in [CHANGELOG.md](../CHANGELOG.md).

## Features

HMA-TS inherits these features from HMA-OSS.

- Open source under AGPL-3.0
- Activity launch protection, instead of an aggressive intent filter
- Installation source spoofing for user and system apps
- Application presets and settings presets
- Settings templates, which can also override the settings presets
- Propless and vold app data isolation, with an option to exclude system apps
- Automatic risky package protection for Google Play services
- An experimental option to restrict Zygote permissions
- An opposite app list option: more visible apps in blacklist mode, more invisible apps in whitelist mode
- Log filtering by categories
- A bulk config wizard
- Work profile and Private space management. HMA-TS must still be installed in the main profile.

## Requirements

- Android 10 or newer
- Root with Zygisk (for example KernelSU or Magisk with Zygisk, ReZygisk or ZygiskNext)
- Do not run HMA-TS together with HMA-OSS, Hide My Applist or HMAL. Uninstall those first.

## Basic configuration example

1. Open HMA-TS and enable **Enable hide** for the app you want to protect.
2. Open **Template config** for that app.
3. Apply the application presets you need (detector and checker apps, root apps, Shizuku and Dhizuku, suspicious apps, LSPosed and Xposed modules).
4. Apply the settings presets you need (Accessibility, Developer options).

## Activity launch protection

Some detector apps start activities to find out which apps are installed. This protection blocks that for the target apps. It is enabled by default and can be disabled globally or inverted per app.

If the protection is enabled globally, the per-app toggle disables it for that app. If it is disabled globally, the toggle enables it for that app.

## Installation source spoofing

Removes market detection without touching `packages.xml`, and only for the target app. It can also remove the `UNKNOWN_INSTALLED` status.

## Application presets

A semi-automatically updated blacklist-style template with these categories:

- Accessibility apps (non-system apps)
- Custom ROM apps (system apps from ROMs such as LineageOS)
- Detector apps
- Rooted apps and root managers
- Shizuku and Dhizuku apps, and the apps that depend on them
- Suspicious apps (for example file managers)
- LSPosed and Xposed modules (automatically updated list)

## Settings presets

- **Accessibility:** hides the accessibility settings and the enabled accessibility apps.
- **Developer options:** hides developer options and adb. System properties must be hidden by other means.
- **Input method:** configurable through settings templates, with Gboard as the default.

## Propless isolation

Forces on Android's isolation features, which can only be force-enabled. Excluding system apps from vold app data isolation is recommended, to avoid bootloops or slow boots. The switches show "Overwritten" instead of "Enabled". It does not work on Samsung stock ROMs, although the property values can be set manually there.

## Risky package protection

Prevents apps that depend on Google Play services from crashing or becoming unusable when they are hidden from it. The scan runs at boot and when packages are updated.

## Restrict Zygote permissions

An experimental option that removes some granted permissions before an app starts, to limit their abuse for root detection. It works with GID-based permissions such as `SDCARD_RW_GID`, `MEDIA_RW_GID`, `PACKAGE_INFO_GID`, `EXTERNAL_STORAGE_GID`, `EXT_DATA_RW_GID`, `EXT_OBB_RW_GID`, `INET_GID` (can cause crashes) and `SHARED_USER_GID` (blocks all access to `/sdcard`).

<a id="filter-logs-categories"></a>

## Filter logs categories

The counters only count intercepted requests. Logs are grouped in five categories:

- Package manager
- Activity launch
- Settings
- Installer spoofing
- Others

<a id="bulk-config-wizard"></a>

## Bulk config wizard

Applies one configuration to several apps at once: select the apps, edit the configuration and press **Apply**.

In the menu (three dots) of the wizard, **Use the banking apps profile** loads blacklist mode with every app preset and every settings preset enabled, which is the setup banking and wallet apps usually need. You can still edit it before applying.

## Limitations

- HMA-TS cannot work with LSPatch, because it relies on system framework hooks.
- It cannot spoof system properties. They come from libc, and hooking apps to intercept property reads would create new detection points.
- It cannot fix FUSE stat, ZWC or Ignorable CodePoint detections, because these are filesystem issues.
- The app uses the Internet only to check for updates and to load translator images.

## Credits

HMA-TS exists thanks to frknkrc44 and the HMA-OSS contributors, Dr-TSNG and the original Hide My Applist contributors, and all translators. See [CREDITS.md](../CREDITS.md).
