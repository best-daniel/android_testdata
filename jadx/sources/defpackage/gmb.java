package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
final class gmb extends w08 {
    public final jmb b;
    public final lia c;
    public final String d;
    public final boolean e;
    public final ot2 f;

    public gmb(jmb jmbVar, lia liaVar, String str, boolean z, ot2 ot2Var) {
        this.b = jmbVar;
        this.c = liaVar;
        this.d = str;
        this.e = z;
        this.f = ot2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gmb)) {
            return false;
        }
        gmb gmbVar = (gmb) obj;
        return gmbVar.b == this.b && gmbVar.c == this.c && rg6.d(gmbVar.d, this.d) && gmbVar.e == this.e && gmbVar.f == this.f;
    }

    @Override // defpackage.w08
    public final t08 f() {
        return new imb(this.b, this.c, this.d, this.e, this.f);
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        imb imbVar = (imb) t08Var;
        imbVar.getClass();
        imbVar.C1 = this.b;
        imbVar.D1 = this.c;
        imbVar.E1 = this.d;
        imbVar.F1 = this.e;
        imbVar.G1 = this.f;
        obb obbVar = (obb) imbVar.H1;
        obbVar.m(obbVar.k() + 1);
        v3f.f(imbVar);
        imbVar.a1();
    }

    public final int hashCode() {
        int iIdentityHashCode = (System.identityHashCode(this.c) + (System.identityHashCode(this.b) * 31)) * 31;
        String str = this.d;
        return System.identityHashCode(this.f) + ksb.i((iIdentityHashCode + (str != null ? str.hashCode() : 0)) * 31, 31, this.e);
    }
}
