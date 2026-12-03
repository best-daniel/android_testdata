package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.pickle.client.R;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class es3 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ es3(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        j48 j48Var = s43.a;
        r08 r08Var = r08.b;
        iic iicVar = iic.a;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                Composer composer = (Composer) obj;
                int iIntValue = ((Number) obj2).intValue();
                hxa hxaVar = (hxa) obj3;
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qc5Var.Y();
                } else {
                    String strB = s5f.b(qc5Var, R.string.m3c_dialog);
                    Modifier modifier = (Modifier) hxaVar.c;
                    gq8 gq8Var = xh.a;
                    Modifier modifierO = m8b.o(modifier, 280.0f, 0.0f, 560.0f, 10);
                    boolean zG = qc5Var.g(strB);
                    Object objS = qc5Var.S();
                    if (zG || objS == j48Var) {
                        objS = new ad2(strB, 21);
                        qc5Var.o0(objS);
                    }
                    Modifier modifierE = modifierO.e(sta.b(r08Var, false, (Function1) objS));
                    js7 js7VarC = my0.c(mm5.a, true);
                    int iB = cjf.b(qc5Var);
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
                    nr nrVar = l43.g;
                    if (qc5Var.S || !rg6.d(qc5Var.S(), Integer.valueOf(iB))) {
                        hh3.v(iB, qc5Var, iB, nrVar);
                    }
                    bjf.j(l43.d, qc5Var, modifierF);
                    hh3.u(0, (z23) hxaVar.e, qc5Var, true);
                }
                break;
            case 1:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                qc5 qc5Var2 = (qc5) composer2;
                if (!qc5Var2.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    qc5Var2.Y();
                } else {
                    if (1.0f <= 0.0d) {
                        m86.a("invalid weight; must be greater than zero");
                    }
                    Modifier modifierL = xbf.l(new bx6(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0.0f, 0.0f, 0.0f, 0.0f, 10);
                    z23 z23Var = (z23) obj3;
                    js7 js7VarC2 = my0.c(mm5.a, false);
                    int iB2 = cjf.b(qc5Var2);
                    gx8 gx8VarM2 = qc5Var2.m();
                    Modifier modifierF2 = gjf.f(qc5Var2, modifierL);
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
                    nr nrVar2 = l43.g;
                    if (qc5Var2.S || !rg6.d(qc5Var2.S(), Integer.valueOf(iB2))) {
                        hh3.v(iB2, qc5Var2, iB2, nrVar2);
                    }
                    bjf.j(l43.d, qc5Var2, modifierF2);
                    hh3.u(0, z23Var, qc5Var2, true);
                }
                break;
            case 2:
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                qc5 qc5Var3 = (qc5) composer3;
                if (!qc5Var3.V(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    qc5Var3.Y();
                } else {
                    Object objS2 = qc5Var3.S();
                    if (objS2 == j48Var) {
                        objS2 = new hg7(9);
                        qc5Var3.o0(objS2);
                    }
                    Modifier modifierB = sta.b(r08Var, false, (Function1) objS2);
                    y68 y68Var = (y68) obj3;
                    js7 js7VarC3 = my0.c(mm5.a, false);
                    int iB3 = cjf.b(qc5Var3);
                    gx8 gx8VarM3 = qc5Var3.m();
                    Modifier modifierF3 = gjf.f(qc5Var3, modifierB);
                    m43.r.getClass();
                    f63 f63Var3 = l43.b;
                    qc5Var3.i0();
                    if (qc5Var3.S) {
                        qc5Var3.l(f63Var3);
                    } else {
                        qc5Var3.r0();
                    }
                    bjf.j(l43.f, qc5Var3, js7VarC3);
                    bjf.j(l43.e, qc5Var3, gx8VarM3);
                    nr nrVar3 = l43.g;
                    if (qc5Var3.S || !rg6.d(qc5Var3.S(), Integer.valueOf(iB3))) {
                        hh3.v(iB3, qc5Var3, iB3, nrVar3);
                    }
                    bjf.j(l43.d, qc5Var3, modifierF3);
                    ((bb5) y68Var.getValue()).invoke(qc5Var3, 0);
                    qc5Var3.q(true);
                }
                break;
            default:
                Composer composer4 = (Composer) obj;
                int iIntValue4 = ((Number) obj2).intValue();
                qc5 qc5Var4 = (qc5) composer4;
                if (!qc5Var4.V(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    qc5Var4.Y();
                } else {
                    c5c.d((String) obj3, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var4, 0, 0, 262142);
                }
                break;
        }
        return iicVar;
    }
}
