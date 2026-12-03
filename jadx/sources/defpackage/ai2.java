package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ai2 implements bb5 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ boolean b;

    public /* synthetic */ ai2(boolean z) {
        this.b = z;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        boolean z = this.b;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                sxd.e(z, (Composer) obj, bc3.h(1));
                break;
            default:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qc5Var.Y();
                } else {
                    js7 js7VarC = my0.c(mm5.e, false);
                    int iHashCode = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM = qc5Var.m();
                    r08 r08Var = r08.b;
                    Modifier modifierF = gjf.f(qc5Var, r08Var);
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
                    yue.b("Choose", rg6.a(r08Var, z ? 0.0f : 1.0f), gdf.g(16.0d, 400.0d, qc5Var), null, 0, false, 0, 0, null, qc5Var, 6, 1016);
                    if (z) {
                        qc5Var.e0(1120759059);
                        gdf.c(qc5Var, 0);
                    } else {
                        qc5Var.e0(383816488);
                    }
                    qc5Var.q(false);
                    qc5Var.q(true);
                }
                break;
        }
        return iicVar;
    }

    public /* synthetic */ ai2(boolean z, int i) {
        this.b = z;
    }
}
