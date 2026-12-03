package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cu9 {
    public final double a;
    public final double b;
    public final double c;
    public final double d;

    public cu9(double d, double d2, double d3, double d4) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cu9)) {
            return false;
        }
        cu9 cu9Var = (cu9) obj;
        return Double.compare(this.a, cu9Var.a) == 0 && Double.compare(this.b, cu9Var.b) == 0 && Double.compare(this.c, cu9Var.c) == 0 && Double.compare(this.d, cu9Var.d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.d) + ksb.g(ksb.g(Double.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbP = hh3.p(this.a, "CornerRadii(topLeading=", ", bottomLeading=");
        sbP.append(this.b);
        hh3.z(sbP, ", bottomTrailing=", this.c, ", topTrailing=");
        return qq6.i(sbP, this.d, ")");
    }
}
