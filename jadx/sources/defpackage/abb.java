package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class abb {
    public ebb a;
    public long b;
    public boolean c;
    public int d;

    public abb(long j, ebb ebbVar) {
        int iA;
        int iNumberOfTrailingZeros;
        this.a = ebbVar;
        this.b = j;
        gbb gbbVar = hbb.a;
        if (j != 0) {
            ebb ebbVarD = d();
            long j2 = ebbVarD.c;
            long[] jArr = ebbVarD.d;
            if (jArr != null) {
                j = jArr[0];
            } else {
                long j3 = ebbVarD.b;
                if (j3 != 0) {
                    iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j3);
                } else {
                    long j4 = ebbVarD.a;
                    if (j4 != 0) {
                        j2 += 64;
                        iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j4);
                    }
                }
                j = ((long) iNumberOfTrailingZeros) + j2;
            }
            synchronized (hbb.c) {
                iA = hbb.f.a(j);
            }
        } else {
            iA = -1;
        }
        this.d = iA;
    }

    public static void q(abb abbVar) {
        hbb.b.G(abbVar);
    }

    public final void a() {
        synchronized (hbb.c) {
            b();
            p();
        }
    }

    public void b() {
        hbb.d = hbb.d.c(g());
    }

    public abstract void c();

    public ebb d() {
        return this.a;
    }

    public abstract Function1 e();

    public abstract boolean f();

    public long g() {
        return this.b;
    }

    public int h() {
        return 0;
    }

    public abstract Function1 i();

    public final abb j() {
        yaa yaaVar = hbb.b;
        abb abbVar = (abb) yaaVar.get();
        yaaVar.G(this);
        return abbVar;
    }

    public abstract void k();

    public abstract void l();

    public abstract void m();

    public abstract void n(olb olbVar);

    public final void o() {
        int i = this.d;
        if (i >= 0) {
            hbb.t(i);
            this.d = -1;
        }
    }

    public void p() {
        o();
    }

    public void r(ebb ebbVar) {
        this.a = ebbVar;
    }

    public void s(long j) {
        this.b = j;
    }

    public void t(int i) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract abb u(Function1 function1);
}
