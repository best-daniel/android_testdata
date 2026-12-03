package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class gic extends w08 {
    public final f15 b;

    public gic(f15 f15Var) {
        this.b = f15Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof gic) {
            return ((gic) obj).b.equals(this.b);
        }
        return false;
    }

    @Override // defpackage.w08
    public final t08 f() {
        hic hicVar = new hic();
        hicVar.E1 = this.b;
        return hicVar;
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        hic hicVar = (hic) t08Var;
        f15 f15Var = hicVar.E1;
        f15 f15Var2 = this.b;
        if (f15Var2.equals(f15Var)) {
            return;
        }
        hicVar.E1 = f15Var2;
        hicVar.b1();
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
