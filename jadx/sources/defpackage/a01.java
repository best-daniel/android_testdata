package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a01 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ws6 b;

    public /* synthetic */ a01(ws6 ws6Var, int i) {
        this.a = i;
        this.b = ws6Var;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        double dDoubleValue;
        ys6 ys6Var;
        int i = this.a;
        ws6 ws6Var = this.b;
        switch (i) {
            case 0:
                if (ws6Var == null || (ys6Var = (ys6) ((tbb) ws6Var.d).getValue()) == null) {
                    dDoubleValue = ws6Var != null ? ((Number) ((tbb) ws6Var.f).getValue()).doubleValue() : 0.0d;
                } else {
                    dDoubleValue = ys6Var.b;
                }
                return Double.valueOf(dDoubleValue);
            case 1:
                return Boolean.valueOf(((tbb) ws6Var.d).getValue() == null);
            default:
                ys6 ys6Var2 = (ys6) ((tbb) ws6Var.d).getValue();
                if (ys6Var2 != null) {
                    return new et6(ys6Var2.a, ys6Var2.b);
                }
                return null;
        }
    }
}
