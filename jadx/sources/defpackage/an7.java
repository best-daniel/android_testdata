package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class an7 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ bn7 b;

    public /* synthetic */ an7(bn7 bn7Var, int i) {
        this.a = i;
        this.b = bn7Var;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        bn7 bn7Var = this.b;
        switch (i) {
            case 0:
                bn7Var.c1();
                return iic.a;
            case 1:
                return new nh8(bn7Var.Q1);
            default:
                uv6 uv6Var = (uv6) ((tbb) bn7Var.O1).getValue();
                return new nh8(uv6Var != null ? uv6Var.P(0L) : 9205357640488583168L);
        }
    }
}
