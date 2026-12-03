package defpackage;

import android.util.Size;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public interface a46 extends wl9 {
    public static final ai0 E = new ai0("camerax.core.imageOutput.targetAspectRatio", e50.class, null);
    public static final ai0 F;
    public static final ai0 G;
    public static final ai0 H;
    public static final ai0 I;
    public static final ai0 J;
    public static final ai0 K;
    public static final ai0 L;
    public static final ai0 M;
    public static final ai0 N;

    static {
        Class cls = Integer.TYPE;
        F = new ai0("camerax.core.imageOutput.targetRotation", cls, null);
        G = new ai0("camerax.core.imageOutput.appTargetRotation", cls, null);
        H = new ai0("camerax.core.imageOutput.mirrorMode", cls, null);
        I = new ai0("camerax.core.imageOutput.targetResolution", Size.class, null);
        J = new ai0("camerax.core.imageOutput.defaultResolution", Size.class, null);
        K = new ai0("camerax.core.imageOutput.maxResolution", Size.class, null);
        L = new ai0("camerax.core.imageOutput.supportedResolutions", List.class, null);
        M = new ai0("camerax.core.imageOutput.resolutionSelector", wt9.class, null);
        N = new ai0("camerax.core.imageOutput.customOrderedResolutions", List.class, null);
    }

    static void C(a46 a46Var) {
        boolean zH = a46Var.h(E);
        boolean z = ((Size) a46Var.a(I, null)) != null;
        if (zH && z) {
            oq3.n("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        } else if (((wt9) a46Var.a(M, null)) != null) {
            if (zH || z) {
                oq3.n("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }

    default int D(int i) {
        return ((Integer) a(F, Integer.valueOf(i))).intValue();
    }
}
