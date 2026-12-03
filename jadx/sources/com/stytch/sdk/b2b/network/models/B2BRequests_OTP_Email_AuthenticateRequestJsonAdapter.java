package com.stytch.sdk.b2b.network.models;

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
public final class B2BRequests_OTP_Email_AuthenticateRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.OTP.Email.AuthenticateRequest> constructorRef;
    private final cn6 intAdapter;
    private final cn6 nullableLocaleAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BRequests_OTP_Email_AuthenticateRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("code", "organization_id", "email_address", "locale", "session_duration_minutes");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "code");
        this.nullableLocaleAdapter = m18Var.a(Locale.class, fn4Var, "locale");
        this.intAdapter = m18Var.a(Integer.TYPE, fn4Var, "sessionDurationMinutes");
    }

    @Override // defpackage.cn6
    public B2BRequests.OTP.Email.AuthenticateRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        String str3 = null;
        Locale locale = null;
        Integer num = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            String str4 = str;
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                String str5 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str5 == null) {
                    throw lmc.l("code", "code", ro6Var);
                }
                str = str5;
            } else if (iK == 1) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("organizationId", "organization_id", ro6Var);
                }
            } else if (iK == 2) {
                str3 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str3 == null) {
                    throw lmc.l("emailAddress", "email_address", ro6Var);
                }
            } else if (iK == 3) {
                locale = (Locale) this.nullableLocaleAdapter.fromJson(ro6Var);
                str = str4;
                i = -9;
            } else if (iK == 4 && (num = (Integer) this.intAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("sessionDurationMinutes", "session_duration_minutes", ro6Var);
            }
            str = str4;
        }
        String str6 = str;
        ro6Var.h();
        if (i == -9) {
            if (str6 == null) {
                throw lmc.f("code", "code", ro6Var);
            }
            if (str2 == null) {
                throw lmc.f("organizationId", "organization_id", ro6Var);
            }
            if (str3 == null) {
                throw lmc.f("emailAddress", "email_address", ro6Var);
            }
            if (num == null) {
                throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
            }
            return new B2BRequests.OTP.Email.AuthenticateRequest(str6, str2, str3, locale, num.intValue());
        }
        Constructor<B2BRequests.OTP.Email.AuthenticateRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            Class cls = Integer.TYPE;
            declaredConstructor = B2BRequests.OTP.Email.AuthenticateRequest.class.getDeclaredConstructor(String.class, String.class, String.class, Locale.class, cls, cls, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        Constructor<B2BRequests.OTP.Email.AuthenticateRequest> constructor = declaredConstructor;
        if (str6 == null) {
            throw lmc.f("code", "code", ro6Var);
        }
        if (str2 == null) {
            throw lmc.f("organizationId", "organization_id", ro6Var);
        }
        if (str3 == null) {
            throw lmc.f("emailAddress", "email_address", ro6Var);
        }
        if (num == null) {
            throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
        }
        B2BRequests.OTP.Email.AuthenticateRequest authenticateRequestNewInstance = constructor.newInstance(str6, str2, str3, locale, num, Integer.valueOf(i), null);
        authenticateRequestNewInstance.getClass();
        return authenticateRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.OTP.Email.AuthenticateRequest authenticateRequest) {
        pp6Var.getClass();
        if (authenticateRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("code");
        this.stringAdapter.toJson(pp6Var, authenticateRequest.getCode());
        pp6Var.p("organization_id");
        this.stringAdapter.toJson(pp6Var, authenticateRequest.getOrganizationId());
        pp6Var.p("email_address");
        this.stringAdapter.toJson(pp6Var, authenticateRequest.getEmailAddress());
        pp6Var.p("locale");
        this.nullableLocaleAdapter.toJson(pp6Var, authenticateRequest.getLocale());
        pp6Var.p("session_duration_minutes");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(authenticateRequest.getSessionDurationMinutes()));
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(63, "GeneratedJsonAdapter(B2BRequests.OTP.Email.AuthenticateRequest)");
    }
}
