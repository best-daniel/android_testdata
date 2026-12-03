package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g {
    public final short a;
    public final byte[] b;
    public final byte[] c;
    public long d = 0;
    public final h e;

    public g(short s, byte[] bArr, byte[] bArr2) {
        this.b = bArr;
        this.c = bArr2;
        this.a = s;
        if (s != 1 && s != 2) {
            if (s != 3) {
                return;
            }
            this.e = new zn1();
        } else {
            j jVarH = j.h();
            vb5 vb5Var = new vb5();
            zw9 zw9Var = new zw9(28, false);
            vb5Var.a = jVarH;
            vb5Var.b = zw9Var;
            this.e = vb5Var;
        }
    }

    public final byte[] a(int i, boolean z, byte[] bArr, byte[] bArr2) {
        short s = this.a;
        if (s != 1 && s != 2 && s != 3) {
            oq3.j("Export only mode, cannot be used to seal/open");
            return null;
        }
        byte[] bArr3 = this.b;
        kr6 kr6Var = new kr6(bArr3, bArr3.length);
        byte[] bArr4 = new byte[8];
        eof.h(this.d, 0, bArr4);
        byte[] bArrE = hrd.e(this.c);
        int length = bArrE.length - 8;
        for (int i2 = 0; i2 < 8; i2++) {
            int i3 = length + i2;
            bArrE[i3] = (byte) (bArrE[i3] ^ bArr4[i2]);
        }
        hs8 hs8Var = new hs8(kr6Var, bArrE);
        h hVar = this.e;
        hVar.c(z, hs8Var);
        hVar.d(bArr, bArr.length);
        int iE = hVar.e(i);
        byte[] bArr5 = new byte[iE];
        int iB = hVar.b(i, bArr2, bArr5);
        if (hVar.a(bArr5, iB) + iB != iE) {
            g8a.p();
            return null;
        }
        long j = this.d;
        if (j != -1) {
            this.d = j + 1;
            return bArr5;
        }
        oq3.j("HPKE message limit reached");
        return null;
    }
}
