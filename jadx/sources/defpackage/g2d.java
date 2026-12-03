package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g2d extends t08 implements dw6 {
    public t74 C1;
    public boolean D1;
    public bb5 E1;

    @Override // defpackage.dw6
    public final ks7 d(ls7 ls7Var, fs7 fs7Var, long j) {
        t74 t74Var = this.C1;
        t74 t74Var2 = t74.a;
        int iJ = t74Var != t74Var2 ? 0 : bd3.j(j);
        t74 t74Var3 = this.C1;
        t74 t74Var4 = t74.b;
        p09 p09VarZ = fs7Var.z(dd3.a(iJ, (this.C1 == t74Var2 || !this.D1) ? bd3.h(j) : Integer.MAX_VALUE, t74Var3 == t74Var4 ? bd3.i(j) : 0, (this.C1 == t74Var4 || !this.D1) ? bd3.g(j) : Integer.MAX_VALUE));
        int iD = pj1.d(p09VarZ.a, bd3.j(j), bd3.h(j));
        int iD2 = pj1.d(p09VarZ.b, bd3.i(j), bd3.g(j));
        return ls7Var.w(iD, iD2, cn4.a, new b72(this, iD, p09VarZ, iD2, ls7Var));
    }
}
