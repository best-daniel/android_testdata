package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class az1 {
    public static final az1 d = new az1(14.0d, 21.0d, 0.0d);
    public static final az1 e = new az1(15.0d, 20.0d, 14.0d);
    public final double a;
    public final double b;
    public final double c;

    public az1(double d2, double d3, double d4) {
        this.a = d2;
        this.b = d3;
        this.c = d4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof az1)) {
            return false;
        }
        az1 az1Var = (az1) obj;
        return Double.compare(this.a, az1Var.a) == 0 && Double.compare(this.b, az1Var.b) == 0 && Double.compare(this.c, az1Var.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + ksb.g(Double.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbP = hh3.p(this.a, "ChatCardItemRowMetrics(titleSize=", ", titleLineHeight=");
        sbP.append(this.b);
        sbP.append(", verticalPadding=");
        sbP.append(this.c);
        sbP.append(")");
        return sbP.toString();
    }
}
