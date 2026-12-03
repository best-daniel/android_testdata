package defpackage;

import androidx.compose.runtime.Composer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bd6 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ df8 b;

    public /* synthetic */ bd6(df8 df8Var, int i) {
        this.a = i;
        this.b = df8Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        df8 df8Var = this.b;
        iic iicVar = iic.a;
        Composer composer = (Composer) obj;
        Integer num = (Integer) obj2;
        switch (i) {
            case 0:
                num.getClass();
                pd6.g(df8Var, composer, bc3.h(1));
                break;
            case 1:
                num.getClass();
                pd6.g(df8Var, composer, bc3.h(1));
                break;
            case 2:
                int iIntValue = num.intValue();
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qc5Var.Y();
                } else {
                    pd6.h(df8Var, qc5Var, 0);
                }
                break;
            case 3:
                num.getClass();
                pd6.h(df8Var, composer, bc3.h(1));
                break;
            default:
                int iIntValue2 = num.intValue();
                qc5 qc5Var2 = (qc5) composer;
                if (!qc5Var2.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    qc5Var2.Y();
                } else {
                    this.b.a(null, null, qc5Var2, 0, 3);
                }
                break;
        }
        return iicVar;
    }

    public /* synthetic */ bd6(df8 df8Var, int i, int i2) {
        this.a = i2;
        this.b = df8Var;
    }
}
