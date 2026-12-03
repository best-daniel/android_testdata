package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bw2 {
    public final String a;
    public final long b;
    public final int c;

    public bw2(String str, long j, int i) {
        this.a = str;
        this.b = j;
        this.c = i;
        if (str.length() == 0) {
            oq3.n("The name of a color space cannot be null and must contain at least 1 character");
            throw null;
        }
        if (i < -1 || i > 63) {
            oq3.n("The id must be between -1 and 63");
            throw null;
        }
    }

    public abstract float a(int i);

    public abstract float b(int i);

    public boolean c() {
        return false;
    }

    public abstract long d(float f, float f2, float f3);

    public abstract float e(float f, float f2, float f3);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        bw2 bw2Var = (bw2) obj;
        if (this.c == bw2Var.c && this.a.equals(bw2Var.a)) {
            return vcf.b(this.b, bw2Var.b);
        }
        return false;
    }

    public abstract long f(float f, float f2, float f3, float f4, bw2 bw2Var);

    public int hashCode() {
        return hh3.e(this.a.hashCode() * 31, this.b, 31) + this.c;
    }

    public final String toString() {
        return this.a + " (id=" + this.c + ", model=" + ((Object) vcf.d(this.b)) + ')';
    }
}
