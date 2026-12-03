package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a90 {
    public final double a;
    public final double b;
    public final boolean c;
    public final boolean d;

    public a90(double d, double d2, boolean z, boolean z2) {
        this.a = d;
        this.b = d2;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a90)) {
            return false;
        }
        a90 a90Var = (a90) obj;
        return Double.compare(this.a, a90Var.a) == 0 && Double.compare(this.b, a90Var.b) == 0 && this.c == a90Var.c && this.d == a90Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ksb.i(ksb.g(Double.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbP = hh3.p(this.a, "AtomRenderEnvironment(scale=", ", textScale=");
        sbP.append(this.b);
        sbP.append(", loading=");
        sbP.append(this.c);
        sbP.append(", tailBone=");
        sbP.append(this.d);
        sbP.append(")");
        return sbP.toString();
    }
}
