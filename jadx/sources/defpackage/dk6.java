package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dk6 {
    public static final /* synthetic */ int m = 0;
    public final f25 a;
    public final f25 b;
    public final float c;
    public final f25 d;
    public final f25 e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final lj6 k;
    public final mi6 l;

    static {
        lj6 lj6Var = lj6.q;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public dk6(f25 f25Var, f25 f25Var2, float f, f25 f25Var3, f25 f25Var4, float f2, float f3, float f4, float f5, lj6 lj6Var, int i) {
        int i2 = i & 1;
        f25 f25Var5 = f25.c;
        this(i2 != 0 ? f25Var5 : f25Var, (i & 2) != 0 ? new f25(1.0f, 1.0f) : f25Var2, (i & 4) != 0 ? 0.0f : f, (i & 8) != 0 ? f25Var5 : f25Var3, (i & 16) != 0 ? f25Var5 : f25Var4, 0.38f, (i & 64) != 0 ? 0.0f : f2, (i & 128) != 0 ? 0.0f : f3, (i & 256) != 0 ? 0.0f : f4, (i & 512) != 0 ? 0.0f : f5, (i & 1024) != 0 ? lj6.q : lj6Var, new mi6());
    }

    public static dk6 a(dk6 dk6Var, lj6 lj6Var, mi6 mi6Var, int i) {
        f25 f25Var = dk6Var.a;
        f25 f25Var2 = dk6Var.b;
        float f = dk6Var.c;
        f25 f25Var3 = dk6Var.d;
        f25 f25Var4 = dk6Var.e;
        float f2 = dk6Var.f;
        float f3 = dk6Var.g;
        float f4 = dk6Var.h;
        float f5 = dk6Var.i;
        float f6 = dk6Var.j;
        if ((i & 1024) != 0) {
            lj6Var = dk6Var.k;
        }
        lj6 lj6Var2 = lj6Var;
        f25Var.getClass();
        f25Var2.getClass();
        f25Var3.getClass();
        f25Var4.getClass();
        lj6Var2.getClass();
        return new dk6(f25Var, f25Var2, f, f25Var3, f25Var4, f2, f3, f4, f5, f6, lj6Var2, mi6Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dk6)) {
            return false;
        }
        dk6 dk6Var = (dk6) obj;
        return rg6.d(this.a, dk6Var.a) && rg6.d(this.b, dk6Var.b) && Float.compare(this.c, dk6Var.c) == 0 && rg6.d(this.d, dk6Var.d) && rg6.d(this.e, dk6Var.e) && Float.compare(this.f, dk6Var.f) == 0 && Float.compare(this.g, dk6Var.g) == 0 && Float.compare(this.h, dk6Var.h) == 0 && Float.compare(this.i, dk6Var.i) == 0 && Float.compare(this.j, dk6Var.j) == 0 && rg6.d(this.k, dk6Var.k) && rg6.d(this.l, dk6Var.l);
    }

    public final int hashCode() {
        return this.l.hashCode() + ((this.k.hashCode() + ksb.f(ksb.f(ksb.f(ksb.f(ksb.f((this.e.hashCode() + ((this.d.hashCode() + ksb.f((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, this.c, 31)) * 31)) * 31, this.f, 31), this.g, 31), this.h, 31), this.i, 31), this.j, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JaumPose(translation=");
        sb.append(this.a);
        sb.append(", scale=");
        sb.append(this.b);
        sb.append(", shear=");
        sb.append(this.c);
        sb.append(", grab=");
        sb.append(this.d);
        sb.append(", pull=");
        sb.append(this.e);
        sb.append(", pullRadius=");
        sb.append(this.f);
        sb.append(", jiggleAmplitude=");
        ksb.t(sb, this.g, ", jigglePhase=", this.h, ", lift=");
        ksb.t(sb, this.i, ", excitement=", this.j, ", expression=");
        sb.append(this.k);
        sb.append(", activity=");
        sb.append(this.l);
        sb.append(")");
        return sb.toString();
    }

    public dk6(f25 f25Var, f25 f25Var2, float f, f25 f25Var3, f25 f25Var4, float f2, float f3, float f4, float f5, float f6, lj6 lj6Var, mi6 mi6Var) {
        f25Var.getClass();
        f25Var2.getClass();
        f25Var3.getClass();
        f25Var4.getClass();
        lj6Var.getClass();
        this.a = f25Var;
        this.b = f25Var2;
        this.c = f;
        this.d = f25Var3;
        this.e = f25Var4;
        this.f = f2;
        this.g = f3;
        this.h = f4;
        this.i = f5;
        this.j = f6;
        this.k = lj6Var;
        this.l = mi6Var;
    }
}
