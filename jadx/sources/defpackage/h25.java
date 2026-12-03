package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class h25 {
    public static final h25 d = new h25(0.0f, 0.0f, 0.0f);
    public final float a;
    public final float b;
    public final float c;

    public h25(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final h25 a(float f) {
        return new h25(this.a * f, this.b * f, this.c * f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h25)) {
            return false;
        }
        h25 h25Var = (h25) obj;
        return Float.compare(this.a, h25Var.a) == 0 && Float.compare(this.b, h25Var.b) == 0 && Float.compare(this.c, h25Var.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + ksb.f(Float.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Float3(x=");
        sb.append(this.a);
        sb.append(", y=");
        sb.append(this.b);
        sb.append(", z=");
        return px3.k(sb, this.c, ")");
    }
}
