package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b4d extends i0 {
    public final byte[] a;
    public final byte[] b;

    public b4d(byte[] bArr, byte[] bArr2) {
        this.a = hrd.e(bArr);
        this.b = hrd.e(bArr2);
    }

    @Override // defpackage.i0, defpackage.a0
    public final q0 c() {
        b0 b0Var = new b0(3);
        b0Var.d(g0.e);
        b0Var.d(new vm3(this.a));
        b0Var.d(new vm3(this.b));
        an3 an3Var = new an3(b0Var, 0);
        an3Var.d = -1;
        return an3Var;
    }
}
