package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class i25 {
    public static final i25 e = new i25(0.0f, 0.0f, 0.0f, 0.0f);
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public i25(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public static i25 a(i25 i25Var, int i) {
        return new i25(i25Var.a, i25Var.b, (i & 4) != 0 ? i25Var.c : 0.0f, (i & 8) != 0 ? i25Var.d : 0.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i25)) {
            return false;
        }
        i25 i25Var = (i25) obj;
        return Float.compare(this.a, i25Var.a) == 0 && Float.compare(this.b, i25Var.b) == 0 && Float.compare(this.c, i25Var.c) == 0 && Float.compare(this.d, i25Var.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + ksb.f(ksb.f(Float.hashCode(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        return "Float4(x=" + this.a + ", y=" + this.b + ", z=" + this.c + ", w=" + this.d + ")";
    }
}
