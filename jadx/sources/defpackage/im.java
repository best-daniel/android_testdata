package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class im implements js7 {
    public static final im b = new im(0);
    public static final im c = new im(1);
    public static final im d = new im(2);
    public static final im e = new im(3);
    public static final im f = new im(4);
    public static final im g = new im(5);
    public static final bg3 h = new bg3(20);
    public static final im i = new im(6);
    public static final im j = new im(7);
    public static final im k = new im(8);
    public static final im l = new im(9);
    public static final im m = new im(10);
    public static final im n = new im(11);
    public static final im o = new im(12);
    public final /* synthetic */ int a;

    public /* synthetic */ im(int i2) {
        this.a = i2;
    }

    public static final void b(ArrayList arrayList, mo9 mo9Var, ls7 ls7Var, ArrayList arrayList2, ArrayList arrayList3, mo9 mo9Var2, ArrayList arrayList4, mo9 mo9Var3, mo9 mo9Var4) {
        if (!arrayList.isEmpty()) {
            mo9Var.a = ls7Var.z0(12.0f) + mo9Var.a;
        }
        arrayList.add(0, jv2.v0(arrayList2));
        arrayList3.add(Integer.valueOf(mo9Var2.a));
        arrayList4.add(Integer.valueOf(mo9Var.a));
        mo9Var.a += mo9Var2.a;
        mo9Var3.a = Math.max(mo9Var3.a, mo9Var4.a);
        arrayList2.clear();
        mo9Var4.a = 0;
        mo9Var2.a = 0;
    }

    @Override // defpackage.js7
    public final ks7 d(ls7 ls7Var, List list, long j2) {
        ArrayList arrayList;
        int i2 = this.a;
        int i3 = 5;
        Integer num = null;
        int i4 = 1;
        cn4 cn4Var = cn4.a;
        switch (i2) {
            case 0:
                ArrayList arrayList2 = new ArrayList(list.size());
                int size = list.size();
                int iJ = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < size; i6++) {
                    p09 p09VarZ = ((fs7) list.get(i6)).z(j2);
                    iJ = Math.max(iJ, p09VarZ.a);
                    i5 = Math.max(i5, p09VarZ.b);
                    arrayList2.add(p09VarZ);
                }
                if (list.isEmpty()) {
                    iJ = bd3.j(j2);
                    i5 = bd3.i(j2);
                }
                return ls7Var.w(iJ, i5, cn4Var, new hm(0, arrayList2));
            case 1:
                int iMax = 0;
                int size2 = list.size();
                if (size2 == 0) {
                    return ls7Var.w(0, 0, cn4Var, jb.G1);
                }
                if (size2 == 1) {
                    p09 p09VarZ2 = ((fs7) list.get(0)).z(j2);
                    return ls7Var.w(p09VarZ2.a, p09VarZ2.b, cn4Var, new lk(p09VarZ2, 1));
                }
                ArrayList arrayList3 = new ArrayList(list.size());
                int size3 = list.size();
                int iMax2 = 0;
                for (int i7 = 0; i7 < size3; i7++) {
                    p09 p09VarZ3 = ((fs7) list.get(i7)).z(j2);
                    iMax = Math.max(iMax, p09VarZ3.a);
                    iMax2 = Math.max(iMax2, p09VarZ3.b);
                    arrayList3.add(p09VarZ3);
                }
                return ls7Var.w(iMax, iMax2, cn4Var, new hm(1, arrayList3));
            case 2:
                ArrayList arrayList4 = new ArrayList(list.size());
                int size4 = list.size();
                for (int i8 = 0; i8 < size4; i8++) {
                    arrayList4.add(((fs7) list.get(i8)).z(j2));
                }
                return ls7Var.w(bd3.h(j2), bd3.g(j2), cn4Var, new uu(0, arrayList4));
            case 3:
                return ls7Var.w(bd3.j(j2), bd3.i(j2), cn4Var, new tq0(5));
            case 4:
                list.getClass();
                long jA = bd3.a(j2, 0, 0, 0, 0, 10);
                ArrayList arrayList5 = new ArrayList(kv2.d(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList5.add(((fs7) it.next()).z(jA));
                }
                ArrayList arrayList6 = new ArrayList();
                int size5 = arrayList5.size();
                int i9 = 0;
                while (i9 < size5) {
                    Object obj = arrayList5.get(i9);
                    i9++;
                    if (((p09) obj).a > 0) {
                        arrayList6.add(obj);
                    }
                }
                int iZ0 = ls7Var.z0(4.0f);
                int size6 = arrayList6.size();
                int i10 = 0;
                int i11 = 0;
                while (i10 < size6) {
                    Object obj2 = arrayList6.get(i10);
                    i10++;
                    i11 += ((p09) obj2).a;
                }
                int size7 = i11 - ((arrayList6.size() - 1) * iZ0);
                if (size7 < 0) {
                    size7 = 0;
                }
                Iterator it2 = arrayList6.iterator();
                if (it2.hasNext()) {
                    Integer numValueOf = Integer.valueOf(((p09) it2.next()).b);
                    while (it2.hasNext()) {
                        Integer numValueOf2 = Integer.valueOf(((p09) it2.next()).b);
                        if (numValueOf.compareTo(numValueOf2) < 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                    num = numValueOf;
                }
                int iIntValue = num != null ? num.intValue() : 0;
                return ls7Var.w(size7, iIntValue, cn4Var, new jx1(arrayList6, iIntValue, iZ0, 0));
            case 5:
                return ls7Var.w(bd3.h(j2), bd3.g(j2), cn4Var, h);
            case 6:
                return ls7Var.w(bd3.j(j2), bd3.i(j2), cn4Var, new gh5(16));
            case 7:
                list.getClass();
                return ls7Var.w(bd3.j(j2), bd3.i(j2), cn4Var, new md6(2));
            case 8:
                list.getClass();
                p09 p09VarZ4 = ((fs7) jv2.N(list)).z(dd3.b(0, 0, 0, 0, 15));
                int iH = bd3.h(j2);
                if (iH < 0) {
                    iH = 0;
                }
                int iG = bd3.g(j2);
                return ls7Var.w(iH, iG < 0 ? 0 : iG, cn4Var, new dv0(p09VarZ4, j2, 6));
            case 9:
                ArrayList arrayList7 = new ArrayList(list.size());
                int size8 = list.size();
                int iMax3 = 0;
                int iMax4 = 0;
                for (int i12 = 0; i12 < size8; i12++) {
                    p09 p09VarZ5 = ((fs7) list.get(i12)).z(j2);
                    iMax3 = Math.max(iMax3, p09VarZ5.a);
                    iMax4 = Math.max(iMax4, p09VarZ5.b);
                    arrayList7.add(p09VarZ5);
                }
                return ls7Var.w(iMax3, iMax4, cn4Var, new uu(9, arrayList7));
            case 10:
                return ls7Var.w(bd3.f(j2) ? bd3.h(j2) : 0, bd3.e(j2) ? bd3.g(j2) : 0, cn4Var, new gbb(1));
            case 11:
                list.getClass();
                float fH = bd3.h(j2);
                int iO = qr7.o(Math.min(hyb.f(ls7Var, fH, list.size()), ls7Var.k0(94.0f)));
                ArrayList arrayList8 = new ArrayList(kv2.d(list, 10));
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    fs7 fs7Var = (fs7) it3.next();
                    if (iO < 0) {
                        q86.a("width must be >= 0");
                    }
                    arrayList8.add(fs7Var.z(dd3.h(iO, iO, 0, Integer.MAX_VALUE)));
                }
                int iH2 = bd3.h(j2);
                Iterator it4 = arrayList8.iterator();
                if (it4.hasNext()) {
                    Integer numValueOf3 = Integer.valueOf(((p09) it4.next()).b);
                    while (it4.hasNext()) {
                        Integer numValueOf4 = Integer.valueOf(((p09) it4.next()).b);
                        if (numValueOf3.compareTo(numValueOf4) < 0) {
                            numValueOf3 = numValueOf4;
                        }
                    }
                    num = numValueOf3;
                }
                return ls7Var.w(iH2, num != null ? num.intValue() : 0, cn4Var, new vr1(arrayList8, fH, 4));
            case 12:
                return ls7Var.w(bd3.j(j2), bd3.i(j2), cn4Var, new ihc(i3));
            case 13:
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                mo9 mo9Var = new mo9();
                mo9 mo9Var2 = new mo9();
                ArrayList arrayList12 = new ArrayList();
                mo9 mo9Var3 = new mo9();
                cn4 cn4Var2 = cn4Var;
                mo9 mo9Var4 = new mo9();
                int size9 = list.size();
                int i13 = 0;
                while (i13 < size9) {
                    p09 p09VarZ6 = ((fs7) list.get(i13)).z(j2);
                    cn4Var2 = cn4Var2;
                    if (!arrayList12.isEmpty()) {
                        ArrayList arrayList13 = arrayList9;
                        if (ls7Var.z0(8.0f) + mo9Var3.a + p09VarZ6.a <= bd3.h(j2)) {
                            arrayList9 = arrayList13;
                        } else {
                            arrayList9 = arrayList13;
                            b(arrayList9, mo9Var2, ls7Var, arrayList12, arrayList10, mo9Var4, arrayList11, mo9Var, mo9Var3);
                        }
                    }
                    if (!arrayList12.isEmpty()) {
                        mo9Var3.a = ls7Var.z0(8.0f) + mo9Var3.a;
                    }
                    arrayList12.add(p09VarZ6);
                    mo9Var3.a += p09VarZ6.a;
                    mo9Var4.a = Math.max(mo9Var4.a, p09VarZ6.b);
                    i13++;
                    arrayList9 = arrayList9;
                }
                ArrayList arrayList14 = arrayList9;
                if (arrayList12.isEmpty()) {
                    arrayList = arrayList14;
                } else {
                    arrayList = arrayList14;
                    b(arrayList, mo9Var2, ls7Var, arrayList12, arrayList10, mo9Var4, arrayList11, mo9Var, mo9Var3);
                }
                int iMax5 = Math.max(mo9Var.a, bd3.j(j2));
                return ls7Var.w(iMax5, Math.max(mo9Var2.a, bd3.i(j2)), cn4Var2, new uh(arrayList, ls7Var, iMax5, arrayList11));
            default:
                list.getClass();
                int iZ1 = ls7Var.z0(4.0f);
                long jA2 = bd3.a(j2, 0, 0, 0, 0, 10);
                p09[] p09VarArr = new p09[list.size()];
                int iMax6 = Math.max(0, list.size() - 1) * iZ1;
                Iterator it5 = list.iterator();
                int i14 = 0;
                while (true) {
                    int i15 = i4;
                    if (!it5.hasNext()) {
                        sa6 sa6VarJ = kv2.j(list);
                        ArrayList arrayList15 = new ArrayList();
                        Iterator it6 = sa6VarJ.iterator();
                        while (((ra6) it6).d) {
                            Object next = ((xp1) it6).next();
                            if (rg6.d(j7f.d((fs7) list.get(((Number) next).intValue())), "name")) {
                                arrayList15.add(next);
                            }
                        }
                        ArrayList arrayList16 = new ArrayList(kv2.d(arrayList15, 10));
                        int size10 = arrayList15.size();
                        int i16 = 0;
                        while (i16 < size10) {
                            Object obj3 = arrayList15.get(i16);
                            i16++;
                            arrayList16.add(Integer.valueOf(((fs7) list.get(((Number) obj3).intValue())).u(bd3.g(j2))));
                        }
                        int iMax7 = Math.max(0, bd3.h(j2) - iMax6);
                        int size11 = arrayList15.size();
                        Iterator it7 = jv2.m0(kv2.j(arrayList15), new rd0(arrayList16, 2)).iterator();
                        while (it7.hasNext()) {
                            int iIntValue2 = ((Number) it7.next()).intValue();
                            p09[] p09VarArr2 = p09VarArr;
                            int iMin = Math.min(((Number) arrayList16.get(iIntValue2)).intValue(), iMax7 / size11);
                            long j3 = jA2;
                            p09VarArr2[((Number) arrayList15.get(iIntValue2)).intValue()] = ((fs7) list.get(((Number) arrayList15.get(iIntValue2)).intValue())).z(bd3.a(j3, 0, iMin, 0, 0, 13));
                            iMax7 -= iMin;
                            size11--;
                            jA2 = j3;
                            p09VarArr = p09VarArr2;
                        }
                        List listV = x40.v(p09VarArr);
                        ArrayList arrayList17 = (ArrayList) listV;
                        int size12 = arrayList17.size();
                        int i17 = 0;
                        int i18 = 0;
                        while (i18 < size12) {
                            Object obj4 = arrayList17.get(i18);
                            i18++;
                            i17 += ((p09) obj4).a;
                        }
                        int iD = pj1.d((Math.max(0, arrayList17.size() - 1) * iZ1) + i17, bd3.j(j2), bd3.h(j2));
                        Iterator it8 = arrayList17.iterator();
                        if (it8.hasNext()) {
                            Integer numValueOf5 = Integer.valueOf(((p09) it8.next()).b);
                            while (it8.hasNext()) {
                                Integer numValueOf6 = Integer.valueOf(((p09) it8.next()).b);
                                if (numValueOf5.compareTo(numValueOf6) < 0) {
                                    numValueOf5 = numValueOf6;
                                }
                            }
                            num = numValueOf5;
                        }
                        int iD2 = pj1.d(num != null ? num.intValue() : 0, bd3.i(j2), bd3.g(j2));
                        return ls7Var.w(iD, iD2, cn4Var, new xe2(listV, iD2, iZ1, i15));
                    }
                    Object next2 = it5.next();
                    int i19 = i14 + 1;
                    if (i14 < 0) {
                        kv2.s();
                        throw null;
                    }
                    fs7 fs7Var2 = (fs7) next2;
                    if (!rg6.d(j7f.d(fs7Var2), "name")) {
                        p09 p09VarZ7 = fs7Var2.z(jA2);
                        iMax6 += p09VarZ7.a;
                        p09VarArr[i14] = p09VarZ7;
                    }
                    i4 = i15;
                    i14 = i19;
                }
                break;
        }
    }
}
