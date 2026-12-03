package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class fq8 extends w08 {
    public final eq8 b;

    public fq8(eq8 eq8Var) {
        this.b = eq8Var;
    }

    public final boolean equals(Object obj) {
        fq8 fq8Var = obj instanceof fq8 ? (fq8) obj : null;
        if (fq8Var == null) {
            return false;
        }
        return rg6.d(this.b, fq8Var.b);
    }

    @Override // defpackage.w08
    public final t08 f() {
        hq8 hq8Var = new hq8();
        hq8Var.C1 = this.b;
        return hq8Var;
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        ((hq8) t08Var).C1 = this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
