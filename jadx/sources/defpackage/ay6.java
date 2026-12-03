package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ay6 implements mz6 {
    public final int a;
    public final Object b;
    public final int c;
    public final vv6 d;
    public final int e;
    public final int f;
    public final List g;
    public final long h;
    public final Object i;
    public final fz6 j;
    public final long k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public int p = Integer.MIN_VALUE;
    public int q;
    public int r;
    public final long s;
    public long t;
    public int u;
    public int v;
    public boolean w;

    public ay6(int i, Object obj, int i2, int i3, vv6 vv6Var, int i4, int i5, List list, long j, Object obj2, fz6 fz6Var, long j2, int i6, int i7) {
        this.a = i;
        this.b = obj;
        this.c = i2;
        this.d = vv6Var;
        this.e = i4;
        this.f = i5;
        this.g = list;
        this.h = j;
        this.i = obj2;
        this.j = fz6Var;
        this.k = j2;
        this.l = i6;
        this.m = i7;
        int size = list.size();
        int iMax = 0;
        for (int i8 = 0; i8 < size; i8++) {
            iMax = Math.max(iMax, ((p09) list.get(i8)).b);
        }
        this.n = iMax;
        int i9 = i3 + iMax;
        this.o = i9 >= 0 ? i9 : 0;
        this.s = (((long) this.c) << 32) | (((long) iMax) & 4294967295L);
        this.t = 0L;
        this.u = -1;
        this.v = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(o09 o09Var, boolean z) {
        if (this.p == Integer.MIN_VALUE) {
            r86.a("position() should be called first");
        }
        List list = this.g;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            p09 p09Var = (p09) list.get(i);
            int i2 = this.q - p09Var.b;
            int i3 = this.r;
            long j = this.t;
            zy6 zy6VarA = this.j.a(i, this.b);
            pi5 pi5Var = null;
            Object[] objArr = 0;
            if (zy6VarA != null) {
                if (z) {
                    zy6VarA.q = j;
                } else {
                    long jE = pa6.e(!pa6.c(zy6VarA.q, 9223372034707292159L) ? zy6VarA.q : j, ((pa6) ((tbb) zy6VarA.p).getValue()).a);
                    int i4 = (int) (j & 4294967295L);
                    if (((i4 <= i2 && ((int) (jE & 4294967295L)) <= i2) || (i4 >= i3 && ((int) (jE & 4294967295L)) >= i3)) && ((Boolean) ((tbb) zy6VarA.g).getValue()).booleanValue()) {
                        wye.e(zy6VarA.a, null, null, new yy6(zy6VarA, objArr == true ? 1 : 0, 1), 3);
                    }
                    j = jE;
                }
                pi5Var = zy6VarA.m;
            }
            long jE2 = pa6.e(j, this.h);
            if (!z && zy6VarA != null) {
                zy6VarA.l = jE2;
            }
            if (pi5Var != null) {
                o09Var.g(p09Var);
                p09Var.e0(pa6.e(jE2, p09Var.e), 0.0f, pi5Var);
            } else {
                o09.v(o09Var, p09Var, jE2, null, 6);
            }
        }
    }

    @Override // defpackage.mz6
    public final int b() {
        return this.g.size();
    }

    @Override // defpackage.mz6
    public final int c() {
        return this.o;
    }

    @Override // defpackage.mz6
    public final int d() {
        return this.m;
    }

    @Override // defpackage.mz6
    public final Object e(int i) {
        return ((p09) this.g.get(i)).C();
    }

    @Override // defpackage.mz6
    public final long f() {
        return this.k;
    }

    @Override // defpackage.mz6
    public final boolean g() {
        return true;
    }

    @Override // defpackage.mz6
    public final int getIndex() {
        return this.a;
    }

    @Override // defpackage.mz6
    public final Object getKey() {
        return this.b;
    }

    @Override // defpackage.mz6
    public final void h() {
        this.w = true;
    }

    @Override // defpackage.mz6
    public final long i(int i) {
        return this.t;
    }

    @Override // defpackage.mz6
    public final int j() {
        return this.l;
    }

    @Override // defpackage.mz6
    public final void k(int i, int i2, int i3, int i4) {
        l(i, i2, i3, i4, -1, -1);
    }

    public final void l(int i, int i2, int i3, int i4, int i5, int i6) {
        this.p = i4;
        if (this.d == vv6.b) {
            i2 = (i3 - i2) - this.c;
        }
        this.t = (((long) i2) << 32) | (((long) i) & 4294967295L);
        this.u = i5;
        this.v = i6;
        this.q = -this.e;
        this.r = i4 + this.f;
    }
}
