package defpackage;

import com.pickle.client.app.auth.IdentitySignInFailure;
import com.pickle.client.app.auth.h;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class f10 extends utb implements Function1 {
    public int a;
    public final /* synthetic */ w10 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f10(w10 w10Var, jf3 jf3Var) {
        super(1, jf3Var);
        this.b = w10Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(jf3 jf3Var) {
        return new f10(this.b, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((f10) create((jf3) obj)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws IdentitySignInFailure.Unavailable, IdentitySignInFailure.Cancelled, IdentitySignInFailure.Failed {
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                mwc.g(obj);
                return obj;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        w10 w10Var = this.b;
        h hVar = w10Var.s;
        g23 g23Var = w10Var.L;
        if (g23Var == null) {
            throw IdentitySignInFailure.Unavailable.b;
        }
        this.a = 1;
        Object objA = hVar.a(g23Var, this);
        zh3 zh3Var = zh3.a;
        return objA == zh3Var ? zh3Var : objA;
    }
}
