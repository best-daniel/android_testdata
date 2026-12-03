package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fm1 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ nm1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fm1(nm1 nm1Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = nm1Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        nm1 nm1Var = this.c;
        switch (i) {
            case 0:
                return new fm1(nm1Var, jf3Var, 0);
            case 1:
                return new fm1(nm1Var, jf3Var, 1);
            default:
                return new fm1(nm1Var, jf3Var, 2);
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
        return ((fm1) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        nm1 nm1Var = this.c;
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
                yp3 yp3VarE = m0f.e(new b1(nm1Var, 24));
                cm1 cm1Var = new cm1(nm1Var, 2);
                this.b = 1;
                return yp3VarE.collect(cm1Var, this) == zh3Var ? zh3Var : iicVar;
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
                if (!((Boolean) ((tbb) nm1Var.g).getValue()).booleanValue()) {
                    return iicVar;
                }
                this.b = 1;
                return nm1Var.f(this) == zh3Var ? zh3Var : iicVar;
            default:
                int i4 = this.b;
                if (i4 != 0) {
                    if (i4 == 1) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                dr8 dr8Var = nm1Var.a;
                qq qqVar = new qq(2, null, 2);
                this.b = 1;
                return dr8.s(dr8Var, f78.b, qqVar, this) == zh3Var ? zh3Var : iicVar;
        }
    }
}
