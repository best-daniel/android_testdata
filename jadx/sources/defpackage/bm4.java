package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bm4 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ gm4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bm4(gm4 gm4Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.b = gm4Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        gm4 gm4Var = this.b;
        switch (i) {
            case 0:
                return new bm4(gm4Var, jf3Var, 0);
            default:
                return new bm4(gm4Var, jf3Var, 1);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        xh3 xh3Var = (xh3) obj;
        jf3 jf3Var = (jf3) obj2;
        switch (i) {
            case 0:
                ((bm4) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                break;
            default:
                ((bm4) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                break;
        }
        return iicVar;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        gm4 gm4Var = this.b;
        switch (i) {
            case 0:
                mwc.g(obj);
                gm4Var.z1 = gm4Var.a();
                rl4 rl4Var = gm4Var.A1;
                if (rl4Var != null) {
                    rl4Var.a.b();
                    return iicVar;
                }
                rg6.l("bodyAdapter");
                throw null;
            default:
                mwc.g(obj);
                boolean z = gm4.C1;
                gm4Var.c();
                return iicVar;
        }
    }
}
