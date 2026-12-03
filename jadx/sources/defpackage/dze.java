package defpackage;

import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.dokar.quickjs.binding.JsObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.UByteArray;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dze {
    public static final void a(lha lhaVar, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1350962490);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var.g(lhaVar) : qc5Var.i(lhaVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (qc5Var.V(i2 & 1, (i2 & 3) != 2)) {
            boolean z = (i2 & 14) == 4 || ((i2 & 8) != 0 && qc5Var.i(lhaVar));
            Object objS = qc5Var.S();
            if (z || objS == s43.a) {
                objS = new v83(lhaVar, (jf3) null, 18);
                qc5Var.o0(objS);
            }
            grf.a(false, (bb5) objS, qc5Var, 0, 1);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g18(lhaVar, i, 6);
        }
    }

    public static final void b(lha lhaVar, final cy2 cy2Var, final tc6 tc6Var, final Map map, final bb5 bb5Var, final z23 z23Var, Composer composer, final int i) {
        lha lhaVar2;
        cy2 cy2Var2;
        bb5 bb5Var2;
        qc5 qc5Var;
        sm9 sm9VarU;
        bb5 bb5Var3;
        w03 w03VarU;
        ya8 navigationEventDispatcher;
        tc6 tc6VarA;
        float fK0;
        Boolean bool;
        String str;
        yr yrVar;
        int i2;
        boolean z;
        Modifier modifier;
        boolean z2;
        yr yrVar2;
        zd4 zd4Var;
        Modifier modifierC;
        boolean z3;
        zd4 zd4Var2;
        boolean z4;
        du9 du9Var;
        c9c c9cVar;
        final lha lhaVar3 = lhaVar;
        lhaVar3.getClass();
        cy2Var.getClass();
        g9c g9cVar = cy2Var.b;
        tc6Var.getClass();
        i9 i9Var = tc6Var.a;
        map.getClass();
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(132650893);
        int i3 = (qc5Var2.i(bb5Var) ? 16384 : 8192) | i | (qc5Var2.i(lhaVar3) ? 4 : 2) | (qc5Var2.i(cy2Var) ? 32 : 16) | (qc5Var2.i(tc6Var) ? 256 : 128) | (qc5Var2.g(map) ? 2048 : 1024);
        if (qc5Var2.V(i3 & 1, (74899 & i3) != 74898)) {
            qc5Var2.a0();
            if ((i & 1) != 0 && !qc5Var2.D()) {
                qc5Var2.Y();
            }
            qc5Var2.r();
            if (fsd.c(cy2Var)) {
                qc5Var2.e0(433189237);
                qc5Var2.q(false);
                y68 y68VarB = m0f.b(lhaVar3.d, qc5Var2, 0);
                boolean zG = qc5Var2.g((kha) y68VarB.getValue()) | qc5Var2.g(cy2Var);
                Object objS = qc5Var2.S();
                j48 j48Var = s43.a;
                if (zG || objS == j48Var) {
                    objS = lhaVar3.y();
                    qc5Var2.o0(objS);
                }
                jha jhaVar = (jha) objS;
                boolean zG2 = qc5Var2.g((kha) y68VarB.getValue()) | qc5Var2.g(cy2Var);
                Object objS2 = qc5Var2.S();
                if (zG2 || objS2 == j48Var) {
                    objS2 = Boolean.valueOf(lhaVar3.D());
                    qc5Var2.o0(objS2);
                }
                boolean zBooleanValue = ((Boolean) objS2).booleanValue();
                y68 y68Var = azc.a;
                long j = qv2.b;
                long jA = qv2.e;
                long jB = azc.b(j, jA);
                c9c c9cVar2 = (c9c) g9cVar.a.get("surfaceScreen");
                if (c9cVar2 != null) {
                    jA = lf5.a(c9cVar2, jB);
                }
                rda rdaVar = (rda) qc5Var2.k(pf6.d);
                if (rdaVar == null) {
                    qc5Var2.e0(433648873);
                    qc5Var2.q(false);
                    w03VarU = null;
                } else {
                    qc5Var2.e0(433648874);
                    w03VarU = pf6.u(rdaVar.a, cy2Var, "drawer", qc5Var2, (i3 & 112) | 384);
                    qc5Var2.q(false);
                }
                if (w03VarU != null && (du9Var = w03VarU.d.d) != null && (c9cVar = du9Var.q) != null) {
                    jA = lf5.a(c9cVar, jB);
                }
                int i4 = i3 & 14;
                boolean zG3 = qc5Var2.g(tc6Var) | (i4 == 4 || qc5Var2.g(lhaVar3));
                Object objS3 = qc5Var2.S();
                if (zG3 || objS3 == j48Var) {
                    v7 v7Var = (v7) i9Var.b;
                    db5 db5Var = (db5) v7Var.b;
                    Function1 function1 = (Function1) v7Var.f;
                    x23 x23Var = (x23) i9Var.d;
                    bb5 bb5Var4 = (bb5) x23Var.e;
                    if (db5Var == null && function1 == null && bb5Var4 == null) {
                        tc6VarA = tc6Var;
                        navigationEventDispatcher = null;
                    } else {
                        v7 v7Var2 = new v7(21, false);
                        v7Var2.b = db5Var != null ? new w93(1, lhaVar3, db5Var) : null;
                        v7Var2.c = (Function1) v7Var.c;
                        v7Var2.d = (j83) v7Var.d;
                        v7Var2.e = (n1b) v7Var.e;
                        v7Var2.f = function1 != null ? new l83(11, lhaVar3, function1) : null;
                        x23 x23VarM = x23Var.m();
                        x23VarM.e = bb5Var4 != null ? new zv3(2, bb5Var4, lhaVar3) : null;
                        i9 i9Var2 = new i9(0);
                        i9Var2.b = v7Var2;
                        i9Var2.c = (n08) i9Var.c;
                        i9Var2.d = x23VarM;
                        i9Var2.e = (bnb) i9Var.e;
                        i9Var2.f = (n08) i9Var.f;
                        i9Var2.g = (x7a) i9Var.g;
                        i9Var2.h = (x23) i9Var.h;
                        i9Var2.i = (ny7) i9Var.i;
                        i9Var2.j = (ej) i9Var.j;
                        i9Var2.k = (o26) i9Var.k;
                        navigationEventDispatcher = null;
                        tc6VarA = tc6.a(tc6Var, i9Var2, null, null, 254);
                    }
                    qc5Var2.o0(tc6VarA);
                    objS3 = tc6VarA;
                } else {
                    g9cVar = g9cVar;
                    jA = jA;
                    navigationEventDispatcher = null;
                }
                tc6 tc6Var2 = (tc6) objS3;
                Object objS4 = qc5Var2.S();
                if (objS4 == j48Var) {
                    objS4 = xze.n(qc5Var2);
                    qc5Var2.o0(objS4);
                }
                xh3 xh3Var = (xh3) objS4;
                View view = (View) qc5Var2.k(AndroidCompositionLocals_androidKt.f);
                boolean zG4 = (i4 == 4 || qc5Var2.g(lhaVar3)) | qc5Var2.g(xh3Var) | qc5Var2.g(view);
                Object objS5 = qc5Var2.S();
                if (zG4 || objS5 == j48Var) {
                    objS5 = new zd4(lhaVar3, xh3Var, new gy1(view, 1));
                    qc5Var2.o0(objS5);
                }
                zd4 zd4Var3 = (zd4) objS5;
                boolean zI = qc5Var2.i(zd4Var3);
                Object objS6 = qc5Var2.S();
                if (zI || objS6 == j48Var) {
                    objS6 = new fd4(zd4Var3, 1);
                    qc5Var2.o0(objS6);
                }
                xze.c(zd4Var3, (Function1) objS6, qc5Var2);
                boolean z5 = jhaVar != jha.a;
                nf4 nf4Var = h63.h;
                p24 p24Var = (p24) qc5Var2.k(nf4Var);
                WeakHashMap weakHashMap = s0d.x;
                rr rrVar = xlf.c(qc5Var2).h;
                final float f = rrVar.e().a;
                final float fK1 = p24Var.k0(xd4.c);
                boolean z6 = xlf.c(qc5Var2).s.e().d > 0;
                za8 za8VarA = gf7.a(qc5Var2);
                if (za8VarA != null) {
                    navigationEventDispatcher = za8VarA.getNavigationEventDispatcher();
                }
                boolean zG5 = qc5Var2.g((kha) y68VarB.getValue()) | qc5Var2.g(cy2Var);
                Object objS7 = qc5Var2.S();
                if (zG5 || objS7 == j48Var) {
                    objS7 = Boolean.valueOf(lhaVar3.p() && !lhaVar3.o() && (lhaVar3.u() == null || lhaVar3.r()));
                    qc5Var2.o0(objS7);
                }
                boolean zBooleanValue2 = ((Boolean) objS7).booleanValue();
                p24 p24Var2 = (p24) qc5Var2.k(nf4Var);
                int iOrdinal = jhaVar.ordinal();
                if (iOrdinal == 0) {
                    fK0 = 0.0f;
                } else if (iOrdinal == 1) {
                    fK0 = p24Var2.k0(300.0f);
                } else {
                    if (iOrdinal != 2) {
                        x21.d();
                        return;
                    }
                    fK0 = p24Var2.k0(80.0f);
                }
                Object objS8 = qc5Var2.S();
                if (objS8 == j48Var) {
                    objS8 = yl3.a(fK0);
                    qc5Var2.o0(objS8);
                }
                yr yrVar3 = (yr) objS8;
                Float fValueOf = Float.valueOf(fK0);
                Boolean boolValueOf = Boolean.valueOf(z5);
                boolean z7 = z5;
                boolean zH = qc5Var2.h(z5) | (i4 == 4 || qc5Var2.i(lhaVar3)) | qc5Var2.i(yrVar3) | qc5Var2.d(fK0);
                float f2 = fK0;
                Object objS9 = qc5Var2.S();
                if (zH || objS9 == j48Var) {
                    bool = boolValueOf;
                    str = null;
                    yrVar = yrVar3;
                    i2 = 4;
                    objS9 = new kd4(z7, lhaVar3, yrVar, f2, (jf3) null);
                    z = z7;
                    lhaVar3 = lhaVar3;
                    qc5Var2.o0(objS9);
                } else {
                    yrVar = yrVar3;
                    bool = boolValueOf;
                    z = z7;
                    i2 = 4;
                    str = null;
                }
                xze.g(fValueOf, bool, (bb5) objS9, qc5Var2);
                uz4 uz4Var = m8b.c;
                ep5 ep5Var = cjf.a;
                Modifier modifierB = dmd.b(uz4Var, jA, ep5Var);
                boolean zI2 = qc5Var2.i(zd4Var3);
                Object objS10 = qc5Var2.S();
                if (zI2 || objS10 == j48Var) {
                    objS10 = new fd4(zd4Var3, 2);
                    qc5Var2.o0(objS10);
                }
                Modifier modifierA = wtb.a(waf.f(modifierB, (Function1) objS10), iic.a, lx1.g);
                r08 r08Var = r08.b;
                if (z) {
                    modifierC = r08Var;
                    modifier = modifierC;
                    zd4Var = zd4Var3;
                    z2 = z;
                    yrVar2 = yrVar;
                } else {
                    Modifier modifierB2 = wtb.b(new ud4(navigationEventDispatcher, f, fK1, zBooleanValue2 && !z6), lhaVar3, zd4Var3, new ry1(i2, lhaVar3, zd4Var3));
                    yr yrVar4 = yrVar;
                    final int i5 = 1;
                    bb5 bb5Var5 = new bb5() { // from class: gd4
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = i5;
                            boolean z8 = false;
                            float f3 = fK1;
                            float f4 = f;
                            f59 f59Var = (f59) obj;
                            nh8 nh8Var = (nh8) obj2;
                            switch (i6) {
                                case 0:
                                    f59Var.getClass();
                                    if (!dze.g(f59Var, nh8Var.a, f4, f3)) {
                                        if (Float.intBitsToFloat((int) (nh8Var.a >> 32)) >= ((aub) f59Var).c() * xd4.b) {
                                            z8 = true;
                                        }
                                    }
                                    return Boolean.valueOf(z8);
                                default:
                                    f59Var.getClass();
                                    if (!dze.g(f59Var, nh8Var.a, f4, f3)) {
                                        if (Float.intBitsToFloat((int) (nh8Var.a >> 32)) < ((aub) f59Var).c() * xd4.b) {
                                            z8 = true;
                                        }
                                    }
                                    return Boolean.valueOf(z8);
                            }
                        }
                    };
                    Float fValueOf2 = Float.valueOf(f);
                    Float fValueOf3 = Float.valueOf(fK1);
                    boolean z8 = z;
                    u49 u49Var = u49.a;
                    Object[] objArr = {lhaVar3, zd4Var3, u49Var, fValueOf2, fValueOf3};
                    modifier = r08Var;
                    z2 = z8;
                    yrVar2 = yrVar4;
                    Modifier modifierC2 = wtb.c(modifierB2, objArr, new sd4(true, u49Var, bb5Var5, lhaVar, zd4Var3));
                    final int i6 = 0;
                    bb5 bb5Var6 = new bb5() { // from class: gd4
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            int i7 = i6;
                            boolean z9 = false;
                            float f3 = fK1;
                            float f4 = f;
                            f59 f59Var = (f59) obj;
                            nh8 nh8Var = (nh8) obj2;
                            switch (i7) {
                                case 0:
                                    f59Var.getClass();
                                    if (!dze.g(f59Var, nh8Var.a, f4, f3)) {
                                        if (Float.intBitsToFloat((int) (nh8Var.a >> 32)) >= ((aub) f59Var).c() * xd4.b) {
                                            z9 = true;
                                        }
                                    }
                                    return Boolean.valueOf(z9);
                                default:
                                    f59Var.getClass();
                                    if (!dze.g(f59Var, nh8Var.a, f4, f3)) {
                                        if (Float.intBitsToFloat((int) (nh8Var.a >> 32)) < ((aub) f59Var).c() * xd4.b) {
                                            z9 = true;
                                        }
                                    }
                                    return Boolean.valueOf(z9);
                            }
                        }
                    };
                    Float fValueOf4 = Float.valueOf(f);
                    Float fValueOf5 = Float.valueOf(fK1);
                    u49 u49Var2 = u49.b;
                    zd4Var = zd4Var3;
                    modifierC = wtb.c(modifierC2, new Object[]{lhaVar, zd4Var3, u49Var2, fValueOf4, fValueOf5}, new sd4(false, u49Var2, bb5Var6, lhaVar, zd4Var3));
                }
                Modifier modifierE = modifierA.e(modifierC);
                boolean zH2 = qc5Var2.h(z2) | qc5Var2.e(r28.ordinal()) | qc5Var2.h(zBooleanValue) | qc5Var2.i(yrVar2) | qc5Var2.i(zd4Var);
                Object objS11 = qc5Var2.S();
                if (zH2 || objS11 == j48Var) {
                    zd4 zd4Var4 = zd4Var;
                    boolean z9 = z2;
                    objS11 = new od4(z9, r28, zBooleanValue, yrVar2, zd4Var4);
                    z3 = z9;
                    zd4Var2 = zd4Var4;
                    qc5Var2.o0(objS11);
                } else {
                    zd4Var2 = zd4Var;
                    z3 = z2;
                }
                js7 js7Var = (js7) objS11;
                int iHashCode = Long.hashCode(qc5Var2.T);
                gx8 gx8VarM = qc5Var2.m();
                Modifier modifierF = gjf.f(qc5Var2, modifierE);
                m43.r.getClass();
                f63 f63Var = l43.b;
                qc5Var2.i0();
                if (qc5Var2.S) {
                    qc5Var2.l(f63Var);
                } else {
                    qc5Var2.r0();
                }
                bjf.j(l43.f, qc5Var2, js7Var);
                bjf.j(l43.e, qc5Var2, gx8VarM);
                bjf.j(l43.g, qc5Var2, Integer.valueOf(iHashCode));
                bjf.i(qc5Var2, l43.h);
                bjf.j(l43.d, qc5Var2, modifierF);
                boolean z10 = jhaVar == jha.b || zBooleanValue != 0;
                Set set = lha.E;
                int i7 = (i3 << 3) & 112;
                boolean z11 = z3;
                c(zd4Var2, lhaVar, tc6Var2, map, z11, z10, qc5Var2, 64 | i7 | (i3 & 7168));
                qc5Var = qc5Var2;
                d(zd4Var2, lhaVar, z11, z23Var, qc5Var, i7 | 3136);
                lhaVar2 = lhaVar;
                if (z11) {
                    qc5Var.e0(1280331745);
                    cy2Var2 = cy2Var;
                    boolean zG6 = qc5Var.g(((kha) y68VarB.getValue()).d) | qc5Var.g(((kha) y68VarB.getValue()).f) | qc5Var.g(cy2Var2);
                    Object objS12 = qc5Var.S();
                    if (zG6 || objS12 == j48Var) {
                        objS12 = lhaVar2.w();
                        qc5Var.o0(objS12);
                    }
                    List list = (List) objS12;
                    Function1 function2 = (Function1) ((v7) tc6Var2.a.b).f;
                    zz9 zz9Var = (zz9) ((n08) i9Var.c).b;
                    String strI = lhaVar2.r() ? str : lhaVar2.i();
                    bb5Var2 = bb5Var;
                    Map map2 = (Map) bb5Var2.invoke(qc5Var, Integer.valueOf((i3 >> 12) & 14));
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        c5b c5bVar = (c5b) obj;
                        c5bVar.getClass();
                        if (c5bVar.g && !c5bVar.a.equals(lhaVar2.i())) {
                            arrayList.add(obj);
                        }
                    }
                    int iD = kq7.d(kv2.d(arrayList, 10));
                    if (iD < 16) {
                        iD = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iD);
                    int size = arrayList.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj2 = arrayList.get(i8);
                        i8++;
                        linkedHashMap.put(((c5b) obj2).a, 1);
                    }
                    LinkedHashMap linkedHashMapJ = jq7.j(map2, linkedHashMap);
                    y28 y28Var = cy2Var2.c;
                    boolean zG7 = qc5Var.g(function2);
                    Object objS13 = qc5Var.S();
                    if (zG7 || objS13 == j48Var) {
                        objS13 = new jz(8, function2);
                        qc5Var.o0(objS13);
                    }
                    Function1 function3 = (Function1) objS13;
                    boolean zI3 = qc5Var.i(rdaVar) | qc5Var.g(zz9Var);
                    Object objS14 = qc5Var.S();
                    if (zI3 || objS14 == j48Var) {
                        objS14 = new y53(10, rdaVar, zz9Var);
                        qc5Var.o0(objS14);
                    }
                    z9f.b(list, strI, linkedHashMapJ, g9cVar, y28Var, function3, (ma5) objS14, null, qc5Var, 0);
                    qc5Var = qc5Var;
                    y68 y68Var2 = azc.a;
                    my0.a(dmd.b(modifier, qv2.c(0.08f, azc.b(qv2.b, qv2.e)), ep5Var), qc5Var, 0);
                    qc5Var.q(false);
                } else {
                    cy2Var2 = cy2Var;
                    bb5Var2 = bb5Var;
                    qc5Var.e0(1281387884);
                    qc5Var.q(false);
                }
                qc5Var.q(true);
                if (z11 || !((kha) y68VarB.getValue()).h) {
                    z4 = false;
                    qc5Var.e0(440935765);
                } else {
                    qc5Var.e0(-1371250331);
                    Set set2 = lha.E;
                    a(lhaVar2, qc5Var, 8 | i4);
                    z4 = false;
                }
                qc5Var.q(z4);
            } else {
                qc5Var2.e0(433152719);
                z23Var.invoke(qc5Var2, 6);
                qc5Var2.q(false);
                sm9VarU = qc5Var2.u();
                if (sm9VarU == null) {
                    return;
                }
                final int i9 = 0;
                bb5Var3 = new bb5(lhaVar3, cy2Var, tc6Var, map, bb5Var, z23Var, i, i9) { // from class: ed4
                    public final /* synthetic */ int a;
                    public final /* synthetic */ lha b;
                    public final /* synthetic */ cy2 c;
                    public final /* synthetic */ tc6 d;
                    public final /* synthetic */ Map e;
                    public final /* synthetic */ bb5 f;
                    public final /* synthetic */ z23 g;

                    {
                        this.a = i9;
                    }

                    @Override // defpackage.bb5
                    public final Object invoke(Object obj3, Object obj4) {
                        int i10 = this.a;
                        iic iicVar = iic.a;
                        switch (i10) {
                            case 0:
                                ((Integer) obj4).getClass();
                                int iH = bc3.h(196617);
                                dze.b(this.b, this.c, this.d, this.e, this.f, this.g, (Composer) obj3, iH);
                                break;
                            default:
                                ((Integer) obj4).getClass();
                                int iH2 = bc3.h(196617);
                                dze.b(this.b, this.c, this.d, this.e, this.f, this.g, (Composer) obj3, iH2);
                                break;
                        }
                        return iicVar;
                    }
                };
            }
            sm9VarU.d = bb5Var3;
        }
        lhaVar2 = lhaVar3;
        cy2Var2 = cy2Var;
        bb5Var2 = bb5Var;
        qc5Var = qc5Var2;
        qc5Var.Y();
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            final int i10 = 1;
            final bb5 bb5Var7 = bb5Var2;
            final lha lhaVar4 = lhaVar2;
            final cy2 cy2Var3 = cy2Var2;
            bb5Var3 = new bb5(lhaVar4, cy2Var3, tc6Var, map, bb5Var7, z23Var, i, i10) { // from class: ed4
                public final /* synthetic */ int a;
                public final /* synthetic */ lha b;
                public final /* synthetic */ cy2 c;
                public final /* synthetic */ tc6 d;
                public final /* synthetic */ Map e;
                public final /* synthetic */ bb5 f;
                public final /* synthetic */ z23 g;

                {
                    this.a = i10;
                }

                @Override // defpackage.bb5
                public final Object invoke(Object obj3, Object obj4) {
                    int i11 = this.a;
                    iic iicVar = iic.a;
                    switch (i11) {
                        case 0:
                            ((Integer) obj4).getClass();
                            int iH = bc3.h(196617);
                            dze.b(this.b, this.c, this.d, this.e, this.f, this.g, (Composer) obj3, iH);
                            break;
                        default:
                            ((Integer) obj4).getClass();
                            int iH2 = bc3.h(196617);
                            dze.b(this.b, this.c, this.d, this.e, this.f, this.g, (Composer) obj3, iH2);
                            break;
                    }
                    return iicVar;
                }
            };
            sm9VarU.d = bb5Var3;
        }
    }

    public static final void c(zd4 zd4Var, lha lhaVar, tc6 tc6Var, Map map, boolean z, boolean z2, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1263555202);
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(zd4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? qc5Var.g(lhaVar) : qc5Var.i(lhaVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var.i(tc6Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? qc5Var.g(map) : qc5Var.i(map) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= qc5Var.h(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= qc5Var.h(z2) ? 131072 : 65536;
        }
        int i4 = 0;
        if (qc5Var.V(i2 & 1, (74899 & i2) != 74898)) {
            uz4 uz4Var = m8b.c;
            Modifier modifierA = r08.b;
            Modifier modifierE = uz4Var.e(z ? modifierA : wtb.a(modifierA, zd4Var, new om(zd4Var, i3)));
            j48 j48Var = s43.a;
            if (z) {
                qc5Var.e0(1199210054);
                qc5Var.q(false);
            } else if (((Boolean) ((tbb) zd4Var.g).getValue()).booleanValue()) {
                qc5Var.e0(1199213184);
                boolean z3 = (i2 & 112) == 32 || ((i2 & 64) != 0 && qc5Var.i(lhaVar));
                Object objS = qc5Var.S();
                if (z3 || objS == j48Var) {
                    objS = new hd4(lhaVar, i4);
                    qc5Var.o0(objS);
                }
                modifierA = sta.b(modifierA, false, (Function1) objS);
                qc5Var.q(false);
            } else {
                qc5Var.e0(1199220437);
                Object objS2 = qc5Var.S();
                if (objS2 == j48Var) {
                    objS2 = new bg3(17);
                    qc5Var.o0(objS2);
                }
                modifierA = sta.a(modifierA, (Function1) objS2);
                qc5Var.q(false);
            }
            Modifier modifierE2 = modifierE.e(modifierA);
            js7 js7VarC = my0.c(mm5.a, false);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierE2);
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
            boolean zI = ((57344 & i2) == 16384) | ((i2 & 458752) == 131072) | qc5Var.i(zd4Var);
            Object objS3 = qc5Var.S();
            if (zI || objS3 == j48Var) {
                objS3 = new up(z, z2, zd4Var);
                qc5Var.o0(objS3);
            }
            sd6.a((Function1) objS3, xse.k(913145482, new ag3(tc6Var, map), qc5Var), qc5Var, 48);
            qc5Var.q(true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new id4(zd4Var, lhaVar, tc6Var, map, z, z2, i);
        }
    }

    public static final void d(zd4 zd4Var, lha lhaVar, boolean z, z23 z23Var, Composer composer, int i) {
        int i2;
        Modifier modifierA;
        boolean z2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1586419715);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(zd4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? qc5Var.g(lhaVar) : qc5Var.i(lhaVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var.h(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= qc5Var.i(z23Var) ? 2048 : 1024;
        }
        if (qc5Var.V(i2 & 1, (i2 & 1171) != 1170)) {
            uz4 uz4Var = m8b.c;
            j48 j48Var = s43.a;
            Modifier modifierA2 = r08.b;
            if (z || !((Boolean) ((tbb) zd4Var.g).getValue()).booleanValue()) {
                qc5Var.e0(-164034229);
                qc5Var.q(false);
                modifierA = modifierA2;
            } else {
                qc5Var.e0(-164035142);
                Object objS = qc5Var.S();
                if (objS == j48Var) {
                    objS = new bg3(18);
                    qc5Var.o0(objS);
                }
                modifierA = sta.a(modifierA2, (Function1) objS);
                qc5Var.q(false);
            }
            Modifier modifierE = uz4Var.e(modifierA);
            Object objS2 = qc5Var.S();
            if (objS2 == j48Var) {
                objS2 = lx1.f;
                qc5Var.o0(objS2);
            }
            Modifier modifierA3 = wtb.a(modifierE, iic.a, (PointerInputEventHandler) objS2);
            js7 js7VarC = my0.c(mm5.a, false);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierA3);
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
            qc5Var.e0(-1836326556);
            z23Var.invoke(qc5Var, Integer.valueOf((i2 >> 9) & 14));
            if (z) {
                z2 = false;
            } else {
                int i3 = 0;
                boolean zI = qc5Var.i(zd4Var);
                Object objS3 = qc5Var.S();
                if (zI || objS3 == j48Var) {
                    objS3 = new fd4(zd4Var, i3);
                    qc5Var.o0(objS3);
                }
                Modifier modifierB = dmd.b(w2f.e(uz4Var, (Function1) objS3), xd4.a, cjf.a);
                if (((Boolean) ((tbb) zd4Var.h).getValue()).booleanValue()) {
                    qc5Var.e0(-1836003413);
                    boolean z3 = (i2 & 112) == 32 || ((i2 & 64) != 0 && qc5Var.i(lhaVar));
                    Object objS4 = qc5Var.S();
                    if (z3 || objS4 == j48Var) {
                        objS4 = new om(lhaVar, 3);
                        qc5Var.o0(objS4);
                    }
                    modifierA2 = wtb.a(modifierA2, lhaVar, (PointerInputEventHandler) objS4);
                    qc5Var.q(false);
                } else {
                    qc5Var.e0(-1835878483);
                    qc5Var.q(false);
                }
                Modifier modifierE2 = modifierB.e(modifierA2);
                Object objS5 = qc5Var.S();
                if (objS5 == j48Var) {
                    objS5 = new bg3(16);
                    qc5Var.o0(objS5);
                }
                z2 = false;
                my0.a(sta.a(modifierE2, (Function1) objS5), qc5Var, 0);
            }
            qc5Var.q(z2);
            qc5Var.q(true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new us0(i, 2, zd4Var, lhaVar, z23Var, z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0063 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Code duplicated, block: B:22:0x0076  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:36:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:45:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0064 -> B:19:0x0068). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object e(defpackage.ztb r10, defpackage.b59 r11, defpackage.u49 r12, defpackage.z86 r13, defpackage.bb5 r14, defpackage.rp0 r15) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dze.e(ztb, b59, u49, z86, bb5, rp0):java.lang.Object");
    }

    public static nj6 f(uj6 uj6Var) {
        vj6 vj6VarA = uj6Var.a();
        return new nj6(1.08f * vj6VarA.c, vj6VarA.d, 0.0f, true, (f25) null, 32);
    }

    public static final boolean g(f59 f59Var, long j, float f, float f2) {
        if (Float.intBitsToFloat((int) (j >> 32)) >= f) {
            return false;
        }
        float f3 = xd4.b;
        return !xd4.c(f, (float) ((int) (((aub) f59Var).M1 & 4294967295L)), f2).a(j);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00dd A[LOOP:0: B:32:0x00c1->B:39:0x00dd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x00c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00b2 -> B:77:0x00b9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object h(defpackage.ztb r19, defpackage.b59 r20, defpackage.b59 r21, defpackage.u49 r22, defpackage.z86 r23, defpackage.lha r24, defpackage.zd4 r25, defpackage.rp0 r26) {
        /*
            Method dump skipped, instruction units count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dze.h(ztb, b59, b59, u49, z86, lha, zd4, rp0):java.lang.Object");
    }

    public static final gq6 i(ffc ffcVar, Object obj) {
        ffcVar.getClass();
        hfc hfcVarJ = j(obj);
        if (hfcVarJ != null) {
            return hfcVarJ;
        }
        gq6 gq6Var = (gq6) ffcVar.b.get(yo9.a(obj.getClass()));
        if (gq6Var != null) {
            return gq6Var;
        }
        throw new IllegalStateException("Cannot find the kotlin type of object " + obj + " (" + yo9.a(obj.getClass()) + "), did you forget to add a type converter for it?");
    }

    public static final hfc j(Object obj) {
        if (obj.equals(iic.a)) {
            return yo9.c(iic.class);
        }
        if (obj instanceof Byte) {
            return yo9.c(Byte.TYPE);
        }
        if (obj instanceof Short) {
            return yo9.c(Short.TYPE);
        }
        if (obj instanceof Integer) {
            return yo9.c(Integer.TYPE);
        }
        if (obj instanceof Long) {
            return yo9.c(Long.TYPE);
        }
        if (obj instanceof Float) {
            return yo9.c(Float.TYPE);
        }
        if (obj instanceof Double) {
            return yo9.c(Double.TYPE);
        }
        if (obj instanceof Boolean) {
            return yo9.c(Boolean.TYPE);
        }
        if (obj instanceof String) {
            return yo9.c(String.class);
        }
        if (obj instanceof byte[]) {
            return yo9.c(byte[].class);
        }
        if (obj instanceof UByteArray) {
            return yo9.c(UByteArray.class);
        }
        boolean z = obj instanceof Object[];
        hq6 hq6Var = hq6.a;
        if (z) {
            return yo9.d(Object[].class, hq6Var);
        }
        if (obj instanceof List) {
            return yo9.d(List.class, hq6Var);
        }
        if (obj instanceof Set) {
            return yo9.d(Set.class, hq6Var);
        }
        if (obj instanceof JsObject) {
            return yo9.c(JsObject.class);
        }
        if (!(obj instanceof Map)) {
            if (obj instanceof Error) {
                return yo9.c(Error.class);
            }
            return null;
        }
        zo9 zo9Var = yo9.a;
        ms2 ms2VarA = yo9.a(Map.class);
        List listAsList = Arrays.asList(hq6Var, hq6Var);
        zo9Var.getClass();
        return new hfc(ms2VarA, listAsList, false);
    }
}
