package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public class em6 extends qm6 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public em6(dm6 dm6Var) {
        super(true);
        boolean z = true;
        O(dm6Var);
        Unsafe unsafe = b50.a;
        long j = qm6.a;
        xq2 xq2Var = (xq2) unsafe.getObjectVolatile(this, j);
        yq2 yq2Var = xq2Var instanceof yq2 ? (yq2) xq2Var : null;
        if (yq2Var == null) {
            z = false;
            break;
        }
        qm6 qm6VarK = yq2Var.k();
        while (!qm6VarK.H()) {
            xq2 xq2Var2 = (xq2) b50.a.getObjectVolatile(qm6VarK, j);
            yq2 yq2Var2 = xq2Var2 instanceof yq2 ? (yq2) xq2Var2 : null;
            if (yq2Var2 == null) {
                z = false;
                break;
            }
            qm6VarK = yq2Var2.k();
        }
        this.d = z;
    }

    @Override // defpackage.qm6
    public final boolean H() {
        return this.d;
    }

    @Override // defpackage.qm6
    public final boolean J() {
        return true;
    }

    public final void g0() {
        S(iic.a);
    }
}
