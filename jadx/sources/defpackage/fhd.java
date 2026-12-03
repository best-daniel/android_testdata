package defpackage;

import androidx.compose.runtime.Composer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fhd {
    public static final i30 a = new i30("Open", "확인하기", "確認する", "Aç", "查看");

    /* JADX WARN: Code duplicated, block: B:101:0x0188  */
    /* JADX WARN: Code duplicated, block: B:104:0x0192  */
    /* JADX WARN: Code duplicated, block: B:107:0x0199  */
    /* JADX WARN: Code duplicated, block: B:111:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:91:0x015a A[PHI: r15
      0x015a: PHI (r15v4 jec) = (r15v2 jec), (r15v16 jec) binds: [B:89:0x0156, B:48:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static mm5 a(byte[] bArr) {
        jec jecVar;
        int i;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        long j;
        long j2;
        double dMin;
        Integer numValueOf;
        Integer numValueOf2;
        bArr.getClass();
        int i2 = 8;
        boolean z = false;
        if (bArr.length >= 13 && new String(bArr, 0, 4, zq1.d).equals("GIF8")) {
            int i3 = (bArr[6] & 255) | ((bArr[7] & 255) << 8);
            int i4 = ((bArr[9] & 255) << 8) | (bArr[8] & 255);
            byte b = bArr[10];
            int iIntValue4 = ((b & 128) == 0 ? 0 : 3 << ((7 & b) + 1)) + 13;
            int i5 = 0;
            while (true) {
                if (iIntValue4 < bArr.length) {
                    int i6 = bArr[iIntValue4] & 255;
                    if (i6 == 33) {
                        int i7 = iIntValue4 + 2;
                        if (i7 <= bArr.length) {
                            while (true) {
                                if (i7 >= bArr.length) {
                                    numValueOf2 = null;
                                    break;
                                }
                                int i8 = bArr[i7] & 255;
                                i7 += i8 + 1;
                                if (i8 == 0) {
                                    numValueOf2 = Integer.valueOf(i7);
                                    break;
                                }
                            }
                            if (numValueOf2 != null) {
                                iIntValue4 = numValueOf2.intValue();
                            }
                        }
                    } else {
                        if (i6 != 44) {
                            if (i6 == 59) {
                                jecVar = new jec(Integer.valueOf(i5), Integer.valueOf(i3), Integer.valueOf(i4));
                                break;
                            }
                            break;
                        }
                        int i9 = iIntValue4 + 10;
                        if (i9 <= bArr.length) {
                            byte b2 = bArr[iIntValue4 + 9];
                            int i10 = i9 + ((b2 & 128) == 0 ? 0 : 3 << ((b2 & 7) + 1)) + 1;
                            while (true) {
                                if (i10 >= bArr.length) {
                                    numValueOf = null;
                                    break;
                                }
                                int i11 = bArr[i10] & 255;
                                i10 += i11 + 1;
                                if (i11 == 0) {
                                    numValueOf = Integer.valueOf(i10);
                                    break;
                                }
                            }
                            if (numValueOf != null) {
                                iIntValue4 = numValueOf.intValue();
                                i5++;
                            }
                        }
                    }
                }
                jecVar = null;
                break;
            }
            if (jecVar != null) {
                iIntValue = ((Number) jecVar.a).intValue();
                iIntValue2 = ((Number) jecVar.b).intValue();
                iIntValue3 = ((Number) jecVar.c).intValue();
                if (iIntValue > 1) {
                    j = ((long) iIntValue2) * ((long) iIntValue3);
                    if (j <= 16000000) {
                        j2 = iIntValue;
                        if (j * j2 <= 400000000) {
                            int iMax = Math.max(iIntValue2, iIntValue3);
                            dMin = Math.min(1.0d, 768.0d / ((double) (iMax >= 1 ? iMax : 1)));
                            if (((long) Integer.valueOf(Math.max(2, (((int) (((double) iIntValue2) * dMin)) / 2) * 2)).intValue()) * ((long) Integer.valueOf(Math.max(2, (((int) (((double) iIntValue3) * dMin)) / 2) * 2)).intValue()) * j2 <= 150000000) {
                                return new mm5();
                            }
                        }
                    }
                }
            }
        } else if (bArr.length >= 8) {
            byte[] bArr2 = {-119, 80, 78, 71, 13, 10, 26, 10};
            for (int i12 = 0; i12 < 8; i12++) {
                if (bArr[i12] == bArr2[i12]) {
                }
            }
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            while (true) {
                int i16 = i2 + 8;
                if (i16 <= bArr.length && (i = byteBufferOrder.getInt(i2)) >= 0) {
                    int i17 = i2 + 12;
                    if (i17 + i <= bArr.length) {
                        String str = new String(bArr, i2 + 4, 4, zq1.d);
                        switch (str.hashCode()) {
                            case 2243538:
                                if (str.equals("IEND")) {
                                    if (!z) {
                                        i13 = 1;
                                    }
                                    jecVar = new jec(Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15));
                                } else {
                                    i2 += i + 12;
                                }
                                break;
                            case 2246125:
                                if (str.equals("IHDR")) {
                                    i14 = byteBufferOrder.getInt(i16);
                                    i15 = byteBufferOrder.getInt(i17);
                                } else {
                                    continue;
                                }
                                i2 += i + 12;
                                break;
                            case 2987546:
                                if (str.equals("acTL")) {
                                    z = true;
                                    continue;
                                }
                                i2 += i + 12;
                                break;
                            case 3136501:
                                if (str.equals("fcTL")) {
                                    i13++;
                                    continue;
                                }
                                i2 += i + 12;
                                break;
                            default:
                                continue;
                                i2 += i + 12;
                                break;
                        }
                    }
                }
                jecVar = null;
            }
            if (jecVar != null) {
                iIntValue = ((Number) jecVar.a).intValue();
                iIntValue2 = ((Number) jecVar.b).intValue();
                iIntValue3 = ((Number) jecVar.c).intValue();
                if (iIntValue > 1 && iIntValue <= 5000 && iIntValue2 > 0 && iIntValue3 > 0) {
                    j = ((long) iIntValue2) * ((long) iIntValue3);
                    if (j <= 16000000) {
                        j2 = iIntValue;
                        if (j * j2 <= 400000000) {
                            int iMax2 = Math.max(iIntValue2, iIntValue3);
                            dMin = Math.min(1.0d, 768.0d / ((double) (iMax2 >= 1 ? iMax2 : 1)));
                            if (((long) Integer.valueOf(Math.max(2, (((int) (((double) iIntValue2) * dMin)) / 2) * 2)).intValue()) * ((long) Integer.valueOf(Math.max(2, (((int) (((double) iIntValue3) * dMin)) / 2) * 2)).intValue()) * j2 <= 150000000) {
                                return new mm5();
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static final boolean b(u7 u7Var) {
        u7Var.getClass();
        s7 s7Var = u7Var instanceof s7 ? (s7) u7Var : null;
        if (s7Var == null) {
            return true;
        }
        String str = s7Var.a;
        return (str.equals("phone") || str.equals("invite_waitlist") || str.equals("suspended")) ? false : true;
    }

    public static final if5 c(r28 r28Var, Composer composer) {
        boolean z = r28Var != null;
        qc5 qc5Var = (qc5) composer;
        boolean zH = qc5Var.h(z);
        Object objS = qc5Var.S();
        if (zH || objS == s43.a) {
            objS = new if5(z);
            qc5Var.o0(objS);
        }
        return (if5) objS;
    }

    public static final jf5 d(Composer composer) {
        qc5 qc5Var = (qc5) composer;
        Object objS = qc5Var.S();
        j48 j48Var = s43.a;
        if (objS == j48Var) {
            objS = xze.n(qc5Var);
            qc5Var.o0(objS);
        }
        xh3 xh3Var = (xh3) objS;
        Object objS2 = qc5Var.S();
        if (objS2 == j48Var) {
            objS2 = new jf5(xh3Var);
            qc5Var.o0(objS2);
        }
        return (jf5) objS2;
    }
}
