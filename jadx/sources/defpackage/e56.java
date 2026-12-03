package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e56 {
    public static int k;
    public static final mnf l = new mnf(28);
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final joc f;
    public final long g;
    public final int h;
    public final boolean i;
    public final int j;

    public e56(String str, float f, float f2, float f3, float f4, joc jocVar, long j, int i, boolean z) {
        int i2;
        synchronized (l) {
            i2 = k;
            k = i2 + 1;
        }
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = jocVar;
        this.g = j;
        this.h = i;
        this.i = z;
        this.j = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e56)) {
            return false;
        }
        e56 e56Var = (e56) obj;
        if (!rg6.d(this.a, e56Var.a) || !ja4.b(this.b, e56Var.b) || !ja4.b(this.c, e56Var.c) || this.d != e56Var.d || this.e != e56Var.e || !this.f.equals(e56Var.f)) {
            return false;
        }
        long j = e56Var.g;
        int i = qv2.k;
        return ngc.a(this.g, j) && this.h == e56Var.h && this.i == e56Var.i;
    }

    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + ksb.f(ksb.f(ksb.f(ksb.f(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31)) * 31;
        int i = qv2.k;
        return Boolean.hashCode(this.i) + px3.c(this.h, hh3.e(iHashCode, this.g, 31), 31);
    }
}
