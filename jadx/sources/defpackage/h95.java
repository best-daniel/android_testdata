package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h95 implements df5 {
    public bf5 a;
    public cf5 b;
    public int c = -1;
    public boolean d;
    public final xpc e;

    public h95(xpc xpcVar) {
        int i = 5;
        this.a = new vm6(i);
        this.b = new oo6(i);
        this.e = xpcVar;
    }

    @Override // defpackage.df5
    public final void a() {
        this.b.i();
    }

    @Override // defpackage.df5
    public final void b(b20 b20Var) {
        this.b = b20Var;
    }

    @Override // defpackage.df5
    public final void c(we5 we5Var, ff5 ff5Var, long j) {
        Double dValueOf;
        we5Var.getClass();
        xpc xpcVar = this.e;
        double d = j / 1000000.0d;
        synchronized (xpcVar.b) {
            try {
                double d2 = xpcVar.d;
                if (d2 == Double.NEGATIVE_INFINITY) {
                    xpcVar.d = d;
                    d2 = d;
                }
                if (d < d2 - xpcVar.c) {
                    dValueOf = null;
                } else {
                    double d3 = xpcVar.a;
                    if (d > d2 + d3) {
                        xpcVar.d = d;
                    } else {
                        d = d2;
                    }
                    xpcVar.d = d3 + d;
                    dValueOf = Double.valueOf(d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (dValueOf == null) {
            this.a.m(ff5Var);
            this.a.k();
        } else {
            long jRound = Math.round(dValueOf.doubleValue() * 1000000.0d);
            this.c = ff5Var.a;
            this.b.r(ff5Var, jRound);
        }
    }

    @Override // defpackage.df5
    public final void d(ff5 ff5Var) {
        crf.q(ff5Var.a == this.c || this.d);
        this.c = -1;
        this.a.m(ff5Var);
        this.a.k();
    }

    @Override // defpackage.df5
    public final void flush() {
        this.c = -1;
        this.a.o();
        this.a.k();
    }

    @Override // defpackage.df5
    public final void g(bf5 bf5Var) {
        this.a = bf5Var;
        if (this.c == -1) {
            bf5Var.k();
        }
    }

    @Override // defpackage.df5
    public final void release() {
        this.d = true;
        this.c = -1;
    }

    @Override // defpackage.df5
    public final void f(Executor executor, cx3 cx3Var) {
    }
}
