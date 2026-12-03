package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hn1 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public float c;
    public /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hn1(float f, Object obj, Object obj2, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = f;
        this.d = obj;
        this.e = obj2;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.e;
        switch (i) {
            case 0:
                return new hn1((pz0) this.d, (yia) obj2, this.c, jf3Var, 0);
            case 1:
                return new hn1((yr) this.d, (rib) obj2, this.c, jf3Var, 1);
            case 2:
                return new hn1(this.c, (f05) this.d, (fb4) obj2, jf3Var, 2);
            case 3:
                return new hn1((yr) this.d, this.c, (f05) obj2, jf3Var, 3);
            case 4:
                return new hn1(this.c, (tqa) this.d, (n98) obj2, jf3Var, 4);
            case 5:
                return new hn1((zp) this.d, this.c, (fu) obj2, jf3Var, 5);
            case 6:
                return new hn1((oub) this.d, this.c, (f05) obj2, jf3Var, 6);
            default:
                hn1 hn1Var = new hn1((fdc) obj2, jf3Var);
                hn1Var.d = obj;
                return hn1Var;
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
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
        }
        return ((hn1) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Object objA2;
        xh3 xh3Var;
        float fH;
        int i = this.a;
        iic iicVar = iic.a;
        Object obj2 = this.e;
        zh3 zh3Var = zh3.a;
        int i2 = 1;
        switch (i) {
            case 0:
                int i3 = this.b;
                if (i3 == 0) {
                    mwc.g(obj);
                    float f = this.c;
                    this.b = 1;
                    objA = ((b25) ((pz0) this.d).b).a((yia) obj2, f, this);
                    if (objA == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i3 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                    objA = obj;
                }
                return new Float(((Number) objA).floatValue());
            case 1:
                int i4 = this.b;
                if (i4 == 0) {
                    mwc.g(obj);
                    Float f2 = new Float((1.0f - ((Number) ((yr) this.d).e()).floatValue()) * this.c);
                    this.b = 1;
                    return yr.a((yr) this.d, new Float(1.0f), (rib) obj2, f2, null, this, 8) == zh3Var ? zh3Var : iicVar;
                }
                if (i4 == 1) {
                    mwc.g(obj);
                    return iicVar;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                fb4 fb4Var = (fb4) obj2;
                int i5 = this.b;
                if (i5 == 0) {
                    mwc.g(obj);
                    yr yrVarA = yl3.a(this.c);
                    Float f3 = new Float(0.0f);
                    f05 f05Var = (f05) this.d;
                    bb4 bb4Var = new bb4(fb4Var, 4);
                    this.b = 1;
                    if (yr.a(yrVarA, f3, f05Var, null, bb4Var, this, 4) == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i5 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                fb4Var.a(0.0f);
                return iicVar;
            case 3:
                int i6 = this.b;
                if (i6 == 0) {
                    mwc.g(obj);
                    this.b = 1;
                    return yr.a((yr) this.d, new Float(this.c), (f05) obj2, null, null, this, 12) == zh3Var ? zh3Var : iicVar;
                }
                if (i6 == 1) {
                    mwc.g(obj);
                    return iicVar;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                tqa tqaVar = (tqa) this.d;
                float f4 = this.c;
                int i7 = this.b;
                if (i7 == 0) {
                    mwc.g(obj);
                    if (f4 > 0.0f) {
                        this.b = 1;
                        if (tqaVar.F0(f4, ((tbb) tqaVar.b).getValue(), this) != zh3Var) {
                        }
                    }
                    return zh3Var;
                }
                if (i7 != 1) {
                    if (i7 == 2) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                if (f4 != 0.0f) {
                    return iicVar;
                }
                n98 n98Var = (n98) obj2;
                this.b = 2;
                fdc fdcVar = tqaVar.e;
                if (fdcVar == null || ((rg6.d(((tbb) tqaVar.c).getValue(), n98Var) && rg6.d(((tbb) tqaVar.b).getValue(), n98Var)) || (objA2 = k78.a(tqaVar.z1, new oqa(tqaVar, n98Var, fdcVar, (jf3) null), this)) != zh3Var)) {
                    objA2 = iicVar;
                }
                if (objA2 != zh3Var) {
                    return iicVar;
                }
                return zh3Var;
            case 5:
                int i8 = this.b;
                if (i8 == 0) {
                    mwc.g(obj);
                    this.b = 1;
                    return yr.a((yr) ((zp) this.d).c, new Float(this.c), (fu) obj2, null, null, this, 12) == zh3Var ? zh3Var : iicVar;
                }
                if (i8 == 1) {
                    mwc.g(obj);
                    return iicVar;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                float f5 = this.c;
                oub oubVar = (oub) this.d;
                mbb mbbVar = oubVar.h;
                int i9 = this.b;
                if (i9 == 0) {
                    mwc.g(obj);
                    kub kubVar = new kub(oubVar, i2);
                    this.b = 1;
                    if (yr.a(yl3.a(mbbVar.k()), new Float(f5), (f05) obj2, null, kubVar, this, 4) == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i9 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                mbbVar.m(f5);
                return iicVar;
            default:
                int i10 = this.b;
                if (i10 == 0) {
                    mwc.g(obj);
                    xh3 xh3Var2 = (xh3) this.d;
                    xh3Var = xh3Var2;
                    fH = m6f.h(xh3Var2.t());
                } else {
                    if (i10 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fH = this.c;
                    xh3Var = (xh3) this.d;
                    mwc.g(obj);
                }
                while (qkf.g(xh3Var)) {
                    vr1 vr1Var = new vr1((fdc) obj2, fH, 5);
                    this.d = xh3Var;
                    this.c = fH;
                    this.b = 1;
                    if (djf.g(getContext()).a(vr1Var, this) == zh3Var) {
                        return zh3Var;
                    }
                }
                return iicVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hn1(fdc fdcVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = 7;
        this.e = fdcVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hn1(Object obj, float f, fu fuVar, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.d = obj;
        this.c = f;
        this.e = fuVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hn1(Object obj, Object obj2, float f, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.d = obj;
        this.e = obj2;
        this.c = f;
    }
}
