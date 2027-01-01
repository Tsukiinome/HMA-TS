package io.github.tsukiinome.hma_ts.zygote.service

import android.annotation.SuppressLint
import android.content.pm.IPackageManager
import android.os.Build
import android.os.Looper
import io.github.tsukiinome.hma_ts.zygote.util.Logcat.logD
import io.github.tsukiinome.hma_ts.zygote.util.Logcat.logE
import io.github.tsukiinome.hma_ts.zygote.util.Logcat.logI
import io.github.tsukiinome.hma_ts.zygote.util.ServiceUtils.waitForService
import io.github.tsukiinome.hma_ts.zygote.util.ZLUtils.callStaticMethod
import io.github.tsukiinome.hma_ts.zygote.util.ZygoteConstants.PACKAGE_MANAGER_NATIVE_SERVICE
import io.github.tsukiinome.hma_ts.zygote.util.ZygoteConstants.PACKAGE_MANAGER_SERVICE
import io.github.tsukiinome.hma_ts.zygote.util.ZygoteConstants.SYSTEM_SERVER_CLASS
import io.github.tsukiinome.hma_ts.zygote.util.ZygoteConstants.ZYGOTE_INIT_CLASS
import kotlin.concurrent.thread

@SuppressLint("PrivateApi")
object SystemServerHook {
    private const val TAG = "SystemServerHook"

    @Volatile
    lateinit var classLoader: ClassLoader

    private fun onSystemServer() {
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

    @JvmStatic
    fun init() {
        thread {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                logI(TAG) { "Trying to invoke 12+ mode" }

                try {
                    val loader = callStaticMethod(
                        Class.forName(ZYGOTE_INIT_CLASS),
                        "getOrCreateSystemServerClassLoader"
                    )

                    classLoader = loader as ClassLoader
                } catch (cause: Throwable) {
                    logE(TAG, cause) { "An exception occurred while trying 12+ mode" }
                    // falls back to 11- mode
                }
            }

            if (!this::classLoader.isInitialized) {
                var count = 0

                logI(TAG) { "Trying to invoke 11- mode" }

                while (!this::classLoader.isInitialized && count++ < 100) {
                    try {
                        Looper.getMainLooper()?.thread?.contextClassLoader?.apply {
                            loadClass(SYSTEM_SERVER_CLASS)

                            classLoader = this

                            break
                        }
                    } catch (_: Throwable) {}

                    Thread.sleep(100)
                }
            }

            if (this::classLoader.isInitialized) {
                onSystemServer()
            } else {
                logE(TAG) { "Class loader finder failed!!!" }
            }
        }
    }
}
