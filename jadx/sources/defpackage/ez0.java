package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class ez0 extends w08 {
    public final gz0 b;

    public ez0(gz0 gz0Var) {
        this.b = gz0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ez0) {
            return rg6.d(this.b, ((ez0) obj).b);
        }
        return false;
    }

    @Override // defpackage.w08
    public final t08 f() {
        hz0 hz0Var = new hz0();
        hz0Var.C1 = this.b;
        return hz0Var;
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        hz0 hz0Var = (hz0) t08Var;
        gz0 gz0Var = hz0Var.C1;
        if (gz0Var != null) {
            gz0Var.a.k(hz0Var);
        }
        gz0 gz0Var2 = this.b;
        if (gz0Var2 != null) {
            gz0Var2.a.b(hz0Var);
        }
        hz0Var.C1 = gz0Var2;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
