package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class be4 {
    public final List a;
    public final double b;
    public final double c;
    public final double d;
    public final double e;
    public final double f;

    public be4(List list, double d, double d2, double d3, double d4, double d5) {
        this.a = list;
        this.b = d;
        this.c = d2;
        this.d = d3;
        this.e = d4;
        this.f = d5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof be4)) {
            return false;
        }
        be4 be4Var = (be4) obj;
        return this.a.equals(be4Var.a) && Double.compare(this.b, be4Var.b) == 0 && Double.compare(this.c, be4Var.c) == 0 && Double.compare(this.d, be4Var.d) == 0 && Double.compare(this.e, be4Var.e) == 0 && Double.compare(this.f, be4Var.f) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f) + ksb.g(ksb.g(ksb.g(ksb.g(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DrawnOverflow(shadows=");
        sb.append(this.a);
        sb.append(", start=");
        sb.append(this.b);
        hh3.z(sb, ", top=", this.c, ", end=");
        sb.append(this.d);
        hh3.z(sb, ", bottom=", this.e, ", stroke=");
        return qq6.i(sb, this.f, ")");
    }
}
