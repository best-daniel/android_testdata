package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bx0 extends n99 {
    public static final bx0 c = new bx0(cx0.a);

    @Override // defpackage.a2
    public final int d(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        zArr.getClass();
        return zArr.length;
    }

    @Override // defpackage.gv2, defpackage.a2
    public final void f(k53 k53Var, int i, Object obj) {
        yw0 yw0Var = (yw0) obj;
        yw0Var.getClass();
        boolean zS = k53Var.s(this.b, i);
        yw0Var.b(yw0Var.d() + 1);
        boolean[] zArr = yw0Var.a;
        int i2 = yw0Var.b;
        yw0Var.b = i2 + 1;
        zArr[i2] = zS;
    }

    @Override // defpackage.a2
    public final Object g(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        zArr.getClass();
        yw0 yw0Var = new yw0();
        yw0Var.a = zArr;
        yw0Var.b = zArr.length;
        yw0Var.b(10);
        return yw0Var;
    }

    @Override // defpackage.n99
    public final Object j() {
        return new boolean[0];
    }

    @Override // defpackage.n99
    public final void k(l53 l53Var, Object obj, int i) {
        boolean[] zArr = (boolean[]) obj;
        l53Var.getClass();
        zArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            l53Var.p(this.b, i2, zArr[i2]);
        }
    }
}
