package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class bz6 extends w08 {
    public final fz6 b;

    public bz6(fz6 fz6Var) {
        this.b = fz6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bz6) && this.b == ((bz6) obj).b;
    }

    @Override // defpackage.w08
    public final t08 f() {
        cz6 cz6Var = new cz6();
        cz6Var.C1 = this.b;
        return cz6Var;
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        cz6 cz6Var = (cz6) t08Var;
        fz6 fz6Var = cz6Var.C1;
        fz6 fz6Var2 = this.b;
        if (rg6.d(fz6Var, fz6Var2) || !cz6Var.a.B1) {
            return;
        }
        fz6 fz6Var3 = cz6Var.C1;
        fz6Var3.e();
        fz6Var3.b = null;
        fz6Var3.c = -1;
        fz6Var2.j = cz6Var;
        cz6Var.C1 = fz6Var2;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "DisplayingDisappearingItemsElement(animator=" + this.b + ')';
    }
}
