package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h5a extends gv {
    public final byte[] b;
    public final g5a c;

    public h5a(g5a g5aVar, byte[] bArr) {
        super(true);
        if (bArr.length != g5aVar.c) {
            oq3.n("'privateKey' has invalid length");
            throw null;
        }
        this.b = hrd.e(bArr);
        this.c = g5aVar;
    }
}
