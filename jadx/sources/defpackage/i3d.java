package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i3d extends i0 implements k3d {
    public m0 a = k3d.U0;
    public q0 b;

    public i3d(int i, int i2, int i3, int i4) {
        a0 a0VarE;
        b0 b0Var = new b0(3);
        b0Var.d(g0.E(i));
        if (i3 == 0) {
            if (i4 != 0) {
                oq3.n("inconsistent k values");
                throw null;
            }
            b0Var.d(k3d.V0);
            a0VarE = g0.E(i2);
        } else {
            if (i3 <= i2 || i4 <= i3) {
                oq3.n("inconsistent k values");
                throw null;
            }
            b0Var.d(k3d.W0);
            b0 b0Var2 = new b0(3);
            b0Var2.d(g0.E(i2));
            b0Var2.d(g0.E(i3));
            b0Var2.d(g0.E(i4));
            an3 an3Var = new an3(b0Var2, 0);
            an3Var.d = -1;
            a0VarE = an3Var;
        }
        b0Var.d(a0VarE);
        an3 an3Var2 = new an3(b0Var, 0);
        an3Var2.d = -1;
        this.b = an3Var2;
    }

    @Override // defpackage.i0, defpackage.a0
    public final q0 c() {
        return new an3(this.a, this.b);
    }
}
