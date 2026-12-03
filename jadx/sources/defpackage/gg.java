package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gg implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gg(wyb wybVar, String str, ma5 ma5Var, ma5 ma5Var2, int i) {
        this.a = 2;
        this.c = wybVar;
        this.b = str;
        this.d = ma5Var;
        this.e = ma5Var2;
    }

    /* JADX WARN: Code duplicated, block: B:161:0x0592  */
    /* JADX WARN: Code duplicated, block: B:162:0x0596  */
    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        f63 f63Var;
        String strJ;
        int i = this.a;
        j48 j48Var = s43.a;
        x30 x30Var = kjd.c;
        r08 r08Var = r08.b;
        int i2 = 2;
        int i3 = 1;
        iic iicVar = iic.a;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (i) {
            case 0:
                String str = (String) obj6;
                i46 i46Var = (i46) obj5;
                of3 of3Var = (of3) obj4;
                xh3 xh3Var = (xh3) obj3;
                String str2 = (String) obj;
                sf3 sf3Var = (sf3) obj2;
                str2.getClass();
                sf3Var.getClass();
                if (str != null && i46Var != null) {
                    int i4 = of3Var.b + 1;
                    of3Var.b = i4;
                    of3Var.a.put(str2, new nf3(sf3Var, i4, false));
                    wye.e(xh3Var, null, null, new kg(i46Var, str, str2, sf3Var, of3Var, of3Var.b, null), 3);
                }
                return iicVar;
            case 1:
                Modifier modifier = (Modifier) obj6;
                y68 y68Var = (y68) obj5;
                z23 z23Var = (z23) obj4;
                rq0 rq0Var = (rq0) obj3;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                qc5 qc5Var = (qc5) composer;
                if (qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Object objS = qc5Var.S();
                    if (objS == j48Var) {
                        objS = new gq(y68Var, i2);
                        qc5Var.o0(objS);
                    }
                    Modifier modifierF = paf.f(modifier, (Function1) objS);
                    js7 js7VarC = my0.c(mm5.a, true);
                    int iHashCode = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM = qc5Var.m();
                    Modifier modifierF2 = gjf.f(qc5Var, modifierF);
                    m43.r.getClass();
                    f63 f63Var2 = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var2);
                    } else {
                        qc5Var.r0();
                    }
                    bjf.j(l43.f, qc5Var, js7VarC);
                    bjf.j(l43.e, qc5Var, gx8VarM);
                    bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
                    bjf.i(qc5Var, l43.h);
                    bjf.j(l43.d, qc5Var, modifierF2);
                    z23Var.invoke(qc5Var, 0);
                    Object objS2 = qc5Var.S();
                    if (objS2 == j48Var) {
                        z = true;
                        objS2 = new iq(y68Var, 1);
                        qc5Var.o0(objS2);
                    } else {
                        z = true;
                    }
                    rq0Var.b((ma5) objS2, qc5Var, 6);
                    qc5Var.q(z);
                } else {
                    qc5Var.Y();
                }
                return iicVar;
            case 2:
                ((Integer) obj2).getClass();
                l31.b((wyb) obj5, (String) obj6, (ma5) obj4, (ma5) obj3, (Composer) obj, bc3.h(3073));
                return iicVar;
            case 3:
                xt1 xt1Var = (xt1) obj6;
                p73 p73Var = (p73) obj5;
                y68 y68Var2 = (y68) obj4;
                y68 y68Var3 = (y68) obj3;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                qc5 qc5Var2 = (qc5) composer2;
                if (qc5Var2.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    File file = xt1Var.b;
                    g9c g9cVar = ((cy2) y68Var3.getValue()).b;
                    boolean zI = qc5Var2.i(p73Var) | qc5Var2.i(xt1Var);
                    Object objS3 = qc5Var2.S();
                    if (zI || objS3 == j48Var) {
                        objS3 = new o1(25, p73Var, xt1Var);
                        qc5Var2.o0(objS3);
                    }
                    Function1 function1 = (Function1) objS3;
                    boolean zG = qc5Var2.g(y68Var2);
                    Object objS4 = qc5Var2.S();
                    if (zG || objS4 == j48Var) {
                        objS4 = new iq(y68Var2, 9);
                        qc5Var2.o0(objS4);
                    }
                    xud.a(file, g9cVar, function1, (ma5) objS4, (r28) ((cy2) y68Var3.getValue()).c.a.get("press-scale"), (r28) ((cy2) y68Var3.getValue()).c.a.get("glass-interactive"), qc5Var2, 384);
                } else {
                    qc5Var2.Y();
                }
                return iicVar;
            case 4:
                ((Integer) obj2).getClass();
                r7f.a((g9c) obj6, (r28) obj5, (r28) obj4, (ma5) obj3, (Composer) obj, bc3.h(1));
                return iicVar;
            case 5:
                m72 m72Var = (m72) obj6;
                List list = (List) obj5;
                List list2 = (List) obj4;
                z23 z23Var2 = (z23) obj3;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                qc5 qc5Var3 = (qc5) composer3;
                if (!qc5Var3.V(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    qc5Var3.Y();
                } else if (m72Var.a != l72.a || (list != null && list.isEmpty())) {
                    qc5Var3.e0(859146528);
                    Modifier modifierQ = m8b.q(r08Var, 0.0f, Float.POSITIVE_INFINITY, 1);
                    iw2 iw2VarA = hw2.a(x30Var, mm5.A1, qc5Var3, 48);
                    int iHashCode2 = Long.hashCode(qc5Var3.T);
                    gx8 gx8VarM2 = qc5Var3.m();
                    Modifier modifierF3 = gjf.f(qc5Var3, modifierQ);
                    m43.r.getClass();
                    f63Var = l43.b;
                    qc5Var3.i0();
                    if (qc5Var3.S) {
                        qc5Var3.l(f63Var);
                    } else {
                        qc5Var3.r0();
                    }
                    bjf.j(l43.f, qc5Var3, iw2VarA);
                    bjf.j(l43.e, qc5Var3, gx8VarM2);
                    bjf.j(l43.g, qc5Var3, Integer.valueOf(iHashCode2));
                    bjf.i(qc5Var3, l43.h);
                    bjf.j(l43.d, qc5Var3, modifierF3);
                    z23Var2.invoke(qc5Var3, 6);
                    qc5Var3.q(true);
                    qc5Var3.q(false);
                } else {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((n52) it.next()) instanceof c52) {
                            qc5Var3.e0(859037966);
                            ArrayList arrayList = new ArrayList(kv2.d(list2, 10));
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                n52 n52Var = ((rr9) it2.next()).a;
                                arrayList.add(Boolean.valueOf((n52Var instanceof c52) || rg6.d(n52Var, l52.a) || rg6.d(n52Var, j52.a)));
                            }
                            e72.j(arrayList, z23Var2, qc5Var3, 48);
                            qc5Var3.q(false);
                        }
                    }
                    qc5Var3.e0(859146528);
                    Modifier modifierQ2 = m8b.q(r08Var, 0.0f, Float.POSITIVE_INFINITY, 1);
                    iw2 iw2VarA2 = hw2.a(x30Var, mm5.A1, qc5Var3, 48);
                    int iHashCode3 = Long.hashCode(qc5Var3.T);
                    gx8 gx8VarM3 = qc5Var3.m();
                    Modifier modifierF4 = gjf.f(qc5Var3, modifierQ2);
                    m43.r.getClass();
                    f63Var = l43.b;
                    qc5Var3.i0();
                    if (qc5Var3.S) {
                        qc5Var3.l(f63Var);
                    } else {
                        qc5Var3.r0();
                    }
                    bjf.j(l43.f, qc5Var3, iw2VarA2);
                    bjf.j(l43.e, qc5Var3, gx8VarM3);
                    bjf.j(l43.g, qc5Var3, Integer.valueOf(iHashCode3));
                    bjf.i(qc5Var3, l43.h);
                    bjf.j(l43.d, qc5Var3, modifierF4);
                    z23Var2.invoke(qc5Var3, 6);
                    qc5Var3.q(true);
                    qc5Var3.q(false);
                }
                return iicVar;
            case 6:
                p42 p42Var = (p42) obj6;
                z23 z23Var3 = (z23) obj5;
                z23 z23Var4 = (z23) obj4;
                z23 z23Var5 = (z23) obj3;
                Composer composer4 = (Composer) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                qc5 qc5Var4 = (qc5) composer4;
                if (!qc5Var4.V(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    qc5Var4.Y();
                } else if (p42Var instanceof m42) {
                    qc5Var4.e0(75606153);
                    z23Var3.invoke(((m42) p42Var).a, qc5Var4, 8);
                    qc5Var4.q(false);
                } else if (p42Var.equals(o42.a)) {
                    qc5Var4.e0(75608390);
                    z23Var4.invoke(qc5Var4, 0);
                    qc5Var4.q(false);
                } else {
                    if (!p42Var.equals(n42.a)) {
                        throw ih1.n(qc5Var4, 75604410, false);
                    }
                    qc5Var4.e0(75610402);
                    z23Var5.invoke(qc5Var4, 0);
                    qc5Var4.q(false);
                }
                return iicVar;
            case 7:
                ((Integer) obj2).getClass();
                q8f.i((List) obj6, (fn) obj5, (f05) obj4, (g9c) obj3, (Composer) obj, bc3.h(1));
                return iicVar;
            case 8:
                ((Integer) obj2).getClass();
                q8f.a((qc2) obj6, (fn) obj5, (f05) obj4, (g9c) obj3, (Composer) obj, bc3.h(1));
                return iicVar;
            case 9:
                r72 r72Var = (r72) obj6;
                g9c g9cVar2 = (g9c) obj5;
                LinkedHashMap linkedHashMap = ((y28) obj4).a;
                ma5 ma5Var = (ma5) obj3;
                Composer composer5 = (Composer) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                qc5 qc5Var5 = (qc5) composer5;
                if (!qc5Var5.V(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    qc5Var5.Y();
                    return iicVar;
                }
                Modifier modifierK = xbf.k(m8b.d(r08Var, 1.0f), 22.0f, 24.0f - s4b.a, 22.0f, 24.0f);
                iw2 iw2VarA3 = hw2.a(x30Var, mm5.A1, qc5Var5, 0);
                int iHashCode4 = Long.hashCode(qc5Var5.T);
                gx8 gx8VarM4 = qc5Var5.m();
                Modifier modifierF5 = gjf.f(qc5Var5, modifierK);
                m43.r.getClass();
                f63 f63Var3 = l43.b;
                qc5Var5.i0();
                if (qc5Var5.S) {
                    qc5Var5.l(f63Var3);
                } else {
                    qc5Var5.r0();
                }
                nr nrVar = l43.f;
                bjf.j(nrVar, qc5Var5, iw2VarA3);
                nr nrVar2 = l43.e;
                bjf.j(nrVar2, qc5Var5, gx8VarM4);
                Integer numValueOf = Integer.valueOf(iHashCode4);
                nr nrVar3 = l43.g;
                bjf.j(nrVar3, qc5Var5, numValueOf);
                e43 e43Var = l43.h;
                bjf.i(qc5Var5, e43Var);
                nr nrVar4 = l43.d;
                bjf.j(nrVar4, qc5Var5, modifierF5);
                Modifier modifierF6 = m8b.f(m8b.d(r08Var, 1.0f), 44.0f);
                z1a z1aVarA = y1a.a(kjd.a, mm5.y1, qc5Var5, 48);
                int iHashCode5 = Long.hashCode(qc5Var5.T);
                gx8 gx8VarM5 = qc5Var5.m();
                Modifier modifierF7 = gjf.f(qc5Var5, modifierF6);
                qc5Var5.i0();
                if (qc5Var5.S) {
                    qc5Var5.l(f63Var3);
                } else {
                    qc5Var5.r0();
                }
                bjf.j(nrVar, qc5Var5, z1aVarA);
                bjf.j(nrVar2, qc5Var5, gx8VarM5);
                ih1.o(iHashCode5, qc5Var5, nrVar3, qc5Var5, e43Var);
                bjf.j(nrVar4, qc5Var5, modifierF7);
                c5c.d(ou6.W.a(), new bx6(1.0f, true), 0L, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, e72.G(20.0d, w65.d, e72.E(g9cVar2, "textPrimary", qv2.b, azc.a()), 25.0d, qc5Var5, 3126, 0), qc5Var5, 0, 24576, 114684);
                mvd.a("chat-icon-close", 22.0d, on7.e.a(), g9cVar2, (r28) linkedHashMap.get("press-scale"), (r28) linkedHashMap.get("glass-interactive"), false, true, ma5Var, qc5Var5, 12582966, 64);
                qc5Var5.q(true);
                i1f.a(qc5Var5, m8b.f(r08Var, 16.0f));
                h9f.b(r72Var, g9cVar2, qc5Var5, 0);
                qc5Var5.q(true);
                return iicVar;
            case 10:
                ((Integer) obj2).getClass();
                zk2.e((cl2) obj6, (nc6) obj5, (dm2) obj4, (y68) obj3, (Composer) obj, bc3.h(513));
                return iicVar;
            case 11:
                mh2 mh2Var = (mh2) obj6;
                dm2 dm2Var = (dm2) obj5;
                tm2 tm2Var = (tm2) obj4;
                g9c g9cVar3 = (g9c) obj3;
                Composer composer6 = (Composer) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                qc5 qc5Var6 = (qc5) composer6;
                if (qc5Var6.V(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    String strI = dm2Var.a.a.i();
                    Boolean bool = tm2Var.n;
                    nc6 nc6Var = dm2Var.a;
                    a73 a73Var = nc6Var.w;
                    m92 m92Var = nc6Var.a.g().c;
                    if (m92Var != null && m92Var.b.equals("character_pair")) {
                        Set set = lq2.l;
                        strJ = naf.j(m92Var.d);
                    } else {
                        strJ = null;
                    }
                    mx1.j(mh2Var, false, strI, bool, null, g9cVar3, a73Var, 0.0d, false, strJ, qc5Var6, 24624, 384);
                } else {
                    qc5Var6.Y();
                }
                return iicVar;
            case 12:
                ((Integer) obj2).getClass();
                zo4.b((Integer) obj6, (dqf) obj5, (wg) obj4, (Modifier) obj3, (Composer) obj, bc3.h(577));
                return iicVar;
            case 13:
                iz2 iz2Var = (iz2) obj6;
                Modifier modifier2 = (Modifier) obj5;
                df8 df8Var = (df8) obj4;
                Modifier modifier3 = (Modifier) obj3;
                Composer composer7 = (Composer) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                qc5 qc5Var7 = (qc5) composer7;
                if (qc5Var7.V(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    pd6.f(iz2Var, modifier2.e(df8Var.e), df8Var.f.e(modifier3), qc5Var7, 0, 0);
                } else {
                    qc5Var7.Y();
                }
                return iicVar;
            case 14:
                i6c i6cVar = (i6c) obj6;
                n76 n76Var = (n76) obj5;
                w5c w5cVar = (w5c) obj4;
                z23 z23Var6 = (z23) obj3;
                Composer composer8 = (Composer) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                qc5 qc5Var8 = (qc5) composer8;
                if (qc5Var8.V(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    jjf.b(new we9[]{c5c.a.a(i6cVar), k76.a.a(n76Var), x5c.a.a(w5cVar)}, z23Var6, qc5Var8, 0);
                } else {
                    qc5Var8.Y();
                }
                return iicVar;
            case 15:
                ((Integer) obj2).getClass();
                or7.b((yv2) obj6, (w3b) obj5, (yfc) obj4, (z23) obj3, (Composer) obj, bc3.h(3073));
                return iicVar;
            case 16:
                ((Integer) obj2).getClass();
                hof.a((List) obj6, (wg) obj5, (eq8) obj4, (Modifier) obj3, (Composer) obj, bc3.h(35889));
                return iicVar;
            case 17:
                c5b c5bVar = (c5b) obj6;
                String str3 = c5bVar.a;
                tc6 tc6Var = (tc6) obj5;
                Map map = (Map) obj4;
                lha lhaVar = (lha) obj3;
                Composer composer9 = (Composer) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                qc5 qc5Var9 = (qc5) composer9;
                if (qc5Var9.V(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    i1a.w(c5bVar, tc6Var, map, lhaVar.F().c.contains(str3) && !(lhaVar.I() && lhaVar.n()), !c5bVar.h || ((kha) lhaVar.d.a.getValue()).g.contains(str3), qc5Var9, 8);
                } else {
                    qc5Var9.Y();
                }
                return iicVar;
            case 18:
                lha lhaVar2 = (lha) obj6;
                fha fhaVar = (fha) obj5;
                tc6 tc6Var2 = (tc6) obj4;
                Map map2 = (Map) obj3;
                Composer composer10 = (Composer) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                qc5 qc5Var10 = (qc5) composer10;
                if (qc5Var10.V(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    z23 z23VarK = xse.k(-1843715794, new xz9(fhaVar, tc6Var2, map2, i3), qc5Var10);
                    Set set2 = lha.E;
                    i1a.u(lhaVar2, fhaVar, z23VarK, qc5Var10, 456);
                } else {
                    qc5Var10.Y();
                }
                return iicVar;
            case 19:
                lha lhaVar3 = (lha) obj6;
                gha ghaVar = (gha) obj5;
                tc6 tc6Var3 = (tc6) obj4;
                Map map3 = (Map) obj3;
                Composer composer11 = (Composer) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                qc5 qc5Var11 = (qc5) composer11;
                if (qc5Var11.V(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    fha fhaVar2 = ghaVar.a;
                    z23 z23VarK2 = xse.k(-1727230452, new s0a(ghaVar, tc6Var3, map3, i3), qc5Var11);
                    Set set3 = lha.E;
                    i1a.u(lhaVar3, fhaVar2, z23VarK2, qc5Var11, 456);
                } else {
                    qc5Var11.Y();
                }
                return iicVar;
            default:
                ((Integer) obj2).getClass();
                m1c.c((String) obj6, (i6c) obj5, (Modifier) obj4, (z80) obj3, (Composer) obj, bc3.h(4097));
                return iicVar;
        }
    }

    public /* synthetic */ gg(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ gg(Object obj, Object obj2, Object obj3, Object obj4, int i, int i2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
