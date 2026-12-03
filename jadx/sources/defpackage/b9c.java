package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b9c implements c9c {
    public final double a;
    public final double b;
    public final double c;
    public final double d;
    public final b9c e;

    public b9c(double d, double d2, double d3, double d4, b9c b9cVar) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = b9cVar;
    }

    public static b9c a(b9c b9cVar, b9c b9cVar2) {
        double d = b9cVar.a;
        double d2 = b9cVar.b;
        double d3 = b9cVar.c;
        double d4 = b9cVar.d;
        b9cVar.getClass();
        return new b9c(d, d2, d3, d4, b9cVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b9c)) {
            return false;
        }
        b9c b9cVar = (b9c) obj;
        return Double.compare(this.a, b9cVar.a) == 0 && Double.compare(this.b, b9cVar.b) == 0 && Double.compare(this.c, b9cVar.c) == 0 && Double.compare(this.d, b9cVar.d) == 0 && rg6.d(this.e, b9cVar.e);
    }

    public final int hashCode() {
        int iG = ksb.g(ksb.g(ksb.g(Double.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
        b9c b9cVar = this.e;
        return iG + (b9cVar == null ? 0 : b9cVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbP = hh3.p(this.a, "Rgba(red=", ", green=");
        sbP.append(this.b);
        hh3.z(sbP, ", blue=", this.c, ", alpha=");
        sbP.append(this.d);
        sbP.append(", dark=");
        sbP.append(this.e);
        sbP.append(")");
        return sbP.toString();
    }
}
