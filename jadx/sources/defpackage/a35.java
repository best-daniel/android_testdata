package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a35 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ u25 c;
    public final /* synthetic */ va9 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a35(u25 u25Var, va9 va9Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = u25Var;
        this.d = va9Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        switch (this.a) {
            case 0:
                return new a35(this.c, this.d, jf3Var, 0);
            default:
                return new a35(this.c, this.d, jf3Var, 1);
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
        return ((a35) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        va9 va9Var = this.d;
        u25 u25Var = this.c;
        zh3 zh3Var = zh3.a;
        switch (i) {
            case 0:
                int i2 = this.b;
                if (i2 == 0) {
                    mwc.g(obj);
                    z25 z25Var = new z25(va9Var, 1);
                    this.b = 1;
                    return u25Var.collect(z25Var, this) == zh3Var ? zh3Var : iicVar;
                }
                if (i2 == 1) {
                    mwc.g(obj);
                    return iicVar;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                int i3 = this.b;
                if (i3 == 0) {
                    mwc.g(obj);
                    z25 z25Var2 = new z25(va9Var, 3);
                    this.b = 1;
                    return u25Var.collect(z25Var2, this) == zh3Var ? zh3Var : iicVar;
                }
                if (i3 == 1) {
                    mwc.g(obj);
                    return iicVar;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
