package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fn9 {
    public static final fn9 e = new fn9(0.0f, 0.0f, 0.0f, 0.0f);
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public fn9(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public static fn9 b(fn9 fn9Var, float f, float f2, float f3, int i) {
        if ((i & 1) != 0) {
            f = fn9Var.a;
        }
        float f4 = fn9Var.b;
        if ((i & 4) != 0) {
            f2 = fn9Var.c;
        }
        if ((i & 8) != 0) {
            f3 = fn9Var.d;
        }
        return new fn9(f, f4, f2, f3);
    }

    public final boolean a(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return (fIntBitsToFloat >= this.a) & (fIntBitsToFloat < this.c) & (fIntBitsToFloat2 >= this.b) & (fIntBitsToFloat2 < this.d);
    }

    public final long c() {
        return (((long) Float.floatToRawIntBits(this.c)) << 32) | (((long) Float.floatToRawIntBits(this.d)) & 4294967295L);
    }

    public final long d() {
        float f = this.c;
        float f2 = this.a;
        float f3 = ((f - f2) / 2.0f) + f2;
        float f4 = this.d;
        float f5 = this.b;
        return (((long) Float.floatToRawIntBits(((f4 - f5) / 2.0f) + f5)) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32);
    }

    public final long e() {
        float f = this.c - this.a;
        return (((long) Float.floatToRawIntBits(this.d - this.b)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fn9)) {
            return false;
        }
        fn9 fn9Var = (fn9) obj;
        return Float.compare(this.a, fn9Var.a) == 0 && Float.compare(this.b, fn9Var.b) == 0 && Float.compare(this.c, fn9Var.c) == 0 && Float.compare(this.d, fn9Var.d) == 0;
    }

    public final long f() {
        return (((long) Float.floatToRawIntBits(this.a)) << 32) | (((long) Float.floatToRawIntBits(this.b)) & 4294967295L);
    }

    public final fn9 g(fn9 fn9Var) {
        return new fn9(Math.max(this.a, fn9Var.a), Math.max(this.b, fn9Var.b), Math.min(this.c, fn9Var.c), Math.min(this.d, fn9Var.d));
    }

    public final boolean h() {
        return (this.a >= this.c) | (this.b >= this.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + ksb.f(ksb.f(Float.hashCode(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final boolean i(fn9 fn9Var) {
        return (this.a < fn9Var.c) & (fn9Var.a < this.c) & (this.b < fn9Var.d) & (fn9Var.b < this.d);
    }

    public final fn9 j(float f, float f2) {
        return new fn9(this.a + f, this.b + f2, this.c + f, this.d + f2);
    }

    public final fn9 k(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new fn9(Float.intBitsToFloat(i) + this.a, Float.intBitsToFloat(i2) + this.b, Float.intBitsToFloat(i) + this.c, Float.intBitsToFloat(i2) + this.d);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + lad.e(this.a) + ", " + lad.e(this.b) + ", " + lad.e(this.c) + ", " + lad.e(this.d) + ')';
    }
}
