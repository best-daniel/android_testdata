package com.caverock.androidsvg;

import android.util.Log;
import defpackage.ae0;
import defpackage.l51;
import defpackage.m51;
import defpackage.n51;
import defpackage.p6a;
import defpackage.t6a;
import defpackage.u51;
import defpackage.v51;
import defpackage.v6a;
import defpackage.w0;
import defpackage.w51;
import defpackage.x51;
import defpackage.x6a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final int b;
    public boolean c = false;
    public final m51 a = m51.b;

    public b(int i) {
        this.b = i;
    }

    public static int a(ArrayList arrayList, int i, v6a v6aVar) {
        int i2 = 0;
        if (i < 0) {
            return 0;
        }
        Object obj = arrayList.get(i);
        t6a t6aVar = v6aVar.b;
        if (obj != t6aVar) {
            return -1;
        }
        Iterator it = t6aVar.getChildren().iterator();
        while (it.hasNext()) {
            if (((x6a) it.next()) == v6aVar) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static ArrayList c(a aVar) {
        ArrayList arrayList = new ArrayList();
        while (!aVar.s()) {
            String str = (String) aVar.d;
            String strSubstring = null;
            if (!aVar.s()) {
                int i = aVar.b;
                char cCharAt = str.charAt(i);
                if ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z')) {
                    aVar.b = i;
                } else {
                    int iH = aVar.h();
                    while (true) {
                        if ((iH < 65 || iH > 90) && (iH < 97 || iH > 122)) {
                            break;
                        }
                        iH = aVar.h();
                    }
                    strSubstring = str.substring(i, aVar.b);
                }
            }
            if (strSubstring == null) {
                break;
            }
            try {
                arrayList.add(m51.valueOf(strSubstring));
            } catch (IllegalArgumentException unused) {
            }
            if (!aVar.Z()) {
                break;
            }
        }
        return arrayList;
    }

    public static boolean f(w51 w51Var, int i, ArrayList arrayList, int i2, v6a v6aVar) {
        x51 x51Var = (x51) w51Var.a.get(i);
        if (!i(x51Var, v6aVar)) {
            return false;
        }
        int i3 = x51Var.a;
        if (i3 == 1) {
            if (i != 0) {
                while (i2 >= 0) {
                    if (!h(w51Var, i - 1, arrayList, i2)) {
                        i2--;
                    }
                }
                return false;
            }
            return true;
        }
        if (i3 == 2) {
            return h(w51Var, i - 1, arrayList, i2);
        }
        int iA = a(arrayList, i2, v6aVar);
        if (iA <= 0) {
            return false;
        }
        return f(w51Var, i - 1, arrayList, i2, (v6a) v6aVar.b.getChildren().get(iA - 1));
    }

    public static boolean g(w51 w51Var, v6a v6aVar) {
        ArrayList arrayList = new ArrayList();
        Object obj = v6aVar.b;
        while (true) {
            if (obj == null) {
                break;
            }
            arrayList.add(0, obj);
            obj = ((x6a) obj).b;
        }
        int size = arrayList.size() - 1;
        ArrayList arrayList2 = w51Var.a;
        int size2 = arrayList2 == null ? 0 : arrayList2.size();
        ArrayList arrayList3 = w51Var.a;
        if (size2 == 1) {
            return i((x51) arrayList3.get(0), v6aVar);
        }
        return f(w51Var, (arrayList3 != null ? arrayList3.size() : 0) - 1, arrayList, size, v6aVar);
    }

    public static boolean h(w51 w51Var, int i, ArrayList arrayList, int i2) {
        x51 x51Var = (x51) w51Var.a.get(i);
        v6a v6aVar = (v6a) arrayList.get(i2);
        if (!i(x51Var, v6aVar)) {
            return false;
        }
        int i3 = x51Var.a;
        if (i3 == 1) {
            if (i != 0) {
                while (i2 > 0) {
                    i2--;
                    if (h(w51Var, i - 1, arrayList, i2)) {
                    }
                }
                return false;
            }
            return true;
        }
        if (i3 == 2) {
            return h(w51Var, i - 1, arrayList, i2 - 1);
        }
        int iA = a(arrayList, i2, v6aVar);
        if (iA <= 0) {
            return false;
        }
        return f(w51Var, i - 1, arrayList, i2, (v6a) v6aVar.b.getChildren().get(iA - 1));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code duplicated, block: B:29:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x006d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x006c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:? A[LOOP:1: B:28:0x005c->B:46:?, LOOP_END, SYNTHETIC] */
    public static boolean i(x51 x51Var, v6a v6aVar) {
        ArrayList arrayList;
        int size;
        int i;
        Object obj;
        ArrayList arrayList2;
        String str = x51Var.b;
        if (str == null || str.equals(v6aVar.n().toLowerCase(Locale.US))) {
            ArrayList arrayList3 = x51Var.c;
            if (arrayList3 == null) {
                arrayList = x51Var.d;
                if (arrayList != null) {
                    return true;
                }
                size = arrayList.size();
                i = 0;
                while (i < size) {
                    obj = arrayList.get(i);
                    i++;
                    if (!((n51) obj).a(v6aVar)) {
                    }
                }
                return true;
            }
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                l51 l51Var = (l51) obj2;
                String str2 = l51Var.a;
                String str3 = l51Var.c;
                if (str2.equals("id")) {
                    if (!str3.equals(v6aVar.c)) {
                    }
                } else if (str2.equals("class") && (arrayList2 = v6aVar.g) != null && arrayList2.contains(str3)) {
                }
            }
            arrayList = x51Var.d;
            if (arrayList != null) {
                return true;
            }
            size = arrayList.size();
            i = 0;
            while (i < size) {
                obj = arrayList.get(i);
                i++;
                if (!((n51) obj).a(v6aVar)) {
                }
            }
            return true;
        }
        return false;
    }

    public final void b(v51 v51Var, a aVar) throws CSSParseException {
        int iIntValue;
        char cCharAt;
        int iS0;
        String strU0 = aVar.u0();
        aVar.a0();
        if (strU0 == null) {
            throw new CSSParseException("Invalid '@' rule");
        }
        int i = 0;
        if (!this.c && strU0.equals("media")) {
            ArrayList arrayListC = c(aVar);
            if (!aVar.o('{')) {
                throw new CSSParseException("Invalid @media rule: missing rule set");
            }
            aVar.a0();
            int size = arrayListC.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    e(aVar);
                    break;
                }
                Object obj = arrayListC.get(i2);
                i2++;
                m51 m51Var = (m51) obj;
                if (m51Var == m51.a || m51Var == this.a) {
                    this.c = true;
                    v51Var.b(e(aVar));
                    this.c = false;
                    break;
                }
            }
            if (!aVar.s() && !aVar.o('}')) {
                throw new CSSParseException("Invalid @media rule: expected '}' at end of rule set");
            }
        } else if (this.c || !strU0.equals("import")) {
            Log.w("CSSParser", "Ignoring @" + strU0 + " rule");
            while (!aVar.s() && ((iIntValue = aVar.F().intValue()) != 59 || i != 0)) {
                if (iIntValue != 123) {
                    if (iIntValue == 125 && i > 0 && (i = i - 1) == 0) {
                        break;
                    }
                } else {
                    i++;
                }
            }
        } else {
            String strT0 = null;
            if (!aVar.s()) {
                int i3 = aVar.b;
                if (aVar.p("url(")) {
                    aVar.a0();
                    String strT1 = aVar.t0();
                    if (strT1 == null) {
                        String str = (String) aVar.d;
                        StringBuilder sb = new StringBuilder();
                        while (!aVar.s() && (cCharAt = str.charAt(aVar.b)) != '\'' && cCharAt != '\"' && cCharAt != '(' && cCharAt != ')' && !w0.C(cCharAt) && !Character.isISOControl((int) cCharAt)) {
                            aVar.b++;
                            if (cCharAt == '\\') {
                                if (!aVar.s()) {
                                    int i4 = aVar.b;
                                    aVar.b = i4 + 1;
                                    cCharAt = str.charAt(i4);
                                    if (cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\f') {
                                        int iS1 = a.s0(cCharAt);
                                        if (iS1 != -1) {
                                            for (int i5 = 1; i5 <= 5 && !aVar.s() && (iS0 = a.s0(str.charAt(aVar.b))) != -1; i5++) {
                                                aVar.b++;
                                                iS1 = (iS1 * 16) + iS0;
                                            }
                                            sb.append((char) iS1);
                                        }
                                    }
                                }
                            }
                            sb.append(cCharAt);
                        }
                        strT1 = sb.length() == 0 ? null : sb.toString();
                    }
                    if (strT1 == null) {
                        aVar.b = i3;
                    } else {
                        aVar.a0();
                        if (aVar.s() || aVar.p(")")) {
                            strT0 = strT1;
                        } else {
                            aVar.b = i3;
                        }
                    }
                }
            }
            if (strT0 == null) {
                strT0 = aVar.t0();
            }
            if (strT0 == null) {
                throw new CSSParseException("Invalid @import rule: expected string or url()");
            }
            aVar.a0();
            c(aVar);
            if (!aVar.s() && !aVar.o(';')) {
                throw new CSSParseException("Invalid @media rule: expected '}' at end of rule set");
            }
        }
        aVar.a0();
    }

    public final boolean d(v51 v51Var, a aVar) throws CSSParseException {
        ArrayList arrayListV0 = aVar.v0();
        int i = 0;
        if (arrayListV0 == null || arrayListV0.isEmpty()) {
            return false;
        }
        if (!aVar.o('{')) {
            throw new CSSParseException("Malformed rule block: expected '{'");
        }
        aVar.a0();
        p6a p6aVar = new p6a();
        do {
            String strU0 = aVar.u0();
            aVar.a0();
            if (!aVar.o(':')) {
                throw new CSSParseException("Expected ':'");
            }
            aVar.a0();
            String str = (String) aVar.d;
            String strSubstring = null;
            if (!aVar.s()) {
                int i2 = aVar.b;
                int iCharAt = str.charAt(i2);
                int i3 = i2;
                while (iCharAt != -1 && iCharAt != 59 && iCharAt != 125 && iCharAt != 33 && iCharAt != 10 && iCharAt != 13) {
                    if (!w0.C(iCharAt)) {
                        i3 = aVar.b + 1;
                    }
                    iCharAt = aVar.h();
                }
                if (aVar.b > i2) {
                    strSubstring = str.substring(i2, i3);
                } else {
                    aVar.b = i2;
                }
            }
            if (strSubstring == null) {
                throw new CSSParseException("Expected property value");
            }
            aVar.a0();
            if (aVar.o('!')) {
                aVar.a0();
                if (!aVar.p("important")) {
                    throw new CSSParseException("Malformed rule set: found unexpected '!'");
                }
                aVar.a0();
            }
            aVar.o(';');
            ae0.G(p6aVar, strU0, strSubstring);
            aVar.a0();
            if (aVar.s()) {
                break;
            }
        } while (!aVar.o('}'));
        aVar.a0();
        int size = arrayListV0.size();
        while (i < size) {
            Object obj = arrayListV0.get(i);
            i++;
            u51 u51Var = new u51();
            u51Var.a = (w51) obj;
            u51Var.b = p6aVar;
            u51Var.c = this.b;
            v51Var.a(u51Var);
        }
        return true;
    }

    public final v51 e(a aVar) {
        v51 v51Var = new v51(0);
        while (!aVar.s()) {
            try {
                if (!aVar.p("<!--") && !aVar.p("-->")) {
                    if (!aVar.o('@')) {
                        if (!d(v51Var, aVar)) {
                            break;
                        }
                    } else {
                        b(v51Var, aVar);
                    }
                }
            } catch (CSSParseException e) {
                Log.e("CSSParser", "CSS parser terminated early due to error: " + e.getMessage());
                return v51Var;
            }
        }
        return v51Var;
    }
}
