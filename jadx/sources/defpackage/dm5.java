package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dm5 extends l {
    public final byte[] c;

    public dm5(bm5 bm5Var, byte[] bArr, int i) {
        super((Object) bm5Var, false);
        int i2 = 10 - bm5Var.a;
        if (i == ((1 >> i2) * 842) + ((2 >> i2) * 574) + 450) {
            this.c = hrd.l(bArr, 0, i);
        } else {
            oq3.n("'len' does not match public key size");
            throw null;
        }
    }
}
