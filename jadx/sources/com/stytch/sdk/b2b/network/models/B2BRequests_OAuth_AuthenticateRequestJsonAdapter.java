package com.stytch.sdk.b2b.network.models;

import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.network.models.Locale;
import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.lmc;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BRequests_OAuth_AuthenticateRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.OAuth.AuthenticateRequest> constructorRef;
    private final cn6 intAdapter;
    private final cn6 nullableLocaleAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BRequests_OAuth_AuthenticateRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("oauth_token", "locale", "session_duration_minutes", "pkce_code_verifier", ConstantsKt.PREFERENCES_NAME_IST);
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "oauthToken");
        this.nullableLocaleAdapter = m18Var.a(Locale.class, fn4Var, "locale");
        this.intAdapter = m18Var.a(Integer.TYPE, fn4Var, "sessionDurationMinutes");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "intermediateSessionToken");
    }

    @Override // defpackage.cn6
    public B2BRequests.OAuth.AuthenticateRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        Locale locale = null;
        Integer num = null;
        String str2 = null;
        String str3 = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("oauthToken", "oauth_token", ro6Var);
                }
            } else if (iK == 1) {
                locale = (Locale) this.nullableLocaleAdapter.fromJson(ro6Var);
                i &= -3;
            } else if (iK == 2) {
                num = (Integer) this.intAdapter.fromJson(ro6Var);
                if (num == null) {
                    throw lmc.l("sessionDurationMinutes", "session_duration_minutes", ro6Var);
                }
            } else if (iK == 3) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("pkceCodeVerifier", "pkce_code_verifier", ro6Var);
                }
            } else if (iK == 4) {
                str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -17;
            }
        }
        ro6Var.h();
        if (i == -19) {
            Integer num2 = num;
            Locale locale2 = locale;
            String str4 = str;
            if (str4 == null) {
                throw lmc.f("oauthToken", "oauth_token", ro6Var);
            }
            if (num2 == null) {
                throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
            }
            String str5 = str3;
            String str6 = str2;
            int iIntValue = num2.intValue();
            if (str6 != null) {
                return new B2BRequests.OAuth.AuthenticateRequest(str4, locale2, iIntValue, str6, str5);
            }
            throw lmc.f("pkceCodeVerifier", "pkce_code_verifier", ro6Var);
        }
        Integer num3 = num;
        String str7 = str3;
        Locale locale3 = locale;
        String str8 = str2;
        String str9 = str;
        Constructor<B2BRequests.OAuth.AuthenticateRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            Class cls = Integer.TYPE;
            declaredConstructor = B2BRequests.OAuth.AuthenticateRequest.class.getDeclaredConstructor(String.class, Locale.class, cls, String.class, String.class, cls, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        Constructor<B2BRequests.OAuth.AuthenticateRequest> constructor = declaredConstructor;
        if (str9 == null) {
            throw lmc.f("oauthToken", "oauth_token", ro6Var);
        }
        if (num3 == null) {
            throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
        }
        if (str8 == null) {
            throw lmc.f("pkceCodeVerifier", "pkce_code_verifier", ro6Var);
        }
        B2BRequests.OAuth.AuthenticateRequest authenticateRequestNewInstance = constructor.newInstance(str9, locale3, num3, str8, str7, Integer.valueOf(i), null);
        authenticateRequestNewInstance.getClass();
        return authenticateRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.OAuth.AuthenticateRequest authenticateRequest) {
        pp6Var.getClass();
        if (authenticateRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("oauth_token");
        this.stringAdapter.toJson(pp6Var, authenticateRequest.getOauthToken());
        pp6Var.p("locale");
        this.nullableLocaleAdapter.toJson(pp6Var, authenticateRequest.getLocale());
        pp6Var.p("session_duration_minutes");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(authenticateRequest.getSessionDurationMinutes()));
        pp6Var.p("pkce_code_verifier");
        this.stringAdapter.toJson(pp6Var, authenticateRequest.getPkceCodeVerifier());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_IST);
        this.nullableStringAdapter.toJson(pp6Var, authenticateRequest.getIntermediateSessionToken());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(59, "GeneratedJsonAdapter(B2BRequests.OAuth.AuthenticateRequest)");
    }
}
