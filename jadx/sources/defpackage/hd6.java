package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hd6 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ df8 b;
    public final /* synthetic */ Modifier c;
    public final /* synthetic */ Modifier d;

    public /* synthetic */ hd6(df8 df8Var, Modifier modifier, Modifier modifier2, int i) {
        this.a = i;
        this.b = df8Var;
        this.c = modifier;
        this.d = modifier2;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        df8 df8Var = this.b;
        Modifier modifier = this.d;
        Modifier modifier2 = this.c;
        iic iicVar = iic.a;
        Composer composer = (Composer) obj;
        Integer num = (Integer) obj2;
        switch (i) {
            case 0:
                int iIntValue = num.intValue();
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qc5Var.Y();
                } else {
                    pd6.a(df8Var, modifier2, df8Var.f.e(modifier), qc5Var, 0);
                }
                break;
            case 1:
                num.getClass();
                pd6.a(df8Var, modifier2, modifier, composer, bc3.h(1));
                break;
            case 2:
                num.getClass();
                pd6.a(df8Var, modifier2, modifier, composer, bc3.h(1));
                break;
            case 3:
                int iIntValue2 = num.intValue();
                qc5 qc5Var2 = (qc5) composer;
                if (!qc5Var2.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    qc5Var2.Y();
                } else {
                    this.b.a(this.c, this.d, qc5Var2, 0, 0);
                }
                break;
            case 4:
                num.getClass();
                pd6.a(df8Var, modifier2, modifier, composer, bc3.h(1));
                break;
            default:
                int iIntValue3 = num.intValue();
                qc5 qc5Var3 = (qc5) composer;
                if (!qc5Var3.V(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    qc5Var3.Y();
                } else {
                    df8 df8Var2 = this.b;
                    df8Var2.a(modifier2.e(df8Var2.e), df8Var2.f.e(modifier), qc5Var3, 0, 0);
                }
                break;
        }
        return iicVar;
    }

    public /* synthetic */ hd6(df8 df8Var, Modifier modifier, Modifier modifier2, int i, int i2) {
        this.a = i2;
        this.b = df8Var;
        this.c = modifier;
        this.d = modifier2;
    }
}
