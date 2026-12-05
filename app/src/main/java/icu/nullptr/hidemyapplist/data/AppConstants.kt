package icu.nullptr.hidemyapplist.data

import io.github.tsukiinome.hma_ts.BuildConfig

object AppConstants {
    const val COMPONENT_NAME_DEFAULT         = "${BuildConfig.APPLICATION_ID}.MainActivityLauncher"

    const val UPDATE_CHECK_URL = "https://api.github.com/repos/Tsukiinome/HMA-TS/releases/latest"

    const val APP_CONFIG_MODE_SINGLE = 0
    const val APP_CONFIG_MODE_BULK_CONFIG = 1
    const val APP_CONFIG_MODE_DEFAULT_CONFIG = 2
}
