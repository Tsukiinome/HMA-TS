package io.github.tsukiinome.hma_ts.zygote.hook

import io.github.tsukiinome.hma_ts.zygote.util.ServiceUtils.getPackageNameFromPackageSettings
import io.github.tsukiinome.hma_ts.zygote.util.ServiceUtils.getPackagesForUidLocal
import io.github.tsukiinome.hma_ts.zygote.util.ZLUtils.getArgument

class PmsHookTarget29 : PmsHookTarget29N30() {
    override val TAG = "PmsHookTarget29"

    override fun load() {
        super.load()

        hooker.apply {
            hookBefore(
                pms::class.java.name,
                "filterAppAccessLPr",
                argumentCount = 5,
            ) { methodName, frame, hookData ->
                applyPackageHiding(
                    methodName,
                    hookData,
                    { frame.getArgument(2) as? Int },
                    { getPackageNameFromPackageSettings(frame.getArgument(1)) },
                    ::getPackagesForUidLocal,
                    true,
                )
            }
        }
    }
}
