package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i88 extends l {
    public final byte[] c;

    public i88(g88 g88Var, byte[] bArr) {
        super((Object) g88Var, false);
        if (bArr.length == g88Var.a) {
            this.c = hrd.e(bArr);
        } else {
            oq3.n("'p' has invalid length");
            throw null;
        }
    }
}
