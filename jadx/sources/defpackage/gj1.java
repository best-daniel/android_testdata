package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gj1 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ qf1 b;

    public /* synthetic */ gj1(qf1 qf1Var, int i) {
        this.a = i;
        this.b = qf1Var;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        boolean zI;
        int i = this.a;
        qf1 qf1Var = this.b;
        switch (i) {
            case 0:
                zI = tg5.i(qf1Var);
                break;
            default:
                ff1 ff1Var = gf1.o;
                gf1 gf1Var = qf1Var.b;
                ff1Var.getClass();
                zI = ff1.c(gf1Var);
                break;
        }
        return Boolean.valueOf(zI);
    }
}
