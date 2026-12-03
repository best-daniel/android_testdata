package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h83 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ c34 b;
    public final /* synthetic */ c34 c;

    public /* synthetic */ h83(c34 c34Var, c34 c34Var2, int i) {
        this.a = i;
        this.b = c34Var;
        this.c = c34Var2;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        double dDoubleValue;
        int i = this.a;
        c34 c34Var = this.c;
        c34 c34Var2 = this.b;
        switch (i) {
            case 0:
                return Boolean.valueOf(((Boolean) c34Var2.getValue()).booleanValue() || ((Boolean) c34Var.getValue()).booleanValue());
            default:
                if (((Boolean) c34Var2.getValue()).booleanValue()) {
                    dDoubleValue = ((double) hyb.f) + ((Number) c34Var.getValue()).doubleValue();
                } else {
                    dDoubleValue = ((Number) c34Var.getValue()).doubleValue();
                }
                return Double.valueOf(dDoubleValue);
        }
    }
}
