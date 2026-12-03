package defpackage;

import android.view.View;
import android.view.ViewParent;
import androidx.compose.ui.Modifier;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class acf {
    public static final Modifier a(Modifier modifier, e3b e3bVar) {
        return w2f.g(modifier, 0.0f, 0.0f, e3bVar, 518143);
    }

    public static final Modifier b(Modifier modifier) {
        return w2f.g(modifier, 0.0f, 0.0f, null, 520191);
    }

    public static hkf c(int i) {
        if (i != 0) {
            return i != 1 ? new r1a() : new gm3();
        }
        return new r1a();
    }

    public static long d(int i, int i2, int i3, int i4) {
        return (((long) (i2 & 32767)) << 15) | ((long) (i & 32767)) | (((long) (i3 & 32767)) << 30) | (((long) (i4 & 32767)) << 45) | Long.MIN_VALUE;
    }

    public static Modifier e(Modifier modifier, ir8 ir8Var, zh zhVar, se3 se3Var, float f, wu0 wu0Var, int i) {
        if ((i & 4) != 0) {
            zhVar = mm5.e;
        }
        zh zhVar2 = zhVar;
        if ((i & 16) != 0) {
            f = 1.0f;
        }
        return modifier.e(new jr8(ir8Var, zhVar2, se3Var, f, wu0Var));
    }

    public static void f(View view, kr7 kr7Var) {
        ok4 ok4Var = kr7Var.a.b;
        if (ok4Var == null || !ok4Var.a) {
            return;
        }
        float elevation = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            WeakHashMap weakHashMap = rsc.a;
            elevation += ((View) parent).getElevation();
        }
        jr7 jr7Var = kr7Var.a;
        if (jr7Var.l != elevation) {
            jr7Var.l = elevation;
            kr7Var.j();
        }
    }
}
