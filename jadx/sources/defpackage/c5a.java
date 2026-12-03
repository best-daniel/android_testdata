package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class c5a extends w4a {
    public final byte[] c;

    public c5a(byte[] bArr, String str) {
        super(true, str);
        if (bArr.length == 1088) {
            this.c = hrd.e(bArr);
        } else {
            oq3.n("'keyData' has invalid length");
            throw null;
        }
    }
}
