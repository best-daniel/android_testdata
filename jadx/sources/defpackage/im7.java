package defpackage;

import javax.security.auth.Destroyable;

/* JADX INFO: loaded from: classes2.dex */
public final class im7 extends l implements Destroyable {
    public final byte[] X;
    public final byte[] Y;
    public final byte[] Z;
    public final byte[] c;
    public final byte[] d;
    public final byte[] e;
    public final byte[] f;
    public final byte[] g;
    public final int y1;
    public volatile boolean z1;

    public im7(hm7 hm7Var, byte[] bArr, jm7 jm7Var) throws Throwable {
        im7 im7Var;
        int i;
        Throwable th;
        byte[] bArr2;
        byte[] bArr3;
        super((Object) hm7Var, true);
        gm7 gm7Var = new gm7(hm7Var.a);
        int i2 = gm7Var.c;
        int i3 = gm7Var.b;
        int i4 = gm7Var.a;
        int i5 = i3 * 416;
        int i6 = ((i2 + i3) * i4) + 128 + i5;
        if (bArr.length != 32 && bArr.length != i6) {
            oq3.n("'encoding' has invalid length");
            throw null;
        }
        if (bArr.length == 32) {
            byte[] bArr4 = new byte[128];
            byte[] bArr5 = new byte[64];
            byte[] bArr6 = new byte[32];
            byte[] bArr7 = new byte[64];
            byte[] bArr8 = new byte[32];
            r26 r26Var = new r26(gm7Var);
            z86 z86Var = new z86(gm7Var, i2);
            i46[] i46VarArr = (i46[]) z86Var.a;
            z86 z86Var2 = new z86(gm7Var, i3);
            z86 z86Var3 = new z86(gm7Var, i3);
            z86 z86Var4 = new z86(gm7Var, i3);
            j4a j4aVar = (j4a) gm7Var.f;
            j4aVar.update(bArr, 0, 32);
            j4aVar.c((byte) i3);
            j4aVar.c((byte) i2);
            j4aVar.n(bArr4, 0, 128);
            System.arraycopy(bArr4, 0, bArr6, 0, 32);
            System.arraycopy(bArr4, 32, bArr7, 0, 64);
            System.arraycopy(bArr4, 96, bArr8, 0, 32);
            r26Var.l(bArr6);
            z86Var.O(bArr7, (short) 0);
            z86Var2.O(bArr7, (short) i2);
            z86 z86Var5 = new z86(gm7Var, i2);
            for (int i7 = 0; i7 < i46VarArr.length; i7++) {
                System.arraycopy((int[]) i46VarArr[i7].d, 0, (int[]) ((i46[]) z86Var5.a)[i7].d, 0, 256);
            }
            z86Var5.K();
            r26Var.u(z86Var3, z86Var5);
            z86Var3.M();
            z86Var3.F();
            z86Var3.s(z86Var2);
            z86Var3.w();
            z86 z86Var6 = z86Var4;
            z86Var3.L(z86Var6);
            byte[] bArrD = fof.d(z86Var3, gm7Var);
            j4aVar.update(bArr6, 0, 32);
            j4aVar.update(bArrD, 0, bArrD.length);
            j4aVar.n(bArr5, 0, 64);
            byte[][] bArr9 = new byte[6][];
            bArr9[0] = bArr6;
            bArr9[1] = bArr8;
            bArr9[2] = bArr5;
            bArr9[3] = new byte[i2 * i4];
            for (int i8 = 0; i8 < i2; i8++) {
                i46VarArr[i8].z(bArr9[3], i8 * i4);
            }
            bArr9[4] = new byte[i3 * i4];
            for (int i9 = 0; i9 < i3; i9++) {
                ((i46[]) z86Var2.a)[i9].z(bArr9[4], i9 * i4);
            }
            bArr9[5] = new byte[i5];
            for (int i10 = 0; i10 < i3; i10++) {
                i46 i46Var = ((i46[]) z86Var6.a)[i10];
                byte[] bArr10 = bArr9[5];
                int i11 = i10 * 416;
                int[] iArr = (int[]) i46Var.d;
                int i12 = 0;
                while (i12 < 32) {
                    int i13 = i12 * 8;
                    z86 z86Var7 = z86Var6;
                    int[] iArr2 = {4096 - iArr[i13], 4096 - iArr[i13 + 1], 4096 - iArr[i13 + 2], 4096 - iArr[i13 + 3], 4096 - iArr[i13 + 4], 4096 - iArr[i13 + 5], 4096 - iArr[i13 + 6], 4096 - iArr[i13 + 7]};
                    int i14 = (i12 * 13) + i11;
                    int i15 = iArr2[0];
                    bArr10[i14] = (byte) i15;
                    int i16 = i14 + 1;
                    byte b = (byte) (i15 >> 8);
                    bArr10[i16] = b;
                    int i17 = iArr2[1];
                    bArr10[i16] = (byte) (b | ((byte) (i17 << 5)));
                    bArr10[i14 + 2] = (byte) (i17 >> 3);
                    int i18 = i14 + 3;
                    byte b2 = (byte) (i17 >> 11);
                    bArr10[i18] = b2;
                    int i19 = iArr2[2];
                    bArr10[i18] = (byte) (b2 | ((byte) (i19 << 2)));
                    int i20 = i14 + 4;
                    byte b3 = (byte) (i19 >> 6);
                    bArr10[i20] = b3;
                    int i21 = iArr2[3];
                    bArr10[i20] = (byte) (b3 | ((byte) (i21 << 7)));
                    bArr10[i14 + 5] = (byte) (i21 >> 1);
                    int i22 = i14 + 6;
                    byte b4 = (byte) (i21 >> 9);
                    bArr10[i22] = b4;
                    int i23 = iArr2[4];
                    bArr10[i22] = (byte) (b4 | ((byte) (i23 << 4)));
                    bArr10[i14 + 7] = (byte) (i23 >> 4);
                    int i24 = i14 + 8;
                    byte b5 = (byte) (i23 >> 12);
                    bArr10[i24] = b5;
                    int i25 = iArr2[5];
                    bArr10[i24] = (byte) (b5 | ((byte) (i25 << 1)));
                    int i26 = i14 + 9;
                    byte b6 = (byte) (i25 >> 7);
                    bArr10[i26] = b6;
                    int i27 = iArr2[6];
                    bArr10[i26] = (byte) (b6 | ((byte) (i27 << 6)));
                    bArr10[i14 + 10] = (byte) (i27 >> 2);
                    int i28 = i14 + 11;
                    byte b7 = (byte) (i27 >> 10);
                    bArr10[i28] = b7;
                    int i29 = iArr2[7];
                    bArr10[i28] = (byte) (b7 | ((byte) (i29 << 3)));
                    bArr10[i14 + 12] = (byte) (i29 >> 5);
                    i12++;
                    z86Var6 = z86Var7;
                }
            }
            byte[][] bArr11 = {bArr9[0], bArr9[1], bArr9[2], bArr9[3], bArr9[4], bArr9[5], bArrD, bArr};
            im7Var = this;
            im7Var.c = bArr11[0];
            im7Var.d = bArr11[1];
            im7Var.e = bArr11[2];
            im7Var.f = bArr11[3];
            im7Var.g = bArr11[4];
            im7Var.X = bArr11[5];
            byte[] bArr12 = bArr11[6];
            im7Var.Y = bArr12;
            byte[] bArr13 = bArr11[7];
            im7Var.Z = bArr13;
            bArr2 = bArr12;
            i = 0;
            bArr3 = bArr13;
            th = null;
        } else {
            im7Var = this;
            byte[] bArrL = hrd.l(bArr, 0, 32);
            im7Var.c = bArrL;
            im7Var.d = hrd.l(bArr, 32, 64);
            im7Var.e = hrd.l(bArr, 64, 128);
            int i30 = (i2 * i4) + 128;
            byte[] bArrL2 = hrd.l(bArr, 128, i30);
            im7Var.f = bArrL2;
            int i31 = (i3 * i4) + i30;
            byte[] bArrL3 = hrd.l(bArr, i30, i31);
            im7Var.g = bArrL3;
            byte[] bArrL4 = hrd.l(bArr, i31, i5 + i31);
            im7Var.X = bArrL4;
            r26 r26Var2 = new r26(gm7Var);
            i46[] i46VarArr2 = (i46[]) new z86(gm7Var, i2).a;
            z86 z86Var8 = new z86(gm7Var, i3);
            z86 z86Var9 = new z86(gm7Var, i3);
            z86 z86Var10 = new z86(gm7Var, i3);
            for (int i32 = 0; i32 < i2; i32++) {
                i46VarArr2[i32].A(bArrL2, i32 * i4);
            }
            for (int i33 = 0; i33 < i3; i33++) {
                ((i46[]) z86Var8.a)[i33].A(bArrL3, i33 * i4);
            }
            int i34 = 0;
            while (i34 < i3) {
                int i35 = i34 * 416;
                int[] iArr3 = (int[]) ((i46[]) z86Var10.a)[i34].d;
                int i36 = 0;
                while (i36 < 32) {
                    int i37 = (i36 * 13) + i35;
                    int i38 = i36 * 8;
                    int i39 = bArrL4[i37] & 255;
                    int i40 = i34;
                    int i41 = bArrL4[i37 + 1] & 255;
                    iArr3[i38] = (i39 | (i41 << 8)) & 8191;
                    int i42 = i38 + 1;
                    int i43 = (i41 >> 5) | ((bArrL4[i37 + 2] & 255) << 3);
                    int i44 = bArrL4[i37 + 3] & 255;
                    iArr3[i42] = (i43 | (i44 << 11)) & 8191;
                    int i45 = i38 + 2;
                    int i46 = i44 >> 2;
                    int i47 = bArrL4[i37 + 4] & 255;
                    iArr3[i45] = (i46 | (i47 << 6)) & 8191;
                    int i48 = i38 + 3;
                    int i49 = (i47 >> 7) | ((bArrL4[i37 + 5] & 255) << 1);
                    int i50 = bArrL4[i37 + 6] & 255;
                    iArr3[i48] = (i49 | (i50 << 9)) & 8191;
                    int i51 = i38 + 4;
                    int i52 = (i50 >> 4) | ((bArrL4[i37 + 7] & 255) << 4);
                    int i53 = bArrL4[i37 + 8] & 255;
                    iArr3[i51] = (i52 | (i53 << 12)) & 8191;
                    int i54 = i38 + 5;
                    int i55 = i53 >> 1;
                    int i56 = bArrL4[i37 + 9] & 255;
                    iArr3[i54] = (i55 | (i56 << 7)) & 8191;
                    int i57 = i38 + 6;
                    int i58 = (i56 >> 6) | ((bArrL4[i37 + 10] & 255) << 2);
                    int i59 = bArrL4[i37 + 11] & 255;
                    iArr3[i57] = (i58 | (i59 << 10)) & 8191;
                    int i60 = i38 + 7;
                    iArr3[i60] = ((i59 >> 3) | ((bArrL4[i37 + 12] & 255) << 5)) & 8191;
                    iArr3[i38] = 4096 - iArr3[i38];
                    iArr3[i42] = 4096 - iArr3[i42];
                    iArr3[i45] = 4096 - iArr3[i45];
                    iArr3[i48] = 4096 - iArr3[i48];
                    iArr3[i51] = 4096 - iArr3[i51];
                    iArr3[i54] = 4096 - iArr3[i54];
                    iArr3[i57] = 4096 - iArr3[i57];
                    iArr3[i60] = 4096 - iArr3[i60];
                    i36++;
                    i34 = i40;
                }
                i34++;
            }
            r26Var2.l(bArrL);
            z86 z86Var11 = new z86(gm7Var, i2);
            for (int i61 = 0; i61 < i46VarArr2.length; i61++) {
                System.arraycopy((int[]) i46VarArr2[i61].d, 0, (int[]) ((i46[]) z86Var11.a)[i61].d, 0, 256);
            }
            i = 0;
            z86Var11.K();
            r26Var2.u(z86Var9, z86Var11);
            z86Var9.M();
            z86Var9.F();
            z86Var9.s(z86Var8);
            z86Var9.w();
            z86Var9.L(z86Var10);
            byte[] bArrD2 = fof.d(z86Var9, gm7Var);
            im7Var.Y = bArrD2;
            th = null;
            im7Var.Z = null;
            bArr2 = bArrD2;
            bArr3 = null;
        }
        if (jm7Var != null && !hrd.k(bArr2, hrd.e(jm7Var.d))) {
            oq3.n("passed in public key does not match private values");
            throw th;
        }
        im7Var.y1 = bArr3 == null ? 2 : i;
    }

    public final byte[] b(byte[] bArr) {
        byte[] bArrE = hrd.e(bArr);
        if (!this.z1) {
            return bArrE;
        }
        oq3.j("key destroyed");
        return null;
    }

    @Override // javax.security.auth.Destroyable
    public final synchronized void destroy() {
        if (!this.z1) {
            this.z1 = true;
            hrd.d(this.c);
            hrd.d(this.d);
            hrd.d(this.e);
            hrd.d(this.f);
            hrd.d(this.g);
            hrd.d(this.X);
            hrd.d(this.Y);
            hrd.d(this.Z);
        }
    }

    public final byte[] getEncoded() {
        return b(hrd.i(new byte[][]{this.c, this.d, this.e, this.f, this.g, this.X}));
    }

    @Override // javax.security.auth.Destroyable
    public final boolean isDestroyed() {
        return this.z1;
    }
}
