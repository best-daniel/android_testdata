package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c70 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ w10 c;
    public final /* synthetic */ z68 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c70(w10 w10Var, z68 z68Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = w10Var;
        this.d = z68Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        z68 z68Var = this.d;
        w10 w10Var = this.c;
        switch (i) {
            case 0:
                return new c70(w10Var, z68Var, jf3Var, 0);
            case 1:
                return new c70(w10Var, z68Var, jf3Var, 1);
            case 2:
                return new c70(w10Var, z68Var, jf3Var, 2);
            case 3:
                return new c70(w10Var, z68Var, jf3Var, 3);
            case 4:
                return new c70(w10Var, z68Var, jf3Var, 4);
            case 5:
                return new c70(w10Var, z68Var, jf3Var, 5);
            case 6:
                return new c70(w10Var, z68Var, jf3Var, 6);
            case 7:
                return new c70(w10Var, z68Var, jf3Var, 7);
            case 8:
                return new c70(w10Var, z68Var, jf3Var, 8);
            default:
                return new c70(w10Var, z68Var, jf3Var, 9);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        zh3 zh3Var = zh3.a;
        iic iicVar = iic.a;
        xh3 xh3Var = (xh3) obj;
        jf3 jf3Var = (jf3) obj2;
        switch (i) {
            case 0:
                ((c70) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3Var;
            case 1:
                ((c70) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3Var;
            case 2:
                ((c70) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3Var;
            case 3:
                return ((c70) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
            case 4:
                ((c70) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3Var;
            case 5:
                ((c70) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3Var;
            case 6:
                ((c70) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3Var;
            case 7:
                ((c70) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3Var;
            case 8:
                ((c70) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3Var;
            default:
                ((c70) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3Var;
        }
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        int i2 = 5;
        int i3 = 3;
        int i4 = 2;
        z68 z68Var = this.d;
        w10 w10Var = this.c;
        zh3 zh3Var = zh3.a;
        switch (i) {
            case 0:
                int i5 = this.b;
                if (i5 != 0) {
                    if (i5 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        mwc.g(obj);
                    }
                    return null;
                }
                mwc.g(obj);
                am9 am9Var = w10Var.d1;
                y60 y60Var = new y60(z68Var, i4);
                this.b = 1;
                if (am9Var.a.collect(y60Var, this) == zh3Var) {
                    return zh3Var;
                }
                rr3.d();
                return null;
            case 1:
                int i6 = this.b;
                if (i6 != 0) {
                    if (i6 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        mwc.g(obj);
                    }
                    return null;
                }
                mwc.g(obj);
                am9 am9Var2 = w10Var.F;
                y60 y60Var2 = new y60(z68Var, i3);
                this.b = 1;
                if (am9Var2.a.collect(y60Var2, this) == zh3Var) {
                    return zh3Var;
                }
                rr3.d();
                return null;
            case 2:
                int i7 = this.b;
                if (i7 != 0) {
                    if (i7 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        mwc.g(obj);
                    }
                    return null;
                }
                mwc.g(obj);
                am9 am9Var3 = w10Var.J;
                y60 y60Var3 = new y60(z68Var, i2);
                this.b = 1;
                if (am9Var3.a.collect(y60Var3, this) == zh3Var) {
                    return zh3Var;
                }
                rr3.d();
                return null;
            case 3:
                id0 id0Var = w10Var.S0;
                int i8 = this.b;
                if (i8 == 0) {
                    mwc.g(obj);
                    am9 am9Var4 = id0Var.d().d;
                    am9 am9Var5 = id0Var.d().f;
                    am9 am9Var6 = id0Var.d().k;
                    o90 o90Var = w10Var.F0;
                    ap1 ap1VarA = o35.a(am9Var4, am9Var5, am9Var6, o90Var.d, o90Var.f, o90Var.k);
                    y60 y60Var4 = new y60(z68Var, 9);
                    this.b = 1;
                    if (ap1VarA.collect(y60Var4, this) == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i8 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                return iic.a;
            case 4:
                int i9 = this.b;
                if (i9 != 0) {
                    if (i9 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        mwc.g(obj);
                    }
                    return null;
                }
                mwc.g(obj);
                am9 am9Var7 = w10Var.d1;
                y60 y60Var5 = new y60(z68Var, 10);
                this.b = 1;
                if (am9Var7.a.collect(y60Var5, this) == zh3Var) {
                    return zh3Var;
                }
                rr3.d();
                return null;
            case 5:
                int i10 = this.b;
                if (i10 != 0) {
                    if (i10 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        mwc.g(obj);
                    }
                    return null;
                }
                mwc.g(obj);
                am9 am9Var8 = w10Var.u0.o.k;
                y60 y60Var6 = new y60(z68Var, 11);
                this.b = 1;
                if (am9Var8.a.collect(y60Var6, this) == zh3Var) {
                    return zh3Var;
                }
                rr3.d();
                return null;
            case 6:
                int i11 = this.b;
                if (i11 != 0) {
                    if (i11 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        mwc.g(obj);
                    }
                    return null;
                }
                mwc.g(obj);
                am9 am9Var9 = w10Var.G0.e;
                y60 y60Var7 = new y60(z68Var, 12);
                this.b = 1;
                if (am9Var9.a.collect(y60Var7, this) == zh3Var) {
                    return zh3Var;
                }
                rr3.d();
                return null;
            case 7:
                int i12 = this.b;
                if (i12 != 0) {
                    if (i12 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        mwc.g(obj);
                    }
                    return null;
                }
                mwc.g(obj);
                am9 am9Var10 = w10Var.R0.f;
                y60 y60Var8 = new y60(z68Var, 13);
                this.b = 1;
                if (am9Var10.a.collect(y60Var8, this) == zh3Var) {
                    return zh3Var;
                }
                rr3.d();
                return null;
            case 8:
                int i13 = this.b;
                if (i13 != 0) {
                    if (i13 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        mwc.g(obj);
                    }
                    return null;
                }
                mwc.g(obj);
                am9 am9Var11 = w10Var.F;
                y60 y60Var9 = new y60(z68Var, 14);
                this.b = 1;
                if (am9Var11.a.collect(y60Var9, this) == zh3Var) {
                    return zh3Var;
                }
                rr3.d();
                return null;
            default:
                int i14 = this.b;
                if (i14 != 0) {
                    if (i14 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        mwc.g(obj);
                    }
                    return null;
                }
                mwc.g(obj);
                am9 am9Var12 = w10Var.H;
                y60 y60Var10 = new y60(z68Var, 15);
                this.b = 1;
                if (am9Var12.a.collect(y60Var10, this) == zh3Var) {
                    return zh3Var;
                }
                rr3.d();
                return null;
        }
    }
}
