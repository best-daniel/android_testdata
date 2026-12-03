package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gq8 implements eq8 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public gq8(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        if (!((f >= 0.0f) & (f2 >= 0.0f) & (f3 >= 0.0f)) || !(f4 >= 0.0f)) {
            m86.a("Padding must be non-negative");
        }
    }

    @Override // defpackage.eq8
    public final float a() {
        return this.d;
    }

    @Override // defpackage.eq8
    public final float b(vv6 vv6Var) {
        return vv6Var == vv6.a ? this.a : this.c;
    }

    @Override // defpackage.eq8
    public final float c(vv6 vv6Var) {
        return vv6Var == vv6.a ? this.c : this.a;
    }

    @Override // defpackage.eq8
    public final float d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gq8)) {
            return false;
        }
        gq8 gq8Var = (gq8) obj;
        return ja4.b(this.a, gq8Var.a) && ja4.b(this.b, gq8Var.b) && ja4.b(this.c, gq8Var.c) && ja4.b(this.d, gq8Var.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + ksb.f(ksb.f(Float.hashCode(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + ((Object) ja4.c(this.a)) + ", top=" + ((Object) ja4.c(this.b)) + ", end=" + ((Object) ja4.c(this.c)) + ", bottom=" + ((Object) ja4.c(this.d)) + ')';
    }
}
