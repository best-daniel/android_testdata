package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class du1 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ w10 b;
    public final /* synthetic */ p73 c;

    public /* synthetic */ du1(w10 w10Var, p73 p73Var, int i) {
        this.a = i;
        this.b = w10Var;
        this.c = p73Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                uc2 uc2Var = (uc2) obj;
                uc2Var.getClass();
                w10 w10Var = this.b;
                wye.e(w10Var.c, null, null, new pu1(this.c, uc2Var, w10Var, null, 0), 3);
                break;
            default:
                uc2 uc2Var2 = (uc2) obj;
                uc2Var2.getClass();
                w10 w10Var2 = this.b;
                wye.e(w10Var2.c, null, null, new pu1(this.c, uc2Var2, w10Var2, null, 1), 3);
                break;
        }
        return iicVar;
    }
}
