package com.caverock.androidsvg;

import defpackage.hc7;
import defpackage.in0;
import defpackage.n51;
import defpackage.o51;
import defpackage.p51;
import defpackage.q51;
import defpackage.r51;
import defpackage.s51;
import defpackage.t51;
import defpackage.w0;
import defpackage.w51;
import defpackage.x51;
import defpackage.za6;
import io.jsonwebtoken.JwtParser;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends w0 {
    public a(String str) {
        super(str.replaceAll("(?s)/\\*.*?\\*/", ""));
    }

    public static int s0(int i) {
        if (i >= 48 && i <= 57) {
            return i - 48;
        }
        if (i >= 65 && i <= 70) {
            return i - 55;
        }
        if (i < 97 || i > 102) {
            return -1;
        }
        return i - 87;
    }

    public final String t0() {
        int iS0;
        if (s()) {
            return null;
        }
        char cCharAt = ((String) this.d).charAt(this.b);
        if (cCharAt != '\'' && cCharAt != '\"') {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        this.b++;
        int iIntValue = F().intValue();
        while (iIntValue != -1 && iIntValue != cCharAt) {
            if (iIntValue == 92) {
                iIntValue = F().intValue();
                if (iIntValue != -1) {
                    if (iIntValue == 10 || iIntValue == 13 || iIntValue == 12) {
                        iIntValue = F().intValue();
                    } else {
                        int iS1 = s0(iIntValue);
                        if (iS1 != -1) {
                            for (int i = 1; i <= 5 && (iS0 = s0((iIntValue = F().intValue()))) != -1; i++) {
                                iS1 = (iS1 * 16) + iS0;
                            }
                            sb.append((char) iS1);
                        }
                    }
                }
            }
            sb.append((char) iIntValue);
            iIntValue = F().intValue();
        }
        return sb.toString();
    }

    public final String u0() {
        int i;
        String str = (String) this.d;
        boolean zS = s();
        int i2 = this.b;
        if (zS) {
            i = i2;
        } else {
            int iCharAt = str.charAt(i2);
            if (iCharAt == 45) {
                iCharAt = h();
            }
            if ((iCharAt < 65 || iCharAt > 90) && ((iCharAt < 97 || iCharAt > 122) && iCharAt != 95)) {
                i = i2;
            } else {
                int iH = h();
                while (true) {
                    if ((iH < 65 || iH > 90) && ((iH < 97 || iH > 122) && !((iH >= 48 && iH <= 57) || iH == 45 || iH == 95))) {
                        break;
                    }
                    iH = h();
                }
                i = this.b;
            }
            this.b = i2;
        }
        if (i == i2) {
            return null;
        }
        String strSubstring = str.substring(i2, i);
        this.b = i;
        return strSubstring;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:187:0x031e  */
    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    /* JADX WARN: Code duplicated, block: B:249:0x042d  */
    /* JADX WARN: Code duplicated, block: B:255:0x0449  */
    /* JADX WARN: Code duplicated, block: B:257:0x044d  */
    /* JADX WARN: Code duplicated, block: B:261:0x0461  */
    /* JADX WARN: Code duplicated, block: B:265:0x0470  */
    /* JADX WARN: Code duplicated, block: B:281:0x046a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x045d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r10v34, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v41 */
    /* JADX WARN: Type inference failed for: r10v42 */
    /* JADX WARN: Type inference failed for: r11v10, types: [x51] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [x51] */
    /* JADX WARN: Type inference failed for: r11v13, types: [x51] */
    /* JADX WARN: Type inference failed for: r11v14, types: [x51] */
    /* JADX WARN: Type inference failed for: r11v15, types: [x51] */
    /* JADX WARN: Type inference failed for: r11v16, types: [x51] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9, types: [x51] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v27, types: [in0] */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v54 */
    public final ArrayList v0() throws CSSParseException {
        ArrayList arrayList;
        int i;
        ?? x51Var;
        int i2;
        ArrayList arrayList2;
        int i3;
        String strI;
        int i4;
        Object p51Var;
        int i5;
        int i6;
        za6 za6VarB;
        in0 in0Var;
        ?? r2;
        Object o51Var;
        ArrayList arrayListV0;
        ArrayList arrayList3;
        String str = null;
        if (s()) {
            return null;
        }
        int i7 = 1;
        ArrayList arrayList4 = new ArrayList(1);
        w51 w51Var = new w51();
        while (!s() && !s()) {
            int i8 = this.b;
            ArrayList arrayList5 = w51Var.a;
            int i9 = 2;
            if (arrayList5 == null || arrayList5.isEmpty()) {
                i = 0;
            } else if (o('>')) {
                a0();
                i = 2;
            } else if (o('+')) {
                a0();
                i = 3;
            } else {
                i = 0;
            }
            if (o('*')) {
                x51Var = new x51(i, str);
            } else {
                String strU0 = u0();
                if (strU0 != null) {
                    x51 x51Var2 = new x51(i, strU0);
                    w51Var.b += i7;
                    x51Var = x51Var2;
                } else {
                    x51Var = str;
                }
            }
            while (!s()) {
                if (o(JwtParser.SEPARATOR_CHAR)) {
                    if (x51Var == 0) {
                        x51Var = new x51(i, str);
                    }
                    String strU1 = u0();
                    if (strU1 == null) {
                        throw new CSSParseException("Invalid \".class\" simpleSelectors");
                    }
                    x51Var.a(i9, "class", strU1);
                    w51Var.a();
                } else if (o('#')) {
                    if (x51Var == 0) {
                        x51Var = new x51(i, str);
                    }
                    String strU2 = u0();
                    if (strU2 == null) {
                        throw new CSSParseException("Invalid \"#id\" simpleSelectors");
                    }
                    x51Var.a(i9, "id", strU2);
                    w51Var.b += 1000000;
                } else if (o('[')) {
                    if (x51Var == 0) {
                        x51Var = new x51(i, str);
                    }
                    a0();
                    String strU3 = u0();
                    if (strU3 == null) {
                        throw new CSSParseException("Invalid attribute simpleSelectors");
                    }
                    a0();
                    if (o('=')) {
                        i3 = i9;
                    } else if (p("~=")) {
                        i3 = 3;
                    } else {
                        i3 = p("|=") ? 4 : 0;
                    }
                    if (i3 != 0) {
                        a0();
                        if (s()) {
                            strI = str;
                        } else {
                            strI = I();
                            if (strI == null) {
                                strI = u0();
                            }
                        }
                        if (strI == null) {
                            throw new CSSParseException("Invalid attribute simpleSelectors");
                        }
                        a0();
                    } else {
                        strI = str;
                    }
                    if (!o(']')) {
                        throw new CSSParseException("Invalid attribute simpleSelectors");
                    }
                    if (i3 == 0) {
                        i3 = i7;
                    }
                    x51Var.a(i3, strU3, strI);
                    w51Var.a();
                } else {
                    x51Var = x51Var;
                    if (o(':')) {
                        if (x51Var == 0) {
                            x51Var = new x51(i, str);
                        }
                        String strU4 = u0();
                        if (strU4 == null) {
                            throw new CSSParseException("Invalid pseudo class");
                        }
                        q51 q51Var = (q51) q51.e.get(strU4);
                        if (q51Var == null) {
                            q51Var = q51.d;
                        }
                        switch (q51Var.ordinal()) {
                            case 0:
                                i4 = i7;
                                i5 = 2;
                                p51Var = new p51(2);
                                w51Var.a();
                                arrayList3 = x51Var.d;
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    x51Var.d = arrayList3;
                                }
                                arrayList3.add(p51Var);
                                i9 = i5;
                                i7 = i4;
                                str = null;
                                break;
                            case 1:
                                i4 = 1;
                                p51Var = new p51(1);
                                w51Var.a();
                                i5 = 2;
                                arrayList3 = x51Var.d;
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    x51Var.d = arrayList3;
                                }
                                arrayList3.add(p51Var);
                                i9 = i5;
                                i7 = i4;
                                str = null;
                                break;
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                                String str2 = str;
                                boolean z = q51Var == q51.a || q51Var == q51.b;
                                boolean z2 = q51Var == q51.b || q51Var == q51.c;
                                int i10 = this.c;
                                String str3 = (String) this.d;
                                if (s()) {
                                    r2 = str2;
                                } else {
                                    int i11 = this.b;
                                    if (o('(')) {
                                        a0();
                                        if (p("odd")) {
                                            in0Var = new in0(2, 1);
                                        } else if (p("even")) {
                                            in0Var = new in0(2, 0);
                                        } else {
                                            int i12 = (!o('+') && o('-')) ? -1 : 1;
                                            za6 za6VarB2 = za6.b(this.b, i10, str3);
                                            if (za6VarB2 != null) {
                                                this.b = za6VarB2.a;
                                            }
                                            if (o('n') || o('N')) {
                                                if (za6VarB2 == null) {
                                                    za6VarB2 = new za6(1L, this.b);
                                                }
                                                a0();
                                                boolean zO = o('+');
                                                i6 = (zO || !(zO = o('-'))) ? 1 : -1;
                                                if (zO) {
                                                    a0();
                                                    za6VarB = za6.b(this.b, i10, str3);
                                                    if (za6VarB != null) {
                                                        this.b = za6VarB.a;
                                                    } else {
                                                        this.b = i11;
                                                        w51Var = w51Var;
                                                    }
                                                    r2 = 0;
                                                } else {
                                                    za6VarB = null;
                                                }
                                            } else {
                                                w51Var = w51Var;
                                                za6VarB = za6VarB2;
                                                i6 = i12;
                                                za6VarB2 = null;
                                                i12 = 1;
                                            }
                                            new in0(za6VarB2 == null ? 0 : ((int) za6VarB2.b) * i12, za6VarB == null ? 0 : ((int) za6VarB.b) * i6);
                                            in0Var = r4;
                                        }
                                        a0();
                                        r2 = in0Var;
                                        if (!o(')')) {
                                            this.b = i11;
                                            r2 = 0;
                                        }
                                    } else {
                                        r2 = str2;
                                    }
                                }
                                if (r2 == 0) {
                                    throw new CSSParseException("Invalid or missing parameter section for pseudo class: ".concat(strU4));
                                }
                                o51Var = new o51(r2.a, r2.b, x51Var.b, z, z2);
                                w51Var.a();
                                p51Var = o51Var;
                                i5 = 2;
                                i4 = 1;
                                arrayList3 = x51Var.d;
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    x51Var.d = arrayList3;
                                }
                                arrayList3.add(p51Var);
                                i9 = i5;
                                i7 = i4;
                                str = null;
                                break;
                                break;
                            case 6:
                                Object o51Var2 = new o51(0, 1, null, true, false);
                                w51Var.a();
                                p51Var = o51Var2;
                                i5 = 2;
                                i4 = 1;
                                arrayList3 = x51Var.d;
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    x51Var.d = arrayList3;
                                }
                                arrayList3.add(p51Var);
                                i9 = i5;
                                i7 = i4;
                                str = null;
                                break;
                            case 7:
                                Object o51Var3 = new o51(0, 1, null, false, false);
                                w51Var.a();
                                p51Var = o51Var3;
                                i5 = 2;
                                i4 = 1;
                                arrayList3 = x51Var.d;
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    x51Var.d = arrayList3;
                                }
                                arrayList3.add(p51Var);
                                i9 = i5;
                                i7 = i4;
                                str = null;
                                break;
                            case 8:
                                Object o51Var4 = new o51(0, 1, x51Var.b, true, true);
                                w51Var.a();
                                p51Var = o51Var4;
                                i5 = 2;
                                i4 = 1;
                                arrayList3 = x51Var.d;
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    x51Var.d = arrayList3;
                                }
                                arrayList3.add(p51Var);
                                i9 = i5;
                                i7 = i4;
                                str = null;
                                break;
                            case 9:
                                o51Var = new o51(0, 1, x51Var.b, false, true);
                                w51Var.a();
                                p51Var = o51Var;
                                i5 = 2;
                                i4 = 1;
                                arrayList3 = x51Var.d;
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    x51Var.d = arrayList3;
                                }
                                arrayList3.add(p51Var);
                                i9 = i5;
                                i7 = i4;
                                str = null;
                                break;
                            case 10:
                                p51Var = new t51(false, null);
                                w51Var.a();
                                i5 = 2;
                                i4 = 1;
                                arrayList3 = x51Var.d;
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    x51Var.d = arrayList3;
                                }
                                arrayList3.add(p51Var);
                                i9 = i5;
                                i7 = i4;
                                str = null;
                                break;
                            case 11:
                                p51Var = new t51(true, x51Var.b);
                                w51Var.a();
                                i5 = 2;
                                i4 = 1;
                                arrayList3 = x51Var.d;
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    x51Var.d = arrayList3;
                                }
                                arrayList3.add(p51Var);
                                i9 = i5;
                                i7 = i4;
                                str = null;
                                break;
                            case 12:
                                p51Var = new p51(0);
                                w51Var.a();
                                i5 = 2;
                                i4 = 1;
                                arrayList3 = x51Var.d;
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    x51Var.d = arrayList3;
                                }
                                arrayList3.add(p51Var);
                                i9 = i5;
                                i7 = i4;
                                str = null;
                                break;
                            case 13:
                                if (s()) {
                                    arrayListV0 = str;
                                } else {
                                    int i13 = this.b;
                                    if (o('(')) {
                                        a0();
                                        arrayListV0 = v0();
                                        if (arrayListV0 != null && o(')')) {
                                            int size = arrayListV0.size();
                                            int i14 = 0;
                                            while (i14 < size) {
                                                Object obj = arrayListV0.get(i14);
                                                i14++;
                                                ArrayList arrayList6 = ((w51) obj).a;
                                                if (arrayList6 != null) {
                                                    int size2 = arrayList6.size();
                                                    int i15 = 0;
                                                    while (true) {
                                                        if (i15 < size2) {
                                                            Object obj2 = arrayList6.get(i15);
                                                            int i16 = i15 + 1;
                                                            ArrayList arrayList7 = ((x51) obj2).d;
                                                            if (arrayList7 == null) {
                                                                continue;
                                                            } else {
                                                                int size3 = arrayList7.size();
                                                                int i17 = 0;
                                                                while (true) {
                                                                    if (i17 < size3) {
                                                                        Object obj3 = arrayList7.get(i17);
                                                                        int i18 = i17 + 1;
                                                                        if (((n51) obj3) instanceof r51) {
                                                                            arrayListV0 = null;
                                                                        } else {
                                                                            i17 = i18;
                                                                        }
                                                                    } else {
                                                                        i15 = i16;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            this.b = i13;
                                            arrayListV0 = str;
                                        }
                                    } else {
                                        arrayListV0 = str;
                                    }
                                }
                                if (arrayListV0 == null) {
                                    throw new CSSParseException("Invalid or missing parameter section for pseudo class: ".concat(strU4));
                                }
                                r51 r51Var = new r51();
                                r51Var.a = arrayListV0;
                                int size4 = arrayListV0.size();
                                int i19 = Integer.MIN_VALUE;
                                int i20 = 0;
                                while (i20 < size4) {
                                    Object obj4 = arrayListV0.get(i20);
                                    i20++;
                                    int i21 = ((w51) obj4).b;
                                    if (i21 > i19) {
                                        i19 = i21;
                                    }
                                }
                                w51Var.b = i19;
                                p51Var = r51Var;
                                i5 = 2;
                                i4 = 1;
                                arrayList3 = x51Var.d;
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    x51Var.d = arrayList3;
                                }
                                arrayList3.add(p51Var);
                                i9 = i5;
                                i7 = i4;
                                str = null;
                                break;
                                break;
                            case 14:
                                if (!s()) {
                                    int i22 = this.b;
                                    if (o('(')) {
                                        a0();
                                        ?? arrayList8 = str;
                                        while (true) {
                                            String strU5 = u0();
                                            arrayList8 = arrayList8;
                                            if (strU5 == null) {
                                                this.b = i22;
                                            } else {
                                                if (arrayList8 == 0) {
                                                    arrayList8 = new ArrayList();
                                                }
                                                arrayList8.add(strU5);
                                                a0();
                                                if (!Z()) {
                                                    if (!o(')')) {
                                                        this.b = i22;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                p51Var = new s51(strU4);
                                w51Var.a();
                                i4 = i7;
                                i5 = i9;
                                arrayList3 = x51Var.d;
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    x51Var.d = arrayList3;
                                }
                                arrayList3.add(p51Var);
                                i9 = i5;
                                i7 = i4;
                                str = null;
                                break;
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                                p51Var = new s51(strU4);
                                w51Var.a();
                                i4 = i7;
                                i5 = i9;
                                arrayList3 = x51Var.d;
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    x51Var.d = arrayList3;
                                }
                                arrayList3.add(p51Var);
                                i9 = i5;
                                i7 = i4;
                                str = null;
                                break;
                            default:
                                throw new CSSParseException("Unsupported pseudo class: ".concat(strU4));
                        }
                    } else {
                        i2 = i7;
                        if (x51Var != 0) {
                            this.b = i8;
                            arrayList = w51Var.a;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                arrayList4.add(w51Var);
                            }
                            return arrayList4;
                        }
                        arrayList2 = w51Var.a;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            w51Var.a = arrayList2;
                        }
                        arrayList2.add(x51Var);
                        if (!Z()) {
                            arrayList4.add(w51Var);
                            w51Var = new w51();
                        }
                        i7 = i2;
                        str = null;
                    }
                }
            }
            i2 = i7;
            if (x51Var != 0) {
                this.b = i8;
                arrayList = w51Var.a;
                if (arrayList != null) {
                    arrayList4.add(w51Var);
                }
                return arrayList4;
            }
            arrayList2 = w51Var.a;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                w51Var.a = arrayList2;
            }
            arrayList2.add(x51Var);
            if (!Z()) {
                arrayList4.add(w51Var);
                w51Var = new w51();
            }
            i7 = i2;
            str = null;
        }
        arrayList = w51Var.a;
        if (arrayList != null) {
            arrayList4.add(w51Var);
        }
        return arrayList4;
    }
}
