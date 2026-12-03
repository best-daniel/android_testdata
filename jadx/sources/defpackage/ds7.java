package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ds7 extends l {
    public final byte[] c;

    public ds7(bs7 bs7Var, byte[] bArr) {
        super((Object) bs7Var, false);
        if (bArr.length == bs7Var.c) {
            this.c = hrd.e(bArr);
        } else {
            oq3.n("'p' has invalid length");
            throw null;
        }
    }
}
