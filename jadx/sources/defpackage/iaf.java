package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class iaf {
    public static final short[] a = {2285, 2571, 2970, 1812, 1493, 1422, 287, 202, 3158, 622, 1577, 182, 962, 2127, 1855, 1468, 573, 2004, 264, 383, 2500, 1458, 1727, 3199, 2648, 1017, 732, 608, 1787, 411, 3124, 1758, 1223, 652, 2777, 1015, 2036, 1491, 3047, 1785, 516, 3321, 3009, 2663, 1711, 2167, 126, 1469, 2476, 3239, 3058, 830, 107, 1908, 3082, 2378, 2931, 961, 1821, 2604, 448, 2264, 677, 2054, 2226, 430, 555, 843, 2078, 871, 1550, 105, 422, 587, 177, 3094, 3038, 2869, 1574, 1653, 3083, 778, 1159, 3182, 2552, 1483, 2727, 1119, 1739, 644, 2457, 349, 418, 329, 3173, 3254, 817, 1097, 603, 610, 1322, 2044, 1864, 384, 2114, 3193, 1218, 1994, 2455, 220, 2142, 1670, 2144, 1799, 2051, 794, 1819, 2475, 2459, 478, 3221, 3021, 996, 991, 958, 1869, 1522, 1628};
    public static final short[] b = {1701, 1807, 1460, 2371, 2338, 2333, 308, 108, 2851, 870, 854, 1510, 2535, 1278, 1530, 1185, 1659, 1187, 3109, 874, 1335, 2111, 136, 1215, 2945, 1465, 1285, 2007, 2719, 2726, 2232, 2512, 75, 156, 3000, 2911, 2980, 872, 2685, 1590, 2210, 602, 1846, 777, 147, 2170, 2551, 246, 1676, 1755, 460, 291, 235, 3152, 2742, 2907, 3224, 1779, 2458, 1251, 2486, 2774, 2899, 1103, 1275, 2652, 1065, 2881, 725, 1508, 2368, 398, 951, 247, 1421, 3222, 2499, 271, 90, 853, 1860, 3203, 1162, 1618, 666, 320, 8, 2813, 1544, 282, 1838, 1293, 2314, 552, 2677, 2106, 1571, 205, 2918, 1542, 2721, 2597, 2312, 681, 130, 1602, 1871, 829, 2946, 3065, 1325, 2756, 1861, 1474, 1202, 2367, 3147, 1752, 2707, 171, 3127, 3042, 1907, 1836, 1517, 359, 758, 1441};

    public static void a(short[] sArr, int i, short s, short s2, short s3, short s4, short s5) {
        sArr[i] = (short) (nf5.g(s * s3) + nf5.g(nf5.g(s2 * s4) * s5));
        int i2 = i + 1;
        sArr[i2] = (short) (nf5.g(s2 * s3) + nf5.g(s * s4));
    }

    public static final pl7 b(pl7 pl7Var) {
        lw6 lw6Var = pl7Var.C1.C1;
        while (true) {
            lw6 lw6VarW = lw6Var.w();
            lw6 lw6Var2 = null;
            if ((lw6VarW != null ? lw6VarW.X : null) == null) {
                pl7 pl7VarA1 = ((we8) lw6Var.T1.e).a1();
                pl7VarA1.getClass();
                return pl7VarA1;
            }
            lw6 lw6VarW2 = lw6Var.w();
            if (lw6VarW2 != null) {
                lw6Var2 = lw6VarW2.X;
            }
            lw6Var2.getClass();
            lw6 lw6VarW3 = lw6Var.w();
            lw6VarW3.getClass();
            lw6Var = lw6VarW3.X;
            lw6Var.getClass();
        }
    }

    public static final long c(f5c f5cVar, int i, boolean z, boolean z2) {
        m48 m48Var = f5cVar.b;
        long j = f5cVar.c;
        int iD = m48Var.d(i);
        if (iD >= m48Var.f) {
            return 9205357640488583168L;
        }
        boolean z3 = f5cVar.a(((!z || z2) && (z || !z2)) ? Math.max(i + (-1), 0) : i) == f5cVar.i(i);
        m48Var.k(i);
        int length = ((su) m48Var.a.b).b.length();
        ArrayList arrayList = m48Var.h;
        pr8 pr8Var = (pr8) arrayList.get(i == length ? arrayList.size() - 1 : njf.b(i, arrayList));
        fo foVar = pr8Var.a;
        int iD2 = pr8Var.d(i);
        d5c d5cVar = foVar.d;
        return (((long) Float.floatToRawIntBits(pj1.c(z3 ? d5cVar.i(iD2, false) : d5cVar.j(iD2, false), 0.0f, (int) (j >> 32)))) << 32) | (((long) Float.floatToRawIntBits(pj1.c(m48Var.b(iD), 0.0f, (int) (j & 4294967295L)))) & 4294967295L);
    }

    public static void d(zh1 zh1Var, String str, Exception exc) {
        zh1Var.getClass();
        zh1Var.i("chat_mirror_write_failure", jq7.g(new lr8("op", new r0c(str)), new lr8("code", new r0c(sob.f0(120, exc.toString())))));
    }
}
