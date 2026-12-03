package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hq8 extends t08 implements dw6 {
    public eq8 C1;

    @Override // defpackage.dw6
    public final ks7 d(ls7 ls7Var, fs7 fs7Var, long j) {
        float fB = this.C1.b(ls7Var.getLayoutDirection());
        float fD = this.C1.d();
        float fC = this.C1.c(ls7Var.getLayoutDirection());
        float fA = this.C1.a();
        if (!((ja4.a(fB, 0.0f) >= 0) & (ja4.a(fD, 0.0f) >= 0) & (ja4.a(fC, 0.0f) >= 0) & (ja4.a(fA, 0.0f) >= 0))) {
            m86.a("Padding must be non-negative");
        }
        int iZ0 = ls7Var.z0(fB);
        int iZ1 = ls7Var.z0(fC) + iZ0;
        int iZ2 = ls7Var.z0(fD);
        int iZ3 = ls7Var.z0(fA) + iZ2;
        p09 p09VarZ = fs7Var.z(dd3.i(-iZ1, j, -iZ3));
        return ls7Var.w(dd3.g(p09VarZ.a + iZ1, j), dd3.f(p09VarZ.b + iZ3, j), cn4.a, new vs1(p09VarZ, iZ0, iZ2, 5));
    }
}
