package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g5f {
    public static final pm7 a = new pm7(Boolean.FALSE);

    public static final void a(cj5 cj5Var, Modifier modifier, iy6 iy6Var, gq8 gq8Var, a40 a40Var, y30 y30Var, b25 b25Var, boolean z, gp8 gp8Var, Function1 function1, Composer composer, int i) {
        iy6 iy6Var2;
        b25 b25Var2;
        boolean z2;
        gp8 gp8Var2;
        iy6 iy6Var3;
        gp8 gp8VarB;
        int i2;
        b25 b25Var3;
        boolean z3;
        y30 y30Var2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-2072102870);
        int i3 = i | (qc5Var.g(cj5Var) ? 4 : 2) | (qc5Var.g(modifier) ? 32 : 16) | 128 | (qc5Var.g(gq8Var) ? 2048 : 1024) | 373317632;
        int i4 = qc5Var.i(function1) ? 4 : 2;
        if (qc5Var.V(i3 & 1, ((306783379 & i3) == 306783378 && (i4 & 3) == 2) ? false : true)) {
            qc5Var.a0();
            int i5 = i & 1;
            j48 j48Var = s43.a;
            if (i5 == 0 || qc5Var.D()) {
                zx6 zx6Var = ky6.a;
                Object[] objArr = new Object[0];
                z9a z9aVar = iy6.w;
                boolean zE = qc5Var.e(0) | qc5Var.e(0);
                Object objS = qc5Var.S();
                if (zE || objS == j48Var) {
                    objS = new vn6(5);
                    qc5Var.o0(objS);
                }
                iy6Var3 = (iy6) qr7.l(objArr, z9aVar, (ma5) objS, qc5Var, 0);
                rq3 rq3VarA = lib.a(qc5Var);
                boolean zG = qc5Var.g(rq3VarA);
                Object objS2 = qc5Var.S();
                if (zG || objS2 == j48Var) {
                    objS2 = new ht3(rq3VarA);
                    qc5Var.o0(objS2);
                }
                gp8VarB = ip8.b(qc5Var);
                i2 = i3 & (-1908409217);
                b25Var3 = (ht3) objS2;
                z3 = true;
            } else {
                qc5Var.Y();
                i2 = i3 & (-1908409217);
                iy6Var3 = iy6Var;
                z3 = z;
                gp8VarB = gp8Var;
                b25Var3 = b25Var;
            }
            qc5Var.r();
            int i6 = (i2 & 14) | 48;
            boolean z4 = (((i6 & 14) ^ 6) > 4 && qc5Var.g(cj5Var)) || (i6 & 6) == 4;
            Object objS3 = qc5Var.S();
            if (z4 || objS3 == j48Var) {
                y30Var2 = y30Var;
                objS3 = new hj5(new cs5(cj5Var, y30Var2));
                qc5Var.o0(objS3);
            } else {
                y30Var2 = y30Var;
            }
            iy6Var2 = iy6Var3;
            gp8 gp8Var3 = gp8VarB;
            j5f.c(modifier, iy6Var2, (hj5) objS3, gq8Var, b25Var3, z3, gp8Var3, a40Var, y30Var2, function1, qc5Var, (i2 & 7168) | ((i2 >> 3) & 14) | 196608 | 817913856, 6 | ((i4 << 3) & 112));
            gp8Var2 = gp8Var3;
            z2 = z3;
            b25Var2 = b25Var3;
        } else {
            qc5Var.Y();
            iy6Var2 = iy6Var;
            b25Var2 = b25Var;
            z2 = z;
            gp8Var2 = gp8Var;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new ox6(cj5Var, modifier, iy6Var2, gq8Var, a40Var, y30Var, b25Var2, z2, gp8Var2, function1, i);
        }
    }

    public static void b(int i) {
        if (2 > i || i >= 37) {
            x21.k(new sa6(2, 36, 1), px3.m(i, "radix ", " was not in valid range "));
        }
    }

    public static final boolean c(char c, char c2, boolean z) {
        if (c == c2) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c);
        char upperCase2 = Character.toUpperCase(c2);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static boolean d(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    public static String e(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            oq3.n("Invalid input received");
            return null;
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }
}
