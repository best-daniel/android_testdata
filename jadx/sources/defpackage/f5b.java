package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f5b implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ma b;

    public /* synthetic */ f5b(ma maVar, int i) {
        this.a = i;
        this.b = maVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        qd6 qd6Var;
        qd6 qd6Var2;
        int i = this.a;
        iic iicVar = iic.a;
        ma maVar = this.b;
        String str = (String) obj;
        switch (i) {
            case 0:
                str.getClass();
                wr1 wr1Var = (wr1) ((ej) maVar.c.j).i;
                if ((wr1Var == null || !((Boolean) wr1Var.invoke(str, "")).booleanValue()) && (qd6Var = maVar.l) != null) {
                    qd6Var.invoke(str, Boolean.FALSE);
                }
                break;
            case 1:
                str.getClass();
                wr1 wr1Var2 = (wr1) ((ej) maVar.c.j).i;
                if ((wr1Var2 == null || !((Boolean) wr1Var2.invoke(str, "")).booleanValue()) && (qd6Var2 = maVar.l) != null) {
                    qd6Var2.invoke(str, Boolean.FALSE);
                }
                break;
            default:
                str.getClass();
                qd6 qd6Var3 = maVar.l;
                if (qd6Var3 != null) {
                    qd6Var3.invoke(str, Boolean.TRUE);
                }
                break;
        }
        return iicVar;
    }
}
