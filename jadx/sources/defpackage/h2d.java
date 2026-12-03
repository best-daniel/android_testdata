package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h2d extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ i2d c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h2d(i2d i2dVar, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = i2dVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        i2d i2dVar = this.c;
        switch (i) {
            case 0:
                return new h2d(i2dVar, jf3Var, 0);
            default:
                return new h2d(i2dVar, jf3Var, 1);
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
                break;
        }
        return ((h2d) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        i2d i2dVar = this.c;
        zh3 zh3Var = zh3.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                int i2 = this.b;
                if (i2 == 0) {
                    mwc.g(obj);
                    zk zkVar = i2dVar.a;
                    this.b = 1;
                    Object objL = zkVar.Q1.l(this);
                    if (objL != zh3Var) {
                        objL = iicVar;
                    }
                    if (objL == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i2 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                return iicVar;
            default:
                int i3 = this.b;
                if (i3 == 0) {
                    mwc.g(obj);
                    zk zkVar2 = i2dVar.a;
                    this.b = 1;
                    Object objA = zkVar2.R1.a(this);
                    if (objA != zh3Var) {
                        objA = iicVar;
                    }
                    if (objA == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i3 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                return iicVar;
        }
    }
}
