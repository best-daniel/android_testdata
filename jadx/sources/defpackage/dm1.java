package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dm1 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ dr8 c;
    public final /* synthetic */ nm1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dm1(dr8 dr8Var, nm1 nm1Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = dr8Var;
        this.d = nm1Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        nm1 nm1Var = this.d;
        dr8 dr8Var = this.c;
        switch (i) {
            case 0:
                return new dm1(dr8Var, nm1Var, jf3Var, 0);
            default:
                return new dm1(dr8Var, nm1Var, jf3Var, 1);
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
        return ((dm1) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        iic iicVar = iic.a;
        nm1 nm1Var = this.d;
        dr8 dr8Var = this.c;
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
                c4b c4bVar = dr8Var.p.a;
                cm1 cm1Var = new cm1(nm1Var, 0);
                this.b = 1;
                c4b.m(c4bVar, cm1Var, this);
                return zh3Var;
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
                yp3 yp3VarE = m0f.e(new em1(dr8Var, 0));
                cm1 cm1Var2 = new cm1(nm1Var, 1);
                this.b = 1;
                return yp3VarE.collect(cm1Var2, this) == zh3Var ? zh3Var : iicVar;
        }
    }
}
