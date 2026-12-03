package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ay3 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ dy3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ay3(dy3 dy3Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = dy3Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        dy3 dy3Var = this.c;
        switch (i) {
            case 0:
                return new ay3(dy3Var, jf3Var, 0);
            case 1:
                return new ay3(dy3Var, jf3Var, 1);
            default:
                return new ay3(dy3Var, jf3Var, 2);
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
        return ((ay3) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        dy3 dy3Var = this.c;
        zh3 zh3Var = zh3.a;
        switch (i) {
            case 0:
                int i2 = this.b;
                if (i2 != 0) {
                    if (i2 == 1) {
                        mwc.g(obj);
                        return obj;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                wkc wkcVarM = dy3Var.m();
                this.b = 1;
                Object objD = wkcVarM.d(this);
                return objD == zh3Var ? zh3Var : objD;
            case 1:
                int i3 = this.b;
                if (i3 != 0) {
                    if (i3 == 1) {
                        mwc.g(obj);
                        return obj;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                wx3 wx3VarL = dy3Var.m().l();
                this.b = 1;
                Object objW = ((i13) wx3VarL).w(this);
                return objW == zh3Var ? zh3Var : objW;
            default:
                int i4 = this.b;
                if (i4 != 0) {
                    if (i4 == 1) {
                        mwc.g(obj);
                        return obj;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                wx3 wx3VarB = dy3Var.m().b();
                this.b = 1;
                Object objW2 = ((i13) wx3VarB).w(this);
                return objW2 == zh3Var ? zh3Var : objW2;
        }
    }
}
