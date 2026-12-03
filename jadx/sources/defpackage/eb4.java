package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class eb4 extends utb implements bb5 {
    public final /* synthetic */ int a = 0;
    public int b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ f05 e;
    public /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb4(float f, float f2, f05 f05Var, fb4 fb4Var, ma5 ma5Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.c = f;
        this.d = f2;
        this.e = f05Var;
        this.f = fb4Var;
        this.g = ma5Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.g;
        switch (i) {
            case 0:
                return new eb4(this.c, this.d, this.e, (fb4) this.f, (ma5) obj2, jf3Var);
            default:
                eb4 eb4Var = new eb4((k89) obj2, this.c, this.d, this.e, jf3Var);
                eb4Var.f = obj;
                return eb4Var;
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
        return ((eb4) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        float f = this.d;
        zh3 zh3Var = zh3.a;
        Object obj2 = this.g;
        switch (i) {
            case 0:
                fb4 fb4Var = (fb4) this.f;
                int i2 = this.b;
                if (i2 == 0) {
                    mwc.g(obj);
                    yr yrVarA = yl3.a(this.c);
                    Float f2 = new Float(f);
                    bb4 bb4Var = new bb4(fb4Var, 3);
                    this.b = 1;
                    if (yr.a(yrVarA, f2, this.e, null, bb4Var, this, 4) == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i2 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                fb4Var.a(f);
                ((ma5) obj2).invoke();
                return iicVar;
            default:
                k89 k89Var = (k89) obj2;
                xh3 xh3Var = (xh3) this.f;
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
                float fFloatValue = ((Number) k89Var.F1.e()).floatValue();
                float f3 = this.c;
                f05 f05Var = this.e;
                if (fFloatValue != f3) {
                    wye.e(xh3Var, null, null, new j89(k89Var, f3, f05Var, null, 0), 3);
                }
                if (((Number) k89Var.G1.e()).floatValue() == f) {
                    return iicVar;
                }
                yr yrVar = k89Var.G1;
                Float f4 = new Float(f);
                this.f = null;
                this.b = 1;
                return yr.a(yrVar, f4, f05Var, null, null, this, 12) == zh3Var ? zh3Var : iicVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb4(k89 k89Var, float f, float f2, f05 f05Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.g = k89Var;
        this.c = f;
        this.d = f2;
        this.e = f05Var;
    }
}
