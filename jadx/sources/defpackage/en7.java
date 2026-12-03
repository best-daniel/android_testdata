package defpackage;

import androidx.compose.runtime.Composer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class en7 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ k20 b;
    public final /* synthetic */ y68 c;

    public /* synthetic */ en7(k20 k20Var, y68 y68Var, int i) {
        this.a = i;
        this.b = k20Var;
        this.c = y68Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        y68 y68Var = this.c;
        k20 k20Var = this.b;
        int i2 = 1;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qc5Var.Y();
                } else {
                    hud.f(xse.k(2019189781, new en7(k20Var, y68Var, i2), qc5Var), qc5Var, 6);
                }
                break;
            default:
                qc5 qc5Var2 = (qc5) composer;
                if (!qc5Var2.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qc5Var2.Y();
                } else {
                    i1a.k(k20Var, (oz8) ((tbb) y68Var).getValue(), qc5Var2, k20.i | (oz8.c << 3));
                }
                break;
        }
        return iicVar;
    }
}
