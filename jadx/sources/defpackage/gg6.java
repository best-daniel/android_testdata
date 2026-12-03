package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class gg6 extends w08 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gg6 ? (gg6) obj : null) != null;
    }

    @Override // defpackage.w08
    public final t08 f() {
        hg6 hg6Var = new hg6(0);
        hg6Var.D1 = kg6.a;
        hg6Var.E1 = true;
        return hg6Var;
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        hg6 hg6Var = (hg6) t08Var;
        hg6Var.D1 = kg6.a;
        hg6Var.E1 = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (kg6.a.hashCode() * 31);
    }
}
