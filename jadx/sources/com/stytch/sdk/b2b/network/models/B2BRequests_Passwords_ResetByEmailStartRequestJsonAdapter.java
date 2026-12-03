package com.stytch.sdk.b2b.network.models;

import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.common.pkcePairManager.PKCEPairManagerImplKt;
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
public final class B2BRequests_Passwords_ResetByEmailStartRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.Passwords.ResetByEmailStartRequest> constructorRef;
    private final cn6 nullableIntAdapter;
    private final cn6 nullableLocaleAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BRequests_Passwords_ResetByEmailStartRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("organization_id", "email_address", "login_redirect_url", "reset_password_redirect_url", "reset_password_expiration_minutes", "reset_password_template_id", PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE, "locale", "verify_email_template_id");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "organizationId");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "loginRedirectUrl");
        this.nullableIntAdapter = m18Var.a(Integer.class, fn4Var, "resetPasswordExpirationMinutes");
        this.nullableLocaleAdapter = m18Var.a(Locale.class, fn4Var, "locale");
    }

    @Override // defpackage.cn6
    public B2BRequests.Passwords.ResetByEmailStartRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        byte b = -1;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Integer num = null;
        String str5 = null;
        String str6 = null;
        Locale locale = null;
        String str7 = null;
        while (true) {
            String str8 = str;
            String str9 = str2;
            if (!ro6Var.l()) {
                String str10 = str3;
                ro6Var.h();
                if (b == -129) {
                    if (str8 == null) {
                        throw lmc.f("organizationId", "organization_id", ro6Var);
                    }
                    if (str9 == null) {
                        throw lmc.f("emailAddress", "email_address", ro6Var);
                    }
                    if (str6 == null) {
                        throw lmc.f("codeChallenge", PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE, ro6Var);
                    }
                    String str11 = str7;
                    Locale locale2 = locale;
                    String str12 = str6;
                    return new B2BRequests.Passwords.ResetByEmailStartRequest(str8, str9, str10, str4, num, str5, str12, locale2, str11);
                }
                Constructor<B2BRequests.Passwords.ResetByEmailStartRequest> declaredConstructor = this.constructorRef;
                if (declaredConstructor == null) {
                    declaredConstructor = B2BRequests.Passwords.ResetByEmailStartRequest.class.getDeclaredConstructor(String.class, String.class, String.class, String.class, Integer.class, String.class, String.class, Locale.class, String.class, Integer.TYPE, lmc.c);
                    this.constructorRef = declaredConstructor;
                    declaredConstructor.getClass();
                }
                Constructor<B2BRequests.Passwords.ResetByEmailStartRequest> constructor = declaredConstructor;
                if (str8 == null) {
                    throw lmc.f("organizationId", "organization_id", ro6Var);
                }
                if (str9 == null) {
                    throw lmc.f("emailAddress", "email_address", ro6Var);
                }
                if (str6 == null) {
                    throw lmc.f("codeChallenge", PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE, ro6Var);
                }
                B2BRequests.Passwords.ResetByEmailStartRequest resetByEmailStartRequestNewInstance = constructor.newInstance(str8, str9, str10, str4, num, str5, str6, locale, str7, Integer.valueOf(b), null);
                resetByEmailStartRequestNewInstance.getClass();
                return resetByEmailStartRequestNewInstance;
            }
            String str13 = str3;
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    str3 = str13;
                    str = str8;
                    str2 = str9;
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("organizationId", "organization_id", ro6Var);
                    }
                    str3 = str13;
                    str2 = str9;
                    break;
                    break;
                case 1:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("emailAddress", "email_address", ro6Var);
                    }
                    str3 = str13;
                    str = str8;
                    break;
                    break;
                case 2:
                    str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    str = str8;
                    str2 = str9;
                    break;
                case 3:
                    str4 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    str3 = str13;
                    str = str8;
                    str2 = str9;
                    break;
                case 4:
                    num = (Integer) this.nullableIntAdapter.fromJson(ro6Var);
                    str3 = str13;
                    str = str8;
                    str2 = str9;
                    break;
                case 5:
                    str5 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    str3 = str13;
                    str = str8;
                    str2 = str9;
                    break;
                case 6:
                    str6 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str6 == null) {
                        throw lmc.l("codeChallenge", PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE, ro6Var);
                    }
                    str3 = str13;
                    str = str8;
                    str2 = str9;
                    break;
                case 7:
                    locale = (Locale) this.nullableLocaleAdapter.fromJson(ro6Var);
                    str3 = str13;
                    str = str8;
                    str2 = str9;
                    b = -129;
                    break;
                case 8:
                    str7 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    str3 = str13;
                    str = str8;
                    str2 = str9;
                    break;
                default:
                    str3 = str13;
                    str = str8;
                    str2 = str9;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.Passwords.ResetByEmailStartRequest resetByEmailStartRequest) {
        pp6Var.getClass();
        if (resetByEmailStartRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("organization_id");
        this.stringAdapter.toJson(pp6Var, resetByEmailStartRequest.getOrganizationId());
        pp6Var.p("email_address");
        this.stringAdapter.toJson(pp6Var, resetByEmailStartRequest.getEmailAddress());
        pp6Var.p("login_redirect_url");
        this.nullableStringAdapter.toJson(pp6Var, resetByEmailStartRequest.getLoginRedirectUrl());
        pp6Var.p("reset_password_redirect_url");
        this.nullableStringAdapter.toJson(pp6Var, resetByEmailStartRequest.getResetPasswordRedirectUrl());
        pp6Var.p("reset_password_expiration_minutes");
        this.nullableIntAdapter.toJson(pp6Var, resetByEmailStartRequest.getResetPasswordExpirationMinutes());
        pp6Var.p("reset_password_template_id");
        this.nullableStringAdapter.toJson(pp6Var, resetByEmailStartRequest.getResetPasswordTemplateId());
        pp6Var.p(PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE);
        this.stringAdapter.toJson(pp6Var, resetByEmailStartRequest.getCodeChallenge());
        pp6Var.p("locale");
        this.nullableLocaleAdapter.toJson(pp6Var, resetByEmailStartRequest.getLocale());
        pp6Var.p("verify_email_template_id");
        this.nullableStringAdapter.toJson(pp6Var, resetByEmailStartRequest.getVerifyEmailTemplateId());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(68, "GeneratedJsonAdapter(B2BRequests.Passwords.ResetByEmailStartRequest)");
    }
}
