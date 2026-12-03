package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fw9 implements p24 {
    public e3b A1;
    public boolean B1;
    public int C1;
    public long D1;
    public p24 E1;
    public vv6 F1;
    public qw0 G1;
    public wu0 H1;
    public int I1;
    public onf J1;
    public long X;
    public long Y;
    public float Z;
    public int a;
    public float b = 1.0f;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e;
    public float f;
    public float g;
    public float y1;
    public long z1;

    public fw9() {
        long j = si5.a;
        this.X = j;
        this.Y = j;
        this.y1 = 8.0f;
        this.z1 = icc.b;
        this.A1 = cjf.a;
        this.C1 = 0;
        this.D1 = 9205357640488583168L;
        this.E1 = cnf.a(1.0f);
        this.F1 = vv6.a;
        this.I1 = 3;
    }

    public final void a() {
        m(1.0f);
        n(1.0f);
        b(1.0f);
        x(0.0f);
        z(0.0f);
        o(0.0f);
        long j = si5.a;
        d(j);
        u(j);
        l(0.0f);
        if (this.y1 != 8.0f) {
            this.a |= 2048;
            this.y1 = 8.0f;
        }
        v(icc.b);
        r(cjf.a);
        e(false);
        k(null);
        g(null);
        if (this.I1 != 3) {
            this.a |= 524288;
            this.I1 = 3;
        }
        j(0);
        this.D1 = 9205357640488583168L;
        this.J1 = null;
        this.a = 0;
    }

    public final void b(float f) {
        if (this.d == f) {
            return;
        }
        this.a |= 4;
        this.d = f;
    }

    @Override // defpackage.p24
    public final float c() {
        return this.E1.c();
    }

    public final void d(long j) {
        long j2 = this.X;
        int i = qv2.k;
        if (ngc.a(j2, j)) {
            return;
        }
        this.a |= 64;
        this.X = j;
    }

    @Override // defpackage.p24
    public final float d0() {
        return this.E1.d0();
    }

    public final void e(boolean z) {
        if (this.B1 != z) {
            this.a |= 16384;
            this.B1 = z;
        }
    }

    public final void g(wu0 wu0Var) {
        if (rg6.d(this.H1, wu0Var)) {
            return;
        }
        this.a |= 262144;
        this.H1 = wu0Var;
    }

    public final void j(int i) {
        if (this.C1 == i) {
            return;
        }
        this.a |= 32768;
        this.C1 = i;
    }

    public final void k(qw0 qw0Var) {
        if (rg6.d(this.G1, qw0Var)) {
            return;
        }
        this.a |= 131072;
        this.G1 = qw0Var;
    }

    public final void l(float f) {
        if (this.Z == f) {
            return;
        }
        this.a |= 1024;
        this.Z = f;
    }

    public final void m(float f) {
        if (this.b == f) {
            return;
        }
        this.a |= 1;
        this.b = f;
    }

    public final void n(float f) {
        if (this.c == f) {
            return;
        }
        this.a |= 2;
        this.c = f;
    }

    public final void o(float f) {
        if (this.g == f) {
            return;
        }
        this.a |= 32;
        this.g = f;
    }

    public final void r(e3b e3bVar) {
        if (rg6.d(this.A1, e3bVar)) {
            return;
        }
        this.a |= 8192;
        this.A1 = e3bVar;
    }

    public final void u(long j) {
        long j2 = this.Y;
        int i = qv2.k;
        if (ngc.a(j2, j)) {
            return;
        }
        this.a |= 128;
        this.Y = j;
    }

    public final void v(long j) {
        if (icc.a(this.z1, j)) {
            return;
        }
        this.a |= 4096;
        this.z1 = j;
    }

    public final void x(float f) {
        if (this.e == f) {
            return;
        }
        this.a |= 8;
        this.e = f;
    }

    public final void z(float f) {
        if (this.f == f) {
            return;
        }
        this.a |= 16;
        this.f = f;
    }
}
