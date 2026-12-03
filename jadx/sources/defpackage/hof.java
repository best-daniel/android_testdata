package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hof {
    public static final void a(List list, wg wgVar, eq8 eq8Var, Modifier modifier, Composer composer, int i) {
        Modifier modifier2;
        list.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1657820033);
        int i2 = i | (qc5Var.g(list) ? 4 : 2) | (qc5Var.d(0.71794873f) ? 256 : 128) | (qc5Var.i(wgVar) ? 16384 : 8192) | (qc5Var.g(eq8Var) ? 131072 : 65536) | 1572864;
        if (qc5Var.V(i2 & 1, (599187 & i2) != 599186)) {
            vv6 vv6Var = vv6.a;
            float fC = xbf.c(eq8Var, vv6Var) + xbf.d(eq8Var, vv6Var);
            float f = (342.0f + fC) * 0.71794873f;
            r08 r08Var = r08.b;
            Modifier modifierB = acf.b(r08Var);
            boolean zD = qc5Var.d(fC) | qc5Var.d(f);
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (zD || objS == j48Var) {
                objS = new jq8(fC, f);
                qc5Var.o0(objS);
            }
            js7 js7Var = (js7) objS;
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierB);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(l43.f, qc5Var, js7Var);
            bjf.j(l43.e, qc5Var, gx8VarM);
            bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
            bjf.i(qc5Var, l43.h);
            bjf.j(l43.d, qc5Var, modifierF);
            Object objS2 = qc5Var.S();
            int i3 = 20;
            if (objS2 == j48Var) {
                objS2 = new nj8(i3);
                qc5Var.o0(objS2);
            }
            sd6.a((Function1) objS2, xse.k(-1970145114, new ig(i3, list, wgVar, eq8Var), qc5Var), qc5Var, 54);
            qc5Var.q(true);
            modifier2 = r08Var;
        } else {
            qc5Var.Y();
            modifier2 = modifier;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new gg(list, wgVar, eq8Var, modifier2, i, 16);
        }
    }

    public static final int b(long j, long j2) {
        boolean zE = e(j);
        if (zE != e(j2)) {
            return zE ? -1 : 1;
        }
        int iSignum = (int) Math.signum(c(j) - c(j2));
        if (Math.min(c(j), c(j2)) >= 0.0f && d(j) != d(j2)) {
            return d(j) ? -1 : 1;
        }
        return iSignum;
    }

    public static final float c(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final boolean d(long j) {
        return (j & 2) != 0;
    }

    public static final boolean e(long j) {
        return (j & 1) != 0;
    }

    public static boolean f(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
