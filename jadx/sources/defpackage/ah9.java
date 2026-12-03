package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ah9 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ dh9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ah9(dh9 dh9Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = dh9Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        dh9 dh9Var = this.c;
        switch (i) {
            case 0:
                return new ah9(dh9Var, jf3Var, 0);
            case 1:
                return new ah9(dh9Var, jf3Var, 1);
            default:
                return new ah9(dh9Var, jf3Var, 2);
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
            case 1:
                break;
        }
        return ((ah9) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        dh9 dh9Var = this.c;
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
                eh9 eh9Var = dh9Var.H1;
                float f = dh9Var.E1 ? 1.0f : 0.0f;
                this.b = 1;
                Object objG = eh9Var.a.g(this, new Float(f));
                if (objG != zh3Var) {
                    objG = iicVar;
                }
                return objG == zh3Var ? zh3Var : iicVar;
            case 1:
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
                if (dh9Var.H1.a.f()) {
                    return iicVar;
                }
                eh9 eh9Var2 = dh9Var.H1;
                float fK = dh9Var.K1.k() / dh9Var.g1();
                this.b = 1;
                Object objG2 = eh9Var2.a.g(this, new Float(fK));
                if (objG2 != zh3Var) {
                    objG2 = iicVar;
                }
                return objG2 == zh3Var ? zh3Var : iicVar;
            default:
                int i4 = this.b;
                if (i4 != 0) {
                    if (i4 == 1 || i4 == 2) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                if (dh9Var.E1) {
                    this.b = 2;
                    if (dh9Var.e1(this) != zh3Var) {
                        return iicVar;
                    }
                } else {
                    this.b = 1;
                    if (dh9Var.d1(this) != zh3Var) {
                        return iicVar;
                    }
                }
                return zh3Var;
        }
    }
}
