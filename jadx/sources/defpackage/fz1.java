package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fz1 implements bb5 {
    public final /* synthetic */ Object A1;
    public final /* synthetic */ long X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ nc6 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ ykb g;
    public final /* synthetic */ Object y1;
    public final /* synthetic */ cb5 z1;

    public /* synthetic */ fz1(nc6 nc6Var, boolean z, boolean z2, long[] jArr, ol5 ol5Var, Function1 function1, boolean z3, v44 v44Var, ykb ykbVar, long j, boolean z4, long j2) {
        this.d = nc6Var;
        this.b = z;
        this.c = z2;
        this.Z = jArr;
        this.y1 = ol5Var;
        this.z1 = function1;
        this.e = z3;
        this.A1 = v44Var;
        this.g = ykbVar;
        this.X = j;
        this.f = z4;
        this.Y = j2;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        int i = this.a;
        iic iicVar = iic.a;
        r08 r08Var = r08.b;
        j48 j48Var = s43.a;
        Object obj3 = this.A1;
        long j = this.Y;
        long j2 = this.X;
        ykb ykbVar = this.g;
        boolean z2 = this.f;
        cb5 cb5Var = this.z1;
        Object obj4 = this.y1;
        Object obj5 = this.Z;
        nc6 nc6Var = this.d;
        switch (i) {
            case 0:
                final long[] jArr = (long[]) obj5;
                final ol5 ol5Var = (ol5) obj4;
                final Function1 function1 = (Function1) cb5Var;
                final v44 v44Var = (v44) obj3;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qc5Var.Y();
                } else {
                    Modifier modifierL = m8b.l(r08Var, 36.0f);
                    r28 r28Var = nc6Var.x0;
                    final boolean z3 = this.c;
                    boolean zH = qc5Var.h(z3) | qc5Var.i(jArr) | qc5Var.i(ol5Var) | qc5Var.g(function1);
                    final boolean z4 = this.e;
                    boolean zH2 = zH | qc5Var.h(z4) | qc5Var.i(v44Var);
                    Object objS = qc5Var.S();
                    if (zH2 || objS == j48Var) {
                        objS = new ma5() { // from class: qz1
                            @Override // defpackage.ma5
                            public final Object invoke() {
                                boolean z5 = z3;
                                long[] jArr2 = jArr;
                                ol5 ol5Var2 = ol5Var;
                                iic iicVar2 = iic.a;
                                if (z5) {
                                    ol5Var2.b("light_impact");
                                    jArr2[0] = System.nanoTime();
                                    v44Var.a(true);
                                    return iicVar2;
                                }
                                if (System.nanoTime() - jArr2[0] < 500000000) {
                                    return iicVar2;
                                }
                                ol5Var2.b("light_impact");
                                function1.invoke(Boolean.valueOf(z4));
                                return iicVar2;
                            }
                        };
                        z = z3;
                        qc5Var.o0(objS);
                    } else {
                        z = z3;
                    }
                    Modifier modifierB = mx1.B(modifierL, r28Var, null, this.b, null, null, (ma5) objS, qc5Var, 26);
                    boolean zH3 = qc5Var.h(z);
                    Object objS2 = qc5Var.S();
                    if (zH3 || objS2 == j48Var) {
                        objS2 = new it1(z, 8);
                        qc5Var.o0(objS2);
                    }
                    Modifier modifierB2 = sta.b(modifierB, false, (Function1) objS2);
                    js7 js7VarC = my0.c(mm5.e, false);
                    int iHashCode = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM = qc5Var.m();
                    Modifier modifierF = gjf.f(qc5Var, modifierB2);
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
                    boolean zG = qc5Var.g(ykbVar);
                    Object objS3 = qc5Var.S();
                    if (zG || objS3 == j48Var) {
                        objS3 = new iz1(ykbVar, 2);
                        qc5Var.o0(objS3);
                    }
                    t6f.d(0, j2, (ma5) objS3, qc5Var);
                    w50 w50Var = w50.a;
                    Modifier modifierL2 = m8b.l(r08Var, 24.0f);
                    boolean zG2 = qc5Var.g(ykbVar) | qc5Var.h(z2);
                    Object objS4 = qc5Var.S();
                    if (zG2 || objS4 == j48Var) {
                        objS4 = new ho0(ykbVar, z2, 5);
                        qc5Var.o0(objS4);
                    }
                    w50Var.a("composer-icon-plus", w2f.e(modifierL2, (Function1) objS4), new qv2(j), null, null, qc5Var, 196614, 24);
                    Modifier modifierL3 = m8b.l(r08Var, 16.0f);
                    boolean zG3 = qc5Var.g(ykbVar);
                    Object objS5 = qc5Var.S();
                    if (zG3 || objS5 == j48Var) {
                        objS5 = new cv0(ykbVar, 8);
                        qc5Var.o0(objS5);
                    }
                    w50Var.a("chrome-icon-close", w2f.e(modifierL3, (Function1) objS5), new qv2(j), null, null, qc5Var, 196614, 24);
                    qc5Var.q(true);
                }
                break;
            default:
                y68 y68Var = (y68) obj5;
                ma5 ma5Var = (ma5) obj4;
                ma5 ma5Var2 = (ma5) cb5Var;
                ykb ykbVar2 = (ykb) obj3;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                qc5 qc5Var2 = (qc5) composer2;
                if (!qc5Var2.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    qc5Var2.Y();
                } else {
                    Modifier modifierA = rg6.a(m8b.l(r08Var, 36.0f), (!this.b || this.c) ? 1.0f : 0.3f);
                    r28 r28Var2 = nc6Var.x0;
                    boolean zG4 = qc5Var2.g(y68Var) | qc5Var2.g(ma5Var) | qc5Var2.g(ma5Var2);
                    Object objS6 = qc5Var2.S();
                    if (zG4 || objS6 == j48Var) {
                        objS6 = new ol0(12, ma5Var, ma5Var2, y68Var);
                        qc5Var2.o0(objS6);
                    }
                    Modifier modifierB3 = mx1.B(modifierA, r28Var2, null, this.e, null, null, (ma5) objS6, qc5Var2, 26);
                    boolean zH4 = qc5Var2.h(z2);
                    Object objS7 = qc5Var2.S();
                    if (zH4 || objS7 == j48Var) {
                        objS7 = new it1(z2, 7);
                        qc5Var2.o0(objS7);
                    }
                    Modifier modifierB4 = sta.b(modifierB3, false, (Function1) objS7);
                    js7 js7VarC2 = my0.c(mm5.e, false);
                    int iHashCode2 = Long.hashCode(qc5Var2.T);
                    gx8 gx8VarM2 = qc5Var2.m();
                    Modifier modifierF2 = gjf.f(qc5Var2, modifierB4);
                    m43.r.getClass();
                    f63 f63Var2 = l43.b;
                    qc5Var2.i0();
                    if (qc5Var2.S) {
                        qc5Var2.l(f63Var2);
                    } else {
                        qc5Var2.r0();
                    }
                    bjf.j(l43.f, qc5Var2, js7VarC2);
                    bjf.j(l43.e, qc5Var2, gx8VarM2);
                    bjf.j(l43.g, qc5Var2, Integer.valueOf(iHashCode2));
                    bjf.i(qc5Var2, l43.h);
                    bjf.j(l43.d, qc5Var2, modifierF2);
                    boolean zG5 = qc5Var2.g(ykbVar);
                    Object objS8 = qc5Var2.S();
                    if (zG5 || objS8 == j48Var) {
                        objS8 = new iz1(ykbVar, 1);
                        qc5Var2.o0(objS8);
                    }
                    t6f.d(0, j2, (ma5) objS8, qc5Var2);
                    w50 w50Var2 = w50.a;
                    Modifier modifierL4 = m8b.l(r08Var, 24.0f);
                    boolean zG6 = qc5Var2.g(ykbVar);
                    Object objS9 = qc5Var2.S();
                    if (zG6 || objS9 == j48Var) {
                        objS9 = new cv0(ykbVar, 6);
                        qc5Var2.o0(objS9);
                    }
                    w50Var2.a("composer-icon-mic", w2f.e(modifierL4, (Function1) objS9), new qv2(j), null, null, qc5Var2, 196614, 24);
                    Modifier modifierL5 = m8b.l(r08Var, 12.0f);
                    boolean zG7 = qc5Var2.g(ykbVar2);
                    Object objS10 = qc5Var2.S();
                    if (zG7 || objS10 == j48Var) {
                        objS10 = new cv0(ykbVar2, 7);
                        qc5Var2.o0(objS10);
                    }
                    my0.a(dmd.b(w2f.e(modifierL5, (Function1) objS10), j, new qn5(2.5d, 2.5d, 2.5d, 2.5d).a()), qc5Var2, 0);
                    boolean z5 = ((s44) y68Var.getValue()) == s44.b || ((s44) y68Var.getValue()) == s44.d;
                    s42 s42Var = fi2.a;
                    lq3.d(z5, null, cq4.b(s42Var.a(), 2), cq4.c(s42Var.a(), 2), null, xse.k(962484190, new u42(j, 2), qc5Var2), qc5Var2, 196608, 18);
                    qc5Var2.q(true);
                }
                break;
        }
        return iicVar;
    }

    public /* synthetic */ fz1(boolean z, boolean z2, nc6 nc6Var, boolean z3, y68 y68Var, ma5 ma5Var, ma5 ma5Var2, boolean z4, ykb ykbVar, long j, long j2, ykb ykbVar2) {
        this.b = z;
        this.c = z2;
        this.d = nc6Var;
        this.e = z3;
        this.Z = y68Var;
        this.y1 = ma5Var;
        this.z1 = ma5Var2;
        this.f = z4;
        this.g = ykbVar;
        this.X = j;
        this.Y = j2;
        this.A1 = ykbVar2;
    }
}
