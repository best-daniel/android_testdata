package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ap extends mv6 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ y59 b;
    public final /* synthetic */ y68 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ap(y59 y59Var, y68 y68Var, int i) {
        super(2);
        this.a = i;
        this.b = y59Var;
        this.c = y68Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        y68 y68Var = this.c;
        y59 y59Var = this.b;
        int i2 = 0;
        switch (i) {
            case 0:
                Composer composer = (Composer) obj;
                int iIntValue = ((Number) obj2).intValue();
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qc5Var.Y();
                } else {
                    Object objS = qc5Var.S();
                    j48 j48Var = s43.a;
                    if (objS == j48Var) {
                        objS = jb.F1;
                        qc5Var.o0(objS);
                    }
                    Modifier modifierB = sta.b(r08.b, false, (Function1) objS);
                    boolean zI = qc5Var.i(y59Var);
                    Object objS2 = qc5Var.S();
                    if (zI || objS2 == j48Var) {
                        objS2 = new xo(y59Var, 1);
                        qc5Var.o0(objS2);
                    }
                    Modifier modifierA = rg6.a(waf.f(modifierB, (Function1) objS2), y59Var.getCanCalculatePosition() ? 1.0f : 0.0f);
                    nf4 nf4Var = bp.a;
                    bb5 bb5Var = (bb5) y68Var.getValue();
                    Object objS3 = qc5Var.S();
                    if (objS3 == j48Var) {
                        objS3 = im.c;
                        qc5Var.o0(objS3);
                    }
                    js7 js7Var = (js7) objS3;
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
                    bjf.j(l43.f, qc5Var, js7Var);
                    bjf.j(l43.e, qc5Var, gx8VarM);
                    bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
                    bjf.i(qc5Var, l43.h);
                    bjf.j(l43.d, qc5Var, modifierF);
                    bb5Var.invoke(qc5Var, 0);
                    qc5Var.q(true);
                }
                break;
            default:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                qc5 qc5Var2 = (qc5) composer2;
                if (!qc5Var2.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    qc5Var2.Y();
                } else {
                    jjf.a(bp.b.a(Boolean.TRUE), xse.k(1022273628, new ap(y59Var, y68Var, i2), qc5Var2), qc5Var2, 56);
                }
                break;
        }
        return iicVar;
    }
}
