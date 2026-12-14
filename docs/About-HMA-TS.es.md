# Acerca de HMA-TS

[English](About-HMA-TS.md)

HMA-TS es un módulo Zygisk (con una app de gestión) que oculta apps de otras apps y rechaza los pedidos de lista de aplicaciones, para que las apps no puedan detectar herramientas de root, apps de ROMs personalizadas ni nada que no quieras que vean.

Es un fork de [HMA-OSS](https://github.com/frknkrc44/HMA-OSS) de frknkrc44, que continúa el proyecto open source [Hide My Applist](https://github.com/Dr-TSNG/Hide-My-Applist) de Dr-TSNG (AGPL-3.0). HMA-TS sigue siendo open source con la misma licencia y agrega sus propias correcciones y mejoras.

- Código fuente, releases e issues: https://github.com/Tsukiinome/HMA-TS
- Notas de cada versión: [CHANGELOG.md](../CHANGELOG.md)

## ¿Qué tiene de distinto HMA-TS respecto de HMA-OSS?

| | HMA-OSS | HMA-TS |
|---|---|---|
| Base | Rama `master`, versiones estables | Rama `future` de HMA-OSS, que ya incluye trabajo que todavía no se publicó ahí |
| Nombre de paquete | `org.frknkrc44.hma_oss` | `io.github.tsukiinome.hma_ts` |
| Id del módulo | `hma_oss_zygisk` | `hma_ts_zygisk` |
| Actualizaciones | Se consultan en las releases de HMA-OSS | Se consultan en las releases de HMA-TS |
| Notas de cada release | El mensaje del último commit | La sección correspondiente de [CHANGELOG.md](../CHANGELOG.md), escrita para cada versión |
| Ícono del launcher | Varios íconos alternativos | Tres íconos propios de HMA-TS, a elección en Ajustes |
| Estado del módulo tras reiniciar | Puede quedar en "Cargando" hasta apretar el botón Acción | Se actualiza solo cuando el servicio termina de cargar |

### Cambios que vienen de la rama `future` de HMA-OSS

- Hooks nuevos de `checkPermission` y `getAppStandbyBucket(s)`
- Más hooks de PackageManagerNative
- Parseo de literales en ContentProviderHook, y mejoras posteriores
- Un nuevo algoritmo de generación de ids
- Corrección de la llamada a `setDeliveryState`
- Un wrapper de ProcessParams para Android 18
- Init universal para SystemServerHook
- Correcciones en ImmHook y en DpmHook (`getActiveAdmins`)

### Cambios hechos en HMA-TS

- Nombre de paquete, id de módulo, canal de actualizaciones y clave de firma propios
- Corrección del estado al arrancar: la descripción del módulo ya no queda en "Cargando" después de reiniciar
- Íconos propios y originales (un candado sobre una grilla de apps, más dos íconos alternativos con un personaje, a elección en Ajustes) en lugar de los de HMA-OSS
- Esta página de documentación, enlazada desde el botón **?** de la app

La lista completa por versión está en [CHANGELOG.md](../CHANGELOG.md).

## Funciones

HMA-TS hereda estas funciones de HMA-OSS.

- Open source con licencia AGPL-3.0
- Protección de inicio de actividades, en lugar de un filtro de intents agresivo
- Falsificación de la fuente de instalación para apps de usuario y del sistema
- Presets de aplicaciones y presets de ajustes
- Plantillas de ajustes, que también pueden pisar los presets de ajustes
- Aislamiento de datos de apps propless y vold, con opción de excluir las apps del sistema
- Protección automática de paquetes riesgosos para Google Play services
- Una opción experimental para restringir permisos de Zygote
- Una opción de lista inversa: más apps visibles en modo lista negra, más apps invisibles en modo lista blanca
- Filtrado de logs por categorías
- Un asistente de configuración múltiple
- Gestión de perfil de trabajo y de espacio privado. HMA-TS tiene que seguir instalado en el perfil principal.

## Requisitos

- Android 10 o superior
- Root con Zygisk (por ejemplo KernelSU o Magisk con Zygisk, ReZygisk o ZygiskNext)
- No uses HMA-TS junto con HMA-OSS, Hide My Applist o HMAL. Desinstalá esos primero.

## Ejemplo de configuración básica

1. Abrí HMA-TS y activá **Permitir ocultar** para la app que querés proteger.
2. Abrí **Configuración de la plantilla** de esa app.
3. Aplicá los presets de aplicaciones que necesites (apps detectoras, apps de root, Shizuku y Dhizuku, apps sospechosas, módulos de LSPosed y Xposed).
4. Aplicá los presets de ajustes que necesites (Accesibilidad, Opciones de desarrollador).

## Protección de inicio de actividades

Algunas apps detectoras inician actividades para averiguar qué apps están instaladas. Esta protección lo bloquea para las apps objetivo. Viene activada por defecto y se puede desactivar globalmente o invertir por app.

Si la protección está activada globalmente, el interruptor de cada app la desactiva para esa app. Si está desactivada globalmente, el interruptor la activa para esa app.

## Falsificación de la fuente de instalación

Elimina la detección de tienda sin tocar `packages.xml`, y solo para la app objetivo. También puede quitar el estado `UNKNOWN_INSTALLED`.

## Presets de aplicaciones

Una plantilla tipo lista negra que se actualiza de forma semiautomática, con estas categorías:

- Apps de accesibilidad (que no son del sistema)
- Apps de ROMs personalizadas (apps del sistema de ROMs como LineageOS)
- Apps detectoras
- Apps con root y gestores de root
- Apps de Shizuku y Dhizuku, y las apps que dependen de ellas
- Apps sospechosas (por ejemplo, administradores de archivos)
- Módulos de LSPosed y Xposed (lista actualizada automáticamente)

## Presets de ajustes

- **Accesibilidad:** oculta los ajustes de accesibilidad y las apps de accesibilidad activadas.
- **Opciones de desarrollador:** oculta las opciones de desarrollador y adb. Las propiedades del sistema hay que ocultarlas por otros medios.
- **Método de entrada:** se configura con plantillas de ajustes, con Gboard por defecto.

## Aislamiento propless

Fuerza las funciones de aislamiento de Android, que solo se pueden forzar a activadas. Se recomienda excluir las apps del sistema del aislamiento de datos de vold, para evitar bootloops o arranques lentos. Los interruptores muestran "Sobrescrito" en lugar de "Activado". No funciona en ROMs stock de Samsung, aunque ahí los valores de las propiedades se pueden poner a mano.

## Protección de paquetes riesgosos

Evita que las apps que dependen de Google Play services se cierren o queden inutilizables cuando se las oculta de él. El análisis corre al arrancar y cuando se actualizan paquetes.

## Restringir permisos de Zygote

Una opción experimental que quita algunos permisos otorgados antes de que arranque una app, para limitar su abuso en la detección de root. Trabaja con permisos basados en GID como `SDCARD_RW_GID`, `MEDIA_RW_GID`, `PACKAGE_INFO_GID`, `EXTERNAL_STORAGE_GID`, `EXT_DATA_RW_GID`, `EXT_OBB_RW_GID`, `INET_GID` (puede causar cierres) y `SHARED_USER_GID` (bloquea todo el acceso a `/sdcard`).

<a id="filter-logs-categories"></a>

## Categorías del filtro de logs

Los contadores solo cuentan los pedidos interceptados. Los logs se agrupan en cinco categorías:

- Administrador de paquetes
- Inicio de actividades
- Ajustes
- Falsificación del instalador
- Otros

<a id="bulk-config-wizard"></a>

## Configuración múltiple

El asistente de configuración múltiple aplica una misma configuración a varias apps a la vez: elegís las apps, editás la configuración y tocás **Aplicar**.

En el menú (tres puntos) del asistente, **Usar el perfil para apps bancarias** carga el modo lista negra con todos los presets de apps y de ajustes activados, que es la configuración que suelen necesitar las apps bancarias y billeteras. Podés editarla antes de aplicar.

## Limitaciones

- HMA-TS no funciona con LSPatch, porque depende de hooks del framework del sistema.
- No puede falsificar propiedades del sistema. Vienen de libc, y enganchar las apps para interceptar la lectura de propiedades crearía nuevos puntos de detección.
- No puede corregir detecciones de FUSE stat, ZWC ni Ignorable CodePoint, porque son problemas del sistema de archivos.
- La app usa Internet solo para buscar actualizaciones y cargar las imágenes de los traductores.

## Créditos

HMA-TS existe gracias a frknkrc44 y los colaboradores de HMA-OSS, a Dr-TSNG y los colaboradores del Hide My Applist original, y a todos los traductores. Mirá [CREDITS.md](../CREDITS.md).
