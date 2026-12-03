package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fc6 implements l77 {
    public final double a;
    public final double b;
    public final ma5 c;

    public fc6(double d, double d2, ma5 ma5Var) {
        ma5Var.getClass();
        this.a = d;
        this.b = d2;
        this.c = ma5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fc6)) {
            return false;
        }
        fc6 fc6Var = (fc6) obj;
        return Double.compare(this.a, fc6Var.a) == 0 && Double.compare(this.b, fc6Var.b) == 0 && rg6.d(this.c, fc6Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ksb.g(Double.hashCode(this.a) * 31, 31, this.b);
    }

    @Override // defpackage.l77
    public final double read() {
        double d = this.b;
        double d2 = this.a;
        return (((Number) this.c.invoke()).doubleValue() * (d - d2)) + d2;
    }

    public final String toString() {
        StringBuilder sbP = hh3.p(this.a, "InterpolatedStyleValue(from=", ", to=");
        sbP.append(this.b);
        sbP.append(", progress=");
        sbP.append(this.c);
        sbP.append(")");
        return sbP.toString();
    }
}
