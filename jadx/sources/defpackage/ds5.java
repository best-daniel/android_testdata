package defpackage;

import android.app.Activity;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ds5 {
    public static final long a = tcf.d(4280032286L);
    public static final /* synthetic */ int b = 0;

    public static final void a(a06 a06Var, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1551720335);
        int i3 = (qc5Var.i(a06Var) ? 32 : 16) | i;
        if (qc5Var.V(i3 & 1, (i3 & 19) != 18)) {
            fs0 fs0Var = mm5.a;
            xy0 xy0Var = xy0.a;
            r08 r08Var = r08.b;
            Modifier modifierA = xy0Var.a(r08Var, fs0Var);
            WeakHashMap weakHashMap = s0d.x;
            Modifier modifierL = m8b.l(xbf.h(wof.e(modifierA, new fic(xlf.c(qc5Var).m, xlf.c(qc5Var).b)), 4.0f), 48.0f);
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                objS = new s58();
                qc5Var.o0(objS);
            }
            Modifier modifierC = n5e.c(modifierL, (r58) objS, null, false, new ex9(0), a06Var, 12);
            Object objS2 = qc5Var.S();
            if (objS2 == j48Var) {
                objS2 = new gh5(6);
                qc5Var.o0(objS2);
            }
            Modifier modifierB = sta.b(modifierC, false, (Function1) objS2);
            fs0 fs0Var2 = mm5.e;
            js7 js7VarC = my0.c(fs0Var2, false);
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
            nr nrVar = l43.f;
            bjf.j(nrVar, qc5Var, js7VarC);
            nr nrVar2 = l43.e;
            bjf.j(nrVar2, qc5Var, gx8VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            nr nrVar3 = l43.g;
            bjf.j(nrVar3, qc5Var, numValueOf);
            e43 e43Var = l43.h;
            bjf.i(qc5Var, e43Var);
            nr nrVar4 = l43.d;
            bjf.j(nrVar4, qc5Var, modifierF);
            Modifier modifierL2 = m8b.l(r08Var, 32.0f);
            p1a p1aVar = q1a.a;
            Modifier modifierB2 = dmd.b(modifierL2, a, p1aVar);
            long j = qv2.e;
            Modifier modifierC2 = pxe.c(modifierB2, 1.0f, j, p1aVar);
            js7 js7VarC2 = my0.c(fs0Var2, false);
            int iHashCode2 = Long.hashCode(qc5Var.T);
            gx8 gx8VarM2 = qc5Var.m();
            Modifier modifierF2 = gjf.f(qc5Var, modifierC2);
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(nrVar, qc5Var, js7VarC2);
            bjf.j(nrVar2, qc5Var, gx8VarM2);
            ih1.o(iHashCode2, qc5Var, nrVar3, qc5Var, e43Var);
            bjf.j(nrVar4, qc5Var, modifierF2);
            i2 = 0;
            w50.a.a("chat-icon-close", m8b.l(r08Var, 16.0f), new qv2(j), null, null, qc5Var, 197046, 24);
            qc5Var.q(true);
            qc5Var.q(true);
        } else {
            i2 = 0;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new cs5(a06Var, i, i2);
        }
    }

    public static final void b(Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(140429781);
        if (qc5Var.V(i & 1, i != 0)) {
            es5 es5VarA = fs5.a();
            Modifier modifierL = es5VarA != null ? m8b.c : m8b.l(r08.b, 0.0f);
            js7 js7VarC = my0.c(mm5.a, false);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierL);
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
            uz4 uz4Var = m8b.c;
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                objS = new gh5(4);
                qc5Var.o0(objS);
            }
            Function1 function1 = (Function1) objS;
            Object objS2 = qc5Var.S();
            if (objS2 == j48Var) {
                objS2 = new gh5(5);
                qc5Var.o0(objS2);
            }
            bc3.b(function1, uz4Var, null, (Function1) objS2, null, qc5Var, 3126, 20);
            if (es5VarA != null) {
                qc5Var.e0(648800999);
                qc5Var.c0(-1502906071, es5VarA);
                c(es5VarA, qc5Var, 6);
                qc5Var.q(false);
            } else {
                qc5Var.e0(654596263);
            }
            qc5Var.q(false);
            qc5Var.q(true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new uj3(i, 6);
        }
    }

    public static final void c(es5 es5Var, Composer composer, int i) {
        a06 a06Var = es5Var.c;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-201614532);
        int i2 = (qc5Var.i(es5Var) ? 32 : 16) | i;
        if (qc5Var.V(i2 & 1, (i2 & 19) != 18)) {
            Activity activity = (Activity) qc5Var.k(se7.a);
            a(a06Var, qc5Var, 6);
            w2f.a(qc5Var, 0);
            fte.a(false, a06Var, qc5Var, 0, 1);
            boolean zI = qc5Var.i(activity);
            Object objS = qc5Var.S();
            if (zI || objS == s43.a) {
                objS = new ze2(activity, 27);
                qc5Var.o0(objS);
            }
            xze.c(activity, (Function1) objS, qc5Var);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new e2d(es5Var, i);
        }
    }
}
