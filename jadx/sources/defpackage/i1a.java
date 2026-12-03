package defpackage;

import android.content.Context;
import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.g;
import androidx.compose.runtime.j;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i1a {
    public static final Set a = x40.O(new String[]{"authenticator", "recoveryCodes"});
    public static final clb b = anf.a(new h73(false, null, 131071));
    public static final Set c = x40.O(new String[]{"addFriend", "friendRequests", "findFromContacts", zda.b.a(), "friends", "contacts"});
    public static final Set d = x40.O(new String[]{"chat", "character"});
    public static final Set e = x40.O(new String[]{"attachments", "issue_attachments"});
    public static final Set f = q2b.k("secure");
    public static final Set g = q2b.k("social");
    public static final Set h = q2b.k("storekit");
    public static final Set i = q2b.k("permission");
    public static final Set j = q2b.k("session");
    public static final Set k = q2b.k("caption");
    public static final Set l = q2b.k("live_video");
    public static final Set m = x40.O(new String[]{"session", "top_screen"});
    public static final Set n = q2b.k("shell");
    public static final Set o = q2b.k("top_screen");
    public static final jc9 p = new jc9(4);
    public static final Set q = q2b.k("device");
    public static final Set r = q2b.k("guide_dismissed");
    public static final Set s = q2b.k("widget");

    public static final f05 A(cy2 cy2Var, String str) {
        w28 w28Var;
        r28 r28Var = (r28) cy2Var.c.a.get(str);
        if (r28Var == null || (w28Var = (w28) r28Var.b.get("main")) == null) {
            uk3 uk3Var = t18.a;
            return t18.e();
        }
        uk3 uk3Var2 = t18.a;
        return t18.b(w28Var, null, 3);
    }

    public static final Object B(Object obj, boolean z, Composer composer, int i2) {
        qc5 qc5Var = (qc5) composer;
        Object objS = qc5Var.S();
        j48 j48Var = s43.a;
        Object obj2 = objS;
        if (objS == j48Var) {
            rv9 rv9Var = new rv9();
            rv9Var.a = obj;
            qc5Var.o0(rv9Var);
            obj2 = rv9Var;
        }
        rv9 rv9Var2 = (rv9) obj2;
        boolean zH = (((i2 & 14) ^ 6) > 4 && qc5Var.i(obj)) | qc5Var.h(z) | qc5Var.i(rv9Var2);
        Object objS2 = qc5Var.S();
        if (zH || objS2 == j48Var) {
            objS2 = new uz0(z, obj, rv9Var2, 5);
            qc5Var.o0(objS2);
        }
        xze.j((ma5) objS2, qc5Var);
        return z ? obj : rv9Var2.a;
    }

    public static final String C(p73 p73Var, String str) {
        if (str.equals("character_avatar")) {
            yq1 yq1Var = p73Var.e().k;
            if (yq1Var == null) {
                oq3.j("Required value was null.");
                return null;
            }
            String str2 = yq1Var.p;
            if (str2.length() > 0) {
                return str2;
            }
        } else if (str.equals("profile_avatar")) {
            mc9 mc9Var = p73Var.e().j;
            if (mc9Var == null) {
                oq3.j("Required value was null.");
                return null;
            }
            String str3 = mc9Var.g;
            if (str3 != null && str3.length() > 0) {
                return str3;
            }
        } else {
            List list = er9.n;
            if (ju7.e(str)) {
                return str;
            }
        }
        return null;
    }

    public static final long D(cy2 cy2Var, String str, long j2) {
        du9 du9Var;
        c9c c9cVar;
        w03 w03VarD = cy2Var.d(str);
        if (w03VarD == null || (du9Var = w03VarD.d.d) == null || (c9cVar = du9Var.q) == null) {
            return j2;
        }
        y68 y68Var = azc.a;
        return lf5.a(c9cVar, azc.b(qv2.b, qv2.e));
    }

    public static final tc6 E(v1b v1bVar, w10 w10Var, Context context) {
        Map map;
        v1bVar.getClass();
        w10Var.getClass();
        ohc ohcVarM = w10Var.m();
        tc6 tc6Var = v1bVar.g;
        Object obj = tc6Var.c;
        jf3 jf3Var = null;
        qc6 qc6Var = obj instanceof qc6 ? (qc6) obj : null;
        vl1 vl1Var = new vl1(v1bVar, ohcVarM, context, w10Var, qc6Var, 16);
        int i2 = 17;
        fc4 fc4Var = new fc4(i2, v1bVar, qc6Var, w10Var);
        Function1 function1 = qc6Var != null ? qc6Var.c : null;
        iq8 iq8Var = new iq8(19, w10Var, qc6Var);
        if (qc6Var == null || (map = qc6Var.e) == null) {
            map = cn4.a;
        }
        return tc6Var.b(new qc6(vl1Var, fc4Var, function1, iq8Var, map, qc6Var != null ? qc6Var.f : null, new xy(w10Var, 18), new yy(w10Var, i2), new c10(w10Var, jf3Var, 6), null, 512));
    }

    public static final void a(i00 i00Var, Function1 function1, Composer composer, int i2) {
        qc5 qc5Var;
        z23 z23VarK;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(-145622581);
        int i3 = 2;
        int i4 = (qc5Var2.i(i00Var) ? 4 : 2) | i2 | (qc5Var2.i(function1) ? 32 : 16);
        byte b2 = 0;
        int i5 = 1;
        if (qc5Var2.V(i4 & 1, (i4 & 19) != 18)) {
            s7b s7bVar = i00Var.c;
            boolean z = (i4 & 112) == 32;
            Object objS = qc5Var2.S();
            if (z || objS == s43.a) {
                objS = new au8(3, function1);
                qc5Var2.o0(objS);
            }
            ma5 ma5Var = (ma5) objS;
            z23 z23VarK2 = xse.k(-1921578365, new zz9(i5, s7bVar, function1), qc5Var2);
            z23 z23VarK3 = null;
            if (s7bVar == null) {
                qc5Var2.e0(-324689091);
                qc5Var2.q(false);
                z23VarK = null;
            } else {
                qc5Var2.e0(-324689090);
                z23VarK = xse.k(833001264, new wr1(i3, function1), qc5Var2);
                qc5Var2.q(false);
            }
            z23 z23VarK4 = xse.k(857009663, new cs5(i00Var, 12), qc5Var2);
            String str = i00Var.b;
            if (str == null) {
                qc5Var2.e0(-324501262);
            } else {
                qc5Var2.e0(-324501261);
                z23VarK3 = xse.k(-22991735, new h31(str, i5, b2), qc5Var2);
            }
            qc5Var2.q(false);
            qc5Var = qc5Var2;
            ou6.a(ma5Var, z23VarK2, null, z23VarK, z23VarK4, z23VarK3, null, 0L, 0L, 0L, 0L, null, qc5Var, 196656, 16276);
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new zz9(i00Var, function1, i2, 2);
        }
    }

    public static final void b(w10 w10Var, Composer composer, int i2) {
        sm9 sm9VarU;
        xy xyVar;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1728857089);
        int i3 = (qc5Var.i(w10Var) ? 4 : 2) | i2;
        if (qc5Var.V(i3 & 1, (i3 & 3) != 2)) {
            i00 i00Var = (i00) jv2.P((List) m0f.b(w10Var.g1, qc5Var, 0).getValue());
            if (i00Var == null) {
                sm9VarU = qc5Var.u();
                if (sm9VarU == null) {
                    return;
                } else {
                    xyVar = new xy(w10Var, i2, 15);
                }
            } else {
                int i4 = 16;
                if (hrf.a(i00Var, qc5Var, 0)) {
                    boolean zI = qc5Var.i(i00Var) | ((i3 & 14) == 4 || qc5Var.i(w10Var));
                    Object objS = qc5Var.S();
                    if (zI || objS == s43.a) {
                        objS = new iq8(i4, w10Var, i00Var);
                        qc5Var.o0(objS);
                    }
                    a(i00Var, (Function1) objS, qc5Var, 8);
                } else {
                    sm9VarU = qc5Var.u();
                    if (sm9VarU == null) {
                        return;
                    } else {
                        xyVar = new xy(w10Var, i2, i4);
                    }
                }
            }
            sm9VarU.d = xyVar;
        }
        qc5Var.Y();
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            xyVar = new xy(w10Var, i2, 17);
            sm9VarU.d = xyVar;
        }
    }

    public static final void c(w10 w10Var, Composer composer, int i2) {
        sm9 sm9VarU;
        xy xyVar;
        boolean z;
        long jA;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(313405883);
        int i3 = (qc5Var.i(w10Var) ? 32 : 16) | i2;
        boolean z2 = true;
        if (qc5Var.V(i3 & 1, (i3 & 19) != 18)) {
            lha lhaVar = w10Var.r0;
            r20 r20Var = w10Var.v;
            List list = ((kha) m0f.b(lhaVar.d, qc5Var, 0).getValue()).a;
            if (list != null && list.isEmpty()) {
                z = false;
                break;
            }
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                } else {
                    if (a.contains(((fha) it.next()).b.a())) {
                        z = true;
                        break;
                    }
                }
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            if ((i3 & 112) != 32 && !qc5Var.i(w10Var)) {
                z2 = false;
            }
            boolean zH = qc5Var.h(z) | z2;
            Object objS = qc5Var.S();
            if (zH || objS == s43.a) {
                objS = new ho0(w10Var, z, 13);
                qc5Var.o0(objS);
            }
            xze.b(r20Var, boolValueOf, (Function1) objS, qc5Var);
            if (((Boolean) m0f.b(r20Var.i, qc5Var, 0).getValue()).booleanValue()) {
                c9c c9cVar = (c9c) ((cy2) m0f.b(w10Var.o0.j, qc5Var, 0).getValue()).b.a.get("surfaceScreen");
                if (c9cVar != null) {
                    y68 y68Var = azc.a;
                    jA = lf5.a(c9cVar, azc.b(qv2.b, qv2.e));
                } else {
                    jA = qv2.e;
                }
                my0.a(dmd.b(umf.b(xy0.a.b(r08.b), 12.0f), jA, cjf.a), qc5Var, 0);
            } else {
                sm9VarU = qc5Var.u();
                if (sm9VarU == null) {
                    return;
                } else {
                    xyVar = new xy(w10Var, i2, 8);
                }
            }
            sm9VarU.d = xyVar;
        }
        qc5Var.Y();
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            xyVar = new xy(w10Var, i2, 9);
            sm9VarU.d = xyVar;
        }
    }

    public static final void d(w10 w10Var, cy2 cy2Var, Composer composer, int i2) {
        w10Var.getClass();
        cy2Var.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(218243443);
        int i3 = (qc5Var.i(w10Var) ? 4 : 2) | i2 | (qc5Var.i(cy2Var) ? 32 : 16);
        int i4 = 0;
        if (qc5Var.V(i3 & 1, (i3 & 19) != 18)) {
            String str = (String) m0f.b(w10Var.d0.i, qc5Var, 0).getValue();
            if (str == null) {
                qc5Var.e0(-889892551);
            } else {
                qc5Var.e0(-889892550);
                fg3.b(str, cy2Var.b, qc5Var, 0);
            }
            qc5Var.q(false);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new zz9(w10Var, cy2Var, i2, i4);
        }
    }

    public static final void e(lha lhaVar, kha khaVar, cy2 cy2Var, tc6 tc6Var, Map map, Composer composer, int i2) {
        uq7 uq7Var;
        Object objPrevious;
        Iterator it;
        String str;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(2103723525);
        int i3 = i2 | (qc5Var.i(lhaVar) ? 4 : 2) | (qc5Var.g(khaVar) ? 32 : 16) | (qc5Var.i(cy2Var) ? 256 : 128) | (qc5Var.i(tc6Var) ? 2048 : 1024) | (qc5Var.g(map) ? 16384 : 8192);
        if (qc5Var.V(i3 & 1, (i3 & 9363) != 9362)) {
            uq7 uq7VarH = jv2.H(khaVar.a);
            ArrayList arrayList = new ArrayList();
            Iterator it2 = uq7VarH.iterator();
            while (true) {
                ListIterator listIterator = (ListIterator) ((iw9) it2).b;
                if (!listIterator.hasPrevious()) {
                    break;
                }
                Object objPrevious2 = listIterator.previous();
                if (!((fha) objPrevious2).d) {
                    break;
                } else {
                    arrayList.add(objPrevious2);
                }
            }
            uq7 uq7Var2 = new uq7(arrayList);
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                objS = new yk1();
                qc5Var.o0(objS);
            }
            yk1 yk1Var = (yk1) objS;
            Object objS2 = qc5Var.S();
            if (objS2 == j48Var) {
                objS2 = j.c(0);
                qc5Var.o0(objS2);
            }
            q58 q58Var = (q58) objS2;
            boolean zG = qc5Var.g(uq7Var2) | qc5Var.e(((obb) q58Var).k());
            Object objS3 = qc5Var.S();
            if (zG || objS3 == j48Var) {
                LinkedHashSet linkedHashSet = yk1Var.b;
                ArrayList arrayList2 = yk1Var.a;
                lhaVar.getClass();
                int iD = kq7.d(kv2.d(uq7Var2, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iD >= 16 ? iD : 16);
                Iterator it3 = uq7Var2.iterator();
                while (true) {
                    ListIterator listIterator2 = (ListIterator) ((iw9) it3).b;
                    if (!listIterator2.hasPrevious()) {
                        break;
                    }
                    Object objPrevious3 = listIterator2.previous();
                    linkedHashMap.put(((fha) objPrevious3).a, objPrevious3);
                    uq7Var2 = uq7Var2;
                }
                uq7Var = uq7Var2;
                Iterator it4 = linkedHashSet.iterator();
                while (it4.hasNext()) {
                    String str2 = (String) it4.next();
                    str2.getClass();
                    if (linkedHashMap.containsKey(str2)) {
                        it4.remove();
                    }
                }
                ArrayList arrayList3 = new ArrayList(kv2.d(arrayList2, 10));
                int size = arrayList2.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList2.get(i4);
                    i4++;
                    arrayList3.add(((fha) obj).a);
                }
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList3.size();
                int i5 = 0;
                while (i5 < size2) {
                    int i6 = size2;
                    Object obj2 = arrayList3.get(i5);
                    i5++;
                    ArrayList arrayList5 = arrayList3;
                    String str3 = (String) obj2;
                    if (!linkedHashMap.containsKey(str3) && !linkedHashSet.contains(str3)) {
                        arrayList4.add(obj2);
                    }
                    size2 = i6;
                    arrayList3 = arrayList5;
                }
                ArrayList arrayList6 = new ArrayList();
                int size3 = arrayList4.size();
                int i7 = 0;
                while (i7 < size3) {
                    int i8 = size3;
                    Object obj3 = arrayList4.get(i7);
                    int i9 = i7 + 1;
                    String str4 = (String) obj3;
                    str4.getClass();
                    if (lhaVar.C.remove(str4)) {
                        arrayList6.add(obj3);
                    }
                    size3 = i8;
                    i7 = i9;
                }
                Set setA0 = jv2.A0(arrayList6);
                ListIterator listIterator3 = arrayList2.listIterator(arrayList2.size());
                do {
                    if (!listIterator3.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator3.previous();
                    str = ((fha) objPrevious).a;
                    if (arrayList4.contains(str) && !setA0.contains(str)) {
                        break;
                    }
                } while (!linkedHashSet.contains(str));
                fha fhaVar = (fha) objPrevious;
                String str5 = fhaVar != null ? fhaVar.a : null;
                ov2.C(arrayList2, new dz(6, arrayList4, yk1Var, str5));
                linkedHashSet.clear();
                if (str5 != null) {
                    linkedHashSet.add(str5);
                }
                int size4 = arrayList2.size();
                for (int i10 = 0; i10 < size4; i10++) {
                    fha fhaVar2 = (fha) linkedHashMap.get(((fha) arrayList2.get(i10)).a);
                    if (fhaVar2 != null) {
                        arrayList2.set(i10, fhaVar2);
                    }
                }
                if (linkedHashSet.isEmpty()) {
                    ArrayList arrayList7 = new ArrayList();
                    Iterator it5 = uq7Var.iterator();
                    while (true) {
                        ListIterator listIterator4 = (ListIterator) ((iw9) it5).b;
                        if (!listIterator4.hasPrevious()) {
                            break;
                        }
                        Object objPrevious4 = listIterator4.previous();
                        fha fhaVar3 = (fha) objPrevious4;
                        if (arrayList2.isEmpty()) {
                            it = it5;
                            arrayList7.add(objPrevious4);
                        } else {
                            int size5 = arrayList2.size();
                            int i11 = 0;
                            while (true) {
                                if (i11 < size5) {
                                    Object obj4 = arrayList2.get(i11);
                                    i11++;
                                    String str6 = ((fha) obj4).a;
                                    it = it5;
                                    if (!rg6.d(str6, fhaVar3.a)) {
                                        it5 = it;
                                    }
                                } else {
                                    it = it5;
                                    arrayList7.add(objPrevious4);
                                }
                            }
                        }
                        it5 = it;
                    }
                    ov2.A(arrayList2, arrayList7);
                }
                ArrayList arrayList8 = new ArrayList(kv2.d(arrayList2, 10));
                int size6 = arrayList2.size();
                int i12 = 0;
                while (i12 < size6) {
                    Object obj5 = arrayList2.get(i12);
                    i12++;
                    fha fhaVar4 = (fha) obj5;
                    arrayList8.add(new lr8(fhaVar4, Boolean.valueOf(!linkedHashSet.contains(fhaVar4.a))));
                }
                qc5Var.o0(arrayList8);
                objS3 = arrayList8;
            } else {
                uq7Var = uq7Var2;
            }
            List<lr8> list = (List) objS3;
            fha fhaVar5 = (fha) jv2.X(uq7Var);
            String str7 = fhaVar5 != null ? fhaVar5.a : null;
            for (lr8 lr8Var : list) {
                fha fhaVar6 = (fha) lr8Var.a;
                boolean zBooleanValue = ((Boolean) lr8Var.b).booleanValue();
                qc5Var.c0(-1251269315, fhaVar6.a);
                boolean zD = rg6.d(fhaVar6.a, str7);
                boolean zI = qc5Var.i(yk1Var) | qc5Var.i(fhaVar6);
                Object objS4 = qc5Var.S();
                if (zI || objS4 == j48Var) {
                    objS4 = new fc9(4, yk1Var, fhaVar6, q58Var);
                    qc5Var.o0(objS4);
                }
                z23 z23VarK = xse.k(-1752039620, new xz9(fhaVar6, tc6Var, map, 0), qc5Var);
                Set set = lha.E;
                fl1.b(fhaVar6, cy2Var, lhaVar, zBooleanValue, zD, (ma5) objS4, z23VarK, qc5Var, ((i3 >> 3) & 112) | 1573384 | ((i3 << 6) & 896));
                qc5Var.q(false);
                yk1Var = yk1Var;
                q58Var = q58Var;
            }
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new vl1(lhaVar, khaVar, cy2Var, tc6Var, map, i2, 15);
        }
    }

    public static final void f(String str, v1b v1bVar, tc6 tc6Var, Map map, Composer composer, int i2) {
        String str2;
        int i3;
        qc5 qc5Var;
        p73 p73Var;
        qc6 qc6VarA;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(285181010);
        if ((i2 & 6) == 0) {
            str2 = str;
            i3 = (qc5Var2.g(str2) ? 4 : 2) | i2;
        } else {
            str2 = str;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? qc5Var2.g(v1bVar) : qc5Var2.i(v1bVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= qc5Var2.i(tc6Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? qc5Var2.g(map) : qc5Var2.i(map) ? 2048 : 1024;
        }
        int i4 = i3;
        int i5 = 1;
        if (qc5Var2.V(i4 & 1, (i4 & 1171) != 1170)) {
            p73 p73Var2 = v1bVar.d;
            w10 w10Var = v1bVar.a;
            String str3 = (String) m0f.b(w10Var.v0.g, qc5Var2, 0).getValue();
            jn2 jn2VarI = str3 != null ? w10Var.S0.i(str3) : null;
            Object[] objArr = {str3};
            boolean zG = qc5Var2.g(str3) | qc5Var2.i(p73Var2);
            Object objS = qc5Var2.S();
            j48 j48Var = s43.a;
            if (zG || objS == j48Var) {
                objS = new gu1(str3, p73Var2, i5);
                qc5Var2.o0(objS);
            }
            jn2 jn2Var = jn2VarI;
            v3f.a(objArr, true, (ma5) objS, qc5Var2, 48, 0);
            uda udaVar = uda.GroupBase;
            cn4 cn4Var = cn4.a;
            if (str3 == null || jn2Var == null) {
                qc5Var2.e0(383608317);
                tc6Var.getClass();
                pf6.d(str, cn4Var, tc6.a(tc6Var, null, null, udaVar, 223), map, false, false, false, null, null, null, qc5Var2, (i4 & 14) | 48 | (i4 & 7168), 1008);
                qc5Var = qc5Var2;
                qc5Var.q(false);
            } else {
                qc5Var2.e0(382726181);
                qc5Var2.c0(-818937683, str3);
                Object obj = tc6Var.c;
                qc6 qc6Var = obj instanceof qc6 ? (qc6) obj : null;
                if (qc6Var == null) {
                    qc6Var = new qc6(null, null, null, null, null, null, null, null, null, null, 1023);
                }
                boolean zG2 = qc5Var2.g(tc6Var) | qc5Var2.g(jn2Var);
                Object objS2 = qc5Var2.S();
                if (zG2 || objS2 == j48Var) {
                    p73Var2.getClass();
                    qc6 qc6Var2 = jn2Var.h;
                    if (qc6Var2 != null) {
                        qc6VarA = qc6Var2;
                        p73Var = p73Var2;
                    } else {
                        p73Var = p73Var2;
                        qc6VarA = qc6Var.a(r93.j(p73Var, jn2Var, true), "chat_room");
                        jn2Var.h = qc6VarA;
                    }
                    tc6 tc6VarA = tc6.a(tc6Var.b(qc6VarA), null, null, udaVar, 223);
                    qc5Var2.o0(tc6VarA);
                    objS2 = tc6VarA;
                } else {
                    p73Var = p73Var2;
                }
                tc6 tc6Var2 = (tc6) objS2;
                boolean zG3 = ((i4 & 7168) == 2048 || ((i4 & 4096) != 0 && qc5Var2.g(map))) | qc5Var2.g(jn2Var);
                Object objS3 = qc5Var2.S();
                if (zG3 || objS3 == j48Var) {
                    objS3 = r93.h(p73Var, map, jn2Var);
                    qc5Var2.o0(objS3);
                }
                Map map2 = (Map) objS3;
                boolean zI = qc5Var2.i(jn2Var) | ((i4 & 112) == 32 || ((i4 & 64) != 0 && qc5Var2.i(v1bVar)));
                Object objS4 = qc5Var2.S();
                if (zI || objS4 == j48Var) {
                    objS4 = new nu1(jn2Var, v1bVar, null, 1);
                    qc5Var2.o0(objS4);
                }
                xze.f((bb5) objS4, qc5Var2, jn2Var);
                pf6.d(str2, cn4Var, tc6Var2, map2, false, false, false, null, null, null, qc5Var2, (i4 & 14) | 48, 1008);
                qc5Var = qc5Var2;
                qc5Var.q(false);
                qc5Var.q(false);
            }
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new hu1(str, v1bVar, tc6Var, map, i2, 1);
        }
    }

    public static final void g(v1b v1bVar, final w10 w10Var, final cy2 cy2Var, Composer composer, int i2) {
        qc5 qc5Var;
        Object ac0Var;
        z68 z68Var;
        int i3;
        LinkedHashMap linkedHashMap;
        j48 j48Var;
        z68 z68Var2;
        w10 w10Var2;
        z68 z68Var3;
        Object[] objArr;
        lha lhaVar;
        Object iw8Var;
        v1b v1bVar2;
        final int i4;
        final lha lhaVar2;
        j27 j27Var;
        int i5;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(856219249);
        int i6 = i2 | (qc5Var2.i(v1bVar) ? 4 : 2) | (qc5Var2.i(w10Var) ? 32 : 16) | (qc5Var2.i(cy2Var) ? 256 : 128) | (qc5Var2.i(uve.a) ? 2048 : 1024);
        if (qc5Var2.V(i6 & 1, (i6 & 1171) != 1170)) {
            lha lhaVar3 = w10Var.r0;
            final y68 y68VarB = e50.b(lhaVar3.d, qc5Var2);
            ohc ohcVarM = w10Var.m();
            Context applicationContext = ((Context) qc5Var2.k(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
            int i7 = i6 & 14;
            boolean zG = qc5Var2.g(ohcVarM) | (i7 == 4 || qc5Var2.g(v1bVar));
            Object objS = qc5Var2.S();
            j48 j48Var2 = s43.a;
            if (zG || objS == j48Var2) {
                applicationContext.getClass();
                objS = E(v1bVar, w10Var, applicationContext);
                qc5Var2.o0(objS);
            }
            final tc6 tc6Var = (tc6) objS;
            LinkedHashMap linkedHashMap2 = v1bVar.h;
            p73 p73Var = v1bVar.d;
            boolean z = i7 == 4 || qc5Var2.g(v1bVar);
            Object objS2 = qc5Var2.S();
            if (z || objS2 == j48Var2) {
                objS2 = anf.a(0L);
                qc5Var2.o0(objS2);
            }
            z68 z68Var4 = (z68) objS2;
            boolean z2 = i7 == 4 || qc5Var2.g(v1bVar);
            Object objS3 = qc5Var2.S();
            if (z2 || objS3 == j48Var2) {
                objS3 = anf.a(ehb.b);
                qc5Var2.o0(objS3);
            }
            z68 z68Var5 = (z68) objS3;
            int i8 = i6 & 112;
            boolean zI = (i7 == 4 || qc5Var2.i(v1bVar)) | qc5Var2.i(z68Var4) | (i8 == 32 || qc5Var2.i(w10Var)) | qc5Var2.i(z68Var5) | qc5Var2.i(lhaVar3);
            Object objS4 = qc5Var2.S();
            if (zI || objS4 == j48Var2) {
                z68Var = z68Var5;
                i3 = i8;
                linkedHashMap = linkedHashMap2;
                j48Var = j48Var2;
                ac0Var = new ac0(v1bVar, z68Var4, w10Var, z68Var, lhaVar3, (jf3) null, 2);
                z68Var2 = z68Var4;
                w10Var2 = w10Var;
                qc5Var2.o0(ac0Var);
            } else {
                j48Var = j48Var2;
                z68Var2 = z68Var4;
                w10Var2 = w10Var;
                z68Var = z68Var5;
                i3 = i8;
                ac0Var = objS4;
                linkedHashMap = linkedHashMap2;
            }
            xze.f((bb5) ac0Var, qc5Var2, r1);
            boolean zI2 = (i3 == 32 || qc5Var2.i(w10Var2)) | qc5Var2.i(linkedHashMap) | qc5Var2.i(z68Var);
            Object objS5 = qc5Var2.S();
            if (zI2 || objS5 == j48Var) {
                objS5 = new fc4(16, w10Var2, linkedHashMap, z68Var);
                qc5Var2.o0(objS5);
            }
            xze.c(r1, (Function1) objS5, qc5Var2);
            y68 y68VarB2 = m0f.b((am9) w10Var2.t0.f, qc5Var2, 0);
            boolean z3 = (i7 == 4 || qc5Var2.g(v1bVar)) | (i3 == 32 || qc5Var2.g(w10Var2));
            Object objS6 = qc5Var2.S();
            if (z3 || objS6 == j48Var) {
                z68 z68Var6 = z68Var;
                objS6 = new rda(w10Var2.o0, w10Var2.q0, p73Var.A.b, new xy(w10Var2, 11), new iz1(y68VarB2, 11), z68Var2, z68Var6, w10Var2.a1.b, new fm6(1, w10Var2.r0, lha.class, "consumeItemFocus", "consumeItemFocus(Lcom/pickle/client/render/tree/ItemFocusRequest;)V", 0, 5), on7.n.a());
                z68Var3 = z68Var6;
                qc5Var2.o0(objS6);
            } else {
                z68Var3 = z68Var;
            }
            rda rdaVar = (rda) objS6;
            ol5 ol5VarH = fld.h(qc5Var2);
            v45 v45Var = (v45) qc5Var2.k(h63.i);
            mgb mgbVar = (mgb) qc5Var2.k(h63.q);
            Object[] objArr2 = {lhaVar3, v45Var, mgbVar, ol5VarH};
            boolean zI3 = qc5Var2.i(lhaVar3) | qc5Var2.i(v45Var) | qc5Var2.g(mgbVar) | qc5Var2.i(ol5VarH) | (i3 == 32 || qc5Var2.i(w10Var2));
            Object objS7 = qc5Var2.S();
            if (zI3 || objS7 == j48Var) {
                objArr = objArr2;
                w10 w10Var3 = w10Var2;
                objS7 = new ec(lhaVar3, v45Var, mgbVar, ol5VarH, w10Var3, 10);
                lhaVar = lhaVar3;
                w10Var2 = w10Var3;
                qc5Var2.o0(objS7);
            } else {
                objArr = objArr2;
                lhaVar = lhaVar3;
            }
            xze.d(objArr, (Function1) objS7, qc5Var2);
            boolean z4 = i3 == 32 || qc5Var2.i(w10Var2);
            Object objS8 = qc5Var2.S();
            jf3 jf3Var = null;
            if (z4 || objS8 == j48Var) {
                objS8 = new cr9(w10Var2, jf3Var, 1);
                qc5Var2.o0(objS8);
            }
            LinkedHashMap linkedHashMap3 = w10.g2;
            xze.f((bb5) objS8, qc5Var2, w10Var2);
            boolean zI4 = qc5Var2.i(lhaVar) | (i3 == 32 || qc5Var2.i(w10Var2));
            Object objS9 = qc5Var2.S();
            if (zI4 || objS9 == j48Var) {
                objS9 = new ak9(lhaVar, w10Var2, jf3Var, 4);
                qc5Var2.o0(objS9);
            }
            Set set = lha.E;
            xze.f((bb5) objS9, qc5Var2, lhaVar);
            View view = (View) qc5Var2.k(AndroidCompositionLocals_androidKt.f);
            boolean zI5 = qc5Var2.i(view);
            Object objS10 = qc5Var2.S();
            if (zI5 || objS10 == j48Var) {
                objS10 = new cl1(view, 1);
                qc5Var2.o0(objS10);
            }
            xze.c(view, (Function1) objS10, qc5Var2);
            boolean zI6 = (i3 == 32 || qc5Var2.i(w10Var2)) | (i7 == 4 || qc5Var2.i(r1)) | qc5Var2.i(view);
            Object objS11 = qc5Var2.S();
            if (zI6 || objS11 == j48Var) {
                iw8Var = new iw8(w10Var2, r1, view, jf3Var, 10);
                v1bVar2 = r1;
                qc5Var2.o0(iw8Var);
            } else {
                iw8Var = objS11;
                v1bVar2 = r1;
            }
            xze.g(view, v1bVar2, (bb5) iw8Var, qc5Var2);
            boolean zG2 = qc5Var2.g(((kha) y68VarB.getValue()).a) | qc5Var2.g(cy2Var);
            Object objS12 = qc5Var2.S();
            if (zG2 || objS12 == j48Var) {
                objS12 = prd.d(((kha) y68VarB.getValue()).a, cy2Var);
                qc5Var2.o0(objS12);
            }
            final hha hhaVar = (hha) objS12;
            boolean z5 = !lhaVar.G().isEmpty();
            y68 y68VarB3 = m0f.b((clb) w10Var2.q0.b, qc5Var2, 0);
            final oo9 oo9Var = new oo9();
            qc5Var2.e0(-1806766068);
            ArrayList arrayList = cy2Var.g;
            int size = arrayList.size();
            int i9 = Integer.MIN_VALUE;
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                int i11 = i10 + 1;
                nz2 nz2Var = (nz2) obj;
                int i12 = size;
                qc5Var2.e0(-175140584);
                Map map = (Map) y68VarB3.getValue();
                ArrayList arrayList2 = arrayList;
                String str = nz2Var.a;
                yo8 yo8Var = (yo8) map.get(str);
                boolean z6 = z5;
                if (yo8Var == null) {
                    qc5Var2.q(false);
                } else {
                    qc5Var2.c0(-1806762819, str);
                    if (((Boolean) m0f.b(yo8Var.a, qc5Var2, 0).getValue()).booleanValue() && (i5 = nz2Var.d) >= i9) {
                        oo9Var.a = str;
                        i9 = i5;
                    }
                    qc5Var2.q(false);
                    qc5Var2.q(false);
                }
                size = i12;
                i10 = i11;
                arrayList = arrayList2;
                z5 = z6;
            }
            final boolean z7 = z5;
            qc5Var2.q(false);
            boolean z8 = oo9Var.a != null;
            y68 y68VarB4 = m0f.b((clb) w10Var2.T0.h, qc5Var2, 0);
            y68 y68VarB5 = m0f.b(w10Var2.v0.g, qc5Var2, 0);
            boolean zG3 = qc5Var2.g((kha) y68VarB.getValue()) | qc5Var2.g(cy2Var) | qc5Var2.g((String) y68VarB5.getValue());
            Object objS13 = qc5Var2.S();
            if (zG3 || objS13 == j48Var) {
                objS13 = Boolean.valueOf(((String) y68VarB5.getValue()) != null && rg6.d(r93.q(p73Var), (String) y68VarB5.getValue()));
                qc5Var2.o0(objS13);
            }
            int iIntValue = ((Boolean) objS13).booleanValue() ? 0 : ((Number) y68VarB4.getValue()).intValue();
            final boolean z9 = z8;
            final sd9 sd9Var = new sd9(w10Var2, cy2Var, iIntValue, 1);
            Map map2 = ((pc6) qc5Var2.k(sd6.a)).j;
            boolean zG4 = qc5Var2.g(map2) | qc5Var2.g(linkedHashMap) | qc5Var2.g(lhaVar);
            Object objS14 = qc5Var2.S();
            if (zG4 || objS14 == j48Var) {
                LinkedHashMap linkedHashMapJ = jq7.j(map2, linkedHashMap);
                final j83 j83Var = new j83(lhaVar, 6);
                final int i13 = 0;
                i4 = 1;
                objS14 = jq7.j(linkedHashMapJ, jq7.g(new lr8("device.screen_width", new ag6(new ma5() { // from class: d0a
                    @Override // defpackage.ma5
                    public final Object invoke() {
                        int i14 = i13;
                        j83 j83Var2 = j83Var;
                        switch (i14) {
                            case 0:
                                return tn6.b((Number) j83Var2.invoke());
                            default:
                                return tn6.a(Boolean.valueOf(((Number) j83Var2.invoke()).doubleValue() >= 600.0d));
                        }
                    }
                }, (Function1) null, 6)), new lr8("device.regular_width", new ag6(new ma5() { // from class: d0a
                    @Override // defpackage.ma5
                    public final Object invoke() {
                        int i14 = i4;
                        j83 j83Var2 = j83Var;
                        switch (i14) {
                            case 0:
                                return tn6.b((Number) j83Var2.invoke());
                            default:
                                return tn6.a(Boolean.valueOf(((Number) j83Var2.invoke()).doubleValue() >= 600.0d));
                        }
                    }
                }, (Function1) null, 6))));
                qc5Var2.o0(objS14);
            } else {
                i4 = 1;
            }
            final Map map3 = (Map) objS14;
            boolean zG5 = qc5Var2.g((kha) y68VarB.getValue());
            Object objS15 = qc5Var2.S();
            if (zG5 || objS15 == j48Var) {
                objS15 = Double.valueOf(((kha) lhaVar.d.a.getValue()).i - lhaVar.z());
                qc5Var2.o0(objS15);
            }
            Double dValueOf = Double.valueOf(((Number) objS15).doubleValue());
            boolean zI7 = qc5Var2.i(z68Var3);
            Object objS16 = qc5Var2.S();
            if (zI7 || objS16 == j48Var) {
                objS16 = new vf9(z68Var3, null, 3);
                qc5Var2.o0(objS16);
            }
            xze.f((bb5) objS16, qc5Var2, dValueOf);
            boolean zG6 = qc5Var2.g((kha) y68VarB.getValue());
            Object objS17 = qc5Var2.S();
            if (zG6 || objS17 == j48Var) {
                objS17 = Double.valueOf(lhaVar.z());
                qc5Var2.o0(objS17);
            }
            final double dDoubleValue = ((Number) objS17).doubleValue();
            final px1 px1Var = p73Var.C.a;
            j27 lifecycle = ((a37) qc5Var2.k(ff7.a)).getLifecycle();
            int i14 = (qc5Var2.i(lifecycle) ? 1 : 0) | (qc5Var2.i(lhaVar) ? 1 : 0) | ((i7 == 4 || qc5Var2.i(v1bVar2)) ? i4 : 0) | ((i3 == 32 || qc5Var2.i(w10Var2)) ? i4 : 0);
            Object objS18 = qc5Var2.S();
            if (i14 != 0 || objS18 == j48Var) {
                lhaVar2 = lhaVar;
                er5 er5Var = new er5(lifecycle, lhaVar2, v1bVar, w10Var, (jf3) null, 22);
                j27Var = lifecycle;
                v1bVar2 = v1bVar;
                qc5Var2.o0(er5Var);
                objS18 = er5Var;
            } else {
                j27Var = lifecycle;
                lhaVar2 = lhaVar;
            }
            xze.g(v1bVar2, j27Var, (bb5) objS18, qc5Var2);
            we9[] we9VarArr = {pf6.d.a(rdaVar), dha.a.a(v1bVar2)};
            final v1b v1bVar3 = v1bVar2;
            final int i15 = iIntValue;
            final LinkedHashMap linkedHashMap4 = linkedHashMap;
            final z68 z68Var7 = z68Var3;
            bb5 bb5Var = new bb5() { // from class: c0a
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // defpackage.bb5
                public final Object invoke(Object obj2, Object obj3) {
                    int i16;
                    boolean z10;
                    Composer composer2 = (Composer) obj2;
                    int iIntValue2 = ((Integer) obj3).intValue();
                    qc5 qc5Var3 = (qc5) composer2;
                    if (qc5Var3.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                        qc5Var3.e0(798870325);
                        final w10 w10Var4 = w10Var;
                        ArrayList arrayListC = w10Var4.S0.c();
                        int size2 = arrayListC.size();
                        int i17 = 0;
                        while (i17 < size2) {
                            Object obj4 = arrayListC.get(i17);
                            i17++;
                            wh2 wh2Var = (wh2) obj4;
                            qc5Var3.c0(798872454, wh2Var.a);
                            zve.a(wh2Var.b, qc5Var3, 0);
                            qc5Var3.q(false);
                        }
                        qc5Var3.q(false);
                        zve.a(w10Var4.F0, qc5Var3, 0);
                        uz4 uz4Var = m8b.c;
                        fs0 fs0Var = mm5.a;
                        js7 js7VarC = my0.c(fs0Var, false);
                        int iHashCode = Long.hashCode(qc5Var3.T);
                        gx8 gx8VarM = qc5Var3.m();
                        Modifier modifierF = gjf.f(qc5Var3, uz4Var);
                        m43.r.getClass();
                        f63 f63Var = l43.b;
                        qc5Var3.i0();
                        if (qc5Var3.S) {
                            qc5Var3.l(f63Var);
                        } else {
                            qc5Var3.r0();
                        }
                        nr nrVar = l43.f;
                        bjf.j(nrVar, qc5Var3, js7VarC);
                        nr nrVar2 = l43.e;
                        bjf.j(nrVar2, qc5Var3, gx8VarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        nr nrVar3 = l43.g;
                        bjf.j(nrVar3, qc5Var3, numValueOf);
                        e43 e43Var = l43.h;
                        bjf.i(qc5Var3, e43Var);
                        nr nrVar4 = l43.d;
                        bjf.j(nrVar4, qc5Var3, modifierF);
                        final px1 px1Var2 = px1Var;
                        final cy2 cy2Var2 = cy2Var;
                        final Map map4 = map3;
                        final z68 z68Var8 = z68Var7;
                        final tc6 tc6Var2 = tc6Var;
                        final lha lhaVar4 = lhaVar2;
                        final hha hhaVar2 = hhaVar;
                        final int i18 = i15;
                        final boolean z11 = z7;
                        final boolean z12 = z9;
                        final v1b v1bVar4 = v1bVar3;
                        final y68 y68Var = y68VarB;
                        z23 z23VarK = xse.k(447279083, new bb5() { // from class: f0a
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj5, Object obj6) {
                                Composer composer3 = (Composer) obj5;
                                int iIntValue3 = ((Integer) obj6).intValue();
                                qc5 qc5Var4 = (qc5) composer3;
                                if (qc5Var4.V(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                    uz4 uz4Var2 = m8b.c;
                                    js7 js7VarC2 = my0.c(mm5.a, false);
                                    int iHashCode2 = Long.hashCode(qc5Var4.T);
                                    gx8 gx8VarM2 = qc5Var4.m();
                                    Modifier modifierF2 = gjf.f(qc5Var4, uz4Var2);
                                    m43.r.getClass();
                                    f63 f63Var2 = l43.b;
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var2);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    bjf.j(l43.f, qc5Var4, js7VarC2);
                                    bjf.j(l43.e, qc5Var4, gx8VarM2);
                                    bjf.j(l43.g, qc5Var4, Integer.valueOf(iHashCode2));
                                    bjf.i(qc5Var4, l43.h);
                                    bjf.j(l43.d, qc5Var4, modifierF2);
                                    px1 px1Var3 = px1Var2;
                                    boolean zI8 = qc5Var4.i(px1Var3);
                                    Object objS19 = qc5Var4.S();
                                    j48 j48Var3 = s43.a;
                                    if (zI8 || objS19 == j48Var3) {
                                        objS19 = new ox1(px1Var3, 2);
                                        qc5Var4.o0(objS19);
                                    }
                                    ma5 ma5Var = (ma5) objS19;
                                    boolean zI9 = qc5Var4.i(px1Var3);
                                    Object objS20 = qc5Var4.S();
                                    if (zI9 || objS20 == j48Var3) {
                                        objS20 = new ox1(px1Var3, 3);
                                        qc5Var4.o0(objS20);
                                    }
                                    ma5 ma5Var2 = (ma5) objS20;
                                    am9 am9Var = px1Var3.d;
                                    final cy2 cy2Var3 = cy2Var2;
                                    y28 y28Var = cy2Var3.c;
                                    z68 z68Var9 = z68Var8;
                                    boolean zI10 = qc5Var4.i(z68Var9);
                                    Object objS21 = qc5Var4.S();
                                    if (zI10 || objS21 == j48Var3) {
                                        objS21 = new nd6(z68Var9, 22);
                                        qc5Var4.o0(objS21);
                                    }
                                    ma5 ma5Var3 = (ma5) objS21;
                                    final lha lhaVar5 = lhaVar4;
                                    final hha hhaVar3 = hhaVar2;
                                    final tc6 tc6Var3 = tc6Var2;
                                    final int i19 = i18;
                                    final boolean z13 = z11;
                                    final boolean z14 = z12;
                                    final w10 w10Var5 = w10Var4;
                                    final v1b v1bVar5 = v1bVar4;
                                    final y68 y68Var2 = y68Var;
                                    z23 z23VarK2 = xse.k(-1333405581, new Function3() { // from class: g0a
                                        /* JADX WARN: Code duplicated, block: B:56:0x0156  */
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj7, Object obj8, Object obj9) {
                                            Map map5 = (Map) obj7;
                                            Composer composer4 = (Composer) obj8;
                                            int iIntValue4 = ((Integer) obj9).intValue();
                                            map5.getClass();
                                            if ((iIntValue4 & 6) == 0) {
                                                iIntValue4 |= (iIntValue4 & 8) == 0 ? ((qc5) composer4).g(map5) : ((qc5) composer4).i(map5) ? 4 : 2;
                                            }
                                            int i20 = iIntValue4;
                                            qc5 qc5Var5 = (qc5) composer4;
                                            if (qc5Var5.V(i20 & 1, (i20 & 19) != 18)) {
                                                uz4 uz4Var3 = m8b.c;
                                                js7 js7VarC3 = my0.c(mm5.a, false);
                                                int iHashCode3 = Long.hashCode(qc5Var5.T);
                                                gx8 gx8VarM3 = qc5Var5.m();
                                                Modifier modifierF3 = gjf.f(qc5Var5, uz4Var3);
                                                m43.r.getClass();
                                                f63 f63Var3 = l43.b;
                                                qc5Var5.i0();
                                                if (qc5Var5.S) {
                                                    qc5Var5.l(f63Var3);
                                                } else {
                                                    qc5Var5.r0();
                                                }
                                                bjf.j(l43.f, qc5Var5, js7VarC3);
                                                bjf.j(l43.e, qc5Var5, gx8VarM3);
                                                bjf.j(l43.g, qc5Var5, Integer.valueOf(iHashCode3));
                                                bjf.i(qc5Var5, l43.h);
                                                bjf.j(l43.d, qc5Var5, modifierF3);
                                                y68 y68Var3 = y68Var2;
                                                kha khaVar = (kha) y68Var3.getValue();
                                                boolean z15 = z13;
                                                boolean z16 = z14;
                                                boolean z17 = (z15 || ((kha) y68Var3.getValue()).h || z16) ? false : true;
                                                zw9 zw9Var = w10Var5.b1;
                                                Set set2 = lha.E;
                                                lha lhaVar6 = lhaVar5;
                                                hha hhaVar4 = hhaVar3;
                                                cy2 cy2Var4 = cy2Var3;
                                                tc6 tc6Var4 = tc6Var3;
                                                i1a.y(lhaVar6, khaVar, hhaVar4, cy2Var4, tc6Var4, map5, i19, z17, zw9Var, qc5Var5, ((i20 << 15) & 458752) | 134217736);
                                                boolean z18 = (z15 || ((kha) y68Var3.getValue()).h || z16) ? false : true;
                                                boolean z19 = (z15 || ((kha) y68Var3.getValue()).h || z16) ? false : true;
                                                v1b v1bVar6 = v1bVar5;
                                                boolean zI11 = qc5Var5.i(v1bVar6) | qc5Var5.i(lhaVar6);
                                                Object objS22 = qc5Var5.S();
                                                if (zI11 || objS22 == s43.a) {
                                                    objS22 = new j0a(v1bVar6, lhaVar6);
                                                    qc5Var5.o0(objS22);
                                                }
                                                i1a.t(lhaVar6, hhaVar4, cy2Var4, tc6Var4, r6, z18, z19, (Function1) objS22, qc5Var5, 8 | ((i20 << 12) & 57344));
                                                if (cy2Var4.e != null) {
                                                    a14 a14Var = (a14) cy2Var4.d.get(lhaVar6.j());
                                                    if (a14Var != null ? a14Var.i : false) {
                                                        qc5Var5.e0(1373673716);
                                                        fg3.a(v1bVar6, map5, tc6Var4, qc5Var5, ((i20 << 3) & 112) | 8);
                                                        qc5Var5.q(false);
                                                    } else {
                                                        qc5Var5.e0(1373786153);
                                                        qc5Var5.q(false);
                                                    }
                                                } else {
                                                    qc5Var5.e0(1373673716);
                                                    fg3.a(v1bVar6, map5, tc6Var4, qc5Var5, ((i20 << 3) & 112) | 8);
                                                    qc5Var5.q(false);
                                                }
                                                qc5Var5.q(true);
                                            } else {
                                                qc5Var5.Y();
                                            }
                                            return iic.a;
                                        }
                                    }, qc5Var4);
                                    Map map5 = map4;
                                    vkf.a(ma5Var, ma5Var2, am9Var, y28Var, map5, ma5Var3, z23VarK2, qc5Var4, 1572864);
                                    uhd.b(tc6Var3, map5, xf5.a, qc5Var4, 384);
                                    qc5Var4.q(true);
                                } else {
                                    qc5Var4.Y();
                                }
                                return iic.a;
                            }
                        }, qc5Var3);
                        Set set2 = lha.E;
                        Map map5 = linkedHashMap4;
                        dze.b(lhaVar4, cy2Var2, tc6Var2, map5, sd9Var, z23VarK, qc5Var3, 196616);
                        ds5.b(qc5Var3, 0);
                        LinkedHashMap linkedHashMap5 = w10.g2;
                        i1a.d(w10Var4, cy2Var2, qc5Var3, 8);
                        Modifier modifierL = xbf.l(uz4Var, (float) dDoubleValue, 0.0f, 0.0f, 0.0f, 14);
                        js7 js7VarC2 = my0.c(fs0Var, false);
                        int iHashCode2 = Long.hashCode(qc5Var3.T);
                        gx8 gx8VarM2 = qc5Var3.m();
                        Modifier modifierF2 = gjf.f(qc5Var3, modifierL);
                        qc5Var3.i0();
                        if (qc5Var3.S) {
                            qc5Var3.l(f63Var);
                        } else {
                            qc5Var3.r0();
                        }
                        bjf.j(nrVar, qc5Var3, js7VarC2);
                        bjf.j(nrVar2, qc5Var3, gx8VarM2);
                        ih1.o(iHashCode2, qc5Var3, nrVar3, qc5Var3, e43Var);
                        bjf.j(nrVar4, qc5Var3, modifierF2);
                        uhd.b(tc6Var2, map5, xf5.b, qc5Var3, 384);
                        qc5Var3.q(true);
                        pof.a(v1bVar4.d, qc5Var3, 8);
                        uve.a.invoke(qc5Var3, 0);
                        i1a.b(w10Var4, qc5Var3, 8);
                        i1a.o(v1bVar4.d, qc5Var3, 8);
                        i1a.q(w10Var4, qc5Var3, 8);
                        i1a.j(w10Var4, qc5Var3, 8);
                        qc5Var3.q(true);
                        i1a.e(lhaVar4, (kha) y68Var.getValue(), cy2Var2, tc6Var2, map5, qc5Var3, 8);
                        String str2 = (String) oo9Var.a;
                        if (str2 == null) {
                            qc5Var3.e0(-1001594833);
                            z10 = false;
                        } else {
                            qc5Var3.e0(-1001594832);
                            qc5Var3.c0(1782857152, str2);
                            boolean zI8 = qc5Var3.i(w10Var4) | qc5Var3.g(str2);
                            Object objS19 = qc5Var3.S();
                            if (zI8 || objS19 == s43.a) {
                                i16 = 1;
                                objS19 = new gz(w10Var4, str2, i16);
                                qc5Var3.o0(objS19);
                            } else {
                                i16 = 1;
                            }
                            z10 = false;
                            fte.a(false, (ma5) objS19, qc5Var3, 0, i16);
                            qc5Var3.q(false);
                        }
                        qc5Var3.q(z10);
                    } else {
                        qc5Var3.Y();
                    }
                    return iic.a;
                }
            };
            qc5Var = qc5Var2;
            jjf.b(we9VarArr, xse.k(246641073, bb5Var, qc5Var), qc5Var, 48);
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new ig(v1bVar, w10Var, cy2Var, i2, 25);
        }
    }

    public static final void h(z68 z68Var, Set set) {
        Object value;
        do {
            value = z68Var.getValue();
        } while (!z68Var.a(value, ((ehb) value).a(set)));
    }

    public static final void i(long j2, f05 f05Var, Modifier modifier, ma5 ma5Var, Composer composer, int i2) {
        Modifier modifier2;
        yr yrVar;
        Object iw8Var;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1407284671);
        int i3 = i2 | (qc5Var.f(j2) ? 4 : 2) | (qc5Var.g(f05Var) ? 32 : 16) | (qc5Var.i(ma5Var) ? 2048 : 1024);
        if (qc5Var.V(i3 & 1, (i3 & 1171) != 1170)) {
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                objS = yl3.a(1.0f);
                qc5Var.o0(objS);
            }
            yr yrVar2 = (yr) objS;
            boolean zI = ((i3 & 112) == 32) | qc5Var.i(yrVar2) | ((i3 & 7168) == 2048);
            Object objS2 = qc5Var.S();
            if (zI || objS2 == j48Var) {
                yrVar = yrVar2;
                iw8Var = new iw8(yrVar, f05Var, ma5Var, null, 12);
                qc5Var.o0(iw8Var);
            } else {
                yrVar = yrVar2;
                iw8Var = objS2;
            }
            xze.f((bb5) iw8Var, qc5Var, iic.a);
            modifier2 = modifier;
            Modifier modifierE = modifier2.e(m8b.c);
            boolean zI2 = qc5Var.i(yrVar);
            Object objS3 = qc5Var.S();
            if (zI2 || objS3 == j48Var) {
                objS3 = new ex1(yrVar, 13);
                qc5Var.o0(objS3);
            }
            my0.a(dmd.b(w2f.e(modifierE, (Function1) objS3), j2, cjf.a), qc5Var, 0);
        } else {
            modifier2 = modifier;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new v59(j2, f05Var, modifier2, ma5Var, i2);
        }
    }

    public static final void j(w10 w10Var, Composer composer, int i2) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1896647367);
        int i3 = (qc5Var.i(w10Var) ? 4 : 2) | i2;
        int i4 = 0;
        int i5 = 14;
        if (qc5Var.V(i3 & 1, (i3 & 3) != 2)) {
            m30 m30Var = w10Var.K0;
            boolean zI = qc5Var.i(m30Var);
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (zI || objS == j48Var) {
                objS = new h0a(m30Var, i4);
                qc5Var.o0(objS);
            }
            xze.c(m30Var, (Function1) objS, qc5Var);
            y68 y68VarB = m0f.b((am9) m30Var.d, qc5Var, 0);
            y68 y68VarB2 = m0f.b(w10Var.o0.j, qc5Var, 0);
            boolean zBooleanValue = ((Boolean) y68VarB.getValue()).booleanValue();
            uk3 uk3Var = t18.a;
            rib ribVarE = t18.e();
            Object objS2 = qc5Var.S();
            int i6 = 5;
            if (objS2 == j48Var) {
                objS2 = new pg9(i6);
                qc5Var.o0(objS2);
            }
            hq4 hq4VarG = cq4.g(ribVarE, (Function1) objS2);
            rib ribVarE2 = t18.e();
            Object objS3 = qc5Var.S();
            if (objS3 == j48Var) {
                objS3 = new pg9(i6);
                qc5Var.o0(objS3);
            }
            lq3.d(zBooleanValue, null, hq4VarG, cq4.h(ribVarE2, (Function1) objS3), null, xse.k(-701317729, new sq2(i5, m30Var, y68VarB2), qc5Var), qc5Var, 196608, 18);
            if (((Boolean) y68VarB.getValue()).booleanValue()) {
                qc5Var.e0(1612011300);
                boolean zI2 = qc5Var.i(m30Var);
                Object objS4 = qc5Var.S();
                if (zI2 || objS4 == j48Var) {
                    objS4 = new nd6(m30Var, 23);
                    qc5Var.o0(objS4);
                }
                fte.a(false, (ma5) objS4, qc5Var, 0, 1);
            } else {
                qc5Var.e0(-1567198629);
            }
            qc5Var.q(false);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new xy(w10Var, i2, i5);
        }
    }

    public static final void k(k20 k20Var, oz8 oz8Var, Composer composer, int i2) {
        int i3;
        ht4 ht4Var;
        boolean z;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1748752371);
        int i4 = 2;
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? qc5Var.g(k20Var) : qc5Var.i(k20Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? qc5Var.g(oz8Var) : qc5Var.i(oz8Var) ? 32 : 16;
        }
        if (qc5Var.V(i3 & 1, (i3 & 19) != 18)) {
            uz4 uz4Var = m8b.c;
            js7 js7VarC = my0.c(mm5.a, false);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, uz4Var);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(l43.f, qc5Var, js7VarC);
            bjf.j(l43.e, qc5Var, gx8VarM);
            bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
            bjf.i(qc5Var, l43.h);
            bjf.j(l43.d, qc5Var, modifierF);
            ht4 ht4Var2 = ht4.b;
            if (oz8Var != null) {
                qc5Var.e0(-1636851563);
                mz9 mz9Var = oz8Var.b;
                w10 w10Var = oz8Var.a;
                y68 y68VarB = e50.b(mz9Var.p, qc5Var);
                y68 y68VarB2 = m0f.b(w10Var.o0.j, qc5Var, 0);
                boolean zD = rg6.d((uz9) y68VarB.getValue(), sz9.a);
                ht4 ht4VarC = cq4.c(A((cy2) y68VarB2.getValue(), "splash-dissolve"), 2);
                LinkedHashMap linkedHashMap = w10.g2;
                r(mz9Var, w10Var, null, qc5Var, 72);
                a7f.h(w10Var, qc5Var, 8);
                c(w10Var, qc5Var, 70);
                qc5Var.q(false);
                z = zD;
                ht4Var = ht4VarC;
            } else {
                qc5Var.e0(-1636359531);
                qc5Var.q(false);
                ht4Var = ht4Var2;
                z = true;
            }
            lq3.d(z, umf.b(r08.b, 10.0f), hq4.b, ht4Var, null, xse.k(-887458603, new e21(k20Var, 19), qc5Var), qc5Var, 196656, 16);
            if (oz8Var != null) {
                qc5Var.e0(362875144);
                mz9 mz9Var2 = oz8Var.b;
                w10 w10Var2 = oz8Var.a;
                LinkedHashMap linkedHashMap2 = w10.g2;
                l(mz9Var2, w10Var2, qc5Var, 582);
            } else {
                qc5Var.e0(-1635715723);
            }
            qc5Var.q(false);
            qc5Var.q(true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new sd9(k20Var, oz8Var, i2, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:82:0x01ef  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void l(mz9 mz9Var, w10 w10Var, Composer composer, int i2) {
        long jA;
        nha nhaVar;
        nha nhaVar2;
        qv2 qv2Var;
        qv2 qv2Var2;
        Object objValueOf;
        Object objValueOf2;
        boolean z;
        boolean z2;
        nha nhaVar3;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1086061572);
        int i3 = (qc5Var.i(mz9Var) ? 32 : 16) | i2 | (qc5Var.i(w10Var) ? 256 : 128);
        if (qc5Var.V(i3 & 1, (i3 & 147) != 146)) {
            y68 y68VarB = e50.b(mz9Var.p, qc5Var);
            y68 y68VarB2 = m0f.b(w10Var.o0.j, qc5Var, 0);
            lha lhaVar = w10Var.r0;
            y68 y68VarB3 = e50.b(lhaVar.d, qc5Var);
            y68 y68VarB4 = m0f.b(w10Var.v.i, qc5Var, 0);
            c9c c9cVar = (c9c) ((cy2) y68VarB2.getValue()).b.a.get("surfaceScreen");
            if (c9cVar != null) {
                y68 y68Var = azc.a;
                jA = lf5.a(c9cVar, azc.b(qv2.b, qv2.e));
            } else {
                jA = qv2.e;
            }
            mz3 mz3Var = w10Var.o0;
            uz9 uz9Var = (uz9) y68VarB.getValue();
            rz9 rz9Var = rz9.a;
            if (!rg6.d(uz9Var, rz9Var) || ((kha) y68VarB3.getValue()).h || ((Boolean) y68VarB4.getValue()).booleanValue()) {
                nhaVar = null;
                nhaVar2 = null;
            } else {
                fha fhaVar = (fha) jv2.X(lhaVar.v().a(lhaVar.i()));
                if (fhaVar != null) {
                    String str = fhaVar.a;
                    str.getClass();
                    LinkedHashMap linkedHashMap = lhaVar.t;
                    Object obj = linkedHashMap.get(str);
                    if (obj == null) {
                        nhaVar = null;
                        y68 y68VarF = j.f(null);
                        linkedHashMap.put(str, y68VarF);
                        obj = y68VarF;
                    } else {
                        nhaVar = null;
                    }
                    nhaVar3 = (nha) ((y68) obj).getValue();
                } else {
                    nhaVar = null;
                    nhaVar3 = null;
                }
                nhaVar2 = nhaVar3;
            }
            if (rg6.d((uz9) y68VarB.getValue(), rz9Var)) {
                if (((kha) y68VarB3.getValue()).h) {
                    qc5Var.e0(-28091704);
                    long jZ = z(mz3Var, (cy2) y68VarB2.getValue(), "drawer", jA, qc5Var, 384);
                    qc5Var.q(false);
                    qv2Var = new qv2(jZ);
                } else {
                    long j2 = jA;
                    if (nhaVar2 != null) {
                        qc5Var.e0(-28088062);
                        qc5Var.q(false);
                        qv2Var = new qv2(nhaVar2.b);
                    } else if (((cy2) y68VarB2.getValue()).e == null || lhaVar.u() != null || lhaVar.E() || lhaVar.h() != null) {
                        qc5Var.e0(-28082971);
                        long jZ2 = z(mz3Var, (cy2) y68VarB2.getValue(), lhaVar.t(), j2, qc5Var, 0);
                        qc5Var.q(false);
                        qv2Var = new qv2(jZ2);
                    } else {
                        qc5Var.e0(-870599039);
                        qc5Var.q(false);
                        qv2Var2 = nhaVar;
                    }
                }
                qv2Var2 = qv2Var;
            } else {
                qc5Var.e0(-28093182);
                qc5Var.q(false);
                qv2Var2 = new qv2(jA);
            }
            y68 y68Var2 = (y68) qc5Var.k(hn7.a);
            y68 y68Var3 = (y68) qc5Var.k(hn7.b);
            if (nhaVar2 != null) {
                objValueOf = Boolean.valueOf(((double) tcf.k(nhaVar2.b)) <= 0.179d);
            } else if (qv2Var2 != 0) {
                objValueOf = Boolean.valueOf(tcf.k(qv2Var2.a) <= 0.5f);
            } else {
                objValueOf = nhaVar;
            }
            if (nhaVar2 == null) {
                objValueOf2 = nhaVar;
            } else {
                if (lhaVar.y() != jha.a) {
                    nhaVar2 = nhaVar;
                }
                if (nhaVar2 != null) {
                    objValueOf2 = Boolean.valueOf(((double) tcf.k(nhaVar2.a)) <= 0.179d);
                } else {
                    objValueOf2 = nhaVar;
                }
            }
            int i4 = ds5.b;
            boolean z3 = fs5.a() != null;
            boolean zG = qc5Var.g(y68Var2) | qc5Var.h(z3) | qc5Var.g(objValueOf) | qc5Var.g(y68Var3) | qc5Var.g(objValueOf2);
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (zG || objS == j48Var) {
                z = z3;
                objS = new tf3(y68Var2, z, (Boolean) objValueOf, y68Var3, (Boolean) objValueOf2);
                qc5Var.o0(objS);
            } else {
                z = z3;
            }
            xze.j((ma5) objS, qc5Var);
            boolean zG2 = qc5Var.g(y68Var2) | qc5Var.g(y68Var3);
            Object objS2 = qc5Var.S();
            if (zG2 || objS2 == j48Var) {
                objS2 = new iq8(15, y68Var2, y68Var3);
                qc5Var.o0(objS2);
            }
            xze.b(y68Var2, y68Var3, (Function1) objS2, qc5Var);
            if (qv2Var2 == 0 || z) {
                z2 = false;
                qc5Var.e0(-869202426);
            } else {
                qc5Var.e0(-28041051);
                Modifier modifierB = umf.b(xy0.a.b(r08.b), 11.0f);
                js7 js7VarC = my0.c(mm5.a, false);
                int iHashCode = Long.hashCode(qc5Var.T);
                gx8 gx8VarM = qc5Var.m();
                Modifier modifierF = gjf.f(qc5Var, modifierB);
                m43.r.getClass();
                f63 f63Var = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                bjf.j(l43.f, qc5Var, js7VarC);
                bjf.j(l43.e, qc5Var, gx8VarM);
                bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
                bjf.i(qc5Var, l43.h);
                bjf.j(l43.d, qc5Var, modifierF);
                hn7.b(qv2Var2.a, qc5Var, 6);
                qc5Var.q(true);
                z2 = false;
            }
            qc5Var.q(z2);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new wz9(mz9Var, w10Var, i2);
        }
    }

    public static final void m(w10 w10Var, Composer composer, int i2) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1710035316);
        int i3 = (qc5Var.i(w10Var) ? 4 : 2) | i2;
        if (qc5Var.V(i3 & 1, (i3 & 3) != 2)) {
            boolean z = (i3 & 14) == 4 || qc5Var.i(w10Var);
            Object objS = qc5Var.S();
            if (z || objS == s43.a) {
                objS = new pz(w10Var, null, 8);
                qc5Var.o0(objS);
            }
            xze.f((bb5) objS, qc5Var, iic.a);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new xy(w10Var, i2, 10);
        }
    }

    public static final void n(w10 w10Var, Composer composer, int i2) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-699764743);
        int i3 = 4;
        int i4 = (qc5Var.i(w10Var) ? 4 : 2) | i2;
        if (qc5Var.V(i4 & 1, (i4 & 3) != 2)) {
            boolean z = (i4 & 14) == 4 || qc5Var.i(w10Var);
            Object objS = qc5Var.S();
            if (z || objS == s43.a) {
                objS = new vz(w10Var, null, i3);
                qc5Var.o0(objS);
            }
            xze.f((bb5) objS, qc5Var, iic.a);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new xy(w10Var, i2, 12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x015f  */
    public static final void o(p73 p73Var, Composer composer, int i2) {
        boolean zA;
        ma5 ma5Var;
        boolean z;
        Object obj;
        j48 j48Var;
        boolean zA2;
        final p73 p73Var2;
        boolean z2;
        Object objS;
        final p73 p73Var3 = p73Var;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(697348271);
        int i3 = i2 | (qc5Var.i(p73Var3) ? 4 : 2);
        final int i4 = 0;
        if (qc5Var.V(i3 & 1, (i3 & 3) != 2)) {
            Context context = (Context) qc5Var.k(AndroidCompositionLocals_androidKt.b);
            y68 y68VarB = m0f.b(p73Var3.C.s, qc5Var, 0);
            y68 y68VarB2 = m0f.b(p73Var3.C.t, qc5Var, 0);
            boolean zI = qc5Var.i(context);
            Object objS2 = qc5Var.S();
            j48 j48Var2 = s43.a;
            if (zI || objS2 == j48Var2) {
                objS2 = new zz0(context, 5);
                qc5Var.o0(objS2);
            }
            final ma5 ma5Var2 = (ma5) objS2;
            if (((Boolean) y68VarB.getValue()).booleanValue()) {
                qc5Var.e0(136806957);
                zA = hrf.a(null, qc5Var, 1);
                qc5Var.q(false);
            } else {
                qc5Var.e0(-53950392);
                qc5Var.q(false);
                zA = false;
            }
            if (zA) {
                qc5Var.e0(-53899237);
                boolean z3 = (i3 & 14) == 4 || qc5Var.i(p73Var3);
                Object objS3 = qc5Var.S();
                if (z3 || objS3 == j48Var2) {
                    objS3 = new f83(p73Var3, 19);
                    qc5Var.o0(objS3);
                }
                z = false;
                j48Var = j48Var2;
                obj = null;
                ma5Var = ma5Var2;
                ou6.a((ma5) objS3, xse.k(-1186644036, new bb5() { // from class: k0a
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj2, Object obj3) {
                        int i5 = i4;
                        iic iicVar = iic.a;
                        j48 j48Var3 = s43.a;
                        final ma5 ma5Var3 = ma5Var2;
                        final p73 p73Var4 = p73Var3;
                        Object[] objArr = 0;
                        final int i6 = 1;
                        switch (i5) {
                            case 0:
                                Composer composer2 = (Composer) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                qc5 qc5Var2 = (qc5) composer2;
                                if (!qc5Var2.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    qc5Var2.Y();
                                } else {
                                    boolean zI2 = qc5Var2.i(p73Var4) | qc5Var2.g(ma5Var3);
                                    Object objS4 = qc5Var2.S();
                                    if (zI2 || objS4 == j48Var3) {
                                        objS4 = new ma5() { // from class: i0a
                                            @Override // defpackage.ma5
                                            public final Object invoke() {
                                                int i7 = i6;
                                                iic iicVar2 = iic.a;
                                                ma5 ma5Var4 = ma5Var3;
                                                p73 p73Var5 = p73Var4;
                                                switch (i7) {
                                                    case 0:
                                                        p73Var5.C.t.k(null, Boolean.FALSE);
                                                        ma5Var4.invoke();
                                                        break;
                                                    default:
                                                        p73Var5.C.s.k(null, Boolean.FALSE);
                                                        ma5Var4.invoke();
                                                        break;
                                                }
                                                return iicVar2;
                                            }
                                        };
                                        qc5Var2.o0(objS4);
                                    }
                                    mze.b((ma5) objS4, null, false, null, null, null, uve.d, qc5Var2, 805306368, 510);
                                }
                                break;
                            default:
                                Composer composer3 = (Composer) obj2;
                                int iIntValue2 = ((Integer) obj3).intValue();
                                qc5 qc5Var3 = (qc5) composer3;
                                if (!qc5Var3.V(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                                    qc5Var3.Y();
                                } else {
                                    boolean zI3 = qc5Var3.i(p73Var4) | qc5Var3.g(ma5Var3);
                                    Object objS5 = qc5Var3.S();
                                    if (zI3 || objS5 == j48Var3) {
                                        final Object[] objArr2 = objArr == true ? 1 : 0;
                                        objS5 = new ma5() { // from class: i0a
                                            @Override // defpackage.ma5
                                            public final Object invoke() {
                                                int i7 = objArr2;
                                                iic iicVar2 = iic.a;
                                                ma5 ma5Var4 = ma5Var3;
                                                p73 p73Var5 = p73Var4;
                                                switch (i7) {
                                                    case 0:
                                                        p73Var5.C.t.k(null, Boolean.FALSE);
                                                        ma5Var4.invoke();
                                                        break;
                                                    default:
                                                        p73Var5.C.s.k(null, Boolean.FALSE);
                                                        ma5Var4.invoke();
                                                        break;
                                                }
                                                return iicVar2;
                                            }
                                        };
                                        qc5Var3.o0(objS5);
                                    }
                                    mze.b((ma5) objS5, null, false, null, null, null, uve.h, qc5Var3, 805306368, 510);
                                }
                                break;
                        }
                        return iicVar;
                    }
                }, qc5Var), null, xse.k(-1893240642, new a73(p73Var3, 13), qc5Var), uve.f, uve.g, null, 0L, 0L, 0L, 0L, null, qc5Var, 1772592, 16276);
                qc5Var = qc5Var;
                qc5Var.q(false);
            } else {
                ma5Var = ma5Var2;
                z = false;
                obj = null;
                j48Var = j48Var2;
                qc5Var.e0(-53230381);
                qc5Var.q(false);
            }
            if (((Boolean) y68VarB2.getValue()).booleanValue()) {
                qc5Var.e0(136830861);
                zA2 = hrf.a(obj, qc5Var, 1);
                qc5Var.q(z);
            } else {
                qc5Var.e0(-53209368);
                qc5Var.q(z);
                zA2 = z;
            }
            if (zA2) {
                qc5Var.e0(-53158833);
                int i5 = 14;
                if ((i3 & 14) != 4) {
                    p73Var2 = p73Var;
                    if (!qc5Var.i(p73Var2)) {
                        z2 = z;
                    }
                    objS = qc5Var.S();
                    if (z2 || objS == j48Var) {
                        objS = new f83(p73Var2, 22);
                        qc5Var.o0(objS);
                    }
                    final ma5 ma5Var3 = ma5Var;
                    final int i6 = 1;
                    qc5 qc5Var2 = qc5Var;
                    p73Var3 = p73Var2;
                    ou6.a((ma5) objS, xse.k(-754043931, new bb5() { // from class: k0a
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj2, Object obj3) {
                            int i7 = i6;
                            iic iicVar = iic.a;
                            j48 j48Var3 = s43.a;
                            final ma5 ma5Var4 = ma5Var3;
                            final p73 p73Var4 = p73Var2;
                            Object[] objArr = 0;
                            final int i8 = 1;
                            switch (i7) {
                                case 0:
                                    Composer composer2 = (Composer) obj2;
                                    int iIntValue = ((Integer) obj3).intValue();
                                    qc5 qc5Var3 = (qc5) composer2;
                                    if (!qc5Var3.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                                        qc5Var3.Y();
                                    } else {
                                        boolean zI2 = qc5Var3.i(p73Var4) | qc5Var3.g(ma5Var4);
                                        Object objS4 = qc5Var3.S();
                                        if (zI2 || objS4 == j48Var3) {
                                            objS4 = new ma5() { // from class: i0a
                                                @Override // defpackage.ma5
                                                public final Object invoke() {
                                                    int i9 = i8;
                                                    iic iicVar2 = iic.a;
                                                    ma5 ma5Var5 = ma5Var4;
                                                    p73 p73Var5 = p73Var4;
                                                    switch (i9) {
                                                        case 0:
                                                            p73Var5.C.t.k(null, Boolean.FALSE);
                                                            ma5Var5.invoke();
                                                            break;
                                                        default:
                                                            p73Var5.C.s.k(null, Boolean.FALSE);
                                                            ma5Var5.invoke();
                                                            break;
                                                    }
                                                    return iicVar2;
                                                }
                                            };
                                            qc5Var3.o0(objS4);
                                        }
                                        mze.b((ma5) objS4, null, false, null, null, null, uve.d, qc5Var3, 805306368, 510);
                                    }
                                    break;
                                default:
                                    Composer composer3 = (Composer) obj2;
                                    int iIntValue2 = ((Integer) obj3).intValue();
                                    qc5 qc5Var4 = (qc5) composer3;
                                    if (!qc5Var4.V(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                                        qc5Var4.Y();
                                    } else {
                                        boolean zI3 = qc5Var4.i(p73Var4) | qc5Var4.g(ma5Var4);
                                        Object objS5 = qc5Var4.S();
                                        if (zI3 || objS5 == j48Var3) {
                                            final int objArr2 = objArr == true ? 1 : 0;
                                            objS5 = new ma5() { // from class: i0a
                                                @Override // defpackage.ma5
                                                public final Object invoke() {
                                                    int i9 = objArr2;
                                                    iic iicVar2 = iic.a;
                                                    ma5 ma5Var5 = ma5Var4;
                                                    p73 p73Var5 = p73Var4;
                                                    switch (i9) {
                                                        case 0:
                                                            p73Var5.C.t.k(null, Boolean.FALSE);
                                                            ma5Var5.invoke();
                                                            break;
                                                        default:
                                                            p73Var5.C.s.k(null, Boolean.FALSE);
                                                            ma5Var5.invoke();
                                                            break;
                                                    }
                                                    return iicVar2;
                                                }
                                            };
                                            qc5Var4.o0(objS5);
                                        }
                                        mze.b((ma5) objS5, null, false, null, null, null, uve.h, qc5Var4, 805306368, 510);
                                    }
                                    break;
                            }
                            return iicVar;
                        }
                    }, qc5Var), null, xse.k(-1188549529, new a73(p73Var2, i5), qc5Var), uve.j, uve.k, null, 0L, 0L, 0L, 0L, null, qc5Var2, 1772592, 16276);
                    qc5Var = qc5Var2;
                    qc5Var.q(z);
                } else {
                    p73Var2 = p73Var;
                }
                z2 = true;
                objS = qc5Var.S();
                if (z2) {
                    objS = new f83(p73Var2, 22);
                    qc5Var.o0(objS);
                } else {
                    objS = new f83(p73Var2, 22);
                    qc5Var.o0(objS);
                }
                final ma5 ma5Var4 = ma5Var;
                final int i7 = 1;
                qc5 qc5Var3 = qc5Var;
                p73Var3 = p73Var2;
                ou6.a((ma5) objS, xse.k(-754043931, new bb5() { // from class: k0a
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj2, Object obj3) {
                        int i8 = i7;
                        iic iicVar = iic.a;
                        j48 j48Var3 = s43.a;
                        final ma5 ma5Var5 = ma5Var4;
                        final p73 p73Var4 = p73Var2;
                        Object[] objArr = 0;
                        final int i9 = 1;
                        switch (i8) {
                            case 0:
                                Composer composer2 = (Composer) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                qc5 qc5Var4 = (qc5) composer2;
                                if (!qc5Var4.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    qc5Var4.Y();
                                } else {
                                    boolean zI2 = qc5Var4.i(p73Var4) | qc5Var4.g(ma5Var5);
                                    Object objS4 = qc5Var4.S();
                                    if (zI2 || objS4 == j48Var3) {
                                        objS4 = new ma5() { // from class: i0a
                                            @Override // defpackage.ma5
                                            public final Object invoke() {
                                                int i10 = i9;
                                                iic iicVar2 = iic.a;
                                                ma5 ma5Var6 = ma5Var5;
                                                p73 p73Var5 = p73Var4;
                                                switch (i10) {
                                                    case 0:
                                                        p73Var5.C.t.k(null, Boolean.FALSE);
                                                        ma5Var6.invoke();
                                                        break;
                                                    default:
                                                        p73Var5.C.s.k(null, Boolean.FALSE);
                                                        ma5Var6.invoke();
                                                        break;
                                                }
                                                return iicVar2;
                                            }
                                        };
                                        qc5Var4.o0(objS4);
                                    }
                                    mze.b((ma5) objS4, null, false, null, null, null, uve.d, qc5Var4, 805306368, 510);
                                }
                                break;
                            default:
                                Composer composer3 = (Composer) obj2;
                                int iIntValue2 = ((Integer) obj3).intValue();
                                qc5 qc5Var5 = (qc5) composer3;
                                if (!qc5Var5.V(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                                    qc5Var5.Y();
                                } else {
                                    boolean zI3 = qc5Var5.i(p73Var4) | qc5Var5.g(ma5Var5);
                                    Object objS5 = qc5Var5.S();
                                    if (zI3 || objS5 == j48Var3) {
                                        final int objArr2 = objArr == true ? 1 : 0;
                                        objS5 = new ma5() { // from class: i0a
                                            @Override // defpackage.ma5
                                            public final Object invoke() {
                                                int i10 = objArr2;
                                                iic iicVar2 = iic.a;
                                                ma5 ma5Var6 = ma5Var5;
                                                p73 p73Var5 = p73Var4;
                                                switch (i10) {
                                                    case 0:
                                                        p73Var5.C.t.k(null, Boolean.FALSE);
                                                        ma5Var6.invoke();
                                                        break;
                                                    default:
                                                        p73Var5.C.s.k(null, Boolean.FALSE);
                                                        ma5Var6.invoke();
                                                        break;
                                                }
                                                return iicVar2;
                                            }
                                        };
                                        qc5Var5.o0(objS5);
                                    }
                                    mze.b((ma5) objS5, null, false, null, null, null, uve.h, qc5Var5, 805306368, 510);
                                }
                                break;
                        }
                        return iicVar;
                    }
                }, qc5Var), null, xse.k(-1188549529, new a73(p73Var2, i5), qc5Var), uve.j, uve.k, null, 0L, 0L, 0L, 0L, null, qc5Var3, 1772592, 16276);
                qc5Var = qc5Var3;
                qc5Var.q(z);
            } else {
                p73Var3 = p73Var;
                qc5Var.e0(-52509197);
                qc5Var.q(z);
            }
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new a73(p73Var3, i2, 15);
        }
    }

    public static final void p(boolean z, f05 f05Var, z23 z23Var, Composer composer, int i2) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-100184508);
        int i3 = 2;
        int i4 = i2 | (qc5Var.h(z) ? 4 : 2) | (qc5Var.g(f05Var) ? 32 : 16);
        if (qc5Var.V(i4 & 1, (i4 & 147) != 146)) {
            lq3.d(z, umf.b(m8b.c, 1.0f), f05Var != null ? cq4.b(f05Var, 2) : hq4.b, f05Var != null ? cq4.c(f05Var, 2) : ht4.b, null, xse.k(2044144236, new tl1(z23Var, i3), qc5Var), qc5Var, (i4 & 14) | 196656, 16);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new f02(z, f05Var, z23Var, i2, 6);
        }
    }

    public static final void q(w10 w10Var, Composer composer, int i2) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(750906237);
        int i3 = (qc5Var.i(w10Var) ? 4 : 2) | i2;
        int i4 = 1;
        if (qc5Var.V(i3 & 1, (i3 & 3) != 2)) {
            xb9 xb9Var = w10Var.J0;
            y68 y68VarB = m0f.b(xb9Var.d, qc5Var, 0);
            ub9 ub9Var = (ub9) B((ub9) y68VarB.getValue(), ((ub9) y68VarB.getValue()).a, qc5Var, 0);
            if (ub9Var == null) {
                ub9Var = (ub9) y68VarB.getValue();
            }
            boolean z = ((ub9) y68VarB.getValue()).a;
            uk3 uk3Var = t18.a;
            rib ribVarE = t18.e();
            Object objS = qc5Var.S();
            int i5 = 5;
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                objS = new pg9(i5);
                qc5Var.o0(objS);
            }
            hq4 hq4VarG = cq4.g(ribVarE, (Function1) objS);
            rib ribVarE2 = t18.e();
            Object objS2 = qc5Var.S();
            if (objS2 == j48Var) {
                objS2 = new pg9(i5);
                qc5Var.o0(objS2);
            }
            lq3.d(z, null, hq4VarG, cq4.h(ribVarE2, (Function1) objS2), null, xse.k(1818366885, new sq2(i4, ub9Var, xb9Var), qc5Var), qc5Var, 196608, 18);
            if (((ub9) y68VarB.getValue()).a) {
                qc5Var.e0(66413507);
                boolean z2 = !((ub9) y68VarB.getValue()).c;
                boolean zI = qc5Var.i(xb9Var);
                Object objS3 = qc5Var.S();
                if (zI || objS3 == j48Var) {
                    objS3 = new e0a(xb9Var, 0);
                    qc5Var.o0(objS3);
                }
                fte.a(z2, (ma5) objS3, qc5Var, 0, 0);
            } else {
                qc5Var.e0(2058885989);
            }
            qc5Var.q(false);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new xy(w10Var, i2, 13);
        }
    }

    public static final void r(final mz9 mz9Var, final w10 w10Var, bb5 bb5Var, Composer composer, int i2) {
        qc5 qc5Var;
        bb5 bb5Var2;
        long jA;
        zkb zkbVar;
        p73 p73Var;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(323431677);
        int i3 = i2 | (qc5Var2.i(mz9Var) ? 4 : 2) | (qc5Var2.i(w10Var) ? 32 : 16) | 384;
        if (qc5Var2.V(i3 & 1, (i3 & 147) != 146)) {
            final y68 y68VarB = e50.b(mz9Var.p, qc5Var2);
            y68 y68VarB2 = e50.b(mz9Var.f, qc5Var2);
            final y68 y68VarB3 = m0f.b(w10Var.o0.j, qc5Var2, 0);
            Object[] objArr = {mz9Var};
            boolean z = (i3 & 14) == 4 || qc5Var2.i(mz9Var);
            Object objS = qc5Var2.S();
            j48 j48Var = s43.a;
            if (z || objS == j48Var) {
                objS = new fn7(mz9Var, 18);
                qc5Var2.o0(objS);
            }
            v3f.a(objArr, true, (ma5) objS, qc5Var2, 48, 0);
            y68 y68VarB4 = m0f.b((am9) w10Var.t0.f, qc5Var2, 0);
            boolean z2 = (i3 & 112) == 32 || qc5Var2.g(w10Var);
            Object objS2 = qc5Var2.S();
            if (z2 || objS2 == j48Var) {
                objS2 = new rda(w10Var.o0, w10Var.q0, null, new iz1(y68VarB4, 10), null, null, w10Var.a1.b, on7.n.a(), 364);
                qc5Var2.o0(objS2);
            }
            rda rdaVar = (rda) objS2;
            c9c c9cVar = (c9c) ((cy2) y68VarB3.getValue()).b.a.get("surfaceScreen");
            if (c9cVar != null) {
                y68 y68Var = azc.a;
                jA = lf5.a(c9cVar, azc.b(qv2.b, qv2.e));
            } else {
                jA = qv2.e;
            }
            final Context context = (Context) qc5Var2.k(AndroidCompositionLocals_androidKt.b);
            final f05 f05VarA = A((cy2) y68VarB3.getValue(), "screen-crossfade");
            final f05 f05VarA2 = A((cy2) y68VarB3.getValue(), "splash-dissolve");
            boolean z3 = (((uz9) y68VarB.getValue()) instanceof pz9) && ((ek8) y68VarB2.getValue()) != null;
            ek8 ek8Var = (ek8) y68VarB2.getValue();
            Map map = ek8.A;
            final ek8 ek8Var2 = (ek8) B(ek8Var, z3, qc5Var2, 8);
            final long j2 = jA;
            final v1b v1bVar = mz9Var.d;
            boolean z4 = rg6.d((uz9) y68VarB.getValue(), rz9.a) && v1bVar != null;
            final v1b v1bVar2 = (v1b) B(v1bVar, z4, qc5Var2, 8);
            if (v1bVar == null || (p73Var = v1bVar.d) == null || (zkbVar = p73Var.e) == null) {
                zkbVar = b;
            }
            final y68 y68VarB5 = e50.b(zkbVar, qc5Var2);
            final boolean z5 = z4;
            boolean zF = qc5Var2.f(((Number) m0f.b(w10Var.F, qc5Var2, 0).getValue()).longValue());
            Object objS3 = qc5Var2.S();
            if (zF || objS3 == j48Var) {
                objS3 = Double.valueOf(w10Var.k());
                qc5Var2.o0(objS3);
            }
            double dDoubleValue = ((Number) objS3).doubleValue();
            g gVar = sd6.a;
            pc6 pc6VarA = pc6.a((pc6) qc5Var2.k(gVar), null, null, null, false, false, false, null, null, w10Var.C1, false, null, null, null, false, false, false, 0.0d, null, null, null, null, 0.0d, 0.0d, null, dDoubleValue, 0.0d, w10Var.a1, false, p, null, -1409287169);
            we9[] we9VarArr = {pf6.d.a(rdaVar), gVar.a(pc6VarA), sd6.c.a(sd6.h(pc6VarA))};
            final boolean z6 = z3;
            bb5 bb5Var3 = new bb5() { // from class: yz9
                /* JADX WARN: Code duplicated, block: B:24:0x010f  */
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    boolean z7;
                    Composer composer2 = (Composer) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    qc5 qc5Var3 = (qc5) composer2;
                    if (qc5Var3.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                        uz4 uz4Var = m8b.c;
                        ep5 ep5Var = cjf.a;
                        long j3 = j2;
                        Modifier modifierB = dmd.b(uz4Var, j3, ep5Var);
                        js7 js7VarC = my0.c(mm5.a, false);
                        int iHashCode = Long.hashCode(qc5Var3.T);
                        gx8 gx8VarM = qc5Var3.m();
                        Modifier modifierF = gjf.f(qc5Var3, modifierB);
                        m43.r.getClass();
                        f63 f63Var = l43.b;
                        qc5Var3.i0();
                        if (qc5Var3.S) {
                            qc5Var3.l(f63Var);
                        } else {
                            qc5Var3.r0();
                        }
                        bjf.j(l43.f, qc5Var3, js7VarC);
                        bjf.j(l43.e, qc5Var3, gx8VarM);
                        bjf.j(l43.g, qc5Var3, Integer.valueOf(iHashCode));
                        bjf.i(qc5Var3, l43.h);
                        bjf.j(l43.d, qc5Var3, modifierF);
                        r08 r08Var = r08.b;
                        Modifier modifierB2 = umf.b(r08Var, 0.0f);
                        hq4 hq4Var = hq4.b;
                        f05 f05Var = f05VarA;
                        ht4 ht4VarC = cq4.c(f05Var, 2);
                        ek8 ek8Var3 = ek8Var2;
                        w10 w10Var2 = w10Var;
                        lq3.d(z6, modifierB2, hq4Var, ht4VarC, null, xse.k(1119398303, new sq2(13, ek8Var3, w10Var2), qc5Var3), qc5Var3, 196656, 16);
                        Modifier modifierB3 = umf.b(r08Var, 1.0f);
                        ht4 ht4VarC2 = cq4.c(f05Var, 2);
                        z23 z23VarK = xse.k(-746393912, new f21(6, v1bVar2, w10Var2, y68VarB3), qc5Var3);
                        boolean z8 = z5;
                        lq3.d(z8, modifierB3, hq4Var, ht4VarC2, null, z23VarK, qc5Var3, 196656, 16);
                        y68 y68Var2 = y68VarB;
                        uz9 uz9Var = (uz9) y68Var2.getValue();
                        Object objS4 = qc5Var3.S();
                        j48 j48Var2 = s43.a;
                        if (objS4 == j48Var2) {
                            objS4 = new uz9[1];
                            qc5Var3.o0(objS4);
                        }
                        uz9[] uz9VarArr = (uz9[]) objS4;
                        uz9 uz9Var2 = uz9VarArr[0];
                        boolean zI = qc5Var3.i(uz9VarArr) | qc5Var3.i(uz9Var);
                        Object objS5 = qc5Var3.S();
                        if (zI || objS5 == j48Var2) {
                            objS5 = new wr9(5, uz9VarArr, uz9Var);
                            qc5Var3.o0(objS5);
                        }
                        xze.j((ma5) objS5, qc5Var3);
                        boolean zG = qc5Var3.g(uz9Var);
                        Object objS6 = qc5Var3.S();
                        if (zG || objS6 == j48Var2) {
                            if (uz9Var2 == null) {
                                objS6 = null;
                            } else {
                                rz9 rz9Var = rz9.a;
                                if (uz9Var2.equals(rz9Var) != rg6.d(uz9Var, rz9Var)) {
                                    objS6 = f05Var;
                                } else {
                                    sz9 sz9Var = sz9.a;
                                    if (uz9Var2.equals(sz9Var) != rg6.d(uz9Var, sz9Var)) {
                                        objS6 = f05VarA2;
                                    } else {
                                        objS6 = null;
                                    }
                                }
                            }
                            qc5Var3.o0(objS6);
                        }
                        f05 f05Var2 = (f05) objS6;
                        boolean zD = rg6.d((uz9) y68Var2.getValue(), nz9.a);
                        v1b v1bVar3 = v1bVar;
                        mz9 mz9Var2 = mz9Var;
                        i1a.p(zD, f05Var2, xse.k(-1946681151, new ig(23, w10Var2, v1bVar3, mz9Var2), qc5Var3), qc5Var3, 384);
                        i1a.p(rg6.d((uz9) y68Var2.getValue(), tz9.a), f05Var2, xse.k(-901184150, new ig(24, w10Var2, mz9Var2, context), qc5Var3), qc5Var3, 384);
                        i1a.p(rg6.d((uz9) y68Var2.getValue(), qz9.a), f05Var2, xse.k(-1035766839, new wz9(w10Var2, mz9Var2), qc5Var3), qc5Var3, 384);
                        if (z8 && v1bVar3 != null && ((h73) y68VarB5.getValue()).j) {
                            qc5Var3.e0(-1127967614);
                            qc5Var3.c0(102161824, v1bVar3);
                            Modifier modifierB4 = umf.b(r08Var, 5.0f);
                            boolean zI2 = qc5Var3.i(v1bVar3);
                            Object objS7 = qc5Var3.S();
                            if (zI2 || objS7 == j48Var2) {
                                z7 = false;
                                objS7 = new a0a(v1bVar3, 0);
                                qc5Var3.o0(objS7);
                            } else {
                                z7 = false;
                            }
                            i1a.i(j3, f05Var, modifierB4, (ma5) objS7, qc5Var3, 384);
                            qc5Var3 = qc5Var3;
                            qc5Var3.q(z7);
                            qc5Var3.q(z7);
                        } else {
                            qc5Var3.e0(-1127620693);
                            qc5Var3.q(false);
                        }
                        qc5Var3.q(true);
                    } else {
                        qc5Var3.Y();
                    }
                    return iic.a;
                }
            };
            qc5Var = qc5Var2;
            jjf.b(we9VarArr, xse.k(-261926851, bb5Var3, qc5Var), qc5Var, 48);
            bb5Var2 = uve.a;
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
            bb5Var2 = bb5Var;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new ig(mz9Var, w10Var, bb5Var2, i2, 22);
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:0x02d9 A[PHI: r6
      0x02d9: PHI (r6v64 androidx.compose.ui.Modifier) = (r6v19 androidx.compose.ui.Modifier), (r6v20 androidx.compose.ui.Modifier) binds: [B:125:0x02d7, B:365:0x02d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:127:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:130:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:133:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:136:0x0303  */
    /* JADX WARN: Code duplicated, block: B:139:0x031e A[LOOP:5: B:134:0x02fd->B:139:0x031e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:143:0x0328  */
    /* JADX WARN: Code duplicated, block: B:146:0x0332  */
    /* JADX WARN: Code duplicated, block: B:149:0x033f  */
    /* JADX WARN: Code duplicated, block: B:152:0x034d  */
    /* JADX WARN: Code duplicated, block: B:155:0x0366 A[LOOP:1: B:150:0x0343->B:155:0x0366, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:159:0x0370  */
    /* JADX WARN: Code duplicated, block: B:162:0x037d  */
    /* JADX WARN: Code duplicated, block: B:165:0x0399 A[LOOP:2: B:160:0x0374->B:165:0x0399, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:168:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:174:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:180:0x03de  */
    /* JADX WARN: Code duplicated, block: B:183:0x0417  */
    /* JADX WARN: Code duplicated, block: B:184:0x041b  */
    /* JADX WARN: Code duplicated, block: B:190:0x0449  */
    /* JADX WARN: Code duplicated, block: B:197:0x0459  */
    /* JADX WARN: Code duplicated, block: B:200:0x0468  */
    /* JADX WARN: Code duplicated, block: B:201:0x046b  */
    /* JADX WARN: Code duplicated, block: B:204:0x048f  */
    /* JADX WARN: Code duplicated, block: B:205:0x0493  */
    /* JADX WARN: Code duplicated, block: B:209:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:213:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:215:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:217:0x0505  */
    /* JADX WARN: Code duplicated, block: B:218:0x0507  */
    /* JADX WARN: Code duplicated, block: B:224:0x052c  */
    /* JADX WARN: Code duplicated, block: B:230:0x0536  */
    /* JADX WARN: Code duplicated, block: B:240:0x0582  */
    /* JADX WARN: Code duplicated, block: B:242:0x058a  */
    /* JADX WARN: Code duplicated, block: B:244:0x059a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:245:0x059c  */
    /* JADX WARN: Code duplicated, block: B:247:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:249:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:251:0x05d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:252:0x05db  */
    /* JADX WARN: Code duplicated, block: B:254:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:256:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:257:0x060b  */
    /* JADX WARN: Code duplicated, block: B:260:0x0650  */
    /* JADX WARN: Code duplicated, block: B:261:0x0654  */
    /* JADX WARN: Code duplicated, block: B:267:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:277:0x070f  */
    /* JADX WARN: Code duplicated, block: B:279:0x0726  */
    /* JADX WARN: Code duplicated, block: B:291:0x0760  */
    /* JADX WARN: Code duplicated, block: B:296:0x076b  */
    /* JADX WARN: Code duplicated, block: B:299:0x0772  */
    /* JADX WARN: Code duplicated, block: B:302:0x0782  */
    /* JADX WARN: Code duplicated, block: B:305:0x078e  */
    /* JADX WARN: Code duplicated, block: B:306:0x079e  */
    /* JADX WARN: Code duplicated, block: B:310:0x07b2  */
    /* JADX WARN: Code duplicated, block: B:315:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:318:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:322:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:328:0x07f8  */
    /* JADX WARN: Code duplicated, block: B:330:0x07fc  */
    /* JADX WARN: Code duplicated, block: B:332:0x0801  */
    /* JADX WARN: Code duplicated, block: B:338:0x080e  */
    /* JADX WARN: Code duplicated, block: B:342:0x0831  */
    /* JADX WARN: Code duplicated, block: B:348:0x083f  */
    /* JADX WARN: Code duplicated, block: B:355:0x036d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:356:0x036b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:357:0x036b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:0x0363 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:0x039e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x03a2 A[EDGE_INSN: B:360:0x03a2->B:167:0x03a2 BREAK  A[LOOP:2: B:160:0x0374->B:165:0x0399], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x06f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:362:0x06f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:0x02d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:0x02f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:367:0x02f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:368:0x031b A[SYNTHETIC] */
    public static final void s(lha lhaVar, List list, boolean z, Function1 function1, tc6 tc6Var, Map map, Function1 function2, z23 z23Var, Composer composer, int i2) {
        qc5 qc5Var;
        Object obj;
        int i3;
        y68 y68Var;
        y68 y68Var2;
        List list2;
        yr yrVar;
        qc5 qc5Var2;
        y68 y68Var3;
        Modifier modifier;
        Modifier modifierE;
        ListIterator listIterator;
        wn5 wn5Var;
        fha fhaVar;
        Modifier modifier2;
        Iterator it;
        ListIterator listIterator2;
        boolean z2;
        boolean z3;
        long j2;
        Modifier modifierB;
        boolean zH;
        y68 y68Var4;
        Object objS;
        yr yrVar2;
        f63 f63Var;
        boolean z4;
        boolean z5;
        boolean z6;
        yr yrVar3;
        Modifier modifier3;
        boolean z7;
        fs0 fs0Var;
        boolean zH2;
        Object objS2;
        ListIterator listIterator3;
        int i4;
        wn5 wn5Var2;
        boolean z8;
        int i5;
        yr yrVar4;
        Object objS3;
        boolean z9;
        boolean z10;
        Object objS4;
        xh3 xh3Var;
        ya8 navigationEventDispatcher;
        Object objS5;
        boolean z11;
        Object obj2;
        yjb yjbVar;
        boolean zI;
        Object objS6;
        boolean z12;
        boolean zI2;
        Object objS7;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean zI3;
        Object objS8;
        qc5 qc5Var3;
        Object next;
        int i6;
        fha fhaVar2;
        boolean z16;
        boolean zD;
        boolean zD2;
        boolean z17;
        boolean z18;
        int i7;
        r08 r08Var;
        yr yrVar5;
        int i8;
        yr yrVar6;
        boolean z19;
        Modifier modifierE2;
        boolean zI4;
        Object objS9;
        boolean zI5;
        Object objS10;
        f63 f63Var2;
        boolean z20;
        boolean zH3;
        Object objS11;
        boolean z21;
        String str;
        fha fhaVar3;
        ListIterator listIterator4;
        wn5 wn5Var3;
        Object next2;
        ListIterator listIterator5;
        Iterator it2;
        fha fhaVar4;
        ListIterator listIterator6;
        wn5 wn5Var4;
        Iterator it3;
        String str2;
        ListIterator listIterator7;
        fs0 fs0Var2 = mm5.a;
        qc5 qc5Var4 = (qc5) composer;
        qc5Var4.g0(-1706612832);
        int i9 = i2 | (qc5Var4.i(lhaVar) ? 4 : 2) | (qc5Var4.g(list) ? 32 : 16) | (qc5Var4.h(z) ? 256 : 128) | (qc5Var4.i(function1) ? 2048 : 1024) | (qc5Var4.i(tc6Var) ? 16384 : 8192) | (qc5Var4.g(map) ? 131072 : 65536) | (qc5Var4.i(function2) ? 1048576 : 524288);
        if (qc5Var4.V(i9 & 1, (4793491 & i9) != 4793490)) {
            Object objS12 = qc5Var4.S();
            j48 j48Var = s43.a;
            if (objS12 == j48Var) {
                obj = objS12;
                SnapshotStateList snapshotStateList = new SnapshotStateList();
                snapshotStateList.addAll(list);
                qc5Var4.o0(snapshotStateList);
                obj = snapshotStateList;
            }
            obj = objS12;
            SnapshotStateList snapshotStateList2 = (SnapshotStateList) obj;
            Object objS13 = qc5Var4.S();
            if (objS13 == j48Var) {
                objS13 = j.f(null);
                qc5Var4.o0(objS13);
            }
            y68 y68Var5 = (y68) objS13;
            Object objS14 = qc5Var4.S();
            if (objS14 == j48Var) {
                objS14 = j.f(null);
                qc5Var4.o0(objS14);
            }
            y68 y68Var6 = (y68) objS14;
            Object objS15 = qc5Var4.S();
            if (objS15 == j48Var) {
                objS15 = j.f(null);
                qc5Var4.o0(objS15);
            }
            y68 y68Var7 = (y68) objS15;
            y68 y68VarG = j.g(list, qc5Var4);
            Object objS16 = qc5Var4.S();
            if (objS16 == j48Var) {
                objS16 = j.f(Boolean.FALSE);
                qc5Var4.o0(objS16);
            }
            y68 y68Var8 = (y68) objS16;
            Object objS17 = qc5Var4.S();
            if (objS17 == j48Var) {
                objS17 = j.f(Boolean.FALSE);
                qc5Var4.o0(objS17);
            }
            y68 y68Var9 = (y68) objS17;
            Object objS18 = qc5Var4.S();
            if (objS18 == j48Var) {
                objS18 = j.f(Boolean.FALSE);
                qc5Var4.o0(objS18);
            }
            y68 y68Var10 = (y68) objS18;
            Object objS19 = qc5Var4.S();
            if (objS19 == j48Var) {
                objS19 = j.f(null);
                qc5Var4.o0(objS19);
            }
            y68 y68Var11 = (y68) objS19;
            Object objS20 = qc5Var4.S();
            if (objS20 == j48Var) {
                objS20 = yl3.a(0.0f);
                qc5Var4.o0(objS20);
            }
            yr yrVar7 = (yr) objS20;
            Object objS21 = qc5Var4.S();
            if (objS21 == j48Var) {
                objS21 = yl3.a(0.0f);
                qc5Var4.o0(objS21);
            }
            yr yrVar8 = (yr) objS21;
            Object objS22 = qc5Var4.S();
            if (objS22 == j48Var) {
                objS22 = j.f(cjf.a);
                qc5Var4.o0(objS22);
            }
            y68 y68Var12 = (y68) objS22;
            View view = (View) qc5Var4.k(AndroidCompositionLocals_androidKt.f);
            int i10 = i9 & 112;
            boolean z22 = i10 == 32;
            int i11 = i9 & 14;
            boolean zI6 = z22 | (i11 == 4 || qc5Var4.i(lhaVar)) | qc5Var4.i(yrVar8) | qc5Var4.i(yrVar7);
            Object objS23 = qc5Var4.S();
            if (zI6 || objS23 == j48Var) {
                qc5 qc5Var5 = qc5Var4;
                i3 = i11;
                y68Var = y68Var7;
                f1a f1aVar = new f1a(snapshotStateList2, list, yrVar8, lhaVar, yrVar7, y68Var6, y68Var, y68Var5, y68Var11, y68Var8, y68Var10, null);
                y68Var2 = y68Var8;
                snapshotStateList2 = snapshotStateList2;
                list2 = list;
                yrVar = yrVar7;
                qc5Var5.o0(f1aVar);
                objS23 = f1aVar;
                qc5Var2 = qc5Var5;
            } else {
                qc5Var2 = qc5Var4;
                y68Var2 = y68Var8;
                i3 = i11;
                y68Var = y68Var7;
                list2 = list;
                yrVar = yrVar7;
            }
            xze.f((bb5) objS23, qc5Var2, list2);
            boolean z23 = ((pc6) qc5Var2.k(sd6.a)).d;
            fha fhaVar5 = (fha) jv2.X(list2);
            String str3 = fhaVar5 != null ? fhaVar5.a : null;
            int iK = kv2.k(snapshotStateList2);
            boolean z24 = (((String) y68Var5.getValue()) == null && ((String) y68Var6.getValue()) == null) ? false : true;
            String str4 = (String) y68Var6.getValue();
            r08 r08Var2 = r08.b;
            if (str4 == null || !((Boolean) y68Var10.getValue()).booleanValue()) {
                y68Var3 = y68Var;
                if (((String) y68Var6.getValue()) == null) {
                    if (((String) y68Var5.getValue()) != null) {
                        qc5Var2.e0(622717634);
                        boolean zI7 = qc5Var2.i(yrVar);
                        Object objS24 = qc5Var2.S();
                        if (zI7 || objS24 == j48Var) {
                            objS24 = new bv1(yrVar, 11);
                            qc5Var2.o0(objS24);
                        }
                        ma5 ma5Var = (ma5) objS24;
                        ma5Var.getClass();
                        modifierE = w2f.e(r08Var2, new qv0(23, ma5Var));
                        qc5Var2.q(false);
                    } else {
                        qc5Var2.e0(622719368);
                        qc5Var2.q(false);
                        modifier = r08Var2;
                    }
                    if (snapshotStateList2.isEmpty()) {
                        modifier2 = modifier;
                        if (!list.isEmpty()) {
                            it2 = list.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    fhaVar4 = (fha) it2.next();
                                    if (snapshotStateList2.isEmpty()) {
                                        listIterator6 = snapshotStateList2.listIterator();
                                        while (true) {
                                            wn5Var4 = (wn5) listIterator6;
                                            if (wn5Var4.hasNext()) {
                                                it3 = it2;
                                                str2 = ((fha) wn5Var4.next()).a;
                                                listIterator7 = listIterator6;
                                                if (rg6.d(str2, fhaVar4.a)) {
                                                    it2 = it3;
                                                } else {
                                                    listIterator6 = listIterator7;
                                                    it2 = it3;
                                                }
                                            }
                                        }
                                    }
                                    z2 = true;
                                }
                            }
                        }
                        z2 = false;
                    } else {
                        listIterator = snapshotStateList2.listIterator();
                        while (true) {
                            wn5Var = (wn5) listIterator;
                            if (wn5Var.hasNext()) {
                                fhaVar = (fha) wn5Var.next();
                                if (list.isEmpty()) {
                                    it = list.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            listIterator2 = listIterator;
                                            modifier = modifier;
                                            if (rg6.d(((fha) it.next()).a, fhaVar.a)) {
                                                listIterator = listIterator2;
                                            } else {
                                                listIterator = listIterator2;
                                            }
                                        }
                                    }
                                }
                                modifier2 = modifier;
                            } else {
                                modifier2 = modifier;
                                if (!list.isEmpty()) {
                                    it2 = list.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            fhaVar4 = (fha) it2.next();
                                            if (snapshotStateList2.isEmpty()) {
                                                listIterator6 = snapshotStateList2.listIterator();
                                                while (true) {
                                                    wn5Var4 = (wn5) listIterator6;
                                                    if (wn5Var4.hasNext()) {
                                                        it3 = it2;
                                                        str2 = ((fha) wn5Var4.next()).a;
                                                        listIterator7 = listIterator6;
                                                        if (rg6.d(str2, fhaVar4.a)) {
                                                            it2 = it3;
                                                        } else {
                                                            listIterator6 = listIterator7;
                                                            it2 = it3;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                z2 = false;
                            }
                            z2 = true;
                        }
                    }
                    if (z24) {
                        listIterator4 = snapshotStateList2.listIterator();
                        while (true) {
                            wn5Var3 = (wn5) listIterator4;
                            if (wn5Var3.hasNext()) {
                                z3 = z2;
                                next2 = null;
                                break;
                            }
                            next2 = wn5Var3.next();
                            listIterator5 = listIterator4;
                            z3 = z2;
                            if (rg6.d(((fha) next2).a, (String) y68Var11.getValue())) {
                                break;
                            }
                            listIterator4 = listIterator5;
                            z2 = z3;
                        }
                        j2 = ((qv2) function2.invoke(next2)).a;
                    } else {
                        z3 = z2;
                        j2 = qv2.j;
                    }
                    uz4 uz4Var = m8b.c;
                    if (!z24 || z3) {
                        modifierB = acf.b(r08Var2);
                    } else {
                        modifierB = r08Var2;
                    }
                    Modifier modifierE3 = uz4Var.e(modifierB);
                    zH = qc5Var2.h(z24) | qc5Var2.f(j2);
                    y68Var4 = y68Var2;
                    objS = qc5Var2.S();
                    if (zH || objS == j48Var) {
                        objS = new nz1(1, j2, z24);
                        qc5Var2.o0(objS);
                    }
                    Modifier modifierB2 = xye.b(modifierE3, (Function1) objS);
                    js7 js7VarC = my0.c(fs0Var2, false);
                    yr yrVar9 = yrVar;
                    int iHashCode = Long.hashCode(qc5Var2.T);
                    gx8 gx8VarM = qc5Var2.m();
                    Modifier modifierF = gjf.f(qc5Var2, modifierB2);
                    m43.r.getClass();
                    yrVar2 = yrVar9;
                    f63Var = l43.b;
                    qc5Var2.i0();
                    if (qc5Var2.S) {
                        qc5Var2.l(f63Var);
                    } else {
                        qc5Var2.r0();
                    }
                    nr nrVar = l43.f;
                    bjf.j(nrVar, qc5Var2, js7VarC);
                    nr nrVar2 = l43.e;
                    bjf.j(nrVar2, qc5Var2, gx8VarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    nr nrVar3 = l43.g;
                    bjf.j(nrVar3, qc5Var2, numValueOf);
                    e43 e43Var = l43.h;
                    bjf.i(qc5Var2, e43Var);
                    z4 = z24;
                    nr nrVar4 = l43.d;
                    bjf.j(nrVar4, qc5Var2, modifierF);
                    if (z4 || ((String) y68Var11.getValue()) != null) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (!snapshotStateList2.isEmpty() || z5) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    yrVar3 = yrVar8;
                    Modifier modifierC = o7f.c(uz4Var, new n0a(z6));
                    if (z5) {
                        modifier3 = modifier2;
                    } else {
                        modifier3 = r08Var2;
                    }
                    Modifier modifierE4 = modifierC.e(modifier3);
                    js7 js7VarC2 = my0.c(fs0Var2, false);
                    z7 = z5;
                    int iHashCode2 = Long.hashCode(qc5Var2.T);
                    gx8 gx8VarM2 = qc5Var2.m();
                    Modifier modifierF2 = gjf.f(qc5Var2, modifierE4);
                    qc5Var2.i0();
                    fs0Var = fs0Var2;
                    if (qc5Var2.S) {
                        qc5Var2.l(f63Var);
                    } else {
                        qc5Var2.r0();
                    }
                    bjf.j(nrVar, qc5Var2, js7VarC2);
                    bjf.j(nrVar2, qc5Var2, gx8VarM2);
                    ih1.o(iHashCode2, qc5Var2, nrVar3, qc5Var2, e43Var);
                    bjf.j(nrVar4, qc5Var2, modifierF2);
                    zH2 = qc5Var2.h(z23) | qc5Var2.g(str3) | qc5Var2.h(z7);
                    objS2 = qc5Var2.S();
                    if (zH2 || objS2 == j48Var) {
                        objS2 = new up(str3, z23, z7);
                        qc5Var2.o0(objS2);
                    }
                    sd6.a((Function1) objS2, xse.k(496644890, new kf6(z23Var, 11), qc5Var2), qc5Var2, 48);
                    qc5Var2.q(true);
                    qc5Var2.e0(-1402399147);
                    listIterator3 = snapshotStateList2.listIterator();
                    i4 = 0;
                    while (true) {
                        wn5Var2 = (wn5) listIterator3;
                        if (wn5Var2.hasNext()) {
                            z8 = false;
                            i5 = 9;
                            yrVar4 = yrVar3;
                            qc5Var2.q(false);
                            if (!z4 || z3) {
                                qc5Var2.e0(-1402347752);
                                Modifier modifierB3 = umf.b(m8b.c, snapshotStateList2.size());
                                objS3 = qc5Var2.S();
                                if (objS3 == j48Var) {
                                    objS3 = lx1.i;
                                    qc5Var2.o0(objS3);
                                }
                                z8 = false;
                                my0.a(wtb.a(modifierB3, iic.a, (PointerInputEventHandler) objS3), qc5Var2, 0);
                            } else {
                                qc5Var2.e0(-523028548);
                            }
                            qc5Var2.q(z8);
                            qc5Var2.q(true);
                            if (!z3 || ((String) y68Var5.getValue()) != null || ((Boolean) y68Var4.getValue()).booleanValue() || ((Boolean) y68Var9.getValue()).booleanValue()) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if (z || list.isEmpty()) {
                                z10 = false;
                            } else {
                                z10 = true;
                            }
                            objS4 = qc5Var2.S();
                            if (objS4 == j48Var) {
                                objS4 = xze.n(qc5Var2);
                                qc5Var2.o0(objS4);
                            }
                            xh3Var = (xh3) objS4;
                            za8 za8VarA = gf7.a(qc5Var2);
                            navigationEventDispatcher = za8VarA != null ? za8VarA.getNavigationEventDispatcher() : null;
                            objS5 = qc5Var2.S();
                            if (objS5 == j48Var) {
                                yjb yjbVar2 = new yjb();
                                yjbVar2.a = cb8.b;
                                z11 = false;
                                yjbVar2.b = false;
                                qc5Var2.o0(yjbVar2);
                                obj2 = yjbVar2;
                            } else {
                                z11 = false;
                                obj2 = objS5;
                            }
                            yjbVar = (yjb) obj2;
                            zI = qc5Var2.i(navigationEventDispatcher) | qc5Var2.i(yjbVar);
                            objS6 = qc5Var2.S();
                            if (zI || objS6 == j48Var) {
                                objS6 = new iq8(18, navigationEventDispatcher, yjbVar);
                                qc5Var2.o0(objS6);
                            }
                            xze.c(navigationEventDispatcher, (Function1) objS6, qc5Var2);
                            if (z || !z9) {
                                z12 = z11;
                            } else {
                                z12 = true;
                            }
                            if (z12) {
                                yjbVar.d = true;
                                yjbVar.f(true);
                            }
                            zI2 = qc5Var2.i(yjbVar) | qc5Var2.h(z12);
                            objS7 = qc5Var2.S();
                            if (zI2 || objS7 == j48Var) {
                                objS7 = new iy1(yjbVar, z12, i5);
                                qc5Var2.o0(objS7);
                            }
                            xze.j((ma5) objS7, qc5Var2);
                            if (z10 || z9) {
                                z13 = z11;
                            } else {
                                z13 = true;
                            }
                            if (i10 != 32) {
                                z14 = z11;
                            } else {
                                z14 = true;
                            }
                            if (i3 != 4 || qc5Var2.i(lhaVar)) {
                                z15 = true;
                            } else {
                                z15 = z11;
                            }
                            zI3 = z14 | z15 | qc5Var2.i(view) | qc5Var2.g(y68VarG) | qc5Var2.i(yrVar4) | qc5Var2.i(xh3Var) | ((i9 & 7168) != 2048 ? z11 : true);
                            objS8 = qc5Var2.S();
                            if (!zI3 || objS8 == j48Var) {
                                g1a g1aVar = new g1a(list, lhaVar, view, xh3Var, function1, y68Var12, y68Var10, y68Var6, y68Var11, y68VarG, yrVar4, y68Var3, y68Var9, y68Var4, null);
                                qc5 qc5Var6 = qc5Var2;
                                qc5Var6.o0(g1aVar);
                                objS8 = g1aVar;
                                qc5Var3 = qc5Var6;
                            } else {
                                qc5Var3 = qc5Var2;
                            }
                            grf.a(z13, (bb5) objS8, qc5Var3, 0, 0);
                            qc5Var = qc5Var3;
                            break;
                        }
                        next = wn5Var2.next();
                        i6 = i4 + 1;
                        if (i4 >= 0) {
                            kv2.s();
                            throw null;
                        }
                        fhaVar2 = (fha) next;
                        String str5 = fhaVar2.a;
                        qc5Var2.c0(688914239, str5);
                        if (i4 == iK) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        zD = rg6.d(str5, (String) y68Var6.getValue());
                        zD2 = rg6.d(str5, (String) y68Var5.getValue());
                        if (z4 || !rg6.d(str5, (String) y68Var11.getValue())) {
                            z17 = false;
                        } else {
                            z17 = true;
                        }
                        if (!z16 || zD || z17) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        i7 = 12;
                        if (zD || !((Boolean) y68Var10.getValue()).booleanValue()) {
                            r08Var = r08Var2;
                            yrVar5 = yrVar3;
                            if (zD) {
                                qc5Var2.e0(688927796);
                                zI5 = qc5Var2.i(yrVar5);
                                objS10 = qc5Var2.S();
                                if (zI5 || objS10 == j48Var) {
                                    objS10 = new bv1(yrVar5, 13);
                                    qc5Var2.o0(objS10);
                                }
                                ma5 ma5Var2 = (ma5) objS10;
                                e3b e3bVar = (e3b) y68Var12.getValue();
                                ma5Var2.getClass();
                                i8 = iK;
                                modifierE2 = w2f.e(r08Var, new lta(i7, ma5Var2, e3bVar));
                                z19 = false;
                                qc5Var2.q(false);
                                yrVar6 = yrVar2;
                            } else {
                                i8 = iK;
                                if (zD2) {
                                    qc5Var2.e0(688931685);
                                    yrVar6 = yrVar2;
                                    zI4 = qc5Var2.i(yrVar6);
                                    objS9 = qc5Var2.S();
                                    if (zI4 || objS9 == j48Var) {
                                        objS9 = new bv1(yrVar6, 14);
                                        qc5Var2.o0(objS9);
                                    }
                                    ma5 ma5Var3 = (ma5) objS9;
                                    ma5Var3.getClass();
                                    modifierE2 = w2f.e(r08Var, new qv0(25, ma5Var3));
                                    z19 = false;
                                    qc5Var2.q(false);
                                } else {
                                    yrVar6 = yrVar2;
                                    z19 = false;
                                    if (z17) {
                                        qc5Var2.e0(688933713);
                                        qc5Var2.q(false);
                                        modifierE2 = modifier2;
                                    } else {
                                        qc5Var2.e0(688935087);
                                        qc5Var2.q(false);
                                        modifierE2 = r08Var;
                                    }
                                }
                            }
                        } else {
                            qc5Var2.e0(688925411);
                            yr yrVar10 = yrVar3;
                            boolean zI8 = qc5Var2.i(yrVar10);
                            Object objS25 = qc5Var2.S();
                            if (zI8 || objS25 == j48Var) {
                                objS25 = new bv1(yrVar10, 12);
                                qc5Var2.o0(objS25);
                            }
                            ma5 ma5Var4 = (ma5) objS25;
                            ma5Var4.getClass();
                            qv0 qv0Var = new qv0(24, ma5Var4);
                            r08 r08Var3 = r08Var2;
                            Modifier modifierE5 = w2f.e(r08Var3, qv0Var);
                            z19 = false;
                            qc5Var2.q(false);
                            i8 = iK;
                            modifierE2 = modifierE5;
                            r08Var = r08Var3;
                            yrVar6 = yrVar2;
                            yrVar5 = yrVar10;
                        }
                        Modifier modifierE6 = o7f.c(umf.b(m8b.c, i4), new n0a(z18)).e(modifierE2);
                        fs0 fs0Var3 = fs0Var;
                        js7 js7VarC3 = my0.c(fs0Var3, z19);
                        r08 r08Var4 = r08Var;
                        int iHashCode3 = Long.hashCode(qc5Var2.T);
                        gx8 gx8VarM3 = qc5Var2.m();
                        Modifier modifierF3 = gjf.f(qc5Var2, modifierE6);
                        m43.r.getClass();
                        f63Var2 = l43.b;
                        qc5Var2.i0();
                        ListIterator listIterator8 = listIterator3;
                        if (qc5Var2.S) {
                            qc5Var2.l(f63Var2);
                        } else {
                            qc5Var2.r0();
                        }
                        bjf.j(l43.f, qc5Var2, js7VarC3);
                        bjf.j(l43.e, qc5Var2, gx8VarM3);
                        bjf.j(l43.g, qc5Var2, Integer.valueOf(iHashCode3));
                        bjf.i(qc5Var2, l43.h);
                        bjf.j(l43.d, qc5Var2, modifierF3);
                        z20 = z4;
                        zH3 = qc5Var2.h(z23) | qc5Var2.i(fhaVar2) | qc5Var2.g(str3) | qc5Var2.h(z20) | qc5Var2.h(z18);
                        objS11 = qc5Var2.S();
                        if (!zH3 || objS11 == j48Var) {
                            z21 = z23;
                            str = str3;
                            fhaVar3 = fhaVar2;
                            z4 = z20;
                            objS11 = new y63(z21, fhaVar3, str, z4, z18);
                            qc5Var2.o0(objS11);
                        } else {
                            z21 = z23;
                            str = str3;
                            fhaVar3 = fhaVar2;
                            z4 = z20;
                        }
                        sd6.a((Function1) objS11, xse.k(447400870, new gg(lhaVar, fhaVar3, tc6Var, map, 18), qc5Var2), qc5Var2, 48);
                        qc5Var2.q(true);
                        qc5Var2.q(false);
                        yrVar2 = yrVar6;
                        fs0Var = fs0Var3;
                        z23 = z21;
                        str3 = str;
                        iK = i8;
                        listIterator3 = listIterator8;
                        i4 = i6;
                        yrVar3 = yrVar5;
                        r08Var2 = r08Var4;
                    }
                } else {
                    qc5Var2.e0(622714118);
                    boolean zI9 = qc5Var2.i(yrVar8);
                    Object objS26 = qc5Var2.S();
                    if (zI9 || objS26 == j48Var) {
                        objS26 = new bv1(yrVar8, 10);
                        qc5Var2.o0(objS26);
                    }
                    ma5 ma5Var5 = (ma5) objS26;
                    ma5Var5.getClass();
                    modifierE = w2f.e(r08Var2, new qv0(22, ma5Var5));
                    qc5Var2.q(false);
                }
            } else {
                qc5Var2.e0(622711682);
                boolean zI10 = qc5Var2.i(yrVar8);
                Object objS27 = qc5Var2.S();
                if (zI10 || objS27 == j48Var) {
                    objS27 = new bv1(yrVar8, 9);
                    qc5Var2.o0(objS27);
                }
                ma5 ma5Var6 = (ma5) objS27;
                ma5Var6.getClass();
                y68Var3 = y68Var;
                modifierE = w2f.e(r08Var2, new qv0(21, ma5Var6));
                qc5Var2.q(false);
            }
            modifier = modifierE;
            if (snapshotStateList2.isEmpty()) {
                modifier2 = modifier;
                if (!list.isEmpty()) {
                    it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            fhaVar4 = (fha) it2.next();
                            if (snapshotStateList2.isEmpty()) {
                                listIterator6 = snapshotStateList2.listIterator();
                                while (true) {
                                    wn5Var4 = (wn5) listIterator6;
                                    if (wn5Var4.hasNext()) {
                                        it3 = it2;
                                        str2 = ((fha) wn5Var4.next()).a;
                                        listIterator7 = listIterator6;
                                        if (rg6.d(str2, fhaVar4.a)) {
                                            it2 = it3;
                                        } else {
                                            listIterator6 = listIterator7;
                                            it2 = it3;
                                        }
                                    }
                                }
                            }
                            z2 = true;
                        }
                    }
                }
                z2 = false;
            } else {
                listIterator = snapshotStateList2.listIterator();
                while (true) {
                    wn5Var = (wn5) listIterator;
                    if (wn5Var.hasNext()) {
                        fhaVar = (fha) wn5Var.next();
                        if (list.isEmpty()) {
                            it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    listIterator2 = listIterator;
                                    modifier = modifier;
                                    if (rg6.d(((fha) it.next()).a, fhaVar.a)) {
                                        listIterator = listIterator2;
                                    } else {
                                        listIterator = listIterator2;
                                    }
                                }
                            }
                        }
                        modifier2 = modifier;
                    } else {
                        modifier2 = modifier;
                        if (!list.isEmpty()) {
                            it2 = list.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    fhaVar4 = (fha) it2.next();
                                    if (snapshotStateList2.isEmpty()) {
                                        listIterator6 = snapshotStateList2.listIterator();
                                        while (true) {
                                            wn5Var4 = (wn5) listIterator6;
                                            if (wn5Var4.hasNext()) {
                                                it3 = it2;
                                                str2 = ((fha) wn5Var4.next()).a;
                                                listIterator7 = listIterator6;
                                                if (rg6.d(str2, fhaVar4.a)) {
                                                    it2 = it3;
                                                } else {
                                                    listIterator6 = listIterator7;
                                                    it2 = it3;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        z2 = false;
                    }
                    z2 = true;
                }
            }
            if (z24) {
                listIterator4 = snapshotStateList2.listIterator();
                while (true) {
                    wn5Var3 = (wn5) listIterator4;
                    if (wn5Var3.hasNext()) {
                        z3 = z2;
                        next2 = null;
                        break;
                    }
                    next2 = wn5Var3.next();
                    listIterator5 = listIterator4;
                    z3 = z2;
                    if (rg6.d(((fha) next2).a, (String) y68Var11.getValue())) {
                        break;
                        break;
                    } else {
                        listIterator4 = listIterator5;
                        z2 = z3;
                    }
                }
                j2 = ((qv2) function2.invoke(next2)).a;
            } else {
                z3 = z2;
                j2 = qv2.j;
            }
            uz4 uz4Var2 = m8b.c;
            if (z24) {
                modifierB = acf.b(r08Var2);
            } else {
                modifierB = acf.b(r08Var2);
            }
            Modifier modifierE7 = uz4Var2.e(modifierB);
            zH = qc5Var2.h(z24) | qc5Var2.f(j2);
            y68Var4 = y68Var2;
            objS = qc5Var2.S();
            if (zH) {
                objS = new nz1(1, j2, z24);
                qc5Var2.o0(objS);
            } else {
                objS = new nz1(1, j2, z24);
                qc5Var2.o0(objS);
            }
            Modifier modifierB4 = xye.b(modifierE7, (Function1) objS);
            js7 js7VarC4 = my0.c(fs0Var2, false);
            yr yrVar11 = yrVar;
            int iHashCode4 = Long.hashCode(qc5Var2.T);
            gx8 gx8VarM4 = qc5Var2.m();
            Modifier modifierF4 = gjf.f(qc5Var2, modifierB4);
            m43.r.getClass();
            yrVar2 = yrVar11;
            f63Var = l43.b;
            qc5Var2.i0();
            if (qc5Var2.S) {
                qc5Var2.l(f63Var);
            } else {
                qc5Var2.r0();
            }
            nr nrVar5 = l43.f;
            bjf.j(nrVar5, qc5Var2, js7VarC4);
            nr nrVar6 = l43.e;
            bjf.j(nrVar6, qc5Var2, gx8VarM4);
            Integer numValueOf2 = Integer.valueOf(iHashCode4);
            nr nrVar7 = l43.g;
            bjf.j(nrVar7, qc5Var2, numValueOf2);
            e43 e43Var2 = l43.h;
            bjf.i(qc5Var2, e43Var2);
            z4 = z24;
            nr nrVar8 = l43.d;
            bjf.j(nrVar8, qc5Var2, modifierF4);
            if (z4) {
                z5 = false;
            } else {
                z5 = false;
            }
            if (snapshotStateList2.isEmpty()) {
                z6 = true;
            } else {
                z6 = true;
            }
            yrVar3 = yrVar8;
            Modifier modifierC2 = o7f.c(uz4Var2, new n0a(z6));
            if (z5) {
                modifier3 = modifier2;
            } else {
                modifier3 = r08Var2;
            }
            Modifier modifierE8 = modifierC2.e(modifier3);
            js7 js7VarC5 = my0.c(fs0Var2, false);
            z7 = z5;
            int iHashCode5 = Long.hashCode(qc5Var2.T);
            gx8 gx8VarM5 = qc5Var2.m();
            Modifier modifierF5 = gjf.f(qc5Var2, modifierE8);
            qc5Var2.i0();
            fs0Var = fs0Var2;
            if (qc5Var2.S) {
                qc5Var2.l(f63Var);
            } else {
                qc5Var2.r0();
            }
            bjf.j(nrVar5, qc5Var2, js7VarC5);
            bjf.j(nrVar6, qc5Var2, gx8VarM5);
            ih1.o(iHashCode5, qc5Var2, nrVar7, qc5Var2, e43Var2);
            bjf.j(nrVar8, qc5Var2, modifierF5);
            zH2 = qc5Var2.h(z23) | qc5Var2.g(str3) | qc5Var2.h(z7);
            objS2 = qc5Var2.S();
            if (zH2) {
                objS2 = new up(str3, z23, z7);
                qc5Var2.o0(objS2);
            } else {
                objS2 = new up(str3, z23, z7);
                qc5Var2.o0(objS2);
            }
            sd6.a((Function1) objS2, xse.k(496644890, new kf6(z23Var, 11), qc5Var2), qc5Var2, 48);
            qc5Var2.q(true);
            qc5Var2.e0(-1402399147);
            listIterator3 = snapshotStateList2.listIterator();
            i4 = 0;
            while (true) {
                wn5Var2 = (wn5) listIterator3;
                if (wn5Var2.hasNext()) {
                    z8 = false;
                    i5 = 9;
                    yrVar4 = yrVar3;
                    qc5Var2.q(false);
                    if (z4) {
                        qc5Var2.e0(-1402347752);
                        Modifier modifierB5 = umf.b(m8b.c, snapshotStateList2.size());
                        objS3 = qc5Var2.S();
                        if (objS3 == j48Var) {
                            objS3 = lx1.i;
                            qc5Var2.o0(objS3);
                        }
                        z8 = false;
                        my0.a(wtb.a(modifierB5, iic.a, (PointerInputEventHandler) objS3), qc5Var2, 0);
                    } else {
                        qc5Var2.e0(-1402347752);
                        Modifier modifierB6 = umf.b(m8b.c, snapshotStateList2.size());
                        objS3 = qc5Var2.S();
                        if (objS3 == j48Var) {
                            objS3 = lx1.i;
                            qc5Var2.o0(objS3);
                        }
                        z8 = false;
                        my0.a(wtb.a(modifierB6, iic.a, (PointerInputEventHandler) objS3), qc5Var2, 0);
                    }
                    qc5Var2.q(z8);
                    qc5Var2.q(true);
                    if (z3) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (z) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    objS4 = qc5Var2.S();
                    if (objS4 == j48Var) {
                        objS4 = xze.n(qc5Var2);
                        qc5Var2.o0(objS4);
                    }
                    xh3Var = (xh3) objS4;
                    za8 za8VarA2 = gf7.a(qc5Var2);
                    navigationEventDispatcher = za8VarA2 != null ? za8VarA2.getNavigationEventDispatcher() : null;
                    objS5 = qc5Var2.S();
                    if (objS5 == j48Var) {
                        yjb yjbVar3 = new yjb();
                        yjbVar3.a = cb8.b;
                        z11 = false;
                        yjbVar3.b = false;
                        qc5Var2.o0(yjbVar3);
                        obj2 = yjbVar3;
                    } else {
                        z11 = false;
                        obj2 = objS5;
                    }
                    yjbVar = (yjb) obj2;
                    zI = qc5Var2.i(navigationEventDispatcher) | qc5Var2.i(yjbVar);
                    objS6 = qc5Var2.S();
                    if (zI) {
                        objS6 = new iq8(18, navigationEventDispatcher, yjbVar);
                        qc5Var2.o0(objS6);
                    } else {
                        objS6 = new iq8(18, navigationEventDispatcher, yjbVar);
                        qc5Var2.o0(objS6);
                    }
                    xze.c(navigationEventDispatcher, (Function1) objS6, qc5Var2);
                    if (z) {
                        z12 = z11;
                    } else {
                        z12 = z11;
                    }
                    if (z12) {
                        yjbVar.d = true;
                        yjbVar.f(true);
                    }
                    zI2 = qc5Var2.i(yjbVar) | qc5Var2.h(z12);
                    objS7 = qc5Var2.S();
                    if (zI2) {
                        objS7 = new iy1(yjbVar, z12, i5);
                        qc5Var2.o0(objS7);
                    } else {
                        objS7 = new iy1(yjbVar, z12, i5);
                        qc5Var2.o0(objS7);
                    }
                    xze.j((ma5) objS7, qc5Var2);
                    if (z10) {
                        z13 = z11;
                    } else {
                        z13 = z11;
                    }
                    if (i10 != 32) {
                        z14 = z11;
                    } else {
                        z14 = true;
                    }
                    if (i3 != 4) {
                        z15 = true;
                    } else {
                        z15 = true;
                    }
                    zI3 = z14 | z15 | qc5Var2.i(view) | qc5Var2.g(y68VarG) | qc5Var2.i(yrVar4) | qc5Var2.i(xh3Var) | ((i9 & 7168) != 2048 ? z11 : true);
                    objS8 = qc5Var2.S();
                    if (zI3) {
                        g1a g1aVar2 = new g1a(list, lhaVar, view, xh3Var, function1, y68Var12, y68Var10, y68Var6, y68Var11, y68VarG, yrVar4, y68Var3, y68Var9, y68Var4, null);
                        qc5 qc5Var7 = qc5Var2;
                        qc5Var7.o0(g1aVar2);
                        objS8 = g1aVar2;
                        qc5Var3 = qc5Var7;
                    } else {
                        g1a g1aVar3 = new g1a(list, lhaVar, view, xh3Var, function1, y68Var12, y68Var10, y68Var6, y68Var11, y68VarG, yrVar4, y68Var3, y68Var9, y68Var4, null);
                        qc5 qc5Var8 = qc5Var2;
                        qc5Var8.o0(g1aVar3);
                        objS8 = g1aVar3;
                        qc5Var3 = qc5Var8;
                    }
                    grf.a(z13, (bb5) objS8, qc5Var3, 0, 0);
                    qc5Var = qc5Var3;
                    break;
                }
                next = wn5Var2.next();
                i6 = i4 + 1;
                if (i4 >= 0) {
                    kv2.s();
                    throw null;
                }
                fhaVar2 = (fha) next;
                String str6 = fhaVar2.a;
                qc5Var2.c0(688914239, str6);
                if (i4 == iK) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                zD = rg6.d(str6, (String) y68Var6.getValue());
                zD2 = rg6.d(str6, (String) y68Var5.getValue());
                if (z4) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (z16) {
                    z18 = true;
                } else {
                    z18 = true;
                }
                i7 = 12;
                if (zD) {
                    r08Var = r08Var2;
                    yrVar5 = yrVar3;
                    if (zD) {
                        qc5Var2.e0(688927796);
                        zI5 = qc5Var2.i(yrVar5);
                        objS10 = qc5Var2.S();
                        if (zI5) {
                            objS10 = new bv1(yrVar5, 13);
                            qc5Var2.o0(objS10);
                        } else {
                            objS10 = new bv1(yrVar5, 13);
                            qc5Var2.o0(objS10);
                        }
                        ma5 ma5Var7 = (ma5) objS10;
                        e3b e3bVar2 = (e3b) y68Var12.getValue();
                        ma5Var7.getClass();
                        i8 = iK;
                        modifierE2 = w2f.e(r08Var, new lta(i7, ma5Var7, e3bVar2));
                        z19 = false;
                        qc5Var2.q(false);
                        yrVar6 = yrVar2;
                    } else {
                        i8 = iK;
                        if (zD2) {
                            qc5Var2.e0(688931685);
                            yrVar6 = yrVar2;
                            zI4 = qc5Var2.i(yrVar6);
                            objS9 = qc5Var2.S();
                            if (zI4) {
                                objS9 = new bv1(yrVar6, 14);
                                qc5Var2.o0(objS9);
                            } else {
                                objS9 = new bv1(yrVar6, 14);
                                qc5Var2.o0(objS9);
                            }
                            ma5 ma5Var8 = (ma5) objS9;
                            ma5Var8.getClass();
                            modifierE2 = w2f.e(r08Var, new qv0(25, ma5Var8));
                            z19 = false;
                            qc5Var2.q(false);
                        } else {
                            yrVar6 = yrVar2;
                            z19 = false;
                            if (z17) {
                                qc5Var2.e0(688933713);
                                qc5Var2.q(false);
                                modifierE2 = modifier2;
                            } else {
                                qc5Var2.e0(688935087);
                                qc5Var2.q(false);
                                modifierE2 = r08Var;
                            }
                        }
                    }
                } else {
                    r08Var = r08Var2;
                    yrVar5 = yrVar3;
                    if (zD) {
                        qc5Var2.e0(688927796);
                        zI5 = qc5Var2.i(yrVar5);
                        objS10 = qc5Var2.S();
                        if (zI5) {
                            objS10 = new bv1(yrVar5, 13);
                            qc5Var2.o0(objS10);
                        } else {
                            objS10 = new bv1(yrVar5, 13);
                            qc5Var2.o0(objS10);
                        }
                        ma5 ma5Var9 = (ma5) objS10;
                        e3b e3bVar3 = (e3b) y68Var12.getValue();
                        ma5Var9.getClass();
                        i8 = iK;
                        modifierE2 = w2f.e(r08Var, new lta(i7, ma5Var9, e3bVar3));
                        z19 = false;
                        qc5Var2.q(false);
                        yrVar6 = yrVar2;
                    } else {
                        i8 = iK;
                        if (zD2) {
                            qc5Var2.e0(688931685);
                            yrVar6 = yrVar2;
                            zI4 = qc5Var2.i(yrVar6);
                            objS9 = qc5Var2.S();
                            if (zI4) {
                                objS9 = new bv1(yrVar6, 14);
                                qc5Var2.o0(objS9);
                            } else {
                                objS9 = new bv1(yrVar6, 14);
                                qc5Var2.o0(objS9);
                            }
                            ma5 ma5Var10 = (ma5) objS9;
                            ma5Var10.getClass();
                            modifierE2 = w2f.e(r08Var, new qv0(25, ma5Var10));
                            z19 = false;
                            qc5Var2.q(false);
                        } else {
                            yrVar6 = yrVar2;
                            z19 = false;
                            if (z17) {
                                qc5Var2.e0(688933713);
                                qc5Var2.q(false);
                                modifierE2 = modifier2;
                            } else {
                                qc5Var2.e0(688935087);
                                qc5Var2.q(false);
                                modifierE2 = r08Var;
                            }
                        }
                    }
                }
                Modifier modifierE9 = o7f.c(umf.b(m8b.c, i4), new n0a(z18)).e(modifierE2);
                fs0 fs0Var4 = fs0Var;
                js7 js7VarC6 = my0.c(fs0Var4, z19);
                r08 r08Var5 = r08Var;
                int iHashCode6 = Long.hashCode(qc5Var2.T);
                gx8 gx8VarM6 = qc5Var2.m();
                Modifier modifierF6 = gjf.f(qc5Var2, modifierE9);
                m43.r.getClass();
                f63Var2 = l43.b;
                qc5Var2.i0();
                ListIterator listIterator9 = listIterator3;
                if (qc5Var2.S) {
                    qc5Var2.l(f63Var2);
                } else {
                    qc5Var2.r0();
                }
                bjf.j(l43.f, qc5Var2, js7VarC6);
                bjf.j(l43.e, qc5Var2, gx8VarM6);
                bjf.j(l43.g, qc5Var2, Integer.valueOf(iHashCode6));
                bjf.i(qc5Var2, l43.h);
                bjf.j(l43.d, qc5Var2, modifierF6);
                z20 = z4;
                zH3 = qc5Var2.h(z23) | qc5Var2.i(fhaVar2) | qc5Var2.g(str3) | qc5Var2.h(z20) | qc5Var2.h(z18);
                objS11 = qc5Var2.S();
                if (zH3) {
                    z21 = z23;
                    str = str3;
                    fhaVar3 = fhaVar2;
                    z4 = z20;
                    objS11 = new y63(z21, fhaVar3, str, z4, z18);
                    qc5Var2.o0(objS11);
                } else {
                    z21 = z23;
                    str = str3;
                    fhaVar3 = fhaVar2;
                    z4 = z20;
                    objS11 = new y63(z21, fhaVar3, str, z4, z18);
                    qc5Var2.o0(objS11);
                }
                sd6.a((Function1) objS11, xse.k(447400870, new gg(lhaVar, fhaVar3, tc6Var, map, 18), qc5Var2), qc5Var2, 48);
                qc5Var2.q(true);
                qc5Var2.q(false);
                yrVar2 = yrVar6;
                fs0Var = fs0Var4;
                z23 = z21;
                str3 = str;
                iK = i8;
                listIterator3 = listIterator9;
                i4 = i6;
                yrVar3 = yrVar5;
                r08Var2 = r08Var5;
            }
        } else {
            qc5 qc5Var9 = qc5Var4;
            qc5Var9.Y();
            qc5Var = qc5Var9;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new tr1(lhaVar, list, z, function1, tc6Var, map, function2, z23Var, i2);
        }
    }

    public static final void t(lha lhaVar, hha hhaVar, final cy2 cy2Var, final tc6 tc6Var, final Map map, final boolean z, boolean z2, Function1 function1, Composer composer, int i2) {
        qc5 qc5Var;
        boolean z3;
        int iNextIndex;
        long jA;
        f05 f05VarE;
        int i3;
        int i4;
        Object obj;
        boolean z4;
        long j2;
        boolean z5;
        w28 w28Var;
        Double d2;
        w28 w28Var2;
        w28 w28Var3;
        final lha lhaVar2 = lhaVar;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(-1711393960);
        int i5 = (i2 & 6) == 0 ? ((i2 & 8) == 0 ? qc5Var2.g(lhaVar2) : qc5Var2.i(lhaVar2) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i5 |= (i2 & 64) == 0 ? qc5Var2.g(hhaVar) : qc5Var2.i(hhaVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= qc5Var2.i(cy2Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= qc5Var2.i(tc6Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= (32768 & i2) == 0 ? qc5Var2.g(map) : qc5Var2.i(map) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i5 |= qc5Var2.h(z) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i5 |= qc5Var2.h(z2) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i5 |= qc5Var2.i(function1) ? 8388608 : 4194304;
        }
        int i6 = i5;
        if (qc5Var2.V(i6 & 1, (i6 & 4793491) != 4793490)) {
            final ArrayList arrayList = hhaVar.b;
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    z3 = true;
                    a14 a14VarC = ((gha) listIterator.previous()).a.b.c(cy2Var);
                    if ((a14VarC != null ? a14VarC.a : null) == z04.Sheet) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                } else {
                    z3 = true;
                    iNextIndex = -1;
                    break;
                }
            }
            if (iNextIndex < 0) {
                iNextIndex = 0;
            }
            g9c g9cVar = cy2Var.b;
            LinkedHashMap linkedHashMap = cy2Var.c.a;
            c9c c9cVar = (c9c) g9cVar.a.get("surfaceScreen");
            if (c9cVar != null) {
                y68 y68Var = azc.a;
                jA = lf5.a(c9cVar, azc.b(qv2.b, qv2.e));
            } else {
                jA = qv2.e;
            }
            r28 r28Var = (r28) linkedHashMap.get("sheet-present");
            if (r28Var == null || (w28Var3 = (w28) r28Var.b.get("enter")) == null) {
                uk3 uk3Var = t18.a;
                f05VarE = t18.e();
            } else {
                uk3 uk3Var2 = t18.a;
                f05VarE = t18.b(w28Var3, null, 3);
            }
            f05 f05Var = f05VarE;
            f05 f05VarE2 = (r28Var == null || (w28Var2 = (w28) r28Var.b.get("exit")) == null) ? t18.e() : t18.b(w28Var2, null, 3);
            r28 r28Var2 = (r28) linkedHashMap.get("below-sheet-hide");
            long jDoubleValue = (long) (((r28Var2 == null || (w28Var = (w28) r28Var2.b.get("exit")) == null || (d2 = w28Var.b) == null) ? 0.0d : d2.doubleValue()) * 1000.0d);
            Object objS = qc5Var2.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                objS = new ArrayList();
                qc5Var2.o0(objS);
            }
            List list = (List) objS;
            Object objS2 = qc5Var2.S();
            if (objS2 == j48Var) {
                objS2 = j.c(0);
                qc5Var2.o0(objS2);
            }
            q58 q58Var = (q58) objS2;
            boolean zG = qc5Var2.g(arrayList) | qc5Var2.e(((obb) q58Var).k());
            long j3 = jA;
            Object objS3 = qc5Var2.S();
            if (zG || objS3 == j48Var) {
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    gha ghaVar = (gha) obj2;
                    if (list == null || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                i3 = size;
                                i7 = i7;
                                if (!rg6.d(((gha) it.next()).a.a, ghaVar.a.a)) {
                                    size = i3;
                                }
                            } else {
                                i3 = size;
                                int i8 = i7;
                                list.add(ghaVar);
                                i7 = i8;
                            }
                        }
                    } else {
                        i3 = size;
                        int i9 = i7;
                        list.add(ghaVar);
                        i7 = i9;
                    }
                    size = i3;
                }
                ov2.C(list, new iq8(17, arrayList, lhaVar2));
                objS3 = jv2.v0(list);
                qc5Var2.o0(objS3);
            }
            List list2 = (List) objS3;
            uz4 uz4Var = m8b.c;
            js7 js7VarC = my0.c(mm5.a, false);
            f05 f05Var2 = f05VarE2;
            int iHashCode = Long.hashCode(qc5Var2.T);
            gx8 gx8VarM = qc5Var2.m();
            Modifier modifierF = gjf.f(qc5Var2, uz4Var);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var2.i0();
            if (qc5Var2.S) {
                qc5Var2.l(f63Var);
            } else {
                qc5Var2.r0();
            }
            bjf.j(l43.f, qc5Var2, js7VarC);
            bjf.j(l43.e, qc5Var2, gx8VarM);
            bjf.j(l43.g, qc5Var2, Integer.valueOf(iHashCode));
            bjf.i(qc5Var2, l43.h);
            bjf.j(l43.d, qc5Var2, modifierF);
            qc5Var2.e0(1458569458);
            int i10 = 0;
            for (Object obj3 : list2) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    kv2.s();
                    throw null;
                }
                gha ghaVar2 = (gha) obj3;
                qc5Var2.c0(1043085661, ghaVar2.a.a);
                int size2 = arrayList.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size2) {
                        i4 = i10;
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i12);
                    i12++;
                    i4 = i10;
                    if (rg6.d(((gha) obj).a.a, ghaVar2.a.a)) {
                        break;
                    } else {
                        i10 = i4;
                    }
                }
                gha ghaVar3 = (gha) obj;
                final gha ghaVar4 = ghaVar3 == null ? ghaVar2 : ghaVar3;
                String str = ghaVar4.a.a;
                int size3 = arrayList.size();
                int i13 = 0;
                int i14 = 0;
                while (true) {
                    if (i13 >= size3) {
                        i14 = -1;
                        break;
                    }
                    Object obj4 = arrayList.get(i13);
                    i13++;
                    int i15 = size3;
                    if (rg6.d(((gha) obj4).a.a, str)) {
                        break;
                    }
                    i14++;
                    size3 = i15;
                }
                boolean z6 = ghaVar3 != null ? z3 : false;
                Object objS4 = qc5Var2.S();
                if (objS4 == j48Var) {
                    lhaVar2.getClass();
                    str.getClass();
                    objS4 = new c78(Boolean.valueOf(lhaVar2.B.remove(str)));
                    qc5Var2.o0(objS4);
                }
                c78 c78Var = (c78) objS4;
                c78Var.B0(Boolean.valueOf(z6));
                boolean z7 = (z6 == 0 && c78Var.A0() && !((Boolean) ((tbb) c78Var.b).getValue()).booleanValue()) ? z3 : false;
                boolean zH = qc5Var2.h(z7) | qc5Var2.i(list) | qc5Var2.i(ghaVar2);
                List list3 = list;
                Object objS5 = qc5Var2.S();
                if (zH || objS5 == j48Var) {
                    objS5 = new bl1(z7, list3, ghaVar2, q58Var, 7);
                    qc5Var2.o0(objS5);
                }
                xze.j((ma5) objS5, qc5Var2);
                boolean z8 = (z6 == 0 || i14 >= iNextIndex) ? false : z3;
                Object objS6 = qc5Var2.S();
                if (objS6 == j48Var) {
                    objS6 = j.f(Boolean.FALSE);
                    qc5Var2.o0(objS6);
                }
                y68 y68Var2 = (y68) objS6;
                Boolean boolValueOf = Boolean.valueOf(z8);
                boolean zH2 = qc5Var2.h(z8) | qc5Var2.f(jDoubleValue);
                Object objS7 = qc5Var2.S();
                if (zH2 || objS7 == j48Var) {
                    z4 = z8;
                    j2 = jDoubleValue;
                    objS7 = new hr(z4, j2, y68Var2, (jf3) null);
                    qc5Var2.o0(objS7);
                } else {
                    z4 = z8;
                    j2 = jDoubleValue;
                }
                xze.f((bb5) objS7, qc5Var2, boolValueOf);
                boolean z9 = (z4 && ((Boolean) y68Var2.getValue()).booleanValue()) ? false : z3;
                boolean z10 = (z2 && z6 && i14 == arrayList.size() + (-1) && ghaVar4.b.isEmpty()) ? z3 : false;
                boolean zI = ((i6 & 29360128) == 8388608 ? z3 : false) | qc5Var2.i(ghaVar4);
                Object objS8 = qc5Var2.S();
                int i16 = 6;
                if (zI || objS8 == j48Var) {
                    objS8 = new wr9(i16, function1, ghaVar4);
                    qc5Var2.o0(objS8);
                }
                fte.a(z10, (ma5) objS8, qc5Var2, 0, 0);
                Modifier modifierC = o7f.c(umf.b(m8b.c, i14 >= 0 ? i14 : i4), new n0a(z9));
                Modifier modifierA = r08.b;
                if (z4) {
                    qc5Var2.e0(1043134197);
                    Object objS9 = qc5Var2.S();
                    if (objS9 == j48Var) {
                        objS9 = new pg9(i16);
                        qc5Var2.o0(objS9);
                    }
                    modifierA = sta.a(modifierA, (Function1) objS9);
                    z5 = false;
                } else {
                    z5 = false;
                    qc5Var2.e0(1043135110);
                }
                qc5Var2.q(z5);
                f05 f05Var3 = f05Var;
                final boolean z11 = z4;
                final boolean z12 = z6;
                qc5 qc5Var3 = qc5Var2;
                int i17 = iNextIndex;
                final int i18 = i14;
                final long j4 = j3;
                lq3.b(c78Var, modifierC.e(modifierA), cq4.b(f05Var, 2), cq4.c(f05Var2, 2), null, xse.k(-982382653, new Function3() { // from class: l0a
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj5, Object obj6, Object obj7) {
                        Composer composer2 = (Composer) obj6;
                        int iIntValue = ((Integer) obj7).intValue();
                        ((yt) obj5).getClass();
                        qc5 qc5Var4 = (qc5) composer2;
                        if (qc5Var4.V(iIntValue & 1, (iIntValue & 17) != 16)) {
                            nf4 nf4Var = sd6.b;
                            final boolean z13 = z12;
                            we9 we9VarA = nf4Var.a(Boolean.valueOf(!z13));
                            final int i19 = i18;
                            final long j5 = j4;
                            final cy2 cy2Var2 = cy2Var;
                            final tc6 tc6Var2 = tc6Var;
                            final gha ghaVar5 = ghaVar4;
                            final lha lhaVar3 = lhaVar2;
                            final ArrayList arrayList2 = arrayList;
                            final Map map2 = map;
                            final boolean z14 = z11;
                            final boolean z15 = z;
                            jjf.a(we9VarA, xse.k(-1009849213, new bb5() { // from class: o0a
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj8, Object obj9) {
                                    Composer composer3 = (Composer) obj8;
                                    int iIntValue2 = ((Integer) obj9).intValue();
                                    qc5 qc5Var5 = (qc5) composer3;
                                    if (qc5Var5.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                        boolean z16 = z14;
                                        boolean zH3 = qc5Var5.h(z16);
                                        Object objS10 = qc5Var5.S();
                                        if (zH3 || objS10 == s43.a) {
                                            objS10 = new it1(z16, 24);
                                            qc5Var5.o0(objS10);
                                        }
                                        final gha ghaVar6 = ghaVar5;
                                        final cy2 cy2Var3 = cy2Var2;
                                        final lha lhaVar4 = lhaVar3;
                                        final boolean z17 = z15;
                                        final boolean z18 = z13;
                                        final int i20 = i19;
                                        final ArrayList arrayList3 = arrayList2;
                                        final tc6 tc6Var3 = tc6Var2;
                                        final Map map3 = map2;
                                        final long j6 = j5;
                                        sd6.a((Function1) objS10, xse.k(-1270150031, new bb5() { // from class: q0a
                                            /* JADX WARN: Code duplicated, block: B:19:0x0056  */
                                            @Override // defpackage.bb5
                                            public final Object invoke(Object obj10, Object obj11) {
                                                boolean z19;
                                                gha ghaVar7 = ghaVar6;
                                                fha fhaVar = ghaVar7.a;
                                                Composer composer4 = (Composer) obj10;
                                                int iIntValue3 = ((Integer) obj11).intValue();
                                                qc5 qc5Var6 = (qc5) composer4;
                                                if (qc5Var6.V(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                    ega egaVar = fhaVar.b;
                                                    cy2 cy2Var4 = cy2Var3;
                                                    a14 a14VarC2 = egaVar.c(cy2Var4);
                                                    lha lhaVar5 = lhaVar4;
                                                    tc6 tc6Var4 = tc6Var3;
                                                    Map map4 = map3;
                                                    if (a14VarC2 == null || !a14VarC2.g) {
                                                        qc5Var6.e0(-376398068);
                                                        z23 z23VarK = xse.k(-100864315, new s0a(ghaVar7, tc6Var4, map4, 0), qc5Var6);
                                                        Set set = lha.E;
                                                        i1a.u(lhaVar5, fhaVar, z23VarK, qc5Var6, 456);
                                                        qc5Var6.q(false);
                                                    } else {
                                                        qc5Var6.e0(-377471133);
                                                        List list4 = ghaVar7.b;
                                                        if (z17 && z18) {
                                                            if (i20 == arrayList3.size() - 1) {
                                                                z19 = true;
                                                            } else {
                                                                z19 = false;
                                                            }
                                                        } else {
                                                            z19 = false;
                                                        }
                                                        boolean zI2 = qc5Var6.i(lhaVar5);
                                                        Object objS11 = qc5Var6.S();
                                                        j48 j48Var2 = s43.a;
                                                        if (zI2 || objS11 == j48Var2) {
                                                            objS11 = new hd4(lhaVar5, 4);
                                                            qc5Var6.o0(objS11);
                                                        }
                                                        Function1 function2 = (Function1) objS11;
                                                        boolean zI3 = qc5Var6.i(ghaVar7) | qc5Var6.i(cy2Var4);
                                                        long j7 = j6;
                                                        boolean zF = qc5Var6.f(j7) | zI3;
                                                        Object objS12 = qc5Var6.S();
                                                        if (zF || objS12 == j48Var2) {
                                                            objS12 = new h1a(ghaVar7, cy2Var4, j7);
                                                            qc5Var6.o0(objS12);
                                                        }
                                                        z23 z23VarK2 = xse.k(-46394748, new gg(lhaVar5, ghaVar7, tc6Var4, map4, 19), qc5Var6);
                                                        Set set2 = lha.E;
                                                        i1a.s(lhaVar5, list4, z19, function2, tc6Var4, map4, (Function1) objS12, z23VarK2, qc5Var6, 12582920);
                                                        qc5Var6.q(false);
                                                    }
                                                } else {
                                                    qc5Var6.Y();
                                                }
                                                return iic.a;
                                            }
                                        }, qc5Var5), qc5Var5, 48);
                                    } else {
                                        qc5Var5.Y();
                                    }
                                    return iic.a;
                                }
                            }, qc5Var4), qc5Var4, 56);
                        } else {
                            qc5Var4.Y();
                        }
                        return iic.a;
                    }
                }, qc5Var3), qc5Var3, 196608, 16);
                qc5Var3.q(z5);
                lhaVar2 = lhaVar;
                j48Var = j48Var;
                qc5Var2 = qc5Var3;
                arrayList = arrayList;
                j3 = j4;
                f05Var = f05Var3;
                iNextIndex = i17;
                jDoubleValue = j2;
                i10 = i11;
                list = list3;
                q58Var = q58Var;
                z3 = true;
            }
            qc5Var = qc5Var2;
            qc5Var.q(false);
            qc5Var.q(true);
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new fv1(lhaVar, hhaVar, cy2Var, tc6Var, map, z, z2, function1, i2);
        }
    }

    public static final void u(lha lhaVar, fha fhaVar, z23 z23Var, Composer composer, int i2) {
        String str = fhaVar.a;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1868678911);
        int i3 = (qc5Var.i(lhaVar) ? 4 : 2) | i2 | (qc5Var.i(fhaVar) ? 32 : 16);
        if (qc5Var.V(i3 & 1, (i3 & 147) != 146)) {
            boolean zG = qc5Var.g(str) | ((i3 & 14) == 4 || qc5Var.g(lhaVar));
            Object objS = qc5Var.S();
            if (zG || objS == s43.a) {
                lhaVar.getClass();
                str.getClass();
                LinkedHashMap linkedHashMap = lhaVar.t;
                Object objF = linkedHashMap.get(str);
                if (objF == null) {
                    objF = j.f(null);
                    linkedHashMap.put(str, objF);
                }
                objS = (y68) objF;
                qc5Var.o0(objS);
            }
            jjf.a(mha.a.a((y68) objS), z23Var, qc5Var, 56);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new ig(lhaVar, fhaVar, z23Var, i2, 26);
        }
    }

    public static final void v(final c5b c5bVar, final boolean z, final List list, final boolean z2, final lha lhaVar, final kha khaVar, final hha hhaVar, final tc6 tc6Var, final Map map, final boolean z3, final Function1 function1, Composer composer, final int i2) {
        int i3;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1701378446);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? qc5Var.g(c5bVar) : qc5Var.i(c5bVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= qc5Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? qc5Var.g(list) : qc5Var.i(list) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= qc5Var.h(z2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (32768 & i2) == 0 ? qc5Var.g(lhaVar) : qc5Var.i(lhaVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= (i2 & 262144) == 0 ? qc5Var.g(khaVar) : qc5Var.i(khaVar) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= (2097152 & i2) == 0 ? qc5Var.g(hhaVar) : qc5Var.i(hhaVar) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= qc5Var.i(tc6Var) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i3 |= (i2 & 134217728) == 0 ? qc5Var.g(map) : qc5Var.i(map) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i3 |= qc5Var.h(z3) ? 536870912 : 268435456;
        }
        boolean z4 = false;
        if (qc5Var.V(i3 & 1, ((i3 & 306783379) == 306783378 && ((qc5Var.i(function1) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            boolean z5 = ((i3 & 112) == 32) | ((i3 & 7168) == 2048) | ((458752 & i3) == 131072 || ((i3 & 262144) != 0 && qc5Var.i(khaVar)));
            if ((i3 & 14) == 4 || ((i3 & 8) != 0 && qc5Var.i(c5bVar))) {
                z4 = true;
            }
            boolean z6 = z5 | z4;
            Object objS = qc5Var.S();
            if (z6 || objS == s43.a) {
                objS = new ve6(z, z2, khaVar, c5bVar);
                qc5Var.o0(objS);
            }
            sd6.a((Function1) objS, xse.k(-689599264, new sl1(lhaVar, list, z, z3, hhaVar, tc6Var, map, function1, c5bVar), qc5Var), qc5Var, 48);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5() { // from class: p0a
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    i1a.v(c5bVar, z, list, z2, lhaVar, khaVar, hhaVar, tc6Var, map, z3, function1, (Composer) obj, bc3.h(i2 | 1));
                    return iic.a;
                }
            };
        }
    }

    public static final void w(final c5b c5bVar, final tc6 tc6Var, Map map, boolean z, final boolean z2, Composer composer, int i2) {
        y68 y68VarB;
        mz3 mz3Var;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1564578155);
        int i3 = i2 | (qc5Var.i(c5bVar) ? 4 : 2) | (qc5Var.i(tc6Var) ? 32 : 16) | (qc5Var.g(map) ? 256 : 128) | (qc5Var.h(z) ? 2048 : 1024) | (qc5Var.h(z2) ? 16384 : 8192);
        if (qc5Var.V(i3 & 1, (i3 & 9363) != 9362)) {
            rda rdaVar = (rda) qc5Var.k(pf6.d);
            clb clbVar = (rdaVar == null || (mz3Var = rdaVar.a) == null) ? null : mz3Var.j;
            if (clbVar == null) {
                qc5Var.e0(-1362381636);
                qc5Var.q(false);
                y68VarB = null;
            } else {
                qc5Var.e0(-321042459);
                y68VarB = m0f.b(clbVar, qc5Var, 0);
                qc5Var.q(false);
            }
            final cy2 cy2Var = y68VarB != null ? (cy2) y68VarB.getValue() : null;
            final v1b v1bVar = (v1b) qc5Var.k(dha.a);
            int i4 = i3 >> 6;
            x(map, z, xse.k(481873938, new Function3() { // from class: r0a
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    cy2 cy2Var2;
                    a14 a14Var;
                    c5b c5bVar2 = c5bVar;
                    String str = c5bVar2.b;
                    Map map2 = (Map) obj;
                    Composer composer2 = (Composer) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    map2.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= (iIntValue & 8) == 0 ? ((qc5) composer2).g(map2) : ((qc5) composer2).i(map2) ? 4 : 2;
                    }
                    qc5 qc5Var2 = (qc5) composer2;
                    if (qc5Var2.V(iIntValue & 1, (iIntValue & 19) != 18)) {
                        v1b v1bVar2 = v1bVar;
                        int i5 = iIntValue;
                        tc6 tc6Var2 = tc6Var;
                        if (v1bVar2 != null && (cy2Var2 = cy2Var) != null && (a14Var = (a14) cy2Var2.d.get(str)) != null && a14Var.n) {
                            qc5Var2.e0(1725890647);
                            i1a.f(str, v1bVar2, tc6Var2, map2, qc5Var2, 64 | ((i5 << 9) & 7168));
                            qc5Var2.q(false);
                        } else if (v1bVar2 != null && str.equals("archive")) {
                            qc5Var2.e0(1726073113);
                            v5f.b(str, v1bVar2, tc6Var2, map2, qc5Var2, 64 | ((i5 << 9) & 7168));
                            qc5Var2.q(false);
                        } else if (z2) {
                            qc5Var2.e0(1726217170);
                            Map map3 = c5bVar2.c;
                            tc6Var2.getClass();
                            pf6.d(str, map3, tc6.a(tc6Var2, null, null, uda.GroupBase, 223), map2, false, c5bVar2.h, false, null, null, null, qc5Var2, (i5 << 9) & 7168, 976);
                            qc5Var2.q(false);
                        } else {
                            qc5Var2.e0(1726492016);
                            qc5Var2.q(false);
                        }
                    } else {
                        qc5Var2.Y();
                    }
                    return iic.a;
                }
            }, qc5Var), qc5Var, (i4 & 112) | (i4 & 14) | 384);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new ow1(c5bVar, tc6Var, map, z, z2, i2);
        }
    }

    public static final void x(Map map, boolean z, z23 z23Var, Composer composer, int i2) {
        int i3;
        Map mapSingletonMap;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1428651634);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? qc5Var.g(map) : qc5Var.i(map) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= qc5Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= qc5Var.i(z23Var) ? 256 : 128;
        }
        int i4 = 0;
        int i5 = 1;
        if (qc5Var.V(i3 & 1, (i3 & 147) != 146)) {
            double d2 = z ? hyb.f : 0.0d;
            boolean zC = ((i3 & 14) == 4 || ((i3 & 8) != 0 && qc5Var.g(map))) | qc5Var.c(d2);
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (zC || objS == j48Var) {
                ag6 ag6Var = (ag6) map.get("device.safe_area_bottom");
                if (ag6Var == null) {
                    objS = map;
                } else {
                    ag6 ag6Var2 = new ag6(new hk2(ag6Var, d2, 2), ag6Var.b, 4);
                    if (map.isEmpty()) {
                        mapSingletonMap = Collections.singletonMap("device.safe_area_bottom", ag6Var2);
                        mapSingletonMap.getClass();
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                        linkedHashMap.put("device.safe_area_bottom", ag6Var2);
                        mapSingletonMap = linkedHashMap;
                    }
                    objS = mapSingletonMap;
                }
                qc5Var.o0(objS);
            }
            Map map2 = (Map) objS;
            boolean zC2 = qc5Var.c(d2);
            Object objS2 = qc5Var.S();
            if (zC2 || objS2 == j48Var) {
                objS2 = new oa2(i5, d2);
                qc5Var.o0(objS2);
            }
            sd6.a((Function1) objS2, xse.k(917253472, new t0a(z23Var, map2, i4), qc5Var), qc5Var, 48);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new qp(map, z, z23Var, i2, 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:186:0x04b4  */
    public static final void y(final lha lhaVar, final kha khaVar, final hha hhaVar, final cy2 cy2Var, final tc6 tc6Var, final Map map, final int i2, final boolean z, zw9 zw9Var, Composer composer, final int i3) {
        int i4;
        tc6 tc6Var2;
        int i5;
        boolean z2;
        lha lhaVar2;
        boolean z3;
        f14 f14Var;
        long jA;
        bn4 bn4Var;
        j48 j48Var;
        boolean z4;
        boolean z5;
        String str;
        c5b c5bVar;
        Object h1aVar;
        j48 j48Var2;
        long j2;
        final cy2 cy2Var2 = cy2Var;
        final zw9 zw9Var2 = zw9Var;
        fs0 fs0Var = mm5.a;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(2046655961);
        if ((i3 & 6) == 0) {
            i4 = ((i3 & 8) == 0 ? qc5Var.g(lhaVar) : qc5Var.i(lhaVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= (i3 & 64) == 0 ? qc5Var.g(khaVar) : qc5Var.i(khaVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= (i3 & 512) == 0 ? qc5Var.g(hhaVar) : qc5Var.i(hhaVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= qc5Var.i(cy2Var2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            tc6Var2 = tc6Var;
            i4 |= qc5Var.i(tc6Var2) ? 16384 : 8192;
        } else {
            tc6Var2 = tc6Var;
        }
        if ((196608 & i3) == 0) {
            i4 |= (262144 & i3) == 0 ? qc5Var.g(map) : qc5Var.i(map) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i5 = i2;
            i4 |= qc5Var.e(i5) ? 1048576 : 524288;
        } else {
            i5 = i2;
        }
        if ((12582912 & i3) == 0) {
            z2 = z;
            i4 |= qc5Var.h(z2) ? 8388608 : 4194304;
        } else {
            z2 = z;
        }
        if ((i3 & 100663296) == 0) {
            i4 |= (i3 & 134217728) == 0 ? qc5Var.g(zw9Var2) : qc5Var.i(zw9Var2) ? 67108864 : 33554432;
        }
        int i6 = i4;
        if (qc5Var.V(i6 & 1, (i6 & 38347923) != 38347922)) {
            f14 f14Var2 = cy2Var2.e;
            g9c g9cVar = cy2Var2.b;
            if (f14Var2 == null) {
                sm9 sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    final int i7 = 0;
                    final tc6 tc6Var3 = tc6Var2;
                    final int i8 = i5;
                    final boolean z6 = z2;
                    sm9VarU.d = new bb5() { // from class: m0a
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            int i9 = i7;
                            iic iicVar = iic.a;
                            int i10 = i3;
                            switch (i9) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iH = bc3.h(i10 | 1);
                                    i1a.y(lhaVar, khaVar, hhaVar, cy2Var2, tc6Var3, map, i8, z6, zw9Var2, (Composer) obj, iH);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iH2 = bc3.h(i10 | 1);
                                    i1a.y(lhaVar, khaVar, hhaVar, cy2Var2, tc6Var3, map, i8, z6, zw9Var2, (Composer) obj, iH2);
                                    break;
                            }
                            return iicVar;
                        }
                    };
                    return;
                }
                return;
            }
            String strI = lhaVar.i();
            ArrayList arrayList = hhaVar.b;
            LinkedHashMap linkedHashMap = hhaVar.a;
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size) {
                        z3 = false;
                        break;
                    }
                    Object obj = arrayList.get(i9);
                    i9++;
                    a14 a14VarC = ((gha) obj).a.b.c(cy2Var2);
                    if ((a14VarC != null ? a14VarC.a : null) == z04.Sheet) {
                        z3 = true;
                        break;
                    }
                }
            } else {
                z3 = false;
                break;
            }
            Object objS = qc5Var.S();
            j48 j48Var3 = s43.a;
            if (objS == j48Var3) {
                objS = new LinkedHashSet();
                qc5Var.o0(objS);
            }
            Set set = (Set) objS;
            List list = lhaVar.F().c;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c5b c5bVarF0 = lhaVar.f0((String) it.next());
                if (c5bVarF0 != null) {
                    arrayList2.add(c5bVarF0);
                }
            }
            boolean zI = qc5Var.i(set) | qc5Var.i(arrayList2) | qc5Var.g(strI);
            Object objS2 = qc5Var.S();
            if (zI || objS2 == j48Var3) {
                objS2 = new fc9(3, set, arrayList2, strI);
                qc5Var.o0(objS2);
            }
            xze.j((ma5) objS2, qc5Var);
            c5b c5bVarH = lhaVar.h();
            c9c c9cVar = (c9c) g9cVar.a.get("surfaceScreen");
            if (c9cVar != null) {
                y68 y68Var = azc.a;
                f14Var = f14Var2;
                jA = lf5.a(c9cVar, azc.b(qv2.b, qv2.e));
            } else {
                f14Var = f14Var2;
                jA = qv2.e;
            }
            uz4 uz4Var = m8b.c;
            js7 js7VarC = my0.c(fs0Var, false);
            long j3 = jA;
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, uz4Var);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(l43.f, qc5Var, js7VarC);
            bjf.j(l43.e, qc5Var, gx8VarM);
            bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
            bjf.i(qc5Var, l43.h);
            bjf.j(l43.d, qc5Var, modifierF);
            qc5Var.e0(427339592);
            int size2 = arrayList2.size();
            int i10 = 0;
            while (true) {
                bn4Var = bn4.a;
                if (i10 >= size2) {
                    break;
                }
                i10++;
                c5b c5bVar2 = (c5b) arrayList2.get(i10);
                qc5Var.e0(362645647);
                String str2 = c5bVar2.a;
                boolean zEquals = str2.equals(strI);
                if (zEquals || set.contains(str2)) {
                    qc5Var.c0(427343984, str2);
                    Modifier modifierC = o7f.c(umf.b(m8b.c, zEquals ? 1.0f : 0.0f), new n0a(zEquals));
                    List list2 = bn4Var;
                    js7 js7VarC2 = my0.c(fs0Var, false);
                    ArrayList arrayList3 = arrayList2;
                    int iHashCode2 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM2 = qc5Var.m();
                    Modifier modifierF2 = gjf.f(qc5Var, modifierC);
                    m43.r.getClass();
                    f63 f63Var2 = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var2);
                    } else {
                        qc5Var.r0();
                    }
                    bjf.j(l43.f, qc5Var, js7VarC2);
                    bjf.j(l43.e, qc5Var, gx8VarM2);
                    bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode2));
                    bjf.i(qc5Var, l43.h);
                    bjf.j(l43.d, qc5Var, modifierF2);
                    List list3 = (List) linkedHashMap.get(str2);
                    if (list3 != null) {
                        list2 = list3;
                    }
                    long j4 = j3;
                    boolean zI2 = qc5Var.i(cy2Var2) | qc5Var.i(c5bVar2) | qc5Var.f(j4);
                    Object objS3 = qc5Var.S();
                    if (zI2 || objS3 == j48Var3) {
                        j48 j48Var4 = j48Var3;
                        c5bVar = c5bVar2;
                        j48Var2 = j48Var4;
                        j2 = j4;
                        h1aVar = new h1a(cy2Var2, c5bVar, j2, 0);
                        qc5Var.o0(h1aVar);
                    } else {
                        j48 j48Var5 = j48Var3;
                        c5bVar = c5bVar2;
                        h1aVar = objS3;
                        j2 = j4;
                        j48Var2 = j48Var5;
                    }
                    Set set2 = lha.E;
                    int i11 = i6 << 12;
                    int i12 = i6 << 9;
                    long j5 = j2;
                    boolean z7 = z3;
                    v(c5bVar, zEquals, list2, z7, lhaVar, khaVar, hhaVar, tc6Var, map, z, (Function1) h1aVar, qc5Var, (i11 & 3670016) | (i11 & 57344) | 32776 | (i11 & 458752) | (i12 & 29360128) | (i12 & 234881024) | ((i6 << 6) & 1879048192));
                    hh3.x(qc5Var, true, false, false);
                    cy2Var2 = cy2Var;
                    z3 = z7;
                    strI = strI;
                    set = set;
                    arrayList2 = arrayList3;
                    linkedHashMap = linkedHashMap;
                    j48Var3 = j48Var2;
                    size2 = size2;
                    f14Var = f14Var;
                    j3 = j5;
                } else {
                    qc5Var.q(false);
                }
            }
            j48 j48Var6 = j48Var3;
            List list4 = bn4Var;
            ArrayList arrayList4 = arrayList2;
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            boolean z8 = z3;
            long j6 = j3;
            f14 f14Var3 = f14Var;
            qc5Var.q(false);
            if (c5bVarH != 0) {
                String str3 = c5bVarH.a;
                qc5Var.e0(363646513);
                qc5Var.c0(427372953, str3);
                Modifier modifierB = dmd.b(umf.b(m8b.c, 1.0f), j6, cjf.a);
                js7 js7VarC3 = my0.c(fs0Var, false);
                int iHashCode3 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM3 = qc5Var.m();
                Modifier modifierF3 = gjf.f(qc5Var, modifierB);
                m43.r.getClass();
                f63 f63Var3 = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var3);
                } else {
                    qc5Var.r0();
                }
                bjf.j(l43.f, qc5Var, js7VarC3);
                bjf.j(l43.e, qc5Var, gx8VarM3);
                bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode3));
                bjf.i(qc5Var, l43.h);
                bjf.j(l43.d, qc5Var, modifierF3);
                List list5 = (List) linkedHashMap2.get(str3);
                if (list5 != null) {
                    list4 = list5;
                }
                boolean zI3 = qc5Var.i(cy2Var) | qc5Var.i(c5bVarH) | qc5Var.f(j6);
                Object objS4 = qc5Var.S();
                if (zI3 || objS4 == j48Var6) {
                    c5bVarH = c5bVarH;
                    h1a h1aVar2 = new h1a(cy2Var, c5bVarH, j6, 1);
                    qc5Var.o0(h1aVar2);
                    objS4 = h1aVar2;
                } else {
                    c5bVarH = c5bVarH;
                }
                Set set3 = lha.E;
                int i13 = i6 << 12;
                int i14 = i6 << 9;
                j48Var = j48Var6;
                v(c5bVarH, true, list4, z8, lhaVar, khaVar, hhaVar, tc6Var, map, z, (Function1) objS4, qc5Var, (i13 & 3670016) | (i13 & 57344) | 32824 | (i13 & 458752) | (i14 & 29360128) | (i14 & 234881024) | ((i6 << 6) & 1879048192));
                lhaVar2 = lhaVar;
                hh3.x(qc5Var, true, false, false);
            } else {
                lhaVar2 = lhaVar;
                j48Var = j48Var6;
                qc5Var.e0(364494115);
                qc5Var.q(false);
            }
            if (lhaVar2.E() || c5bVarH != null) {
                z4 = false;
                qc5Var.e0(365062531);
                qc5Var.q(false);
            } else {
                qc5Var.e0(364564733);
                String strI2 = lhaVar2.i();
                List list6 = lhaVar2.F().c;
                String str4 = ((kha) lhaVar2.d.a.getValue()).c;
                if (list6.contains(strI2)) {
                    str = strI2;
                } else if (list6.contains(str4)) {
                    str = str4;
                } else {
                    str = (String) jv2.P(list6);
                    if (str == null) {
                        str = strI2;
                    }
                }
                ArrayList arrayList5 = f14Var3.a;
                ArrayList arrayList6 = new ArrayList();
                int size3 = arrayList5.size();
                int i15 = 0;
                while (i15 < size3) {
                    Object obj2 = arrayList5.get(i15);
                    i15++;
                    if (((e14) obj2).b.equals("chat")) {
                        arrayList6.add(obj2);
                    }
                }
                int iD = kq7.d(kv2.d(arrayList6, 10));
                if (iD < 16) {
                    iD = 16;
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(iD);
                int size4 = arrayList6.size();
                int i16 = 0;
                while (i16 < size4) {
                    Object obj3 = arrayList6.get(i16);
                    i16++;
                    linkedHashMap3.put(((e14) obj3).a, Integer.valueOf(i2));
                }
                boolean z9 = (i6 & 14) == 4 || ((i6 & 8) != 0 && qc5Var.i(lhaVar2));
                Object objS5 = qc5Var.S();
                if (z9 || objS5 == j48Var) {
                    objS5 = new hd4(lhaVar2, 2);
                    qc5Var.o0(objS5);
                }
                hyb.c(arrayList4, str, linkedHashMap3, g9cVar, (Function1) objS5, umf.b(xy0.a.a(r08.b, mm5.X), 2.0f), qc5Var, 0);
                z4 = false;
                qc5Var.q(false);
            }
            zw9Var2 = zw9Var;
            d98 d98Var = (d98) ((tbb) ((y68) zw9Var2.b)).getValue();
            if (d98Var == null) {
                qc5Var.e0(365095359);
                qc5Var.q(z4);
                z5 = true;
            } else {
                qc5Var.e0(365095360);
                Modifier modifierB2 = umf.b(m8b.c, 3.0f);
                js7 js7VarC4 = my0.c(fs0Var, z4);
                int iHashCode4 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM4 = qc5Var.m();
                Modifier modifierF4 = gjf.f(qc5Var, modifierB2);
                m43.r.getClass();
                f63 f63Var4 = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var4);
                } else {
                    qc5Var.r0();
                }
                bjf.j(l43.f, qc5Var, js7VarC4);
                bjf.j(l43.e, qc5Var, gx8VarM4);
                bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode4));
                bjf.i(qc5Var, l43.h);
                bjf.j(l43.d, qc5Var, modifierF4);
                d98Var.a(qc5Var, 0);
                z5 = true;
                qc5Var.q(true);
                qc5Var.q(false);
            }
            qc5Var.q(z5);
        } else {
            lhaVar2 = lhaVar;
            qc5Var.Y();
        }
        sm9 sm9VarU2 = qc5Var.u();
        if (sm9VarU2 != null) {
            final int i17 = 1;
            final lha lhaVar3 = lhaVar2;
            sm9VarU2.d = new bb5() { // from class: m0a
                @Override // defpackage.bb5
                public final Object invoke(Object obj4, Object obj5) {
                    int i18 = i17;
                    iic iicVar = iic.a;
                    int i19 = i3;
                    switch (i18) {
                        case 0:
                            ((Integer) obj5).getClass();
                            int iH = bc3.h(i19 | 1);
                            i1a.y(lhaVar3, khaVar, hhaVar, cy2Var, tc6Var, map, i2, z, zw9Var2, (Composer) obj4, iH);
                            break;
                        default:
                            ((Integer) obj5).getClass();
                            int iH2 = bc3.h(i19 | 1);
                            i1a.y(lhaVar3, khaVar, hhaVar, cy2Var, tc6Var, map, i2, z, zw9Var2, (Composer) obj4, iH2);
                            break;
                    }
                    return iicVar;
                }
            };
        }
    }

    public static final long z(mz3 mz3Var, cy2 cy2Var, String str, long j2, Composer composer, int i2) {
        du9 du9Var;
        c9c c9cVar;
        w03 w03VarU = pf6.u(mz3Var, cy2Var, str, composer, i2 & 1022);
        if (w03VarU == null || (du9Var = w03VarU.d.d) == null || (c9cVar = du9Var.q) == null) {
            return j2;
        }
        y68 y68Var = azc.a;
        return lf5.a(c9cVar, azc.b(qv2.b, qv2.e));
    }
}
