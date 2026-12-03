package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cha extends utb implements Function1 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ v1b c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cha(v1b v1bVar, jf3 jf3Var, int i) {
        super(1, jf3Var);
        this.a = i;
        this.c = v1bVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(jf3 jf3Var) {
        int i = this.a;
        v1b v1bVar = this.c;
        switch (i) {
            case 0:
                return new cha(v1bVar, jf3Var, 0);
            case 1:
                return new cha(v1bVar, jf3Var, 1);
            case 2:
                return new cha(v1bVar, jf3Var, 2);
            case 3:
                return new cha(v1bVar, jf3Var, 3);
            case 4:
                return new cha(v1bVar, jf3Var, 4);
            default:
                return new cha(v1bVar, jf3Var, 5);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        jf3 jf3Var = (jf3) obj;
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
        }
        return ((cha) create(jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        cn4 cn4Var = cn4.a;
        v1b v1bVar = this.c;
        zh3 zh3Var = zh3.a;
        switch (i) {
            case 0:
                int i2 = this.b;
                if (i2 != 0) {
                    if (i2 == 1) {
                        mwc.g(obj);
                        return obj;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                q7 q7Var = v1bVar.a.Q;
                this.b = 1;
                e6 e6Var = q7Var.a;
                List list = e6.e;
                Object objA = q7Var.a(e6Var.h("api/account/authenticator/enrollment", cn4Var), null, this);
                return objA == zh3Var ? zh3Var : objA;
            case 1:
                int i3 = this.b;
                if (i3 != 0) {
                    if (i3 == 1) {
                        mwc.g(obj);
                        return obj;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                q7 q7Var2 = v1bVar.a.Q;
                this.b = 1;
                e6 e6Var2 = q7Var2.a;
                List list2 = e6.e;
                Object objA2 = q7Var2.a(e6Var2.h("api/account/login-sessions/revoke-others", cn4Var), null, this);
                return objA2 == zh3Var ? zh3Var : objA2;
            case 2:
                int i4 = this.b;
                if (i4 == 0) {
                    mwc.g(obj);
                    p73 p73Var = v1bVar.d;
                    this.b = 1;
                    obj = p73Var.d(this);
                    if (obj == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i4 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                return Boolean.valueOf(obj == f73.c);
            case 3:
                int i5 = this.b;
                if (i5 == 0) {
                    mwc.g(obj);
                    bh1 bh1Var = v1bVar.a.w;
                    ww8 ww8Var = ww8.d;
                    this.b = 1;
                    obj = bh1Var.j(ww8Var, this);
                    if (obj == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i5 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                return Boolean.valueOf(((ax8) obj).a);
            case 4:
                int i6 = this.b;
                if (i6 == 0) {
                    mwc.g(obj);
                    p73 p73Var2 = v1bVar.d;
                    this.b = 1;
                    if (eb3.T(p73Var2, this) == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i6 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                return iic.a;
            default:
                int i7 = this.b;
                if (i7 == 0) {
                    mwc.g(obj);
                    hz9 hz9Var = (hz9) v1bVar.c.b;
                    this.b = 1;
                    if (hz9Var.invoke(this) == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i7 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                return Boolean.TRUE;
        }
    }
}
