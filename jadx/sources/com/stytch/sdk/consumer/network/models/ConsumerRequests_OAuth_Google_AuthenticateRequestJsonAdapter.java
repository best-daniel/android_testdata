package com.stytch.sdk.consumer.network.models;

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
public final class ConsumerRequests_OAuth_Google_AuthenticateRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<ConsumerRequests.OAuth.Google.AuthenticateRequest> constructorRef;
    private final cn6 intAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public ConsumerRequests_OAuth_Google_AuthenticateRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("id_token", "nonce", "session_duration_minutes", "oauth_attach_token");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "idToken");
        this.intAdapter = m18Var.a(Integer.TYPE, fn4Var, "sessionDurationMinutes");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "oauthAttachToken");
    }

    @Override // defpackage.cn6
    public ConsumerRequests.OAuth.Google.AuthenticateRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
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
                    throw lmc.l("idToken", "id_token", ro6Var);
                }
            } else if (iK == 1) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("nonce", "nonce", ro6Var);
                }
            } else if (iK == 2) {
                num = (Integer) this.intAdapter.fromJson(ro6Var);
                if (num == null) {
                    throw lmc.l("sessionDurationMinutes", "session_duration_minutes", ro6Var);
                }
            } else if (iK == 3) {
                str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i = -9;
            }
        }
        ro6Var.h();
        if (i == -9) {
            if (str == null) {
                throw lmc.f("idToken", "id_token", ro6Var);
            }
            if (str2 == null) {
                throw lmc.f("nonce", "nonce", ro6Var);
            }
            if (num != null) {
                return new ConsumerRequests.OAuth.Google.AuthenticateRequest(str, str2, num.intValue(), str3);
            }
            throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
        }
        Constructor<ConsumerRequests.OAuth.Google.AuthenticateRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            Class cls = Integer.TYPE;
            declaredConstructor = ConsumerRequests.OAuth.Google.AuthenticateRequest.class.getDeclaredConstructor(String.class, String.class, cls, String.class, cls, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str == null) {
            throw lmc.f("idToken", "id_token", ro6Var);
        }
        if (str2 == null) {
            throw lmc.f("nonce", "nonce", ro6Var);
        }
        if (num == null) {
            throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
        }
        ConsumerRequests.OAuth.Google.AuthenticateRequest authenticateRequestNewInstance = declaredConstructor.newInstance(str, str2, num, str3, Integer.valueOf(i), null);
        authenticateRequestNewInstance.getClass();
        return authenticateRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, ConsumerRequests.OAuth.Google.AuthenticateRequest authenticateRequest) {
        pp6Var.getClass();
        if (authenticateRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("id_token");
        this.stringAdapter.toJson(pp6Var, authenticateRequest.getIdToken());
        pp6Var.p("nonce");
        this.stringAdapter.toJson(pp6Var, authenticateRequest.getNonce());
        pp6Var.p("session_duration_minutes");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(authenticateRequest.getSessionDurationMinutes()));
        pp6Var.p("oauth_attach_token");
        this.nullableStringAdapter.toJson(pp6Var, authenticateRequest.getOauthAttachToken());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(71, "GeneratedJsonAdapter(ConsumerRequests.OAuth.Google.AuthenticateRequest)");
    }
}
