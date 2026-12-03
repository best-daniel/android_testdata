package defpackage;

import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ezb extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ Function3 c;
    public final /* synthetic */ b89 d;
    public final /* synthetic */ b59 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ezb(Function3 function3, b89 b89Var, b59 b59Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = function3;
        this.d = b89Var;
        this.e = b59Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        switch (this.a) {
            case 0:
                return new ezb(this.c, this.d, this.e, jf3Var, 0);
            default:
                return new ezb(this.c, this.d, this.e, jf3Var, 1);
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
        return ((ezb) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        b59 b59Var = this.e;
        b89 b89Var = this.d;
        Function3 function3 = this.c;
        zh3 zh3Var = zh3.a;
        switch (i) {
            case 0:
                int i2 = this.b;
                if (i2 == 0) {
                    mwc.g(obj);
                    nh8 nh8Var = new nh8(b59Var.c);
                    this.b = 1;
                    return function3.invoke(b89Var, nh8Var, this) == zh3Var ? zh3Var : iicVar;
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
                    nh8 nh8Var2 = new nh8(b59Var.c);
                    this.b = 1;
                    return function3.invoke(b89Var, nh8Var2, this) == zh3Var ? zh3Var : iicVar;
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
