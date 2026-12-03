package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hs8 implements as2 {
    public final byte[] a;
    public final as2 b;

    public hs8(kr6 kr6Var, byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        this.a = bArr2;
        this.b = kr6Var;
        System.arraycopy(bArr, 0, bArr2, 0, length);
    }
}
