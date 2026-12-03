package defpackage;

import androidx.compose.runtime.Composer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ad6 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ df8 b;
    public final /* synthetic */ az2 c;

    public /* synthetic */ ad6(df8 df8Var, az2 az2Var, int i, int i2) {
        this.a = i2;
        this.b = df8Var;
        this.c = az2Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        az2 az2Var = this.c;
        df8 df8Var = this.b;
        Composer composer = (Composer) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                pd6.e(df8Var, az2Var, composer, bc3.h(1));
                break;
            default:
                pd6.n(df8Var, az2Var, composer, bc3.h(1));
                break;
        }
        return iicVar;
    }
}
