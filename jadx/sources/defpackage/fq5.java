package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fq5 {
    public final int a;
    public final int b;
    public final int c;

    public fq5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fq5)) {
            return false;
        }
        fq5 fq5Var = (fq5) obj;
        return this.a == fq5Var.a && this.b == fq5Var.b && this.c == fq5Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + px3.c(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return ch0.h(this.c, ")", ch0.n("Rgb(red=", this.a, ", green=", this.b, ", blue="));
    }
}
