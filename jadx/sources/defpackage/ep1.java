package defpackage;

import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ep1 extends utb implements bb5 {
    public final /* synthetic */ int a = 0;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ hp1 d;
    public final /* synthetic */ x25 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ep1(hp1 hp1Var, x25 x25Var, Object obj, jf3 jf3Var) {
        super(2, jf3Var);
        this.d = hp1Var;
        this.e = x25Var;
        this.c = obj;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        x25 x25Var = this.e;
        hp1 hp1Var = this.d;
        switch (i) {
            case 0:
                return new ep1(hp1Var, x25Var, this.c, jf3Var);
            default:
                ep1 ep1Var = new ep1(hp1Var, x25Var, jf3Var);
                ep1Var.c = obj;
                return ep1Var;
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
        return ((ep1) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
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
                Function3 function3 = this.d.e;
                Object obj2 = this.c;
                this.b = 1;
                return function3.invoke(this.e, obj2, this) == zh3Var ? zh3Var : iicVar;
            default:
                xh3 xh3Var = (xh3) this.c;
                int i3 = this.b;
                if (i3 != 0) {
                    if (i3 == 1) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oo9 oo9VarL = ksb.l(obj);
                hp1 hp1Var = this.d;
                u25 u25Var = hp1Var.d;
                gp1 gp1Var = new gp1(oo9VarL, xh3Var, hp1Var, this.e, 0);
                this.c = null;
                this.b = 1;
                return u25Var.collect(gp1Var, this) == zh3Var ? zh3Var : iicVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ep1(hp1 hp1Var, x25 x25Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.d = hp1Var;
        this.e = x25Var;
    }
}
