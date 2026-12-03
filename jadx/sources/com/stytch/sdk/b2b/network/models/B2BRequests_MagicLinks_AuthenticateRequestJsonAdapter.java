package com.stytch.sdk.b2b.network.models;

import com.stytch.sdk.common.ConstantsKt;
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
public final class B2BRequests_MagicLinks_AuthenticateRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.MagicLinks.AuthenticateRequest> constructorRef;
    private final cn6 intAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BRequests_MagicLinks_AuthenticateRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("magic_links_token", "pkce_code_verifier", "session_duration_minutes", ConstantsKt.PREFERENCES_NAME_IST);
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, ConstantsKt.QUERY_TOKEN);
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "codeVerifier");
        this.intAdapter = m18Var.a(Integer.TYPE, fn4Var, "sessionDurationMinutes");
    }

    @Override // defpackage.cn6
    public B2BRequests.MagicLinks.AuthenticateRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        Integer num = null;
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
                    throw lmc.l(ConstantsKt.QUERY_TOKEN, "magic_links_token", ro6Var);
                }
            } else if (iK == 1) {
                str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -3;
            } else if (iK == 2) {
                num = (Integer) this.intAdapter.fromJson(ro6Var);
                if (num == null) {
                    throw lmc.l("sessionDurationMinutes", "session_duration_minutes", ro6Var);
                }
            } else if (iK == 3) {
                str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -9;
            }
        }
        ro6Var.h();
        if (i == -11) {
            if (str == null) {
                throw lmc.f(ConstantsKt.QUERY_TOKEN, "magic_links_token", ro6Var);
            }
            if (num != null) {
                return new B2BRequests.MagicLinks.AuthenticateRequest(str, str2, num.intValue(), str3);
            }
            throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
        }
        Constructor<B2BRequests.MagicLinks.AuthenticateRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            Class cls = Integer.TYPE;
            declaredConstructor = B2BRequests.MagicLinks.AuthenticateRequest.class.getDeclaredConstructor(String.class, String.class, cls, String.class, cls, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str == null) {
            throw lmc.f(ConstantsKt.QUERY_TOKEN, "magic_links_token", ro6Var);
        }
        if (num == null) {
            throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
        }
        B2BRequests.MagicLinks.AuthenticateRequest authenticateRequestNewInstance = declaredConstructor.newInstance(str, str2, num, str3, Integer.valueOf(i), null);
        authenticateRequestNewInstance.getClass();
        return authenticateRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.MagicLinks.AuthenticateRequest authenticateRequest) {
        pp6Var.getClass();
        if (authenticateRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("magic_links_token");
        this.stringAdapter.toJson(pp6Var, authenticateRequest.getToken());
        pp6Var.p("pkce_code_verifier");
        this.nullableStringAdapter.toJson(pp6Var, authenticateRequest.getCodeVerifier());
        pp6Var.p("session_duration_minutes");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(authenticateRequest.getSessionDurationMinutes()));
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_IST);
        this.nullableStringAdapter.toJson(pp6Var, authenticateRequest.getIntermediateSessionToken());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(64, "GeneratedJsonAdapter(B2BRequests.MagicLinks.AuthenticateRequest)");
    }
}
