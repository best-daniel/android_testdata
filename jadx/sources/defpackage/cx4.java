package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cx4 extends i0 {
    public byte[] a;

    public cx4(byte[] bArr) {
        this.a = bArr;
    }

    @Override // defpackage.i0, defpackage.a0
    public final q0 c() {
        b0 b0Var = new b0(0, false);
        b0Var.d(new vm3(this.a));
        an3 an3Var = new an3(b0Var, 0);
        an3Var.d = -1;
        return an3Var;
    }
}
