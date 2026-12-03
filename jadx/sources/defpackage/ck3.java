package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ck3 extends ykf {
    public final ei b;

    public ck3(ei eiVar) {
        this.b = eiVar;
    }

    @Override // defpackage.ykf
    public final int b(int i, int i2, vv6 vv6Var, p09 p09Var, int i3) {
        int iT = p09Var.T(this.b.a);
        if (iT == Integer.MIN_VALUE) {
            return 0;
        }
        int i4 = i3 - iT;
        return vv6Var == vv6.b ? (i - i2) - i4 : i4;
    }

    @Override // defpackage.ykf
    public final Integer c(p09 p09Var) {
        return Integer.valueOf(p09Var.T(this.b.a));
    }
}
