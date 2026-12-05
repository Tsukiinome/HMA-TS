package icu.nullptr.hidemyapplist.data

import io.github.tsukiinome.hma_ts.BuildConfig
import io.github.tsukiinome.hma_ts.R

object AppConstants {
    const val COMPONENT_NAME_DEFAULT         = "${BuildConfig.APPLICATION_ID}.MainActivityLauncher"
    private const val COMPONENT_NAME_ALT     = "${BuildConfig.APPLICATION_ID}.MainActivityLauncherAlt"

    val allAppIcons = listOf(
        R.mipmap.ic_launcher       to COMPONENT_NAME_DEFAULT,
        R.mipmap.ic_launcher_alt   to COMPONENT_NAME_ALT,
    )

    const val UPDATE_CHECK_URL = "https://api.github.com/repos/Tsukiinome/HMA-TS/releases/latest"

    const val APP_CONFIG_MODE_SINGLE = 0
    const val APP_CONFIG_MODE_BULK_CONFIG = 1
    const val APP_CONFIG_MODE_DEFAULT_CONFIG = 2
}
