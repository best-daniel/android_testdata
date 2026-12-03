package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fk5 extends l {
    public final byte[] c;

    public fk5(dk5 dk5Var, byte[] bArr) {
        super((Object) dk5Var, false);
        if (bArr.length == dk5Var.e) {
            this.c = hrd.e(bArr);
        } else {
            oq3.n("'p' has invalid length");
            throw null;
        }
    }
}
