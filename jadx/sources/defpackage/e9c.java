package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class e9c {
    public final c9c a;
    public final double b;
    public final double c;
    public final double d;
    public final double e;

    public e9c(c9c c9cVar, double d, double d2, double d3, double d4) {
        this.a = c9cVar;
        this.b = d;
        this.c = d2;
        this.d = d3;
        this.e = d4;
    }

    public final e9c a(double d) {
        return new e9c(this.a, this.b * d, this.c * d, this.d * d, this.e * d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e9c)) {
            return false;
        }
        e9c e9cVar = (e9c) obj;
        return this.a.equals(e9cVar.a) && Double.compare(this.b, e9cVar.b) == 0 && Double.compare(this.c, e9cVar.c) == 0 && Double.compare(this.d, e9cVar.d) == 0 && Double.compare(this.e, e9cVar.e) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.e) + ksb.g(ksb.g(ksb.g(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShadowLayer(color=");
        sb.append(this.a);
        sb.append(", radius=");
        sb.append(this.b);
        hh3.z(sb, ", x=", this.c, ", y=");
        sb.append(this.d);
        sb.append(", spread=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
