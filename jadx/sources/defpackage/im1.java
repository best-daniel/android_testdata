package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class im1 implements js7 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ im1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.js7
    public final ks7 d(ls7 ls7Var, List list, long j) {
        long j2;
        int i = this.a;
        Object obj = this.b;
        boolean z = true;
        cn4 cn4Var = cn4.a;
        switch (i) {
            case 0:
                list.getClass();
                int iH = bd3.h(j);
                int iG = bd3.g(j);
                tm1 tm1Var = (tm1) obj;
                tm1Var.d = iG;
                p09 p09VarZ = ((fs7) list.get(1)).z(dd3.b(iH, iH, 0, 0, 12));
                int i2 = p09VarZ.b;
                int iMin = Math.min(tm1Var.d(ls7Var), i2);
                if (i2 != tm1Var.c || iMin != tm1Var.p) {
                    int iG2 = tm1Var.g();
                    float fK = tm1Var.b.k() - iG2;
                    int i3 = tm1Var.c;
                    boolean z2 = i3 > 0 && fK >= -0.5f;
                    int i4 = (iG2 + i2) - i3;
                    boolean z3 = iMin != tm1Var.p;
                    tm1Var.c = i2;
                    ((obb) tm1Var.q).m(i2);
                    tm1Var.p = iMin;
                    if (z2) {
                        tm1Var.l(Math.max(fK, 0.0f) + i4);
                    }
                    if (z3) {
                        tm1Var.e();
                    } else {
                        tm1Var.h();
                    }
                }
                fs7 fs7Var = (fs7) list.get(0);
                if (!((iG >= 0) & (iH >= 0))) {
                    q86.a("width and height must be >= 0");
                }
                return ls7Var.w(iH, iG, cn4Var, new sr(tm1Var, ls7Var, fs7Var.z(dd3.h(iH, iH, iG, iG)), p09VarZ, 2));
            case 1:
                list.getClass();
                long jA = bd3.a(j, 0, 0, 0, 0, 10);
                int size = list.size();
                p09[] p09VarArr = new p09[size];
                ArrayList arrayList = (ArrayList) obj;
                int iMax = 0;
                int i5 = 0;
                for (Object obj2 : list) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        kv2.s();
                        throw null;
                    }
                    fs7 fs7Var2 = (fs7) obj2;
                    if (((Boolean) ((i5 < 0 || i5 >= arrayList.size()) ? Boolean.FALSE : arrayList.get(i5))).booleanValue()) {
                        int iU = fs7Var2.u(Integer.MAX_VALUE);
                        int iH2 = bd3.h(j);
                        if (iU > iH2) {
                            iU = iH2;
                        }
                        iMax = Math.max(iMax, iU);
                    } else {
                        p09 p09VarZ2 = fs7Var2.z(jA);
                        p09VarArr[i5] = p09VarZ2;
                        iMax = Math.max(iMax, p09VarZ2.a);
                    }
                    i5 = i6;
                }
                int iD = pj1.d(iMax, bd3.j(j), bd3.h(j));
                int i7 = 0;
                for (Object obj3 : list) {
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        kv2.s();
                        throw null;
                    }
                    fs7 fs7Var3 = (fs7) obj3;
                    if (p09VarArr[i7] == null) {
                        j2 = jA;
                        p09VarArr[i7] = fs7Var3.z(bd3.a(j2, iD, iD, 0, 0, 12));
                    } else {
                        j2 = jA;
                    }
                    i7 = i8;
                    iD = iD;
                    jA = j2;
                }
                int i9 = iD;
                int i10 = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    p09 p09Var = p09VarArr[i11];
                    i10 += p09Var != null ? p09Var.b : 0;
                }
                return ls7Var.w(i9, pj1.d(i10, bd3.i(j), bd3.g(j)), cn4Var, new y1(p09VarArr, 26));
            case 2:
                list.getClass();
                fs7 fs7Var4 = (fs7) list.get(0);
                fs7 fs7Var5 = (fs7) list.get(1);
                int iZ0 = ls7Var.z0(24.0f);
                int iU2 = fs7Var4.u(Integer.MAX_VALUE);
                int iU3 = fs7Var5.u(Integer.MAX_VALUE);
                int iH3 = bd3.d(j) ? bd3.h(j) : dd3.g(iU2 + iZ0 + iU3, j);
                int iMax2 = Math.max(iH3 - iZ0, 0);
                boolean z4 = iU2 <= iU3;
                p09 p09VarZ3 = (z4 ? fs7Var4 : fs7Var5).z(dd3.b(0, iMax2 / 2, 0, 0, 13));
                if (z4) {
                    fs7Var4 = fs7Var5;
                }
                p09 p09VarZ4 = fs7Var4.z(dd3.b(0, iMax2 - p09VarZ3.a, 0, 0, 13));
                p09 p09Var2 = z4 ? p09VarZ3 : p09VarZ4;
                if (z4) {
                    p09VarZ3 = p09VarZ4;
                }
                int iF = dd3.f(Math.max(p09Var2.b, p09VarZ3.b), j);
                return ls7Var.w(iH3, iF, cn4Var, new b72(p09Var2, (es0) obj, iF, p09VarZ3, iH3));
            case 3:
                return ls7Var.w(bd3.h(j), bd3.g(j), cn4Var, new e86(14, list, this));
            case 4:
                list.getClass();
                p09[] p09VarArr2 = new p09[list.size()];
                ArrayList arrayList2 = new ArrayList();
                mo9 mo9Var = new mo9();
                mo9Var.a = bd3.j(j);
                mo9 mo9Var2 = new mo9();
                mo9Var2.a = bd3.i(j);
                int i12 = 0;
                for (Object obj4 : list) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        kv2.s();
                        throw null;
                    }
                    fs7 fs7Var6 = (fs7) obj4;
                    Object objV = pd6.v(fs7Var6.C());
                    b5d b5dVar = objV instanceof b5d ? (b5d) objV : null;
                    boolean z5 = (b5dVar == null || b5dVar.b != z || bd3.d(j)) ? false : z;
                    p09[] p09VarArr3 = p09VarArr2;
                    boolean z6 = (b5dVar == null || b5dVar.c != z || bd3.c(j)) ? false : z;
                    if (z5 || z6) {
                        arrayList2.add(Integer.valueOf(i12));
                    } else {
                        tw9 tw9Var = b5dVar != null ? b5dVar.d : null;
                        p09 p09VarZ5 = fs7Var6.z(dd3.b(0, ppb.k(tw9Var, bd3.h(j)), 0, ppb.e(tw9Var, bd3.g(j)), 5));
                        p09VarArr3[i12] = p09VarZ5;
                        mo9Var.a = Math.max(mo9Var.a, p09VarZ5.Y());
                        mo9Var2.a = Math.max(mo9Var2.a, p09VarZ5.U());
                    }
                    z = true;
                    p09VarArr2 = p09VarArr3;
                    i12 = i13;
                    obj = obj;
                }
                p09[] p09VarArr4 = p09VarArr2;
                Object obj5 = obj;
                boolean z7 = arrayList2.size() < list.size();
                Iterator it = arrayList2.iterator();
                it.getClass();
                while (it.hasNext()) {
                    Object next = it.next();
                    next.getClass();
                    int iIntValue = ((Number) next).intValue();
                    Object objV2 = pd6.v(((fs7) list.get(iIntValue)).C());
                    objV2.getClass();
                    b5d b5dVar2 = (b5d) objV2;
                    tw9 tw9Var2 = b5dVar2.d;
                    boolean z8 = z7 && b5dVar2.b && !bd3.d(j);
                    boolean z9 = z7 && b5dVar2.c && !bd3.c(j);
                    p09 p09VarZ6 = ((fs7) list.get(iIntValue)).z(dd3.a(z8 ? mo9Var.a : 0, z8 ? mo9Var.a : ppb.k(tw9Var2, bd3.h(j)), z9 ? mo9Var2.a : 0, z9 ? mo9Var2.a : ppb.e(tw9Var2, bd3.g(j))));
                    p09VarArr4[iIntValue] = p09VarZ6;
                    mo9Var.a = Math.max(mo9Var.a, p09VarZ6.Y());
                    mo9Var2.a = Math.max(mo9Var2.a, p09VarZ6.U());
                }
                return ls7Var.w(mo9Var.a, mo9Var2.a, cn4Var, new ec(p09VarArr4, (fs0) obj5, mo9Var, mo9Var2, ls7Var, 12));
            default:
                list.getClass();
                fs7 fs7Var7 = (fs7) list.get(0);
                fs7 fs7Var8 = (fs7) list.get(1);
                boolean zD = bd3.d(j);
                boolean zE = bd3.e(j);
                p09 p09VarZ7 = fs7Var8.z(dd3.a(zD ? bd3.h(j) : 0, bd3.h(j), zE ? bd3.g(j) : 0, bd3.g(j)));
                int iH4 = zD ? bd3.h(j) : p09VarZ7.a;
                int iD2 = pj1.d(p09VarZ7.b, bd3.i(j), bd3.g(j));
                if (zE) {
                    iD2 = bd3.g(j);
                }
                if (!((iH4 >= 0) & (iD2 >= 0))) {
                    q86.a("width and height must be >= 0");
                }
                p09 p09VarZ8 = fs7Var7.z(dd3.h(iH4, iH4, iD2, iD2));
                oub oubVar = (oub) obj;
                oubVar.f = iH4;
                oubVar.g = iD2;
                return ls7Var.w(iH4, iD2, cn4Var, new lta(23, p09VarZ8, p09VarZ7));
        }
    }
}
