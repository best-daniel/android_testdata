package defpackage;

import androidx.compose.runtime.Composer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fs3 {
    public static final fs3 a = new fs3();

    public final void a(hxa hxaVar, Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1565826668);
        int i2 = (qc5Var.g(hxaVar) ? 4 : 2) | i;
        int i3 = 0;
        if (qc5Var.V(i2 & 1, (i2 & 3) != 2)) {
            i48.b((ma5) hxaVar.b, (m44) hxaVar.d, xse.k(1163527043, new es3(hxaVar, i3), qc5Var), qc5Var, 384, 0);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new yl1(this, hxaVar, i, 29);
        }
    }
}
