package defpackage;

import com.pickle.client.app.auth.LoginSessionRequestError;
import okhttp3.MediaType;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class boa {
    public final bk7 a;
    public final hj7 b;

    static {
        MediaType mediaType = hj7.h;
    }

    public boa(bk7 bk7Var, hj7 hj7Var) {
        this.a = bk7Var;
        this.b = hj7Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(String str, zna znaVar, String str2, kf3 kf3Var) throws LoginSessionRequestError {
        aoa aoaVar;
        if (kf3Var instanceof aoa) {
            aoaVar = (aoa) kf3Var;
            int i = aoaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aoaVar.c = i - Integer.MIN_VALUE;
            } else {
                aoaVar = new aoa(this, kf3Var);
            }
        } else {
            aoaVar = new aoa(this, kf3Var);
        }
        aoa aoaVar2 = aoaVar;
        Object objC = aoaVar2.a;
        int i2 = aoaVar2.c;
        zh3 zh3Var = zh3.a;
        if (i2 == 0) {
            mwc.g(objC);
            ni7 ni7Var = new ni7(str, znaVar, str2);
            aoaVar2.c = 1;
            objC = this.b.c(ni7Var, aoaVar2);
            if (objC != zh3Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                mwc.g(objC);
                return objC;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(objC);
        fk7 fk7Var = (fk7) objC;
        if (!(fk7Var instanceof ck7)) {
            if ((fk7Var instanceof dk7) || (fk7Var instanceof ek7)) {
                throw new LoginSessionRequestError("invalid_response", new Integer(200), null, null, null, null, 252);
            }
            x21.d();
            return null;
        }
        ck7 ck7Var = (ck7) fk7Var;
        mh6 mh6Var = ck7Var.a;
        ht9 ht9Var = ck7Var.b;
        double d = ck7Var.c;
        aoaVar2.c = 2;
        Object objA = this.a.a(mh6Var, ht9Var, d, aoaVar2);
        return objA == zh3Var ? zh3Var : objA;
    }
}
