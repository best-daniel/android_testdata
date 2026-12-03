package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gs extends t08 implements dw6 {
    public ls C1;
    public uv6 D1;
    public pa6 E1;
    public final ot2 F1 = new ot2(mof.g, new pa6(0));
    public ekb G1;

    public gs(ls lsVar) {
        this.C1 = lsVar;
    }

    @Override // defpackage.t08
    public final void S0() {
        this.C1.e.add(this);
    }

    @Override // defpackage.t08
    public final void T0() {
        this.C1.e.remove(this);
        this.D1 = null;
        this.E1 = null;
        this.G1 = null;
        pa6 pa6Var = new pa6(0L);
        ot2 ot2Var = this.F1;
        ot2Var.b = null;
        ot2Var.f = pa6Var;
    }

    @Override // defpackage.dw6
    public final ks7 d(ls7 ls7Var, fs7 fs7Var, long j) {
        fs7Var.getClass();
        p09 p09VarZ = fs7Var.z(j);
        return ls7Var.w(p09VarZ.Y(), p09VarZ.U(), cn4.a, new o1(2, this, p09VarZ));
    }
}
