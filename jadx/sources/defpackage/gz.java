package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gz implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ w10 b;
    public final /* synthetic */ String c;

    public /* synthetic */ gz(w10 w10Var, String str, int i) {
        this.a = i;
        this.b = w10Var;
        this.c = str;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        String str = this.c;
        w10 w10Var = this.b;
        switch (i) {
            case 0:
                exa exaVar = w10Var.W0;
                exaVar.getClass();
                str.getClass();
                zw9 zw9VarB = exaVar.b(str);
                return zw9VarB != null ? (vwa) zw9VarB.c : new vwa(exaVar.d, null, null, null, 30);
            default:
                w10Var.q0.u(str);
                return iic.a;
        }
    }
}
