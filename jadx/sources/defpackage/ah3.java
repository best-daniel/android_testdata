package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ah3 extends w08 {
    public final rcc b;
    public final t3c c;
    public final t17 d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final qh8 h;
    public final l3c i;
    public final l56 j;
    public final d55 k;

    public ah3(rcc rccVar, t3c t3cVar, t17 t17Var, boolean z, boolean z2, boolean z3, qh8 qh8Var, l3c l3cVar, l56 l56Var, d55 d55Var) {
        this.b = rccVar;
        this.c = t3cVar;
        this.d = t17Var;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = qh8Var;
        this.i = l3cVar;
        this.j = l56Var;
        this.k = d55Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ah3) {
            ah3 ah3Var = (ah3) obj;
            if (this.b.equals(ah3Var.b) && rg6.d(this.c, ah3Var.c) && this.d == ah3Var.d && this.e == ah3Var.e && this.f == ah3Var.f && this.g == ah3Var.g && this.h.equals(ah3Var.h) && this.i == ah3Var.i && rg6.d(this.j, ah3Var.j) && rg6.d(this.k, ah3Var.k)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.w08
    public final t08 f() {
        dh3 dh3Var = new dh3();
        dh3Var.E1 = this.b;
        dh3Var.F1 = this.c;
        dh3Var.G1 = this.d;
        dh3Var.H1 = this.e;
        dh3Var.I1 = this.f;
        dh3Var.J1 = this.g;
        dh3Var.K1 = this.h;
        l3c l3cVar = this.i;
        dh3Var.L1 = l3cVar;
        dh3Var.M1 = this.j;
        dh3Var.N1 = this.k;
        l3cVar.g = new bh3(dh3Var, 4);
        return dh3Var;
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        dh3 dh3Var = (dh3) t08Var;
        boolean z = dh3Var.I1;
        boolean z2 = z && !dh3Var.H1;
        boolean z3 = dh3Var.J1;
        l56 l56Var = dh3Var.M1;
        l3c l3cVar = dh3Var.L1;
        boolean z4 = this.e;
        boolean z5 = this.f;
        boolean z6 = z5 && !z4;
        dh3Var.E1 = this.b;
        t3c t3cVar = this.c;
        dh3Var.F1 = t3cVar;
        dh3Var.G1 = this.d;
        dh3Var.H1 = z4;
        dh3Var.I1 = z5;
        dh3Var.K1 = this.h;
        l3c l3cVar2 = this.i;
        dh3Var.L1 = l3cVar2;
        l56 l56Var2 = this.j;
        dh3Var.M1 = l56Var2;
        dh3Var.N1 = this.k;
        if (z5 != z || z6 != z2 || !rg6.d(l56Var2, l56Var) || this.g != z3 || !p5c.c(t3cVar.b)) {
            gwe.d(dh3Var);
        }
        if (l3cVar2 != l3cVar) {
            l3cVar2.g = new bh3(dh3Var, 0);
        }
    }

    public final int hashCode() {
        return this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ksb.i(ksb.i(ksb.i((this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31, 31, this.e), 31, this.f), 31, this.g)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CoreTextFieldSemanticsModifier(transformedText=" + this.b + ", value=" + this.c + ", state=" + this.d + ", readOnly=" + this.e + ", enabled=" + this.f + ", isPassword=" + this.g + ", offsetMapping=" + this.h + ", manager=" + this.i + ", imeOptions=" + this.j + ", focusRequester=" + this.k + ')';
    }
}
