package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cc9 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ ec9 c;
    public final /* synthetic */ long d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cc9(ec9 ec9Var, long j, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = ec9Var;
        this.d = j;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        switch (this.a) {
            case 0:
                return new cc9(this.c, this.d, jf3Var, 0);
            default:
                return new cc9(this.c, this.d, jf3Var, 1);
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
        return ((cc9) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        long j = this.d;
        ec9 ec9Var = this.c;
        zh3 zh3Var = zh3.a;
        switch (i) {
            case 0:
                int i2 = this.b;
                if (i2 != 0) {
                    if (i2 == 1) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                float fB = uoc.b(j);
                this.b = 1;
                rib ribVar = ec9.l;
                return ec9Var.f(true, fB, this) == zh3Var ? zh3Var : iicVar;
            default:
                int i3 = this.b;
                if (i3 != 0) {
                    if (i3 == 1) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                float fC = uoc.c(j);
                this.b = 1;
                rib ribVar2 = ec9.l;
                return ec9Var.f(false, fC, this) == zh3Var ? zh3Var : iicVar;
        }
    }
}
