package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class f25 {
    public static final f25 c = new f25(0.0f, 0.0f);
    public final float a;
    public final float b;

    public f25(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final f25 a(f25 f25Var) {
        return new f25(this.a / f25Var.a, this.b / f25Var.b);
    }

    public final f25 b(f25 f25Var) {
        f25Var.getClass();
        return new f25(this.a - f25Var.a, this.b - f25Var.b);
    }

    public final f25 c(f25 f25Var) {
        f25Var.getClass();
        return new f25(this.a + f25Var.a, this.b + f25Var.b);
    }

    public final f25 d(float f) {
        return new f25(this.a * f, this.b * f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f25)) {
            return false;
        }
        f25 f25Var = (f25) obj;
        return Float.compare(this.a, f25Var.a) == 0 && Float.compare(this.b, f25Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Float2(x=" + this.a + ", y=" + this.b + ")";
    }
}
