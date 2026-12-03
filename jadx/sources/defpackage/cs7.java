package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cs7 extends l {
    public final byte[] c;

    public cs7(bs7 bs7Var, byte[] bArr) {
        super((Object) bs7Var, true);
        if (bArr.length == bs7Var.b) {
            this.c = hrd.e(bArr);
        } else {
            oq3.n("'seed_sk' has invalid length");
            throw null;
        }
    }
}
