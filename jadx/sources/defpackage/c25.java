package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c25 {
    public final float a;
    public final float b;
    public final long c;

    public c25(float f, float f2, long j) {
        this.a = f;
        this.b = f2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c25)) {
            return false;
        }
        c25 c25Var = (c25) obj;
        return Float.compare(this.a, c25Var.a) == 0 && Float.compare(this.b, c25Var.b) == 0 && this.c == c25Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + ksb.f(Float.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        return "FlingInfo(initialVelocity=" + this.a + ", distance=" + this.b + ", duration=" + this.c + ')';
    }
}
