package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ija extends u14 implements c63, ih8 {
    public tja E1;
    public an8 F1;
    public boolean G1;
    public boolean H1;
    public b25 I1;
    public r58 J1;
    public mz0 K1;
    public boolean L1;
    public gp8 M1;
    public sja N1;
    public r14 O1;
    public hp8 P1;
    public gp8 Q1;
    public boolean R1;

    @Override // defpackage.t08
    public final boolean P0() {
        return false;
    }

    @Override // defpackage.t08
    public final void S0() {
        this.R1 = e1();
        d1();
        if (this.N1 == null) {
            tja tjaVar = this.E1;
            gp8 gp8Var = this.L1 ? this.Q1 : this.M1;
            sja sjaVar = new sja(this.K1, this.I1, this.J1, this.F1, gp8Var, tjaVar, this.G1, this.R1);
            a1(sjaVar);
            this.N1 = sjaVar;
        }
    }

    @Override // defpackage.t08
    public final void T0() {
        r14 r14Var = this.O1;
        if (r14Var != null) {
            b1(r14Var);
        }
    }

    @Override // defpackage.r14
    public final void U() {
        boolean zE1 = e1();
        if (this.R1 != zE1) {
            this.R1 = zE1;
            tja tjaVar = this.E1;
            an8 an8Var = this.F1;
            boolean z = this.L1;
            gp8 gp8Var = z ? this.Q1 : this.M1;
            f1(this.K1, this.I1, this.J1, an8Var, gp8Var, tjaVar, z, this.G1, this.H1);
        }
    }

    public final void d1() {
        r14 r14Var = this.O1;
        if (r14Var != null) {
            if (((t08) r14Var).a.B1) {
                return;
            }
            a1(r14Var);
            return;
        }
        if (this.L1) {
            nmf.m(this, new eda(this, 3));
        }
        gp8 gp8Var = this.L1 ? this.Q1 : this.M1;
        if (gp8Var != null) {
            r14 r14VarC = gp8Var.c();
            if (((t08) r14VarC).a.B1) {
                return;
            }
            a1(r14VarC);
            this.O1 = r14VarC;
        }
    }

    public final boolean e1() {
        vv6 vv6Var = this.B1 ? anf.j(this).N1 : vv6.a;
        an8 an8Var = this.F1;
        boolean z = this.H1;
        return (vv6Var != vv6.b || an8Var == an8.a) ? !z : z;
    }

    public final void f1(mz0 mz0Var, b25 b25Var, r58 r58Var, an8 an8Var, gp8 gp8Var, tja tjaVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        this.E1 = tjaVar;
        this.F1 = an8Var;
        boolean z5 = true;
        if (this.L1 != z) {
            this.L1 = z;
            z4 = true;
        } else {
            z4 = false;
        }
        if (rg6.d(this.M1, gp8Var)) {
            z5 = false;
        } else {
            this.M1 = gp8Var;
        }
        if (z4 || (z5 && !z)) {
            r14 r14Var = this.O1;
            if (r14Var != null) {
                b1(r14Var);
            }
            this.O1 = null;
            d1();
        }
        this.G1 = z2;
        this.H1 = z3;
        this.I1 = b25Var;
        this.J1 = r58Var;
        this.K1 = mz0Var;
        boolean zE1 = e1();
        this.R1 = zE1;
        sja sjaVar = this.N1;
        if (sjaVar != null) {
            sjaVar.v1(mz0Var, b25Var, r58Var, an8Var, this.L1 ? this.Q1 : this.M1, tjaVar, z2, zE1);
        }
    }

    @Override // defpackage.ih8
    public final void r0() {
        hp8 hp8Var = (hp8) ijf.d(this, ip8.a);
        if (rg6.d(hp8Var, this.P1)) {
            return;
        }
        this.P1 = hp8Var;
        this.Q1 = null;
        r14 r14Var = this.O1;
        if (r14Var != null) {
            b1(r14Var);
        }
        this.O1 = null;
        d1();
        sja sjaVar = this.N1;
        if (sjaVar != null) {
            tja tjaVar = this.E1;
            an8 an8Var = this.F1;
            gp8 gp8Var = this.L1 ? this.Q1 : this.M1;
            sjaVar.v1(this.K1, this.I1, this.J1, an8Var, gp8Var, tjaVar, this.G1, this.R1);
        }
    }
}
