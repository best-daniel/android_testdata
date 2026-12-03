package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class e01 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ m01 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e01(m01 m01Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = m01Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        m01 m01Var = this.c;
        switch (i) {
            case 0:
                return new e01(m01Var, jf3Var, 0);
            case 1:
                return new e01(m01Var, jf3Var, 1);
            case 2:
                return new e01(m01Var, jf3Var, 2);
            case 3:
                return new e01(m01Var, jf3Var, 3);
            default:
                return new e01(m01Var, jf3Var, 4);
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
        }
        return ((e01) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        zh3 zh3Var = zh3.a;
        m01 m01Var = this.c;
        switch (i) {
            case 0:
                int i2 = this.b;
                if (i2 == 0) {
                    mwc.g(obj);
                    this.b = 1;
                    return m01Var.f(this) == zh3Var ? zh3Var : iicVar;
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
                    if (zmf.d(1400L, this) == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i3 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                m01Var.d();
                return iicVar;
            case 2:
                int i4 = this.b;
                if (i4 == 0) {
                    mwc.g(obj);
                    this.b = 1;
                    if (m01Var.g(this) != zh3Var) {
                    }
                    return zh3Var;
                }
                if (i4 != 1) {
                    if (i4 == 2) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                this.b = 2;
                if (m01Var.c(this) != zh3Var) {
                    return iicVar;
                }
                return zh3Var;
            case 3:
                int i5 = this.b;
                if (i5 == 0) {
                    mwc.g(obj);
                    this.b = 1;
                    return m01Var.b(this) == zh3Var ? zh3Var : iicVar;
                }
                if (i5 == 1) {
                    mwc.g(obj);
                    return iicVar;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                int i6 = this.b;
                if (i6 == 0) {
                    mwc.g(obj);
                    this.b = 1;
                    if (zmf.d(1000L, this) != zh3Var) {
                    }
                    return zh3Var;
                }
                if (i6 == 1) {
                    mwc.g(obj);
                } else {
                    if (i6 != 2) {
                        if (i6 == 3) {
                            mwc.g(obj);
                            return iicVar;
                        }
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                this.b = 3;
                if (m01Var.b(this) != zh3Var) {
                    return iicVar;
                }
                return zh3Var;
                if (m01Var.j) {
                    this.b = 3;
                    if (m01Var.b(this) != zh3Var) {
                        return iicVar;
                    }
                } else {
                    this.b = 2;
                    if (m01Var.c(this) != zh3Var) {
                        this.b = 3;
                        if (m01Var.b(this) != zh3Var) {
                            return iicVar;
                        }
                    }
                }
                return zh3Var;
        }
    }
}
