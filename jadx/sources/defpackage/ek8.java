package defpackage;

import com.pickle.client.app.auth.GoogleSignInFailure;
import com.pickle.client.app.auth.IdentitySignInFailure;
import com.pickle.client.app.auth.LoginSessionRequestError;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ek8 {
    public static final Map A;
    public static final LocalDate B;
    public static final Map C;
    public static final Set D;
    public static final Set E;
    public final kj8 a;
    public nk8 b;
    public nk8 d;
    public g8 e;
    public v7 f;
    public final LinkedHashMap h;
    public final LinkedHashMap i;
    public nk8 j;
    public boolean k;
    public int l;
    public final LinkedHashMap m;
    public boolean n;
    public lr8 o;
    public rj8 p;
    public lk8 q;
    public Function1 r;
    public kk8 s;
    public ik8 t;
    public final clb u;
    public final am9 v;
    public final clb w;
    public final am9 x;
    public final LinkedHashMap y;
    public final xub z;
    public long c = System.nanoTime();
    public final LinkedHashMap g = new LinkedHashMap();

    static {
        x40.O(new String[]{"phone_sign_in_request", "phone_sign_in_verify", "phone_sign_in_not_received", "second_factor_send_code", "second_factor_verify", "second_factor_cancel", "play_character_voice_sample", "contacts_sync", "profile_phone_request", "profile_phone_verify", "profile_phone_not_received", "onboarding_consents", "account_consents", "onboarding_region_check", "onboarding_complete", "region_waitlist_join", "invite_waitlist_join", "invite_code_claim", "set_character_body", "save_character_voice"});
        Map mapSingletonMap = Collections.singletonMap("onboarding_complete", z8.g);
        mapSingletonMap.getClass();
        A = mapSingletonMap;
        LocalDate localDateOf = LocalDate.of(1900, 1, 1);
        localDateOf.getClass();
        B = localDateOf;
        int i = 22;
        int i2 = 22;
        C = jq7.g(new lr8("onboarding.region_name", new jz(i, new nj8(15))), new lr8("onboarding.region_waitlist_joined", new jz(i, new hg7(26))), new lr8("onboarding.region_waitlist_phone", new jz(i, new nj8(7))), new lr8("onboarding.region_waitlist_place", new jz(i, new nj8(8))), new lr8("onboarding.invite_waitlist_joined", new jz(i, new nj8(9))), new lr8("onboarding.step", new jz(i, new nj8(10))), new lr8("permission.location_level", new jz(i, new nj8(11))), new lr8("onboarding.signed_in", new jz(i, new nj8(12))), new lr8("onboarding.suspension_reason", new jz(i, new nj8(13))), new lr8("onboarding.display_name", new jz(i, new nj8(14))), new lr8("onboarding.birthday", new jz(i, new nj8(16))), new lr8("onboarding.consented", new jz(i, new hg7(17))), new lr8("onboarding.consent_marketing", new jz(i, new hg7(18))), new lr8("onboarding.model_training_consented", new jz(i, new hg7(19))), new lr8("onboarding.model_training_consent_recorded", new jz(22, new hg7(20))), new lr8("onboarding.character_name", new jz(22, new hg7(21))), new lr8("onboarding.character_name_object", new jz(i2, new hg7(i2))), new lr8("onboarding.character_name_subject", new jz(22, new hg7(23))), new lr8("onboarding.jaum_glyph", new jz(22, new hg7(24))), new lr8("onboarding.name_suggestions", new jz(22, new hg7(25))), new lr8("onboarding.rejection", new jz(22, new hg7(27))), new lr8("onboarding.market", new jz(22, new hg7(28))), new lr8("device.kakao_sign_in_available", new jz(22, new hg7(29))), new lr8("device.line_sign_in_available", new jz(22, new nj8(0))), new lr8("onboarding.pending_identity_provider", new jz(22, new nj8(1))), new lr8("device.second_factor_pending", new jz(22, new nj8(2))), new lr8("onboarding.second_factor", new jz(22, new nj8(3))), new lr8("device.language", new jz(22, new nj8(4))), new lr8("device.now_epoch_ms", new jz(22, new nj8(5))), new lr8("keyboard.inset", new jz(22, new nj8(6))));
        D = x40.O(new String[]{"onboarding", "permission"});
        E = q2b.k("device");
    }

    public ek8(g8 g8Var, kj8 kj8Var) {
        nk8 nk8Var;
        this.a = kj8Var;
        this.e = g8Var;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.h = linkedHashMap;
        this.i = new LinkedHashMap();
        this.m = new LinkedHashMap();
        this.s = kk8.CHAT_ROOM;
        clb clbVarA = anf.a(ehb.b);
        this.w = clbVarA;
        this.x = qj1.c(clbVarA);
        nk8 nk8Var2 = nk8.LOGIN;
        if (g8Var != null) {
            nk8.b.getClass();
            nk8Var = nk8.c;
        } else {
            nk8Var = nk8Var2;
        }
        this.b = nk8Var;
        linkedHashMap.put(nk8Var, 1);
        Map map = C;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(kq7.d(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap2.put(entry.getKey(), (ag6) ((Function1) entry.getValue()).invoke(this));
        }
        this.y = jq7.j(linkedHashMap2, this.a.E);
        mz2 mz2Var = (mz2) this.a.v.invoke(this.b);
        if (((mz2Var != null && mz2Var.a == null) ? mz2Var.b : null) != null) {
            this.j = this.b;
        }
        clb clbVarA2 = anf.a(w());
        this.u = clbVarA2;
        this.v = qj1.c(clbVarA2);
        n(null);
        if (this.b == nk8Var2) {
            this.a.G.invoke();
        }
        if (g8Var != null) {
            A();
        }
        this.z = new xub(new mj8(this, 3));
    }

    public static nk8 y(z8 z8Var) {
        int iOrdinal = z8Var.ordinal();
        if (iOrdinal == 0) {
            return nk8.NAME;
        }
        if (iOrdinal == 1) {
            return nk8.BIRTHDAY;
        }
        if (iOrdinal != 2 && iOrdinal != 3) {
            if (iOrdinal == 4) {
                return nk8.CHARACTER_NAME;
            }
            x21.d();
        }
        return null;
    }

    public final void A() {
        g8 g8Var = this.e;
        if (g8Var == null || this.n) {
            return;
        }
        List listH = g8Var.h();
        ArrayList arrayList = new ArrayList();
        Iterator it = listH.iterator();
        while (it.hasNext()) {
            String str = ((a9) it.next()).c;
            nk8.b.getClass();
            nk8 nk8VarG = dy6.g(str);
            if (nk8VarG != null) {
                arrayList.add(nk8VarG);
            }
        }
        nk8 nk8VarC = bnf.c(this.b, g8Var.f(), arrayList, this.d == this.b);
        if (nk8VarC != this.b) {
            b(nk8VarC);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object B(String str, Map map, kf3 kf3Var) throws Throwable {
        ck8 ck8Var;
        nk8 nk8Var;
        int i;
        long j;
        String str2;
        v7 v7Var;
        jc6 jc6Var;
        if (kf3Var instanceof ck8) {
            ck8Var = (ck8) kf3Var;
            int i2 = ck8Var.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ck8Var.X = i2 - Integer.MIN_VALUE;
            } else {
                ck8Var = new ck8(this, kf3Var);
            }
        } else {
            ck8Var = new ck8(this, kf3Var);
        }
        ck8 ck8Var2 = ck8Var;
        Object obj = ck8Var2.f;
        int i3 = ck8Var2.X;
        Object obj2 = zh3.a;
        if (i3 != 0) {
            if (i3 == 1) {
                int i4 = ck8Var2.e;
                j = ck8Var2.d;
                nk8Var = ck8Var2.b;
                String str3 = ck8Var2.a;
                mwc.g(obj);
                i = i4;
                str2 = str3;
            } else {
                if (i3 != 2) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jc6Var = ck8Var2.c;
                mwc.g(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                return jc6Var;
            }
            gj4 gj4Var = jc6.d;
            return gj4.j("first_turn_failed");
        }
        mwc.g(obj);
        long jNanoTime = System.nanoTime();
        nk8Var = this.b;
        i = (rg6.d(str, "onboarding_complete") && nk8Var == nk8.LOADING) ? 1 : 0;
        if (i != 0 && (v7Var = this.f) != null) {
            ((a0a) v7Var.f).invoke();
        }
        ck8Var2.a = str;
        ck8Var2.b = nk8Var;
        ck8Var2.d = jNanoTime;
        ck8Var2.e = i;
        ck8Var2.X = 1;
        Object objL = l(str, map, ck8Var2);
        if (objL != obj2) {
            obj = objL;
            j = jNanoTime;
            str2 = str;
        }
        return obj2;
        jc6 jc6Var2 = (jc6) obj;
        o(str2, jc6Var2, j, nk8Var);
        v7 v7Var2 = this.f;
        if (i == 0 || !jc6Var2.a || v7Var2 == null) {
            return jc6Var2;
        }
        cha chaVar = (cha) v7Var2.e;
        ck8Var2.a = null;
        ck8Var2.b = null;
        ck8Var2.c = jc6Var2;
        ck8Var2.d = j;
        ck8Var2.e = i;
        ck8Var2.X = 2;
        Object objInvoke = chaVar.invoke(ck8Var2);
        if (objInvoke != obj2) {
            obj = objInvoke;
            jc6Var = jc6Var2;
            if (((Boolean) obj).booleanValue()) {
                return jc6Var;
            }
            gj4 gj4Var2 = jc6.d;
            return gj4.j("first_turn_failed");
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00ad A[Catch: Exception -> 0x00b1, CancellationException -> 0x00ed, TryCatch #2 {CancellationException -> 0x00ed, blocks: (B:12:0x0026, B:51:0x00a9, B:53:0x00ad, B:56:0x00b4, B:42:0x0090, B:44:0x0094, B:46:0x0098), top: B:86:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object C(Map map, kf3 kf3Var) {
        dk8 dk8Var;
        String string;
        ek8 ek8Var;
        long j;
        rj8 rj8Var;
        Exception exc;
        String str;
        if (kf3Var instanceof dk8) {
            dk8Var = (dk8) kf3Var;
            int i = dk8Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                dk8Var.e = i - Integer.MIN_VALUE;
            } else {
                dk8Var = new dk8(this, kf3Var);
            }
        } else {
            dk8Var = new dk8(this, kf3Var);
        }
        Object obj = dk8Var.c;
        int i2 = dk8Var.e;
        try {
            if (i2 == 0) {
                mwc.g(obj);
                if (this.e != null) {
                    gj4 gj4Var = jc6.d;
                    return gj4.j("signed_in");
                }
                rj8 rj8Var2 = this.p;
                if (rj8Var2 == null) {
                    gj4 gj4Var2 = jc6.d;
                    return gj4.j("code_expired");
                }
                String strE = bnf.e("method", map);
                if (strE != null) {
                    zna.b.getClass();
                    zna znaVarE = jr6.e(strE);
                    if (znaVarE != null) {
                        String strE2 = bnf.e("code", map);
                        if (strE2 != null && (string = sob.k0(strE2).toString()) != null) {
                            String str2 = string.length() > 0 ? string : null;
                            if (str2 != null) {
                                long jNanoTime = System.nanoTime();
                                try {
                                    try {
                                        da daVar = new da(this, rj8Var2, znaVarE, str2, (jf3) null);
                                        ek8Var = this;
                                        try {
                                            dk8Var.a = rj8Var2;
                                            dk8Var.b = jNanoTime;
                                            dk8Var.e = 1;
                                            Object objU = ek8Var.u(daVar, dk8Var);
                                            zh3 zh3Var = zh3.a;
                                            if (objU == zh3Var) {
                                                return zh3Var;
                                            }
                                            j = jNanoTime;
                                            rj8Var = rj8Var2;
                                            if (ek8Var.p == rj8Var) {
                                                ek8Var.t(null);
                                            }
                                            ek8Var.m(rj8Var.b, "success", "", j);
                                            return jc6.e;
                                        } catch (Exception e) {
                                            e = e;
                                            j = jNanoTime;
                                            rj8Var = rj8Var2;
                                            exc = e;
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        ek8Var = this;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    ek8Var = this;
                                }
                            }
                        }
                        gj4 gj4Var3 = jc6.d;
                        return gj4.j("invalid_params");
                    }
                }
                gj4 gj4Var4 = jc6.d;
                return gj4.j("invalid_params");
            }
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j2 = dk8Var.b;
            rj8Var = dk8Var.a;
            try {
                mwc.g(obj);
                ek8Var = this;
                j = j2;
                try {
                    if (ek8Var.p == rj8Var) {
                        ek8Var.t(null);
                    }
                    ek8Var.m(rj8Var.b, "success", "", j);
                    return jc6.e;
                } catch (Exception e4) {
                    exc = e4;
                }
            } catch (Exception e5) {
                exc = e5;
                ek8Var = this;
                j = j2;
            }
            LoginSessionRequestError loginSessionRequestError = exc instanceof LoginSessionRequestError ? (LoginSessionRequestError) exc : null;
            if (loginSessionRequestError == null || (str = loginSessionRequestError.a) == null) {
                str = "transport";
            }
            String str3 = str;
            ek8Var.m(rj8Var.b, "failed", str3, j);
            gj4 gj4Var5 = jc6.d;
            return gj4.j(str3);
        } catch (CancellationException e6) {
            throw e6;
        }
    }

    public final void a(yna ynaVar, String str) {
        rj8 rj8Var = new rj8(ynaVar, str);
        t(rj8Var);
        if (jv2.N(ynaVar.b) == zna.SMS) {
            wye.e(this.a.F, null, null, new cy5(this, rj8Var, null, 21), 3);
        }
    }

    public final void b(nk8 nk8Var) {
        nk8 nk8Var2 = this.b;
        if (nk8Var == nk8Var2) {
            return;
        }
        nk8 nk8Var3 = nk8.CHARACTER_VOICE;
        kj8 kj8Var = this.a;
        if (nk8Var2 == nk8Var3) {
            kj8Var.n.invoke();
        }
        this.b = nk8Var;
        if (this.d != nk8Var) {
            this.d = null;
        }
        LinkedHashMap linkedHashMap = this.h;
        Integer num = (Integer) linkedHashMap.get(nk8Var);
        linkedHashMap.put(nk8Var, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        mz2 mz2Var = (mz2) kj8Var.v.invoke(nk8Var);
        lz2 lz2Var = (mz2Var != null && mz2Var.a == null) ? mz2Var.b : null;
        if (lz2Var != null) {
            this.j = nk8Var;
            if (this.l == 0) {
                String str = lz2Var.a;
                LinkedHashMap linkedHashMap2 = this.i;
                Integer num2 = (Integer) linkedHashMap2.get(str);
                linkedHashMap2.put(str, Integer.valueOf((num2 != null ? num2.intValue() : 0) + 1));
            }
        }
        if (nk8Var == nk8.SUSPENDED) {
            c(null);
        }
        if (nk8Var == nk8.LOGIN) {
            kj8Var.G.invoke();
        }
        n(nk8Var2);
        p();
        kj8Var.w.invoke();
    }

    public final void c(b bVar) {
        if (this.q == null) {
            return;
        }
        Function1 function1 = this.r;
        this.r = null;
        this.q = null;
        p();
        if (function1 != null) {
            function1.invoke(bVar);
        }
    }

    public final i9 d() {
        int i = 0;
        i9 i9Var = new i9(0);
        jf3 jf3Var = null;
        ((x23) i9Var.h).a = new uj8(this, jf3Var, i);
        int i2 = 1;
        ((x23) i9Var.h).b = new uj8(this, jf3Var, i2);
        ((x23) i9Var.h).c = new uj8(this, jf3Var, 2);
        x23 x23Var = (x23) i9Var.h;
        x23Var.g = new mj8(this, i2);
        x23Var.d = new uj8(this, jf3Var, 3);
        v7 v7Var = (v7) i9Var.b;
        v7Var.b = new io(this, 4);
        v7Var.c = new pj8(this, 0);
        ((x7a) i9Var.g).e = new tj8(this, jf3Var, i2);
        ((x23) i9Var.d).a = new vj8(this, jf3Var, i);
        ((n08) i9Var.f).b = new tj8(this, jf3Var, i);
        return i9Var;
    }

    public final lz2 e() {
        mz2 mz2Var = (mz2) this.a.v.invoke(this.b);
        if (mz2Var != null) {
            return mz2Var.b;
        }
        return null;
    }

    public final ArrayList f() {
        String str;
        boolean zContains;
        g8 g8Var = this.e;
        kj8 kj8Var = this.a;
        if (g8Var == null || (str = ((x7) g8Var.h.a.getValue()).e) == null) {
            str = (String) kj8Var.C.invoke();
        }
        ArrayList arrayList = new ArrayList();
        qq4 qq4Var = nk8.C1;
        qq4Var.getClass();
        x2 x2Var = new x2(qq4Var, 0);
        while (x2Var.hasNext()) {
            Object next = x2Var.next();
            mz2 mz2Var = (mz2) kj8Var.v.invoke((nk8) next);
            if (mz2Var == null) {
                zContains = false;
            } else {
                Set set = mz2Var.e;
                zContains = set != null ? set.contains(str) : true;
            }
            if (zContains) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public final boolean g() {
        mz2 mz2Var;
        return (this.e == null || (mz2Var = (mz2) this.a.v.invoke(this.b)) == null || !mz2Var.c) ? false : true;
    }

    public final boolean h() {
        g8 g8Var = this.e;
        if (g8Var != null && !this.n) {
            u7 u7VarF = g8Var.f();
            if (u7VarF == null) {
                return true;
            }
            if (!u7VarF.equals(t7.a)) {
                if (u7VarF instanceof s7) {
                    String str = ((s7) u7VarF).a;
                    nk8.b.getClass();
                    if (dy6.g(str) == null) {
                        return true;
                    }
                } else {
                    x21.d();
                }
            }
        }
        return false;
    }

    public final i9 i(i9 i9Var) {
        i9 i9Var2 = new i9(0);
        i9Var2.b = (v7) i9Var.b;
        i9Var2.c = (n08) i9Var.c;
        i9Var2.e = (bnb) i9Var.e;
        i9Var2.g = (x7a) i9Var.g;
        i9Var2.h = (x23) i9Var.h;
        i9Var2.j = (ej) i9Var.j;
        i9Var2.k = (o26) i9Var.k;
        x23 x23VarM = ((x23) i9Var.d).m();
        jf3 jf3Var = null;
        x23VarM.a = new vj8(this, jf3Var, 1);
        i9Var2.d = x23VarM;
        n08 n08Var = new n08(11, false);
        n08Var.b = new tj8(this, jf3Var, 2);
        n08Var.c = (s1b) ((n08) i9Var.f).c;
        i9Var2.f = n08Var;
        return i9Var2;
    }

    public final void j(nk8 nk8Var, int i) {
        Integer num;
        int i2;
        nk8Var.getClass();
        nk8 nk8Var2 = this.b;
        if (nk8Var == nk8Var2 && (num = (Integer) this.h.get(nk8Var2)) != null && num.intValue() == i) {
            int iOrdinal = this.b.ordinal();
            nk8 nk8Var3 = null;
            if (iOrdinal != 0) {
                switch (iOrdinal) {
                    default:
                        switch (iOrdinal) {
                            case 13:
                                if (this.e != null && this.k) {
                                    nk8Var3 = nk8.LOCATION_ACCESS;
                                }
                                break;
                            case 14:
                                if (this.e != null) {
                                    nk8Var3 = nk8.LOADING;
                                }
                                break;
                        }
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        if (this.e != null) {
                            nk8 nk8Var4 = this.b;
                            ArrayList arrayListF = f();
                            int iIndexOf = arrayListF.indexOf(nk8Var4);
                            if (iIndexOf >= 0 && (i2 = iIndexOf + 1) < arrayListF.size()) {
                                nk8Var3 = (nk8) arrayListF.get(i2);
                            }
                        }
                        break;
                }
            } else if (this.e == null) {
                nk8Var3 = nk8.PHONE;
            }
            if (nk8Var3 == null) {
                return;
            }
            this.l++;
            try {
                b(nk8Var3);
            } finally {
                this.l--;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0022  */
    /* JADX WARN: Code duplicated, block: B:18:0x002c  */
    /* JADX WARN: Code duplicated, block: B:40:? A[SYNTHETIC] */
    public final void k() {
        nk8 nk8Var;
        ArrayList arrayListF;
        int iIndexOf;
        nk8 nk8Var2 = this.b;
        int iOrdinal = nk8Var2.ordinal();
        nk8 nk8Var3 = nk8.LOGIN;
        if (iOrdinal == 1) {
            nk8Var = this.e == null ? nk8Var3 : null;
        } else if (iOrdinal == 15) {
            nk8Var = nk8.LOCATION_ACCESS;
        } else if (iOrdinal != 5 && iOrdinal != 6 && iOrdinal != 7 && iOrdinal != 8) {
            switch (iOrdinal) {
                case 10:
                case 11:
                case 12:
                    arrayListF = f();
                    iIndexOf = arrayListF.indexOf(nk8Var2);
                    if (iIndexOf <= 0) {
                        nk8Var = null;
                    } else {
                        nk8Var = (nk8) arrayListF.get(iIndexOf - 1);
                    }
                    break;
                default:
                    nk8Var = null;
                    break;
            }
        } else {
            arrayListF = f();
            iIndexOf = arrayListF.indexOf(nk8Var2);
            if (iIndexOf <= 0) {
                nk8Var = (nk8) arrayListF.get(iIndexOf - 1);
            } else {
                nk8Var = null;
            }
        }
        if (nk8Var == null) {
            return;
        }
        this.l++;
        try {
            if (this.e != null) {
                this.d = nk8Var;
            }
            if (nk8Var == nk8Var3) {
                this.o = null;
            }
            b(nk8Var);
            this.l--;
            p();
        } catch (Throwable th) {
            this.l--;
            throw th;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:206:0x0377 A[Catch: Exception -> 0x0384, CancellationException -> 0x03b8, TryCatch #2 {CancellationException -> 0x03b8, blocks: (B:42:0x00cc, B:204:0x036f, B:206:0x0377, B:210:0x0394, B:209:0x0386, B:200:0x034d), top: B:494:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:209:0x0386 A[Catch: Exception -> 0x0384, CancellationException -> 0x03b8, TryCatch #2 {CancellationException -> 0x03b8, blocks: (B:42:0x00cc, B:204:0x036f, B:206:0x0377, B:210:0x0394, B:209:0x0386, B:200:0x034d), top: B:494:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:372:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:374:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:376:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:379:0x0612  */
    /* JADX WARN: Code duplicated, block: B:381:0x0617  */
    /* JADX WARN: Code duplicated, block: B:383:0x061e  */
    /* JADX WARN: Code duplicated, block: B:384:0x0624  */
    /* JADX WARN: Code duplicated, block: B:387:0x0631  */
    /* JADX WARN: Code duplicated, block: B:402:0x0678 A[PHI: r0 r2 r4 r5 r12 r16
      0x0678: PHI (r0v154 int) = (r0v149 int), (r0v156 int) binds: [B:386:0x062f, B:391:0x0652] A[DONT_GENERATE, DONT_INLINE]
      0x0678: PHI (r2v79 int) = (r2v76 int), (r2v81 int) binds: [B:386:0x062f, B:391:0x0652] A[DONT_GENERATE, DONT_INLINE]
      0x0678: PHI (r4v30 g8) = (r4v26 g8), (r4v32 g8) binds: [B:386:0x062f, B:391:0x0652] A[DONT_GENERATE, DONT_INLINE]
      0x0678: PHI (r5v47 java.lang.String) = (r5v43 java.lang.String), (r5v50 java.lang.String) binds: [B:386:0x062f, B:391:0x0652] A[DONT_GENERATE, DONT_INLINE]
      0x0678: PHI (r12v9 kotlin.jvm.functions.Function1) = (r12v5 kotlin.jvm.functions.Function1), (r12v10 kotlin.jvm.functions.Function1) binds: [B:386:0x062f, B:391:0x0652] A[DONT_GENERATE, DONT_INLINE]
      0x0678: PHI (r16v12 java.lang.String) = (r16v9 java.lang.String), (r16v13 java.lang.String) binds: [B:386:0x062f, B:391:0x0652] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:404:0x067e  */
    /* JADX WARN: Code duplicated, block: B:408:0x069e  */
    /* JADX WARN: Code duplicated, block: B:411:0x06a8 A[Catch: all -> 0x0049, AccountApiRequestError -> 0x0062, CancellationException -> 0x0065, Exception -> 0x0759, TryCatch #8 {AccountApiRequestError -> 0x0062, blocks: (B:19:0x0057, B:409:0x06a0, B:411:0x06a8, B:415:0x06b0, B:419:0x06c0, B:421:0x06cf, B:424:0x06e5, B:426:0x06eb, B:430:0x06f8, B:432:0x0701, B:437:0x070b, B:438:0x0722, B:440:0x0728, B:443:0x0746, B:444:0x074d, B:406:0x0687), top: B:494:0x0035, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:413:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:414:0x06af  */
    /* JADX WARN: Code duplicated, block: B:418:0x06be  */
    /* JADX WARN: Code duplicated, block: B:419:0x06c0 A[Catch: all -> 0x0049, AccountApiRequestError -> 0x0062, CancellationException -> 0x0065, Exception -> 0x0759, TRY_ENTER, TryCatch #8 {AccountApiRequestError -> 0x0062, blocks: (B:19:0x0057, B:409:0x06a0, B:411:0x06a8, B:415:0x06b0, B:419:0x06c0, B:421:0x06cf, B:424:0x06e5, B:426:0x06eb, B:430:0x06f8, B:432:0x0701, B:437:0x070b, B:438:0x0722, B:440:0x0728, B:443:0x0746, B:444:0x074d, B:406:0x0687), top: B:494:0x0035, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:426:0x06eb A[Catch: all -> 0x0049, AccountApiRequestError -> 0x0062, CancellationException -> 0x0065, Exception -> 0x0759, TRY_LEAVE, TryCatch #8 {AccountApiRequestError -> 0x0062, blocks: (B:19:0x0057, B:409:0x06a0, B:411:0x06a8, B:415:0x06b0, B:419:0x06c0, B:421:0x06cf, B:424:0x06e5, B:426:0x06eb, B:430:0x06f8, B:432:0x0701, B:437:0x070b, B:438:0x0722, B:440:0x0728, B:443:0x0746, B:444:0x074d, B:406:0x0687), top: B:494:0x0035, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:429:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:432:0x0701 A[Catch: all -> 0x0049, AccountApiRequestError -> 0x0062, CancellationException -> 0x0065, Exception -> 0x0759, TryCatch #8 {AccountApiRequestError -> 0x0062, blocks: (B:19:0x0057, B:409:0x06a0, B:411:0x06a8, B:415:0x06b0, B:419:0x06c0, B:421:0x06cf, B:424:0x06e5, B:426:0x06eb, B:430:0x06f8, B:432:0x0701, B:437:0x070b, B:438:0x0722, B:440:0x0728, B:443:0x0746, B:444:0x074d, B:406:0x0687), top: B:494:0x0035, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:434:0x0707  */
    /* JADX WARN: Code duplicated, block: B:435:0x0708  */
    /* JADX WARN: Code duplicated, block: B:437:0x070b A[Catch: all -> 0x0049, AccountApiRequestError -> 0x0062, CancellationException -> 0x0065, Exception -> 0x0759, TryCatch #8 {AccountApiRequestError -> 0x0062, blocks: (B:19:0x0057, B:409:0x06a0, B:411:0x06a8, B:415:0x06b0, B:419:0x06c0, B:421:0x06cf, B:424:0x06e5, B:426:0x06eb, B:430:0x06f8, B:432:0x0701, B:437:0x070b, B:438:0x0722, B:440:0x0728, B:443:0x0746, B:444:0x074d, B:406:0x0687), top: B:494:0x0035, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:440:0x0728 A[Catch: all -> 0x0049, AccountApiRequestError -> 0x0062, CancellationException -> 0x0065, Exception -> 0x0759, LOOP:0: B:438:0x0722->B:440:0x0728, LOOP_END, TryCatch #8 {AccountApiRequestError -> 0x0062, blocks: (B:19:0x0057, B:409:0x06a0, B:411:0x06a8, B:415:0x06b0, B:419:0x06c0, B:421:0x06cf, B:424:0x06e5, B:426:0x06eb, B:430:0x06f8, B:432:0x0701, B:437:0x070b, B:438:0x0722, B:440:0x0728, B:443:0x0746, B:444:0x074d, B:406:0x0687), top: B:494:0x0035, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:441:0x0743  */
    /* JADX WARN: Code duplicated, block: B:443:0x0746 A[Catch: all -> 0x0049, AccountApiRequestError -> 0x0062, CancellationException -> 0x0065, Exception -> 0x0759, TryCatch #8 {AccountApiRequestError -> 0x0062, blocks: (B:19:0x0057, B:409:0x06a0, B:411:0x06a8, B:415:0x06b0, B:419:0x06c0, B:421:0x06cf, B:424:0x06e5, B:426:0x06eb, B:430:0x06f8, B:432:0x0701, B:437:0x070b, B:438:0x0722, B:440:0x0728, B:443:0x0746, B:444:0x074d, B:406:0x0687), top: B:494:0x0035, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:444:0x074d A[Catch: all -> 0x0049, AccountApiRequestError -> 0x0062, CancellationException -> 0x0065, Exception -> 0x0759, TRY_LEAVE, TryCatch #8 {AccountApiRequestError -> 0x0062, blocks: (B:19:0x0057, B:409:0x06a0, B:411:0x06a8, B:415:0x06b0, B:419:0x06c0, B:421:0x06cf, B:424:0x06e5, B:426:0x06eb, B:430:0x06f8, B:432:0x0701, B:437:0x070b, B:438:0x0722, B:440:0x0728, B:443:0x0746, B:444:0x074d, B:406:0x0687), top: B:494:0x0035, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:484:0x080b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01dd, code lost:
    
        if (r3 == r14) goto L484;
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x0646, code lost:
    
        if (r3 == r14) goto L484;
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x0809, code lost:
    
        if (r3 == r14) goto L484;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0779: INVOKE (r5v4 ?? I:d8), (r9 I:g8), (r8 I:jf3), (r6 I:int) DIRECT call: d8.<init>(g8, jf3, int):void A[Catch: all -> 0x0049, MD:(g8, jf3, int):void (m)] (LINE:1914), block:B:452:0x0773 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x07a9: INVOKE (r2 I:java.lang.Object) = (r1v0 ?? I:ek8), (r9 I:g8), (r10 I:kf3) VIRTUAL call: ek8.r(g8, kf3):java.lang.Object A[Catch: all -> 0x0049, MD:(g8, kf3):java.lang.Object (m)] (LINE:1962), block:B:459:0x0798 */
    /* JADX WARN: Type inference failed for: r27v0, types: [ek8, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r29v0, types: [int, java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v3, types: [int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r5v38, types: [long] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7, types: [long] */
    /* JADX WARN: Type inference failed for: r5v72 */
    /* JADX WARN: Type inference failed for: r9v0, types: [g8] */
    /* JADX WARN: Type inference failed for: r9v1, types: [g8] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(java.lang.String r28, java.util.Map r29, defpackage.kf3 r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2200
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ek8.l(java.lang.String, java.util.Map, kf3):java.lang.Object");
    }

    public final void m(String str, String str2, String str3, long j) {
        zh1 zh1Var = this.a.A;
        if (zh1Var != null) {
            zh1Var.i("sign_in_outcome", jq7.g(new lr8("method", new r0c(str)), new lr8("outcome", new r0c(str2)), new lr8("error", new r0c(str3)), new lr8("elapsed_ms", new p0c(Math.round((System.nanoTime() - j) / 1000000.0d)))));
        }
    }

    public final void n(nk8 nk8Var) {
        long jNanoTime = System.nanoTime();
        double dRound = nk8Var == null ? 0.0d : Math.round(((jNanoTime - this.c) / 1.0E9d) * 10.0d) / 10.0d;
        zh1 zh1Var = this.a.A;
        if (zh1Var != null) {
            zh1Var.i("onboarding_step", jq7.g(new lr8("step", new r0c(this.b.a)), new lr8("from", new r0c(nk8Var != null ? nk8Var.a : "")), new lr8("from_elapsed_s", new p0c(dRound))));
        }
        this.c = jNanoTime;
    }

    public final void o(String str, jc6 jc6Var, long j, nk8 nk8Var) {
        zh1 zh1Var = this.a.A;
        if (zh1Var != null) {
            zh1Var.i("onboarding_action", jq7.g(new lr8("kind", new r0c(str)), new lr8("outcome", new r0c(jc6Var.a ? "ok" : "error")), new lr8("code", new r0c(jc6Var.a ? "" : jc6Var.b)), new lr8("elapsed_ms", new p0c(Math.round((System.nanoTime() - j) / 1000000.0d))), new lr8("step", new r0c(nk8Var.a))));
        }
    }

    public final void p() {
        sj8 sj8VarW = w();
        clb clbVar = this.u;
        clbVar.getClass();
        clbVar.k(null, sj8VarW);
        clb clbVar2 = this.w;
        clbVar2.k(null, ((ehb) clbVar2.getValue()).a(D));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        if (r8 == r3) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006a, code lost:
    
        if (r8 == r3) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(java.lang.String r7, defpackage.kf3 r8) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ek8.q(java.lang.String, kf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(g8 g8Var, kf3 kf3Var) {
        yj8 yj8Var;
        if (kf3Var instanceof yj8) {
            yj8Var = (yj8) kf3Var;
            int i = yj8Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                yj8Var.d = i - Integer.MIN_VALUE;
            } else {
                yj8Var = new yj8(this, kf3Var);
            }
        } else {
            yj8Var = new yj8(this, kf3Var);
        }
        Object obj = yj8Var.b;
        int i2 = yj8Var.d;
        if (i2 == 0) {
            mwc.g(obj);
            yj8Var.a = g8Var;
            yj8Var.d = 1;
            Object objM = g8Var.m(yj8Var);
            zh3 zh3Var = zh3.a;
            if (objM == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            g8Var = yj8Var.a;
            mwc.g(obj);
        }
        u7 u7VarF = g8Var.f();
        s7 s7Var = u7VarF instanceof s7 ? (s7) u7VarF : null;
        iic iicVar = iic.a;
        if (s7Var != null) {
            String str = s7Var.a;
            nk8.b.getClass();
            nk8 nk8VarG = dy6.g(str);
            if (nk8VarG != null && nk8VarG.ordinal() < this.b.ordinal()) {
                this.d = nk8VarG;
                b(nk8VarG);
                return iicVar;
            }
        }
        return iicVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(rj8 rj8Var, kf3 kf3Var) {
        zj8 zj8Var;
        String str;
        if (kf3Var instanceof zj8) {
            zj8Var = (zj8) kf3Var;
            int i = zj8Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                zj8Var.d = i - Integer.MIN_VALUE;
            } else {
                zj8Var = new zj8(this, kf3Var);
            }
        } else {
            zj8Var = new zj8(this, kf3Var);
        }
        Object objInvoke = zj8Var.b;
        int i2 = zj8Var.d;
        try {
            if (i2 == 0) {
                mwc.g(objInvoke);
                oz ozVar = this.a.h;
                String str2 = rj8Var.a.a;
                zj8Var.a = rj8Var;
                zj8Var.d = 1;
                objInvoke = ozVar.invoke(str2, zj8Var);
                zh3 zh3Var = zh3.a;
                if (objInvoke == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                rj8Var = zj8Var.a;
                mwc.g(objInvoke);
            }
            int iIntValue = ((Number) objInvoke).intValue();
            rj8Var.c = true;
            rj8Var.d = "";
            p();
            gj4 gj4Var = jc6.d;
            Map mapSingletonMap = Collections.singletonMap("expires_in", tn6.b(new Integer(iIntValue)));
            mapSingletonMap.getClass();
            return gj4.r(mapSingletonMap);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            LoginSessionRequestError loginSessionRequestError = e2 instanceof LoginSessionRequestError ? (LoginSessionRequestError) e2 : null;
            if (loginSessionRequestError == null || (str = loginSessionRequestError.a) == null) {
                str = "transport";
            }
            rj8Var.getClass();
            rj8Var.d = str;
            p();
            gj4 gj4Var2 = jc6.d;
            return gj4.j(str);
        }
    }

    public final void t(rj8 rj8Var) {
        if (this.p == rj8Var) {
            return;
        }
        this.p = rj8Var;
        clb clbVar = this.w;
        clbVar.k(null, ((ehb) clbVar.getValue()).a(E));
        p();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0083 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:37:0x0079, B:39:0x0083, B:42:0x0089, B:45:0x0097, B:47:0x009d, B:48:0x00a5, B:19:0x0039, B:25:0x0050, B:29:0x0063, B:32:0x0068, B:34:0x006e, B:22:0x0047), top: B:52:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0088  */
    /* JADX WARN: Code duplicated, block: B:42:0x0089 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:37:0x0079, B:39:0x0083, B:42:0x0089, B:45:0x0097, B:47:0x009d, B:48:0x00a5, B:19:0x0039, B:25:0x0050, B:29:0x0063, B:32:0x0068, B:34:0x006e, B:22:0x0047), top: B:52:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0096  */
    /* JADX WARN: Code duplicated, block: B:45:0x0097 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:37:0x0079, B:39:0x0083, B:42:0x0089, B:45:0x0097, B:47:0x009d, B:48:0x00a5, B:19:0x0039, B:25:0x0050, B:29:0x0063, B:32:0x0068, B:34:0x006e, B:22:0x0047), top: B:52:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x009d A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:37:0x0079, B:39:0x0083, B:42:0x0089, B:45:0x0097, B:47:0x009d, B:48:0x00a5, B:19:0x0039, B:25:0x0050, B:29:0x0063, B:32:0x0068, B:34:0x006e, B:22:0x0047), top: B:52:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0076, code lost:
    
        if (r9.m(r0) == r7) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(kotlin.jvm.functions.Function1 r9, defpackage.kf3 r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.ak8
            if (r0 == 0) goto L13
            r0 = r10
            ak8 r0 = (defpackage.ak8) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ak8 r0 = new ak8
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.b
            int r1 = r0.d
            r2 = 2
            r3 = 0
            iic r4 = defpackage.iic.a
            r5 = 0
            r6 = 1
            zh3 r7 = defpackage.zh3.a
            if (r1 == 0) goto L3d
            if (r1 == r6) goto L39
            if (r1 != r2) goto L33
            g8 r9 = r0.a
            defpackage.mwc.g(r10)     // Catch: java.lang.Throwable -> L30
            goto L79
        L30:
            r9 = move-exception
            goto La9
        L33:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r8)
            return r3
        L39:
            defpackage.mwc.g(r10)     // Catch: java.lang.Throwable -> L30
            goto L50
        L3d:
            defpackage.mwc.g(r10)
            r8.n = r6
            int r10 = r8.l
            int r10 = r10 + r6
            r8.l = r10
            r0.d = r6     // Catch: java.lang.Throwable -> L30
            java.lang.Object r10 = r9.invoke(r0)     // Catch: java.lang.Throwable -> L30
            if (r10 != r7) goto L50
            goto L78
        L50:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L30
            boolean r9 = r10.booleanValue()     // Catch: java.lang.Throwable -> L30
            if (r9 != 0) goto L63
        L58:
            int r9 = r8.l
            int r9 = r9 - r6
            r8.l = r9
            r8.n = r5
            r8.p()
            return r4
        L63:
            g8 r9 = r8.e     // Catch: java.lang.Throwable -> L30
            if (r9 != 0) goto L68
            goto L58
        L68:
            u7 r10 = r9.f()     // Catch: java.lang.Throwable -> L30
            if (r10 != 0) goto L79
            r0.a = r9     // Catch: java.lang.Throwable -> L30
            r0.d = r2     // Catch: java.lang.Throwable -> L30
            java.lang.Object r10 = r9.m(r0)     // Catch: java.lang.Throwable -> L30
            if (r10 != r7) goto L79
        L78:
            return r7
        L79:
            r8.n = r5     // Catch: java.lang.Throwable -> L30
            u7 r9 = r9.f()     // Catch: java.lang.Throwable -> L30
            boolean r10 = r9 instanceof defpackage.s7     // Catch: java.lang.Throwable -> L30
            if (r10 == 0) goto L86
            r3 = r9
            s7 r3 = (defpackage.s7) r3     // Catch: java.lang.Throwable -> L30
        L86:
            if (r3 != 0) goto L89
            goto L58
        L89:
            dy6 r9 = defpackage.nk8.b     // Catch: java.lang.Throwable -> L30
            java.lang.String r10 = r3.a     // Catch: java.lang.Throwable -> L30
            r9.getClass()     // Catch: java.lang.Throwable -> L30
            nk8 r10 = defpackage.dy6.g(r10)     // Catch: java.lang.Throwable -> L30
            if (r10 != 0) goto L97
            goto L58
        L97:
            nk8 r10 = r8.b     // Catch: java.lang.Throwable -> L30
            nk8 r0 = defpackage.nk8.LOGIN     // Catch: java.lang.Throwable -> L30
            if (r10 != r0) goto La5
            r9.getClass()     // Catch: java.lang.Throwable -> L30
            nk8 r9 = defpackage.nk8.c     // Catch: java.lang.Throwable -> L30
            r8.b(r9)     // Catch: java.lang.Throwable -> L30
        La5:
            r8.A()     // Catch: java.lang.Throwable -> L30
            goto L58
        La9:
            int r10 = r8.l
            int r10 = r10 - r6
            r8.l = r10
            r8.n = r5
            r8.p()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ek8.u(kotlin.jvm.functions.Function1, kf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0085  */
    /* JADX WARN: Code duplicated, block: B:32:0x0092  */
    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:65:0x010c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0111  */
    /* JADX WARN: Code duplicated, block: B:69:0x0116  */
    /* JADX WARN: Code duplicated, block: B:72:0x0120  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object v(ki7 ki7Var, kf3 kf3Var) {
        bk8 bk8Var;
        String str;
        oo9 oo9Var;
        oo9 oo9Var2;
        long j;
        long j2;
        IdentitySignInFailure identitySignInFailure;
        GoogleSignInFailure googleSignInFailure;
        String str2;
        yna ynaVar;
        long j3;
        String str3;
        ki7 ki7Var2 = ki7Var;
        if (kf3Var instanceof bk8) {
            bk8Var = (bk8) kf3Var;
            int i = bk8Var.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                bk8Var.X = i - Integer.MIN_VALUE;
            } else {
                bk8Var = new bk8(this, kf3Var);
            }
        } else {
            bk8Var = new bk8(this, kf3Var);
        }
        bk8 bk8Var2 = bk8Var;
        Object obj = bk8Var2.f;
        int i2 = bk8Var2.X;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                long j4 = bk8Var2.e;
                oo9Var2 = bk8Var2.d;
                oo9 oo9Var3 = bk8Var2.c;
                String str4 = bk8Var2.b;
                ki7 ki7Var3 = bk8Var2.a;
                try {
                    mwc.g(obj);
                    str = str4;
                    oo9Var = oo9Var3;
                    j2 = j4;
                    ki7Var2 = ki7Var3;
                    str2 = (String) oo9Var.a;
                    ynaVar = (yna) oo9Var2.a;
                    if (ynaVar != null) {
                        a(ynaVar, str);
                        m(str, "second_factor_required", "", j2);
                    } else {
                        j3 = j2;
                        str3 = str;
                        if (str2 != null) {
                            this.o = new lr8(ki7Var2, str2);
                            if (this.b == nk8.LOGIN && this.e == null) {
                                this.l++;
                                try {
                                    b(nk8.PHONE);
                                    this.l--;
                                } catch (Throwable th) {
                                    this.l--;
                                    throw th;
                                }
                            }
                            m(str3, "phone_verification_required", "", j3);
                            p();
                        } else {
                            m(str3, "success", "", j3);
                        }
                    }
                    return jc6.e;
                } catch (Exception e) {
                    e = e;
                    str = str4;
                    j = j4;
                    ki7Var2 = ki7Var3;
                    if (ki7Var2 == ki7.GOOGLE) {
                        googleSignInFailure = e instanceof GoogleSignInFailure ? (GoogleSignInFailure) e : null;
                        if (googleSignInFailure == null) {
                            googleSignInFailure = GoogleSignInFailure.Failed.b;
                        }
                        m(str, rg6.d(googleSignInFailure, GoogleSignInFailure.Cancelled.b) ? "cancelled" : "failed", googleSignInFailure.a, j);
                        gj4 gj4Var = jc6.d;
                        return gj4.j(googleSignInFailure.a);
                    }
                    String str5 = str;
                    identitySignInFailure = e instanceof IdentitySignInFailure ? (IdentitySignInFailure) e : null;
                    if (identitySignInFailure == null) {
                        identitySignInFailure = IdentitySignInFailure.Failed.b;
                    }
                    m(str5, rg6.d(identitySignInFailure, IdentitySignInFailure.Cancelled.b) ? "cancelled" : "failed", identitySignInFailure.a, j);
                    gj4 gj4Var2 = jc6.d;
                    return gj4.j(identitySignInFailure.a);
                }
            }
            mwc.g(obj);
            long jNanoTime = System.nanoTime();
            str = ki7Var2.a;
            oo9Var = new oo9();
            oo9Var2 = new oo9();
            try {
                try {
                    Function1 daVar = new da(ki7Var2, this, oo9Var, oo9Var2, null, 8);
                    ki7Var2 = ki7Var2;
                    bk8Var2.a = ki7Var2;
                    bk8Var2.b = str;
                    bk8Var2.c = oo9Var;
                    bk8Var2.d = oo9Var2;
                    bk8Var2.e = jNanoTime;
                    bk8Var2.X = 1;
                    Object objU = u(daVar, bk8Var2);
                    Object obj2 = zh3.a;
                    if (objU == obj2) {
                        return obj2;
                    }
                    j2 = jNanoTime;
                    str2 = (String) oo9Var.a;
                    ynaVar = (yna) oo9Var2.a;
                    if (ynaVar != null) {
                        a(ynaVar, str);
                        m(str, "second_factor_required", "", j2);
                    } else {
                        j3 = j2;
                        str3 = str;
                        if (str2 != null) {
                            this.o = new lr8(ki7Var2, str2);
                            if (this.b == nk8.LOGIN) {
                                this.l++;
                                b(nk8.PHONE);
                                this.l--;
                            }
                            m(str3, "phone_verification_required", "", j3);
                            p();
                        } else {
                            m(str3, "success", "", j3);
                        }
                    }
                    return jc6.e;
                } catch (Exception e2) {
                    e = e2;
                    ki7Var2 = ki7Var2;
                    j = jNanoTime;
                    if (ki7Var2 == ki7.GOOGLE) {
                        if (e instanceof GoogleSignInFailure) {
                        }
                        if (googleSignInFailure == null) {
                            googleSignInFailure = GoogleSignInFailure.Failed.b;
                        }
                        m(str, rg6.d(googleSignInFailure, GoogleSignInFailure.Cancelled.b) ? "cancelled" : "failed", googleSignInFailure.a, j);
                        gj4 gj4Var3 = jc6.d;
                        return gj4.j(googleSignInFailure.a);
                    }
                    String str6 = str;
                    if (e instanceof IdentitySignInFailure) {
                    }
                    if (identitySignInFailure == null) {
                        identitySignInFailure = IdentitySignInFailure.Failed.b;
                    }
                    m(str6, rg6.d(identitySignInFailure, IdentitySignInFailure.Cancelled.b) ? "cancelled" : "failed", identitySignInFailure.a, j);
                    gj4 gj4Var4 = jc6.d;
                    return gj4.j(identitySignInFailure.a);
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    public final sj8 w() {
        boolean z;
        boolean z2;
        g8 g8Var;
        nk8 nk8Var = this.b;
        nk8 nk8Var2 = this.j;
        boolean zH = h();
        boolean z3 = true;
        if (h() && (g8Var = this.e) != null && ((x7) g8Var.h.a.getValue()).g) {
            z2 = false;
            z = true;
        } else {
            z = false;
            z2 = false;
        }
        lk8 lk8Var = this.q;
        if (this.f == null) {
            z3 = z2;
        }
        if (this.p != null) {
            z2 = true;
        }
        return new sj8(nk8Var, nk8Var2, zH, z, lk8Var, z3, z2, jq7.p(this.h), jq7.p(this.i));
    }

    public final jec x(nk8 nk8Var) {
        tc6 tc6Var;
        Integer num = (Integer) this.h.get(nk8Var);
        int iIntValue = num != null ? num.intValue() : 0;
        LinkedHashMap linkedHashMap = this.m;
        jec jecVar = (jec) linkedHashMap.get(nk8Var);
        if (jecVar != null && ((Number) jecVar.a).intValue() == iIntValue) {
            return jecVar;
        }
        kj8 kj8Var = this.a;
        mz2 mz2Var = (mz2) kj8Var.v.invoke(nk8Var);
        v7 v7Var = (mz2Var == null || !mz2Var.c) ? null : this.f;
        i9 i9VarI = v7Var != null ? i(((tc6) v7Var.d).a) : d();
        ny7 ny7Var = (ny7) i9VarI.i;
        ny7Var.a = new lv1(this, nk8Var, iIntValue, 3);
        ny7Var.b = new mj8(this, 2);
        ny7Var.c = new oj8(this, 1);
        ny7Var.d = new pj8(this, 1);
        if (v7Var == null || (tc6Var = (tc6) v7Var.d) == null) {
            tc6Var = (tc6) this.z.getValue();
        }
        tc6 tc6VarA = tc6.a(tc6Var, i9VarI, kj8Var.z, null, 250);
        LinkedHashMap linkedHashMapJ = this.y;
        if (v7Var != null) {
            linkedHashMapJ = jq7.j((Map) v7Var.c, linkedHashMapJ);
        }
        jec jecVar2 = new jec(Integer.valueOf(iIntValue), tc6VarA, linkedHashMapJ);
        linkedHashMap.put(nk8Var, jecVar2);
        return jecVar2;
    }

    public final jc6 z(String str, String str2) {
        String str3;
        Object next;
        int length;
        int length2;
        int i;
        int i2;
        int i3;
        LocalDate localDateOf;
        int i4;
        qq4 qq4Var = z8.Y;
        x2 x2VarK = ksb.k(qq4Var, qq4Var);
        do {
            str3 = null;
            if (!x2VarK.hasNext()) {
                next = null;
                break;
            }
            next = x2VarK.next();
        } while (!rg6.d(((z8) next).a, str));
        z8 z8Var = (z8) next;
        if (z8Var == null) {
            gj4 gj4Var = jc6.d;
            return gj4.j("invalid_params");
        }
        nk8 nk8VarY = y(z8Var);
        if (nk8VarY == null) {
            gj4 gj4Var2 = jc6.d;
            return gj4.j("invalid_params");
        }
        ArrayList arrayListF = f();
        int iIndexOf = arrayListF.indexOf(nk8VarY);
        nk8 nk8Var = (iIndexOf < 0 || (i4 = iIndexOf + 1) >= arrayListF.size()) ? null : (nk8) arrayListF.get(i4);
        if (nk8Var == null) {
            gj4 gj4Var3 = jc6.d;
            return gj4.j("invalid_params");
        }
        g8 g8Var = this.e;
        if (g8Var == null) {
            gj4 gj4Var4 = jc6.d;
            return gj4.j("transport");
        }
        int i5 = 0;
        if (z8Var != z8.f) {
            String string = sob.k0(str2).toString();
            int iCodePointCount = string.codePointCount(0, string.length());
            if (1 <= iCodePointCount && iCodePointCount < 41) {
                while (true) {
                    if (i5 >= string.length()) {
                        str3 = string;
                        break;
                    }
                    if (Character.getType(string.charAt(i5)) == 15) {
                        break;
                    }
                    i5++;
                }
            }
        } else {
            List listX = sob.X(sob.k0(str2).toString(), new char[]{'-'}, 6);
            if (listX.size() == 3 && ((String) listX.get(0)).length() == 4 && 1 <= (length = ((String) listX.get(1)).length()) && length < 3 && 1 <= (length2 = ((String) listX.get(2)).length()) && length2 < 3) {
                if (listX.isEmpty()) {
                    i = Integer.parseInt((String) listX.get(0));
                    i2 = Integer.parseInt((String) listX.get(1));
                    i3 = Integer.parseInt((String) listX.get(2));
                    try {
                        localDateOf = LocalDate.of(i, i2, i3);
                        LocalDate localDateNow = LocalDate.now();
                        if (!localDateOf.isBefore(B) && !localDateOf.isAfter(localDateNow)) {
                            str3 = String.format(Locale.ROOT, "%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)}, 3));
                        }
                    } catch (DateTimeException unused) {
                    }
                } else {
                    Iterator it = listX.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String str4 = (String) it.next();
                            if (str4.length() != 0) {
                                int i6 = 0;
                                while (true) {
                                    if (i6 < str4.length()) {
                                        if (Character.isDigit(str4.charAt(i6))) {
                                            i6++;
                                        }
                                    }
                                }
                            }
                        } else {
                            i = Integer.parseInt((String) listX.get(0));
                            i2 = Integer.parseInt((String) listX.get(1));
                            i3 = Integer.parseInt((String) listX.get(2));
                            localDateOf = LocalDate.of(i, i2, i3);
                            LocalDate localDateNow2 = LocalDate.now();
                            if (!localDateOf.isBefore(B)) {
                                str3 = String.format(Locale.ROOT, "%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)}, 3));
                            }
                        }
                    }
                }
            }
        }
        if (str3 == null) {
            gj4 gj4Var5 = jc6.d;
            return gj4.j("invalid_input");
        }
        this.l++;
        try {
            this.g.remove(z8Var);
            g8Var.q(new a9(z8Var, str3, nk8Var.a));
            if (nk8Var.ordinal() > this.b.ordinal()) {
                b(nk8Var);
            }
            this.l--;
            p();
            return jc6.e;
        } catch (Throwable th) {
            this.l--;
            throw th;
        }
    }
}
