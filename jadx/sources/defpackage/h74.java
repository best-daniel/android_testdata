package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h74 extends l {
    public final byte[] c;
    public final byte[] d;

    public h74(f74 f74Var, byte[] bArr) {
        super((Object) f74Var, false);
        this.c = hrd.l(bArr, 0, 32);
        this.d = hrd.l(bArr, 32, bArr.length);
    }

    public h74(f74 f74Var, byte[] bArr, byte[] bArr2) {
        super((Object) f74Var, false);
        this.c = hrd.e(bArr);
        this.d = hrd.e(bArr2);
    }
}
