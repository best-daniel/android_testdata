package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class bz0 extends w08 {
    public final er b;

    public bz0(er erVar) {
        this.b = erVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bz0) {
            return this.b == ((bz0) obj).b;
        }
        return false;
    }

    @Override // defpackage.w08
    public final t08 f() {
        return new dz0(this.b);
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        dz0 dz0Var = (dz0) t08Var;
        er erVar = this.b;
        dz0Var.C1 = erVar;
        if (dz0Var.B1) {
            erVar.invoke(dz0Var.D1);
        }
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
