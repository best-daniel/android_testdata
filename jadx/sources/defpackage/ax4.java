package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ax4 extends i0 {
    public int a;
    public byte[] b;
    public byte[] c;
    public byte[] d;
    public cx4 e;

    public static ax4 l(q0 q0Var) {
        cx4 cx4Var = null;
        if (q0Var != null) {
            t0 t0VarX = t0.x(q0Var);
            ax4 ax4Var = new ax4();
            int iB = g0.v(t0VarX.y(0)).B();
            ax4Var.a = iB;
            if (iB == 0) {
                ax4Var.b = hrd.e(n0.v(t0VarX.y(1)).a);
                ax4Var.c = hrd.e(n0.v(t0VarX.y(2)).a);
                ax4Var.d = hrd.e(n0.v(t0VarX.y(3)).a);
                if (t0VarX.size() == 5) {
                    a0 a0VarY = t0VarX.y(4);
                    if (a0VarY instanceof cx4) {
                        cx4Var = (cx4) a0VarY;
                    } else if (a0VarY != null) {
                        t0 t0VarX2 = t0.x(a0VarY);
                        cx4Var = new cx4();
                        cx4Var.a = hrd.e(n0.v(t0VarX2.y(0)).a);
                    }
                    ax4Var.e = cx4Var;
                }
                return ax4Var;
            }
            oq3.n("unrecognized version");
        }
        return null;
    }

    @Override // defpackage.i0, defpackage.a0
    public final q0 c() {
        b0 b0Var = new b0(0, false);
        b0Var.d(g0.E(this.a));
        b0Var.d(new vm3(this.b));
        b0Var.d(new vm3(this.c));
        b0Var.d(new vm3(this.d));
        cx4 cx4Var = this.e;
        if (cx4Var != null) {
            b0Var.d(new cx4(cx4Var.a));
        }
        an3 an3Var = new an3(b0Var, 0);
        an3Var.d = -1;
        return an3Var;
    }
}
