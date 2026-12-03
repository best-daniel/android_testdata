package defpackage;

import com.pickle.client.protocol.account.AccountApiRequestError;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fya {
    public final e6 a;

    public fya(e6 e6Var) {
        this.a = e6Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(String str, kf3 kf3Var) {
        zxa zxaVar;
        if (kf3Var instanceof zxa) {
            zxaVar = (zxa) kf3Var;
            int i = zxaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                zxaVar.c = i - Integer.MIN_VALUE;
            } else {
                zxaVar = new zxa(this, kf3Var);
            }
        } else {
            zxaVar = new zxa(this, kf3Var);
        }
        zxa zxaVar2 = zxaVar;
        Object obj = zxaVar2.a;
        int i2 = zxaVar2.c;
        if (i2 == 0) {
            mwc.g(obj);
            List list = e6.e;
            cn4 cn4Var = cn4.a;
            e6 e6Var = this.a;
            HttpUrl.Builder builderF = e6Var.h("api/call", cn4Var).f();
            builderF.a(str);
            HttpUrl httpUrlE = builderF.e();
            zxaVar2.c = 1;
            Serializable serializableF = e6.f(e6Var, "DELETE", httpUrlE, null, null, zxaVar2, 12);
            zh3 zh3Var = zh3.a;
            if (serializableF == zh3Var) {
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

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object b(kf3 kf3Var, String str, List list) {
        aya ayaVar;
        if (kf3Var instanceof aya) {
            ayaVar = (aya) kf3Var;
            int i = ayaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ayaVar.c = i - Integer.MIN_VALUE;
            } else {
                ayaVar = new aya(this, kf3Var);
            }
        } else {
            ayaVar = new aya(this, kf3Var);
        }
        aya ayaVar2 = ayaVar;
        Object obj = ayaVar2.a;
        int i2 = ayaVar2.c;
        if (i2 == 0) {
            mwc.g(obj);
            lr8 lr8Var = new lr8("device_id", new ip6(str));
            ArrayList arrayList = new ArrayList(kv2.d(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                xxa xxaVar = (xxa) it.next();
                arrayList.add(new hp6(jq7.g(new lr8("source", new ip6(xxaVar.a)), new lr8("state", new ip6(xxaVar.b)), new lr8("reported_at", new ip6(xxaVar.c)))));
            }
            byte[] bArrA = e6.a(jq7.g(lr8Var, new lr8("snapshots", new cp6(arrayList))));
            cn4 cn4Var = cn4.a;
            e6 e6Var = this.a;
            HttpUrl httpUrlH = e6Var.h("api/device/permissions", cn4Var);
            ayaVar2.c = 1;
            Serializable serializableF = e6.f(e6Var, "PUT", httpUrlH, bArrA, null, ayaVar2, 8);
            zh3 zh3Var = zh3.a;
            if (serializableF == zh3Var) {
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

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object c(yxa yxaVar, kf3 kf3Var) {
        bya byaVar;
        Map mapD;
        Boolean boolF;
        if (kf3Var instanceof bya) {
            byaVar = (bya) kf3Var;
            int i = byaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                byaVar.c = i - Integer.MIN_VALUE;
            } else {
                byaVar = new bya(this, kf3Var);
            }
        } else {
            byaVar = new bya(this, kf3Var);
        }
        bya byaVar2 = byaVar;
        Object objF = byaVar2.a;
        int i2 = byaVar2.c;
        ih9 ih9Var = ih9.a;
        try {
            if (i2 == 0) {
                mwc.g(objF);
                HashMap map = new HashMap();
                map.put("platform", new ip6("android"));
                map.put("purchase_token", new ip6(yxaVar.a));
                map.put("product_id", new ip6(yxaVar.b));
                e6 e6Var = this.a;
                List list = e6.e;
                HttpUrl httpUrlH = e6Var.h("api/store/purchases", cn4.a);
                byte[] bArrA = e6.a(map);
                byaVar2.c = 1;
                objF = e6.f(e6Var, "POST", httpUrlH, bArrA, null, byaVar2, 8);
                Object obj = zh3.a;
                if (objF == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(objF);
            }
            byte[] bArr = (byte[]) objF;
            jp6.Companion.getClass();
            jp6 jp6VarC = ep6.c(bArr);
            if (jp6VarC != null && (mapD = jp6VarC.d()) != null) {
                jp6 jp6Var = (jp6) mapD.get("status");
                if (rg6.d(jp6Var != null ? jp6Var.e() : null, "ok")) {
                    jp6 jp6Var2 = (jp6) mapD.get("applied");
                    return new gh9((jp6Var2 == null || (boolF = jp6Var2.f()) == null) ? false : boolF.booleanValue());
                }
            }
            return ih9Var;
        } catch (AccountApiRequestError e) {
            String str = e.a;
            Integer num = e.b;
            return ((num != null && num.intValue() == 400 && rg6.d(str, "invalid_transaction")) || (num != null && num.intValue() == 409 && rg6.d(str, "purchase_already_linked"))) ? new hh9(str) : ih9Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object d(yxa yxaVar, kf3 kf3Var) {
        cya cyaVar;
        Map mapD;
        String strE;
        String strE2;
        Double dC;
        if (kf3Var instanceof cya) {
            cyaVar = (cya) kf3Var;
            int i = cyaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cyaVar.c = i - Integer.MIN_VALUE;
            } else {
                cyaVar = new cya(this, kf3Var);
            }
        } else {
            cyaVar = new cya(this, kf3Var);
        }
        cya cyaVar2 = cyaVar;
        Object objF = cyaVar2.a;
        int i2 = cyaVar2.c;
        bcc bccVar = bcc.a;
        try {
            if (i2 == 0) {
                mwc.g(objF);
                HashMap map = new HashMap();
                map.put("platform", new ip6("android"));
                map.put("purchase_token", new ip6(yxaVar.a));
                map.put("product_id", new ip6(yxaVar.b));
                e6 e6Var = this.a;
                List list = e6.e;
                HttpUrl httpUrlH = e6Var.h("api/plan", cn4.a);
                byte[] bArrA = e6.a(map);
                cyaVar2.c = 1;
                objF = e6.f(e6Var, "POST", httpUrlH, bArrA, null, cyaVar2, 8);
                Object obj = zh3.a;
                if (objF == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(objF);
            }
            byte[] bArr = (byte[]) objF;
            jp6.Companion.getClass();
            jp6 jp6VarC = ep6.c(bArr);
            if (jp6VarC == null || (mapD = jp6VarC.d()) == null) {
                return bccVar;
            }
            jp6 jp6Var = (jp6) mapD.get("status");
            if (!rg6.d(jp6Var != null ? jp6Var.e() : null, "ok")) {
                jp6 jp6Var2 = (jp6) mapD.get("error");
                if (jp6Var2 == null || (strE = jp6Var2.e()) == null) {
                    strE = "invalid_response";
                }
                return new acc(strE);
            }
            jp6 jp6Var3 = (jp6) mapD.get("plan");
            if (jp6Var3 == null || (strE2 = jp6Var3.e()) == null) {
                strE2 = "";
            }
            jp6 jp6Var4 = (jp6) mapD.get("plan_rank");
            int iDoubleValue = (jp6Var4 == null || (dC = jp6Var4.c()) == null) ? 0 : (int) dC.doubleValue();
            return new zbc(strE2, iDoubleValue >= 0 ? iDoubleValue : 0);
        } catch (AccountApiRequestError e) {
            return e.a() ? new acc(e.a) : bccVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object e(String str, String str2, kf3 kf3Var) throws AccountApiRequestError {
        dya dyaVar;
        Map mapD;
        if (kf3Var instanceof dya) {
            dyaVar = (dya) kf3Var;
            int i = dyaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dyaVar.c = i - Integer.MIN_VALUE;
            } else {
                dyaVar = new dya(this, kf3Var);
            }
        } else {
            dyaVar = new dya(this, kf3Var);
        }
        dya dyaVar2 = dyaVar;
        Object obj = dyaVar2.a;
        int i2 = dyaVar2.c;
        if (i2 == 0) {
            mwc.g(obj);
            jp6.Companion.getClass();
            jp6 jp6VarB = ep6.b(str2);
            if (jp6VarB == null || (mapD = jp6VarB.d()) == null) {
                throw new AccountApiRequestError("invalid_response", null);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(mapD);
            ih1.u(str, linkedHashMap, "request_id");
            List list = e6.e;
            cn4 cn4Var = cn4.a;
            e6 e6Var = this.a;
            HttpUrl httpUrlH = e6Var.h("api/device/results", cn4Var);
            byte[] bArrA = e6.a(linkedHashMap);
            dyaVar2.c = 1;
            Serializable serializableF = e6.f(e6Var, "POST", httpUrlH, bArrA, null, dyaVar2, 8);
            zh3 zh3Var = zh3.a;
            if (serializableF == zh3Var) {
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

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object f(String str, String str2, String str3, kf3 kf3Var) throws AccountApiRequestError {
        eya eyaVar;
        Map mapD;
        String strE;
        if (kf3Var instanceof eya) {
            eyaVar = (eya) kf3Var;
            int i = eyaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                eyaVar.c = i - Integer.MIN_VALUE;
            } else {
                eyaVar = new eya(this, kf3Var);
            }
        } else {
            eyaVar = new eya(this, kf3Var);
        }
        eya eyaVar2 = eyaVar;
        Object objF = eyaVar2.a;
        int i2 = eyaVar2.c;
        if (i2 == 0) {
            mwc.g(objF);
            HashMap map = new HashMap();
            map.put("call_id", new ip6(str));
            map.put("kind", new ip6(str2));
            if (str3 != null) {
                map.put("context_ref", new ip6(str3));
            }
            List list = e6.e;
            cn4 cn4Var = cn4.a;
            e6 e6Var = this.a;
            HttpUrl httpUrlH = e6Var.h("api/call", cn4Var);
            byte[] bArrA = e6.a(map);
            eyaVar2.c = 1;
            objF = e6.f(e6Var, "POST", httpUrlH, bArrA, null, eyaVar2, 8);
            Object obj = zh3.a;
            if (objF == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objF);
        }
        jp6.Companion.getClass();
        jp6 jp6VarC = ep6.c((byte[]) objF);
        String str4 = "invalid_response";
        if (jp6VarC == null || (mapD = jp6VarC.d()) == null) {
            throw new AccountApiRequestError("invalid_response", null);
        }
        jp6 jp6Var = (jp6) mapD.get("status");
        if (rg6.d(jp6Var != null ? jp6Var.e() : null, "ok")) {
            return iic.a;
        }
        jp6 jp6Var2 = (jp6) mapD.get("error");
        if (jp6Var2 != null && (strE = jp6Var2.e()) != null) {
            str4 = strE;
        }
        throw new AccountApiRequestError(str4, null);
    }
}
