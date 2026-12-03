package defpackage;

import android.os.SystemClock;
import android.os.Trace;
import java.security.Key;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.KotlinNothingValueException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class hh3 implements o91 {
    public static final /* synthetic */ int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 123, 124, 125, 126, 127, 128, 129, 130, 131, 132, 133, 134, 135, 136, 137, 138, 139, 140, 141, 142, 143, 144, 145, 146};

    public static void A(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static /* synthetic */ int B(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    public static /* synthetic */ int[] C(int i) {
        int[] iArr = new int[i];
        System.arraycopy(a, 0, iArr, 0, i);
        return iArr;
    }

    public static /* synthetic */ boolean a(int i, int i2) {
        if (i != 0) {
            return i == i2;
        }
        throw null;
    }

    public static double b(r03 r03Var) {
        Double dH = r03Var.h();
        dH.getClass();
        return dH.doubleValue();
    }

    public static float c(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    public static int d(int i, int i2, int i3, int i4) {
        return i + i2 + i3 + i4;
    }

    public static int e(int i, long j, int i2) {
        return (Long.hashCode(j) + i) * i2;
    }

    public static long f(long j) {
        Trace.endSection();
        return SystemClock.elapsedRealtimeNanos() - j;
    }

    public static lr8 g(String str, y50 y50Var, String str2, String str3, String str4) {
        return new lr8(str4, new m50(str, y50Var, str2, str3, null));
    }

    public static ClassCastException h(Iterator it) {
        it.next().getClass();
        return new ClassCastException();
    }

    public static String i(Class cls, StringBuilder sb) {
        sb.append(cls.getCanonicalName());
        return sb.toString();
    }

    public static String j(StringBuilder sb, String str, String str2, char c) {
        sb.append(str);
        sb.append(str2);
        sb.append(c);
        return sb.toString();
    }

    public static String k(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static String m(StringBuilder sb, boolean z, String str) {
        sb.append(z);
        sb.append(str);
        return sb.toString();
    }

    public static String n(Key key, StringBuilder sb, String str) {
        sb.append(key.getClass());
        sb.append(str);
        return sb.toString();
    }

    public static String o(Object[] objArr, int i, Locale locale, String str, StringBuilder sb) {
        sb.append(String.format(locale, str, Arrays.copyOf(objArr, i)));
        return sb.toString();
    }

    public static StringBuilder p(double d, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(d);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder q(int i, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb;
    }

    public static StringBuilder r(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static KotlinNothingValueException s(String str) {
        o86.c(str);
        return new KotlinNothingValueException();
    }

    public static void t(int i, int i2, int i3, int i4, int i5) {
        mmc.C(i);
        mmc.C(i2);
        mmc.C(i3);
        mmc.C(i4);
        mmc.C(i5);
    }

    public static void u(int i, z23 z23Var, qc5 qc5Var, boolean z) {
        z23Var.invoke(qc5Var, Integer.valueOf(i));
        qc5Var.q(z);
    }

    public static void v(int i, qc5 qc5Var, int i2, nr nrVar) {
        qc5Var.o0(Integer.valueOf(i));
        qc5Var.b(Integer.valueOf(i2), nrVar);
    }

    public static void w(int i, String str, String str2) {
        q8f.B(str2, str + i);
    }

    public static void x(qc5 qc5Var, boolean z, boolean z2, boolean z3) {
        qc5Var.q(z);
        qc5Var.q(z2);
        qc5Var.q(z3);
    }

    public static /* synthetic */ void y(Object obj) {
        if (obj == null) {
            return;
        }
        lb8.a();
    }

    public static void z(StringBuilder sb, String str, double d, String str2) {
        sb.append(str);
        sb.append(d);
        sb.append(str2);
    }
}
