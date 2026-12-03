package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.util.Log;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b1f {
    public static final int[] a = {0, 3, 6, 9, 12, 16, 19, 22, 25, 28};
    public static final int[] b = {0, 2, 3, 5, 6, 0, 1, 3, 4, 6};
    public static final int[] c = {67108863, 33554431};
    public static final int[] d = {26, 25};

    public static byte[] a(long[] jArr) {
        int[] iArr;
        int i;
        int[] iArr2;
        long[] jArrCopyOf = Arrays.copyOf(jArr, 10);
        int i2 = 0;
        int i3 = 0;
        while (true) {
            iArr = d;
            if (i3 >= 2) {
                break;
            }
            int i4 = 0;
            while (i4 < 9) {
                long j = jArrCopyOf[i4];
                int i5 = iArr[i4 & 1];
                int i6 = -((int) (((j >> 31) & j) >> i5));
                jArrCopyOf[i4] = j + ((long) (i6 << i5));
                i4++;
                jArrCopyOf[i4] = jArrCopyOf[i4] - ((long) i6);
            }
            long j2 = jArrCopyOf[9];
            int i7 = -((int) (((j2 >> 31) & j2) >> 25));
            jArrCopyOf[9] = j2 + ((long) (i7 << 25));
            jArrCopyOf[0] = jArrCopyOf[0] - ((long) (i7 * 19));
            i3++;
        }
        long j3 = jArrCopyOf[0];
        int i8 = -((int) (((j3 >> 31) & j3) >> 26));
        jArrCopyOf[0] = j3 + ((long) (i8 << 26));
        jArrCopyOf[1] = jArrCopyOf[1] - ((long) i8);
        int i9 = 0;
        while (true) {
            iArr2 = c;
            if (i9 >= 2) {
                break;
            }
            int i10 = i2;
            while (i10 < 9) {
                long j4 = jArrCopyOf[i10];
                int i11 = i10 & 1;
                int i12 = i2;
                int i13 = (int) (j4 >> iArr[i11]);
                jArrCopyOf[i10] = j4 & ((long) iArr2[i11]);
                i10++;
                jArrCopyOf[i10] = jArrCopyOf[i10] + ((long) i13);
                i2 = i12;
                i9 = i9;
            }
            i9++;
        }
        int i14 = i2;
        long j5 = jArrCopyOf[9];
        jArrCopyOf[9] = j5 & 33554431;
        long j6 = jArrCopyOf[i14] + ((long) (((int) (j5 >> 25)) * 19));
        jArrCopyOf[i14] = j6;
        int i15 = ~((((int) j6) - 67108845) >> 31);
        for (int i16 = 1; i16 < 10; i16++) {
            int i17 = ~(((int) jArrCopyOf[i16]) ^ iArr2[i16 & 1]);
            int i18 = i17 & (i17 << 16);
            int i19 = i18 & (i18 << 8);
            int i20 = i19 & (i19 << 4);
            int i21 = i20 & (i20 << 2);
            i15 &= (i21 & (i21 << 1)) >> 31;
        }
        jArrCopyOf[i14] = jArrCopyOf[i14] - ((long) (67108845 & i15));
        long j7 = 33554431 & i15;
        jArrCopyOf[1] = jArrCopyOf[1] - j7;
        for (i = 2; i < 10; i += 2) {
            jArrCopyOf[i] = jArrCopyOf[i] - ((long) (67108863 & i15));
            int i22 = i + 1;
            jArrCopyOf[i22] = jArrCopyOf[i22] - j7;
        }
        for (int i23 = i14; i23 < 10; i23++) {
            jArrCopyOf[i23] = jArrCopyOf[i23] << b[i23];
        }
        byte[] bArr = new byte[32];
        for (int i24 = i14; i24 < 10; i24++) {
            int i25 = a[i24];
            long j8 = bArr[i25];
            long j9 = jArrCopyOf[i24];
            bArr[i25] = (byte) (j8 | (j9 & 255));
            int i26 = i25 + 1;
            bArr[i26] = (byte) (((long) bArr[i26]) | ((j9 >> 8) & 255));
            int i27 = i25 + 2;
            bArr[i27] = (byte) (((long) bArr[i27]) | ((j9 >> 16) & 255));
            int i28 = i25 + 3;
            bArr[i28] = (byte) (((long) bArr[i28]) | ((j9 >> 24) & 255));
        }
        return bArr;
    }

    public static long[] b(byte[] bArr) {
        long[] jArr = new long[10];
        for (int i = 0; i < 10; i++) {
            int i2 = a[i];
            jArr[i] = ((((((long) (bArr[i2] & 255)) | (((long) (bArr[i2 + 1] & 255)) << 8)) | (((long) (bArr[i2 + 2] & 255)) << 16)) | (((long) (bArr[i2 + 3] & 255)) << 24)) >> b[i]) & ((long) c[i & 1]);
        }
        return jArr;
    }

    public static int c(Exception exc) {
        if (!(exc instanceof CameraAccessException)) {
            if (exc instanceof IllegalArgumentException) {
                return 7;
            }
            if (exc instanceof SecurityException) {
                return 8;
            }
            Log.w("CXCP", "Unexpected throwable: " + exc);
            return 11;
        }
        CameraAccessException cameraAccessException = (CameraAccessException) exc;
        int reason = cameraAccessException.getReason();
        if (reason == 1) {
            return 3;
        }
        if (reason == 2) {
            return 6;
        }
        if (reason == 3) {
            return 0;
        }
        if (reason == 4) {
            return 1;
        }
        if (reason == 5) {
            return 2;
        }
        Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
        return 11;
    }

    public static void d(long[] jArr, long[] jArr2, long[] jArr3) {
        long j = jArr2[0];
        long j2 = jArr3[0];
        long j3 = j * j2;
        long j4 = jArr3[1];
        long j5 = jArr2[1];
        long j6 = (j5 * j2) + (j * j4);
        long j7 = jArr3[2];
        long j8 = jArr2[2];
        long j9 = (j8 * j2) + (j * j7) + (j5 * 2 * j4);
        long j10 = jArr3[3];
        long j11 = jArr2[3];
        long j12 = (j11 * j2) + (j * j10) + (j8 * j4) + (j5 * j7);
        long j13 = jArr3[4];
        long j14 = jArr2[4];
        long j15 = (j14 * j2) + (j * j13) + (((j11 * j4) + (j5 * j10)) * 2) + (j8 * j7);
        long j16 = jArr3[5];
        long j17 = jArr2[5];
        long j18 = (j17 * j2) + (j * j16) + (j14 * j4) + (j5 * j13) + (j11 * j7) + (j8 * j10);
        long j19 = jArr3[6];
        long j20 = (j * j19) + (j14 * j7) + (j8 * j13) + (((j17 * j4) + (j5 * j16) + (j11 * j10)) * 2);
        long j21 = jArr2[6];
        long j22 = (j21 * j2) + j20;
        long j23 = jArr3[7];
        long j24 = jArr2[7];
        long j25 = (j24 * j2) + (j * j23) + (j21 * j4) + (j5 * j19) + (j17 * j7) + (j8 * j16) + (j14 * j10) + (j11 * j13);
        long j26 = jArr3[8];
        long j27 = jArr2[8];
        long j28 = (j27 * j2) + (j * j26) + (j21 * j7) + (j8 * j19) + (((j24 * j4) + (j5 * j23) + (j17 * j10) + (j11 * j16)) * 2) + (j14 * j13);
        long j29 = jArr3[9];
        long j30 = jArr2[9];
        long j31 = (j2 * j30) + (j * j29) + (j27 * j4) + (j5 * j26) + (j24 * j7) + (j8 * j23) + (j21 * j10) + (j11 * j19) + (j17 * j13) + (j14 * j16);
        long j32 = j4 * j30;
        long j33 = (j27 * j7) + (j8 * j26) + (j21 * j13) + (j14 * j19) + ((j32 + (j5 * j29) + (j24 * j10) + (j11 * j23) + (j17 * j16)) * 2);
        long j34 = j7 * j30;
        long j35 = j34 + (j8 * j29) + (j27 * j10) + (j11 * j26) + (j24 * j13) + (j14 * j23) + (j21 * j16) + (j17 * j19);
        long j36 = j10 * j30;
        long j37 = j27 * j13;
        long j38 = j13 * j30;
        long j39 = j27 * j19;
        long j40 = j19 * j30;
        e(new long[]{j3, j6, j9, j12, j15, j18, j22, j25, j28, j31, j33, j35, j37 + (j14 * j26) + ((j36 + (j11 * j29) + (j24 * j16) + (j17 * j23)) * 2) + (j21 * j19), j38 + (j14 * j29) + (j27 * j16) + (j17 * j26) + (j24 * j19) + (j21 * j23), j39 + (j21 * j26) + (((j16 * j30) + (j17 * j29) + (j24 * j23)) * 2), j40 + (j21 * j29) + (j27 * j23) + (j24 * j26), (((j23 * j30) + (j24 * j29)) * 2) + (j27 * j26), (j26 * j30) + (j27 * j29), j30 * 2 * j29}, jArr);
    }

    public static void e(long[] jArr, long[] jArr2) {
        long[] jArr3 = jArr;
        if (jArr3.length != 19) {
            long[] jArr4 = new long[19];
            System.arraycopy(jArr3, 0, jArr4, 0, jArr3.length);
            jArr3 = jArr4;
        }
        long j = jArr3[8];
        long j2 = jArr3[18];
        long j3 = j + (j2 << 4);
        jArr3[8] = j3;
        long j4 = j3 + (j2 << 1);
        jArr3[8] = j4;
        jArr3[8] = j4 + j2;
        long j5 = jArr3[7];
        long j6 = jArr3[17];
        long j7 = j5 + (j6 << 4);
        jArr3[7] = j7;
        long j8 = j7 + (j6 << 1);
        jArr3[7] = j8;
        jArr3[7] = j8 + j6;
        long j9 = jArr3[6];
        long j10 = jArr3[16];
        long j11 = j9 + (j10 << 4);
        jArr3[6] = j11;
        long j12 = j11 + (j10 << 1);
        jArr3[6] = j12;
        jArr3[6] = j12 + j10;
        long j13 = jArr3[5];
        long j14 = jArr3[15];
        long j15 = j13 + (j14 << 4);
        jArr3[5] = j15;
        long j16 = j15 + (j14 << 1);
        jArr3[5] = j16;
        jArr3[5] = j16 + j14;
        long j17 = jArr3[4];
        long j18 = jArr3[14];
        long j19 = j17 + (j18 << 4);
        jArr3[4] = j19;
        long j20 = j19 + (j18 << 1);
        jArr3[4] = j20;
        jArr3[4] = j20 + j18;
        long j21 = jArr3[3];
        long j22 = jArr3[13];
        long j23 = j21 + (j22 << 4);
        jArr3[3] = j23;
        long j24 = j23 + (j22 << 1);
        jArr3[3] = j24;
        jArr3[3] = j24 + j22;
        long j25 = jArr3[2];
        long j26 = jArr3[12];
        long j27 = j25 + (j26 << 4);
        jArr3[2] = j27;
        long j28 = j27 + (j26 << 1);
        jArr3[2] = j28;
        jArr3[2] = j28 + j26;
        long j29 = jArr3[1];
        long j30 = jArr3[11];
        long j31 = j29 + (j30 << 4);
        jArr3[1] = j31;
        long j32 = j31 + (j30 << 1);
        jArr3[1] = j32;
        jArr3[1] = j32 + j30;
        long j33 = jArr3[0];
        long j34 = jArr3[10];
        long j35 = j33 + (j34 << 4);
        jArr3[0] = j35;
        long j36 = j35 + (j34 << 1);
        jArr3[0] = j36;
        jArr3[0] = j36 + j34;
        jArr3[10] = 0;
        int i = 0;
        while (i < 10) {
            long j37 = jArr3[i];
            long j38 = j37 / 67108864;
            jArr3[i] = j37 - (j38 << 26);
            int i2 = i + 1;
            long j39 = jArr3[i2] + j38;
            jArr3[i2] = j39;
            long j40 = j39 / 33554432;
            jArr3[i2] = j39 - (j40 << 25);
            i += 2;
            jArr3[i] = jArr3[i] + j40;
        }
        long j41 = jArr3[0];
        long j42 = jArr3[10];
        long j43 = j41 + (j42 << 4);
        jArr3[0] = j43;
        long j44 = j43 + (j42 << 1);
        jArr3[0] = j44;
        long j45 = j44 + j42;
        jArr3[0] = j45;
        jArr3[10] = 0;
        long j46 = j45 / 67108864;
        jArr3[0] = j45 - (j46 << 26);
        jArr3[1] = jArr3[1] + j46;
        System.arraycopy(jArr3, 0, jArr2, 0, 10);
    }

    public static void f(long[] jArr, long[] jArr2) {
        long j = jArr2[0];
        long j2 = j * 2;
        long j3 = jArr2[1];
        long j4 = jArr2[2];
        long j5 = jArr2[3];
        long j6 = jArr2[4];
        long j7 = jArr2[5];
        long j8 = jArr2[6];
        long j9 = jArr2[7];
        long j10 = jArr2[8];
        long j11 = jArr2[9];
        e(new long[]{j * j, j2 * j3, ((j * j4) + (j3 * j3)) * 2, ((j * j5) + (j3 * j4)) * 2, (j2 * j6) + (j3 * 4 * j5) + (j4 * j4), ((j * j7) + (j3 * j6) + (j4 * j5)) * 2, ((j3 * 2 * j7) + (j * j8) + (j4 * j6) + (j5 * j5)) * 2, ((j * j9) + (j3 * j8) + (j4 * j7) + (j5 * j6)) * 2, (((((j5 * j7) + (j3 * j9)) * 2) + (j * j10) + (j4 * j8)) * 2) + (j6 * j6), ((j * j11) + (j3 * j10) + (j4 * j9) + (j5 * j8) + (j6 * j7)) * 2, ((((j3 * j11) + (j5 * j9)) * 2) + (j4 * j10) + (j6 * j8) + (j7 * j7)) * 2, ((j4 * j11) + (j5 * j10) + (j6 * j9) + (j7 * j8)) * 2, (((((j5 * j11) + (j7 * j9)) * 2) + (j6 * j10)) * 2) + (j8 * j8), ((j6 * j11) + (j7 * j10) + (j8 * j9)) * 2, ((j7 * 2 * j11) + (j8 * j10) + (j9 * j9)) * 2, ((j8 * j11) + (j9 * j10)) * 2, (j9 * 4 * j11) + (j10 * j10), j10 * 2 * j11, 2 * j11 * j11}, jArr);
    }

    public static void g(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i = 0; i < 10; i++) {
            jArr[i] = jArr2[i] - jArr3[i];
        }
    }

    public static void h(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i = 0; i < 10; i++) {
            jArr[i] = jArr2[i] + jArr3[i];
        }
    }
}
