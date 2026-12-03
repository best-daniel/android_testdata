package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ek5 extends l {
    public final byte[] c;

    public ek5(dk5 dk5Var, byte[] bArr) {
        super((Object) dk5Var, true);
        if (bArr.length == dk5Var.f) {
            this.c = hrd.e(bArr);
        } else {
            oq3.n("'seed_sk' has invalid length");
            throw null;
        }
    }
}
