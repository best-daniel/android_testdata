package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d2f {
    public static double b(wr6 wr6Var, wr6 wr6Var2) {
        return (Math.max(wr6Var.c(), wr6Var2.c()) + 0.05d) / (Math.min(wr6Var.c(), wr6Var2.c()) + 0.05d);
    }

    public static String c(sd1 sd1Var, Integer num) {
        if (num == null) {
            return null;
        }
        if (num.intValue() == 1) {
            te1.a("0");
            gf1 gf1VarB = sd1.b(sd1Var, "0");
            CameraCharacteristics.Key key = CameraCharacteristics.LENS_FACING;
            key.getClass();
            Integer num2 = (Integer) ((ya1) gf1VarB).d(key);
            if (num2 != null && num2.intValue() == 1) {
                return "1";
            }
            return null;
        }
        if (num.intValue() != 0) {
            return null;
        }
        te1.a("1");
        gf1 gf1VarB2 = sd1.b(sd1Var, "1");
        CameraCharacteristics.Key key2 = CameraCharacteristics.LENS_FACING;
        key2.getClass();
        Integer num3 = (Integer) ((ya1) gf1VarB2).d(key2);
        if (num3 != null && num3.intValue() == 0) {
            return "0";
        }
        return null;
    }

    public static final Modifier d(Modifier modifier, boolean z, r58 r58Var) {
        return modifier.e(z ? new q55(r58Var) : r08.b);
    }

    public static wr6 e(double d, long j) {
        return new wr6(((j >> 16) & 255) / 255.0d, ((j >> 8) & 255) / 255.0d, (j & 255) / 255.0d, d);
    }

    public abstract Object a();

    public abstract d2f f(String str, Function1 function1);
}
