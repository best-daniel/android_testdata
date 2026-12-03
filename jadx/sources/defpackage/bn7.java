package defpackage;

import android.view.View;
import android.widget.Magnifier;
import androidx.compose.runtime.j;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bn7 extends t08 implements gg5, oc4, tta, ih8 {
    public Function1 C1;
    public Function1 D1;
    public ike K1;
    public View L1;
    public p24 M1;
    public o26 N1;
    public c34 P1;
    public xa6 R1;
    public l21 S1;
    public float E1 = Float.NaN;
    public boolean F1 = true;
    public long G1 = 9205357640488583168L;
    public float H1 = Float.NaN;
    public float I1 = Float.NaN;
    public boolean J1 = true;
    public final y68 O1 = j.e(null, pt2.g);
    public long Q1 = 9205357640488583168L;

    public bn7(Function1 function1, Function1 function2, ike ikeVar) {
        this.C1 = function1;
        this.D1 = function2;
        this.K1 = ikeVar;
    }

    @Override // defpackage.tta
    public final void J0(eua euaVar) {
        euaVar.a(cn7.a, new an7(this, 1));
    }

    @Override // defpackage.t08
    public final void S0() {
        r0();
        this.S1 = a4f.a(0, null, null, 7);
        wye.e(O0(), null, bi3.d, new m64(this, null, 19), 1);
    }

    @Override // defpackage.t08
    public final void T0() {
        o26 o26Var = this.N1;
        if (o26Var != null) {
            ((Magnifier) o26Var.b).dismiss();
        }
        this.N1 = null;
    }

    public final long a1() {
        c34 c34VarB = this.P1;
        if (c34VarB == null) {
            c34VarB = vbb.b(new an7(this, 2));
            this.P1 = c34VarB;
        }
        return ((nh8) c34VarB.getValue()).a;
    }

    public final void b1() {
        o26 o26Var;
        o26 o26Var2 = this.N1;
        if (o26Var2 != null) {
            ((Magnifier) o26Var2.b).dismiss();
        }
        View viewD = this.L1;
        if (viewD == null) {
            viewD = bnf.d(this);
        }
        this.L1 = viewD;
        p24 p24Var = this.M1;
        if (p24Var == null) {
            p24Var = anf.j(this).M1;
        }
        this.M1 = p24Var;
        ike ikeVar = this.K1;
        boolean z = this.F1;
        long j = this.G1;
        float f = this.H1;
        float f2 = this.I1;
        boolean z2 = this.J1;
        float f3 = this.E1;
        ikeVar.getClass();
        if (z) {
            o26Var = new o26(new Magnifier(viewD), 12);
        } else {
            long jE0 = p24Var.E0(j);
            float fK0 = p24Var.k0(f);
            float fK1 = p24Var.k0(f2);
            Magnifier.Builder builder = new Magnifier.Builder(viewD);
            if (jE0 != 9205357640488583168L) {
                builder.setSize(qr7.o(Float.intBitsToFloat((int) (jE0 >> 32))), qr7.o(Float.intBitsToFloat((int) (jE0 & 4294967295L))));
            }
            if (!Float.isNaN(fK0)) {
                builder.setCornerRadius(fK0);
            }
            if (!Float.isNaN(fK1)) {
                builder.setElevation(fK1);
            }
            if (!Float.isNaN(f3)) {
                builder.setInitialZoom(f3);
            }
            builder.setClippingEnabled(z2);
            o26Var = new o26(builder.build(), 12);
        }
        this.N1 = o26Var;
        d1();
    }

    public final void c1() {
        p24 p24Var = this.M1;
        if (p24Var == null) {
            p24Var = anf.j(this).M1;
            this.M1 = p24Var;
        }
        long j = ((nh8) this.C1.invoke(p24Var)).a;
        if ((j & 9223372034707292159L) == 9205357640488583168L || (a1() & 9223372034707292159L) == 9205357640488583168L) {
            this.Q1 = 9205357640488583168L;
            o26 o26Var = this.N1;
            if (o26Var != null) {
                ((Magnifier) o26Var.b).dismiss();
                return;
            }
            return;
        }
        this.Q1 = nh8.g(a1(), j);
        if (this.N1 == null) {
            b1();
        }
        o26 o26Var2 = this.N1;
        if (o26Var2 != null) {
            long j2 = this.Q1;
            float f = this.E1;
            Magnifier magnifier = (Magnifier) o26Var2.b;
            if (!Float.isNaN(f)) {
                magnifier.setZoom(f);
            }
            if ((9205357640488583168L & 9223372034707292159L) != 9205357640488583168L) {
                magnifier.show(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (9205357640488583168L >> 32)), Float.intBitsToFloat((int) (4294967295L & 9205357640488583168L)));
            } else {
                magnifier.show(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (4294967295L & j2)));
            }
        }
        d1();
    }

    public final void d1() {
        p24 p24Var;
        o26 o26Var = this.N1;
        if (o26Var == null || (p24Var = this.M1) == null) {
            return;
        }
        long jW = o26Var.w();
        xa6 xa6Var = this.R1;
        if (xa6Var != null && jW == xa6Var.a) {
            return;
        }
        Function1 function1 = this.D1;
        if (function1 != null) {
            function1.invoke(new na4(p24Var.t(jwe.f(o26Var.w()))));
        }
        this.R1 = new xa6(o26Var.w());
    }

    @Override // defpackage.gg5
    public final void i0(we8 we8Var) {
        ((tbb) this.O1).setValue(we8Var);
    }

    @Override // defpackage.ih8
    public final void r0() {
        nmf.m(this, new an7(this, 0));
    }

    @Override // defpackage.oc4
    public final void w0(nw6 nw6Var) {
        nw6Var.a();
        l21 l21Var = this.S1;
        if (l21Var != null) {
            l21Var.m(iic.a);
        }
    }
}
