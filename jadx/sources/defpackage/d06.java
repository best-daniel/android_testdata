package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d06 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ y68 e;
    public final /* synthetic */ y68 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d06(boolean z, long j, y68 y68Var, y68 y68Var2, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = z;
        this.d = j;
        this.e = y68Var;
        this.f = y68Var2;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        switch (this.a) {
            case 0:
                return new d06(this.c, this.d, this.e, this.f, jf3Var, 0);
            default:
                return new d06(this.c, this.d, this.e, this.f, jf3Var, 1);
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
        return ((d06) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        long j = this.d;
        zh3 zh3Var = zh3.a;
        boolean z = this.c;
        y68 y68Var = this.e;
        iic iicVar = iic.a;
        y68 y68Var2 = this.f;
        switch (i) {
            case 0:
                int i2 = this.b;
                if (i2 == 0) {
                    mwc.g(obj);
                    if (z != ((Boolean) y68Var.getValue()).booleanValue()) {
                        y68Var.setValue(Boolean.valueOf(z));
                        if (z) {
                            y68Var2.setValue(Boolean.FALSE);
                        } else {
                            this.b = 1;
                            if (zmf.d(j, this) == zh3Var) {
                                return zh3Var;
                            }
                        }
                    }
                    return iicVar;
                }
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                y68Var2.setValue(Boolean.TRUE);
                return iicVar;
            default:
                int i3 = this.b;
                if (i3 == 0) {
                    mwc.g(obj);
                    if (z != ((Boolean) y68Var.getValue()).booleanValue()) {
                        y68Var.setValue(Boolean.valueOf(z));
                        if (z) {
                            y68Var2.setValue(Boolean.FALSE);
                        } else {
                            this.b = 1;
                            if (zmf.d(j, this) == zh3Var) {
                                return zh3Var;
                            }
                        }
                    }
                    return iicVar;
                }
                if (i3 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                y68Var2.setValue(Boolean.TRUE);
                return iicVar;
        }
    }
}
