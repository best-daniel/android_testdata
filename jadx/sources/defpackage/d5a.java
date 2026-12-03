package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d5a extends w4a {
    public final byte[] c;

    public d5a(byte[] bArr, String str) {
        super(false, str);
        if (bArr.length == 1056) {
            this.c = hrd.e(bArr);
        } else {
            oq3.n("'keyData' has invalid length");
            throw null;
        }
    }
}
