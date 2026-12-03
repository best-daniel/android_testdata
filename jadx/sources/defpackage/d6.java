package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d6 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public /* synthetic */ double c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d6(int i, jf3 jf3Var, int i2) {
        super(i, jf3Var);
        this.a = i2;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        switch (this.a) {
            case 0:
                d6 d6Var = new d6(2, jf3Var, 0);
                d6Var.c = ((Number) obj).doubleValue();
                return d6Var;
            case 1:
                d6 d6Var2 = new d6(2, jf3Var, 1);
                d6Var2.c = ((Number) obj).doubleValue();
                return d6Var2;
            case 2:
                d6 d6Var3 = new d6(2, jf3Var, 2);
                d6Var3.c = ((Number) obj).doubleValue();
                return d6Var3;
            case 3:
                d6 d6Var4 = new d6(2, jf3Var, 3);
                d6Var4.c = ((Number) obj).doubleValue();
                return d6Var4;
            case 4:
                d6 d6Var5 = new d6(2, jf3Var, 4);
                d6Var5.c = ((Number) obj).doubleValue();
                return d6Var5;
            case 5:
                d6 d6Var6 = new d6(2, jf3Var, 5);
                d6Var6.c = ((Number) obj).doubleValue();
                return d6Var6;
            case 6:
                d6 d6Var7 = new d6(2, jf3Var, 6);
                d6Var7.c = ((Number) obj).doubleValue();
                return d6Var7;
            case 7:
                d6 d6Var8 = new d6(2, jf3Var, 7);
                d6Var8.c = ((Number) obj).doubleValue();
                return d6Var8;
            case 8:
                d6 d6Var9 = new d6(2, jf3Var, 8);
                d6Var9.c = ((Number) obj).doubleValue();
                return d6Var9;
            case 9:
                d6 d6Var10 = new d6(2, jf3Var, 9);
                d6Var10.c = ((Number) obj).doubleValue();
                return d6Var10;
            default:
                d6 d6Var11 = new d6(2, jf3Var, 10);
                d6Var11.c = ((Number) obj).doubleValue();
                return d6Var11;
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        double dDoubleValue = ((Number) obj).doubleValue();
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
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
        }
        return ((d6) create(Double.valueOf(dDoubleValue), jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        zh3 zh3Var = zh3.a;
        double d = this.c;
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
                long jMax = (long) (Math.max(d, 0.0d) * 1000.0d);
                this.c = d;
                this.b = 1;
                return zmf.d(jMax, this) == zh3Var ? zh3Var : iicVar;
            case 1:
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
                long jMax2 = (long) (Math.max(d, 0.0d) * 1000.0d);
                this.c = d;
                this.b = 1;
                return zmf.d(jMax2, this) == zh3Var ? zh3Var : iicVar;
            case 2:
                int i4 = this.b;
                if (i4 != 0) {
                    if (i4 == 1) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                long jMax3 = (long) (Math.max(d, 0.0d) * 1000.0d);
                this.c = d;
                this.b = 1;
                return zmf.d(jMax3, this) == zh3Var ? zh3Var : iicVar;
            case 3:
                int i5 = this.b;
                if (i5 != 0) {
                    if (i5 == 1) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                long jMax4 = (long) (Math.max(d, 0.0d) * 1000.0d);
                this.c = d;
                this.b = 1;
                return zmf.d(jMax4, this) == zh3Var ? zh3Var : iicVar;
            case 4:
                int i6 = this.b;
                if (i6 != 0) {
                    if (i6 == 1) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                long jMax5 = (long) (Math.max(d, 0.0d) * 1000.0d);
                this.c = d;
                this.b = 1;
                return zmf.d(jMax5, this) == zh3Var ? zh3Var : iicVar;
            case 5:
                int i7 = this.b;
                if (i7 != 0) {
                    if (i7 == 1) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                long jMax6 = (long) (Math.max(d, 0.0d) * 1000.0d);
                this.c = d;
                this.b = 1;
                return zmf.d(jMax6, this) == zh3Var ? zh3Var : iicVar;
            case 6:
                int i8 = this.b;
                if (i8 != 0) {
                    if (i8 == 1) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                long jMax7 = (long) (Math.max(d, 0.0d) * 1000.0d);
                this.c = d;
                this.b = 1;
                return zmf.d(jMax7, this) == zh3Var ? zh3Var : iicVar;
            case 7:
                int i9 = this.b;
                if (i9 != 0) {
                    if (i9 == 1) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                long jMax8 = (long) (Math.max(d, 0.0d) * 1000.0d);
                this.c = d;
                this.b = 1;
                return zmf.d(jMax8, this) == zh3Var ? zh3Var : iicVar;
            case 8:
                int i10 = this.b;
                if (i10 != 0) {
                    if (i10 == 1) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                long jMax9 = (long) (Math.max(d, 0.0d) * 1000.0d);
                this.c = d;
                this.b = 1;
                return zmf.d(jMax9, this) == zh3Var ? zh3Var : iicVar;
            case 9:
                int i11 = this.b;
                if (i11 != 0) {
                    if (i11 == 1) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                long jMax10 = (long) (Math.max(d, 0.0d) * 1000.0d);
                this.c = d;
                this.b = 1;
                return zmf.d(jMax10, this) == zh3Var ? zh3Var : iicVar;
            default:
                int i12 = this.b;
                if (i12 != 0) {
                    if (i12 == 1) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                long jMax11 = (long) (Math.max(d, 0.0d) * 1000.0d);
                this.c = d;
                this.b = 1;
                return zmf.d(jMax11, this) == zh3Var ? zh3Var : iicVar;
        }
    }
}
