package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
final class fn1 extends w08 {
    public final pz0 b;

    public fn1(pz0 pz0Var) {
        this.b = pz0Var;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof fn1) && ((fn1) obj).b == this.b;
    }

    @Override // defpackage.w08
    public final t08 f() {
        gn1 gn1Var = new gn1();
        gn1Var.C1 = this.b;
        return gn1Var;
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        gn1 gn1Var = (gn1) t08Var;
        gn1Var.getClass();
        gn1Var.C1 = this.b;
    }

    public final int hashCode() {
        return System.identityHashCode(this.b);
    }
}
