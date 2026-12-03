package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cf6 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ rd6 b;

    public /* synthetic */ cf6(rd6 rd6Var, int i) {
        this.a = i;
        this.b = rd6Var;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        iic iicVar = iic.a;
        rd6 rd6Var = this.b;
        switch (i) {
            case 0:
                ((clb) rd6Var.j.c).setValue(null);
                break;
            case 1:
                rd6Var.c(pf6.b);
                break;
            default:
                rd6Var.i.c = true;
                break;
        }
        return iicVar;
    }
}
