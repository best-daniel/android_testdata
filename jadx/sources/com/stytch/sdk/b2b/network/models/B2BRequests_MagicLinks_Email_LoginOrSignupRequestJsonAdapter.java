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
public final class B2BRequests_MagicLinks_Email_LoginOrSignupRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.MagicLinks.Email.LoginOrSignupRequest> constructorRef;
    private final cn6 nullableLocaleAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BRequests_MagicLinks_Email_LoginOrSignupRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("email_address", "organization_id", "login_redirect_url", "signup_redirect_url", "pkce_code_challenge", "login_template_id", "signup_template_id", "locale");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "email");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "loginRedirectUrl");
        this.nullableLocaleAdapter = m18Var.a(Locale.class, fn4Var, "locale");
    }

    @Override // defpackage.cn6
    public B2BRequests.MagicLinks.Email.LoginOrSignupRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        int i = -1;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        Locale locale = null;
        while (true) {
            String str8 = str;
            if (!ro6Var.l()) {
                String str9 = str2;
                ro6Var.h();
                if (i == -225) {
                    if (str8 == null) {
                        throw lmc.f("email", "email_address", ro6Var);
                    }
                    if (str9 == null) {
                        throw lmc.f("organizationId", "organization_id", ro6Var);
                    }
                    if (str5 == null) {
                        throw lmc.f("codeChallenge", "pkce_code_challenge", ro6Var);
                    }
                    Locale locale2 = locale;
                    String str10 = str7;
                    String str11 = str6;
                    return new B2BRequests.MagicLinks.Email.LoginOrSignupRequest(str8, str9, str3, str4, str5, str11, str10, locale2);
                }
                Constructor<B2BRequests.MagicLinks.Email.LoginOrSignupRequest> declaredConstructor = this.constructorRef;
                if (declaredConstructor == null) {
                    declaredConstructor = B2BRequests.MagicLinks.Email.LoginOrSignupRequest.class.getDeclaredConstructor(String.class, String.class, String.class, String.class, String.class, String.class, String.class, Locale.class, Integer.TYPE, lmc.c);
                    this.constructorRef = declaredConstructor;
                    declaredConstructor.getClass();
                }
                Constructor<B2BRequests.MagicLinks.Email.LoginOrSignupRequest> constructor = declaredConstructor;
                if (str8 == null) {
                    throw lmc.f("email", "email_address", ro6Var);
                }
                if (str9 == null) {
                    throw lmc.f("organizationId", "organization_id", ro6Var);
                }
                if (str5 == null) {
                    throw lmc.f("codeChallenge", "pkce_code_challenge", ro6Var);
                }
                B2BRequests.MagicLinks.Email.LoginOrSignupRequest loginOrSignupRequestNewInstance = constructor.newInstance(str8, str9, str3, str4, str5, str6, str7, locale, Integer.valueOf(i), null);
                loginOrSignupRequestNewInstance.getClass();
                return loginOrSignupRequestNewInstance;
            }
            String str12 = str2;
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    str2 = str12;
                    str = str8;
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("email", "email_address", ro6Var);
                    }
                    str2 = str12;
                    break;
                    break;
                case 1:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("organizationId", "organization_id", ro6Var);
                    }
                    str = str8;
                    break;
                case 2:
                    str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    str2 = str12;
                    str = str8;
                    break;
                case 3:
                    str4 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    str2 = str12;
                    str = str8;
                    break;
                case 4:
                    str5 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str5 == null) {
                        throw lmc.l("codeChallenge", "pkce_code_challenge", ro6Var);
                    }
                    str2 = str12;
                    str = str8;
                    break;
                case 5:
                    str6 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -33;
                    str2 = str12;
                    str = str8;
                    break;
                case 6:
                    str7 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -65;
                    str2 = str12;
                    str = str8;
                    break;
                case 7:
                    locale = (Locale) this.nullableLocaleAdapter.fromJson(ro6Var);
                    i &= -129;
                    str2 = str12;
                    str = str8;
                    break;
                default:
                    str2 = str12;
                    str = str8;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.MagicLinks.Email.LoginOrSignupRequest loginOrSignupRequest) {
        pp6Var.getClass();
        if (loginOrSignupRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("email_address");
        this.stringAdapter.toJson(pp6Var, loginOrSignupRequest.getEmail());
        pp6Var.p("organization_id");
        this.stringAdapter.toJson(pp6Var, loginOrSignupRequest.getOrganizationId());
        pp6Var.p("login_redirect_url");
        this.nullableStringAdapter.toJson(pp6Var, loginOrSignupRequest.getLoginRedirectUrl());
        pp6Var.p("signup_redirect_url");
        this.nullableStringAdapter.toJson(pp6Var, loginOrSignupRequest.getSignupRedirectUrl());
        pp6Var.p("pkce_code_challenge");
        this.stringAdapter.toJson(pp6Var, loginOrSignupRequest.getCodeChallenge());
        pp6Var.p("login_template_id");
        this.nullableStringAdapter.toJson(pp6Var, loginOrSignupRequest.getLoginTemplateId());
        pp6Var.p("signup_template_id");
        this.nullableStringAdapter.toJson(pp6Var, loginOrSignupRequest.getSignupTemplateId());
        pp6Var.p("locale");
        this.nullableLocaleAdapter.toJson(pp6Var, loginOrSignupRequest.getLocale());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(71, "GeneratedJsonAdapter(B2BRequests.MagicLinks.Email.LoginOrSignupRequest)");
    }
}
