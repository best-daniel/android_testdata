package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dq8 extends t08 implements dw6 {
    public float C1;
    public float D1;
    public float E1;
    public float F1;
    public boolean G1;

    @Override // defpackage.dw6
    public final ks7 d(ls7 ls7Var, fs7 fs7Var, long j) {
        int iZ0 = ls7Var.z0(this.E1) + ls7Var.z0(this.C1);
        int iZ1 = ls7Var.z0(this.F1) + ls7Var.z0(this.D1);
        p09 p09VarZ = fs7Var.z(dd3.i(-iZ0, j, -iZ1));
        return ls7Var.w(dd3.g(p09VarZ.a + iZ0, j), dd3.f(p09VarZ.b + iZ1, j), cn4.a, new e86(29, this, p09VarZ));
    }
}
