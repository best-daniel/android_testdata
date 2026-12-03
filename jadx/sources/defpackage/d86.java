package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d86 {
    public final d78 a = new d78(new b86[16]);
    public final y68 b = j.f(Boolean.FALSE);
    public long c = Long.MIN_VALUE;
    public final y68 d = j.f(Boolean.TRUE);

    public final void a(Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-318043801);
        int i2 = (qc5Var.i(this) ? 4 : 2) | i;
        int i3 = 1;
        if (qc5Var.V(i2 & 1, (i2 & 3) != 2)) {
            Object objS = qc5Var.S();
            jf3 jf3Var = null;
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                objS = j.f(null);
                qc5Var.o0(objS);
            }
            y68 y68Var = (y68) objS;
            if (((Boolean) ((tbb) this.d).getValue()).booleanValue() || ((Boolean) ((tbb) this.b).getValue()).booleanValue()) {
                qc5Var.e0(-144841960);
                boolean zI = qc5Var.i(this);
                Object objS2 = qc5Var.S();
                if (zI || objS2 == j48Var) {
                    objS2 = new er5(y68Var, this, jf3Var, 5);
                    qc5Var.o0(objS2);
                }
                xze.f((bb5) objS2, qc5Var, this);
                qc5Var.q(false);
            } else {
                qc5Var.e0(-143455237);
                qc5Var.q(false);
            }
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new cs5(this, i, i3);
        }
    }
}
