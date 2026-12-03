package defpackage;

import androidx.compose.runtime.Composer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hv3 implements ada {
    public static final hv3 a = new hv3();

    @Override // defpackage.ada
    public final void a(z23 z23Var, z23 z23Var2, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1130375459);
        if ((i & 112) == 0) {
            i2 = (qc5Var.g(z23Var2) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 81) == 16 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            z23Var2.invoke(qc5Var, Integer.valueOf((i2 >> 3) & 14));
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU == null) {
            return;
        }
        sm9VarU.d = new lp(this, z23Var, z23Var2, i, 2);
    }

    @Override // defpackage.ada
    public final void b(hp hpVar) {
        hpVar.getClass();
    }
}
