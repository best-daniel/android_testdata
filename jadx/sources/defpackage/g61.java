package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g61 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ nq8 b;
    public final /* synthetic */ i46 c;

    public /* synthetic */ g61(nq8 nq8Var, i46 i46Var, int i) {
        this.a = i;
        this.b = nq8Var;
        this.c = i46Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        i46 i46Var = this.c;
        nq8 nq8Var = this.b;
        int iIntValue = ((Integer) obj).intValue();
        int iIntValue2 = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                nq8Var.c(i46Var, iIntValue, iIntValue2);
                break;
            default:
                nq8Var.c(i46Var, iIntValue, iIntValue2);
                break;
        }
        return iicVar;
    }
}
