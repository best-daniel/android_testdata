package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bl9 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ al9 d;
    public final /* synthetic */ bb5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bl9(al9 al9Var, bb5 bb5Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.d = al9Var;
        this.e = bb5Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        bb5 bb5Var = this.e;
        al9 al9Var = this.d;
        switch (i) {
            case 0:
                bl9 bl9Var = new bl9(al9Var, bb5Var, jf3Var, 0);
                bl9Var.c = obj;
                return bl9Var;
            default:
                bl9 bl9Var2 = new bl9(al9Var, bb5Var, jf3Var, 1);
                bl9Var2.c = obj;
                return bl9Var2;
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
        return ((bl9) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        zh3 zh3Var = zh3.a;
        al9 al9Var = this.d;
        bb5 bb5Var = this.e;
        jf3 jf3Var = null;
        switch (i) {
            case 0:
                int i2 = this.b;
                if (i2 == 0) {
                    mwc.g(obj);
                    xh3 xh3Var = (xh3) this.c;
                    if (!al9Var.a()) {
                        this.b = 1;
                        Object objInvoke = bb5Var.invoke(xh3Var, this);
                        return objInvoke == zh3Var ? zh3Var : objInvoke;
                    }
                } else {
                    if (i2 == 1) {
                        mwc.g(obj);
                        return obj;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
            default:
                int i3 = this.b;
                if (i3 == 0) {
                    mwc.g(obj);
                    xh3 xh3Var2 = (xh3) this.c;
                    if (!al9Var.a()) {
                        String name = Thread.currentThread().getName();
                        name.getClass();
                        int i4 = 0;
                        if (zob.t(name, "LK_RTC_THREAD", false)) {
                            this.b = 1;
                            Object objInvoke2 = bb5Var.invoke(xh3Var2, this);
                            if (objInvoke2 != zh3Var) {
                                return objInvoke2;
                            }
                        } else {
                            xx3 xx3VarA = wye.a(xh3Var2, cl9.b, null, new bl9(al9Var, bb5Var, jf3Var, i4), 2);
                            this.b = 2;
                            Object objW = xx3VarA.w(this);
                            if (objW != zh3Var) {
                                return objW;
                            }
                        }
                        return zh3Var;
                    }
                } else {
                    if (i3 == 1 || i3 == 2) {
                        mwc.g(obj);
                        return obj;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }
}
