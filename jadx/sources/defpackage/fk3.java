package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fk3 extends mv6 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fk3(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        super(2);
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        Object objU;
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = 4;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.b;
        Object obj6 = this.c;
        switch (i) {
            case 0:
                Composer composer = (Composer) obj;
                int iIntValue = ((Number) obj2).intValue();
                int i3 = 1;
                qc5 qc5Var = (qc5) composer;
                if (qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    fdc fdcVar = (fdc) obj5;
                    os osVar = new os((f05) obj6, i3);
                    boolean zG = fdcVar.g();
                    aq0 aq0Var = fdcVar.a;
                    j48 j48Var = s43.a;
                    if (zG) {
                        qc5Var.e0(1666827533);
                        qc5Var.q(false);
                        objU = aq0Var.u();
                    } else {
                        qc5Var.e0(1666573488);
                        boolean zG2 = qc5Var.g(fdcVar);
                        objU = qc5Var.S();
                        if (zG2 || objU == j48Var) {
                            abb abbVarP = xze.p();
                            Function1 function1E = abbVarP != null ? abbVarP.e() : null;
                            abb abbVarT = xze.t(abbVarP);
                            try {
                                Object objU2 = aq0Var.u();
                                xze.v(abbVarP, abbVarT, function1E);
                                qc5Var.o0(objU2);
                                objU = objU2;
                            } catch (Throwable th) {
                                xze.v(abbVarP, abbVarT, function1E);
                                throw th;
                            }
                        }
                        qc5Var.q(false);
                    }
                    qc5Var.e0(1378811975);
                    float f = rg6.d(objU, obj4) ? 1.0f : 0.0f;
                    qc5Var.q(false);
                    Float fValueOf = Float.valueOf(f);
                    boolean zG3 = qc5Var.g(fdcVar);
                    Object objS = qc5Var.S();
                    if (zG3 || objS == j48Var) {
                        objS = vbb.b(new f53(fdcVar, 4));
                        qc5Var.o0(objS);
                    }
                    Object value = ((ykb) objS).getValue();
                    qc5Var.e0(1378811975);
                    float f2 = rg6.d(value, obj4) ? 1.0f : 0.0f;
                    qc5Var.q(false);
                    Float fValueOf2 = Float.valueOf(f2);
                    boolean zG4 = qc5Var.g(fdcVar);
                    Object objS2 = qc5Var.S();
                    if (zG4 || objS2 == j48Var) {
                        objS2 = vbb.b(new f53(fdcVar, 5));
                        qc5Var.o0(objS2);
                    }
                    edc edcVarD = iof.d(fdcVar, fValueOf, fValueOf2, (f05) osVar.invoke(((ykb) objS2).getValue(), qc5Var, 0), mof.a, qc5Var, 0);
                    boolean zG5 = qc5Var.g(edcVarD);
                    Object objS3 = qc5Var.S();
                    if (zG5 || objS3 == j48Var) {
                        objS3 = new fi(edcVarD, 12);
                        qc5Var.o0(objS3);
                    }
                    Modifier modifierE = w2f.e(r08.b, (Function1) objS3);
                    z23 z23Var = (z23) obj3;
                    js7 js7VarC = my0.c(mm5.a, false);
                    int iHashCode = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM = qc5Var.m();
                    Modifier modifierF = gjf.f(qc5Var, modifierE);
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
                    bjf.h(qc5Var, Integer.valueOf(iHashCode), l43.g);
                    bjf.i(qc5Var, l43.h);
                    bjf.j(l43.d, qc5Var, modifierF);
                    z23Var.invoke(obj4, qc5Var, 0);
                    qc5Var.q(true);
                } else {
                    qc5Var.Y();
                }
                return iicVar;
            default:
                String str = (String) obj;
                Throwable th2 = (Throwable) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj6;
                oo9 oo9Var = (oo9) obj5;
                if (th2 != null) {
                    oo9Var.a = th2;
                    countDownLatch.countDown();
                } else {
                    gg0 gg0Var = (gg0) gg0.b.getValue();
                    str.getClass();
                    gg0Var.a(str, (String) obj4, new g63(i2, (oo9) obj3, oo9Var, countDownLatch));
                }
                return iicVar;
        }
    }
}
