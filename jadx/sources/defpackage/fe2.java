package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fe2 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ y68 b;
    public final /* synthetic */ sd2 c;
    public final /* synthetic */ y68 d;

    public /* synthetic */ fe2(y68 y68Var, sd2 sd2Var, y68 y68Var2, int i) {
        this.a = i;
        this.b = y68Var;
        this.c = sd2Var;
        this.d = y68Var2;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        iic iicVar = iic.a;
        y68 y68Var = this.d;
        sd2 sd2Var = this.c;
        y68 y68Var2 = this.b;
        switch (i) {
            case 0:
                if (((muc) y68Var2.getValue()) == muc.d) {
                    nwd.h(sd2Var, y68Var2, y68Var);
                }
                break;
            default:
                if (((muc) y68Var2.getValue()) == muc.a) {
                    nwd.h(sd2Var, y68Var2, y68Var);
                }
                break;
        }
        return iicVar;
    }
}
