package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cr2 extends w08 {
    public final sc2 b;

    public cr2(sc2 sc2Var) {
        this.b = sc2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cr2) {
            return this.b == ((cr2) obj).b;
        }
        return false;
    }

    @Override // defpackage.w08
    public final t08 f() {
        br2 br2Var = new br2();
        br2Var.C1 = this.b;
        return br2Var;
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        br2 br2Var = (br2) t08Var;
        br2Var.C1 = this.b;
        gwe.d(br2Var);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
