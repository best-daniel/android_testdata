package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class f2d extends w08 {
    public final t74 b;
    public final boolean c;
    public final bb5 d;
    public final Object e;

    public f2d(t74 t74Var, boolean z, bb5 bb5Var, Object obj) {
        this.b = t74Var;
        this.c = z;
        this.d = bb5Var;
        this.e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f2d.class != obj.getClass()) {
            return false;
        }
        f2d f2dVar = (f2d) obj;
        return this.b == f2dVar.b && this.c == f2dVar.c && this.e.equals(f2dVar.e);
    }

    @Override // defpackage.w08
    public final t08 f() {
        g2d g2dVar = new g2d();
        g2dVar.C1 = this.b;
        g2dVar.D1 = this.c;
        g2dVar.E1 = this.d;
        return g2dVar;
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        g2d g2dVar = (g2d) t08Var;
        g2dVar.C1 = this.b;
        g2dVar.D1 = this.c;
        g2dVar.E1 = this.d;
    }

    public final int hashCode() {
        return this.e.hashCode() + ksb.i(this.b.hashCode() * 31, 31, this.c);
    }
}
