package defpackage;

import androidx.compose.runtime.j;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cl2 {
    public final y68 A;
    public final y68 B;
    public final y68 C;
    public final y68 D;
    public final v7 E;
    public final h9d F;
    public final h9d G;
    public boolean H;
    public final g02 a;
    public final xh3 b;
    public final q1 c;
    public final y68 d;
    public final x23 e;
    public final y68 f;
    public final y68 g;
    public final sc6 h;
    public final yr i;
    public f05 j;
    public final mbb k;
    public final y68 l;
    public double m;
    public double n;
    public ma5 o;
    public boolean p;
    public final y68 q;
    public final y68 r;
    public final y68 s;
    public final y68 t;
    public final y68 u;
    public ma5 v;
    public final y68 w;
    public final yt1 x;
    public final y68 y;
    public final y68 z;

    public cl2(g02 g02Var, xh3 xh3Var, q1 q1Var, vi2 vi2Var) {
        g02Var.getClass();
        xh3Var.getClass();
        this.a = g02Var;
        this.b = xh3Var;
        this.c = q1Var;
        this.d = j.f(bn4.a);
        xh3Var.getClass();
        x23 x23Var = new x23();
        x23Var.a = xh3Var;
        x23Var.b = vi2Var;
        x23Var.c = j.f(null);
        x23Var.d = j.f(fn9.e);
        x23Var.e = j.f(rg2.a);
        x23Var.f = yl3.a(0.0f);
        this.e = x23Var;
        this.f = j.f(null);
        this.g = j.f(fn4.a);
        this.h = new sc6();
        s42 s42Var = fi2.a;
        this.i = yl3.a(48.0f);
        this.k = j.b(48.0f);
        Boolean bool = Boolean.FALSE;
        this.l = j.f(bool);
        this.m = 48.0d;
        this.o = new y72(12);
        this.q = j.f(null);
        this.r = j.f(null);
        this.s = j.f(bool);
        this.t = j.f("");
        this.u = j.f(null);
        this.v = new y72(13);
        this.w = j.f(null);
        this.x = new yt1(1);
        this.y = j.f(null);
        this.z = j.f(null);
        this.A = j.f(null);
        this.B = j.f(null);
        this.C = j.f(null);
        this.D = j.f(null);
        this.E = new v7(4);
        this.F = new h9d(11);
        this.G = new h9d(11);
    }

    public final double a() {
        return this.a.b() + e();
    }

    public final sy1 b() {
        return (sy1) ((tbb) this.C).getValue();
    }

    public final String c() {
        return (String) ((tbb) this.t).getValue();
    }

    public final ji2 d() {
        vc2 vc2Var = (vc2) ((tbb) this.z).getValue();
        if (vc2Var != null) {
            return new hi2(vc2Var.a);
        }
        sy1 sy1VarB = b();
        if (sy1VarB != null) {
            return new gi2(sy1VarB.a, sy1VarB.b, sy1VarB.c);
        }
        sf2 sf2Var = (sf2) ((tbb) this.y).getValue();
        if (sf2Var != null) {
            return new ii2(sf2Var.d);
        }
        return null;
    }

    public final double e() {
        return ((Boolean) ((tbb) this.l).getValue()).booleanValue() ? ((Number) this.i.e()).floatValue() : this.k.k();
    }

    public final o32 f() {
        return (o32) ((tbb) this.u).getValue();
    }

    public final yg2 g() {
        return (yg2) ((tbb) this.B).getValue();
    }

    public final jh2 h() {
        return (jh2) ((tbb) this.q).getValue();
    }

    public final List i() {
        return (List) ((tbb) this.d).getValue();
    }

    public final List j(b20 b20Var) {
        List listH;
        hn2 hn2VarI = b20Var.I();
        if (hn2VarI == null || !((Boolean) ((tbb) hn2VarI.r).getValue()).booleanValue()) {
            hn2VarI = null;
        }
        return (hn2VarI == null || (listH = hn2VarI.h()) == null) ? i() : listH;
    }

    public final void k() {
        m(false);
        f82 f82Var = (f82) this.F.b;
        if (f82Var != null) {
            f82Var.p.invoke();
        }
        f82 f82Var2 = (f82) this.G.b;
        if (f82Var2 != null) {
            f82Var2.p.invoke();
        }
    }

    public final void l(sy1 sy1Var) {
        ((tbb) this.C).setValue(sy1Var);
    }

    public final void m(boolean z) {
        ((tbb) this.s).setValue(Boolean.valueOf(z));
    }

    public final void n(String str) {
        str.getClass();
        ((tbb) this.t).setValue(str);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    /* JADX WARN: Code duplicated, block: B:22:0x004f  */
    public final void o(double d, q94 q94Var) {
        f05 f05Var;
        f05 f05VarH;
        mbb mbbVar;
        float f = (float) d;
        boolean z = q94Var instanceof p94;
        y68 y68Var = this.l;
        if (z) {
            f05VarH = ((p94) q94Var).a.a();
        } else {
            if (!(q94Var instanceof n94)) {
                if (!q94Var.equals(o94.a)) {
                    x21.d();
                    return;
                }
                if (((Boolean) ((tbb) y68Var).getValue()).booleanValue()) {
                    f05VarH = this.j;
                } else {
                    f05Var = null;
                }
                mbbVar = this.k;
                if (f05Var == null) {
                    mbbVar.m(f);
                    return;
                }
                this.j = f05Var;
                if (((Boolean) ((tbb) y68Var).getValue()).booleanValue() || ((Number) ((tbb) this.i.e).getValue()).floatValue() != f) {
                    wye.e(this.b, null, bi3.d, new bl2(((Boolean) ((tbb) y68Var).getValue()).booleanValue(), this, mbbVar.k(), f, f05Var, null), 1);
                }
                return;
            }
            int iN = qr7.n(180.0d);
            if (iN < 1) {
                iN = 1;
            }
            f05VarH = uhd.h(iN, 0, al2.b, 2);
        }
        f05Var = f05VarH;
        mbbVar = this.k;
        if (f05Var == null) {
            mbbVar.m(f);
            return;
        }
        this.j = f05Var;
        if (((Boolean) ((tbb) y68Var).getValue()).booleanValue()) {
        }
        wye.e(this.b, null, bi3.d, new bl2(((Boolean) ((tbb) y68Var).getValue()).booleanValue(), this, mbbVar.k(), f, f05Var, null), 1);
    }

    public final void p(ki2 ki2Var) {
        y68 y68Var = this.w;
        boolean z = ((ki2) ((tbb) y68Var).getValue()) != null;
        ((tbb) y68Var).setValue(ki2Var);
        if (z != (ki2Var != null)) {
            boolean z2 = ki2Var != null;
            g02 g02Var = this.a;
            g02Var.e = z2 ? Double.valueOf(g02Var.a()) : null;
            if (z2) {
                o(((Number) this.o.invoke()).doubleValue() - g02Var.b(), new p94(al2.a));
            } else {
                this.p = true;
            }
        }
    }

    public final void q(ma5 ma5Var) {
        ma5Var.getClass();
        this.o = ma5Var;
    }

    public final void r(o32 o32Var) {
        ((tbb) this.u).setValue(o32Var);
    }

    public final void s(ma5 ma5Var) {
        ma5Var.getClass();
        this.v = ma5Var;
    }

    public final void t(vc2 vc2Var) {
        ((tbb) this.z).setValue(vc2Var);
    }

    public final void u(yg2 yg2Var) {
        ((tbb) this.B).setValue(yg2Var);
    }

    public final void v(jh2 jh2Var) {
        ((tbb) this.q).setValue(jh2Var);
    }

    public final void w(String str) {
        ((tbb) this.r).setValue(str);
    }

    public final void x(sf2 sf2Var) {
        ((tbb) this.y).setValue(sf2Var);
    }
}
