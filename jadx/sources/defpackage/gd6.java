package defpackage;

import androidx.compose.runtime.Composer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gd6 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ df8 b;
    public final /* synthetic */ bu9 c;

    public /* synthetic */ gd6(df8 df8Var, bu9 bu9Var, int i, int i2) {
        this.a = i2;
        this.b = df8Var;
        this.c = bu9Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        bu9 bu9Var = this.c;
        df8 df8Var = this.b;
        Composer composer = (Composer) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                pd6.d(df8Var, bu9Var, composer, bc3.h(1));
                break;
            default:
                pd6.c(df8Var, bu9Var, composer, bc3.h(1));
                break;
        }
        return iicVar;
    }
}
