package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fw6 extends we8 {
    public static final rbc i2;
    public dw6 g2;
    public ew6 h2;

    static {
        rbc rbcVarA = gfc.a();
        int i = qv2.k;
        rbcVarA.J(qv2.g);
        rbcVarA.Q(1.0f);
        rbcVarA.R(1);
        i2 = rbcVarA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public fw6(lw6 lw6Var, dw6 dw6Var) {
        super(lw6Var);
        this.g2 = dw6Var;
        this.h2 = lw6Var.X != null ? new ew6(this) : null;
        if ((((t08) dw6Var).a.c & 512) == 0) {
            return;
        }
        lb8.a();
        throw null;
    }

    public final void E1() {
        if (this.Z) {
            return;
        }
        n1();
        we8 we8Var = this.D1;
        we8Var.getClass();
        we8Var.y1 = this.y1;
        I0().b();
        we8Var.y1 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F1(dw6 dw6Var) {
        if (dw6Var.equals(this.g2) || (((t08) dw6Var).a.c & 512) == 0) {
            this.g2 = dw6Var;
        } else {
            lb8.a();
        }
    }

    @Override // defpackage.fs7
    public final int R(int i) {
        dw6 dw6Var = this.g2;
        we8 we8Var = this.D1;
        we8Var.getClass();
        return dw6Var.o0(this, we8Var, i);
    }

    @Override // defpackage.we8
    public final void X0() {
        if (this.h2 == null) {
            this.h2 = new ew6(this);
        }
    }

    @Override // defpackage.we8
    public final pl7 a1() {
        return this.h2;
    }

    @Override // defpackage.fs7
    public final int b(int i) {
        dw6 dw6Var = this.g2;
        we8 we8Var = this.D1;
        we8Var.getClass();
        return dw6Var.e0(this, we8Var, i);
    }

    @Override // defpackage.we8
    public final t08 c1() {
        return ((t08) this.g2).a;
    }

    @Override // defpackage.we8, defpackage.p09
    public final void e0(long j, float f, pi5 pi5Var) {
        s1(j, f, null, pi5Var);
        E1();
    }

    @Override // defpackage.p09
    public final void i0(long j, float f, Function1 function1) {
        s1(j, f, function1, null);
        E1();
    }

    @Override // defpackage.fs7
    public final int n(int i) {
        dw6 dw6Var = this.g2;
        we8 we8Var = this.D1;
        we8Var.getClass();
        return dw6Var.A0(this, we8Var, i);
    }

    @Override // defpackage.nl7
    public final int r0(ai aiVar) {
        ew6 ew6Var = this.h2;
        return ew6Var != null ? ew6Var.H1.e(Integer.MIN_VALUE, aiVar) : l3f.c(this, aiVar);
    }

    @Override // defpackage.we8
    public final void r1(qi1 qi1Var, pi5 pi5Var) {
        we8 we8Var;
        we8 we8Var2 = this.D1;
        we8Var2.getClass();
        we8Var2.V0(qi1Var, pi5Var);
        if (!((zk) ow6.a(this.C1)).getShowLayoutBounds() || (we8Var = this.D1) == null) {
            return;
        }
        if (xa6.a(this.c, we8Var.c) && pa6.c(we8Var.N1, 0L)) {
            return;
        }
        long j = this.c;
        qi1Var.g(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, i2);
    }

    @Override // defpackage.fs7
    public final int u(int i) {
        dw6 dw6Var = this.g2;
        we8 we8Var = this.D1;
        we8Var.getClass();
        return dw6Var.g(this, we8Var, i);
    }

    @Override // defpackage.fs7
    public final p09 z(long j) {
        n0(j);
        dw6 dw6Var = this.g2;
        we8 we8Var = this.D1;
        we8Var.getClass();
        v1(dw6Var.d(this, we8Var, j));
        m1();
        return this;
    }
}
