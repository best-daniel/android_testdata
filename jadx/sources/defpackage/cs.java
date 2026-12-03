package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
final class cs extends w08 {
    public final es b;

    public cs(es esVar) {
        this.b = esVar;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof cs) && ((cs) obj).b == this.b;
    }

    @Override // defpackage.w08
    public final t08 f() {
        ds dsVar = new ds();
        dsVar.C1 = this.b;
        return dsVar;
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        ds dsVar = (ds) t08Var;
        dsVar.getClass();
        dsVar.C1 = this.b;
    }

    public final int hashCode() {
        return System.identityHashCode(this.b);
    }
}
