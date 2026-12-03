package defpackage;

import android.os.Build;
import android.util.Range;
import androidx.camera.camera2.compat.quirk.ExtraCroppingQuirk;
import androidx.compose.runtime.Composer;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class grf {
    public static final void a(boolean z, bb5 bb5Var, Composer composer, int i, int i2) {
        boolean z2;
        int i3;
        boolean z3;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-642000585);
        int i4 = i2 & 1;
        int i5 = 4;
        if (i4 != 0) {
            i3 = i | 6;
            z2 = z;
        } else {
            z2 = z;
            i3 = (qc5Var.h(z2) ? 4 : 2) | i;
        }
        int i6 = i3 | (qc5Var.i(bb5Var) ? 32 : 16);
        if (qc5Var.V(i6 & 1, (i6 & 19) != 18)) {
            z3 = i4 != 0 ? true : z2;
            Object objA = gf7.a(qc5Var);
            if (objA == null) {
                qc5Var.e0(1512740606);
                objA = hf7.a(qc5Var);
            } else {
                qc5Var.e0(1512737723);
            }
            qc5Var.q(false);
            if (objA == null) {
                oq3.j("No NavigationEventDispatcherOwner was provided via LocalNavigationEventDispatcherOwner and no OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner. Please provide one of the two.");
                return;
            }
            boolean zG = qc5Var.g(objA);
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (zG || objS == j48Var) {
                za8 za8Var = objA instanceof za8 ? (za8) objA : null;
                ya8 navigationEventDispatcher = za8Var != null ? za8Var.getNavigationEventDispatcher() : null;
                ri8 ri8Var = objA instanceof ri8 ? (ri8) objA : null;
                objS = new fo0(navigationEventDispatcher, ri8Var != null ? ri8Var.getOnBackPressedDispatcher() : null);
                qc5Var.o0(objS);
            }
            fo0 fo0Var = (fo0) objS;
            Object objS2 = qc5Var.S();
            if (objS2 == j48Var) {
                objS2 = xze.n(qc5Var);
                qc5Var.o0(objS2);
            }
            xh3 xh3Var = (xh3) objS2;
            long j = qc5Var.T;
            boolean zG2 = qc5Var.g(fo0Var) | qc5Var.f(j);
            Object objS3 = qc5Var.S();
            if (zG2 || objS3 == j48Var) {
                objS3 = new c43(xh3Var, new s69(objA, j));
                qc5Var.o0(objS3);
            }
            c43 c43Var = (c43) objS3;
            qc5Var.e0(-348514256);
            boolean zI = qc5Var.i(c43Var) | qc5Var.i(bb5Var);
            Object objS4 = qc5Var.S();
            if (zI || objS4 == j48Var) {
                objS4 = new ge6(26, c43Var, bb5Var);
                qc5Var.o0(objS4);
            }
            xze.j((ma5) objS4, qc5Var);
            Boolean boolValueOf = Boolean.valueOf(z3);
            int i7 = i6 & 14;
            boolean zI2 = qc5Var.i(c43Var) | (i7 == 4);
            Object objS5 = qc5Var.S();
            if (zI2 || objS5 == j48Var) {
                objS5 = new ho0(c43Var, z3, 11);
                qc5Var.o0(objS5);
            }
            j7f.a(boolValueOf, c43Var, null, (Function1) objS5, qc5Var, i7);
            boolean zI3 = qc5Var.i(fo0Var) | qc5Var.i(c43Var);
            Object objS6 = qc5Var.S();
            if (zI3 || objS6 == j48Var) {
                objS6 = new iq8(i5, fo0Var, c43Var);
                qc5Var.o0(objS6);
            }
            xze.b(fo0Var, c43Var, (Function1) objS6, qc5Var);
            qc5Var.q(false);
        } else {
            qc5Var.Y();
            z3 = z2;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bg5(z3, bb5Var, i, i2);
        }
    }

    public static final long b(cm9 cm9Var, e51 e51Var, int i, long j, long j2) {
        e51 e51Var2;
        z11 z11Var = cm9Var.b;
        e51Var.getClass();
        long j3 = i;
        irf.c(e51Var.d(), 0L, j3);
        if (cm9Var.c) {
            oq3.j("closed");
            return 0L;
        }
        long jMax = j;
        int i2 = i;
        e51 e51Var3 = e51Var;
        while (true) {
            long jA = e.a(z11Var, e51Var3, jMax, j2, i2);
            long j4 = jMax;
            if (jA != -1) {
                return jA;
            }
            long j5 = z11Var.b;
            long j6 = (j5 - j3) + 1;
            if (j6 < j2) {
                if (j5 < j2) {
                    e51Var2 = e51Var;
                } else {
                    int iMax = (int) Math.max(1L, (j5 - j2) + 1);
                    int iMin = ((int) Math.min(j3, (z11Var.b - j4) + 1)) - 1;
                    if (iMax <= iMin) {
                        while (true) {
                            e51Var2 = e51Var;
                            if (z11Var.C(iMin, z11Var.b - ((long) iMin), e51Var2)) {
                                break;
                            }
                            if (iMin != iMax) {
                                iMin--;
                            }
                        }
                    }
                }
                if (cm9Var.a.H(z11Var, 8192L) != -1) {
                    i2 = i;
                    jMax = Math.max(j4, j6);
                    e51Var3 = e51Var2;
                }
            }
            return -1L;
        }
    }

    public static boolean c() {
        String str = Build.MANUFACTURER;
        str.getClass();
        if (!str.equalsIgnoreCase("Samsung")) {
            String str2 = Build.BRAND;
            str2.getClass();
            if (!str2.equalsIgnoreCase("Samsung")) {
                return false;
            }
        }
        LinkedHashMap linkedHashMap = ExtraCroppingQuirk.a;
        String str3 = Build.MODEL;
        str3.getClass();
        Locale locale = Locale.ROOT;
        String upperCase = str3.toUpperCase(locale);
        upperCase.getClass();
        if (!linkedHashMap.containsKey(upperCase)) {
            return false;
        }
        String upperCase2 = str3.toUpperCase(locale);
        upperCase2.getClass();
        Range range = (Range) linkedHashMap.get(upperCase2);
        if (range != null) {
            return range.contains(Integer.valueOf(Build.VERSION.SDK_INT));
        }
        return true;
    }

    public static String d(sxe sxeVar) {
        StringBuilder sb = new StringBuilder(sxeVar.h());
        for (int i = 0; i < sxeVar.h(); i++) {
            byte bA = sxeVar.a(i);
            if (bA == 34) {
                sb.append("\\\"");
            } else if (bA == 39) {
                sb.append("\\'");
            } else if (bA != 92) {
                switch (bA) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bA < 32 || bA > 126) {
                            sb.append('\\');
                            sb.append((char) (((bA >>> 6) & 3) + 48));
                            sb.append((char) (((bA >>> 3) & 7) + 48));
                            sb.append((char) ((bA & 7) + 48));
                        } else {
                            sb.append((char) bA);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }
}
