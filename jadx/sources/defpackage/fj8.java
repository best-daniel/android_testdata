package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fj8 extends t08 implements ih8 {
    public Function1 C1;
    public g7c D1;
    public ekb E1;
    public boolean F1;
    public boolean G1;
    public hq9 H1;
    public final ej8 I1 = new ej8(this, 0);

    public fj8(Function1 function1) {
        this.C1 = function1;
    }

    @Override // defpackage.t08
    public final void S0() {
        g7c g7cVar = this.D1;
        if (g7cVar != null) {
            g7cVar.b();
        }
        this.D1 = xmf.d(this, this.I1);
    }

    @Override // defpackage.t08
    public final void T0() {
        g7c g7cVar = this.D1;
        if (g7cVar != null) {
            g7cVar.b();
        }
        b1();
    }

    @Override // defpackage.t08
    public final void U0() {
        b1();
        ekb ekbVar = this.E1;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        this.E1 = null;
        this.F1 = false;
        this.H1 = null;
    }

    public final void a1(hq9 hq9Var) {
        this.H1 = hq9Var;
        long j = hq9Var.e;
        int i = (int) (j >> 32);
        int i2 = (int) j;
        long j2 = hq9Var.a;
        int i3 = (int) (j2 >> 32);
        int iMin = Math.min(Math.max(i3, 0), i);
        int i4 = (int) j2;
        int iMin2 = Math.min(Math.max(i4, 0), i2);
        long j3 = hq9Var.b;
        int i5 = (int) (j3 >> 32);
        int iMax = Math.max(Math.min(i5, i), 0);
        int i6 = (int) j3;
        float fMax = Math.max((Math.max(Math.min(i6, i2), 0) - iMin2) * (iMax - iMin), 0) / Math.min((i2 - 0) * (i - 0), (i6 - i4) * (i5 - i3));
        boolean z = fMax > 0.01f || fMax == 1.0f;
        if (z != this.F1) {
            this.F1 = z;
            ekb ekbVar = this.E1;
            if (ekbVar != null) {
                ekbVar.cancel(null);
            }
            this.E1 = null;
            if (z != this.G1) {
                c1();
            }
        }
    }

    public final void b1() {
        ekb ekbVar = this.E1;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        this.E1 = null;
        this.F1 = false;
        if (this.G1) {
            c1();
        }
    }

    public final void c1() {
        ekb ekbVar = this.E1;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        this.E1 = null;
        this.C1.invoke(Boolean.valueOf(this.F1));
        this.G1 = this.F1;
    }

    @Override // defpackage.ih8
    public final void r0() {
    }
}
