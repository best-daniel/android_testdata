package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bx4 extends l {
    public final byte[] c;
    public final byte[] d;
    public final byte[] e;
    public final byte[] f;

    public bx4(zw4 zw4Var, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        super((Object) zw4Var, true);
        this.d = hrd.e(bArr);
        this.e = hrd.e(bArr2);
        this.f = hrd.e(bArr3);
        this.c = hrd.e(bArr4);
    }

    public final byte[] b() {
        String str;
        int i;
        byte[] bArr = this.c;
        if (bArr != null && bArr.length != 0) {
            return hrd.e(bArr);
        }
        int i2 = ((zw4) this.b).b;
        int i3 = 1 << i2;
        byte b = r0f.a[i2];
        byte[] bArr2 = new byte[i3];
        byte[] bArr3 = new byte[i3];
        byte[] bArr4 = this.d;
        if (r0f.e(i2, b, bArr4.length, bArr2, bArr4) != 0) {
            byte[] bArr5 = this.e;
            if (r0f.e(i2, b, bArr5.length, bArr3, bArr5) != 0) {
                short[] sArr = new short[i3];
                short[] sArr2 = new short[i3];
                for (int i4 = 0; i4 < i3; i4++) {
                    byte b2 = bArr2[i4];
                    sArr2[i4] = (short) (b2 + ((-(b2 >>> 31)) & 12289));
                    byte b3 = bArr3[i4];
                    sArr[i4] = (short) (b3 + (12289 & (-(b3 >>> 31))));
                }
                v0f.d(sArr, i2);
                v0f.d(sArr2, i2);
                for (int i5 = 0; i5 < i3; i5++) {
                    short s = sArr2[i5];
                    if (s != 0) {
                        short s2 = sArr[i5];
                        int iE = v0f.e(s, 10952);
                        int iE2 = v0f.e(iE, iE);
                        int iE3 = v0f.e(iE2, iE);
                        int iE4 = v0f.e(iE3, iE2);
                        int iE5 = v0f.e(iE4, iE4);
                        int iE6 = v0f.e(iE5, iE5);
                        int iE7 = v0f.e(iE6, iE6);
                        int iE8 = v0f.e(iE7, iE7);
                        int iE9 = v0f.e(iE8, iE8);
                        int iE10 = v0f.e(iE9, iE3);
                        int iE11 = v0f.e(iE10, iE9);
                        int iE12 = v0f.e(iE11, iE11);
                        int iE13 = v0f.e(v0f.e(iE12, iE12), iE10);
                        int iE14 = v0f.e(iE13, iE13);
                        int iE15 = v0f.e(v0f.e(iE14, iE14), iE11);
                        sArr[i5] = (short) v0f.e(v0f.e(v0f.e(iE15, iE15), iE), s2);
                    } else {
                        str = "unable to recover public key: f not invertible mod q";
                    }
                }
                int i6 = 1;
                int i7 = i3;
                while (true) {
                    short s3 = 65535;
                    if (i7 <= 1) {
                        break;
                    }
                    i7 >>= 1;
                    int i8 = i6 << 1;
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < i7) {
                        int i11 = i10 + i6;
                        short s4 = v0f.b[i7 + i9];
                        int i12 = i10;
                        while (i12 < i11) {
                            int i13 = sArr[i12] & s3;
                            int i14 = i12 + i6;
                            int i15 = sArr[i14] & s3;
                            short s5 = s3;
                            int i16 = (i13 + i15) - 12289;
                            sArr[i12] = (short) (i16 + ((-(i16 >>> 31)) & 12289));
                            int i17 = i13 - i15;
                            sArr[i14] = (short) v0f.e(i17 + ((-(i17 >>> 31)) & 12289), s4);
                            i12++;
                            s3 = s5;
                        }
                        i9++;
                        i10 += i8;
                    }
                    i6 = i8;
                }
                int i18 = 4091;
                for (int i19 = i3; i19 > 1; i19 >>= 1) {
                    i18 = (i18 + ((-(i18 & 1)) & 12289)) >>> 1;
                }
                for (int i20 = 0; i20 < i3; i20++) {
                    sArr[i20] = (short) v0f.e(sArr[i20], i18);
                }
                int i21 = i3 * 14;
                int i22 = i21 / 8;
                int i23 = i22 + 1;
                byte[] bArr6 = new byte[i23];
                int i24 = 0;
                while (true) {
                    if (i24 >= i3) {
                        int i25 = (i21 + 7) >> 3;
                        if (i25 <= i22) {
                            int i26 = 1;
                            int i27 = 0;
                            int i28 = 0;
                            int i29 = 0;
                            while (i27 < i3) {
                                i28 = (i28 << 14) | (sArr[i27] & 65535);
                                int i30 = i29 + 14;
                                while (i30 >= 8) {
                                    i30 -= 8;
                                    bArr6[i26] = (byte) (i28 >> i30);
                                    i26++;
                                }
                                i27++;
                                i29 = i30;
                            }
                            if (i29 > 0) {
                                bArr6[i26] = (byte) (i28 << (8 - i29));
                            }
                            i = i25;
                            break;
                        }
                        break;
                    }
                    if ((sArr[i24] & 65535) < 12289) {
                        i24++;
                    }
                    i = 0;
                    break;
                }
                if (i == i22) {
                    return hrd.l(bArr6, 1, i23);
                }
                str = "public key encoding failed";
            } else {
                str = "unable to decode g";
            }
        } else {
            str = "unable to decode f";
        }
        oq3.j(str);
        return null;
    }
}
