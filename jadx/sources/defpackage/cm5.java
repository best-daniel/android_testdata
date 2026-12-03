package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cm5 extends l {
    public final byte[] c;

    public cm5(bm5 bm5Var, byte[] bArr, int i) {
        super((Object) bm5Var, true);
        if (i == (11 << (bm5Var.a - 5)) + 8) {
            this.c = hrd.l(bArr, 0, i);
        } else {
            oq3.n("'len' does not match private key size");
            throw null;
        }
    }
}
