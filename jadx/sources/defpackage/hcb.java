package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hcb extends gv {
    public final byte[] b;
    public final fcb c;

    public hcb(fcb fcbVar, byte[] bArr) {
        super(false);
        int length = bArr.length;
        int i = fcbVar.c;
        if (length != (((((i * i) * i) * fcbVar.d) + 1) >>> 1) + 16) {
            oq3.n("'publicKey' has invalid length");
            throw null;
        }
        this.b = hrd.e(bArr);
        this.c = fcbVar;
    }
}
