package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a12 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ b12 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a12(b12 b12Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.d = b12Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        b12 b12Var = this.d;
        switch (i) {
            case 0:
                a12 a12Var = new a12(b12Var, jf3Var, 0);
                a12Var.c = obj;
                return a12Var;
            case 1:
                a12 a12Var2 = new a12(b12Var, jf3Var, 1);
                a12Var2.c = obj;
                return a12Var2;
            case 2:
                a12 a12Var3 = new a12(b12Var, jf3Var, 2);
                a12Var3.c = obj;
                return a12Var3;
            default:
                a12 a12Var4 = new a12(b12Var, jf3Var, 3);
                a12Var4.c = obj;
                return a12Var4;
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
        return ((a12) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        b12 b12Var = this.d;
        zh3 zh3Var = zh3.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                xh3 xh3Var = (xh3) this.c;
                int i2 = this.b;
                if (i2 == 0) {
                    mwc.g(obj);
                    this.c = xh3Var;
                    this.b = 1;
                    if (zmf.d(1000L, this) == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i2 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                if (qkf.g(xh3Var)) {
                    b12Var.d();
                }
                return iicVar;
            case 1:
                xh3 xh3Var2 = (xh3) this.c;
                int i3 = this.b;
                if (i3 == 0) {
                    mwc.g(obj);
                    d6 d6Var = b12Var.e;
                    Double d = new Double(15.0d);
                    this.c = xh3Var2;
                    this.b = 1;
                    if (d6Var.invoke(d, this) == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i3 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                if (qkf.g(xh3Var2)) {
                    b12Var.h = null;
                    b12Var.f();
                }
                return iicVar;
            case 2:
                xh3 xh3Var3 = (xh3) this.c;
                int i4 = this.b;
                if (i4 == 0) {
                    mwc.g(obj);
                    d6 d6Var2 = b12Var.e;
                    Double d2 = new Double(15.0d);
                    this.c = xh3Var3;
                    this.b = 1;
                    if (d6Var2.invoke(d2, this) == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i4 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                if (qkf.g(xh3Var3)) {
                    b12Var.t = null;
                    if (b12Var.g().n == null) {
                        b12Var.m = false;
                        b12Var.q.clear();
                        b12Var.q();
                        b12Var.e();
                    }
                }
                return iicVar;
            default:
                xh3 xh3Var4 = (xh3) this.c;
                int i5 = this.b;
                if (i5 == 0) {
                    mwc.g(obj);
                    this.c = xh3Var4;
                    this.b = 1;
                    if (zmf.d(1000L, this) == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i5 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                if (qkf.g(xh3Var4)) {
                    b12Var.e();
                }
                return iicVar;
        }
    }
}
