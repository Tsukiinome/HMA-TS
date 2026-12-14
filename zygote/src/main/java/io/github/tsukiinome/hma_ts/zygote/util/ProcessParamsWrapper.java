package io.github.tsukiinome.hma_ts.zygote.util;

import io.github.tsukiinome.hma_ts.zygote.service.SystemServerHook;
import io.github.tsukiinome.hma_ts.zygote.util.psp_wrappers.Android17Q3Wrapper;
import io.github.tsukiinome.hma_ts.zygote.util.psp_wrappers.Android18Wrapper;
import io.github.tsukiinome.hma_ts.zygote.util.psp_wrappers.BaseWrapper;

/**
 * Google added ProcessParams as a replacement for params of
 * the ZygoteProcess.start() in Android 17 QPR3 Beta 1,
 * but renamed it to ProcessStartParams in Android 18.
 * </br></br>
 * This class is created to keep the similar code while
 * proxying the methods to the old/new type of instances.
 */
public abstract class ProcessParamsWrapper {
    private static final boolean useNewClass;

    static {
        boolean isNewClass = false;
        try {
            SystemServerHook.classLoader.loadClass("android.os.ProcessStartParams");
            isNewClass = true;
        } catch (Throwable ignored) {}

        useNewClass = isNewClass;
    }

    public static BaseWrapper wrap(Object processParamsObj) {
        return useNewClass
                ? new Android18Wrapper(processParamsObj)
                : new Android17Q3Wrapper(processParamsObj);
    }
}
