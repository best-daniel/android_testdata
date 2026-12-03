package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e {
    public static final byte[] a;
    public static final long[] b;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(zq1.a);
        bytes.getClass();
        a = bytes;
        b = new long[]{-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, Long.MAX_VALUE};
    }

    public static final long a(z11 z11Var, e51 e51Var, long j, long j2, int i) {
        fra fraVar;
        long j3 = j;
        long j4 = j2;
        e51Var.getClass();
        long j5 = i;
        irf.c(e51Var.d(), 0L, j5);
        if (i <= 0) {
            oq3.n("byteCount == 0");
            return 0L;
        }
        if (j3 < 0) {
            oq3.m(px3.h(j3, "fromIndex < 0: "));
            return 0L;
        }
        if (j3 > j4) {
            StringBuilder sbP = oe9.p(j3, "fromIndex > toIndex: ", " > ");
            sbP.append(j4);
            throw new IllegalArgumentException(sbP.toString().toString());
        }
        long j6 = z11Var.b;
        if (j4 > j6) {
            j4 = j6;
        }
        if (j3 == j4 || (fraVar = z11Var.a) == null) {
            return -1L;
        }
        long j7 = 0;
        if (j6 - j3 < j3) {
            while (j6 > j3) {
                fraVar = fraVar.g;
                fraVar.getClass();
                j6 -= (long) (fraVar.c - fraVar.b);
            }
            byte[] bArrH = e51Var.h();
            byte b2 = bArrH[0];
            long jMin = Math.min(j4, (z11Var.b - j5) + 1);
            while (j6 < jMin) {
                byte[] bArr = fraVar.a;
                int iMin = (int) Math.min(fraVar.c, (((long) fraVar.b) + jMin) - j6);
                for (int i2 = (int) ((((long) fraVar.b) + j3) - j6); i2 < iMin; i2++) {
                    if (bArr[i2] == b2 && b(fraVar, i2 + 1, bArrH, 1, i)) {
                        return ((long) (i2 - fraVar.b)) + j6;
                    }
                }
                j6 += (long) (fraVar.c - fraVar.b);
                fraVar = fraVar.f;
                fraVar.getClass();
                j3 = j6;
            }
            return -1L;
        }
        while (true) {
            long j8 = j7 + ((long) (fraVar.c - fraVar.b));
            if (j8 > j3) {
                break;
            }
            fraVar = fraVar.f;
            fraVar.getClass();
            j7 = j8;
        }
        byte[] bArrH2 = e51Var.h();
        byte b3 = bArrH2[0];
        long jMin2 = Math.min(j4, (z11Var.b - j5) + 1);
        while (j7 < jMin2) {
            byte[] bArr2 = fraVar.a;
            int iMin2 = (int) Math.min(fraVar.c, (((long) fraVar.b) + jMin2) - j7);
            for (int i3 = (int) ((((long) fraVar.b) + j3) - j7); i3 < iMin2; i3++) {
                if (bArr2[i3] == b3 && b(fraVar, i3 + 1, bArrH2, 1, i)) {
                    return ((long) (i3 - fraVar.b)) + j7;
                }
            }
            j7 += (long) (fraVar.c - fraVar.b);
            fraVar = fraVar.f;
            fraVar.getClass();
            j3 = j7;
        }
        return -1L;
    }

    public static final boolean b(fra fraVar, int i, byte[] bArr, int i2, int i3) {
        int i4 = fraVar.c;
        byte[] bArr2 = fraVar.a;
        while (i2 < i3) {
            if (i == i4) {
                fraVar = fraVar.f;
                fraVar.getClass();
                byte[] bArr3 = fraVar.a;
                bArr2 = bArr3;
                i = fraVar.b;
                i4 = fraVar.c;
            }
            if (bArr2[i] != bArr[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public static final String c(z11 z11Var, long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (z11Var.u(j2) == 13) {
                String strN = z11Var.N(j2, zq1.a);
                z11Var.skip(2L);
                return strN;
            }
        }
        String strN2 = z11Var.N(j, zq1.a);
        z11Var.skip(1L);
        return strN2;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00a1 A[LOOP:0: B:8:0x001c->B:49:0x00a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0 A[SYNTHETIC] */
    public static final int d(z11 z11Var, um8 um8Var, boolean z) {
        int i;
        int i2;
        int i3;
        fra fraVar;
        int i4;
        um8Var.getClass();
        fra fraVar2 = z11Var.a;
        if (fraVar2 == null) {
            return z ? -2 : -1;
        }
        byte[] bArr = fraVar2.a;
        int i5 = fraVar2.b;
        int i6 = fraVar2.c;
        int[] iArr = um8Var.b;
        fra fraVar3 = fraVar2;
        int i7 = -1;
        int i8 = 0;
        loop0: while (true) {
            int i9 = i8 + 1;
            int i10 = iArr[i8];
            int i11 = i8 + 2;
            int i12 = iArr[i9];
            if (i12 != -1) {
                i7 = i12;
            }
            if (fraVar3 == null) {
                break;
            }
            if (i10 >= 0) {
                int i13 = i5 + 1;
                int i14 = bArr[i5] & 255;
                int i15 = i11 + i10;
                while (i11 != i15) {
                    if (i14 == iArr[i11]) {
                        i = iArr[i11 + i10];
                        if (i13 == i6) {
                            fraVar3 = fraVar3.f;
                            fraVar3.getClass();
                            int i16 = fraVar3.b;
                            byte[] bArr2 = fraVar3.a;
                            i2 = fraVar3.c;
                            if (fraVar3 == fraVar2) {
                                i3 = i16;
                                bArr = bArr2;
                                fraVar3 = null;
                            } else {
                                i3 = i16;
                                bArr = bArr2;
                            }
                        } else {
                            i2 = i6;
                            i3 = i13;
                        }
                        if (i >= 0) {
                            return i;
                        }
                        int i17 = i2;
                        i8 = -i;
                        i5 = i3;
                        i6 = i17;
                    } else {
                        i11++;
                    }
                }
                return i7;
            }
            int i18 = (i10 * (-1)) + i11;
            while (true) {
                int i19 = i5 + 1;
                int i20 = i11 + 1;
                if ((bArr[i5] & 255) == iArr[i11]) {
                    boolean z2 = i20 == i18;
                    if (i19 == i6) {
                        fraVar3.getClass();
                        fra fraVar4 = fraVar3.f;
                        fraVar4.getClass();
                        i3 = fraVar4.b;
                        byte[] bArr3 = fraVar4.a;
                        i4 = fraVar4.c;
                        if (fraVar4 != fraVar2) {
                            fraVar = fraVar4;
                            bArr = bArr3;
                        } else {
                            if (!z2) {
                                break loop0;
                            }
                            bArr = bArr3;
                            fraVar = null;
                        }
                    } else {
                        fraVar = fraVar3;
                        i4 = i6;
                        i3 = i19;
                    }
                    if (z2) {
                        i = iArr[i20];
                        int i21 = i4;
                        fraVar3 = fraVar;
                        i2 = i21;
                        break;
                    }
                    i5 = i3;
                    i6 = i4;
                    fraVar3 = fraVar;
                    i11 = i20;
                }
                return i7;
            }
            if (i >= 0) {
                return i;
            }
            int i110 = i2;
            i8 = -i;
            i5 = i3;
            i6 = i110;
        }
        if (z) {
            return -2;
        }
        return i7;
    }
}
