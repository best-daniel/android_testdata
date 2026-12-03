package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ci2 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ yr c;
    public final /* synthetic */ rib d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ci2(yr yrVar, rib ribVar, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = yrVar;
        this.d = ribVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        rib ribVar = this.d;
        yr yrVar = this.c;
        switch (i) {
            case 0:
                return new ci2(yrVar, ribVar, jf3Var, 0);
            case 1:
                return new ci2(yrVar, ribVar, jf3Var, 1);
            case 2:
                return new ci2(yrVar, ribVar, jf3Var, 2);
            default:
                return new ci2(yrVar, ribVar, jf3Var, 3);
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
            case 2:
                break;
        }
        return ((ci2) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        zh3 zh3Var = zh3.a;
        switch (i) {
            case 0:
                int i2 = this.b;
                if (i2 == 0) {
                    mwc.g(obj);
                    Float f = new Float(1.0f);
                    this.b = 1;
                    return yr.a(this.c, f, this.d, null, null, this, 12) == zh3Var ? zh3Var : iicVar;
                }
                if (i2 == 1) {
                    mwc.g(obj);
                    return iicVar;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                int i3 = this.b;
                if (i3 == 0) {
                    mwc.g(obj);
                    this.b = 1;
                    if (zmf.d(50L, this) != zh3Var) {
                    }
                    return zh3Var;
                }
                if (i3 != 1) {
                    if (i3 == 2) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                Float f2 = new Float(1.0f);
                this.b = 2;
                if (yr.a(this.c, f2, this.d, null, null, this, 12) != zh3Var) {
                    return iicVar;
                }
                return zh3Var;
            case 2:
                int i4 = this.b;
                if (i4 == 0) {
                    mwc.g(obj);
                    Float f3 = new Float(0.0f);
                    this.b = 1;
                    return yr.a(this.c, f3, this.d, null, null, this, 12) == zh3Var ? zh3Var : iicVar;
                }
                if (i4 == 1) {
                    mwc.g(obj);
                    return iicVar;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                int i5 = this.b;
                if (i5 == 0) {
                    mwc.g(obj);
                    this.b = 1;
                    if (zmf.d(50L, this) != zh3Var) {
                    }
                    return zh3Var;
                }
                if (i5 != 1) {
                    if (i5 == 2) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                Float f4 = new Float(0.0f);
                this.b = 2;
                if (yr.a(this.c, f4, this.d, null, null, this, 12) != zh3Var) {
                    return iicVar;
                }
                return zh3Var;
        }
    }
}
