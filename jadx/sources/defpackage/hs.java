package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
final class hs extends w08 {
    public final es b;
    public final fs0 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    public hs(es esVar, fs0 fs0Var, boolean z, boolean z2, boolean z3, boolean z4) {
        this.b = esVar;
        this.c = fs0Var;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = z4;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hs)) {
            return false;
        }
        hs hsVar = (hs) obj;
        return hsVar.b == this.b && hsVar.c.equals(this.c) && hsVar.d == this.d && hsVar.e == this.e && hsVar.f == this.f && hsVar.g == this.g;
    }

    @Override // defpackage.w08
    public final t08 f() {
        is isVar = new is();
        isVar.C1 = this.b;
        isVar.D1 = this.c;
        isVar.E1 = this.d;
        isVar.F1 = this.e;
        isVar.G1 = this.f;
        isVar.H1 = this.g;
        return isVar;
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        is isVar = (is) t08Var;
        isVar.getClass();
        isVar.C1 = this.b;
        isVar.D1 = this.c;
        isVar.E1 = this.d;
        isVar.F1 = this.e;
        isVar.G1 = this.f;
        isVar.H1 = this.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + ksb.i(ksb.i(ksb.i((this.c.hashCode() + (System.identityHashCode(this.b) * 31)) * 31, 31, this.d), 31, this.e), 31, this.f);
    }
}
