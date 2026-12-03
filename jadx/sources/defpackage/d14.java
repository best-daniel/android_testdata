package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d14 {
    public final String a;
    public final String b;
    public final double c;

    public d14(double d, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d14)) {
            return false;
        }
        d14 d14Var = (d14) obj;
        return this.a.equals(d14Var.a) && this.b.equals(d14Var.b) && Double.compare(this.c, d14Var.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + ksb.h(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return qq6.i(ch0.o("Row(title=", this.a, ", iconAsset=", this.b, ", iconSize="), this.c, ")");
    }
}
