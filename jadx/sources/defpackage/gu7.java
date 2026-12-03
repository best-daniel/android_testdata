package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gu7 {
    public final mu7 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public gu7(mu7 mu7Var, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = true;
        crf.f(!z4 || z2);
        crf.f(!z3 || z2);
        if (z && (z2 || z3 || z4)) {
            z5 = false;
        }
        crf.f(z5);
        this.a = mu7Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public final gu7 a(long j) {
        if (j == this.d) {
            return this;
        }
        return new gu7(this.a, this.b, this.c, j, this.e, this.f, this.g, this.h, this.i);
    }

    public final gu7 b(long j, long j2) {
        if (j == this.b && j2 == this.c) {
            return this;
        }
        return new gu7(this.a, j, j2, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gu7.class != obj.getClass()) {
            return false;
        }
        gu7 gu7Var = (gu7) obj;
        return this.b == gu7Var.b && this.d == gu7Var.d && this.e == gu7Var.e && this.f == gu7Var.f && this.g == gu7Var.g && this.h == gu7Var.h && this.i == gu7Var.i && this.a.equals(gu7Var.a);
    }

    public final int hashCode() {
        return ((((((((((((((this.a.hashCode() + 527) * 31) + ((int) this.b)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0);
    }
}
