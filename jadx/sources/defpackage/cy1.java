package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cy1 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ol5 b;
    public final /* synthetic */ ma5 c;

    public /* synthetic */ cy1(ol5 ol5Var, ma5 ma5Var, int i) {
        this.a = i;
        this.b = ol5Var;
        this.c = ma5Var;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        iic iicVar = iic.a;
        ma5 ma5Var = this.c;
        ol5 ol5Var = this.b;
        switch (i) {
            case 0:
                ol5Var.b("light_impact");
                ma5Var.invoke();
                break;
            case 1:
                if (ol5Var != null) {
                    ol5Var.b("light_impact");
                }
                ma5Var.invoke();
                break;
            default:
                ol5Var.b("light_impact");
                ma5Var.invoke();
                break;
        }
        return iicVar;
    }
}
