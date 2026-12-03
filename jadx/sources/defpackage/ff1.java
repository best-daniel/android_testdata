package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ff1 {
    public static final /* synthetic */ ff1 a = new ff1();
    public static final int[] b;

    static {
        HashMap map = yx7.c;
        idf.b(yo9.a(lh1.class), "androidx.camera.camera2.pipe.scalar.streamConfigurationMap");
        idf.b(yo9.a(kf1.class), "androidx.camera.camera2.pipe.scalar.multiResolutionStreamConfigurationMap");
        idf.b(yo9.a(ad1.class), "androidx.camera.camera2.pipe.request.availableColorSpaceProfilesMap");
        b = new int[0];
    }

    public static boolean a(gf1 gf1Var) {
        gf1Var.getClass();
        CameraCharacteristics.Key key = CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE;
        key.getClass();
        ya1 ya1Var = (ya1) gf1Var;
        Float f = (Float) ya1Var.d(key);
        if (f == null) {
            CameraCharacteristics.Key key2 = CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES;
            key2.getClass();
            int[] iArr = (int[]) ya1Var.d(key2);
            if (iArr == null) {
                return false;
            }
            if (!x40.h(iArr, 1) && !x40.h(iArr, 2) && !x40.h(iArr, 4) && !x40.h(iArr, 3)) {
                return false;
            }
        } else if (f.floatValue() <= 0.0f) {
            return false;
        }
        return true;
    }

    public static boolean b(gf1 gf1Var) {
        gf1Var.getClass();
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        gf1.o.getClass();
        CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES;
        key.getClass();
        int[] iArr = (int[]) ((ya1) gf1Var).d(key);
        if (iArr == null) {
            iArr = b;
        }
        return x40.h(iArr, 2);
    }

    public static boolean c(gf1 gf1Var) {
        gf1Var.getClass();
        CameraCharacteristics.Key key = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
        key.getClass();
        Integer num = (Integer) ((ya1) gf1Var).d(key);
        return num != null && num.intValue() == 2;
    }
}
