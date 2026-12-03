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
public final class B2BRequests_Passwords_Discovery_ResetByEmailStartRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.Passwords.Discovery.ResetByEmailStartRequest> constructorRef;
    private final cn6 nullableIntAdapter;
    private final cn6 nullableLocaleAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BRequests_Passwords_Discovery_ResetByEmailStartRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("email_address", "discovery_redirect_url", "reset_password_redirect_url", "reset_password_expiration_minutes", "reset_password_template_id", "pkce_code_challenge", "locale", "verify_email_template_id");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "emailAddress");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "discoveryRedirectUrl");
        this.nullableIntAdapter = m18Var.a(Integer.class, fn4Var, "resetPasswordExpirationMinutes");
        this.nullableLocaleAdapter = m18Var.a(Locale.class, fn4Var, "locale");
    }

    @Override // defpackage.cn6
    public B2BRequests.Passwords.Discovery.ResetByEmailStartRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        byte b = -1;
        String str = null;
        String str2 = null;
        String str3 = null;
        Integer num = null;
        String str4 = null;
        String str5 = null;
        Locale locale = null;
        String str6 = null;
        while (ro6Var.l()) {
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("emailAddress", "email_address", ro6Var);
                    }
                    break;
                    break;
                case 1:
                    str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    break;
                case 2:
                    str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    break;
                case 3:
                    num = (Integer) this.nullableIntAdapter.fromJson(ro6Var);
                    break;
                case 4:
                    str4 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    break;
                case 5:
                    str5 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str5 == null) {
                        throw lmc.l("codeChallenge", "pkce_code_challenge", ro6Var);
                    }
                    break;
                    break;
                case 6:
                    locale = (Locale) this.nullableLocaleAdapter.fromJson(ro6Var);
                    b = -65;
                    break;
                case 7:
                    str6 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    break;
            }
        }
        ro6Var.h();
        if (b == -65) {
            String str7 = str6;
            Locale locale2 = locale;
            String str8 = str5;
            String str9 = str4;
            Integer num2 = num;
            String str10 = str3;
            String str11 = str2;
            String str12 = str;
            if (str12 == null) {
                throw lmc.f("emailAddress", "email_address", ro6Var);
            }
            if (str8 != null) {
                return new B2BRequests.Passwords.Discovery.ResetByEmailStartRequest(str12, str11, str10, num2, str9, str8, locale2, str7);
            }
            throw lmc.f("codeChallenge", "pkce_code_challenge", ro6Var);
        }
        String str13 = str6;
        Locale locale3 = locale;
        String str14 = str5;
        String str15 = str4;
        Integer num3 = num;
        String str16 = str3;
        String str17 = str2;
        String str18 = str;
        Constructor<B2BRequests.Passwords.Discovery.ResetByEmailStartRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = B2BRequests.Passwords.Discovery.ResetByEmailStartRequest.class.getDeclaredConstructor(String.class, String.class, String.class, Integer.class, String.class, String.class, Locale.class, String.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        Constructor<B2BRequests.Passwords.Discovery.ResetByEmailStartRequest> constructor = declaredConstructor;
        if (str18 == null) {
            throw lmc.f("emailAddress", "email_address", ro6Var);
        }
        if (str14 == null) {
            throw lmc.f("codeChallenge", "pkce_code_challenge", ro6Var);
        }
        B2BRequests.Passwords.Discovery.ResetByEmailStartRequest resetByEmailStartRequestNewInstance = constructor.newInstance(str18, str17, str16, num3, str15, str14, locale3, str13, Integer.valueOf(b), null);
        resetByEmailStartRequestNewInstance.getClass();
        return resetByEmailStartRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.Passwords.Discovery.ResetByEmailStartRequest resetByEmailStartRequest) {
        pp6Var.getClass();
        if (resetByEmailStartRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("email_address");
        this.stringAdapter.toJson(pp6Var, resetByEmailStartRequest.getEmailAddress());
        pp6Var.p("discovery_redirect_url");
        this.nullableStringAdapter.toJson(pp6Var, resetByEmailStartRequest.getDiscoveryRedirectUrl());
        pp6Var.p("reset_password_redirect_url");
        this.nullableStringAdapter.toJson(pp6Var, resetByEmailStartRequest.getResetPasswordRedirectUrl());
        pp6Var.p("reset_password_expiration_minutes");
        this.nullableIntAdapter.toJson(pp6Var, resetByEmailStartRequest.getResetPasswordExpirationMinutes());
        pp6Var.p("reset_password_template_id");
        this.nullableStringAdapter.toJson(pp6Var, resetByEmailStartRequest.getResetPasswordTemplateId());
        pp6Var.p("pkce_code_challenge");
        this.stringAdapter.toJson(pp6Var, resetByEmailStartRequest.getCodeChallenge());
        pp6Var.p("locale");
        this.nullableLocaleAdapter.toJson(pp6Var, resetByEmailStartRequest.getLocale());
        pp6Var.p("verify_email_template_id");
        this.nullableStringAdapter.toJson(pp6Var, resetByEmailStartRequest.getVerifyEmailTemplateId());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(78, "GeneratedJsonAdapter(B2BRequests.Passwords.Discovery.ResetByEmailStartRequest)");
    }
}
