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

[English](README.md) · **Español**

## Acerca de este módulo

Aunque detectar la instalación de apps específicas es una mala práctica, no todas las apps que usan root soportan nombres de paquete aleatorios. En ese caso, si se detectan apps relacionadas con root (como Fake Location o Storage Isolation), es lo mismo que detectar que el dispositivo tiene root.

Además, algunas apps usan distintas vías para obtener tu lista de aplicaciones y usarla como dato de huella digital o con otros fines indebidos.

Este módulo funciona como módulo Zygisk para ocultar apps o rechazar pedidos de la lista de aplicaciones.

## Acerca de HMA-TS

HMA-TS es un fork de [HMA-OSS](https://github.com/frknkrc44/HMA-OSS) de frknkrc44, que a su vez continúa el [Hide My Applist](https://github.com/Dr-TSNG/Hide-My-Applist) de Dr-TSNG (AGPL-3.0) después de que el proyecto original dejara de ser código abierto. Este fork se mantiene abierto y suma sus propias correcciones y mejoras.

- Tiene su propio nombre de paquete (`io.github.tsukiinome.hma_ts`) e id de módulo (`hma_ts_zygisk`). No lo uses junto con HMA-OSS, HMA o HMAL: desinstalá esos primero.
- Las releases, la búsqueda de actualizaciones de la app y el canal de actualización del módulo salen de este repositorio.
- La descripción de cada release es la sección `## HMA-TS v<versión>` de [CHANGELOG.md](CHANGELOG.md), publicada automáticamente con cada release.

Documentación y diferencias con HMA-OSS: [docs/About-HMA-TS.es.md](docs/About-HMA-TS.es.md) ([English](docs/About-HMA-TS.md)). Fuera de eso, las funciones se comportan igual que en el proyecto base.

## Requisitos

- Android 10 o superior (API 29+)
- Root con Zygisk (por ejemplo KernelSU o Magisk con Zygisk, ReZygisk, ZygiskNext)

## Créditos

Ver [CREDITS.md](CREDITS.md). Gracias a frknkrc44 y a todos los colaboradores de HMA-OSS, a Dr-TSNG y a los colaboradores del Hide My Applist original, y a todos los traductores.

## Licencia

[AGPL-3.0](LICENSE.md), igual que los proyectos en los que se basa este fork.
