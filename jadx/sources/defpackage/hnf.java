package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hnf {
    public static Boolean a;
    public static Boolean b;
    public static Boolean c;
    public static Boolean d;

    public static final void a(z80 z80Var, Composer composer, int i) {
        int i2;
        nr4 nr4Var = z80Var.c;
        iz2 iz2Var = z80Var.a;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1465676141);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var.g(z80Var) : qc5Var.i(z80Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (qc5Var.V(i2 & 1, (i2 & 3) != 2)) {
            r03 r03Var = (r03) iz2Var.b.get("when");
            ay2 ay2VarD = r03Var != null ? r03Var.d() : null;
            boolean zA = ay2VarD != null ? ay2VarD.a(nr4Var) : true;
            Modifier modifier = z80Var.f;
            r28 r28Var = ipb.a;
            Modifier modifierA = rg6.a(modifier.e(ipb.d(z80Var.b, nr4Var, z80Var.d.c, null, null, null, null, null, null, qc5Var, 0, 1016)).e(m8b.c), zA ? 1.0f : 0.0f);
            js7 js7VarC = my0.c(mm5.e, false);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierA);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(l43.f, qc5Var, js7VarC);
            bjf.j(l43.e, qc5Var, gx8VarM);
            bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
            bjf.i(qc5Var, l43.h);
            bjf.j(l43.d, qc5Var, modifierF);
            tsf.X.o(iz2Var.e, qc5Var, 48);
            qc5Var.q(true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g5b(z80Var, i, 8);
        }
    }

    public static boolean b(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (a == null) {
            a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        Boolean boolValueOf = b;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
            b = boolValueOf;
        }
        return boolValueOf.booleanValue() && Build.VERSION.SDK_INT >= 30;
    }

    public static void c(int i) {
        boolean z = true;
        if (i != 100 && i != 102 && i != 104) {
            if (i == 105) {
                i = 105;
            } else {
                z = false;
            }
        }
        brf.c(z, "priority %d must be a Priority.PRIORITY_* constant", Integer.valueOf(i));
    }

    public static String d(int i) {
        if (i == 100) {
            return "HIGH_ACCURACY";
        }
        if (i == 102) {
            return "BALANCED_POWER_ACCURACY";
        }
        if (i == 104) {
            return "LOW_POWER";
        }
        if (i == 105) {
            return "PASSIVE";
        }
        g8a.b();
        return null;
    }
}
