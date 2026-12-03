package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class cd extends w08 {
    public final bb5 b;

    public cd(bb5 bb5Var) {
        this.b = bb5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cd) {
            return this.b == ((cd) obj).b;
        }
        return false;
    }

    @Override // defpackage.w08
    public final t08 f() {
        dd ddVar = new dd();
        ddVar.E1 = this.b;
        y1 y1Var = new y1(ddVar, 3);
        bd bdVar = new bd();
        bdVar.C1 = y1Var;
        ddVar.a1(bdVar);
        return ddVar;
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        ((dd) t08Var).E1 = this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
