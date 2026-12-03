package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class a5a extends l {
    public final zm5 c;
    public final zm5 d;

    public a5a(z4a z4aVar, byte[] bArr) {
        super((Object) z4aVar, true);
        int iH = z4aVar.b.h();
        int i = iH * 4;
        if (bArr.length != i) {
            oq3.n("private key encoding does not match parameters");
            throw null;
        }
        int i2 = iH * 2;
        this.c = new zm5(hrd.l(bArr, 0, iH), hrd.l(bArr, iH, i2));
        int i3 = iH * 3;
        this.d = new zm5(hrd.l(bArr, i2, i3), hrd.l(bArr, i3, i));
    }

    public a5a(z4a z4aVar, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        super((Object) z4aVar, true);
        this.c = new zm5(bArr, bArr2);
        this.d = new zm5(bArr3, bArr4);
    }
}
