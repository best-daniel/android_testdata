package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class e55 extends w08 {
    public final d55 b;

    public e55(d55 d55Var) {
        this.b = d55Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e55) && rg6.d(this.b, ((e55) obj).b);
    }

    @Override // defpackage.w08
    public final t08 f() {
        g55 g55Var = new g55();
        g55Var.C1 = this.b;
        return g55Var;
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        g55 g55Var = (g55) t08Var;
        g55Var.C1.a.k(g55Var);
        d55 d55Var = this.b;
        g55Var.C1 = d55Var;
        d55Var.a.b(g55Var);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.b + ')';
    }
}
