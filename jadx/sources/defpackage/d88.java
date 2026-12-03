package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d88 extends l {
    public final byte[] c;
    public final byte[] d;

    public d88(b88 b88Var, byte[] bArr) {
        super((Object) b88Var, false);
        if (bArr.length != b88Var.a) {
            oq3.n("'encoding' has invalid length");
            throw null;
        }
        byte[] bArrL = hrd.l(bArr, 0, 32);
        this.c = bArrL;
        this.d = hrd.l(bArr, bArrL.length, bArr.length);
    }
}
