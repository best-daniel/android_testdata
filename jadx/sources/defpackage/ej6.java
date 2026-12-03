package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ej6 {
    public final float a;
    public final float b;
    public final float c;

    public ej6(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ej6)) {
            return false;
        }
        ej6 ej6Var = (ej6) obj;
        return Float.compare(this.a, ej6Var.a) == 0 && Float.compare(this.b, ej6Var.b) == 0 && Float.compare(this.c, ej6Var.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + ksb.f(Float.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Encoding(mMax=");
        sb.append(this.a);
        sb.append(", wMax=");
        sb.append(this.b);
        sb.append(", hMax=");
        return px3.k(sb, this.c, ")");
    }
}
