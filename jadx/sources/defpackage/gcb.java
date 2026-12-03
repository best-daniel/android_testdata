package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gcb extends gv {
    public final byte[] b;
    public final fcb c;

    public gcb(fcb fcbVar, byte[] bArr) {
        super(true);
        int length = bArr.length;
        int i = 48;
        if (!fcbVar.f) {
            int i2 = fcbVar.d;
            int i3 = fcbVar.c;
            int i4 = i3 * 4 * fcbVar.e;
            int i5 = fcbVar.b;
            int i6 = i5 * i5;
            int i7 = i5 * i3;
            i = 48 + ((((((((i6 + i7) + i7) * i3) + i4) + i7) * i2) + 1) >> 1);
        }
        if (length != i) {
            oq3.n("'privateKey' has invalid length");
            throw null;
        }
        this.b = hrd.e(bArr);
        this.c = fcbVar;
    }
}
