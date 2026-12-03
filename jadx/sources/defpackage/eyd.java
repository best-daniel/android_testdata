package defpackage;

import android.util.Base64;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class eyd {
    public static e56 a;

    public static final void a(long j, Modifier modifier, z23 z23Var, Composer composer, int i) {
        long j2;
        z23 z23Var2;
        Modifier modifier2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-227355035);
        int i2 = i | 48;
        if (qc5Var.V(i2 & 1, (i2 & 147) != 146)) {
            qn5 qn5Var = new qn5(45.0d, 45.0d, 45.0d, 45.0d);
            e3b e3bVarA = qn5Var.a();
            r08 r08Var = r08.b;
            Modifier modifierA = b7d.a(m8b.d(r08Var, 1.0f), 0.75f);
            long j3 = qv2.b;
            Modifier modifierE = yv0.E(modifierA, qv2.c(0.1f, j3), 6.0d, 1.0d, qn5Var, 1.0f);
            j2 = j;
            Modifier modifierB = dmd.b(modifierE, j2, e3bVarA);
            y68 y68Var = azc.a;
            Modifier modifierA2 = acf.a(pxe.c(modifierB, 0.5f, azc.b(qv2.c(0.15f, j3), qv2.c(0.22f, qv2.e)), e3bVarA), e3bVarA);
            js7 js7VarC = my0.c(mm5.a, false);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierA2);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(l43.f, qc5Var, js7VarC);
            bjf.j(l43.e, qc5Var, gx8VarM);
            bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
            bjf.i(qc5Var, l43.h);
            bjf.j(l43.d, qc5Var, modifierF);
            z23Var2 = z23Var;
            z23Var2.invoke(xy0.a, qc5Var, 54);
            qc5Var.q(true);
            modifier2 = r08Var;
        } else {
            j2 = j;
            z23Var2 = z23Var;
            qc5Var.Y();
            modifier2 = modifier;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new zl(j2, modifier2, z23Var2, i);
        }
    }

    public static final void b(ki2 ki2Var, double d, s42 s42Var, ma5 ma5Var, Modifier modifier, z23 z23Var, Composer composer, int i) {
        Modifier modifier2;
        boolean z;
        s42Var.getClass();
        ma5Var.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(142318837);
        int i2 = i | (qc5Var.g(ki2Var) ? 4 : 2) | (qc5Var.c(d) ? 32 : 16) | (qc5Var.g(s42Var) ? 256 : 128) | (qc5Var.i(ma5Var) ? 2048 : 1024) | 24576;
        if (qc5Var.V(i2 & 1, (74899 & i2) != 74898)) {
            if (ki2Var != null) {
                qc5Var.e0(-670541149);
                z = ((pc6) qc5Var.k(sd6.a)).d;
                qc5Var.q(false);
            } else {
                qc5Var.e0(688062098);
                qc5Var.q(false);
                z = false;
            }
            int i3 = i2 & 7168;
            boolean z2 = i3 == 2048;
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (z2 || objS == j48Var) {
                objS = new ts1(14, ma5Var);
                qc5Var.o0(objS);
            }
            fte.a(z, (ma5) objS, qc5Var, 0, 0);
            Object objS2 = qc5Var.S();
            if (objS2 == j48Var) {
                objS2 = j.f(ki2Var);
                qc5Var.o0(objS2);
            }
            y68 y68Var = (y68) objS2;
            if (ki2Var != null) {
                y68Var.setValue(ki2Var);
            }
            rib ribVarA = s42Var.a();
            rib ribVarG = uhd.g((float) s42Var.b, (float) s42Var.c, null, 4);
            uz4 uz4Var = m8b.c;
            js7 js7VarC = my0.c(mm5.a, false);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, uz4Var);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(l43.f, qc5Var, js7VarC);
            bjf.j(l43.e, qc5Var, gx8VarM);
            bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
            bjf.i(qc5Var, l43.h);
            bjf.j(l43.d, qc5Var, modifierF);
            if (ki2Var != null) {
                qc5Var.e0(1197105489);
                boolean z3 = i3 == 2048;
                Object objS3 = qc5Var.S();
                if (z3 || objS3 == j48Var) {
                    objS3 = new mv1(3, ma5Var);
                    qc5Var.o0(objS3);
                }
                my0.a(wtb.a(uz4Var, ma5Var, (PointerInputEventHandler) objS3), qc5Var, 0);
                qc5Var.q(false);
            } else {
                qc5Var.e0(1197218887);
                qc5Var.q(false);
            }
            float f = (float) (10.0d + d);
            int iZ0 = ((p24) qc5Var.k(h63.h)).z0(f);
            boolean z4 = ki2Var != null;
            boolean zE = qc5Var.e(iZ0);
            Object objS4 = qc5Var.S();
            if (zE || objS4 == j48Var) {
                objS4 = new li2(iZ0, 0);
                qc5Var.o0(objS4);
            }
            hq4 hq4VarA = cq4.g(ribVarG, (Function1) objS4).a(cq4.b(ribVarA, 2));
            boolean zE2 = qc5Var.e(iZ0);
            Object objS5 = qc5Var.S();
            if (zE2 || objS5 == j48Var) {
                objS5 = new li2(iZ0, 1);
                qc5Var.o0(objS5);
            }
            ht4 ht4VarA = cq4.h(ribVarG, (Function1) objS5).a(cq4.c(ribVarA, 2));
            fs0 fs0Var = mm5.X;
            xy0 xy0Var = xy0.a;
            r08 r08Var = r08.b;
            lq3.d(z4, xbf.l(m8b.d(xy0Var.a(r08Var, fs0Var), 1.0f), 10.0f, 0.0f, 10.0f, f, 2), hq4VarA, ht4VarA, null, xse.k(1118318675, new sq2(5, y68Var, z23Var), qc5Var), qc5Var, 196608, 16);
            qc5Var.q(true);
            modifier2 = r08Var;
        } else {
            qc5Var.Y();
            modifier2 = modifier;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new s11(ki2Var, d, s42Var, ma5Var, modifier2, z23Var, i);
        }
    }

    public static void c(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr[6] ^ jArr2[6];
        jArr3[7] = jArr2[7] ^ jArr[7];
    }

    public static String d() throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-512");
        byte[] bytes = ch0.e().getBytes(zq1.a);
        bytes.getClass();
        String strEncodeToString = Base64.encodeToString(messageDigest.digest(bytes), 3);
        strEncodeToString.getClass();
        return strEncodeToString;
    }

    public static void e(long[] jArr, long[] jArr2) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        jArr2[0] = j & 576460752303423487L;
        jArr2[1] = ((j >>> 59) ^ (j2 << 5)) & 576460752303423487L;
        jArr2[2] = ((j2 >>> 54) ^ (j3 << 10)) & 576460752303423487L;
        jArr2[3] = (j3 >>> 49) ^ (j4 << 15);
    }

    public static void f(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[4];
        long[] jArr5 = new long[4];
        e(jArr, jArr4);
        e(jArr2, jArr5);
        g(jArr4[0], jArr5[0], jArr3, 0);
        g(jArr4[1], jArr5[1], jArr3, 1);
        g(jArr4[2], jArr5[2], jArr3, 2);
        g(jArr4[3], jArr5[3], jArr3, 3);
        for (int i = 5; i > 0; i--) {
            jArr3[i] = jArr3[i] ^ jArr3[i - 1];
        }
        g(jArr4[1] ^ jArr4[0], jArr5[1] ^ jArr5[0], jArr3, 1);
        g(jArr4[3] ^ jArr4[2], jArr5[3] ^ jArr5[2], jArr3, 3);
        for (int i2 = 7; i2 > 1; i2--) {
            jArr3[i2] = jArr3[i2] ^ jArr3[i2 - 2];
        }
        long j = jArr4[0] ^ jArr4[2];
        long j2 = jArr4[1] ^ jArr4[3];
        long j3 = jArr5[0] ^ jArr5[2];
        long j4 = jArr5[3] ^ jArr5[1];
        g(j ^ j2, j3 ^ j4, jArr3, 3);
        long[] jArr6 = new long[3];
        g(j, j3, jArr6, 0);
        g(j2, j4, jArr6, 1);
        long j5 = jArr6[0];
        long j6 = jArr6[1];
        long j7 = jArr6[2];
        long j8 = jArr3[2] ^ j5;
        jArr3[2] = j8;
        long j9 = (j5 ^ j6) ^ jArr3[3];
        jArr3[3] = j9;
        long j10 = (j6 ^ j7) ^ jArr3[4];
        jArr3[4] = j10;
        long j11 = j7 ^ jArr3[5];
        jArr3[5] = j11;
        long j12 = jArr3[0];
        long j13 = jArr3[1];
        long j14 = jArr3[6];
        long j15 = jArr3[7];
        jArr3[0] = j12 ^ (j13 << 59);
        jArr3[1] = (j13 >>> 5) ^ (j8 << 54);
        jArr3[2] = (j8 >>> 10) ^ (j9 << 49);
        jArr3[3] = (j9 >>> 15) ^ (j10 << 44);
        jArr3[4] = (j10 >>> 20) ^ (j11 << 39);
        jArr3[5] = (j11 >>> 25) ^ (j14 << 34);
        jArr3[6] = (j14 >>> 30) ^ (j15 << 29);
        jArr3[7] = j15 >>> 35;
    }

    public static void g(long j, long j2, long[] jArr, int i) {
        long j3 = j2 << 1;
        long j4 = j3 ^ j2;
        long j5 = j2 << 2;
        long j6 = j4 << 1;
        long[] jArr2 = {0, j2, j3, j4, j5, j5 ^ j2, j6, j6 ^ j2};
        int i2 = (int) j;
        long j7 = (jArr2[(i2 >>> 3) & 7] << 3) ^ jArr2[i2 & 7];
        long j8 = 0;
        int i3 = 54;
        do {
            int i4 = (int) (j >>> i3);
            long j9 = jArr2[i4 & 7] ^ (jArr2[(i4 >>> 3) & 7] << 3);
            j7 ^= j9 << i3;
            j8 ^= j9 >>> (-i3);
            i3 -= 6;
        } while (i3 > 0);
        jArr[i] = jArr[i] ^ (576460752303423487L & j7);
        int i5 = i + 1;
        jArr[i5] = jArr[i5] ^ ((j7 >>> 59) ^ (j8 << 5));
    }

    public static void h(long[] jArr, long[] jArr2) {
        twe.d(0, jArr[0], jArr2);
        twe.d(2, jArr[1], jArr2);
        twe.d(4, jArr[2], jArr2);
        long j = jArr[3];
        jArr2[6] = twe.c((int) j);
        jArr2[7] = ((long) twe.b((int) (j >>> 32))) & 4294967295L;
    }

    public static void i(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[8];
        f(jArr, jArr2, jArr4);
        j(jArr4, jArr3);
    }

    public static void j(long[] jArr, long[] jArr2) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long j5 = jArr[4];
        long j6 = jArr[5];
        long j7 = jArr[6];
        long j8 = jArr[7];
        long j9 = j6 ^ (j8 >>> 31);
        long j10 = (j5 ^ ((j8 >>> 41) ^ (j8 << 33))) ^ (j7 >>> 31);
        long j11 = ((j4 ^ (j8 << 23)) ^ ((j7 >>> 41) ^ (j7 << 33))) ^ (j9 >>> 31);
        long j12 = j ^ (j10 << 23);
        long j13 = (j2 ^ (j9 << 23)) ^ ((j10 >>> 41) ^ (j10 << 33));
        long j14 = ((j3 ^ (j7 << 23)) ^ ((j9 >>> 41) ^ (j9 << 33))) ^ (j10 >>> 31);
        long j15 = j11 >>> 41;
        jArr2[0] = j12 ^ j15;
        jArr2[1] = (j15 << 10) ^ j13;
        jArr2[2] = j14;
        jArr2[3] = 2199023255551L & j11;
    }

    public static void k(long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[8];
        h(jArr, jArr3);
        j(jArr3, jArr2);
    }

    public static void l(int i, long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[8];
        h(jArr, jArr3);
        j(jArr3, jArr2);
        while (true) {
            i--;
            if (i <= 0) {
                return;
            }
            h(jArr2, jArr3);
            j(jArr3, jArr2);
        }
    }
}
