package com.stytch.sdk.common.network.models;

import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.hc7;
import defpackage.lmc;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class AuthenticationFactorJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 nullableAuthenticatorAppFactorAdapter;
    private final cn6 nullableBiometricFactorAdapter;
    private final cn6 nullableCryptoWalletFactorAdapter;
    private final cn6 nullableEmailFactorAdapter;
    private final cn6 nullableOAuthFactorAdapter;
    private final cn6 nullablePhoneFactorAdapter;
    private final cn6 nullableRecoveryCodeFactorAdapter;
    private final cn6 nullableWebAuthnFactorAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public AuthenticationFactorJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("delivery_method", "type", "last_authenticated_at", "email_factor", "phone_number_factor", "google_oauth_factor", "microsoft_oauth_factor", "apple_oauth_factor", "github_oauth_factor", "gitlab_oauth_factor", "facebook_oauth_factor", "discord_oauth_factor", "salesforce_oauth_factor", "yahoo_oauth_factor", "slack_oauth_factor", "amazon_oauth_factor", "bitbucket_oauth_factor", "linkedin_oauth_factor", "coinbase_oauth_factor", "twitch_oauth_factor", "twitter_oauth_factor", "tiktok_oauth_factor", "snapchat_oauth_factor", "figma_oauth_factor", "webauthn_factor", "biometric_factor", "authenticator_app_factor", "recovery_code_factor", "crypto_wallet_factor");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "deliveryMethod");
        this.nullableEmailFactorAdapter = m18Var.a(AuthenticationFactor.EmailFactor.class, fn4Var, "emailFactor");
        this.nullablePhoneFactorAdapter = m18Var.a(AuthenticationFactor.PhoneFactor.class, fn4Var, "phoneFactor");
        this.nullableOAuthFactorAdapter = m18Var.a(AuthenticationFactor.OAuthFactor.class, fn4Var, "googleOAuthFactor");
        this.nullableWebAuthnFactorAdapter = m18Var.a(AuthenticationFactor.WebAuthnFactor.class, fn4Var, "webAuthnFactor");
        this.nullableBiometricFactorAdapter = m18Var.a(AuthenticationFactor.BiometricFactor.class, fn4Var, "biometricFactor");
        this.nullableAuthenticatorAppFactorAdapter = m18Var.a(AuthenticationFactor.AuthenticatorAppFactor.class, fn4Var, "authenticatorAppFactor");
        this.nullableRecoveryCodeFactorAdapter = m18Var.a(AuthenticationFactor.RecoveryCodeFactor.class, fn4Var, "recoveryCodeFactor");
        this.nullableCryptoWalletFactorAdapter = m18Var.a(AuthenticationFactor.CryptoWalletFactor.class, fn4Var, "cryptoWalletFactor");
    }

    @Override // defpackage.cn6
    public AuthenticationFactor fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        String str3 = null;
        AuthenticationFactor.EmailFactor emailFactor = null;
        AuthenticationFactor.PhoneFactor phoneFactor = null;
        AuthenticationFactor.OAuthFactor oAuthFactor = null;
        AuthenticationFactor.OAuthFactor oAuthFactor2 = null;
        AuthenticationFactor.OAuthFactor oAuthFactor3 = null;
        AuthenticationFactor.OAuthFactor oAuthFactor4 = null;
        AuthenticationFactor.OAuthFactor oAuthFactor5 = null;
        AuthenticationFactor.OAuthFactor oAuthFactor6 = null;
        AuthenticationFactor.OAuthFactor oAuthFactor7 = null;
        AuthenticationFactor.OAuthFactor oAuthFactor8 = null;
        AuthenticationFactor.OAuthFactor oAuthFactor9 = null;
        AuthenticationFactor.OAuthFactor oAuthFactor10 = null;
        AuthenticationFactor.OAuthFactor oAuthFactor11 = null;
        AuthenticationFactor.OAuthFactor oAuthFactor12 = null;
        AuthenticationFactor.OAuthFactor oAuthFactor13 = null;
        AuthenticationFactor.OAuthFactor oAuthFactor14 = null;
        AuthenticationFactor.OAuthFactor oAuthFactor15 = null;
        AuthenticationFactor.OAuthFactor oAuthFactor16 = null;
        AuthenticationFactor.OAuthFactor oAuthFactor17 = null;
        AuthenticationFactor.OAuthFactor oAuthFactor18 = null;
        AuthenticationFactor.OAuthFactor oAuthFactor19 = null;
        AuthenticationFactor.WebAuthnFactor webAuthnFactor = null;
        AuthenticationFactor.BiometricFactor biometricFactor = null;
        AuthenticationFactor.AuthenticatorAppFactor authenticatorAppFactor = null;
        AuthenticationFactor.RecoveryCodeFactor recoveryCodeFactor = null;
        AuthenticationFactor.CryptoWalletFactor cryptoWalletFactor = null;
        while (true) {
            String str4 = str;
            String str5 = str2;
            String str6 = str3;
            if (!ro6Var.l()) {
                AuthenticationFactor.EmailFactor emailFactor2 = emailFactor;
                ro6Var.h();
                if (str4 == null) {
                    throw lmc.f("deliveryMethod", "delivery_method", ro6Var);
                }
                if (str5 == null) {
                    throw lmc.f("type", "type", ro6Var);
                }
                if (str6 != null) {
                    return new AuthenticationFactor(str4, str5, str6, emailFactor2, phoneFactor, oAuthFactor, oAuthFactor2, oAuthFactor3, oAuthFactor4, oAuthFactor5, oAuthFactor6, oAuthFactor7, oAuthFactor8, oAuthFactor9, oAuthFactor10, oAuthFactor11, oAuthFactor12, oAuthFactor13, oAuthFactor14, oAuthFactor15, oAuthFactor16, oAuthFactor17, oAuthFactor18, oAuthFactor19, webAuthnFactor, biometricFactor, authenticatorAppFactor, recoveryCodeFactor, cryptoWalletFactor);
                }
                throw lmc.f("lastAuthenticatedAt", "last_authenticated_at", ro6Var);
            }
            AuthenticationFactor.EmailFactor emailFactor3 = emailFactor;
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("deliveryMethod", "delivery_method", ro6Var);
                    }
                    emailFactor = emailFactor3;
                    str2 = str5;
                    str3 = str6;
                    break;
                    break;
                case 1:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("type", "type", ro6Var);
                    }
                    emailFactor = emailFactor3;
                    str = str4;
                    str3 = str6;
                    break;
                    break;
                case 2:
                    str3 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str3 == null) {
                        throw lmc.l("lastAuthenticatedAt", "last_authenticated_at", ro6Var);
                    }
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    break;
                    break;
                case 3:
                    emailFactor = (AuthenticationFactor.EmailFactor) this.nullableEmailFactorAdapter.fromJson(ro6Var);
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                case 4:
                    phoneFactor = (AuthenticationFactor.PhoneFactor) this.nullablePhoneFactorAdapter.fromJson(ro6Var);
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                case 5:
                    oAuthFactor = (AuthenticationFactor.OAuthFactor) this.nullableOAuthFactorAdapter.fromJson(ro6Var);
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                case 6:
                    oAuthFactor2 = (AuthenticationFactor.OAuthFactor) this.nullableOAuthFactorAdapter.fromJson(ro6Var);
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                case 7:
                    oAuthFactor3 = (AuthenticationFactor.OAuthFactor) this.nullableOAuthFactorAdapter.fromJson(ro6Var);
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                case 8:
                    oAuthFactor4 = (AuthenticationFactor.OAuthFactor) this.nullableOAuthFactorAdapter.fromJson(ro6Var);
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                case 9:
                    oAuthFactor5 = (AuthenticationFactor.OAuthFactor) this.nullableOAuthFactorAdapter.fromJson(ro6Var);
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                case 10:
                    oAuthFactor6 = (AuthenticationFactor.OAuthFactor) this.nullableOAuthFactorAdapter.fromJson(ro6Var);
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                case 11:
                    oAuthFactor7 = (AuthenticationFactor.OAuthFactor) this.nullableOAuthFactorAdapter.fromJson(ro6Var);
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                case 12:
                    oAuthFactor8 = (AuthenticationFactor.OAuthFactor) this.nullableOAuthFactorAdapter.fromJson(ro6Var);
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                case 13:
                    oAuthFactor9 = (AuthenticationFactor.OAuthFactor) this.nullableOAuthFactorAdapter.fromJson(ro6Var);
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                case 14:
                    oAuthFactor10 = (AuthenticationFactor.OAuthFactor) this.nullableOAuthFactorAdapter.fromJson(ro6Var);
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                case 15:
                    oAuthFactor11 = (AuthenticationFactor.OAuthFactor) this.nullableOAuthFactorAdapter.fromJson(ro6Var);
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                case 16:
                    oAuthFactor12 = (AuthenticationFactor.OAuthFactor) this.nullableOAuthFactorAdapter.fromJson(ro6Var);
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                case 17:
                    oAuthFactor13 = (AuthenticationFactor.OAuthFactor) this.nullableOAuthFactorAdapter.fromJson(ro6Var);
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                case 18:
                    oAuthFactor14 = (AuthenticationFactor.OAuthFactor) this.nullableOAuthFactorAdapter.fromJson(ro6Var);
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                case 19:
                    oAuthFactor15 = (AuthenticationFactor.OAuthFactor) this.nullableOAuthFactorAdapter.fromJson(ro6Var);
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                case 20:
                    oAuthFactor16 = (AuthenticationFactor.OAuthFactor) this.nullableOAuthFactorAdapter.fromJson(ro6Var);
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                case 21:
                    oAuthFactor17 = (AuthenticationFactor.OAuthFactor) this.nullableOAuthFactorAdapter.fromJson(ro6Var);
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                    oAuthFactor18 = (AuthenticationFactor.OAuthFactor) this.nullableOAuthFactorAdapter.fromJson(ro6Var);
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                    oAuthFactor19 = (AuthenticationFactor.OAuthFactor) this.nullableOAuthFactorAdapter.fromJson(ro6Var);
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                    webAuthnFactor = (AuthenticationFactor.WebAuthnFactor) this.nullableWebAuthnFactorAdapter.fromJson(ro6Var);
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                    biometricFactor = (AuthenticationFactor.BiometricFactor) this.nullableBiometricFactorAdapter.fromJson(ro6Var);
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                    authenticatorAppFactor = (AuthenticationFactor.AuthenticatorAppFactor) this.nullableAuthenticatorAppFactorAdapter.fromJson(ro6Var);
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                    recoveryCodeFactor = (AuthenticationFactor.RecoveryCodeFactor) this.nullableRecoveryCodeFactorAdapter.fromJson(ro6Var);
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                    cryptoWalletFactor = (AuthenticationFactor.CryptoWalletFactor) this.nullableCryptoWalletFactorAdapter.fromJson(ro6Var);
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                default:
                    emailFactor = emailFactor3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, AuthenticationFactor authenticationFactor) {
        pp6Var.getClass();
        if (authenticationFactor == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("delivery_method");
        this.stringAdapter.toJson(pp6Var, authenticationFactor.getDeliveryMethod());
        pp6Var.p("type");
        this.stringAdapter.toJson(pp6Var, authenticationFactor.getType());
        pp6Var.p("last_authenticated_at");
        this.stringAdapter.toJson(pp6Var, authenticationFactor.getLastAuthenticatedAt());
        pp6Var.p("email_factor");
        this.nullableEmailFactorAdapter.toJson(pp6Var, authenticationFactor.getEmailFactor());
        pp6Var.p("phone_number_factor");
        this.nullablePhoneFactorAdapter.toJson(pp6Var, authenticationFactor.getPhoneFactor());
        pp6Var.p("google_oauth_factor");
        this.nullableOAuthFactorAdapter.toJson(pp6Var, authenticationFactor.getGoogleOAuthFactor());
        pp6Var.p("microsoft_oauth_factor");
        this.nullableOAuthFactorAdapter.toJson(pp6Var, authenticationFactor.getMicrosoftOAuthFactor());
        pp6Var.p("apple_oauth_factor");
        this.nullableOAuthFactorAdapter.toJson(pp6Var, authenticationFactor.getAppleOAuthFactor());
        pp6Var.p("github_oauth_factor");
        this.nullableOAuthFactorAdapter.toJson(pp6Var, authenticationFactor.getGithubOAuthFactor());
        pp6Var.p("gitlab_oauth_factor");
        this.nullableOAuthFactorAdapter.toJson(pp6Var, authenticationFactor.getGitlabOAuthFactor());
        pp6Var.p("facebook_oauth_factor");
        this.nullableOAuthFactorAdapter.toJson(pp6Var, authenticationFactor.getFacebookOAuthFactor());
        pp6Var.p("discord_oauth_factor");
        this.nullableOAuthFactorAdapter.toJson(pp6Var, authenticationFactor.getDiscordOAuthFactor());
        pp6Var.p("salesforce_oauth_factor");
        this.nullableOAuthFactorAdapter.toJson(pp6Var, authenticationFactor.getSalesforceOAuthFactor());
        pp6Var.p("yahoo_oauth_factor");
        this.nullableOAuthFactorAdapter.toJson(pp6Var, authenticationFactor.getYahooOAuthFactor());
        pp6Var.p("slack_oauth_factor");
        this.nullableOAuthFactorAdapter.toJson(pp6Var, authenticationFactor.getSlackOAuthFactor());
        pp6Var.p("amazon_oauth_factor");
        this.nullableOAuthFactorAdapter.toJson(pp6Var, authenticationFactor.getAmazonOAuthFactor());
        pp6Var.p("bitbucket_oauth_factor");
        this.nullableOAuthFactorAdapter.toJson(pp6Var, authenticationFactor.getBitbucketOAuthFactor());
        pp6Var.p("linkedin_oauth_factor");
        this.nullableOAuthFactorAdapter.toJson(pp6Var, authenticationFactor.getLinkedinOAuthFactor());
        pp6Var.p("coinbase_oauth_factor");
        this.nullableOAuthFactorAdapter.toJson(pp6Var, authenticationFactor.getCoinbaseOAuthFactor());
        pp6Var.p("twitch_oauth_factor");
        this.nullableOAuthFactorAdapter.toJson(pp6Var, authenticationFactor.getTwitchOAuthFactor());
        pp6Var.p("twitter_oauth_factor");
        this.nullableOAuthFactorAdapter.toJson(pp6Var, authenticationFactor.getTwitterOAuthFactor());
        pp6Var.p("tiktok_oauth_factor");
        this.nullableOAuthFactorAdapter.toJson(pp6Var, authenticationFactor.getTiktokOAuthFactor());
        pp6Var.p("snapchat_oauth_factor");
        this.nullableOAuthFactorAdapter.toJson(pp6Var, authenticationFactor.getSnapchatOAuthFactor());
        pp6Var.p("figma_oauth_factor");
        this.nullableOAuthFactorAdapter.toJson(pp6Var, authenticationFactor.getFigmaOAuthFactor());
        pp6Var.p("webauthn_factor");
        this.nullableWebAuthnFactorAdapter.toJson(pp6Var, authenticationFactor.getWebAuthnFactor());
        pp6Var.p("biometric_factor");
        this.nullableBiometricFactorAdapter.toJson(pp6Var, authenticationFactor.getBiometricFactor());
        pp6Var.p("authenticator_app_factor");
        this.nullableAuthenticatorAppFactorAdapter.toJson(pp6Var, authenticationFactor.getAuthenticatorAppFactor());
        pp6Var.p("recovery_code_factor");
        this.nullableRecoveryCodeFactorAdapter.toJson(pp6Var, authenticationFactor.getRecoveryCodeFactor());
        pp6Var.p("crypto_wallet_factor");
        this.nullableCryptoWalletFactorAdapter.toJson(pp6Var, authenticationFactor.getCryptoWalletFactor());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(42, "GeneratedJsonAdapter(AuthenticationFactor)");
    }
}
