package defpackage;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g7f {
    public static final fi7 a = fi7.f;

    public static final void a(jyb jybVar, wg wgVar, Composer composer, int i) {
        jyb jybVar2;
        ArrayList arrayList;
        int i2;
        wg wgVar2 = wgVar;
        es0 es0Var = mm5.y1;
        ArrayList arrayList2 = jybVar.c;
        wgVar2.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-2033825162);
        int i3 = (i & 6) == 0 ? i | ((i & 8) == 0 ? qc5Var.g(jybVar) : qc5Var.i(jybVar) ? 4 : 2) : i;
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? qc5Var.g(wgVar2) : qc5Var.i(wgVar2) ? 32 : 16;
        }
        int i4 = i3;
        if (qc5Var.V(i4 & 1, (i4 & 19) != 18)) {
            e3b e3bVarA = new qn5(26.0d, 26.0d, 26.0d, 26.0d).a();
            r08 r08Var = r08.b;
            Modifier modifierD = m8b.d(r08Var, 1.0f);
            z30 z30Var = new z30(14.0f, true, new oq3(14));
            ds0 ds0Var = mm5.A1;
            iw2 iw2VarA = hw2.a(z30Var, ds0Var, qc5Var, 6);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierD);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            nr nrVar = l43.f;
            bjf.j(nrVar, qc5Var, iw2VarA);
            nr nrVar2 = l43.e;
            bjf.j(nrVar2, qc5Var, gx8VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            nr nrVar3 = l43.g;
            bjf.j(nrVar3, qc5Var, numValueOf);
            e43 e43Var = l43.h;
            bjf.i(qc5Var, e43Var);
            nr nrVar4 = l43.d;
            bjf.j(nrVar4, qc5Var, modifierF);
            ArrayList arrayList3 = arrayList2;
            yv0.b(jybVar.a, jybVar.b, null, wgVar, null, qc5Var, 4480 | ((i4 << 6) & 7168));
            wg wgVar3 = wgVar;
            Modifier modifierB = dmd.b(m8b.d(r08Var, 1.0f), yv0.u(wgVar3, "surfaceCard"), e3bVarA);
            y68 y68Var = azc.a;
            Modifier modifierI = xbf.i(pxe.c(modifierB, 1.0f, azc.b(tcf.d(4293848814L), tcf.d(4282072905L)), e3bVarA), 18.0f, 7.0f);
            iw2 iw2VarA2 = hw2.a(kjd.c, ds0Var, qc5Var, 0);
            int iHashCode2 = Long.hashCode(qc5Var.T);
            gx8 gx8VarM2 = qc5Var.m();
            Modifier modifierF2 = gjf.f(qc5Var, modifierI);
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(nrVar, qc5Var, iw2VarA2);
            bjf.j(nrVar2, qc5Var, gx8VarM2);
            ih1.o(iHashCode2, qc5Var, nrVar3, qc5Var, e43Var);
            bjf.j(nrVar4, qc5Var, modifierF2);
            Modifier modifierJ = xbf.j(m8b.d(r08Var, 1.0f), 0.0f, 11.0f, 1);
            int i5 = 14;
            es0 es0Var2 = es0Var;
            z1a z1aVarA = y1a.a(new z30(8.0f, true, new oq3(14)), es0Var2, qc5Var, 54);
            int iHashCode3 = Long.hashCode(qc5Var.T);
            gx8 gx8VarM3 = qc5Var.m();
            Modifier modifierF3 = gjf.f(qc5Var, modifierJ);
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(nrVar, qc5Var, z1aVarA);
            bjf.j(nrVar2, qc5Var, gx8VarM3);
            ih1.o(iHashCode3, qc5Var, nrVar3, qc5Var, e43Var);
            bjf.j(nrVar4, qc5Var, modifierF3);
            qc5Var.e0(1712722908);
            int size = arrayList3.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size) {
                ArrayList arrayList4 = arrayList3;
                Object obj = arrayList4.get(i7);
                int i8 = i7 + 1;
                int i9 = i6 + 1;
                if (i6 < 0) {
                    kv2.s();
                    throw null;
                }
                String str = (String) obj;
                bx6 bx6Var = new bx6(1.0f, true);
                js7 js7VarC = my0.c(i6 == 0 ? mm5.d : mm5.f, false);
                int iHashCode4 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM4 = qc5Var.m();
                Modifier modifierF4 = gjf.f(qc5Var, bx6Var);
                m43.r.getClass();
                f63 f63Var2 = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var2);
                } else {
                    qc5Var.r0();
                }
                bjf.j(l43.f, qc5Var, js7VarC);
                bjf.j(l43.e, qc5Var, gx8VarM4);
                bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode4));
                bjf.i(qc5Var, l43.h);
                bjf.j(l43.d, qc5Var, modifierF4);
                qc5 qc5Var2 = qc5Var;
                qc5Var = qc5Var2;
                yv0.h(str, yv0.H(wgVar3, "typeLabelSmall", yv0.y(), 0.0d, qc5Var2, ((i4 >> 3) & 14) | 56, 12), null, qc5Var, 0);
                qc5Var.q(true);
                wgVar3 = wgVar;
                i7 = i8;
                i6 = i9;
                es0Var2 = es0Var2;
                size = size;
                arrayList3 = arrayList4;
            }
            es0 es0Var3 = es0Var2;
            ArrayList arrayList5 = arrayList3;
            qc5Var.q(false);
            qc5Var.q(true);
            qc5Var.e0(843352107);
            jybVar2 = jybVar;
            for (List list : jybVar2.d) {
                Modifier modifierF5 = m8b.f(m8b.d(r08Var, 1.0f), 1.0f);
                y68 y68Var2 = azc.a;
                my0.a(dmd.b(modifierF5, azc.b(qv2.c(0.06f, qv2.b), qv2.c(0.09f, qv2.e)), cjf.a), qc5Var, 0);
                boolean z = true;
                Modifier modifierJ2 = xbf.j(m8b.d(r08Var, 1.0f), 0.0f, 11.0f, 1);
                char c = 0;
                char c2 = '6';
                z1a z1aVarA2 = y1a.a(new z30(8.0f, true, new oq3(i5)), es0Var3, qc5Var, 54);
                int iHashCode5 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM5 = qc5Var.m();
                Modifier modifierF6 = gjf.f(qc5Var, modifierJ2);
                m43.r.getClass();
                f63 f63Var3 = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var3);
                } else {
                    qc5Var.r0();
                }
                bjf.j(l43.f, qc5Var, z1aVarA2);
                bjf.j(l43.e, qc5Var, gx8VarM5);
                bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode5));
                bjf.i(qc5Var, l43.h);
                bjf.j(l43.d, qc5Var, modifierF6);
                qc5Var.e0(1222862544);
                Iterator it = kv2.j(arrayList5).iterator();
                while (((ra6) it).d) {
                    int iNextInt = ((xp1) it).nextInt();
                    String str2 = (String) jv2.Q(iNextInt, list);
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str3 = str2;
                    double d = iNextInt == 0 ? 500.0d : 400.0d;
                    long jZ = iNextInt == 0 ? yv0.z() : yv0.B();
                    if (iNextInt == 0) {
                        ArrayList arrayList6 = arrayList5;
                        i2 = 5;
                        arrayList = arrayList6;
                    } else {
                        arrayList = arrayList5;
                        i2 = 6;
                    }
                    char c3 = c;
                    es0 es0Var4 = es0Var3;
                    qc5 qc5Var3 = qc5Var;
                    boolean z2 = z;
                    qc5Var = qc5Var3;
                    yue.b(str3, new bx6(1.0f, z2), yv0.G(wgVar, 13.0d, d, jZ, 1.5d, i2, qc5Var3, 24632 | ((i4 >> 3) & 14), 0), null, 0, false, 0, 0, null, qc5Var, 0, 1016);
                    z = z2;
                    arrayList5 = arrayList;
                    list = list;
                    r08Var = r08Var;
                    c = c3;
                    c2 = c2;
                    es0Var3 = es0Var4;
                }
                qc5Var.q(false);
                qc5Var.q(z);
                es0Var3 = es0Var3;
                i5 = 14;
            }
            wgVar2 = wgVar;
            hh3.x(qc5Var, false, true, true);
        } else {
            jybVar2 = jybVar;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new sd9(jybVar2, wgVar2, i, 10);
        }
    }

    public static String b(String str) {
        Integer numValueOf;
        int i;
        str.getClass();
        kp9 kp9Var = v52.d;
        if (sob.z(str, "<bubble>", false) || sob.z(str, "</bubble>", false)) {
            ArrayList arrayList = new ArrayList();
            ld5 ld5Var = new ld5(kp9.b(v52.d, str));
            int i2 = 0;
            while (ld5Var.hasNext()) {
                wq7 wq7Var = (wq7) ld5Var.next();
                String string = sob.k0(str.substring(i2, wq7Var.b().a)).toString();
                if (string.length() > 0) {
                    arrayList.add(string);
                }
                i2 = wq7Var.b().b + 1;
            }
            String string2 = sob.k0(str.substring(i2)).toString();
            if (string2.length() > 0) {
                arrayList.add(string2);
            }
            str = jv2.V(arrayList, "\n\n", null, null, null, 62);
        }
        if (sob.A(str, '<') || sob.A(str, '[')) {
            y52 y52Var = new y52(0);
            ArrayList arrayList2 = new ArrayList();
            for (String string3 : sob.Y(str, new String[]{"\n"}, 6)) {
                boolean zIsEmpty = y52Var.a.isEmpty();
                string3.getClass();
                boolean z = y52Var.b(string3) != null;
                if (zIsEmpty && !z) {
                    aw1 aw1Var = new aw1(28);
                    if (sob.A(string3, '`')) {
                        char[] charArray = string3.toCharArray();
                        charArray.getClass();
                        StringBuilder sb = new StringBuilder();
                        StringBuilder sb2 = new StringBuilder();
                        int iIntValue = 0;
                        while (iIntValue < charArray.length) {
                            char c = charArray[iIntValue];
                            if (c == '\\' && (i = iIntValue + 1) < charArray.length) {
                                sb2.append(c);
                                sb2.append(charArray[i]);
                                iIntValue += 2;
                            } else if (c != '`') {
                                sb2.append(c);
                                iIntValue++;
                            } else {
                                int i3 = iIntValue;
                                while (i3 < charArray.length && charArray[i3] == '`') {
                                    i3++;
                                }
                                int i4 = i3 - iIntValue;
                                int i5 = i3;
                                while (true) {
                                    if (i5 >= charArray.length) {
                                        numValueOf = null;
                                        break;
                                    }
                                    if (charArray[i5] != '`') {
                                        i5++;
                                    } else {
                                        int i6 = i5;
                                        while (i6 < charArray.length && charArray[i6] == '`') {
                                            i6++;
                                        }
                                        if (i6 - i5 == i4) {
                                            numValueOf = Integer.valueOf(i6);
                                            break;
                                        }
                                        i5 = i6;
                                    }
                                }
                                if (numValueOf == null) {
                                    sb2.append(charArray, iIntValue, i4);
                                    iIntValue = i3;
                                } else {
                                    sb.append((String) aw1Var.invoke(sb2.toString()));
                                    sb.append(charArray, iIntValue, numValueOf.intValue() - iIntValue);
                                    sb2.setLength(0);
                                    iIntValue = numValueOf.intValue();
                                }
                            }
                        }
                        sb.append((String) aw1Var.invoke(sb2.toString()));
                        string3 = sb.toString();
                    } else {
                        string3 = (String) aw1Var.invoke(string3);
                    }
                }
                arrayList2.add(string3);
            }
            str = jv2.V(arrayList2, "\n", null, null, null, 62);
        }
        return sob.k0(str).toString();
    }

    public static String c(String str) {
        str.getClass();
        List listY = sob.Y(str, new String[]{"\n"}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listY) {
            String strL0 = sob.l0((String) obj, ' ');
            if (!zob.t(strL0, "[file attached: ", false) || !zob.k(strL0, "]", false)) {
                arrayList.add(obj);
            }
        }
        return sob.k0(jv2.V(arrayList, "\n", null, null, null, 62)).toString();
    }

    public static t13 d(String str, String str2) {
        yi0 yi0Var = new yi0(str, str2);
        s13 s13VarB = t13.b(yi0.class);
        s13VarB.e = 1;
        s13VarB.f = new r13(yi0Var, 1);
        return s13VarB.b();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004a A[RETURN] */
    public static boolean e(w02 w02Var) {
        int iOrdinal = w02Var.b.ordinal();
        if (iOrdinal == 0) {
            if (w02Var.c.length() <= 0 && w02Var.k.isEmpty() && w02Var.l.isEmpty() && w02Var.m.isEmpty()) {
                return false;
            }
            return true;
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2 && iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                x21.d();
                return false;
            }
        } else if (u02.a(w02Var).isEmpty()) {
            return false;
        }
        return true;
    }

    public static w02 f(i92 i92Var, List list, np2 np2Var, g92 g92Var, Set set) {
        String str;
        String str2;
        List list2;
        set.getClass();
        w02 w02VarH = h(i92Var.e, set);
        if (w02VarH == null) {
            return null;
        }
        w02 w02VarA = w02.a(w02VarH, null, null, null, null, null, null, null, list, null, null, null, null, null, i92Var.b, i92Var.c, i92Var.d, -134217729, 199);
        if (w02VarA.b != v02.AGENT_REQUEST) {
            return w02VarA;
        }
        if (g92Var != null) {
            str = g92Var.b;
        } else {
            str = np2Var != null ? np2Var.c : "pending";
        }
        String str3 = str;
        if (g92Var != null && (str = g92Var.c) != null) {
            str2 = str;
        } else if (np2Var != null) {
            String str4 = np2Var.d;
            str2 = str4;
        } else {
            str2 = null;
        }
        if (g92Var == null || (list2 = g92Var.d) == null) {
            list2 = np2Var != null ? np2Var.f : null;
            if (list2 == null) {
                list2 = bn4.a;
            }
        }
        return w02.a(w02VarA, null, null, null, null, null, null, null, null, null, str3, str2, list2, np2Var != null ? np2Var.e : null, null, null, null, Integer.MAX_VALUE, 248);
    }

    /* JADX WARN: Failed to calculate best type for var: r1v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v8 ??, new type: java.util.Map
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v8 ??, new type: java.util.Map
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r25v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r25v0 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r25v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r25v0 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r25v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r25v1 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r25v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r25v1 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r25v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r25v2 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r25v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r25v2 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r26v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r26v0 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r26v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r26v0 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r26v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r26v1 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r26v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r26v1 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r26v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r26v2 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r26v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r26v2 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r27v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v0 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r27v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v0 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r27v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v1 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r27v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v1 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r27v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v2 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r27v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v2 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v15 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v15 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r34v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r34v0 ??, new type: java.util.Map
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r34v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r34v0 ??, new type: java.util.Map
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r34v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r34v1 ??, new type: java.util.Map
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r34v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r34v1 ??, new type: java.util.Map
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r34v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r34v2 ??, new type: java.util.Map
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r34v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r34v2 ??, new type: java.util.Map
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r36v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r36v0 ??, new type: zn2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r36v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r36v0 ??, new type: zn2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r36v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r36v1 ??, new type: zn2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r36v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r36v1 ??, new type: zn2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r36v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r36v2 ??, new type: zn2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r36v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r36v2 ??, new type: zn2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v4 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v4 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v5 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v5 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v2 ??, new type: zn2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v2 ??, new type: zn2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: TypeSearchVarInfo not found in map for var: r9v0 ??
    	at jadx.core.dex.visitors.typeinference.TypeSearchState.getVarInfo(TypeSearchState.java:34)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.lambda$resolveIndependentVariables$1(TypeSearch.java:173)
    	at java.base/java.util.stream.MatchOps$1MatchSink.accept(MatchOps.java:90)
    	at java.base/java.util.ArrayList$ArrayListSpliterator.tryAdvance(ArrayList.java:1602)
    	at java.base/java.util.stream.ReferencePipeline$7$1.accept(ReferencePipeline.java:280)
    	at java.base/java.util.ArrayList$ArrayListSpliterator.tryAdvance(ArrayList.java:1602)
    	at java.base/java.util.stream.ReferencePipeline.forEachWithCancel(ReferencePipeline.java:129)
    	at java.base/java.util.stream.AbstractPipeline.copyIntoWithCancel(AbstractPipeline.java:527)
    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:513)
    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:499)
    	at java.base/java.util.stream.MatchOps$MatchOp.evaluateSequential(MatchOps.java:230)
    	at java.base/java.util.stream.MatchOps$MatchOp.evaluateSequential(MatchOps.java:196)
    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
    	at java.base/java.util.stream.ReferencePipeline.allMatch(ReferencePipeline.java:637)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.resolveIndependentVariables(TypeSearch.java:173)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:63)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r34v0 */
    /* JADX WARN: Type inference failed for: r34v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r34v2 */
    /* JADX WARN: Type inference failed for: r36v0 */
    /* JADX WARN: Type inference failed for: r36v1, types: [zn2] */
    /* JADX WARN: Type inference failed for: r36v2 */
    public static w02 g(yo2 yo2Var) {
        Object next;
        String strC;
        Map map;
        Map map2;
        Map map3;
        Map map4;
        Map map5;
        String str = yo2Var.o;
        zz1 zz1Var = yo2Var.I;
        List list = yo2Var.j;
        String str2 = yo2Var.c;
        String str3 = yo2Var.f;
        String str4 = yo2Var.a;
        v02.b.getClass();
        str4.getClass();
        Iterator it = v02.X.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((v02) next).a.equals(str4));
        v02 v02Var = (v02) next;
        if (v02Var != null) {
            int iOrdinal = v02Var.ordinal();
            List list2 = bn4.a;
            if (iOrdinal == 0 || iOrdinal == 1) {
                oq2 oq2Var = yo2Var.F;
                v02 v02Var2 = v02.ASSISTANT;
                if (v02Var == v02Var2 && oq2Var != null) {
                    if (lq2.n.contains(oq2Var.a)) {
                        String str5 = yo2Var.b;
                        double d = yo2Var.d;
                        String str6 = oq2Var.a;
                        String str7 = oq2Var.e;
                        String str8 = str7 == null ? "" : str7;
                        Integer num = oq2Var.d;
                        int iIntValue = num != null ? num.intValue() : 0;
                        String str9 = oq2Var.g;
                        return new w02(str5, v02.SYSTEM, "", d, 0, null, null, new lq2(str6, null, null, null, null, null, str8, iIntValue, str9 == null ? "" : str9, null, null, 1596), yo2Var.e, "chat", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -912, 255);
                    }
                }
                if (str2 == null) {
                    str2 = "";
                }
                boolean z = rg6.d(str3, "chat") || list != null;
                boolean z2 = v02Var == v02Var2;
                if (!z2) {
                    strC = c(str2);
                } else if (z) {
                    strC = b(str2);
                } else {
                    kp9 kp9Var = v52.d;
                    String strB = v7f.b(str2);
                    strC = !sob.z(strB, "  ", false) ? sob.k0(strB).toString() : sob.k0(v52.g.f(strB, " ")).toString();
                }
                Map map6 = yo2Var.u;
                cn4 cn4Var = cn4.a;
                if (map6 == null) {
                    map6 = cn4Var;
                }
                List<String> list3 = yo2Var.g;
                if (list3 == null) {
                    list3 = list2;
                }
                ArrayList arrayList = new ArrayList(kv2.d(list3, 10));
                for (String str10 : list3) {
                    Set set = uc2.o;
                    arrayList.add(t8f.h(str10, (m32) map6.get(str10)));
                }
                Map map7 = yo2Var.v;
                if (map7 == null) {
                    map7 = cn4Var;
                }
                Map map8 = yo2Var.w;
                if (map8 == null) {
                    map8 = cn4Var;
                }
                List list4 = yo2Var.h;
                if (list4 == null) {
                    list4 = list2;
                }
                String str11 = strC;
                String str12 = str3;
                ArrayList arrayList2 = new ArrayList(kv2.d(list4, 10));
                Iterator it2 = list4.iterator();
                while (it2.hasNext()) {
                    String str13 = (String) it2.next();
                    Set set2 = uc2.o;
                    arrayList2.add(t8f.g(str13, (r12) map7.get(str13), (rq2) map8.get(str13)));
                    it2 = it2;
                    map6 = map6;
                }
                Map map9 = map6;
                List list5 = yo2Var.i;
                List list6 = list5 == null ? list2 : list5;
                if (str11.length() == 0 && arrayList.isEmpty() && arrayList2.isEmpty() && list6.isEmpty() && yo2Var.k == null) {
                    return 0;
                }
                String str14 = yo2Var.b;
                double d2 = yo2Var.d;
                Boolean bool = yo2Var.x;
                vf2 vf2Var = yo2Var.y;
                Integer num2 = yo2Var.e;
                if (str12 == null) {
                    str12 = "voice";
                }
                ?? K = (!z2 || list == null) ? r9 : k(str2, list);
                ?? B = zz1Var != null ? b(zz1Var.a) : r9;
                ?? K2 = zz1Var != null ? k(zz1Var.a, zz1Var.b) : r9;
                Map map10 = (!z2 || (map5 = yo2Var.p) == null) ? cn4Var : map5;
                if (z2) {
                    Map map11 = yo2Var.q;
                    if (map11 == null) {
                        map11 = cn4Var;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(kq7.d(map11.size()));
                    Iterator it3 = map11.entrySet().iterator();
                    while (it3.hasNext()) {
                        Map.Entry entry = (Map.Entry) it3.next();
                        Object key = entry.getKey();
                        Set set3 = uc2.o;
                        linkedHashMap.put(key, t8f.g((String) entry.getValue(), (r12) map7.get(entry.getValue()), (rq2) map8.get(entry.getValue())));
                        it3 = it3;
                        num2 = num2;
                    }
                    map = linkedHashMap;
                } else {
                    map = cn4Var;
                }
                return new w02(str14, v02Var, str11, d2, 0, bool, vf2Var, null, num2, str12, arrayList, arrayList2, list6, K, B, K2, map10, map, (!z2 || (map4 = yo2Var.r) == null) ? cn4Var : map4, (!z2 || (map3 = yo2Var.s) == null) ? cn4Var : map3, (!z2 || (map2 = yo2Var.t) == null) ? cn4Var : map2, z2 ? map9 : cn4Var, z2 ? yo2Var.G : r9, yo2Var.k, v02Var == v02.USER ? yo2Var.E : r9, null, null, -33554288, 255);
            }
            if (iOrdinal == 2) {
                String str15 = yo2Var.b;
                double d3 = yo2Var.d;
                Integer num3 = yo2Var.l;
                return new w02(str15, v02Var, "", d3, num3 != null ? num3.intValue() : 0, null, null, null, yo2Var.e, "voice", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -800, 255);
            }
            if (iOrdinal == 3) {
                bh bhVar = yo2Var.m;
                if (bhVar != null) {
                    String str16 = yo2Var.b;
                    double d4 = yo2Var.d;
                    Integer num4 = yo2Var.e;
                    List list7 = bhVar.j;
                    if (list7 != null) {
                        list2 = list7;
                    }
                    ArrayList arrayList3 = new ArrayList(kv2.d(list2, 10));
                    Iterator it4 = list2.iterator();
                    while (it4.hasNext()) {
                        arrayList3.add(new uc2((String) it4.next(), null, null, null, false, null, null, null, null, null, false, null, false, null, 16382));
                    }
                    return new w02(str16, v02Var, "", d4, 0, null, null, null, num4, "chat", arrayList3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, bhVar, null, -1073743632, 255);
                }
            } else if (iOrdinal == 4) {
                String str17 = yo2Var.n;
                if (str17 != null && str != null) {
                    return new w02(yo2Var.b, v02Var, "", yo2Var.d, 0, null, null, null, yo2Var.e, str3 == null ? "voice" : str3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new hqb(str17, str), -784, 191);
                }
            } else {
                if (iOrdinal != 5) {
                    x21.d();
                    return null;
                }
                Set set4 = lq2.l;
                jp6 jp6VarD = naf.d(yo2Var);
                String str18 = yo2Var.z;
                if (jp6VarD != null || (jv2.I(lq2.l, str18) && (yo2Var.A != null || jv2.I(lq2.m, str18)))) {
                    String str19 = yo2Var.b;
                    double d5 = yo2Var.d;
                    String str20 = str18 == null ? "" : str18;
                    vf2 vf2Var2 = yo2Var.A;
                    vf2 vf2Var3 = yo2Var.B;
                    String str21 = str == null ? "" : str;
                    List list8 = yo2Var.C;
                    List list9 = list8 == null ? list2 : list8;
                    String str22 = yo2Var.D;
                    return new w02(str19, v02Var, "", d5, 0, null, null, new lq2(str20, vf2Var2, vf2Var3, str21, list9, str22 == null ? "" : str22, null, 0, null, jp6VarD, (jp6VarD == null || str2 == null) ? "" : str2, 448), yo2Var.e, "chat", null, null, null, null, null, null, null, null, null, null, null, null, null, yo2Var.k, null, null, null, -8389520, 255);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x01c2  */
    public static w02 h(yo2 yo2Var, Set set) {
        Set set2;
        set.getClass();
        w02 w02VarG = g(yo2Var);
        if (w02VarG == null) {
            return null;
        }
        List list = w02VarG.m;
        List list2 = w02VarG.l;
        List list3 = w02VarG.k;
        if (set.isEmpty()) {
            return w02VarG;
        }
        mh2 mh2Var = w02VarG.x;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list3) {
            if (!set.contains(((uc2) obj).a)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (!set.contains(((uc2) obj2).a)) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            if (!set.contains(((gc2) obj3).a)) {
                arrayList3.add(obj3);
            }
        }
        v02 v02Var = w02VarG.b;
        String str = w02VarG.c;
        if (v02Var == v02.ASSISTANT && sob.z(str, "](", false)) {
            HashSet hashSet = new HashSet(w02VarG.q.values());
            Iterator it = w02VarG.r.values().iterator();
            while (it.hasNext()) {
                hashSet.add(((uc2) it.next()).a);
            }
            Iterator it2 = w02VarG.s.values().iterator();
            while (it2.hasNext()) {
                hashSet.add(((gc2) it2.next()).a);
            }
            if (sob.z(str, "attachments/", false)) {
                for (qu1 qu1Var : u02.b(w02VarG)) {
                    Iterator it3 = qu1Var.b.iterator();
                    while (it3.hasNext()) {
                        hashSet.add(((uc2) it3.next()).a);
                    }
                    Iterator it4 = qu1Var.c.iterator();
                    while (it4.hasNext()) {
                        hashSet.add(((uc2) it4.next()).a);
                    }
                }
            }
            hashSet.retainAll(set);
            set2 = hashSet;
        } else {
            set2 = fn4.a;
        }
        Set set3 = set2;
        if (mh2Var != null && rg6.d(mh2Var.h, "photo") && jv2.I(set, mh2Var.i)) {
            mh2Var = new mh2(mh2Var.a, mh2Var.b, mh2Var.c, mh2Var.d, mh2Var.e, mh2Var.f, mh2Var.g, null, null);
        }
        w02 w02VarA = w02.a(w02VarG, null, arrayList, arrayList2, arrayList3, null, mh2Var, null, null, set3, null, null, null, null, null, null, null, -545266689, 255);
        if (w02VarA.D.isEmpty()) {
            if (w02VarA.m.size() + w02VarA.l.size() + w02VarA.k.size() < list.size() + list2.size() + list3.size()) {
                if (!e(w02VarA) && e(w02VarG)) {
                    return w02.a(w02VarA, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268435457, 255);
                }
            }
        } else if (!e(w02VarA)) {
            return w02.a(w02VarA, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -268435457, 255);
        }
        return w02VarA;
    }

    public static t13 i(String str, ms4 ms4Var) {
        s13 s13VarB = t13.b(yi0.class);
        s13VarB.e = 1;
        s13VarB.a(u24.a(Context.class));
        s13VarB.f = new q00(9, str, ms4Var);
        return s13VarB.b();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0057  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x00fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00fe  */
    public static boolean j(String str) {
        boolean z;
        str.getClass();
        List<String> listY = sob.Y(str, new String[]{"/"}, 6);
        int size = listY.size();
        if (3 <= size && size < 5) {
            if (listY.isEmpty()) {
                if (listY.size() == 4) {
                    z = true;
                } else {
                    z = false;
                }
                if (!rg6.d(listY.get(0), "attachments") && (!z || rg6.d(listY.get(1), ".received"))) {
                    List<String> listY2 = sob.Y((CharSequence) listY.get(listY.size() - 2), new String[]{"-"}, 6);
                    ArrayList arrayList = new ArrayList(kv2.d(listY2, 10));
                    Iterator it = listY2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(((String) it.next()).length()));
                    }
                    if (arrayList.equals(kv2.n(4, 2, 2))) {
                        if (!listY2.isEmpty()) {
                            for (String str2 : listY2) {
                                for (int i = 0; i < str2.length(); i++) {
                                    char cCharAt = str2.charAt(i);
                                    if ('0' <= cCharAt && cCharAt < ':') {
                                    }
                                }
                            }
                            if (!zob.t((String) jv2.W(listY), ".", false)) {
                                return true;
                            }
                        } else if (!zob.t((String) jv2.W(listY), ".", false)) {
                            return true;
                        }
                    }
                } else if (!z && rg6.d(listY.get(0), "sheets")) {
                    return zob.k((String) listY.get(2), ".md", false);
                }
            } else {
                for (String str3 : listY) {
                    if (str3.length() != 0 && !str3.equals(".") && !str3.equals("..")) {
                    }
                }
                if (listY.size() == 4) {
                    z = true;
                } else {
                    z = false;
                }
                if (!rg6.d(listY.get(0), "attachments")) {
                    if (!z) {
                        return zob.k((String) listY.get(2), ".md", false);
                    }
                } else if (!z) {
                    return zob.k((String) listY.get(2), ".md", false);
                }
            }
        }
        return false;
    }

    public static ArrayList k(String str, List list) {
        List listM;
        str.getClass();
        list.getClass();
        int length = str.length();
        if (list.isEmpty()) {
            listM = kv2.m(0);
        } else {
            ArrayList arrayList = new ArrayList(kv2.d(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(Math.max(0, Math.min(((Number) it.next()).intValue(), length))));
            }
            listM = arrayList;
        }
        ArrayList arrayList2 = new ArrayList(listM);
        int size = arrayList2.size();
        for (int i = 1; i < size; i++) {
            int i2 = i - 1;
            if (((Number) arrayList2.get(i)).intValue() < ((Number) arrayList2.get(i2)).intValue()) {
                arrayList2.set(i, arrayList2.get(i2));
            }
        }
        sa6 sa6VarJ = kv2.j(arrayList2);
        ArrayList arrayList3 = new ArrayList(kv2.d(sa6VarJ, 10));
        Iterator it2 = sa6VarJ.iterator();
        while (((ra6) it2).d) {
            int iNextInt = ((xp1) it2).nextInt();
            int iIntValue = ((Number) arrayList2.get(iNextInt)).intValue();
            int i3 = iNextInt + 1;
            int iIntValue2 = i3 < arrayList2.size() ? ((Number) arrayList2.get(i3)).intValue() : length;
            arrayList3.add(iIntValue < iIntValue2 ? b(str.substring(iIntValue, iIntValue2)) : "");
        }
        return arrayList3;
    }
}
