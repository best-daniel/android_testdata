package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class ec4<T> extends w08 {
    public final ej b;
    public final bb5 c;

    public ec4(ej ejVar, bb5 bb5Var) {
        this.b = ejVar;
        this.c = bb5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ec4)) {
            return false;
        }
        ec4 ec4Var = (ec4) obj;
        return rg6.d(this.b, ec4Var.b) && this.c == ec4Var.c;
    }

    @Override // defpackage.w08
    public final t08 f() {
        gc4 gc4Var = new gc4();
        gc4Var.C1 = this.b;
        gc4Var.D1 = this.c;
        gc4Var.E1 = an8.a;
        return gc4Var;
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        gc4 gc4Var = (gc4) t08Var;
        gc4Var.C1 = this.b;
        gc4Var.D1 = this.c;
        gc4Var.E1 = an8.a;
    }

    public final int hashCode() {
        return an8.a.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }
}
