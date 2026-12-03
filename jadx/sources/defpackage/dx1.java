package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.time.DayOfWeek;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dx1 implements Function3 {
    public final /* synthetic */ int a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ dx1(hn2 hn2Var, nc6 nc6Var, g9c g9cVar, ma5 ma5Var, p24 p24Var, Function1 function1) {
        this.b = hn2Var;
        this.d = nc6Var;
        this.e = g9cVar;
        this.f = ma5Var;
        this.g = p24Var;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object n94Var;
        boolean z;
        int i = this.a;
        iic iicVar = iic.a;
        Object obj4 = this.c;
        Object obj5 = this.g;
        Object obj6 = this.f;
        Object obj7 = this.e;
        Object obj8 = this.d;
        Object obj9 = this.b;
        switch (i) {
            case 0:
                y68 y68Var = (y68) obj9;
                Function1 function1 = (Function1) obj4;
                jh2 jh2Var = (jh2) obj8;
                oh2 oh2Var = (oh2) obj7;
                yr yrVar = (yr) obj6;
                xh3 xh3Var = (xh3) obj5;
                ((Float) obj).getClass();
                ((Float) obj2).getClass();
                ((Boolean) obj3).getClass();
                if (((Boolean) y68Var.getValue()).booleanValue()) {
                    function1.invoke(jh2Var);
                }
                y68 y68Var2 = oh2Var.a;
                Boolean bool = Boolean.FALSE;
                ((tbb) y68Var2).setValue(bool);
                y68Var.setValue(bool);
                if (((Number) yrVar.e()).floatValue() != 0.0f || yrVar.f()) {
                    wye.e(xh3Var, null, null, new ov1(yrVar, null, 2), 3);
                }
                return iicVar;
            case 1:
                x43 x43Var = (x43) obj4;
                ls7 ls7Var = (ls7) obj;
                fs7 fs7Var = (fs7) obj2;
                ls7Var.getClass();
                fs7Var.getClass();
                p09 p09VarZ = fs7Var.z(((bd3) obj3).a);
                double dC = p09VarZ.b / ((p24) obj8).c();
                b53 b53Var = (b53) ((y68) obj9).getValue();
                b53 b53Var2 = new b53(((z43) obj7).g, b53Var.b, b53Var.c, b53Var.d);
                k90 k90Var = (k90) ((y68) obj6).getValue();
                y43 y43Var = new y43(dC, b53Var2, k90Var);
                bb5 bb5Var = (bb5) ((y68) obj5).getValue();
                x43Var.getClass();
                bb5Var.getClass();
                y43 y43Var2 = x43Var.a;
                x43Var.a = y43Var;
                if (y43Var2 == null || y43Var2.a != dC) {
                    if (y43Var2 == null || y43Var2.b.equals(b53Var2)) {
                        n94Var = (y43Var2 == null || y43Var2.c == k90Var) ? o94.a : new n94();
                    } else {
                        n94Var = new p94(fi2.a);
                    }
                    bb5Var.invoke(Double.valueOf(dC), n94Var);
                }
                return ls7Var.w(p09VarZ.a, p09VarZ.b, cn4.a, new e2(p09VarZ, 9));
            default:
                hn2 hn2VarI = (hn2) obj9;
                nc6 nc6Var = (nc6) obj8;
                g9c g9cVar = (g9c) obj7;
                ma5 ma5Var = (ma5) obj6;
                p24 p24Var = (p24) obj5;
                final Function1 function2 = (Function1) obj4;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((yt) obj).getClass();
                final int i2 = 0;
                qc5 qc5Var = (qc5) composer;
                if (qc5Var.V(iIntValue & 1, (iIntValue & 17) != 16)) {
                    if (hn2VarI == null) {
                        hn2VarI = nc6Var.c.I();
                    }
                    final hn2 hn2Var = hn2VarI;
                    if (hn2Var != null) {
                        qc5Var.e0(1332353050);
                        long jE = e72.E(g9cVar, "surfaceScreen", qv2.e, azc.a());
                        Modifier modifierD = m8b.d(r08.b, 1.0f);
                        boolean zG = qc5Var.g(ma5Var) | qc5Var.g(p24Var);
                        Object objS = qc5Var.S();
                        j48 j48Var = s43.a;
                        if (zG || objS == j48Var) {
                            objS = new qi2(ma5Var, p24Var, 1);
                            qc5Var.o0(objS);
                        }
                        Modifier modifierA = dmd.a(naf.g(modifierD, (Function1) objS), ike.w(new lr8[]{new lr8(Float.valueOf(0.0f), new qv2(qv2.c(0.0f, jE))), new lr8(Float.valueOf(0.298f), new qv2(qv2.c(0.8f, jE))), new lr8(Float.valueOf(1.0f), new qv2(jE))}, 0.0f, 0.0f, 14));
                        js7 js7VarC = my0.c(mm5.a, false);
                        int iHashCode = Long.hashCode(qc5Var.T);
                        gx8 gx8VarM = qc5Var.m();
                        Modifier modifierF = gjf.f(qc5Var, modifierA);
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
                        r28 r28Var = nc6Var.x0;
                        r28 r28Var2 = nc6Var.y0;
                        boolean zI = qc5Var.i(hn2Var) | qc5Var.g(function2);
                        Object objS2 = qc5Var.S();
                        if (zI || objS2 == j48Var) {
                            objS2 = new ma5() { // from class: aj2
                                @Override // defpackage.ma5
                                public final Object invoke() {
                                    int i3 = i2;
                                    iic iicVar2 = iic.a;
                                    Function1 function3 = function2;
                                    hn2 hn2Var2 = hn2Var;
                                    switch (i3) {
                                        case 0:
                                            hn2Var2.k(true);
                                            function3.invoke(Boolean.TRUE);
                                            break;
                                        default:
                                            hn2Var2.k(false);
                                            function3.invoke(Boolean.TRUE);
                                            break;
                                    }
                                    return iicVar2;
                                }
                            };
                            qc5Var.o0(objS2);
                        }
                        ma5 ma5Var2 = (ma5) objS2;
                        boolean zI2 = qc5Var.i(hn2Var) | qc5Var.g(function2);
                        Object objS3 = qc5Var.S();
                        if (zI2 || objS3 == j48Var) {
                            z = true;
                            final char c = 1 == true ? 1 : 0;
                            objS3 = new ma5() { // from class: aj2
                                @Override // defpackage.ma5
                                public final Object invoke() {
                                    int i3 = c;
                                    iic iicVar2 = iic.a;
                                    Function1 function3 = function2;
                                    hn2 hn2Var2 = hn2Var;
                                    switch (i3) {
                                        case 0:
                                            hn2Var2.k(true);
                                            function3.invoke(Boolean.TRUE);
                                            break;
                                        default:
                                            hn2Var2.k(false);
                                            function3.invoke(Boolean.TRUE);
                                            break;
                                    }
                                    return iicVar2;
                                }
                            };
                            qc5Var.o0(objS3);
                        } else {
                            z = true;
                        }
                        DayOfWeek dayOfWeek = hn2.z;
                        u9f.a(hn2Var, g9cVar, r28Var, r28Var2, ma5Var2, (ma5) objS3, qc5Var, 8);
                        qc5Var.q(z);
                        qc5Var.q(false);
                    } else {
                        qc5Var.e0(1333581208);
                        qc5Var.q(false);
                    }
                } else {
                    qc5Var.Y();
                }
                return iicVar;
        }
    }

    public /* synthetic */ dx1(x43 x43Var, p24 p24Var, y68 y68Var, z43 z43Var, y68 y68Var2, y68 y68Var3) {
        this.c = x43Var;
        this.d = p24Var;
        this.b = y68Var;
        this.e = z43Var;
        this.f = y68Var2;
        this.g = y68Var3;
    }

    public /* synthetic */ dx1(y68 y68Var, Function1 function1, jh2 jh2Var, oh2 oh2Var, yr yrVar, xh3 xh3Var) {
        this.b = y68Var;
        this.c = function1;
        this.d = jh2Var;
        this.e = oh2Var;
        this.f = yrVar;
        this.g = xh3Var;
    }
}
