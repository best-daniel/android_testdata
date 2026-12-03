package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class hja extends w08 {
    public final tja b;
    public final an8 c;
    public final boolean d;
    public final boolean e;
    public final b25 f;
    public final r58 g;
    public final mz0 h;
    public final boolean i;
    public final gp8 j;

    public hja(mz0 mz0Var, b25 b25Var, r58 r58Var, an8 an8Var, gp8 gp8Var, tja tjaVar, boolean z, boolean z2, boolean z3) {
        this.b = tjaVar;
        this.c = an8Var;
        this.d = z;
        this.e = z2;
        this.f = b25Var;
        this.g = r58Var;
        this.h = mz0Var;
        this.i = z3;
        this.j = gp8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hja.class != obj.getClass()) {
            return false;
        }
        hja hjaVar = (hja) obj;
        return this.b.equals(hjaVar.b) && this.c == hjaVar.c && this.d == hjaVar.d && this.e == hjaVar.e && rg6.d(this.f, hjaVar.f) && rg6.d(this.g, hjaVar.g) && rg6.d(this.h, hjaVar.h) && this.i == hjaVar.i && rg6.d(this.j, hjaVar.j);
    }

    @Override // defpackage.w08
    public final t08 f() {
        ija ijaVar = new ija();
        ijaVar.E1 = this.b;
        ijaVar.F1 = this.c;
        ijaVar.G1 = this.d;
        ijaVar.H1 = this.e;
        ijaVar.I1 = this.f;
        ijaVar.J1 = this.g;
        ijaVar.K1 = this.h;
        ijaVar.L1 = this.i;
        ijaVar.M1 = this.j;
        return ijaVar;
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        ((ija) t08Var).f1(this.h, this.f, this.g, this.c, this.j, this.b, this.i, this.d, this.e);
    }

    public final int hashCode() {
        int i = ksb.i(ksb.i((this.c.hashCode() + (this.b.hashCode() * 31)) * 31, 31, this.d), 31, this.e);
        b25 b25Var = this.f;
        int iHashCode = (i + (b25Var != null ? b25Var.hashCode() : 0)) * 31;
        r58 r58Var = this.g;
        int iHashCode2 = (iHashCode + (r58Var != null ? r58Var.hashCode() : 0)) * 31;
        mz0 mz0Var = this.h;
        int i2 = ksb.i((iHashCode2 + (mz0Var != null ? mz0Var.hashCode() : 0)) * 31, 31, this.i);
        gp8 gp8Var = this.j;
        return i2 + (gp8Var != null ? gp8Var.hashCode() : 0);
    }
}
