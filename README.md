<div align="center">
  <h2>HMA-TS</h2>

  <img src="HMA-TS.svg" alt="HMA-TS Logo" style="max-width:160px;width:40%;height:auto;">

  <p>
    <a href="https://github.com/Tsukiinome/HMA-TS" style="text-decoration:none">
      <img src="https://img.shields.io/github/stars/Tsukiinome/HMA-TS?label=Stars&logo=github">
    </a>
    <a href="https://github.com/Tsukiinome/HMA-TS/actions" style="text-decoration:none">
      <img src="https://img.shields.io/github/actions/workflow/status/Tsukiinome/HMA-TS/main.yml?branch=master&logo=github">
    </a>
    <a href="https://github.com/Tsukiinome/HMA-TS/releases/latest" style="text-decoration:none">
      <img src="https://img.shields.io/github/v/release/Tsukiinome/HMA-TS?label=Release">
    </a>
    <a href="https://github.com/Tsukiinome/HMA-TS/releases/latest" style="text-decoration:none">
      <img src="https://img.shields.io/github/downloads/Tsukiinome/HMA-TS/total">
    </a>
    <a href="LICENSE.md" style="text-decoration:none">
      <img src="https://img.shields.io/badge/License-AGPL--3.0-blue">
    </a>
  </p>
</div>

---

**English** · [Español](README_es.md)

## About this module

Although it's bad practice to detect the installation of specific apps, not every app using root provides random package name support. In this case, if apps related to root (such as Fake Location and Storage Isolation) are detected, it is tantamount to detecting that the device is rooted.

Additionally, some apps use various loopholes to acquire your app list, in order to use it as fingerprinting data or for other nefarious purposes.

This module works as a Zygisk module to hide apps or reject app list requests.

## About HMA-TS

HMA-TS is a fork of [HMA-OSS](https://github.com/frknkrc44/HMA-OSS) by frknkrc44, which itself continues the open-source [Hide My Applist](https://github.com/Dr-TSNG/Hide-My-Applist) by Dr-TSNG (AGPL-3.0) after the original project stopped being open source. This fork stays open source and adds its own fixes and improvements on top.

- It has its own package name (`io.github.tsukiinome.hma_ts`) and module id (`hma_ts_zygisk`). Do not run it together with HMA-OSS, HMA or HMAL: uninstall those first.
- Releases, the in-app update check and the module update channel all come from this repository.
- Every release description is the matching `## HMA-TS v<version>` section of [CHANGELOG.md](CHANGELOG.md), published automatically with each release.

Documentation and differences from HMA-OSS: [docs/About-HMA-TS.md](docs/About-HMA-TS.md) ([Español](docs/About-HMA-TS.es.md)). Feature behaviour is otherwise the same as the base project.

## Requirements

- Android 10 or newer (API 29+)
- Root with Zygisk (for example KernelSU or Magisk with Zygisk, ReZygisk, ZygiskNext)

## Credits

See [CREDITS.md](CREDITS.md). Thanks to frknkrc44 and every HMA-OSS contributor, to Dr-TSNG and the original Hide My Applist contributors, and to all translators.

## License

[AGPL-3.0](LICENSE.md), same as the projects this fork is based on.
