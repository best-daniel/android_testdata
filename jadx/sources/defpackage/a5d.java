package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a5d extends t08 implements dw6 {
    public float C1;

    @Override // defpackage.dw6
    public final ks7 d(ls7 ls7Var, fs7 fs7Var, long j) {
        p09 p09VarZ = fs7Var.z(j);
        return ls7Var.w(p09VarZ.a, p09VarZ.b, cn4.a, new ro(24, p09VarZ, this));
    }

    public final String toString() {
        return ksb.q(new StringBuilder("ZIndexModifier(zIndex="), this.C1, ')');
    }
}
