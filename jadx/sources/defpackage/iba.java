package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class iba implements bb5 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ rba c;
    public final /* synthetic */ String d;
    public final /* synthetic */ db5 e;
    public final /* synthetic */ iz2 f;

    public /* synthetic */ iba(rba rbaVar, String str, db5 db5Var, boolean z, iz2 iz2Var) {
        this.c = rbaVar;
        this.d = str;
        this.e = db5Var;
        this.b = z;
        this.f = iz2Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        db5 db5Var;
        int i = this.a;
        iic iicVar = iic.a;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qc5Var.Y();
                } else {
                    uz4 uz4Var = m8b.c;
                    rba rbaVar = this.c;
                    boolean zI = qc5Var.i(rbaVar);
                    Object objS = qc5Var.S();
                    if (zI || objS == s43.a) {
                        objS = new b9a(rbaVar, 1);
                        qc5Var.o0(objS);
                    }
                    Modifier modifierE = saf.e(uz4Var, (Function1) objS);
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
                    bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
                    bjf.i(qc5Var, l43.h);
                    bjf.j(l43.d, qc5Var, modifierF);
                    String str = this.d;
                    if (str == null || (db5Var = this.e) == null) {
                        qc5Var.e0(-1973682060);
                        tsf.X.o(this.f.e, qc5Var, 48);
                        qc5Var.q(false);
                    } else {
                        qc5Var.e0(-1973773045);
                        db5Var.invoke(str, Boolean.valueOf(this.b), qc5Var, 0);
                        qc5Var.q(false);
                    }
                    qc5Var.q(true);
                }
                break;
            default:
                qc5 qc5Var2 = (qc5) composer;
                if (!qc5Var2.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qc5Var2.Y();
                } else {
                    rba rbaVar2 = this.c;
                    String str2 = this.d;
                    db5 db5Var2 = this.e;
                    boolean z = this.b;
                    z23 z23VarK = xse.k(1174263260, new iba(rbaVar2, str2, db5Var2, z, this.f), qc5Var2);
                    if (z) {
                        qc5Var2.e0(-1265440946);
                        z23VarK.invoke(qc5Var2, 6);
                    } else {
                        qc5Var2.e0(-1265440517);
                        jjf.a(oba.a.a(rbaVar2), z23VarK, qc5Var2, 48);
                    }
                    qc5Var2.q(false);
                }
                break;
        }
        return iicVar;
    }

    public /* synthetic */ iba(boolean z, rba rbaVar, String str, db5 db5Var, iz2 iz2Var) {
        this.b = z;
        this.c = rbaVar;
        this.d = str;
        this.e = db5Var;
        this.f = iz2Var;
    }
}
