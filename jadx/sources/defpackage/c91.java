package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c91 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ i71 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c91(i71 i71Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.d = i71Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        i71 i71Var = this.d;
        switch (i) {
            case 0:
                c91 c91Var = new c91(i71Var, jf3Var, 0);
                c91Var.c = obj;
                return c91Var;
            default:
                c91 c91Var2 = new c91(i71Var, jf3Var, 1);
                c91Var2.c = obj;
                return c91Var2;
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
        return ((c91) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        i71 i71Var = this.d;
        zh3 zh3Var = zh3.a;
        switch (i) {
            case 0:
                int i2 = this.b;
                try {
                    if (i2 == 0) {
                        mwc.g(obj);
                        this.c = null;
                        this.b = 1;
                        obj = i71Var.h(this);
                        if (obj == zh3Var) {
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
                } catch (Throwable unused) {
                    return iicVar;
                }
            default:
                int i3 = this.b;
                try {
                    if (i3 == 0) {
                        mwc.g(obj);
                        this.c = null;
                        this.b = 1;
                        obj = i71Var.h(this);
                        if (obj == zh3Var) {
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
                } catch (Throwable unused2) {
                    return iicVar;
                }
        }
    }
}
