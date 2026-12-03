package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class aq8 extends w08 {
    public final float b;
    public final float c;
    public final float d;
    public final float e;

    public aq8(float f, float f2, float f3, float f4) {
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        boolean z = true;
        boolean z2 = (f >= 0.0f || Float.isNaN(f)) & (f2 >= 0.0f || Float.isNaN(f2)) & (f3 >= 0.0f || Float.isNaN(f3));
        if (f4 < 0.0f && !Float.isNaN(f4)) {
            z = false;
        }
        if (!z2 || !z) {
            m86.a("Padding must be non-negative");
        }
    }

    public final boolean equals(Object obj) {
        aq8 aq8Var = obj instanceof aq8 ? (aq8) obj : null;
        return aq8Var != null && ja4.b(this.b, aq8Var.b) && ja4.b(this.c, aq8Var.c) && ja4.b(this.d, aq8Var.d) && ja4.b(this.e, aq8Var.e);
    }

    @Override // defpackage.w08
    public final t08 f() {
        dq8 dq8Var = new dq8();
        dq8Var.C1 = this.b;
        dq8Var.D1 = this.c;
        dq8Var.E1 = this.d;
        dq8Var.F1 = this.e;
        dq8Var.G1 = true;
        return dq8Var;
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        dq8 dq8Var = (dq8) t08Var;
        dq8Var.C1 = this.b;
        dq8Var.D1 = this.c;
        dq8Var.E1 = this.d;
        dq8Var.F1 = this.e;
        dq8Var.G1 = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + ksb.f(ksb.f(ksb.f(Float.hashCode(this.b) * 31, this.c, 31), this.d, 31), this.e, 31);
    }
}
