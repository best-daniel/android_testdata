package defpackage;

import com.pickle.client.app.auth.PhoneSignInFailure;
import com.pickle.client.app.auth.l;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class h10 extends utb implements eb5 {
    public int a;
    public /* synthetic */ String b;
    public /* synthetic */ String c;
    public /* synthetic */ String d;
    public /* synthetic */ String e;
    public final /* synthetic */ w10 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h10(w10 w10Var, jf3 jf3Var) {
        super(5, jf3Var);
        this.f = w10Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws PhoneSignInFailure {
        String str = this.b;
        String str2 = this.c;
        String str3 = this.d;
        String str4 = this.e;
        int i = this.a;
        if (i == 0) {
            mwc.g(obj);
            l lVar = this.f.r;
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
            this.a = 1;
            Object objB = lVar.b(str, str2, str3, str4, this);
            zh3 zh3Var = zh3.a;
            if (objB == zh3Var) {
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
    }

    @Override // defpackage.eb5
    public final Object m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        h10 h10Var = new h10(this.f, (jf3) obj5);
        h10Var.b = (String) obj;
        h10Var.c = (String) obj2;
        h10Var.d = (String) obj3;
        h10Var.e = (String) obj4;
        return h10Var.invokeSuspend(iic.a);
    }
}
