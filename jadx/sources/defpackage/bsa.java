package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class bsa extends w08 {
    public final boolean b;
    public final r58 c;
    public final n76 d;
    public final boolean e;
    public final ex9 f;
    public final ma5 g;

    public bsa(boolean z, r58 r58Var, n76 n76Var, boolean z2, ex9 ex9Var, ma5 ma5Var) {
        this.b = z;
        this.c = r58Var;
        this.d = n76Var;
        this.e = z2;
        this.f = ex9Var;
        this.g = ma5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bsa.class != obj.getClass()) {
            return false;
        }
        bsa bsaVar = (bsa) obj;
        return this.b == bsaVar.b && rg6.d(this.c, bsaVar.c) && rg6.d(this.d, bsaVar.d) && this.e == bsaVar.e && rg6.d(this.f, bsaVar.f) && this.g == bsaVar.g;
    }

    @Override // defpackage.w08
    public final t08 f() {
        esa esaVar = new esa(this.c, this.d, false, this.e, null, this.f, this.g);
        esaVar.b2 = this.b;
        return esaVar;
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        esa esaVar = (esa) t08Var;
        boolean z = esaVar.b2;
        boolean z2 = this.b;
        if (z != z2) {
            esaVar.b2 = z2;
            gwe.d(esaVar);
        }
        esaVar.o1(this.c, this.d, false, this.e, null, this.f, this.g);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.b) * 31;
        r58 r58Var = this.c;
        int iHashCode2 = (iHashCode + (r58Var != null ? r58Var.hashCode() : 0)) * 31;
        n76 n76Var = this.d;
        int i = ksb.i(ksb.i((iHashCode2 + (n76Var != null ? n76Var.hashCode() : 0)) * 31, 31, false), 31, this.e);
        ex9 ex9Var = this.f;
        return this.g.hashCode() + ((i + (ex9Var != null ? Integer.hashCode(ex9Var.a) : 0)) * 31);
    }
}
