package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ay9 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public l78 b;
    public by9 c;
    public int d;
    public final /* synthetic */ by9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ay9(by9 by9Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.e = by9Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        by9 by9Var = this.e;
        switch (i) {
            case 0:
                return new ay9(by9Var, jf3Var, 0);
            case 1:
                return new ay9(by9Var, jf3Var, 1);
            case 2:
                return new ay9(by9Var, jf3Var, 2);
            default:
                return new ay9(by9Var, jf3Var, 3);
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
        return ((ay9) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws Throwable {
        n78 n78Var;
        l78 l78Var;
        Throwable th;
        l78 l78Var2;
        l78 l78Var3;
        l78 l78Var4;
        n78 n78Var2;
        l78 l78Var5;
        Throwable th2;
        l78 l78Var6;
        l78 l78Var7;
        n78 n78Var3;
        l78 l78Var8;
        Throwable th3;
        l78 l78Var9;
        l78 l78Var10;
        l78 l78Var11;
        n78 n78Var4;
        l78 l78Var12;
        Throwable th4;
        l78 l78Var13;
        l78 l78Var14;
        l78 l78Var15;
        int i = this.a;
        qac qacVar = qac.d;
        uy7 uy7Var = uy7.a;
        iic iicVar = iic.a;
        by9 by9Var = this.e;
        zh3 zh3Var = zh3.a;
        switch (i) {
            case 0:
                int i2 = this.d;
                try {
                    if (i2 == 0) {
                        mwc.g(obj);
                        n78Var = by9Var.z;
                        this.b = n78Var;
                        this.c = by9Var;
                        this.d = 1;
                        if (n78Var.f(this) != zh3Var) {
                        }
                        l78Var = n78Var;
                        return zh3Var;
                    }
                    if (i2 != 1) {
                        if (i2 != 2) {
                            oq3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        l78Var2 = this.b;
                        try {
                            mwc.g(obj);
                            l78Var3 = l78Var2;
                            l78Var4 = l78Var3;
                            ((n78) l78Var4).h(null);
                            return iicVar;
                        } catch (Throwable th5) {
                            th = th5;
                            ((n78) l78Var2).h(null);
                            throw th;
                        }
                    }
                    by9Var = this.c;
                    l78 l78Var16 = this.b;
                    mwc.g(obj);
                    l78Var = l78Var16;
                    l78Var = n78Var;
                    l78Var4 = l78Var;
                    if (by9Var.A != uy7Var) {
                        this.b = l78Var;
                        this.c = null;
                        this.d = 2;
                        if (by9Var.b(this) != zh3Var) {
                            l78Var3 = l78Var;
                            l78Var4 = l78Var3;
                        }
                        l78Var = n78Var;
                        return zh3Var;
                    }
                    ((n78) l78Var4).h(null);
                    return iicVar;
                } catch (Throwable th6) {
                    l78 l78Var17 = l78Var;
                    th = th6;
                    l78Var2 = l78Var17;
                    ((n78) l78Var2).h(null);
                    throw th;
                }
            case 1:
                int i3 = this.d;
                try {
                    if (i3 == 0) {
                        mwc.g(obj);
                        n78Var2 = by9Var.z;
                        this.b = n78Var2;
                        this.c = by9Var;
                        this.d = 1;
                        if (n78Var2.f(this) != zh3Var) {
                        }
                        l78Var5 = n78Var2;
                        return zh3Var;
                    }
                    if (i3 != 1) {
                        if (i3 != 2) {
                            oq3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        l78Var6 = this.b;
                        try {
                            mwc.g(obj);
                            l78Var7 = l78Var6;
                            ((n78) l78Var7).h(null);
                            return iicVar;
                        } catch (Throwable th7) {
                            th2 = th7;
                            ((n78) l78Var6).h(null);
                            throw th2;
                        }
                    }
                    by9Var = this.c;
                    l78 l78Var18 = this.b;
                    mwc.g(obj);
                    l78Var5 = l78Var18;
                    l78Var5 = n78Var2;
                    this.b = l78Var5;
                    this.c = null;
                    this.d = 2;
                    if (by9Var.b(this) != zh3Var) {
                        l78Var7 = l78Var5;
                        ((n78) l78Var7).h(null);
                        return iicVar;
                    }
                    l78Var5 = n78Var2;
                    return zh3Var;
                } catch (Throwable th8) {
                    l78 l78Var19 = l78Var5;
                    th2 = th8;
                    l78Var6 = l78Var19;
                    ((n78) l78Var6).h(null);
                    throw th2;
                }
            case 2:
                int i4 = this.d;
                try {
                    if (i4 == 0) {
                        mwc.g(obj);
                        n78Var3 = by9Var.z;
                        this.b = n78Var3;
                        this.c = by9Var;
                        this.d = 1;
                        if (n78Var3.f(this) != zh3Var) {
                        }
                        l78Var8 = n78Var3;
                        l78Var11 = l78Var8;
                        return zh3Var;
                    }
                    if (i4 != 1) {
                        if (i4 != 2) {
                            oq3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        l78Var9 = this.b;
                        try {
                            mwc.g(obj);
                            l78Var10 = l78Var9;
                            l78Var11 = l78Var10;
                            l78Var11 = l78Var8;
                            ((n78) l78Var11).h(null);
                            return iicVar;
                        } catch (Throwable th9) {
                            th3 = th9;
                            ((n78) l78Var9).h(null);
                            throw th3;
                        }
                    }
                    by9Var = this.c;
                    l78 l78Var20 = this.b;
                    mwc.g(obj);
                    l78Var8 = l78Var20;
                    l78Var8 = n78Var3;
                    l78Var11 = l78Var8;
                    if (by9Var.A != uy7Var && by9Var.h().B.u(qacVar) == null) {
                        this.b = l78Var8;
                        this.c = null;
                        this.d = 2;
                        if (by9Var.b(this) != zh3Var) {
                            l78Var11 = l78Var8;
                            l78Var10 = l78Var8;
                            l78Var11 = l78Var10;
                        }
                        l78Var8 = n78Var3;
                        l78Var11 = l78Var8;
                        return zh3Var;
                    }
                    l78Var11 = l78Var8;
                    ((n78) l78Var11).h(null);
                    return iicVar;
                } catch (Throwable th10) {
                    l78 l78Var21 = l78Var8;
                    th3 = th10;
                    l78Var9 = l78Var21;
                    ((n78) l78Var9).h(null);
                    throw th3;
                }
            default:
                int i5 = this.d;
                try {
                    if (i5 == 0) {
                        mwc.g(obj);
                        n78Var4 = by9Var.z;
                        this.b = n78Var4;
                        this.c = by9Var;
                        this.d = 1;
                        if (n78Var4.f(this) != zh3Var) {
                        }
                        l78Var12 = n78Var4;
                        return zh3Var;
                    }
                    if (i5 != 1) {
                        if (i5 != 2) {
                            oq3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        l78Var13 = this.b;
                        try {
                            mwc.g(obj);
                            l78Var14 = l78Var13;
                            l78Var15 = l78Var14;
                            l78Var15 = l78Var12;
                            ((n78) l78Var15).h(null);
                            return iicVar;
                        } catch (Throwable th11) {
                            th4 = th11;
                            ((n78) l78Var13).h(null);
                            throw th4;
                        }
                    }
                    by9Var = this.c;
                    l78 l78Var22 = this.b;
                    mwc.g(obj);
                    l78Var12 = l78Var22;
                    l78Var12 = n78Var4;
                    l78Var15 = l78Var12;
                    if (by9Var.A != uy7Var) {
                        if (by9Var.h().B.u(qacVar) == null) {
                            if (!rg6.d(by9Var.B, Boolean.FALSE)) {
                                l78Var15 = l78Var12;
                            }
                        }
                        this.b = l78Var12;
                        this.c = null;
                        this.d = 2;
                        if (by9Var.b(this) != zh3Var) {
                            l78Var14 = l78Var12;
                            l78Var15 = l78Var14;
                        }
                        l78Var12 = n78Var4;
                        return zh3Var;
                    }
                    l78Var15 = l78Var12;
                    ((n78) l78Var15).h(null);
                    return iicVar;
                } catch (Throwable th12) {
                    l78 l78Var23 = l78Var12;
                    th4 = th12;
                    l78Var13 = l78Var23;
                    ((n78) l78Var13).h(null);
                    throw th4;
                }
        }
    }
}
