package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class eqa {
    public final /* synthetic */ int a;
    public final byte[] b;
    public final byte[] c;
    public final z64 d;
    public int e;
    public int f;

    public /* synthetic */ eqa(byte[] bArr, byte[] bArr2, z64 z64Var, int i) {
        this.a = i;
        this.b = bArr;
        this.c = bArr2;
        this.d = z64Var;
    }

    public final void a(int i, boolean z, byte[] bArr) {
        int i2 = this.a;
        byte[] bArr2 = this.c;
        byte[] bArr3 = this.b;
        z64 z64Var = this.d;
        switch (i2) {
            case 0:
                if (bArr.length - i < z64Var.f()) {
                    oq3.n("target length is less than digest size.");
                } else {
                    z64Var.update(bArr3, 0, bArr3.length);
                    z64Var.c((byte) (this.e >>> 24));
                    z64Var.c((byte) (this.e >>> 16));
                    z64Var.c((byte) (this.e >>> 8));
                    z64Var.c((byte) this.e);
                    z64Var.c((byte) (this.f >>> 8));
                    z64Var.c((byte) this.f);
                    z64Var.c((byte) -1);
                    z64Var.update(bArr2, 0, bArr2.length);
                    z64Var.a(bArr, i);
                    if (z) {
                        this.f++;
                    }
                }
                break;
            default:
                if (bArr.length - i < z64Var.f()) {
                    oq3.n("target length is less than digest size.");
                } else {
                    z64Var.update(bArr3, 0, bArr3.length);
                    z64Var.c((byte) (this.e >>> 24));
                    z64Var.c((byte) (this.e >>> 16));
                    z64Var.c((byte) (this.e >>> 8));
                    z64Var.c((byte) this.e);
                    z64Var.c((byte) (this.f >>> 8));
                    z64Var.c((byte) this.f);
                    z64Var.c((byte) -1);
                    z64Var.update(bArr2, 0, bArr2.length);
                    z64Var.a(bArr, i);
                    if (z) {
                        this.f++;
                    }
                }
                break;
        }
    }
}
