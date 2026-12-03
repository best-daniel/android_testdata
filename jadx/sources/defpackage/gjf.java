package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gjf {
    public static final int[] a = {-1, -1, 0, -1, -1, -1, -1, -2};
    public static final int[] b = {1, 0, -2, 1, 1, -2, 0, 2, -2, -3, 3, -2, -1, -1, 0, -2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (jkf.a(iArr, iArr2, iArr3) != 0 || ((iArr3[7] >>> 1) >= Integer.MAX_VALUE && jkf.l(iArr3, a))) {
            b(iArr3);
        }
    }

    public static void b(int[] iArr) {
        long j = (((long) iArr[0]) & 4294967295L) + 1;
        iArr[0] = (int) j;
        long j2 = j >> 32;
        if (j2 != 0) {
            long j3 = j2 + (((long) iArr[1]) & 4294967295L);
            iArr[1] = (int) j3;
            j2 = j3 >> 32;
        }
        long j4 = ((((long) iArr[2]) & 4294967295L) - 1) + j2;
        iArr[2] = (int) j4;
        long j5 = (((long) iArr[3]) & 4294967295L) + 1 + (j4 >> 32);
        iArr[3] = (int) j5;
        long j6 = j5 >> 32;
        if (j6 != 0) {
            long j7 = j6 + (((long) iArr[4]) & 4294967295L);
            iArr[4] = (int) j7;
            long j8 = (j7 >> 32) + (((long) iArr[5]) & 4294967295L);
            iArr[5] = (int) j8;
            long j9 = (j8 >> 32) + (((long) iArr[6]) & 4294967295L);
            iArr[6] = (int) j9;
            j6 = j9 >> 32;
        }
        iArr[7] = (int) ((4294967295L & ((long) iArr[7])) + 1 + j6);
    }

    public static Modifier c(Modifier modifier, Function3 function3) {
        return modifier.e(new r43(function3));
    }

    public static ylc d() {
        return (ylc) ylc.d.getValue();
    }

    public static final Modifier e(Composer composer, Modifier modifier) {
        if (modifier.a(e43.d)) {
            return modifier;
        }
        qc5 qc5Var = (qc5) composer;
        qc5Var.f0(1219399079);
        Modifier modifier2 = (Modifier) modifier.c(r08.b, new c2(qc5Var, 8));
        qc5Var.q(false);
        return modifier2;
    }

    public static final Modifier f(Composer composer, Modifier modifier) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.e0(439770924);
        Modifier modifierE = e(qc5Var, modifier);
        qc5Var.q(false);
        return modifierE;
    }

    public static void g(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[16];
        jkf.r(iArr, iArr2, iArr4);
        h(iArr4, iArr3);
    }

    public static void h(int[] iArr, int[] iArr2) {
        long j = ((long) iArr[8]) & 4294967295L;
        long j2 = ((long) iArr[9]) & 4294967295L;
        long j3 = ((long) iArr[10]) & 4294967295L;
        long j4 = ((long) iArr[11]) & 4294967295L;
        long j5 = ((long) iArr[12]) & 4294967295L;
        long j6 = ((long) iArr[13]) & 4294967295L;
        long j7 = ((long) iArr[14]) & 4294967295L;
        long j8 = ((long) iArr[15]) & 4294967295L;
        long j9 = j3 + j4;
        long j10 = j6 + j7;
        long j11 = j10 + (j8 << 1);
        long j12 = j + j2 + j10;
        long j13 = j9 + j5 + j8 + j12;
        long j14 = (((long) iArr[0]) & 4294967295L) + j13 + j6 + j7 + j8;
        iArr2[0] = (int) j14;
        long j15 = (((((long) iArr[1]) & 4294967295L) + j13) - j) + j7 + j8 + (j14 >> 32);
        iArr2[1] = (int) j15;
        long j16 = ((((long) iArr[2]) & 4294967295L) - j12) + (j15 >> 32);
        iArr2[2] = (int) j16;
        long j17 = ((((((long) iArr[3]) & 4294967295L) + j13) - j2) - j3) + j6 + (j16 >> 32);
        iArr2[3] = (int) j17;
        long j18 = ((((((long) iArr[4]) & 4294967295L) + j13) - j9) - j) + j7 + (j17 >> 32);
        iArr2[4] = (int) j18;
        long jC = qq6.c(((long) iArr[5]) & 4294967295L, j11, j3, j18 >> 32);
        iArr2[5] = (int) jC;
        long j19 = (((long) iArr[6]) & 4294967295L) + j4 + j7 + j8 + (jC >> 32);
        iArr2[6] = (int) j19;
        long j20 = (((long) iArr[7]) & 4294967295L) + j13 + j11 + j5 + (j19 >> 32);
        iArr2[7] = (int) j20;
        i(iArr2, (int) (j20 >> 32));
    }

    public static void i(int[] iArr, int i) {
        long j;
        if (i != 0) {
            long j2 = ((long) i) & 4294967295L;
            long j3 = (((long) iArr[0]) & 4294967295L) + j2;
            iArr[0] = (int) j3;
            long j4 = j3 >> 32;
            if (j4 != 0) {
                long j5 = j4 + (((long) iArr[1]) & 4294967295L);
                iArr[1] = (int) j5;
                j4 = j5 >> 32;
            }
            long j6 = ((((long) iArr[2]) & 4294967295L) - j2) + j4;
            iArr[2] = (int) j6;
            long j7 = (((long) iArr[3]) & 4294967295L) + j2 + (j6 >> 32);
            iArr[3] = (int) j7;
            long j8 = j7 >> 32;
            if (j8 != 0) {
                long j9 = j8 + (((long) iArr[4]) & 4294967295L);
                iArr[4] = (int) j9;
                long j10 = (j9 >> 32) + (((long) iArr[5]) & 4294967295L);
                iArr[5] = (int) j10;
                long j11 = (j10 >> 32) + (((long) iArr[6]) & 4294967295L);
                iArr[6] = (int) j11;
                j8 = j11 >> 32;
            }
            long j12 = (4294967295L & ((long) iArr[7])) + j2 + j8;
            iArr[7] = (int) j12;
            j = j12 >> 32;
        } else {
            j = 0;
        }
        if (j != 0 || ((iArr[7] >>> 1) >= Integer.MAX_VALUE && jkf.l(iArr, a))) {
            b(iArr);
        }
    }

    public static void j(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        jkf.y(iArr, iArr3);
        h(iArr3, iArr2);
    }

    public static void k(int i, int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        jkf.y(iArr, iArr3);
        h(iArr3, iArr2);
        while (true) {
            i--;
            if (i <= 0) {
                return;
            }
            jkf.y(iArr2, iArr3);
            h(iArr3, iArr2);
        }
    }

    public static void l(int[] iArr, int[] iArr2, int[] iArr3) {
        if (jkf.A(iArr, iArr2, iArr3) != 0) {
            long j = (((long) iArr3[0]) & 4294967295L) - 1;
            iArr3[0] = (int) j;
            long j2 = j >> 32;
            if (j2 != 0) {
                long j3 = j2 + (((long) iArr3[1]) & 4294967295L);
                iArr3[1] = (int) j3;
                j2 = j3 >> 32;
            }
            long j4 = (((long) iArr3[2]) & 4294967295L) + 1 + j2;
            iArr3[2] = (int) j4;
            long j5 = ((((long) iArr3[3]) & 4294967295L) - 1) + (j4 >> 32);
            iArr3[3] = (int) j5;
            long j6 = j5 >> 32;
            if (j6 != 0) {
                long j7 = j6 + (((long) iArr3[4]) & 4294967295L);
                iArr3[4] = (int) j7;
                long j8 = (j7 >> 32) + (((long) iArr3[5]) & 4294967295L);
                iArr3[5] = (int) j8;
                long j9 = (j8 >> 32) + (((long) iArr3[6]) & 4294967295L);
                iArr3[6] = (int) j9;
                j6 = j9 >> 32;
            }
            iArr3[7] = (int) (((4294967295L & ((long) iArr3[7])) - 1) + j6);
        }
    }

    public static final rib m(o28 o28Var, Composer composer) {
        n28 n28Var = (n28) ((qc5) composer).k(or7.a);
        int iOrdinal = o28Var.ordinal();
        if (iOrdinal == 0) {
            n28Var.getClass();
            rib ribVar = n28.b;
            ribVar.getClass();
            return ribVar;
        }
        if (iOrdinal == 1) {
            n28Var.getClass();
            rib ribVar2 = n28.c;
            ribVar2.getClass();
            return ribVar2;
        }
        if (iOrdinal == 2) {
            n28Var.getClass();
            rib ribVar3 = n28.d;
            ribVar3.getClass();
            return ribVar3;
        }
        if (iOrdinal == 3) {
            n28Var.getClass();
            rib ribVar4 = n28.e;
            ribVar4.getClass();
            return ribVar4;
        }
        if (iOrdinal == 4) {
            n28Var.getClass();
            rib ribVar5 = n28.f;
            ribVar5.getClass();
            return ribVar5;
        }
        if (iOrdinal != 5) {
            x21.d();
            return null;
        }
        n28Var.getClass();
        rib ribVar6 = n28.g;
        ribVar6.getClass();
        return ribVar6;
    }
}
