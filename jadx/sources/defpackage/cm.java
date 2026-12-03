package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cm {
    public static final float a = (25.0f * 2.0f) / 2.4142137f;

    public static final void a(sh8 sh8Var, Modifier modifier, long j, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1776202187);
        int i3 = (qc5Var.g(sh8Var) ? 4 : 2) | i | (qc5Var.g(modifier) ? 32 : 16) | 128;
        if (qc5Var.V(i3 & 1, (i3 & 147) != 146)) {
            qc5Var.a0();
            if ((i & 1) == 0 || qc5Var.D()) {
                i2 = i3 & (-897);
                j = 9205357640488583168L;
            } else {
                qc5Var.Y();
                i2 = i3 & (-897);
            }
            qc5Var.r();
            int i4 = i2 & 14;
            boolean z = i4 == 4;
            Object objS = qc5Var.S();
            if (z || objS == s43.a) {
                objS = new y1(sh8Var, 5);
                qc5Var.o0(objS);
            }
            mwc.a(sh8Var, mm5.b, xse.k(-1653527038, new yl(j, sta.b(modifier, false, (Function1) objS)), qc5Var), qc5Var, i4 | 432);
        } else {
            qc5Var.Y();
        }
        long j2 = j;
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new zl(sh8Var, modifier, j2, i);
        }
    }

    public static final void b(Modifier modifier, Composer composer, int i, int i2) {
        int i3;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(694251107);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = (qc5Var.g(modifier) ? 4 : 2) | i;
        }
        int i5 = 0;
        if (qc5Var.V(i3 & 1, (i3 & 3) != 2)) {
            if (i4 != 0) {
                modifier = r08.b;
            }
            i1f.a(qc5Var, xye.c(m8b.m(modifier, a, 25.0f), new bm(((w5c) qc5Var.k(x5c.a)).a, i5)));
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new am(modifier, i, i2);
        }
    }
}
