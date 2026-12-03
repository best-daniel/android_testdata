package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class b9b extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ double c;
    public final /* synthetic */ v7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b9b(double d, v7 v7Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = d;
        this.d = v7Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        switch (this.a) {
            case 0:
                return new b9b(this.c, this.d, jf3Var, 0);
            default:
                return new b9b(this.c, this.d, jf3Var, 1);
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
        return ((b9b) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        v7 v7Var = this.d;
        double d = this.c;
        zh3 zh3Var = zh3.a;
        switch (i) {
            case 0:
                int i2 = this.b;
                if (i2 == 0) {
                    mwc.g(obj);
                    this.b = 1;
                    if (zmf.d((long) (d * 1000.0d), this) == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i2 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                ((clb) v7Var.d).k(null, Boolean.TRUE);
                v7Var.e = (Long) ((ma5) v7Var.c).invoke();
                return iicVar;
            default:
                int i3 = this.b;
                if (i3 == 0) {
                    mwc.g(obj);
                    this.b = 1;
                    if (zmf.d((long) (d * 1000.0d), this) == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i3 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                ((clb) v7Var.d).k(null, Boolean.FALSE);
                return iicVar;
        }
    }
}
