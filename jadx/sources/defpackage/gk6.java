package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gk6 {
    public final h25 a;
    public final float b;
    public final h25 c;
    public final float d;

    public gk6(h25 h25Var, float f, h25 h25Var2, float f2) {
        this.a = h25Var;
        this.b = f;
        this.c = h25Var2;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gk6)) {
            return false;
        }
        gk6 gk6Var = (gk6) obj;
        return this.a.equals(gk6Var.a) && Float.compare(this.b, gk6Var.b) == 0 && this.c.equals(gk6Var.c) && Float.compare(this.d, gk6Var.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + ((this.c.hashCode() + ksb.f(this.a.hashCode() * 31, this.b, 31)) * 31);
    }

    public final String toString() {
        return "JaumPropLight(position=" + this.a + ", radius=" + this.b + ", color=" + this.c + ", white=" + this.d + ")";
    }
}
