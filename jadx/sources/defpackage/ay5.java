package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ay5 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ dy5 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ay5(dy5 dy5Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = dy5Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        dy5 dy5Var = this.c;
        switch (i) {
            case 0:
                return new ay5(dy5Var, jf3Var, 0);
            default:
                return new ay5(dy5Var, jf3Var, 1);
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
        return ((ay5) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        dy5 dy5Var = this.c;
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
                u25 u25VarA = dy5Var.a.a();
                nn nnVar = new nn(dy5Var, 8);
                this.b = 1;
                return u25VarA.collect(nnVar, this) == zh3Var ? zh3Var : iicVar;
            default:
                int i3 = this.b;
                if (i3 == 0) {
                    mwc.g(obj);
                    this.b = 1;
                    if (zmf.d(3000L, this) == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i3 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                dy5Var.n = true;
                qkf.c(dy5Var.f, null);
                return iicVar;
        }
    }
}
