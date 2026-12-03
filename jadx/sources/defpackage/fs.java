package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
final class fs extends w08 {
    public final ls b;

    public fs(ls lsVar) {
        this.b = lsVar;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof fs) && ((fs) obj).b == this.b;
    }

    @Override // defpackage.w08
    public final t08 f() {
        return new gs(this.b);
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        gs gsVar = (gs) t08Var;
        gsVar.getClass();
        ls lsVar = gsVar.C1;
        ls lsVar2 = this.b;
        if (lsVar2 == lsVar) {
            return;
        }
        if (gsVar.B1) {
            lsVar.e.remove(gsVar);
            lsVar2.e.add(gsVar);
        }
        gsVar.C1 = lsVar2;
    }

    public final int hashCode() {
        return System.identityHashCode(this.b);
    }
}
