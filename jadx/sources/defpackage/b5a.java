package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b5a extends l {
    public final zm5 c;

    public b5a(z4a z4aVar, byte[] bArr) {
        super((Object) z4aVar, false);
        int iH = z4aVar.b.h();
        int i = iH * 2;
        if (bArr.length == i) {
            this.c = new zm5(hrd.l(bArr, 0, iH), hrd.l(bArr, iH, i));
        } else {
            oq3.n("public key encoding does not match parameters");
            throw null;
        }
    }
}
