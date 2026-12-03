package defpackage;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class di1 implements mzb {
    public final wm8 a;
    public static final ai0 b = new ai0("camerax.core.appConfig.cameraFactoryProvider", fe1.class, null);
    public static final ai0 c = new ai0("camerax.core.appConfig.deviceSurfaceManagerProvider", ib1.class, null);
    public static final ai0 d = new ai0("camerax.core.appConfig.useCaseConfigFactoryProvider", jb1.class, null);
    public static final ai0 e = new ai0("camerax.core.appConfig.cameraExecutor", Executor.class, null);
    public static final ai0 f = new ai0("camerax.core.appConfig.schedulerHandler", Handler.class, null);
    public static final ai0 g = new ai0("camerax.core.appConfig.minimumLoggingLevel", Integer.TYPE, null);
    public static final ai0 X = new ai0("camerax.core.appConfig.availableCamerasLimiter", pg1.class, null);
    public static final ai0 Y = new ai0("camerax.core.appConfig.cameraOpenRetryMaxTimeoutInMillisWhileResuming", Long.TYPE, null);
    public static final ai0 Z = new ai0("camerax.core.appConfig.cameraProviderInitRetryPolicy", xv9.class, null);
    public static final ai0 y1 = new ai0("camerax.core.appConfig.quirksSettings", ri9.class, null);
    public static final ai0 z1 = new ai0("camerax.core.appConfig.repeatingStreamForced", Boolean.TYPE, null);

    public di1(wm8 wm8Var) {
        this.a = wm8Var;
    }

    public final pg1 c() {
        return (pg1) this.a.a(X, null);
    }

    public final fe1 j() {
        return (fe1) this.a.a(b, null);
    }

    public final long k() {
        return ((Long) this.a.a(Y, -1L)).longValue();
    }

    public final ib1 l() {
        return (ib1) this.a.a(c, null);
    }

    @Override // defpackage.wl9
    public final s63 m() {
        return this.a;
    }

    public final jb1 n() {
        return (jb1) this.a.a(d, null);
    }
}
