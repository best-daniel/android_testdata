package defpackage;

import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f21 implements Function3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ f21(int i, Object obj, Object obj2, Object obj3) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        wr6 wr6Var;
        boolean z;
        Modifier modifierC;
        int i = this.a;
        r08 r08Var = r08.b;
        int i2 = 5;
        cn4 cn4Var = cn4.a;
        jf3 jf3Var = null;
        int i3 = 16;
        j48 j48Var = s43.a;
        int i4 = 8;
        iic iicVar = iic.a;
        Object obj4 = this.d;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (i) {
            case 0:
                l21 l21Var = (l21) obj5;
                zra zraVar = (zra) obj4;
                if (obj6 != n21.l) {
                    ymf.c(l21Var.b, obj6, zraVar.a);
                }
                return iicVar;
            case 1:
                eh9 eh9Var = (eh9) obj6;
                nm1 nm1Var = (nm1) obj5;
                tm1 tm1Var = (tm1) obj4;
                wy0 wy0Var = (wy0) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                wy0Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((qc5) composer).g(wy0Var) ? 4 : 2;
                }
                qc5 qc5Var = (qc5) composer;
                if (qc5Var.V(iIntValue & 1, (iIntValue & 19) != 18)) {
                    vg9 vg9Var = vg9.a;
                    boolean zBooleanValue = ((Boolean) ((tbb) nm1Var.f).getValue()).booleanValue();
                    Modifier modifierA = wy0Var.a(r08Var, mm5.b);
                    boolean zI = qc5Var.i(tm1Var);
                    Object objS = qc5Var.S();
                    if (zI || objS == j48Var) {
                        objS = new rl1(tm1Var, 2);
                        qc5Var.o0(objS);
                    }
                    vg9Var.a(eh9Var, zBooleanValue, naf.g(modifierA, (Function1) objS), 0L, 0L, 0.0f, qc5Var, 1572864);
                } else {
                    qc5Var.Y();
                }
                return iicVar;
            case 2:
                cl2 cl2Var = (cl2) obj6;
                nc6 nc6Var = (nc6) obj5;
                mi2 mi2Var = (mi2) obj4;
                ki2 ki2Var = (ki2) obj;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ki2Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? ((qc5) composer2).g(ki2Var) : ((qc5) composer2).i(ki2Var) ? 4 : 2;
                }
                qc5 qc5Var2 = (qc5) composer2;
                if (!qc5Var2.V(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    qc5Var2.Y();
                } else {
                    if (!(ki2Var instanceof ki2)) {
                        throw ih1.n(qc5Var2, 852913370, false);
                    }
                    qc5Var2.e0(852916142);
                    id0 id0Var = ki2Var.a;
                    boolean zI2 = qc5Var2.i(cl2Var);
                    Object objS2 = qc5Var2.S();
                    if (zI2 || objS2 == j48Var) {
                        objS2 = new ni2(cl2Var, 0);
                        qc5Var2.o0(objS2);
                    }
                    ma5 ma5Var = (ma5) objS2;
                    boolean zI3 = qc5Var2.i(nc6Var) | qc5Var2.i(cl2Var);
                    Object objS3 = qc5Var2.S();
                    if (zI3 || objS3 == j48Var) {
                        objS3 = new yl1(22, nc6Var, cl2Var);
                        qc5Var2.o0(objS3);
                    }
                    sxd.c(id0Var, ma5Var, (bb5) objS3, mi2Var.a, nc6Var.x0, nc6Var.y0, qc5Var2, 8);
                    qc5Var2.q(false);
                }
                return iicVar;
            case 3:
                g9c g9cVar = (g9c) obj6;
                y28 y28Var = (y28) obj5;
                dm2 dm2Var = (dm2) obj4;
                b bVar = (b) obj;
                ((Integer) obj3).getClass();
                bVar.getClass();
                qc5 qc5Var3 = (qc5) ((Composer) obj2);
                boolean zG = qc5Var3.g(bVar);
                Object objS4 = qc5Var3.S();
                if (zG || objS4 == j48Var) {
                    objS4 = da6.j(bVar, new q1(1, tg.a, og.class, "parse", "parse(Lkotlinx/serialization/json/JsonElement;)Lcom/pickle/client/hosts/content/AgentPageBlock;", 0, 1));
                    qc5Var3.o0(objS4);
                }
                List list = (List) objS4;
                Object objS5 = qc5Var3.S();
                if (objS5 == j48Var) {
                    objS5 = new sc2(11);
                    qc5Var3.o0(objS5);
                }
                Function1 function1 = (Function1) objS5;
                Object objS6 = qc5Var3.S();
                if (objS6 == j48Var) {
                    objS6 = new vg(27, (byte) 0);
                    qc5Var3.o0(objS6);
                }
                hof.a(list, new wg(function1, (bb5) objS6, null, g9cVar, y28Var, dm2Var.a.v0), xbf.b(8, 0.0f), null, qc5Var3, 35888);
                return iicVar;
            case 4:
                vr6 vr6Var = (vr6) obj6;
                js6 js6Var = (js6) obj5;
                bb5 bb5Var = (bb5) obj4;
                gs6 gs6Var = (gs6) obj;
                Composer composer3 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                gs6Var.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= (iIntValue3 & 8) == 0 ? ((qc5) composer3).g(gs6Var) : ((qc5) composer3).i(gs6Var) ? 4 : 2;
                }
                qc5 qc5Var4 = (qc5) composer3;
                if (!qc5Var4.V(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    qc5Var4.Y();
                    return iicVar;
                }
                ds0 ds0Var = mm5.B1;
                iw2 iw2VarA = hw2.a(new z30(12.0f, true, new oq3(14)), ds0Var, qc5Var4, 54);
                int iHashCode = Long.hashCode(qc5Var4.T);
                gx8 gx8VarM = qc5Var4.m();
                r08 r08Var2 = r08.b;
                Modifier modifierF = gjf.f(qc5Var4, r08Var2);
                m43.r.getClass();
                f63 f63Var = l43.b;
                qc5Var4.i0();
                if (qc5Var4.S) {
                    qc5Var4.l(f63Var);
                } else {
                    qc5Var4.r0();
                }
                nr nrVar = l43.f;
                bjf.j(nrVar, qc5Var4, iw2VarA);
                nr nrVar2 = l43.e;
                bjf.j(nrVar2, qc5Var4, gx8VarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                nr nrVar3 = l43.g;
                bjf.j(nrVar3, qc5Var4, numValueOf);
                e43 e43Var = l43.h;
                bjf.i(qc5Var4, e43Var);
                nr nrVar4 = l43.d;
                bjf.j(nrVar4, qc5Var4, modifierF);
                String str = gs6Var.a;
                Double dValueOf = Double.valueOf(510.0d);
                wr6 wr6Var2 = vr6Var.e;
                wr6 wr6Var3 = vr6Var.f;
                a7f.e(str, 20.0d, dValueOf, 25.0d, wr6Var2.d(), qc5Var4, 3504);
                String str2 = gs6Var.b;
                if (str2 == null) {
                    qc5Var4.e0(-370061221);
                    qc5Var4.q(false);
                    wr6Var = wr6Var3;
                } else {
                    wr6Var = wr6Var3;
                    qc5Var4.e0(-370061220);
                    a7f.e(str2, 15.0d, null, 20.0d, wr6Var.d(), qc5Var4, 3504);
                    qc5Var4.q(false);
                }
                int iOrdinal = gs6Var.c.ordinal();
                if (iOrdinal == 0) {
                    z = false;
                    qc5Var4.e0(-369598204);
                    qc5Var4.q(false);
                } else if (iOrdinal == 1) {
                    z = false;
                    qc5Var4.e0(819363867);
                    rsf.b(wr6Var.d(), null, 0.0d, qc5Var4, 0, 6);
                    qc5Var4.q(false);
                } else if (iOrdinal == 2) {
                    z = false;
                    qc5Var4.e0(819368222);
                    a7f.c(js6Var, vr6Var, bb5Var, qc5Var4, 0);
                    qc5Var4.q(false);
                } else {
                    if (iOrdinal != 3) {
                        throw ih1.n(qc5Var4, 819359031, false);
                    }
                    qc5Var4.e0(819371746);
                    String str3 = js6Var.b;
                    if (str3 == null) {
                        str3 = "";
                    }
                    z = false;
                    a7f.b(str3, vr6Var, qc5Var4, 0);
                    qc5Var4.q(false);
                }
                String str4 = gs6Var.d;
                if (str4 == null) {
                    qc5Var4.e0(-369163461);
                    qc5Var4.q(z);
                } else {
                    qc5Var4.e0(-369163460);
                    a7f.e(str4, 13.0d, null, 17.0d, wr6Var.d(), qc5Var4, 3504);
                    qc5Var4.q(false);
                }
                Modifier modifierD = m8b.d(xbf.l(r08Var2, 0.0f, 8.0f, 0.0f, 0.0f, 13), 1.0f);
                iw2 iw2VarA2 = hw2.a(new z30(6.0f, true, new oq3(14)), ds0Var, qc5Var4, 54);
                int iHashCode2 = Long.hashCode(qc5Var4.T);
                gx8 gx8VarM2 = qc5Var4.m();
                Modifier modifierF2 = gjf.f(qc5Var4, modifierD);
                qc5Var4.i0();
                if (qc5Var4.S) {
                    qc5Var4.l(f63Var);
                } else {
                    qc5Var4.r0();
                }
                bjf.j(nrVar, qc5Var4, iw2VarA2);
                bjf.j(nrVar2, qc5Var4, gx8VarM2);
                ih1.o(iHashCode2, qc5Var4, nrVar3, qc5Var4, e43Var);
                bjf.j(nrVar4, qc5Var4, modifierF2);
                qc5Var4.e0(-361167966);
                Iterator it = gs6Var.e.iterator();
                while (it.hasNext()) {
                    a7f.d((es6) it.next(), js6Var.c, vr6Var, bb5Var, qc5Var4, 0);
                }
                hh3.x(qc5Var4, false, true, true);
                return iicVar;
            case 5:
                fn8 fn8Var = (fn8) obj6;
                w4b w4bVar = (w4b) obj5;
                z23 z23Var = (z23) obj4;
                Composer composer4 = (Composer) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((jw2) obj).getClass();
                qc5 qc5Var5 = (qc5) composer4;
                if (qc5Var5.V(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    nf4 nf4Var = h63.u;
                    izc izcVar = (izc) qc5Var5.k(nf4Var);
                    WeakHashMap weakHashMap = s0d.x;
                    fic ficVar = new fic(xlf.c(qc5Var5).g, xlf.c(qc5Var5).b);
                    int iOrdinal2 = fn8Var.ordinal();
                    if (iOrdinal2 == 0) {
                        izcVar.getClass();
                        modifierC = o7f.c(r08Var, new sq2(i3, izcVar, ficVar));
                    } else {
                        if (iOrdinal2 != 1) {
                            x21.d();
                            return null;
                        }
                        w4bVar.getClass();
                        izcVar.getClass();
                        modifierC = o7f.c(r08Var, new f21(i4, ficVar, w4bVar, izcVar));
                    }
                    Modifier modifierE = m8b.d(r08Var, 1.0f).e(modifierC);
                    modifierE.getClass();
                    View view = (View) qc5Var5.k(AndroidCompositionLocals_androidKt.f);
                    boolean zG2 = qc5Var5.g(view);
                    Object objS7 = qc5Var5.S();
                    if (zG2 || objS7 == j48Var) {
                        objS7 = new t4b(1);
                        qc5Var5.o0(objS7);
                    }
                    t4b t4bVar = (t4b) objS7;
                    boolean zB = ((h17) ((izc) qc5Var5.k(nf4Var))).b();
                    boolean zI4 = qc5Var5.i(view) | qc5Var5.i(t4bVar);
                    Object objS8 = qc5Var5.S();
                    if (zI4 || objS8 == j48Var) {
                        objS8 = new lta(5, view, t4bVar);
                        qc5Var5.o0(objS8);
                    }
                    xze.c(t4bVar, (Function1) objS8, qc5Var5);
                    boolean zI5 = qc5Var5.i(t4bVar) | qc5Var5.h(zB);
                    Object objS9 = qc5Var5.S();
                    if (zI5 || objS9 == j48Var) {
                        objS9 = new iy1(t4bVar, zB, 10);
                        qc5Var5.o0(objS9);
                    }
                    xze.j((ma5) objS9, qc5Var5);
                    boolean zI6 = qc5Var5.i(t4bVar);
                    Object objS10 = qc5Var5.S();
                    if (zI6 || objS10 == j48Var) {
                        objS10 = new b9a(t4bVar, 12);
                        qc5Var5.o0(objS10);
                    }
                    Modifier modifierD2 = caf.d(n1f.f(modifierE, (Function1) objS10), x4b.a, null);
                    js7 js7VarC = my0.c(mm5.a, false);
                    int iHashCode3 = Long.hashCode(qc5Var5.T);
                    gx8 gx8VarM3 = qc5Var5.m();
                    Modifier modifierF3 = gjf.f(qc5Var5, modifierD2);
                    m43.r.getClass();
                    f63 f63Var2 = l43.b;
                    qc5Var5.i0();
                    if (qc5Var5.S) {
                        qc5Var5.l(f63Var2);
                    } else {
                        qc5Var5.r0();
                    }
                    bjf.j(l43.f, qc5Var5, js7VarC);
                    bjf.j(l43.e, qc5Var5, gx8VarM3);
                    bjf.j(l43.g, qc5Var5, Integer.valueOf(iHashCode3));
                    bjf.i(qc5Var5, l43.h);
                    bjf.j(l43.d, qc5Var5, modifierF3);
                    hh3.u(0, z23Var, qc5Var5, true);
                } else {
                    qc5Var5.Y();
                }
                return iicVar;
            case 6:
                v1b v1bVar = (v1b) obj6;
                w10 w10Var = (w10) obj5;
                y68 y68Var = (y68) obj4;
                Composer composer5 = (Composer) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((yt) obj).getClass();
                qc5 qc5Var6 = (qc5) composer5;
                if (!qc5Var6.V(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    qc5Var6.Y();
                } else if (v1bVar != null) {
                    qc5Var6.e0(-775250912);
                    LinkedHashMap linkedHashMap = w10.g2;
                    i1a.n(w10Var, qc5Var6, 8);
                    i1a.m(w10Var, qc5Var6, 8);
                    boolean zI7 = qc5Var6.i(w10Var);
                    Object objS11 = qc5Var6.S();
                    if (zI7 || objS11 == j48Var) {
                        objS11 = new vz(w10Var, jf3Var, i2);
                        qc5Var6.o0(objS11);
                    }
                    xze.f((bb5) objS11, qc5Var6, v1bVar);
                    qc5Var6.c0(-25001261, v1bVar);
                    i1a.g(v1bVar, w10Var, (cy2) y68Var.getValue(), qc5Var6, 72);
                    qc5Var6.q(false);
                    qc5Var6.q(false);
                } else {
                    qc5Var6.e0(-774949158);
                    qc5Var6.q(false);
                }
                return iicVar;
            case 7:
                ls7 ls7Var = (ls7) obj;
                fs7 fs7Var = (fs7) obj2;
                ls7Var.getClass();
                fs7Var.getClass();
                int iIntValue6 = ((Number) ((Function1) obj6).invoke(ls7Var)).intValue();
                int iIntValue7 = ((Number) ((Function1) obj5).invoke(ls7Var)).intValue();
                ((bb5) obj4).invoke(Integer.valueOf(iIntValue6), Integer.valueOf(iIntValue7));
                p09 p09VarZ = fs7Var.z(dd3.j(0, -(iIntValue6 + iIntValue7), 1, ((bd3) obj3).a));
                return ls7Var.w(p09VarZ.a, p09VarZ.b + iIntValue6 + iIntValue7, cn4Var, new xr1(iIntValue6, 7, p09VarZ));
            default:
                w4b w4bVar2 = (w4b) obj5;
                izc izcVar2 = (izc) obj4;
                ls7 ls7Var2 = (ls7) obj;
                fs7 fs7Var2 = (fs7) obj2;
                bd3 bd3Var = (bd3) obj3;
                ls7Var2.getClass();
                fs7Var2.getClass();
                int iA = ((fic) obj6).a(ls7Var2);
                int iG = bd3.g(bd3Var.a) - iA;
                if (iG < 0) {
                    iG = 0;
                }
                float fH = w4bVar2.d.e().a.containsKey(y4b.b) ? w4bVar2.d.h() : Float.NaN;
                int iD = iG - (Float.isNaN(fH) ? 0 : pj1.d(qr7.o(Math.min(fH, ((int) (((h17) izcVar2).a() & 4294967295L)) / 2.0f) - iA), 0, iG));
                p09 p09VarZ2 = fs7Var2.z(bd3.a(bd3Var.a, 0, 0, iD, iD, 3));
                return ls7Var2.w(p09VarZ2.a, iG, cn4Var, new e2(p09VarZ2, 26));
        }
    }
}
