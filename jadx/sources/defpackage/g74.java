package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g74 extends l {
    public final byte[] X;
    public final byte[] Y;
    public final byte[] c;
    public final byte[] d;
    public final byte[] e;
    public final byte[] f;
    public final byte[] g;

    public g74(f74 f74Var, byte[] bArr, h74 h74Var) {
        int i;
        char c;
        int i2;
        super((Object) f74Var, true);
        int i3 = f74Var.a;
        new j4a(256);
        int i4 = 96;
        if (i3 != 2) {
            i = 5;
            if (i3 == 3) {
                i2 = 6;
                i4 = 128;
            } else {
                if (i3 != 5) {
                    oq3.n(qq6.f(i3, "The mode ", "is not supported by Crystals Dilithium!"));
                    throw null;
                }
                i2 = 8;
                i = 7;
            }
            c = 0;
        } else {
            i = 4;
            c = 0;
            i2 = 4;
        }
        new j4a(128);
        new j4a(256);
        if (c != 0 && c != 0) {
            ms4.h("Wrong Dilithium Gamma1!");
            throw null;
        }
        this.c = hrd.l(bArr, 0, 32);
        this.d = hrd.l(bArr, 32, 64);
        this.e = hrd.l(bArr, 64, 128);
        int i5 = (i * i4) + 128;
        this.f = hrd.l(bArr, 128, i5);
        int i6 = (i4 * i2) + i5;
        this.g = hrd.l(bArr, i5, i6);
        this.X = hrd.l(bArr, i6, (i2 * 416) + i6);
        if (h74Var != null) {
            this.Y = hrd.e(h74Var.d);
        } else {
            this.Y = null;
        }
    }

    public g74(f74 f74Var, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7) {
        super((Object) f74Var, true);
        this.c = hrd.e(bArr);
        this.d = hrd.e(bArr2);
        this.e = hrd.e(bArr3);
        this.f = hrd.e(bArr4);
        this.g = hrd.e(bArr5);
        this.X = hrd.e(bArr6);
        this.Y = hrd.e(bArr7);
    }
}
