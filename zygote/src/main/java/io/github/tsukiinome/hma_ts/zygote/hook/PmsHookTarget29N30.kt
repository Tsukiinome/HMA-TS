package io.github.tsukiinome.hma_ts.zygote.hook

import io.github.tsukiinome.hma_ts.zygote.util.ServiceUtils.getPackagesForUidLocal
import io.github.tsukiinome.hma_ts.zygote.util.ZLUtils.getArgument
import io.github.tsukiinome.hma_ts.zygote.util.ZygoteConstants.PACKAGE_MANAGER_SERVICE_CLASS

abstract class PmsHookTarget29N30 : PmsHookTargetBase() {

    override fun load() {
        hooker.apply {
            hookAfter(
                PACKAGE_MANAGER_SERVICE_CLASS,
                "getPackageInfoInternal",
            ) { methodName, frame, hookData ->
                applyPackageHiding(
                    methodName,
                    hookData,
                    { frame.getArgument(4) as? Int },
                    { frame.getArgument(1) as? String },
                    ::getPackagesForUidLocal,
                    null,
                )
            }

            hookAfter(
                PACKAGE_MANAGER_SERVICE_CLASS,
                "getApplicationInfoInternal",
            ) { methodName, frame, hookData ->
                applyPackageHiding(
                    methodName,
                    hookData,
                    { frame.getArgument(3) as? Int },
                    { frame.getArgument(1) as? String },
                    ::getPackagesForUidLocal,
                    null,
                )
            }
        }
    }
}
