package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hg6 extends lg6 {
    public kg6 D1;
    public boolean E1;

    @Override // defpackage.lg6
    public final long a1(fs7 fs7Var, long j) {
        int iR = this.D1 == kg6.a ? fs7Var.R(bd3.h(j)) : fs7Var.b(bd3.h(j));
        if (iR < 0) {
            iR = 0;
        }
        if (iR < 0) {
            q86.a("height must be >= 0");
        }
        return dd3.h(0, Integer.MAX_VALUE, iR, iR);
    }

    @Override // defpackage.lg6
    public final boolean b1() {
        return this.E1;
    }

    @Override // defpackage.lg6, defpackage.dw6
    public final int e0(nl7 nl7Var, fs7 fs7Var, int i) {
        return this.D1 == kg6.a ? fs7Var.R(i) : fs7Var.b(i);
    }

    @Override // defpackage.lg6, defpackage.dw6
    public final int o0(nl7 nl7Var, fs7 fs7Var, int i) {
        return this.D1 == kg6.a ? fs7Var.R(i) : fs7Var.b(i);
    }
}
