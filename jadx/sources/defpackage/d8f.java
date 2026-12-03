package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d8f {
    public static e52 a(String str) {
        String strSubstring;
        if (!zob.t(str, "#", false)) {
            return null;
        }
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                strSubstring = str;
                break;
            }
            if (str.charAt(i) != '#') {
                strSubstring = str.substring(0, i);
                break;
            }
            i++;
        }
        String strB = sob.B(strSubstring.length(), str);
        if (strSubstring.length() > 6 || !zob.t(strB, " ", false)) {
            return null;
        }
        int length2 = strSubstring.length();
        String strL0 = sob.l0(strB, ' ');
        String strC = strL0;
        while (zob.k(strC, "#", false)) {
            strC = sob.C(1, strC);
        }
        if (strC.length() < strL0.length() && (strC.length() == 0 || zob.k(strC, " ", false))) {
            strL0 = sob.l0(strC, ' ');
        }
        return new e52(length2, strL0);
    }

    public static final Object b(n67 n67Var, utb utbVar) {
        try {
            if (n67Var.isDone()) {
                return g4.h(n67Var);
            }
            ji1 ji1Var = new ji1(1, kxe.j(utbVar));
            ji1Var.u();
            n67Var.a(new zle(8, n67Var, ji1Var), m74.a);
            ji1Var.w(new fi(n67Var, 21));
            return ji1Var.s();
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            cause.getClass();
            throw cause;
        }
    }

    public static final int c(float f) {
        return Math.round((float) Math.ceil(f));
    }

    public static ArrayList d(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        Character chValueOf = null;
        int i = 0;
        boolean z = false;
        while (true) {
            boolean z2 = true;
            if (i >= length) {
                break;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt == '|' && chValueOf != null && chValueOf.charValue() == '\\') {
                sb.setLength(sb.length() - 1);
                sb.append('|');
            } else {
                if (cCharAt == '|') {
                    arrayList.add(sb.toString());
                    sb.setLength(0);
                } else {
                    sb.append(cCharAt);
                }
                chValueOf = Character.valueOf(cCharAt);
                i++;
                z = z2;
            }
            z2 = false;
            chValueOf = Character.valueOf(cCharAt);
            i++;
            z = z2;
        }
        if (!z) {
            arrayList.add(sb.toString());
        }
        if (zob.t(str, "|", false)) {
            arrayList.remove(0);
        }
        ArrayList arrayList2 = new ArrayList(kv2.d(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList2.add(sob.l0((String) obj, ' '));
        }
        return arrayList2;
    }

    public static lr8 e(String str) {
        if (zob.t(str, "[ ] ", false)) {
            return new lr8(Boolean.FALSE, sob.B(4, str));
        }
        return (zob.t(str, "[x] ", false) || zob.t(str, "[X] ", false)) ? new lr8(Boolean.TRUE, sob.B(4, str)) : new lr8(null, str);
    }

    public static boolean f(String str) {
        int length = str.length();
        Character chValueOf = null;
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '|' && (chValueOf == null || chValueOf.charValue() != '\\')) {
                return true;
            }
            chValueOf = Character.valueOf(cCharAt);
        }
        return false;
    }

    public static boolean g(List list) {
        if (!list.isEmpty()) {
            if (list.isEmpty()) {
                return true;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Set set = h72.s;
                StringBuilder sb = new StringBuilder();
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt != ':') {
                        sb.append(cCharAt);
                    }
                }
                String string = sb.toString();
                if (string.length() > 0) {
                    for (int i2 = 0; i2 < string.length(); i2++) {
                        if (string.charAt(i2) == '-') {
                        }
                    }
                    int i3 = 0;
                    for (int i4 = 0; i4 < str.length(); i4++) {
                        if (str.charAt(i4) == ':') {
                            i3++;
                        }
                    }
                    if (i3 <= 2) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static g72 h(String str) {
        String strSubstring;
        Integer numV;
        String strB;
        Character chF;
        char cCharValue;
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\t') {
                i2 += 4;
            } else {
                if (cCharAt != ' ') {
                    break;
                }
                i2++;
            }
            i++;
        }
        String strSubstring2 = str.substring(i);
        int i3 = i2 / 2;
        Character chF2 = sob.F(strSubstring2);
        if (chF2 == null || !sob.A("-*+", chF2.charValue())) {
            int length = strSubstring2.length();
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    strSubstring = strSubstring2;
                    break;
                }
                if (!Character.isDigit(strSubstring2.charAt(i4))) {
                    strSubstring = strSubstring2.substring(0, i4);
                    break;
                }
                i4++;
            }
            int length2 = strSubstring.length();
            if (1 <= length2 && length2 < 10 && (numV = zob.v(10, strSubstring)) != null && (chF = sob.F((strB = sob.B(strSubstring.length(), strSubstring2)))) != null && ((cCharValue = chF.charValue()) == '.' || cCharValue == ')')) {
                String strB2 = sob.B(1, strB);
                if (zob.t(strB2, " ", false) || zob.t(strB2, "\t", false)) {
                    lr8 lr8VarE = e(sob.l0(strB2, ' ', '\t'));
                    return new g72(i3, numV, (Boolean) lr8VarE.a, (String) lr8VarE.b);
                }
            }
        } else {
            String strB3 = sob.B(1, strSubstring2);
            if (zob.t(strB3, " ", false) || zob.t(strB3, "\t", false)) {
                lr8 lr8VarE2 = e(sob.l0(strB3, ' ', '\t'));
                return new g72(i3, null, (Boolean) lr8VarE2.a, (String) lr8VarE2.b);
            }
        }
        return null;
    }
}
