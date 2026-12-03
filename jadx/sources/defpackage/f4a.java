package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f4a implements ev4, hv7 {
    public static final int[] n = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};
    public final byte[] a;
    public int b;
    public long c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public final int[] l;
    public int m;

    public f4a(f4a f4aVar) {
        byte[] bArr = new byte[4];
        this.a = bArr;
        byte[] bArr2 = f4aVar.a;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        this.b = f4aVar.b;
        this.c = f4aVar.c;
        this.l = new int[16];
        m(f4aVar);
    }

    public static int g(int i, int i2, int i3) {
        return (i & (i2 ^ i3)) ^ i3;
    }

    public static int h(int i, int i2, int i3) {
        return ((i ^ i2) & i3) | (i & i2);
    }

    public static int i(int i) {
        return ((i << 10) | (i >>> 22)) ^ (((i >>> 2) | (i << 30)) ^ ((i >>> 13) | (i << 19)));
    }

    public static int j(int i) {
        return ((i << 7) | (i >>> 25)) ^ (((i >>> 6) | (i << 26)) ^ ((i >>> 11) | (i << 21)));
    }

    public static int k(int i) {
        return (i >>> 3) ^ (((i >>> 7) | (i << 25)) ^ ((i >>> 18) | (i << 14)));
    }

    public static int l(int i) {
        return (i >>> 10) ^ (((i >>> 17) | (i << 15)) ^ ((i >>> 19) | (i << 13)));
    }

    @Override // defpackage.z64
    public final int a(byte[] bArr, int i) {
        long j = this.c << 3;
        byte b = -128;
        while (true) {
            c(b);
            if (this.b == 0) {
                break;
            }
            b = 0;
        }
        if (this.m > 14) {
            n();
        }
        int[] iArr = this.l;
        iArr[14] = (int) (j >>> 32);
        iArr[15] = (int) j;
        n();
        eof.b(bArr, this.d, i);
        eof.b(bArr, this.e, i + 4);
        eof.b(bArr, this.f, i + 8);
        eof.b(bArr, this.g, i + 12);
        eof.b(bArr, this.h, i + 16);
        eof.b(bArr, this.i, i + 20);
        eof.b(bArr, this.j, i + 24);
        eof.b(bArr, this.k, i + 28);
        reset();
        return 32;
    }

    @Override // defpackage.hv7
    public final hv7 b() {
        return new f4a(this);
    }

    @Override // defpackage.z64
    public final void c(byte b) {
        int i = this.b;
        int i2 = i + 1;
        this.b = i2;
        byte[] bArr = this.a;
        bArr[i] = b;
        if (i2 == bArr.length) {
            o(bArr, 0);
            this.b = 0;
        }
        this.c++;
    }

    @Override // defpackage.hv7
    public final void d(hv7 hv7Var) {
        m((f4a) hv7Var);
    }

    @Override // defpackage.ev4
    public final int e() {
        return 64;
    }

    @Override // defpackage.z64
    public final int f() {
        return 32;
    }

    @Override // defpackage.z64
    public final String getAlgorithmName() {
        return "SHA-256";
    }

    public final void m(f4a f4aVar) {
        byte[] bArr = f4aVar.a;
        System.arraycopy(bArr, 0, this.a, 0, bArr.length);
        this.b = f4aVar.b;
        this.c = f4aVar.c;
        this.d = f4aVar.d;
        this.e = f4aVar.e;
        this.f = f4aVar.f;
        this.g = f4aVar.g;
        this.h = f4aVar.h;
        this.i = f4aVar.i;
        this.j = f4aVar.j;
        this.k = f4aVar.k;
        int[] iArr = f4aVar.l;
        System.arraycopy(iArr, 0, this.l, 0, iArr.length);
        this.m = f4aVar.m;
    }

    public final void n() {
        int i;
        int iH;
        int i2;
        int iH2;
        int i3;
        int iH3;
        int i4;
        int iH4;
        int[] iArr = this.l;
        int i5 = iArr[0];
        int i6 = iArr[1];
        int i7 = iArr[2];
        int i8 = iArr[3];
        int i9 = iArr[4];
        int i10 = iArr[5];
        int i11 = iArr[6];
        int i12 = iArr[7];
        int i13 = iArr[8];
        int i14 = iArr[9];
        int i15 = iArr[10];
        int i16 = iArr[11];
        int i17 = iArr[12];
        int i18 = iArr[13];
        int i19 = iArr[14];
        int i20 = iArr[15];
        int i21 = this.d;
        int i22 = this.e;
        int i23 = this.f;
        int i24 = this.g;
        int i25 = this.h;
        int i26 = this.i;
        int i27 = this.j;
        int i28 = this.k;
        int i29 = i14;
        int iK = i15;
        int i30 = i16;
        int iK2 = i17;
        int iK3 = i18;
        int iK4 = i19;
        int iK5 = i20;
        int i31 = 0;
        int iK6 = i9;
        int iK7 = i10;
        int iK8 = i11;
        int i32 = i12;
        int iK9 = i13;
        int i33 = i21;
        int i34 = i5;
        int iK10 = i6;
        int iK11 = i7;
        int iK12 = i8;
        int i35 = i22;
        int i36 = i23;
        int i37 = i25;
        int i38 = i26;
        int i39 = i27;
        while (true) {
            int i40 = i31;
            int iG = g(i37, i38, i39) + j(i37);
            int[] iArr2 = n;
            int i41 = i32;
            int iD = hh3.d(iG, iArr2[i40], i34, i28);
            int i42 = i24 + iD;
            int iH5 = h(i33, i35, i36) + i(i33) + iD;
            int iD2 = hh3.d(g(i42, i37, i38) + j(i42), iArr2[i40 + 1], iK10, i39);
            int i43 = i36 + iD2;
            int iH6 = h(iH5, i33, i35) + i(iH5) + iD2;
            int iD3 = hh3.d(g(i43, i42, i37) + j(i43), iArr2[i40 + 2], iK11, i38);
            int i44 = i35 + iD3;
            int iH7 = h(iH6, iH5, i33) + i(iH6) + iD3;
            int iD4 = hh3.d(g(i44, i43, i42) + j(i44), iArr2[i40 + 3], iK12, i37);
            int i45 = i33 + iD4;
            int iH8 = h(iH7, iH6, iH5) + i(iH7) + iD4;
            int iD5 = hh3.d(g(i45, i44, i43) + j(i45), iArr2[i40 + 4], iK6, i42);
            int i46 = iH5 + iD5;
            int iH9 = h(iH8, iH7, iH6) + i(iH8) + iD5;
            int iD6 = hh3.d(g(i46, i45, i44) + j(i46), iArr2[i40 + 5], iK7, i43);
            int i47 = iH6 + iD6;
            int iH10 = h(iH9, iH8, iH7) + i(iH9) + iD6;
            int iD7 = hh3.d(g(i47, i46, i45) + j(i47), iArr2[i40 + 6], iK8, i44);
            int i48 = iH7 + iD7;
            int iH11 = h(iH10, iH9, iH8) + i(iH10) + iD7;
            int i49 = i34;
            int iD8 = hh3.d(g(i48, i47, i46) + j(i48), iArr2[i40 + 7], i41, i45);
            int i50 = iH8 + iD8;
            int iH12 = h(iH11, iH10, iH9) + i(iH11) + iD8;
            int i51 = iK9;
            int iD9 = hh3.d(g(i50, i48, i47) + j(i50), iArr2[i40 + 8], i51, i46);
            int i52 = iH9 + iD9;
            int iH13 = h(iH12, iH11, iH10) + i(iH12) + iD9;
            int i53 = i29;
            int iD10 = hh3.d(g(i52, i50, i48) + j(i52), iArr2[i40 + 9], i53, i47);
            int i54 = iH10 + iD10;
            int iH14 = h(iH13, iH12, iH11) + i(iH13) + iD10;
            int i55 = iK;
            int iD11 = hh3.d(g(i54, i52, i50) + j(i54), iArr2[i40 + 10], i55, i48);
            int i56 = iH11 + iD11;
            int iH15 = h(iH14, iH13, iH12) + i(iH14) + iD11;
            int i57 = i30;
            int iD12 = hh3.d(g(i56, i54, i52) + j(i56), iArr2[i40 + 11], i57, i50);
            int i58 = iH12 + iD12;
            int iH16 = h(iH15, iH14, iH13) + i(iH15) + iD12;
            int i59 = iK2;
            int iD13 = hh3.d(g(i58, i56, i54) + j(i58), iArr2[i40 + 12], i59, i52);
            i = iH13 + iD13;
            iH = h(iH16, iH15, iH14) + i(iH16) + iD13;
            int i60 = iK3;
            int iD14 = hh3.d(g(i, i58, i56) + j(i), iArr2[i40 + 13], i60, i54);
            i2 = iH14 + iD14;
            iH2 = h(iH, iH16, iH15) + i(iH) + iD14;
            int i61 = iK4;
            int iD15 = hh3.d(g(i2, i, i58) + j(i2), iArr2[i40 + 14], i61, i56);
            i3 = iH15 + iD15;
            iH3 = h(iH2, iH, iH16) + i(iH2) + iD15;
            int i62 = iK5;
            int iD16 = hh3.d(g(i3, i2, i) + j(i3), iArr2[i40 + 15], i62, i58);
            i4 = iH16 + iD16;
            iH4 = h(iH3, iH2, iH) + i(iH3) + iD16;
            if (i40 == 48) {
                break;
            }
            int iK13 = k(iK10) + l(i61) + i53 + i49;
            iK10 = k(iK11) + l(i62) + i55 + iK10;
            iK11 = k(iK12) + l(iK13) + i57 + iK11;
            iK12 = k(iK6) + l(iK10) + i59 + iK12;
            iK6 = k(iK7) + l(iK11) + i60 + iK6;
            iK7 = k(iK8) + l(iK12) + i61 + iK7;
            iK8 = k(i41) + l(iK6) + i62 + iK8;
            int iK14 = k(i51) + l(iK7) + iK13 + i41;
            iK9 = k(i53) + l(iK8) + iK10 + i51;
            int iK15 = k(i55) + l(iK14) + iK11 + i53;
            iK = k(i57) + l(iK9) + iK12 + i55;
            int iK16 = k(i59) + l(iK15) + iK6 + i57;
            iK2 = k(i60) + l(iK) + iK7 + i59;
            iK3 = k(i61) + l(iK16) + iK8 + i60;
            iK4 = k(i62) + l(iK2) + iK14 + i61;
            iK5 = k(iK13) + l(iK3) + iK9 + i62;
            i31 = i40 + 16;
            i35 = iH3;
            i38 = i3;
            i36 = iH2;
            i39 = i2;
            i37 = i4;
            i32 = iK14;
            i34 = iK13;
            i29 = iK15;
            i33 = iH4;
            i28 = i;
            i30 = iK16;
            i24 = iH;
        }
        this.d += iH4;
        this.e += iH3;
        this.f += iH2;
        this.g += iH;
        this.h += i4;
        this.i += i3;
        this.j += i2;
        this.k += i;
        this.m = 0;
        for (int i63 = 0; i63 < 16; i63++) {
            iArr[i63] = 0;
        }
    }

    public final void o(byte[] bArr, int i) {
        this.l[this.m] = eof.a(bArr, i);
        int i2 = this.m + 1;
        this.m = i2;
        if (i2 == 16) {
            n();
        }
    }

    @Override // defpackage.z64
    public final void reset() {
        this.c = 0L;
        this.b = 0;
        int i = 0;
        while (true) {
            byte[] bArr = this.a;
            if (i >= bArr.length) {
                break;
            }
            bArr[i] = 0;
            i++;
        }
        this.d = 1779033703;
        this.e = -1150833019;
        this.f = 1013904242;
        this.g = -1521486534;
        this.h = 1359893119;
        this.i = -1694144372;
        this.j = 528734635;
        this.k = 1541459225;
        this.m = 0;
        int i2 = 0;
        while (true) {
            int[] iArr = this.l;
            if (i2 == iArr.length) {
                return;
            }
            iArr[i2] = 0;
            i2++;
        }
    }

    @Override // defpackage.z64
    public final void update(byte[] bArr, int i, int i2) {
        int i3 = 0;
        int iMax = Math.max(0, i2);
        int i4 = this.b;
        byte[] bArr2 = this.a;
        if (i4 != 0) {
            int i5 = 0;
            while (true) {
                if (i5 >= iMax) {
                    i3 = i5;
                    break;
                }
                int i6 = this.b;
                int i7 = i6 + 1;
                this.b = i7;
                int i8 = i5 + 1;
                bArr2[i6] = bArr[i5 + i];
                if (i7 == 4) {
                    o(bArr2, 0);
                    this.b = 0;
                    i3 = i8;
                    break;
                }
                i5 = i8;
            }
        }
        int i9 = iMax - 3;
        while (i3 < i9) {
            o(bArr, i + i3);
            i3 += 4;
        }
        while (i3 < iMax) {
            int i10 = this.b;
            this.b = i10 + 1;
            bArr2[i10] = bArr[i3 + i];
            i3++;
        }
        this.c += (long) iMax;
    }

    public f4a() {
        this.a = new byte[4];
        this.b = 0;
        this.l = new int[16];
        njf.f(this);
        tk3.a();
        reset();
    }
}
