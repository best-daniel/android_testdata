package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ij6 {
    public final float a;
    public final float b;
    public final h25 c;

    public ij6(float f, float f2, h25 h25Var) {
        this.a = f;
        this.b = f2;
        this.c = h25Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ij6)) {
            return false;
        }
        ij6 ij6Var = (ij6) obj;
        return Float.compare(this.a, ij6Var.a) == 0 && Float.compare(this.b, ij6Var.b) == 0 && this.c.equals(ij6Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ksb.f(Float.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        return "Recolor(scale=" + this.a + ", white=" + this.b + ", offset=" + this.c + ")";
    }
}
