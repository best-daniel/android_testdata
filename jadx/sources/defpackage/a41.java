package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a41 extends n99 {
    public static final a41 c = new a41(m41.a);

    @Override // defpackage.a2
    public final int d(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        return bArr.length;
    }

    @Override // defpackage.gv2, defpackage.a2
    public final void f(k53 k53Var, int i, Object obj) {
        w31 w31Var = (w31) obj;
        w31Var.getClass();
        byte bM = k53Var.m(this.b, i);
        w31Var.b(w31Var.d() + 1);
        byte[] bArr = w31Var.a;
        int i2 = w31Var.b;
        w31Var.b = i2 + 1;
        bArr[i2] = bM;
    }

    @Override // defpackage.a2
    public final Object g(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        w31 w31Var = new w31();
        w31Var.a = bArr;
        w31Var.b = bArr.length;
        w31Var.b(10);
        return w31Var;
    }

    @Override // defpackage.n99
    public final Object j() {
        return new byte[0];
    }

    @Override // defpackage.n99
    public final void k(l53 l53Var, Object obj, int i) {
        byte[] bArr = (byte[]) obj;
        l53Var.getClass();
        bArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            l53Var.m(this.b, i2, bArr[i2]);
        }
    }
}
