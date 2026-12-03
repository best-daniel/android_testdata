package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
final class i89 extends w08 {
    public final o89 b;
    public final boolean c;
    public final s79 d;

    public i89(o89 o89Var, boolean z, s79 s79Var) {
        o89Var.getClass();
        this.b = o89Var;
        this.c = z;
        this.d = s79Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i89)) {
            return false;
        }
        i89 i89Var = (i89) obj;
        return rg6.d(this.b, i89Var.b) && this.c == i89Var.c && rg6.d(this.d, i89Var.d);
    }

    @Override // defpackage.w08
    public final t08 f() {
        return new k89(this.b, this.c, this.d);
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        k89 k89Var = (k89) t08Var;
        k89Var.getClass();
        o89 o89Var = this.b;
        o89Var.getClass();
        k89Var.C1 = o89Var;
        k89Var.D1 = this.c;
        s79 s79Var = k89Var.E1;
        s79 s79Var2 = this.d;
        if (s79Var2 != s79Var) {
            ekb ekbVar = k89Var.J1;
            if (ekbVar != null) {
                ekbVar.cancel(null);
            }
            k89Var.E1 = s79Var2;
            if (s79Var2 == null) {
                s79Var2 = k89Var.H1;
            }
            k89Var.Q1 = new iq8(7, k89Var, s79Var2.a);
            k89Var.P1 = false;
            if (k89Var.B1) {
                v3f.f(k89Var);
            }
        }
        if (k89Var.B1) {
            k89Var.a1();
        }
    }

    public final int hashCode() {
        int i = ksb.i(this.b.hashCode() * 31, 31, this.c);
        s79 s79Var = this.d;
        return i + (s79Var == null ? 0 : s79Var.hashCode());
    }

    public final String toString() {
        return "PressMotionElement(press=" + this.b + ", glassSurface=" + this.c + ", dim=" + this.d + ")";
    }
}
