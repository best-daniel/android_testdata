package defpackage;

import com.stytch.sdk.consumer.StytchClient;
import com.stytch.sdk.consumer.sessions.Sessions;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cqb {
    public static final cqb a = new cqb();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(kf3 kf3Var) {
        aqb aqbVar;
        if (kf3Var instanceof aqb) {
            aqbVar = (aqb) kf3Var;
            int i = aqbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aqbVar.c = i - Integer.MIN_VALUE;
            } else {
                aqbVar = new aqb(this, kf3Var);
            }
        } else {
            aqbVar = new aqb(this, kf3Var);
        }
        Object obj = aqbVar.a;
        int i2 = aqbVar.c;
        if (i2 == 0) {
            mwc.g(obj);
            Sessions sessions = StytchClient.getSessions();
            Sessions.RevokeParams revokeParams = new Sessions.RevokeParams(true);
            aqbVar.c = 1;
            Object objRevoke = sessions.revoke(revokeParams, aqbVar);
            zh3 zh3Var = zh3.a;
            if (objRevoke == zh3Var) {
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
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object b(String str, hj7 hj7Var, bk7 bk7Var, kf3 kf3Var) throws Throwable {
        bqb bqbVar;
        Object z16Var;
        Object obj;
        ef8 ef8Var;
        u10 u10Var;
        if (kf3Var instanceof bqb) {
            bqbVar = (bqb) kf3Var;
            int i = bqbVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bqbVar.e = i - Integer.MIN_VALUE;
            } else {
                bqbVar = new bqb(this, kf3Var);
            }
        } else {
            bqbVar = new bqb(this, kf3Var);
        }
        bqb bqbVar2 = bqbVar;
        Object objC = bqbVar2.c;
        int i2 = bqbVar2.e;
        int i3 = 4;
        int i4 = 2;
        jf3 jf3Var = null;
        Object obj2 = zh3.a;
        try {
            if (i2 == 0) {
                mwc.g(objC);
                pi7 oi7Var = new oi7(str);
                bqbVar2.a = bk7Var;
                bqbVar2.e = 1;
                objC = hj7Var.c(oi7Var, bqbVar2);
                if (objC == obj2) {
                }
                return obj2;
            }
            if (i2 == 1) {
                bk7Var = bqbVar2.a;
                mwc.g(objC);
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        b26 b26Var = (b26) bqbVar2.b;
                        mwc.g(objC);
                        return b26Var;
                    }
                    if (i2 != 4) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Throwable th = (Throwable) bqbVar2.b;
                    mwc.g(objC);
                    throw th;
                }
                mwc.g(objC);
            }
            obj = a26.a;
            ef8Var = ef8.b;
            u10Var = new u10(i4, jf3Var, i3);
            bqbVar2.a = null;
            bqbVar2.b = obj;
            bqbVar2.e = 3;
            if (wye.g(ef8Var, u10Var, bqbVar2) == obj2) {
                return obj2;
            }
            return obj;
            bk7 bk7Var2 = bk7Var;
            fk7 fk7Var = (fk7) objC;
            if (fk7Var instanceof ck7) {
                mh6 mh6Var = ((ck7) fk7Var).a;
                ht9 ht9Var = ((ck7) fk7Var).b;
                double d = ((ck7) fk7Var).c;
                bqbVar2.a = null;
                bqbVar2.b = null;
                bqbVar2.e = 2;
                if (bk7Var2.a(mh6Var, ht9Var, d, bqbVar2) != obj2) {
                    obj = a26.a;
                    ef8Var = ef8.b;
                    u10Var = new u10(i4, jf3Var, i3);
                    bqbVar2.a = null;
                    bqbVar2.b = obj;
                    bqbVar2.e = 3;
                    if (wye.g(ef8Var, u10Var, bqbVar2) == obj2) {
                        return obj;
                    }
                }
            } else {
                if (fk7Var instanceof dk7) {
                    z16Var = new y16(((dk7) fk7Var).a);
                } else {
                    if (!(fk7Var instanceof ek7)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    z16Var = new z16(((ek7) fk7Var).a);
                }
                obj = z16Var;
                ef8Var = ef8.b;
                u10Var = new u10(i4, jf3Var, i3);
                bqbVar2.a = null;
                bqbVar2.b = obj;
                bqbVar2.e = 3;
                if (wye.g(ef8Var, u10Var, bqbVar2) == obj2) {
                    return obj;
                }
            }
        } catch (Throwable th2) {
            ef8 ef8Var2 = ef8.b;
            u10 u10Var2 = new u10(i4, jf3Var, i3);
            bqbVar2.a = null;
            bqbVar2.b = th2;
            bqbVar2.e = 4;
            if (wye.g(ef8Var2, u10Var2, bqbVar2) != obj2) {
                throw th2;
            }
        }
        return obj2;
    }
}
