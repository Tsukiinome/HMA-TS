package io.github.tsukiinome.hma_ts.zygote.service

import android.annotation.SuppressLint
import android.content.pm.IPackageManager
import android.os.Looper
import io.github.tsukiinome.hma_ts.zygote.util.Logcat.logD
import io.github.tsukiinome.hma_ts.zygote.util.Logcat.logE
import io.github.tsukiinome.hma_ts.zygote.util.Logcat.logI
import io.github.tsukiinome.hma_ts.zygote.util.Logcat.logV
import io.github.tsukiinome.hma_ts.zygote.util.ServiceUtils.waitForService
import io.github.tsukiinome.hma_ts.zygote.util.ZygoteConstants.PACKAGE_MANAGER_NATIVE_SERVICE
import io.github.tsukiinome.hma_ts.zygote.util.ZygoteConstants.PACKAGE_MANAGER_SERVICE
import io.github.tsukiinome.hma_ts.zygote.util.ZygoteConstants.SYSTEM_SERVER_CLASS
import kotlin.concurrent.thread

@SuppressLint("PrivateApi")
object SystemServerHook {
    private const val TAG = "SystemServerHook"

    @Volatile
    lateinit var classLoader: ClassLoader

    @JvmStatic
    fun init() {
        logI(TAG) { "Trying to invoke universal mode" }

        thread {
            while (!this::classLoader.isInitialized) {
                try {
                    Looper.getMainLooper()?.thread?.contextClassLoader?.apply {
                        loadClass(SYSTEM_SERVER_CLASS)

                        classLoader = this
                        logV(TAG) { "Class loader found: $classLoader" }

                        break
                    }

                    Thread.sleep(100)
                } catch (_: Throwable) {}
            }

            logI(TAG) { "Eureka!" }

            val pms = waitForService(PACKAGE_MANAGER_SERVICE) as IPackageManager
            val pmn = waitForService(PACKAGE_MANAGER_NATIVE_SERVICE)
            logD(TAG) { "Got pms: $pms, $pmn" }

            try {
                UserService.register(pms, pmn)
                logI(TAG) { "User service started" }
            } catch (cause: Throwable) {
                logE(TAG, cause) { "System service crashed" }
            }
        }
    }
}
