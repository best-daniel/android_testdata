package com.stytch.sdk.consumer.network.models;

import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.pkcePairManager.PKCEPairManagerImplKt;
import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.idf;
import defpackage.lmc;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ConsumerRequests_OAuth_ThirdParty_AuthenticateRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<ConsumerRequests.OAuth.ThirdParty.AuthenticateRequest> constructorRef;
    private final cn6 intAdapter;
    private final cn6 nullableMapOfStringAnyAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public ConsumerRequests_OAuth_ThirdParty_AuthenticateRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a(ConstantsKt.QUERY_TOKEN, "session_duration_minutes", "session_custom_claims", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER);
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, ConstantsKt.QUERY_TOKEN);
        this.intAdapter = m18Var.a(Integer.TYPE, fn4Var, "sessionDurationMinutes");
        this.nullableMapOfStringAnyAdapter = m18Var.a(idf.i(Map.class, String.class, Object.class), fn4Var, "sessionCustomClaims");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "sessionJwt");
    }

    @Override // defpackage.cn6
    public ConsumerRequests.OAuth.ThirdParty.AuthenticateRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        int i = -1;
        String str = null;
        Integer num = null;
        Map map = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        while (ro6Var.l()) {
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l(ConstantsKt.QUERY_TOKEN, ConstantsKt.QUERY_TOKEN, ro6Var);
                    }
                    break;
                    break;
                case 1:
                    num = (Integer) this.intAdapter.fromJson(ro6Var);
                    if (num == null) {
                        throw lmc.l("sessionDurationMinutes", "session_duration_minutes", ro6Var);
                    }
                    break;
                    break;
                case 2:
                    map = (Map) this.nullableMapOfStringAnyAdapter.fromJson(ro6Var);
                    i &= -5;
                    break;
                case 3:
                    str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -9;
                    break;
                case 4:
                    str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -17;
                    break;
                case 5:
                    str4 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str4 == null) {
                        throw lmc.l("codeVerifier", PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER, ro6Var);
                    }
                    break;
                    break;
            }
        }
        ro6Var.h();
        if (i == -29) {
            Integer num2 = num;
            String str5 = str;
            if (str5 == null) {
                throw lmc.f(ConstantsKt.QUERY_TOKEN, ConstantsKt.QUERY_TOKEN, ro6Var);
            }
            if (num2 == null) {
                throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
            }
            String str6 = str4;
            String str7 = str3;
            String str8 = str2;
            Map map2 = map;
            int iIntValue = num2.intValue();
            if (str6 != null) {
                return new ConsumerRequests.OAuth.ThirdParty.AuthenticateRequest(str5, iIntValue, map2, str8, str7, str6);
            }
            throw lmc.f("codeVerifier", PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER, ro6Var);
        }
        String str9 = str2;
        Map map3 = map;
        String str10 = str4;
        String str11 = str3;
        Integer num3 = num;
        String str12 = str;
        Constructor<ConsumerRequests.OAuth.ThirdParty.AuthenticateRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            Class cls = lmc.c;
            Class cls2 = Integer.TYPE;
            declaredConstructor = ConsumerRequests.OAuth.ThirdParty.AuthenticateRequest.class.getDeclaredConstructor(String.class, cls2, Map.class, String.class, String.class, String.class, cls2, cls);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        Constructor<ConsumerRequests.OAuth.ThirdParty.AuthenticateRequest> constructor = declaredConstructor;
        if (str12 == null) {
            throw lmc.f(ConstantsKt.QUERY_TOKEN, ConstantsKt.QUERY_TOKEN, ro6Var);
        }
        if (num3 == null) {
            throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
        }
        if (str10 == null) {
            throw lmc.f("codeVerifier", PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER, ro6Var);
        }
        ConsumerRequests.OAuth.ThirdParty.AuthenticateRequest authenticateRequestNewInstance = constructor.newInstance(str12, num3, map3, str9, str11, str10, Integer.valueOf(i), null);
        authenticateRequestNewInstance.getClass();
        return authenticateRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, ConsumerRequests.OAuth.ThirdParty.AuthenticateRequest authenticateRequest) {
        pp6Var.getClass();
        if (authenticateRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p(ConstantsKt.QUERY_TOKEN);
        this.stringAdapter.toJson(pp6Var, authenticateRequest.getToken());
        pp6Var.p("session_duration_minutes");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(authenticateRequest.getSessionDurationMinutes()));
        pp6Var.p("session_custom_claims");
        this.nullableMapOfStringAnyAdapter.toJson(pp6Var, authenticateRequest.getSessionCustomClaims());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_JWT);
        this.nullableStringAdapter.toJson(pp6Var, authenticateRequest.getSessionJwt());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN);
        this.nullableStringAdapter.toJson(pp6Var, authenticateRequest.getSessionToken());
        pp6Var.p(PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER);
        this.stringAdapter.toJson(pp6Var, authenticateRequest.getCodeVerifier());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(75, "GeneratedJsonAdapter(ConsumerRequests.OAuth.ThirdParty.AuthenticateRequest)");
    }
}
