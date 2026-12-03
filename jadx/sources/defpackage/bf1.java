package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bf1 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ cf1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bf1(cf1 cf1Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = cf1Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        cf1 cf1Var = this.c;
        switch (i) {
            case 0:
                return new bf1(cf1Var, jf3Var, 0);
            default:
                return new bf1(cf1Var, jf3Var, 1);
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
        return ((bf1) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                zh3 zh3Var = zh3.a;
                int i = this.b;
                if (i == 0) {
                    mwc.g(obj);
                    tg1 tg1Var = this.c.e;
                    vh0 vh0Var = new vh0(8);
                    synchronized (tg1Var.a) {
                        try {
                            if (!tg1Var.g) {
                                if (s9f.n(3, "CXCP")) {
                                    Log.d("CXCP", "Camera is removed, forcing state to CLOSED.");
                                }
                                tg1Var.g = true;
                                ze1 ze1Var = ze1.c;
                                tg1Var.e = ze1Var;
                                tg1Var.f = vh0Var;
                                tg1Var.c(ze1Var, vh0Var);
                                tg1Var.d = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    llc llcVar = this.c.a;
                    this.b = 1;
                    if (llcVar.d(this) == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                return iic.a;
            default:
                cf1 cf1Var = this.c;
                zh3 zh3Var2 = zh3.a;
                int i2 = this.b;
                if (i2 == 0) {
                    mwc.g(obj);
                    llc llcVar2 = cf1Var.a;
                    this.b = 1;
                    if (llcVar2.d(this) == zh3Var2) {
                        return zh3Var2;
                    }
                } else {
                    if (i2 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                qkf.c(cf1Var.d.a, null);
                return iic.a;
        }
    }
}
