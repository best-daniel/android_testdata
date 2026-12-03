package com.pickle.client.app.auth;

import defpackage.bk7;
import defpackage.ck7;
import defpackage.cy8;
import defpackage.dk7;
import defpackage.ek7;
import defpackage.fk7;
import defpackage.hj7;
import defpackage.ht9;
import defpackage.iic;
import defpackage.kf3;
import defpackage.ky8;
import defpackage.ly8;
import defpackage.mh6;
import defpackage.mi7;
import defpackage.mwc;
import defpackage.my8;
import defpackage.oq3;
import defpackage.rg6;
import defpackage.x21;
import defpackage.zh3;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class l {
    public final bk7 a;
    public final hj7 b;
    public String c;
    public String d = "";

    public l(bk7 bk7Var, hj7 hj7Var) {
        this.a = bk7Var;
        this.b = hj7Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(kf3 kf3Var) throws PhoneSignInFailure {
        ky8 ky8Var;
        if (kf3Var instanceof ky8) {
            ky8Var = (ky8) kf3Var;
            int i = ky8Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ky8Var.c = i - Integer.MIN_VALUE;
            } else {
                ky8Var = new ky8(this, kf3Var);
            }
        } else {
            ky8Var = new ky8(this, kf3Var);
        }
        Object obj = ky8Var.a;
        int i2 = ky8Var.c;
        try {
            if (i2 == 0) {
                mwc.g(obj);
                String str = this.c;
                if (str == null) {
                    throw PhoneSignInFailure.CodeExpired.c;
                }
                hj7 hj7Var = this.b;
                ky8Var.c = 1;
                Object objF = hj7Var.f(str, ky8Var);
                zh3 zh3Var = zh3.a;
                if (objF == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
            }
            return iic.a;
        } catch (LoginSessionRequestError e) {
            List list = PhoneSignInFailure.b;
            throw k.a(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object b(String str, String str2, String str3, String str4, kf3 kf3Var) throws PhoneSignInFailure {
        ly8 ly8Var;
        l lVar;
        if (kf3Var instanceof ly8) {
            ly8Var = (ly8) kf3Var;
            int i = ly8Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ly8Var.d = i - Integer.MIN_VALUE;
            } else {
                ly8Var = new ly8(this, kf3Var);
            }
        } else {
            ly8Var = new ly8(this, kf3Var);
        }
        ly8 ly8Var2 = ly8Var;
        Object objH = ly8Var2.b;
        int i2 = ly8Var2.d;
        try {
            if (i2 == 0) {
                mwc.g(objH);
                this.d = "";
                hj7 hj7Var = this.b;
                ly8Var2.a = this;
                ly8Var2.d = 1;
                objH = hj7Var.h(str, str2, str3, str4, ly8Var2);
                zh3 zh3Var = zh3.a;
                if (objH == zh3Var) {
                    return zh3Var;
                }
                lVar = this;
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                lVar = ly8Var2.a;
                mwc.g(objH);
            }
            lVar.c = ((cy8) objH).a;
            return iic.a;
        } catch (LoginSessionRequestError e) {
            List list = PhoneSignInFailure.b;
            PhoneSignInFailure phoneSignInFailureA = k.a(e);
            if (!rg6.d(phoneSignInFailureA, PhoneSignInFailure.PhoneTaken.c)) {
                throw phoneSignInFailureA;
            }
            this.d = e.c;
            throw phoneSignInFailureA;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object c(String str, kf3 kf3Var) {
        my8 my8Var;
        if (kf3Var instanceof my8) {
            my8Var = (my8) kf3Var;
            int i = my8Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                my8Var.c = i - Integer.MIN_VALUE;
            } else {
                my8Var = new my8(this, kf3Var);
            }
        } else {
            my8Var = new my8(this, kf3Var);
        }
        my8 my8Var2 = my8Var;
        Object objC = my8Var2.a;
        int i2 = my8Var2.c;
        zh3 zh3Var = zh3.a;
        try {
            if (i2 == 0) {
                mwc.g(objC);
                String str2 = this.c;
                if (str2 == null) {
                    throw PhoneSignInFailure.CodeExpired.c;
                }
                hj7 hj7Var = this.b;
                mi7 mi7Var = new mi7(str2, str);
                my8Var2.c = 1;
                objC = hj7Var.c(mi7Var, my8Var2);
                if (objC == zh3Var) {
                }
                return zh3Var;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    mwc.g(objC);
                    return null;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objC);
            fk7 fk7Var = (fk7) objC;
            this.c = null;
            if (!(fk7Var instanceof ck7)) {
                if (fk7Var instanceof dk7) {
                    throw PhoneSignInFailure.Failed.c;
                }
                if (fk7Var instanceof ek7) {
                    return ((ek7) fk7Var).a;
                }
                x21.d();
                return null;
            }
            ck7 ck7Var = (ck7) fk7Var;
            mh6 mh6Var = ck7Var.a;
            ht9 ht9Var = ck7Var.b;
            double d = ck7Var.c;
            my8Var2.c = 2;
            if (this.a.a(mh6Var, ht9Var, d, my8Var2) == zh3Var) {
                return zh3Var;
            }
            return null;
        } catch (LoginSessionRequestError e) {
            List list = PhoneSignInFailure.b;
            PhoneSignInFailure phoneSignInFailureA = k.a(e);
            if (!rg6.d(phoneSignInFailureA, PhoneSignInFailure.CodeExpired.c) && !rg6.d(phoneSignInFailureA, PhoneSignInFailure.TooManyAttempts.c)) {
                throw phoneSignInFailureA;
            }
            this.c = null;
            throw phoneSignInFailureA;
        }
    }
}
