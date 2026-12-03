package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class b70 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ v1b c;
    public final /* synthetic */ z68 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b70(v1b v1bVar, z68 z68Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = v1bVar;
        this.d = z68Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        z68 z68Var = this.d;
        v1b v1bVar = this.c;
        switch (i) {
            case 0:
                return new b70(v1bVar, z68Var, jf3Var, 0);
            case 1:
                return new b70(v1bVar, z68Var, jf3Var, 1);
            case 2:
                return new b70(v1bVar, z68Var, jf3Var, 2);
            case 3:
                return new b70(v1bVar, z68Var, jf3Var, 3);
            default:
                return new b70(v1bVar, z68Var, jf3Var, 4);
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
                return ((b70) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
            case 1:
                ((b70) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3Var;
            case 2:
                ((b70) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3Var;
            case 3:
                ((b70) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3Var;
            default:
                ((b70) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3Var;
        }
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        z68 z68Var = this.d;
        v1b v1bVar = this.c;
        zh3 zh3Var = zh3.a;
        int i2 = 1;
        switch (i) {
            case 0:
                int i3 = this.b;
                if (i3 == 0) {
                    mwc.g(obj);
                    u25 u25VarB = k1f.b(new j60(v1bVar.d.e, 1));
                    y60 y60Var = new y60(z68Var, 0);
                    this.b = 1;
                    if (u25VarB.collect(y60Var, this) == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i3 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                return iic.a;
            case 1:
                int i4 = this.b;
                if (i4 != 0) {
                    if (i4 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        mwc.g(obj);
                    }
                    return null;
                }
                mwc.g(obj);
                am9 am9Var = v1bVar.d.C.e;
                y60 y60Var2 = new y60(z68Var, i2);
                this.b = 1;
                if (am9Var.a.collect(y60Var2, this) == zh3Var) {
                    return zh3Var;
                }
                rr3.d();
                return null;
            case 2:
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
                am9 am9Var2 = v1bVar.d.C.e;
                y60 y60Var3 = new y60(z68Var, 6);
                this.b = 1;
                if (am9Var2.a.collect(y60Var3, this) == zh3Var) {
                    return zh3Var;
                }
                rr3.d();
                return null;
            case 3:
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
                am9 am9Var3 = v1bVar.d.C.f;
                y60 y60Var4 = new y60(z68Var, 7);
                this.b = 1;
                if (am9Var3.a.collect(y60Var4, this) == zh3Var) {
                    return zh3Var;
                }
                rr3.d();
                return null;
            default:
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
                am9 am9Var4 = v1bVar.d.C.g;
                y60 y60Var5 = new y60(z68Var, 8);
                this.b = 1;
                if (am9Var4.a.collect(y60Var5, this) == zh3Var) {
                    return zh3Var;
                }
                rr3.d();
                return null;
        }
    }
}
