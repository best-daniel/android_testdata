package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class f17 extends t08 implements dw6, sv6 {
    public lia C1;
    public td0 D1;

    @Override // defpackage.t08
    public final boolean P0() {
        return false;
    }

    @Override // defpackage.dw6
    public final ks7 d(ls7 ls7Var, fs7 fs7Var, long j) {
        fs7Var.getClass();
        p09 p09VarZ = fs7Var.z(j);
        return ls7Var.w(p09VarZ.a, p09VarZ.b, cn4.a, new e2(p09VarZ, 20));
    }

    @Override // defpackage.sv6
    public final void n(uv6 uv6Var) {
        uv6Var.getClass();
        uv6 uv6Var2 = this.C1.b;
        if (uv6Var2 != null) {
            if (!uv6Var2.r()) {
                uv6Var2 = null;
            }
            if (uv6Var2 == null) {
                return;
            }
            int iO = qr7.o(Float.intBitsToFloat((int) (uv6Var2.I(uv6Var, 0L) & 4294967295L)));
            td0 td0Var = this.D1;
            if (iO == td0Var.b) {
                return;
            }
            td0Var.b = iO;
            v3f.e(this);
        }
    }
}
