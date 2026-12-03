package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class bn3 extends v0 {
    public final /* synthetic */ int d = 1;
    public int e;

    public bn3(a0[] a0VarArr) {
        super(false, a0VarArr);
        this.e = -1;
    }

    @Override // defpackage.q0
    public final void n(pm7 pm7Var, boolean z) throws IOException {
        int i = this.d;
        a0[] a0VarArr = this.a;
        int i2 = 0;
        switch (i) {
            case 0:
                pm7Var.h0(49, z);
                xm3 xm3VarO = pm7Var.O();
                int length = a0VarArr.length;
                if (this.e >= 0 || length > 16) {
                    pm7Var.c0(v());
                    while (i2 < length) {
                        a0VarArr[i2].c().t().n(xm3VarO, true);
                        i2++;
                    }
                } else {
                    q0[] q0VarArr = new q0[length];
                    int iQ = 0;
                    for (int i3 = 0; i3 < length; i3++) {
                        q0 q0VarT = a0VarArr[i3].c().t();
                        q0VarArr[i3] = q0VarT;
                        iQ += q0VarT.q(true);
                    }
                    this.e = iQ;
                    pm7Var.c0(iQ);
                    while (i2 < length) {
                        q0VarArr[i2].n(xm3VarO, true);
                        i2++;
                    }
                }
                break;
            default:
                pm7Var.h0(49, z);
                rn3 rn3VarP = pm7Var.P();
                int length2 = a0VarArr.length;
                if (this.e >= 0 || length2 > 16) {
                    pm7Var.c0(w());
                    while (i2 < length2) {
                        rn3VarP.i0(a0VarArr[i2].c());
                        i2++;
                    }
                } else {
                    q0[] q0VarArr2 = new q0[length2];
                    int iQ2 = 0;
                    for (int i4 = 0; i4 < length2; i4++) {
                        q0 q0VarU = a0VarArr[i4].c().u();
                        q0VarArr2[i4] = q0VarU;
                        iQ2 += q0VarU.q(true);
                    }
                    this.e = iQ2;
                    pm7Var.c0(iQ2);
                    while (i2 < length2) {
                        rn3VarP.i0(q0VarArr2[i2]);
                        i2++;
                    }
                }
                break;
        }
    }

    @Override // defpackage.q0
    public final int q(boolean z) {
        switch (this.d) {
            case 0:
                return pm7.S(v(), z);
            default:
                return pm7.S(w(), z);
        }
    }

    @Override // defpackage.v0, defpackage.q0
    public q0 t() {
        switch (this.d) {
            case 0:
                return this.b != null ? this : super.t();
            default:
                return super.t();
        }
    }

    @Override // defpackage.v0, defpackage.q0
    public final q0 u() {
        int i = this.d;
        return this;
    }

    public int v() {
        int i = this.e;
        if (i >= 0) {
            return i;
        }
        int iQ = 0;
        for (a0 a0Var : this.a) {
            iQ += a0Var.c().t().q(true);
        }
        this.e = iQ;
        return iQ;
    }

    public int w() {
        int i = this.e;
        if (i >= 0) {
            return i;
        }
        int iQ = 0;
        for (a0 a0Var : this.a) {
            iQ += a0Var.c().u().q(true);
        }
        this.e = iQ;
        return iQ;
    }

    public /* synthetic */ bn3(b0 b0Var) {
        super(b0Var);
    }

    public /* synthetic */ bn3(boolean z, a0[] a0VarArr) {
        super(z, a0VarArr);
    }

    public /* synthetic */ bn3() {
    }

    public /* synthetic */ bn3(a0[] a0VarArr, a0[] a0VarArr2) {
        super(a0VarArr, a0VarArr2);
    }
}
