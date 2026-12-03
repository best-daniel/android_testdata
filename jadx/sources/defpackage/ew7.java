package defpackage;

import androidx.compose.runtime.Composer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ew7 implements bb5 {
    public final /* synthetic */ xv7 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ z23 c;

    public ew7(xv7 xv7Var, boolean z, z23 z23Var) {
        this.a = xv7Var;
        this.b = z;
        this.c = z23Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        Composer composer = (Composer) obj;
        int iIntValue = ((Number) obj2).intValue();
        int i = 1;
        qc5 qc5Var = (qc5) composer;
        if (qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
            qc5Var.e0(-864293207);
            qc5Var.q(false);
            nf4 nf4Var = be3.a;
            boolean z = this.b;
            xv7 xv7Var = this.a;
            jjf.a(nf4Var.a(new qv2(z ? xv7Var.a : xv7Var.d)), xse.k(-893579015, new es3(this.c, i), qc5Var), qc5Var, 56);
            qc5Var.e0(-863072055);
            qc5Var.q(false);
        } else {
            qc5Var.Y();
        }
        return iic.a;
    }
}
