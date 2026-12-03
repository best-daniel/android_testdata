package com.stytch.sdk.b2b.network.models;

import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.lmc;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BAuthenticationFactorJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 dateAdapter;
    private final cn6 nullableEmailFactorAdapter;
    private final cn6 nullableOAuthFactorAdapter;
    private final cn6 nullablePhoneFactorAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BAuthenticationFactorJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("delivery_method", "type", "last_authenticated_at", "email_factor", "phone_number_factor", "google_oauth_factor", "microsoft_oauth_factor", "github_oauth_factor", "hubspot_oauth_factor", "slack_oauth_factor");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "deliveryMethod");
        this.dateAdapter = m18Var.a(Date.class, fn4Var, "lastAuthenticatedAt");
        this.nullableEmailFactorAdapter = m18Var.a(B2BAuthenticationFactor.EmailFactor.class, fn4Var, "emailFactor");
        this.nullablePhoneFactorAdapter = m18Var.a(B2BAuthenticationFactor.PhoneFactor.class, fn4Var, "phoneFactor");
        this.nullableOAuthFactorAdapter = m18Var.a(B2BAuthenticationFactor.OAuthFactor.class, fn4Var, "googleOAuthFactor");
    }

    @Override // defpackage.cn6
    public B2BAuthenticationFactor fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        Date date = null;
        B2BAuthenticationFactor.EmailFactor emailFactor = null;
        B2BAuthenticationFactor.PhoneFactor phoneFactor = null;
        B2BAuthenticationFactor.OAuthFactor oAuthFactor = null;
        B2BAuthenticationFactor.OAuthFactor oAuthFactor2 = null;
        B2BAuthenticationFactor.OAuthFactor oAuthFactor3 = null;
        B2BAuthenticationFactor.OAuthFactor oAuthFactor4 = null;
        B2BAuthenticationFactor.OAuthFactor oAuthFactor5 = null;
        while (true) {
            String str3 = str;
            if (!ro6Var.l()) {
                String str4 = str2;
                ro6Var.h();
                if (str3 == null) {
                    throw lmc.f("deliveryMethod", "delivery_method", ro6Var);
                }
                if (str4 == null) {
                    throw lmc.f("type", "type", ro6Var);
                }
                if (date != null) {
                    return new B2BAuthenticationFactor(str3, str4, date, emailFactor, phoneFactor, oAuthFactor, oAuthFactor2, oAuthFactor3, oAuthFactor4, oAuthFactor5);
                }
                throw lmc.f("lastAuthenticatedAt", "last_authenticated_at", ro6Var);
            }
            String str5 = str2;
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    str2 = str5;
                    str = str3;
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("deliveryMethod", "delivery_method", ro6Var);
                    }
                    str2 = str5;
                    break;
                    break;
                case 1:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("type", "type", ro6Var);
                    }
                    str = str3;
                    break;
                case 2:
                    date = (Date) this.dateAdapter.fromJson(ro6Var);
                    if (date == null) {
                        throw lmc.l("lastAuthenticatedAt", "last_authenticated_at", ro6Var);
                    }
                    str2 = str5;
                    str = str3;
                    break;
                case 3:
                    emailFactor = (B2BAuthenticationFactor.EmailFactor) this.nullableEmailFactorAdapter.fromJson(ro6Var);
                    str2 = str5;
                    str = str3;
                    break;
                case 4:
                    phoneFactor = (B2BAuthenticationFactor.PhoneFactor) this.nullablePhoneFactorAdapter.fromJson(ro6Var);
                    str2 = str5;
                    str = str3;
                    break;
                case 5:
                    oAuthFactor = (B2BAuthenticationFactor.OAuthFactor) this.nullableOAuthFactorAdapter.fromJson(ro6Var);
                    str2 = str5;
                    str = str3;
                    break;
                case 6:
                    oAuthFactor2 = (B2BAuthenticationFactor.OAuthFactor) this.nullableOAuthFactorAdapter.fromJson(ro6Var);
                    str2 = str5;
                    str = str3;
                    break;
                case 7:
                    oAuthFactor3 = (B2BAuthenticationFactor.OAuthFactor) this.nullableOAuthFactorAdapter.fromJson(ro6Var);
                    str2 = str5;
                    str = str3;
                    break;
                case 8:
                    oAuthFactor4 = (B2BAuthenticationFactor.OAuthFactor) this.nullableOAuthFactorAdapter.fromJson(ro6Var);
                    str2 = str5;
                    str = str3;
                    break;
                case 9:
                    oAuthFactor5 = (B2BAuthenticationFactor.OAuthFactor) this.nullableOAuthFactorAdapter.fromJson(ro6Var);
                    str2 = str5;
                    str = str3;
                    break;
                default:
                    str2 = str5;
                    str = str3;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BAuthenticationFactor b2BAuthenticationFactor) {
        pp6Var.getClass();
        if (b2BAuthenticationFactor == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("delivery_method");
        this.stringAdapter.toJson(pp6Var, b2BAuthenticationFactor.getDeliveryMethod());
        pp6Var.p("type");
        this.stringAdapter.toJson(pp6Var, b2BAuthenticationFactor.getType());
        pp6Var.p("last_authenticated_at");
        this.dateAdapter.toJson(pp6Var, b2BAuthenticationFactor.getLastAuthenticatedAt());
        pp6Var.p("email_factor");
        this.nullableEmailFactorAdapter.toJson(pp6Var, b2BAuthenticationFactor.getEmailFactor());
        pp6Var.p("phone_number_factor");
        this.nullablePhoneFactorAdapter.toJson(pp6Var, b2BAuthenticationFactor.getPhoneFactor());
        pp6Var.p("google_oauth_factor");
        this.nullableOAuthFactorAdapter.toJson(pp6Var, b2BAuthenticationFactor.getGoogleOAuthFactor());
        pp6Var.p("microsoft_oauth_factor");
        this.nullableOAuthFactorAdapter.toJson(pp6Var, b2BAuthenticationFactor.getMicrosoftOAuthFactor());
        pp6Var.p("github_oauth_factor");
        this.nullableOAuthFactorAdapter.toJson(pp6Var, b2BAuthenticationFactor.getGithubOAuthFactor());
        pp6Var.p("hubspot_oauth_factor");
        this.nullableOAuthFactorAdapter.toJson(pp6Var, b2BAuthenticationFactor.getHubspotOAuthFactor());
        pp6Var.p("slack_oauth_factor");
        this.nullableOAuthFactorAdapter.toJson(pp6Var, b2BAuthenticationFactor.getSlackOAuthFactor());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(45, "GeneratedJsonAdapter(B2BAuthenticationFactor)");
    }
}
