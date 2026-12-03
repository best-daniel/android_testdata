package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
final class e17 extends w08 {
    public final lia b;
    public final td0 c;

    public e17(lia liaVar, td0 td0Var) {
        liaVar.getClass();
        this.b = liaVar;
        this.c = td0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e17) {
            e17 e17Var = (e17) obj;
            return rg6.d(this.b, e17Var.b) && this.c == e17Var.c;
        }
        return false;
    }

    @Override // defpackage.w08
    public final t08 f() {
        lia liaVar = this.b;
        liaVar.getClass();
        f17 f17Var = new f17();
        f17Var.C1 = liaVar;
        f17Var.D1 = this.c;
        return f17Var;
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        f17 f17Var = (f17) t08Var;
        f17Var.getClass();
        lia liaVar = this.b;
        liaVar.getClass();
        f17Var.C1 = liaVar;
        f17Var.D1 = this.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "LazyTopInContentElement(scroll=" + this.b + ", top=" + this.c + ")";
    }
}
