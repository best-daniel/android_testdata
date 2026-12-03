package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class ih1 {
    public static /* synthetic */ String A(int i) {
        switch (i) {
            case 1:
                return "INITIALIZE";
            case 2:
                return "RESOURCE_CACHE";
            case 3:
                return "DATA_CACHE";
            case 4:
                return "SOURCE";
            case 5:
                return "ENCODE";
            case 6:
                return "FINISHED";
            default:
                return "null";
        }
    }

    public static boolean a(int i, int i2, int i3) {
        switch (i) {
            case 1:
                return ((i2 + i3) & 1) == 0;
            case 2:
                return (i2 & 1) == 0;
            case 3:
                return i3 % 3 == 0;
            case 4:
                return (i2 + i3) % 3 == 0;
            case 5:
                return (((i3 / 3) + (i2 / 2)) & 1) == 0;
            case 6:
                return (i2 * i3) % 6 == 0;
            case 7:
                return (i2 * i3) % 6 < 3;
            default:
                return ((((i2 * i3) % 3) + (i2 + i3)) & 1) == 0;
        }
    }

    public static int b(int i, int i2, int i3) {
        return i3 - (Integer.numberOfLeadingZeros(i) * i2);
    }

    public static int c(int i, long j, int i2) {
        return i2 - (Long.numberOfLeadingZeros(j) * i);
    }

    public static ye9 d(co3 co3Var, eo3 eo3Var, int i) {
        return y94.a(new do3(co3Var, eo3Var, i, 0));
    }

    public static ye9 e(io3 io3Var, int i) {
        return y94.a(new ho3(io3Var, i));
    }

    public static Object f(int i, ArrayList arrayList) {
        return arrayList.get(arrayList.size() - i);
    }

    public static String g(int i, String str) {
        return i + str;
    }

    public static String h(Object obj, String str) {
        return str + obj;
    }

    public static String i(String str, String str2, List list) {
        return str + list + str2;
    }

    public static String j(String str, String str2, boolean z) {
        return str + z + str2;
    }

    public static String k(StringBuilder sb, List list, String str) {
        sb.append(list);
        sb.append(str);
        return sb.toString();
    }

    public static StringBuilder l(String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        return sb;
    }

    public static ArrayList m(int i, HashMap map, ArrayList arrayList, int i2, String str) {
        map.put(Integer.valueOf(i), arrayList);
        ArrayList arrayList2 = new ArrayList(i2);
        arrayList2.add(str);
        return arrayList2;
    }

    public static NoWhenBranchMatchedException n(qc5 qc5Var, int i, boolean z) {
        qc5Var.e0(i);
        qc5Var.q(z);
        return new NoWhenBranchMatchedException();
    }

    public static void o(int i, qc5 qc5Var, nr nrVar, qc5 qc5Var2, e43 e43Var) {
        bjf.j(nrVar, qc5Var, Integer.valueOf(i));
        bjf.i(qc5Var2, e43Var);
    }

    public static void p(int i, String str, String str2) {
        Log.d(str2, str + i);
    }

    public static void q(int i, String str, HashMap map, String str2) {
        map.put(str2, new nx3(i, str));
    }

    public static void r(int i, HashMap map, String str, int i2, String str2) {
        map.put(str, Integer.valueOf(i));
        map.put(str2, Integer.valueOf(i2));
    }

    public static void s(String str, String str2, String str3) {
        q8f.B(str3, str + str2);
    }

    public static void t(String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
    }

    public static void u(String str, LinkedHashMap linkedHashMap, String str2) {
        linkedHashMap.put(str2, new ip6(str));
    }

    public static void v(HashMap map, String str, Integer num, int i, String str2) {
        map.put(str, num);
        map.put(str2, Integer.valueOf(i));
    }

    public static void w(int i, String str, HashMap map, String str2) {
        map.put(str2, new ox3(i, str));
    }

    public static void x(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    public static void y(int i, String str, HashMap map, String str2) {
        map.put(str2, new qx3(i, str));
    }

    public static /* synthetic */ String z(int i) {
        switch (i) {
            case 1:
                return "NONE";
            case 2:
                return "LEFT";
            case 3:
                return "TOP";
            case 4:
                return "RIGHT";
            case 5:
                return "BOTTOM";
            case 6:
                return "BASELINE";
            case 7:
                return "CENTER";
            case 8:
                return "CENTER_X";
            case 9:
                return "CENTER_Y";
            default:
                throw null;
        }
    }
}
