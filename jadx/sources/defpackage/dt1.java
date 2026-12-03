package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dt1 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ma5 b;
    public final /* synthetic */ ma5 c;

    public /* synthetic */ dt1(ma5 ma5Var, ma5 ma5Var2, int i) {
        this.a = i;
        this.b = ma5Var;
        this.c = ma5Var2;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        ma5 ma5Var = this.c;
        ma5 ma5Var2 = this.b;
        switch (i) {
            case 0:
                ma5Var2.invoke();
                ma5Var.invoke();
                return iic.a;
            default:
                return Boolean.valueOf(((Boolean) ma5Var2.invoke()).booleanValue() || ((Boolean) ma5Var.invoke()).booleanValue());
        }
    }
}
