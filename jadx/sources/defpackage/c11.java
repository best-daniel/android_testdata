package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c11 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ e11 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c11(e11 e11Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = e11Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        e11 e11Var = this.c;
        switch (i) {
            case 0:
                return new c11(e11Var, jf3Var, 0);
            default:
                return new c11(e11Var, jf3Var, 1);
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
        return ((c11) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        e11 e11Var = this.c;
        zh3 zh3Var = zh3.a;
        switch (i) {
            case 0:
                int i2 = this.b;
                if (i2 == 0) {
                    mwc.g(obj);
                    this.b = 1;
                    if (zmf.d(17L, this) == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i2 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                e11Var.O = null;
                e11Var.N = SystemClock.uptimeMillis();
                e11Var.t(null, "mousemove");
                return iicVar;
            default:
                int i3 = this.b;
                if (i3 == 0) {
                    mwc.g(obj);
                    this.b = 1;
                    if (zmf.d(400L, this) == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i3 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                r01 r01Var = e11Var.Z;
                r01Var.x = null;
                if (r01Var.a != x01.b || r01Var.h || r01Var.e) {
                    return iicVar;
                }
                r01Var.f = true;
                if (!e11Var.s) {
                    e11Var.o(e11Var.m(r01Var.k), e11Var.n(r01Var.l));
                }
                if (!e11Var.I) {
                    return iicVar;
                }
                r01Var.g = true;
                r01Var.i = r01Var.k;
                r01Var.j = r01Var.l;
                e11Var.b.b("medium_impact");
                e11Var.h();
                e11Var.t(0, "mousedown");
                return iicVar;
        }
    }
}
