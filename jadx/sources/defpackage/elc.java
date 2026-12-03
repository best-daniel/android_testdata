package defpackage;

import android.util.Range;
import android.util.Size;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public interface elc extends mzb, w36 {
    public static final ai0 a0 = new ai0("camerax.core.useCase.defaultSessionConfig", txa.class, null);
    public static final ai0 b0 = new ai0("camerax.core.useCase.defaultCaptureConfig", xi1.class, null);
    public static final ai0 c0 = new ai0("camerax.core.useCase.sessionConfigUnpacker", uh1.class, null);
    public static final ai0 d0 = new ai0("camerax.core.useCase.captureConfigUnpacker", th1.class, null);
    public static final ai0 e0;
    public static final ai0 f0;
    public static final ai0 g0;
    public static final ai0 h0;
    public static final ai0 i0;
    public static final ai0 j0;
    public static final ai0 k0;
    public static final ai0 l0;
    public static final ai0 m0;
    public static final ai0 n0;
    public static final ai0 o0;
    public static final ai0 p0;
    public static final ai0 q0;

    static {
        Class cls = Integer.TYPE;
        e0 = new ai0("camerax.core.useCase.surfaceOccupancyPriority", cls, null);
        f0 = new ai0("camerax.core.useCase.sessionType", cls, null);
        g0 = new ai0("camerax.core.useCase.targetFrameRate", Range.class, null);
        h0 = new ai0("camerax.core.useCase.isStrictFrameRateRequired", Boolean.class, null);
        i0 = new ai0("camerax.core.useCase.resolutionToMaxFrameRate", Map.class, null);
        Class cls2 = Boolean.TYPE;
        j0 = new ai0("camerax.core.useCase.zslDisabled", cls2, null);
        k0 = new ai0("camerax.core.useCase.highResolutionDisabled", cls2, null);
        l0 = new ai0("camerax.core.useCase.captureType", glc.class, null);
        m0 = new ai0("camerax.core.useCase.previewStabilizationMode", cls, null);
        n0 = new ai0("camerax.core.useCase.videoStabilizationMode", cls, null);
        o0 = new ai0("camerax.core.useCase.isVideoQualitySelectorDefault", Boolean.class, null);
        p0 = new ai0("camerax.core.useCase.takePictureManagerProvider", clc.class, null);
        q0 = new ai0("camerax.core.useCase.streamUseCase", ynb.class, null);
    }

    default ynb t() {
        ynb ynbVar = (ynb) a(q0, ynb.DEFAULT);
        Objects.requireNonNull(ynbVar);
        return ynbVar;
    }

    default glc u() {
        return (glc) d(l0);
    }

    default int v() {
        return ((Integer) a(n0, 0)).intValue();
    }

    default int x(Size size) {
        Map map = (Map) a(i0, null);
        if (map == null || !map.containsKey(size)) {
            return Integer.MAX_VALUE;
        }
        Integer num = (Integer) map.get(size);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    default int y() {
        return ((Integer) a(m0, 0)).intValue();
    }
}
