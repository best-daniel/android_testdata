package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dx4 extends l {
    public final byte[] c;

    public dx4(zw4 zw4Var, byte[] bArr) {
        super((Object) zw4Var, false);
        if (bArr.length == ((1 << zw4Var.b) * 14) / 8) {
            this.c = hrd.e(bArr);
        } else {
            oq3.n("'H' has invalid length");
            throw null;
        }
    }
}
