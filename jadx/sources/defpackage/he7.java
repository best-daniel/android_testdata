package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class he7 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ yr c;
    public final /* synthetic */ y68 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ he7(yr yrVar, y68 y68Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = yrVar;
        this.d = y68Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        y68 y68Var = this.d;
        yr yrVar = this.c;
        switch (i) {
            case 0:
                return new he7(yrVar, y68Var, jf3Var, 0);
            default:
                return new he7(yrVar, y68Var, jf3Var, 1);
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
        return ((he7) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        y68 y68Var = this.d;
        zh3 zh3Var = zh3.a;
        switch (i) {
            case 0:
                int i2 = this.b;
                if (i2 == 0) {
                    mwc.g(obj);
                    this.b = 1;
                    if (zmf.d(150L, this) != zh3Var) {
                    }
                    return zh3Var;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                y68Var.setValue(Boolean.TRUE);
                Float f = new Float(1.0f);
                uk3 uk3Var = t18.a;
                wec wecVarH = uhd.h(180, 0, t18.f("in"), 2);
                this.b = 2;
                if (yr.a(this.c, f, wecVarH, null, null, this, 12) != zh3Var) {
                    return iicVar;
                }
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
                uk3 uk3Var2 = vqc.a;
                if (!((Boolean) y68Var.getValue()).booleanValue()) {
                    return iicVar;
                }
                Float f2 = new Float(1.0f);
                wec wecVarH2 = uhd.h(200, 0, vqc.a, 2);
                this.b = 1;
                return yr.a(this.c, f2, wecVarH2, null, null, this, 12) == zh3Var ? zh3Var : iicVar;
        }
    }
}
