package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gl9 {
    public final boolean a;
    public final long b;
    public final long c;
    public final double d;
    public final long e;
    public final boolean f;

    public gl9(boolean z, long j, long j2, double d, long j3, boolean z2) {
        this.a = z;
        this.b = j;
        this.c = j2;
        this.d = d;
        this.e = j3;
        this.f = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gl9)) {
            return false;
        }
        gl9 gl9Var = (gl9) obj;
        if (this.a != gl9Var.a) {
            return false;
        }
        long j = gl9Var.b;
        int i = qv2.k;
        return ngc.a(this.b, j) && ngc.a(this.c, gl9Var.c) && Double.compare(this.d, gl9Var.d) == 0 && ngc.a(this.e, gl9Var.e) && this.f == gl9Var.f;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        int i = qv2.k;
        return Boolean.hashCode(this.f) + hh3.e(ksb.g(hh3.e(hh3.e(iHashCode, this.b, 31), this.c, 31), 31, this.d), this.e, 31);
    }

    public final String toString() {
        return "RadiusMapMarks(showsRing=" + this.a + ", fillColor=" + qv2.i(this.b) + ", strokeColor=" + qv2.i(this.c) + ", strokeWidth=" + this.d + ", centerColor=" + qv2.i(this.e) + ", showsCenter=" + this.f + ")";
    }
}
