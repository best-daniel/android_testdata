package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class flb extends t08 implements oc4, ydc {
    public rn5 C1;
    public ko D1;
    public long E1;
    public float F1;
    public vv6 G1;
    public Double H1;
    public pi5 I1;

    @Override // defpackage.t08
    public final void T0() {
        pi5 pi5Var = this.I1;
        if (pi5Var != null) {
            ((zk) anf.k(this)).getGraphicsContext().a(pi5Var);
        }
        this.I1 = null;
    }

    @Override // defpackage.ydc
    public final Object o() {
        return pt2.Z;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    @Override // defpackage.oc4
    public final void w0(nw6 nw6Var) {
        si1 si1Var = nw6Var.a;
        Double dE = this.C1.e();
        ko koVarF = this.D1;
        if (koVarF == null) {
            koVarF = this.C1.f(si1Var.f(), si1Var.c(), nw6Var.getLayoutDirection());
            this.D1 = koVarF;
            this.E1 = si1Var.f();
            this.F1 = si1Var.c();
            this.G1 = nw6Var.getLayoutDirection();
            this.H1 = dE;
        } else {
            if (!d8b.a(this.E1, si1Var.f()) || this.F1 != si1Var.c() || this.G1 != nw6Var.getLayoutDirection() || !rg6.c(this.H1, dE)) {
                koVarF = null;
            }
            if (koVarF == null) {
                koVarF = this.C1.f(si1Var.f(), si1Var.c(), nw6Var.getLayoutDirection());
                this.D1 = koVarF;
                this.E1 = si1Var.f();
                this.F1 = si1Var.c();
                this.G1 = nw6Var.getLayoutDirection();
                this.H1 = dE;
            }
        }
        b20 b20Var = si1Var.b;
        long jL = b20Var.L();
        b20Var.B().i();
        try {
            ((h9d) b20Var.a).m(koVarF, 1);
            nw6Var.a();
            ch0.u(b20Var, jL);
            pi5 pi5Var = this.I1;
            if (pi5Var != null) {
                zid.c(nw6Var, pi5Var);
            }
        } catch (Throwable th) {
            ch0.u(b20Var, jL);
            throw th;
        }
    }
}
