package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
final class elb extends w08 {
    public final rn5 b;

    public elb(rn5 rn5Var) {
        this.b = rn5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof elb) && this.b.equals(((elb) obj).b);
    }

    @Override // defpackage.w08
    public final t08 f() {
        flb flbVar = new flb();
        flbVar.C1 = this.b;
        flbVar.E1 = 0L;
        flbVar.G1 = vv6.a;
        return flbVar;
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        flb flbVar = (flb) t08Var;
        flbVar.getClass();
        rn5 rn5Var = flbVar.C1;
        rn5 rn5Var2 = this.b;
        if (rn5Var.equals(rn5Var2)) {
            return;
        }
        flbVar.C1 = rn5Var2;
        flbVar.D1 = null;
        pof.b(flbVar);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "StateLayerClipElement(shape=" + this.b + ")";
    }
}
