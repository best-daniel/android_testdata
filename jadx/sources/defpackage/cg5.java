package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cg5 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ iz2 b;
    public final /* synthetic */ Modifier c;
    public final /* synthetic */ Modifier d;

    public /* synthetic */ cg5(iz2 iz2Var, Modifier modifier, Modifier modifier2, int i) {
        this.a = i;
        this.b = iz2Var;
        this.c = modifier;
        this.d = modifier2;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = 1;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qc5Var.Y();
                } else {
                    pf6.g(xse.k(-1973043989, new cg5(this.b, this.c, this.d, i2), qc5Var), qc5Var, 6);
                }
                break;
            default:
                qc5 qc5Var2 = (qc5) composer;
                if (!qc5Var2.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qc5Var2.Y();
                } else {
                    pd6.f(this.b, this.c, this.d, qc5Var2, 0, 0);
                }
                break;
        }
        return iicVar;
    }
}
