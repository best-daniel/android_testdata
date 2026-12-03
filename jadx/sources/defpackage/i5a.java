package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i5a extends gv {
    public final byte[] b;
    public final g5a c;

    public i5a(g5a g5aVar, byte[] bArr) {
        super(false);
        if (bArr.length != g5aVar.b) {
            oq3.n("'publicKey' has invalid length");
            throw null;
        }
        this.b = hrd.e(bArr);
        this.c = g5aVar;
    }
}
