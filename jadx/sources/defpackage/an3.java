package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class an3 extends t0 {
    public final /* synthetic */ int c;
    public int d;

    public an3(a0 a0Var, a0 a0Var2) {
        this.c = 0;
        if (a0Var == null) {
            s16.u("'element1' cannot be null");
            throw null;
        }
        if (a0Var2 == null) {
            s16.u("'element2' cannot be null");
            throw null;
        }
        this.a = new a0[]{a0Var, a0Var2};
        this.d = -1;
    }

    @Override // defpackage.t0
    public final x A() {
        switch (this.c) {
            case 0:
                return new mm3(nn0.z(v()));
            default:
                return new on3(nn0.z(v()));
        }
    }

    @Override // defpackage.t0
    public final n0 B() {
        switch (this.c) {
            case 0:
                break;
        }
        return new vm3(qn0.w(w()));
    }

    @Override // defpackage.t0
    public final v0 C() {
        switch (this.c) {
            case 0:
                break;
        }
        return new bn3(this.a);
    }

    public int D() {
        int i = this.d;
        if (i >= 0) {
            return i;
        }
        int length = this.a.length;
        int iQ = 0;
        for (int i2 = 0; i2 < length; i2++) {
            iQ += this.a[i2].c().t().q(true);
        }
        this.d = iQ;
        return iQ;
    }

    public int E() {
        int i = this.d;
        if (i >= 0) {
            return i;
        }
        int length = this.a.length;
        int iQ = 0;
        for (int i2 = 0; i2 < length; i2++) {
            iQ += this.a[i2].c().u().q(true);
        }
        this.d = iQ;
        return iQ;
    }

    @Override // defpackage.q0
    public final void n(pm7 pm7Var, boolean z) throws IOException {
        int i = 0;
        switch (this.c) {
            case 0:
                pm7Var.h0(48, z);
                xm3 xm3VarO = pm7Var.O();
                int length = this.a.length;
                if (this.d >= 0 || length > 16) {
                    pm7Var.c0(D());
                    while (i < length) {
                        this.a[i].c().t().n(xm3VarO, true);
                        i++;
                    }
                } else {
                    q0[] q0VarArr = new q0[length];
                    int iQ = 0;
                    for (int i2 = 0; i2 < length; i2++) {
                        q0 q0VarT = this.a[i2].c().t();
                        q0VarArr[i2] = q0VarT;
                        iQ += q0VarT.q(true);
                    }
                    this.d = iQ;
                    pm7Var.c0(iQ);
                    while (i < length) {
                        q0VarArr[i].n(xm3VarO, true);
                        i++;
                    }
                }
                break;
            default:
                pm7Var.h0(48, z);
                rn3 rn3VarP = pm7Var.P();
                int length2 = this.a.length;
                if (this.d >= 0 || length2 > 16) {
                    pm7Var.c0(E());
                    while (i < length2) {
                        rn3VarP.i0(this.a[i].c());
                        i++;
                    }
                } else {
                    q0[] q0VarArr2 = new q0[length2];
                    int iQ2 = 0;
                    for (int i3 = 0; i3 < length2; i3++) {
                        q0 q0VarU = this.a[i3].c().u();
                        q0VarArr2[i3] = q0VarU;
                        iQ2 += q0VarU.q(true);
                    }
                    this.d = iQ2;
                    pm7Var.c0(iQ2);
                    while (i < length2) {
                        rn3VarP.i0(q0VarArr2[i]);
                        i++;
                    }
                }
                break;
        }
    }

    @Override // defpackage.q0
    public final int q(boolean z) {
        switch (this.c) {
            case 0:
                return pm7.S(D(), z);
            default:
                return pm7.S(E(), z);
        }
    }

    @Override // defpackage.t0, defpackage.q0
    public q0 t() {
        switch (this.c) {
            case 0:
                return this;
            default:
                return super.t();
        }
    }

    @Override // defpackage.t0, defpackage.q0
    public final q0 u() {
        int i = this.c;
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ an3(a0 a0Var, int i) {
        super(a0Var);
        this.c = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ an3(b0 b0Var, int i) {
        super(b0Var);
        this.c = i;
    }

    public an3(a0[] a0VarArr, int i) {
        this.c = i;
        this.a = a0VarArr;
    }
}
