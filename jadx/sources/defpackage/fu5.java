package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fu5 {
    public final double a;
    public final double b;
    public final double c;
    public final Double d;
    public final Double e;
    public final Double f;
    public final Double g;
    public final double h;

    public fu5(double d, double d2, double d3, Double d4, Double d5, Double d6, Double d7, double d8) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = d5;
        this.f = d6;
        this.g = d7;
        this.h = d8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fu5)) {
            return false;
        }
        fu5 fu5Var = (fu5) obj;
        return Double.compare(this.a, fu5Var.a) == 0 && Double.compare(this.b, fu5Var.b) == 0 && Double.compare(this.c, fu5Var.c) == 0 && rg6.d(this.d, fu5Var.d) && rg6.d(this.e, fu5Var.e) && rg6.d(this.f, fu5Var.f) && rg6.d(this.g, fu5Var.g) && Double.compare(this.h, fu5Var.h) == 0;
    }

    public final int hashCode() {
        int iG = ksb.g(ksb.g(Double.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        Double d = this.d;
        int iHashCode = (iG + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.e;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.f;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.g;
        return Double.hashCode(this.h) + ((iHashCode3 + (d4 != null ? d4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbP = hh3.p(this.a, "HtmlArtifactPosition(latitude=", ", longitude=");
        sbP.append(this.b);
        hh3.z(sbP, ", accuracy=", this.c, ", altitude=");
        sbP.append(this.d);
        sbP.append(", altitudeAccuracy=");
        sbP.append(this.e);
        sbP.append(", heading=");
        sbP.append(this.f);
        sbP.append(", speed=");
        sbP.append(this.g);
        sbP.append(", timestampMs=");
        return qq6.i(sbP, this.h, ")");
    }
}
