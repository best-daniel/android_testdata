package com.stytch.sdk.common.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.ih1;
import defpackage.in6;
import defpackage.ksb;
import defpackage.oe9;
import defpackage.px3;
import defpackage.rg6;
import defpackage.zm6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class AuthenticationFactor implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<AuthenticationFactor> CREATOR = new Creator();
    private final OAuthFactor amazonOAuthFactor;
    private final OAuthFactor appleOAuthFactor;
    private final AuthenticatorAppFactor authenticatorAppFactor;
    private final BiometricFactor biometricFactor;
    private final OAuthFactor bitbucketOAuthFactor;
    private final OAuthFactor coinbaseOAuthFactor;
    private final CryptoWalletFactor cryptoWalletFactor;
    private final String deliveryMethod;
    private final OAuthFactor discordOAuthFactor;
    private final EmailFactor emailFactor;
    private final OAuthFactor facebookOAuthFactor;
    private final OAuthFactor figmaOAuthFactor;
    private final OAuthFactor githubOAuthFactor;
    private final OAuthFactor gitlabOAuthFactor;
    private final OAuthFactor googleOAuthFactor;
    private final String lastAuthenticatedAt;
    private final OAuthFactor linkedinOAuthFactor;
    private final OAuthFactor microsoftOAuthFactor;
    private final PhoneFactor phoneFactor;
    private final RecoveryCodeFactor recoveryCodeFactor;
    private final OAuthFactor salesforceOAuthFactor;
    private final OAuthFactor slackOAuthFactor;
    private final OAuthFactor snapchatOAuthFactor;
    private final OAuthFactor tiktokOAuthFactor;
    private final OAuthFactor twitchOAuthFactor;
    private final OAuthFactor twitterOAuthFactor;
    private final String type;
    private final WebAuthnFactor webAuthnFactor;
    private final OAuthFactor yahooOAuthFactor;

    public AuthenticationFactor(@zm6(name = "delivery_method") String str, String str2, @zm6(name = "last_authenticated_at") String str3, @zm6(name = "email_factor") EmailFactor emailFactor, @zm6(name = "phone_number_factor") PhoneFactor phoneFactor, @zm6(name = "google_oauth_factor") OAuthFactor oAuthFactor, @zm6(name = "microsoft_oauth_factor") OAuthFactor oAuthFactor2, @zm6(name = "apple_oauth_factor") OAuthFactor oAuthFactor3, @zm6(name = "github_oauth_factor") OAuthFactor oAuthFactor4, @zm6(name = "gitlab_oauth_factor") OAuthFactor oAuthFactor5, @zm6(name = "facebook_oauth_factor") OAuthFactor oAuthFactor6, @zm6(name = "discord_oauth_factor") OAuthFactor oAuthFactor7, @zm6(name = "salesforce_oauth_factor") OAuthFactor oAuthFactor8, @zm6(name = "yahoo_oauth_factor") OAuthFactor oAuthFactor9, @zm6(name = "slack_oauth_factor") OAuthFactor oAuthFactor10, @zm6(name = "amazon_oauth_factor") OAuthFactor oAuthFactor11, @zm6(name = "bitbucket_oauth_factor") OAuthFactor oAuthFactor12, @zm6(name = "linkedin_oauth_factor") OAuthFactor oAuthFactor13, @zm6(name = "coinbase_oauth_factor") OAuthFactor oAuthFactor14, @zm6(name = "twitch_oauth_factor") OAuthFactor oAuthFactor15, @zm6(name = "twitter_oauth_factor") OAuthFactor oAuthFactor16, @zm6(name = "tiktok_oauth_factor") OAuthFactor oAuthFactor17, @zm6(name = "snapchat_oauth_factor") OAuthFactor oAuthFactor18, @zm6(name = "figma_oauth_factor") OAuthFactor oAuthFactor19, @zm6(name = "webauthn_factor") WebAuthnFactor webAuthnFactor, @zm6(name = "biometric_factor") BiometricFactor biometricFactor, @zm6(name = "authenticator_app_factor") AuthenticatorAppFactor authenticatorAppFactor, @zm6(name = "recovery_code_factor") RecoveryCodeFactor recoveryCodeFactor, @zm6(name = "crypto_wallet_factor") CryptoWalletFactor cryptoWalletFactor) {
        ih1.x(str, str2, str3);
        this.deliveryMethod = str;
        this.type = str2;
        this.lastAuthenticatedAt = str3;
        this.emailFactor = emailFactor;
        this.phoneFactor = phoneFactor;
        this.googleOAuthFactor = oAuthFactor;
        this.microsoftOAuthFactor = oAuthFactor2;
        this.appleOAuthFactor = oAuthFactor3;
        this.githubOAuthFactor = oAuthFactor4;
        this.gitlabOAuthFactor = oAuthFactor5;
        this.facebookOAuthFactor = oAuthFactor6;
        this.discordOAuthFactor = oAuthFactor7;
        this.salesforceOAuthFactor = oAuthFactor8;
        this.yahooOAuthFactor = oAuthFactor9;
        this.slackOAuthFactor = oAuthFactor10;
        this.amazonOAuthFactor = oAuthFactor11;
        this.bitbucketOAuthFactor = oAuthFactor12;
        this.linkedinOAuthFactor = oAuthFactor13;
        this.coinbaseOAuthFactor = oAuthFactor14;
        this.twitchOAuthFactor = oAuthFactor15;
        this.twitterOAuthFactor = oAuthFactor16;
        this.tiktokOAuthFactor = oAuthFactor17;
        this.snapchatOAuthFactor = oAuthFactor18;
        this.figmaOAuthFactor = oAuthFactor19;
        this.webAuthnFactor = webAuthnFactor;
        this.biometricFactor = biometricFactor;
        this.authenticatorAppFactor = authenticatorAppFactor;
        this.recoveryCodeFactor = recoveryCodeFactor;
        this.cryptoWalletFactor = cryptoWalletFactor;
    }

    public static /* synthetic */ AuthenticationFactor copy$default(AuthenticationFactor authenticationFactor, String str, String str2, String str3, EmailFactor emailFactor, PhoneFactor phoneFactor, OAuthFactor oAuthFactor, OAuthFactor oAuthFactor2, OAuthFactor oAuthFactor3, OAuthFactor oAuthFactor4, OAuthFactor oAuthFactor5, OAuthFactor oAuthFactor6, OAuthFactor oAuthFactor7, OAuthFactor oAuthFactor8, OAuthFactor oAuthFactor9, OAuthFactor oAuthFactor10, OAuthFactor oAuthFactor11, OAuthFactor oAuthFactor12, OAuthFactor oAuthFactor13, OAuthFactor oAuthFactor14, OAuthFactor oAuthFactor15, OAuthFactor oAuthFactor16, OAuthFactor oAuthFactor17, OAuthFactor oAuthFactor18, OAuthFactor oAuthFactor19, WebAuthnFactor webAuthnFactor, BiometricFactor biometricFactor, AuthenticatorAppFactor authenticatorAppFactor, RecoveryCodeFactor recoveryCodeFactor, CryptoWalletFactor cryptoWalletFactor, int i, Object obj) {
        CryptoWalletFactor cryptoWalletFactor2;
        RecoveryCodeFactor recoveryCodeFactor2;
        String str4 = (i & 1) != 0 ? authenticationFactor.deliveryMethod : str;
        String str5 = (i & 2) != 0 ? authenticationFactor.type : str2;
        String str6 = (i & 4) != 0 ? authenticationFactor.lastAuthenticatedAt : str3;
        EmailFactor emailFactor2 = (i & 8) != 0 ? authenticationFactor.emailFactor : emailFactor;
        PhoneFactor phoneFactor2 = (i & 16) != 0 ? authenticationFactor.phoneFactor : phoneFactor;
        OAuthFactor oAuthFactor20 = (i & 32) != 0 ? authenticationFactor.googleOAuthFactor : oAuthFactor;
        OAuthFactor oAuthFactor21 = (i & 64) != 0 ? authenticationFactor.microsoftOAuthFactor : oAuthFactor2;
        OAuthFactor oAuthFactor22 = (i & 128) != 0 ? authenticationFactor.appleOAuthFactor : oAuthFactor3;
        OAuthFactor oAuthFactor23 = (i & 256) != 0 ? authenticationFactor.githubOAuthFactor : oAuthFactor4;
        OAuthFactor oAuthFactor24 = (i & 512) != 0 ? authenticationFactor.gitlabOAuthFactor : oAuthFactor5;
        OAuthFactor oAuthFactor25 = (i & 1024) != 0 ? authenticationFactor.facebookOAuthFactor : oAuthFactor6;
        OAuthFactor oAuthFactor26 = (i & 2048) != 0 ? authenticationFactor.discordOAuthFactor : oAuthFactor7;
        OAuthFactor oAuthFactor27 = (i & 4096) != 0 ? authenticationFactor.salesforceOAuthFactor : oAuthFactor8;
        OAuthFactor oAuthFactor28 = (i & 8192) != 0 ? authenticationFactor.yahooOAuthFactor : oAuthFactor9;
        String str7 = str4;
        OAuthFactor oAuthFactor29 = (i & 16384) != 0 ? authenticationFactor.slackOAuthFactor : oAuthFactor10;
        OAuthFactor oAuthFactor30 = (i & 32768) != 0 ? authenticationFactor.amazonOAuthFactor : oAuthFactor11;
        OAuthFactor oAuthFactor31 = (i & 65536) != 0 ? authenticationFactor.bitbucketOAuthFactor : oAuthFactor12;
        OAuthFactor oAuthFactor32 = (i & 131072) != 0 ? authenticationFactor.linkedinOAuthFactor : oAuthFactor13;
        OAuthFactor oAuthFactor33 = (i & 262144) != 0 ? authenticationFactor.coinbaseOAuthFactor : oAuthFactor14;
        OAuthFactor oAuthFactor34 = (i & 524288) != 0 ? authenticationFactor.twitchOAuthFactor : oAuthFactor15;
        OAuthFactor oAuthFactor35 = (i & 1048576) != 0 ? authenticationFactor.twitterOAuthFactor : oAuthFactor16;
        OAuthFactor oAuthFactor36 = (i & 2097152) != 0 ? authenticationFactor.tiktokOAuthFactor : oAuthFactor17;
        OAuthFactor oAuthFactor37 = (i & 4194304) != 0 ? authenticationFactor.snapchatOAuthFactor : oAuthFactor18;
        OAuthFactor oAuthFactor38 = (i & 8388608) != 0 ? authenticationFactor.figmaOAuthFactor : oAuthFactor19;
        WebAuthnFactor webAuthnFactor2 = (i & 16777216) != 0 ? authenticationFactor.webAuthnFactor : webAuthnFactor;
        BiometricFactor biometricFactor2 = (i & 33554432) != 0 ? authenticationFactor.biometricFactor : biometricFactor;
        AuthenticatorAppFactor authenticatorAppFactor2 = (i & 67108864) != 0 ? authenticationFactor.authenticatorAppFactor : authenticatorAppFactor;
        RecoveryCodeFactor recoveryCodeFactor3 = (i & 134217728) != 0 ? authenticationFactor.recoveryCodeFactor : recoveryCodeFactor;
        if ((i & 268435456) != 0) {
            recoveryCodeFactor2 = recoveryCodeFactor3;
            cryptoWalletFactor2 = authenticationFactor.cryptoWalletFactor;
        } else {
            cryptoWalletFactor2 = cryptoWalletFactor;
            recoveryCodeFactor2 = recoveryCodeFactor3;
        }
        return authenticationFactor.copy(str7, str5, str6, emailFactor2, phoneFactor2, oAuthFactor20, oAuthFactor21, oAuthFactor22, oAuthFactor23, oAuthFactor24, oAuthFactor25, oAuthFactor26, oAuthFactor27, oAuthFactor28, oAuthFactor29, oAuthFactor30, oAuthFactor31, oAuthFactor32, oAuthFactor33, oAuthFactor34, oAuthFactor35, oAuthFactor36, oAuthFactor37, oAuthFactor38, webAuthnFactor2, biometricFactor2, authenticatorAppFactor2, recoveryCodeFactor2, cryptoWalletFactor2);
    }

    public final String component1() {
        return this.deliveryMethod;
    }

    public final OAuthFactor component10() {
        return this.gitlabOAuthFactor;
    }

    public final OAuthFactor component11() {
        return this.facebookOAuthFactor;
    }

    public final OAuthFactor component12() {
        return this.discordOAuthFactor;
    }

    public final OAuthFactor component13() {
        return this.salesforceOAuthFactor;
    }

    public final OAuthFactor component14() {
        return this.yahooOAuthFactor;
    }

    public final OAuthFactor component15() {
        return this.slackOAuthFactor;
    }

    public final OAuthFactor component16() {
        return this.amazonOAuthFactor;
    }

    public final OAuthFactor component17() {
        return this.bitbucketOAuthFactor;
    }

    public final OAuthFactor component18() {
        return this.linkedinOAuthFactor;
    }

    public final OAuthFactor component19() {
        return this.coinbaseOAuthFactor;
    }

    public final String component2() {
        return this.type;
    }

    public final OAuthFactor component20() {
        return this.twitchOAuthFactor;
    }

    public final OAuthFactor component21() {
        return this.twitterOAuthFactor;
    }

    public final OAuthFactor component22() {
        return this.tiktokOAuthFactor;
    }

    public final OAuthFactor component23() {
        return this.snapchatOAuthFactor;
    }

    public final OAuthFactor component24() {
        return this.figmaOAuthFactor;
    }

    public final WebAuthnFactor component25() {
        return this.webAuthnFactor;
    }

    public final BiometricFactor component26() {
        return this.biometricFactor;
    }

    public final AuthenticatorAppFactor component27() {
        return this.authenticatorAppFactor;
    }

    public final RecoveryCodeFactor component28() {
        return this.recoveryCodeFactor;
    }

    public final CryptoWalletFactor component29() {
        return this.cryptoWalletFactor;
    }

    public final String component3() {
        return this.lastAuthenticatedAt;
    }

    public final EmailFactor component4() {
        return this.emailFactor;
    }

    public final PhoneFactor component5() {
        return this.phoneFactor;
    }

    public final OAuthFactor component6() {
        return this.googleOAuthFactor;
    }

    public final OAuthFactor component7() {
        return this.microsoftOAuthFactor;
    }

    public final OAuthFactor component8() {
        return this.appleOAuthFactor;
    }

    public final OAuthFactor component9() {
        return this.githubOAuthFactor;
    }

    public final AuthenticationFactor copy(@zm6(name = "delivery_method") String str, String str2, @zm6(name = "last_authenticated_at") String str3, @zm6(name = "email_factor") EmailFactor emailFactor, @zm6(name = "phone_number_factor") PhoneFactor phoneFactor, @zm6(name = "google_oauth_factor") OAuthFactor oAuthFactor, @zm6(name = "microsoft_oauth_factor") OAuthFactor oAuthFactor2, @zm6(name = "apple_oauth_factor") OAuthFactor oAuthFactor3, @zm6(name = "github_oauth_factor") OAuthFactor oAuthFactor4, @zm6(name = "gitlab_oauth_factor") OAuthFactor oAuthFactor5, @zm6(name = "facebook_oauth_factor") OAuthFactor oAuthFactor6, @zm6(name = "discord_oauth_factor") OAuthFactor oAuthFactor7, @zm6(name = "salesforce_oauth_factor") OAuthFactor oAuthFactor8, @zm6(name = "yahoo_oauth_factor") OAuthFactor oAuthFactor9, @zm6(name = "slack_oauth_factor") OAuthFactor oAuthFactor10, @zm6(name = "amazon_oauth_factor") OAuthFactor oAuthFactor11, @zm6(name = "bitbucket_oauth_factor") OAuthFactor oAuthFactor12, @zm6(name = "linkedin_oauth_factor") OAuthFactor oAuthFactor13, @zm6(name = "coinbase_oauth_factor") OAuthFactor oAuthFactor14, @zm6(name = "twitch_oauth_factor") OAuthFactor oAuthFactor15, @zm6(name = "twitter_oauth_factor") OAuthFactor oAuthFactor16, @zm6(name = "tiktok_oauth_factor") OAuthFactor oAuthFactor17, @zm6(name = "snapchat_oauth_factor") OAuthFactor oAuthFactor18, @zm6(name = "figma_oauth_factor") OAuthFactor oAuthFactor19, @zm6(name = "webauthn_factor") WebAuthnFactor webAuthnFactor, @zm6(name = "biometric_factor") BiometricFactor biometricFactor, @zm6(name = "authenticator_app_factor") AuthenticatorAppFactor authenticatorAppFactor, @zm6(name = "recovery_code_factor") RecoveryCodeFactor recoveryCodeFactor, @zm6(name = "crypto_wallet_factor") CryptoWalletFactor cryptoWalletFactor) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new AuthenticationFactor(str, str2, str3, emailFactor, phoneFactor, oAuthFactor, oAuthFactor2, oAuthFactor3, oAuthFactor4, oAuthFactor5, oAuthFactor6, oAuthFactor7, oAuthFactor8, oAuthFactor9, oAuthFactor10, oAuthFactor11, oAuthFactor12, oAuthFactor13, oAuthFactor14, oAuthFactor15, oAuthFactor16, oAuthFactor17, oAuthFactor18, oAuthFactor19, webAuthnFactor, biometricFactor, authenticatorAppFactor, recoveryCodeFactor, cryptoWalletFactor);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthenticationFactor)) {
            return false;
        }
        AuthenticationFactor authenticationFactor = (AuthenticationFactor) obj;
        return rg6.d(this.deliveryMethod, authenticationFactor.deliveryMethod) && rg6.d(this.type, authenticationFactor.type) && rg6.d(this.lastAuthenticatedAt, authenticationFactor.lastAuthenticatedAt) && rg6.d(this.emailFactor, authenticationFactor.emailFactor) && rg6.d(this.phoneFactor, authenticationFactor.phoneFactor) && rg6.d(this.googleOAuthFactor, authenticationFactor.googleOAuthFactor) && rg6.d(this.microsoftOAuthFactor, authenticationFactor.microsoftOAuthFactor) && rg6.d(this.appleOAuthFactor, authenticationFactor.appleOAuthFactor) && rg6.d(this.githubOAuthFactor, authenticationFactor.githubOAuthFactor) && rg6.d(this.gitlabOAuthFactor, authenticationFactor.gitlabOAuthFactor) && rg6.d(this.facebookOAuthFactor, authenticationFactor.facebookOAuthFactor) && rg6.d(this.discordOAuthFactor, authenticationFactor.discordOAuthFactor) && rg6.d(this.salesforceOAuthFactor, authenticationFactor.salesforceOAuthFactor) && rg6.d(this.yahooOAuthFactor, authenticationFactor.yahooOAuthFactor) && rg6.d(this.slackOAuthFactor, authenticationFactor.slackOAuthFactor) && rg6.d(this.amazonOAuthFactor, authenticationFactor.amazonOAuthFactor) && rg6.d(this.bitbucketOAuthFactor, authenticationFactor.bitbucketOAuthFactor) && rg6.d(this.linkedinOAuthFactor, authenticationFactor.linkedinOAuthFactor) && rg6.d(this.coinbaseOAuthFactor, authenticationFactor.coinbaseOAuthFactor) && rg6.d(this.twitchOAuthFactor, authenticationFactor.twitchOAuthFactor) && rg6.d(this.twitterOAuthFactor, authenticationFactor.twitterOAuthFactor) && rg6.d(this.tiktokOAuthFactor, authenticationFactor.tiktokOAuthFactor) && rg6.d(this.snapchatOAuthFactor, authenticationFactor.snapchatOAuthFactor) && rg6.d(this.figmaOAuthFactor, authenticationFactor.figmaOAuthFactor) && rg6.d(this.webAuthnFactor, authenticationFactor.webAuthnFactor) && rg6.d(this.biometricFactor, authenticationFactor.biometricFactor) && rg6.d(this.authenticatorAppFactor, authenticationFactor.authenticatorAppFactor) && rg6.d(this.recoveryCodeFactor, authenticationFactor.recoveryCodeFactor) && rg6.d(this.cryptoWalletFactor, authenticationFactor.cryptoWalletFactor);
    }

    public final OAuthFactor getAmazonOAuthFactor() {
        return this.amazonOAuthFactor;
    }

    public final OAuthFactor getAppleOAuthFactor() {
        return this.appleOAuthFactor;
    }

    public final AuthenticatorAppFactor getAuthenticatorAppFactor() {
        return this.authenticatorAppFactor;
    }

    public final BiometricFactor getBiometricFactor() {
        return this.biometricFactor;
    }

    public final OAuthFactor getBitbucketOAuthFactor() {
        return this.bitbucketOAuthFactor;
    }

    public final OAuthFactor getCoinbaseOAuthFactor() {
        return this.coinbaseOAuthFactor;
    }

    public final CryptoWalletFactor getCryptoWalletFactor() {
        return this.cryptoWalletFactor;
    }

    public final String getDeliveryMethod() {
        return this.deliveryMethod;
    }

    public final OAuthFactor getDiscordOAuthFactor() {
        return this.discordOAuthFactor;
    }

    public final EmailFactor getEmailFactor() {
        return this.emailFactor;
    }

    public final OAuthFactor getFacebookOAuthFactor() {
        return this.facebookOAuthFactor;
    }

    public final OAuthFactor getFigmaOAuthFactor() {
        return this.figmaOAuthFactor;
    }

    public final OAuthFactor getGithubOAuthFactor() {
        return this.githubOAuthFactor;
    }

    public final OAuthFactor getGitlabOAuthFactor() {
        return this.gitlabOAuthFactor;
    }

    public final OAuthFactor getGoogleOAuthFactor() {
        return this.googleOAuthFactor;
    }

    public final String getLastAuthenticatedAt() {
        return this.lastAuthenticatedAt;
    }

    public final OAuthFactor getLinkedinOAuthFactor() {
        return this.linkedinOAuthFactor;
    }

    public final OAuthFactor getMicrosoftOAuthFactor() {
        return this.microsoftOAuthFactor;
    }

    public final PhoneFactor getPhoneFactor() {
        return this.phoneFactor;
    }

    public final RecoveryCodeFactor getRecoveryCodeFactor() {
        return this.recoveryCodeFactor;
    }

    public final OAuthFactor getSalesforceOAuthFactor() {
        return this.salesforceOAuthFactor;
    }

    public final OAuthFactor getSlackOAuthFactor() {
        return this.slackOAuthFactor;
    }

    public final OAuthFactor getSnapchatOAuthFactor() {
        return this.snapchatOAuthFactor;
    }

    public final OAuthFactor getTiktokOAuthFactor() {
        return this.tiktokOAuthFactor;
    }

    public final OAuthFactor getTwitchOAuthFactor() {
        return this.twitchOAuthFactor;
    }

    public final OAuthFactor getTwitterOAuthFactor() {
        return this.twitterOAuthFactor;
    }

    public final String getType() {
        return this.type;
    }

    public final WebAuthnFactor getWebAuthnFactor() {
        return this.webAuthnFactor;
    }

    public final OAuthFactor getYahooOAuthFactor() {
        return this.yahooOAuthFactor;
    }

    public int hashCode() {
        int iH = ksb.h(ksb.h(this.deliveryMethod.hashCode() * 31, 31, this.type), 31, this.lastAuthenticatedAt);
        EmailFactor emailFactor = this.emailFactor;
        int iHashCode = (iH + (emailFactor == null ? 0 : emailFactor.hashCode())) * 31;
        PhoneFactor phoneFactor = this.phoneFactor;
        int iHashCode2 = (iHashCode + (phoneFactor == null ? 0 : phoneFactor.hashCode())) * 31;
        OAuthFactor oAuthFactor = this.googleOAuthFactor;
        int iHashCode3 = (iHashCode2 + (oAuthFactor == null ? 0 : oAuthFactor.hashCode())) * 31;
        OAuthFactor oAuthFactor2 = this.microsoftOAuthFactor;
        int iHashCode4 = (iHashCode3 + (oAuthFactor2 == null ? 0 : oAuthFactor2.hashCode())) * 31;
        OAuthFactor oAuthFactor3 = this.appleOAuthFactor;
        int iHashCode5 = (iHashCode4 + (oAuthFactor3 == null ? 0 : oAuthFactor3.hashCode())) * 31;
        OAuthFactor oAuthFactor4 = this.githubOAuthFactor;
        int iHashCode6 = (iHashCode5 + (oAuthFactor4 == null ? 0 : oAuthFactor4.hashCode())) * 31;
        OAuthFactor oAuthFactor5 = this.gitlabOAuthFactor;
        int iHashCode7 = (iHashCode6 + (oAuthFactor5 == null ? 0 : oAuthFactor5.hashCode())) * 31;
        OAuthFactor oAuthFactor6 = this.facebookOAuthFactor;
        int iHashCode8 = (iHashCode7 + (oAuthFactor6 == null ? 0 : oAuthFactor6.hashCode())) * 31;
        OAuthFactor oAuthFactor7 = this.discordOAuthFactor;
        int iHashCode9 = (iHashCode8 + (oAuthFactor7 == null ? 0 : oAuthFactor7.hashCode())) * 31;
        OAuthFactor oAuthFactor8 = this.salesforceOAuthFactor;
        int iHashCode10 = (iHashCode9 + (oAuthFactor8 == null ? 0 : oAuthFactor8.hashCode())) * 31;
        OAuthFactor oAuthFactor9 = this.yahooOAuthFactor;
        int iHashCode11 = (iHashCode10 + (oAuthFactor9 == null ? 0 : oAuthFactor9.hashCode())) * 31;
        OAuthFactor oAuthFactor10 = this.slackOAuthFactor;
        int iHashCode12 = (iHashCode11 + (oAuthFactor10 == null ? 0 : oAuthFactor10.hashCode())) * 31;
        OAuthFactor oAuthFactor11 = this.amazonOAuthFactor;
        int iHashCode13 = (iHashCode12 + (oAuthFactor11 == null ? 0 : oAuthFactor11.hashCode())) * 31;
        OAuthFactor oAuthFactor12 = this.bitbucketOAuthFactor;
        int iHashCode14 = (iHashCode13 + (oAuthFactor12 == null ? 0 : oAuthFactor12.hashCode())) * 31;
        OAuthFactor oAuthFactor13 = this.linkedinOAuthFactor;
        int iHashCode15 = (iHashCode14 + (oAuthFactor13 == null ? 0 : oAuthFactor13.hashCode())) * 31;
        OAuthFactor oAuthFactor14 = this.coinbaseOAuthFactor;
        int iHashCode16 = (iHashCode15 + (oAuthFactor14 == null ? 0 : oAuthFactor14.hashCode())) * 31;
        OAuthFactor oAuthFactor15 = this.twitchOAuthFactor;
        int iHashCode17 = (iHashCode16 + (oAuthFactor15 == null ? 0 : oAuthFactor15.hashCode())) * 31;
        OAuthFactor oAuthFactor16 = this.twitterOAuthFactor;
        int iHashCode18 = (iHashCode17 + (oAuthFactor16 == null ? 0 : oAuthFactor16.hashCode())) * 31;
        OAuthFactor oAuthFactor17 = this.tiktokOAuthFactor;
        int iHashCode19 = (iHashCode18 + (oAuthFactor17 == null ? 0 : oAuthFactor17.hashCode())) * 31;
        OAuthFactor oAuthFactor18 = this.snapchatOAuthFactor;
        int iHashCode20 = (iHashCode19 + (oAuthFactor18 == null ? 0 : oAuthFactor18.hashCode())) * 31;
        OAuthFactor oAuthFactor19 = this.figmaOAuthFactor;
        int iHashCode21 = (iHashCode20 + (oAuthFactor19 == null ? 0 : oAuthFactor19.hashCode())) * 31;
        WebAuthnFactor webAuthnFactor = this.webAuthnFactor;
        int iHashCode22 = (iHashCode21 + (webAuthnFactor == null ? 0 : webAuthnFactor.hashCode())) * 31;
        BiometricFactor biometricFactor = this.biometricFactor;
        int iHashCode23 = (iHashCode22 + (biometricFactor == null ? 0 : biometricFactor.hashCode())) * 31;
        AuthenticatorAppFactor authenticatorAppFactor = this.authenticatorAppFactor;
        int iHashCode24 = (iHashCode23 + (authenticatorAppFactor == null ? 0 : authenticatorAppFactor.hashCode())) * 31;
        RecoveryCodeFactor recoveryCodeFactor = this.recoveryCodeFactor;
        int iHashCode25 = (iHashCode24 + (recoveryCodeFactor == null ? 0 : recoveryCodeFactor.hashCode())) * 31;
        CryptoWalletFactor cryptoWalletFactor = this.cryptoWalletFactor;
        return iHashCode25 + (cryptoWalletFactor != null ? cryptoWalletFactor.hashCode() : 0);
    }

    public String toString() {
        String str = this.deliveryMethod;
        String str2 = this.type;
        String str3 = this.lastAuthenticatedAt;
        EmailFactor emailFactor = this.emailFactor;
        PhoneFactor phoneFactor = this.phoneFactor;
        OAuthFactor oAuthFactor = this.googleOAuthFactor;
        OAuthFactor oAuthFactor2 = this.microsoftOAuthFactor;
        OAuthFactor oAuthFactor3 = this.appleOAuthFactor;
        OAuthFactor oAuthFactor4 = this.githubOAuthFactor;
        OAuthFactor oAuthFactor5 = this.gitlabOAuthFactor;
        OAuthFactor oAuthFactor6 = this.facebookOAuthFactor;
        OAuthFactor oAuthFactor7 = this.discordOAuthFactor;
        OAuthFactor oAuthFactor8 = this.salesforceOAuthFactor;
        OAuthFactor oAuthFactor9 = this.yahooOAuthFactor;
        OAuthFactor oAuthFactor10 = this.slackOAuthFactor;
        OAuthFactor oAuthFactor11 = this.amazonOAuthFactor;
        OAuthFactor oAuthFactor12 = this.bitbucketOAuthFactor;
        OAuthFactor oAuthFactor13 = this.linkedinOAuthFactor;
        OAuthFactor oAuthFactor14 = this.coinbaseOAuthFactor;
        OAuthFactor oAuthFactor15 = this.twitchOAuthFactor;
        OAuthFactor oAuthFactor16 = this.twitterOAuthFactor;
        OAuthFactor oAuthFactor17 = this.tiktokOAuthFactor;
        OAuthFactor oAuthFactor18 = this.snapchatOAuthFactor;
        OAuthFactor oAuthFactor19 = this.figmaOAuthFactor;
        WebAuthnFactor webAuthnFactor = this.webAuthnFactor;
        BiometricFactor biometricFactor = this.biometricFactor;
        AuthenticatorAppFactor authenticatorAppFactor = this.authenticatorAppFactor;
        RecoveryCodeFactor recoveryCodeFactor = this.recoveryCodeFactor;
        CryptoWalletFactor cryptoWalletFactor = this.cryptoWalletFactor;
        StringBuilder sbO = ch0.o("AuthenticationFactor(deliveryMethod=", str, ", type=", str2, ", lastAuthenticatedAt=");
        sbO.append(str3);
        sbO.append(", emailFactor=");
        sbO.append(emailFactor);
        sbO.append(", phoneFactor=");
        sbO.append(phoneFactor);
        sbO.append(", googleOAuthFactor=");
        sbO.append(oAuthFactor);
        sbO.append(", microsoftOAuthFactor=");
        sbO.append(oAuthFactor2);
        sbO.append(", appleOAuthFactor=");
        sbO.append(oAuthFactor3);
        sbO.append(", githubOAuthFactor=");
        sbO.append(oAuthFactor4);
        sbO.append(", gitlabOAuthFactor=");
        sbO.append(oAuthFactor5);
        sbO.append(", facebookOAuthFactor=");
        sbO.append(oAuthFactor6);
        sbO.append(", discordOAuthFactor=");
        sbO.append(oAuthFactor7);
        sbO.append(", salesforceOAuthFactor=");
        sbO.append(oAuthFactor8);
        sbO.append(", yahooOAuthFactor=");
        sbO.append(oAuthFactor9);
        sbO.append(", slackOAuthFactor=");
        sbO.append(oAuthFactor10);
        sbO.append(", amazonOAuthFactor=");
        sbO.append(oAuthFactor11);
        sbO.append(", bitbucketOAuthFactor=");
        sbO.append(oAuthFactor12);
        sbO.append(", linkedinOAuthFactor=");
        sbO.append(oAuthFactor13);
        sbO.append(", coinbaseOAuthFactor=");
        sbO.append(oAuthFactor14);
        sbO.append(", twitchOAuthFactor=");
        sbO.append(oAuthFactor15);
        sbO.append(", twitterOAuthFactor=");
        sbO.append(oAuthFactor16);
        sbO.append(", tiktokOAuthFactor=");
        sbO.append(oAuthFactor17);
        sbO.append(", snapchatOAuthFactor=");
        sbO.append(oAuthFactor18);
        sbO.append(", figmaOAuthFactor=");
        sbO.append(oAuthFactor19);
        sbO.append(", webAuthnFactor=");
        sbO.append(webAuthnFactor);
        sbO.append(", biometricFactor=");
        sbO.append(biometricFactor);
        sbO.append(", authenticatorAppFactor=");
        sbO.append(authenticatorAppFactor);
        sbO.append(", recoveryCodeFactor=");
        sbO.append(recoveryCodeFactor);
        sbO.append(", cryptoWalletFactor=");
        sbO.append(cryptoWalletFactor);
        sbO.append(")");
        return sbO.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.deliveryMethod);
        parcel.writeString(this.type);
        parcel.writeString(this.lastAuthenticatedAt);
        EmailFactor emailFactor = this.emailFactor;
        if (emailFactor == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            emailFactor.writeToParcel(parcel, i);
        }
        PhoneFactor phoneFactor = this.phoneFactor;
        if (phoneFactor == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            phoneFactor.writeToParcel(parcel, i);
        }
        OAuthFactor oAuthFactor = this.googleOAuthFactor;
        if (oAuthFactor == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            oAuthFactor.writeToParcel(parcel, i);
        }
        OAuthFactor oAuthFactor2 = this.microsoftOAuthFactor;
        if (oAuthFactor2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            oAuthFactor2.writeToParcel(parcel, i);
        }
        OAuthFactor oAuthFactor3 = this.appleOAuthFactor;
        if (oAuthFactor3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            oAuthFactor3.writeToParcel(parcel, i);
        }
        OAuthFactor oAuthFactor4 = this.githubOAuthFactor;
        if (oAuthFactor4 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            oAuthFactor4.writeToParcel(parcel, i);
        }
        OAuthFactor oAuthFactor5 = this.gitlabOAuthFactor;
        if (oAuthFactor5 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            oAuthFactor5.writeToParcel(parcel, i);
        }
        OAuthFactor oAuthFactor6 = this.facebookOAuthFactor;
        if (oAuthFactor6 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            oAuthFactor6.writeToParcel(parcel, i);
        }
        OAuthFactor oAuthFactor7 = this.discordOAuthFactor;
        if (oAuthFactor7 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            oAuthFactor7.writeToParcel(parcel, i);
        }
        OAuthFactor oAuthFactor8 = this.salesforceOAuthFactor;
        if (oAuthFactor8 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            oAuthFactor8.writeToParcel(parcel, i);
        }
        OAuthFactor oAuthFactor9 = this.yahooOAuthFactor;
        if (oAuthFactor9 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            oAuthFactor9.writeToParcel(parcel, i);
        }
        OAuthFactor oAuthFactor10 = this.slackOAuthFactor;
        if (oAuthFactor10 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            oAuthFactor10.writeToParcel(parcel, i);
        }
        OAuthFactor oAuthFactor11 = this.amazonOAuthFactor;
        if (oAuthFactor11 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            oAuthFactor11.writeToParcel(parcel, i);
        }
        OAuthFactor oAuthFactor12 = this.bitbucketOAuthFactor;
        if (oAuthFactor12 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            oAuthFactor12.writeToParcel(parcel, i);
        }
        OAuthFactor oAuthFactor13 = this.linkedinOAuthFactor;
        if (oAuthFactor13 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            oAuthFactor13.writeToParcel(parcel, i);
        }
        OAuthFactor oAuthFactor14 = this.coinbaseOAuthFactor;
        if (oAuthFactor14 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            oAuthFactor14.writeToParcel(parcel, i);
        }
        OAuthFactor oAuthFactor15 = this.twitchOAuthFactor;
        if (oAuthFactor15 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            oAuthFactor15.writeToParcel(parcel, i);
        }
        OAuthFactor oAuthFactor16 = this.twitterOAuthFactor;
        if (oAuthFactor16 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            oAuthFactor16.writeToParcel(parcel, i);
        }
        OAuthFactor oAuthFactor17 = this.tiktokOAuthFactor;
        if (oAuthFactor17 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            oAuthFactor17.writeToParcel(parcel, i);
        }
        OAuthFactor oAuthFactor18 = this.snapchatOAuthFactor;
        if (oAuthFactor18 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            oAuthFactor18.writeToParcel(parcel, i);
        }
        OAuthFactor oAuthFactor19 = this.figmaOAuthFactor;
        if (oAuthFactor19 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            oAuthFactor19.writeToParcel(parcel, i);
        }
        WebAuthnFactor webAuthnFactor = this.webAuthnFactor;
        if (webAuthnFactor == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            webAuthnFactor.writeToParcel(parcel, i);
        }
        BiometricFactor biometricFactor = this.biometricFactor;
        if (biometricFactor == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            biometricFactor.writeToParcel(parcel, i);
        }
        AuthenticatorAppFactor authenticatorAppFactor = this.authenticatorAppFactor;
        if (authenticatorAppFactor == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            authenticatorAppFactor.writeToParcel(parcel, i);
        }
        RecoveryCodeFactor recoveryCodeFactor = this.recoveryCodeFactor;
        if (recoveryCodeFactor == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            recoveryCodeFactor.writeToParcel(parcel, i);
        }
        CryptoWalletFactor cryptoWalletFactor = this.cryptoWalletFactor;
        if (cryptoWalletFactor == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            cryptoWalletFactor.writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @in6(generateAdapter = true)
    public static final class AuthenticatorAppFactor implements Parcelable {
        private final String totpId;
        public static final Parcelable.Creator<AuthenticatorAppFactor> CREATOR = new Creator();
        public static final int $stable = 8;

        public AuthenticatorAppFactor(@zm6(name = "totp_id") String str) {
            str.getClass();
            this.totpId = str;
        }

        public static /* synthetic */ AuthenticatorAppFactor copy$default(AuthenticatorAppFactor authenticatorAppFactor, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = authenticatorAppFactor.totpId;
            }
            return authenticatorAppFactor.copy(str);
        }

        public final String component1() {
            return this.totpId;
        }

        public final AuthenticatorAppFactor copy(@zm6(name = "totp_id") String str) {
            str.getClass();
            return new AuthenticatorAppFactor(str);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AuthenticatorAppFactor) && rg6.d(this.totpId, ((AuthenticatorAppFactor) obj).totpId);
        }

        public final String getTotpId() {
            return this.totpId;
        }

        public int hashCode() {
            return this.totpId.hashCode();
        }

        public String toString() {
            return oe9.m("AuthenticatorAppFactor(totpId=", this.totpId, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.totpId);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<AuthenticatorAppFactor> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AuthenticatorAppFactor createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new AuthenticatorAppFactor(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AuthenticatorAppFactor[] newArray(int i) {
                return new AuthenticatorAppFactor[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @in6(generateAdapter = true)
    public static final class BiometricFactor implements Parcelable {
        private final String biometricRegistrationId;
        public static final Parcelable.Creator<BiometricFactor> CREATOR = new Creator();
        public static final int $stable = 8;

        public BiometricFactor(@zm6(name = "biometric_registration_id") String str) {
            str.getClass();
            this.biometricRegistrationId = str;
        }

        public static /* synthetic */ BiometricFactor copy$default(BiometricFactor biometricFactor, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = biometricFactor.biometricRegistrationId;
            }
            return biometricFactor.copy(str);
        }

        public final String component1() {
            return this.biometricRegistrationId;
        }

        public final BiometricFactor copy(@zm6(name = "biometric_registration_id") String str) {
            str.getClass();
            return new BiometricFactor(str);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof BiometricFactor) && rg6.d(this.biometricRegistrationId, ((BiometricFactor) obj).biometricRegistrationId);
        }

        public final String getBiometricRegistrationId() {
            return this.biometricRegistrationId;
        }

        public int hashCode() {
            return this.biometricRegistrationId.hashCode();
        }

        public String toString() {
            return oe9.m("BiometricFactor(biometricRegistrationId=", this.biometricRegistrationId, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.biometricRegistrationId);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<BiometricFactor> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final BiometricFactor createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new BiometricFactor(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final BiometricFactor[] newArray(int i) {
                return new BiometricFactor[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @in6(generateAdapter = true)
    public static final class CryptoWalletFactor implements Parcelable {
        private final String cryptoWalletAddress;
        private final String cryptoWalletId;
        private final String cryptoWalletType;
        public static final Parcelable.Creator<CryptoWalletFactor> CREATOR = new Creator();
        public static final int $stable = 8;

        public CryptoWalletFactor(@zm6(name = "crypto_wallet_id") String str, @zm6(name = "crypto_wallet_address") String str2, @zm6(name = "crypto_wallet_type") String str3) {
            ih1.x(str, str2, str3);
            this.cryptoWalletId = str;
            this.cryptoWalletAddress = str2;
            this.cryptoWalletType = str3;
        }

        public static /* synthetic */ CryptoWalletFactor copy$default(CryptoWalletFactor cryptoWalletFactor, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cryptoWalletFactor.cryptoWalletId;
            }
            if ((i & 2) != 0) {
                str2 = cryptoWalletFactor.cryptoWalletAddress;
            }
            if ((i & 4) != 0) {
                str3 = cryptoWalletFactor.cryptoWalletType;
            }
            return cryptoWalletFactor.copy(str, str2, str3);
        }

        public final String component1() {
            return this.cryptoWalletId;
        }

        public final String component2() {
            return this.cryptoWalletAddress;
        }

        public final String component3() {
            return this.cryptoWalletType;
        }

        public final CryptoWalletFactor copy(@zm6(name = "crypto_wallet_id") String str, @zm6(name = "crypto_wallet_address") String str2, @zm6(name = "crypto_wallet_type") String str3) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            return new CryptoWalletFactor(str, str2, str3);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CryptoWalletFactor)) {
                return false;
            }
            CryptoWalletFactor cryptoWalletFactor = (CryptoWalletFactor) obj;
            return rg6.d(this.cryptoWalletId, cryptoWalletFactor.cryptoWalletId) && rg6.d(this.cryptoWalletAddress, cryptoWalletFactor.cryptoWalletAddress) && rg6.d(this.cryptoWalletType, cryptoWalletFactor.cryptoWalletType);
        }

        public final String getCryptoWalletAddress() {
            return this.cryptoWalletAddress;
        }

        public final String getCryptoWalletId() {
            return this.cryptoWalletId;
        }

        public final String getCryptoWalletType() {
            return this.cryptoWalletType;
        }

        public int hashCode() {
            return this.cryptoWalletType.hashCode() + ksb.h(this.cryptoWalletId.hashCode() * 31, 31, this.cryptoWalletAddress);
        }

        public String toString() {
            String str = this.cryptoWalletId;
            String str2 = this.cryptoWalletAddress;
            return ch0.l(ch0.o("CryptoWalletFactor(cryptoWalletId=", str, ", cryptoWalletAddress=", str2, ", cryptoWalletType="), this.cryptoWalletType, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.cryptoWalletId);
            parcel.writeString(this.cryptoWalletAddress);
            parcel.writeString(this.cryptoWalletType);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<CryptoWalletFactor> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final CryptoWalletFactor createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new CryptoWalletFactor(parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final CryptoWalletFactor[] newArray(int i) {
                return new CryptoWalletFactor[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @in6(generateAdapter = true)
    public static final class EmailFactor implements Parcelable {
        private final String emailAddress;
        private final String emailId;
        public static final Parcelable.Creator<EmailFactor> CREATOR = new Creator();
        public static final int $stable = 8;

        public EmailFactor(@zm6(name = "email_id") String str, @zm6(name = "email_address") String str2) {
            str.getClass();
            str2.getClass();
            this.emailId = str;
            this.emailAddress = str2;
        }

        public static /* synthetic */ EmailFactor copy$default(EmailFactor emailFactor, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = emailFactor.emailId;
            }
            if ((i & 2) != 0) {
                str2 = emailFactor.emailAddress;
            }
            return emailFactor.copy(str, str2);
        }

        public final String component1() {
            return this.emailId;
        }

        public final String component2() {
            return this.emailAddress;
        }

        public final EmailFactor copy(@zm6(name = "email_id") String str, @zm6(name = "email_address") String str2) {
            str.getClass();
            str2.getClass();
            return new EmailFactor(str, str2);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EmailFactor)) {
                return false;
            }
            EmailFactor emailFactor = (EmailFactor) obj;
            return rg6.d(this.emailId, emailFactor.emailId) && rg6.d(this.emailAddress, emailFactor.emailAddress);
        }

        public final String getEmailAddress() {
            return this.emailAddress;
        }

        public final String getEmailId() {
            return this.emailId;
        }

        public int hashCode() {
            return this.emailAddress.hashCode() + (this.emailId.hashCode() * 31);
        }

        public String toString() {
            return px3.j("EmailFactor(emailId=", this.emailId, ", emailAddress=", this.emailAddress, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.emailId);
            parcel.writeString(this.emailAddress);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<EmailFactor> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final EmailFactor createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new EmailFactor(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final EmailFactor[] newArray(int i) {
                return new EmailFactor[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @in6(generateAdapter = true)
    public static final class OAuthFactor implements Parcelable {
        private final String emailId;
        private final String id;
        private final String providerSubject;
        public static final Parcelable.Creator<OAuthFactor> CREATOR = new Creator();
        public static final int $stable = 8;

        public OAuthFactor(String str, @zm6(name = "email_id") String str2, @zm6(name = "provider_subject") String str3) {
            str.getClass();
            str3.getClass();
            this.id = str;
            this.emailId = str2;
            this.providerSubject = str3;
        }

        public static /* synthetic */ OAuthFactor copy$default(OAuthFactor oAuthFactor, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = oAuthFactor.id;
            }
            if ((i & 2) != 0) {
                str2 = oAuthFactor.emailId;
            }
            if ((i & 4) != 0) {
                str3 = oAuthFactor.providerSubject;
            }
            return oAuthFactor.copy(str, str2, str3);
        }

        public final String component1() {
            return this.id;
        }

        public final String component2() {
            return this.emailId;
        }

        public final String component3() {
            return this.providerSubject;
        }

        public final OAuthFactor copy(String str, @zm6(name = "email_id") String str2, @zm6(name = "provider_subject") String str3) {
            str.getClass();
            str3.getClass();
            return new OAuthFactor(str, str2, str3);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OAuthFactor)) {
                return false;
            }
            OAuthFactor oAuthFactor = (OAuthFactor) obj;
            return rg6.d(this.id, oAuthFactor.id) && rg6.d(this.emailId, oAuthFactor.emailId) && rg6.d(this.providerSubject, oAuthFactor.providerSubject);
        }

        public final String getEmailId() {
            return this.emailId;
        }

        public final String getId() {
            return this.id;
        }

        public final String getProviderSubject() {
            return this.providerSubject;
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.emailId;
            return this.providerSubject.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
        }

        public String toString() {
            String str = this.id;
            String str2 = this.emailId;
            return ch0.l(ch0.o("OAuthFactor(id=", str, ", emailId=", str2, ", providerSubject="), this.providerSubject, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.id);
            parcel.writeString(this.emailId);
            parcel.writeString(this.providerSubject);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<OAuthFactor> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OAuthFactor createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new OAuthFactor(parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OAuthFactor[] newArray(int i) {
                return new OAuthFactor[i];
            }
        }

        public /* synthetic */ OAuthFactor(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, str3);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @in6(generateAdapter = true)
    public static final class PhoneFactor implements Parcelable {
        private final String phoneId;
        private final String phoneNumber;
        public static final Parcelable.Creator<PhoneFactor> CREATOR = new Creator();
        public static final int $stable = 8;

        public PhoneFactor(@zm6(name = "phone_id") String str, @zm6(name = "phone_number") String str2) {
            str.getClass();
            str2.getClass();
            this.phoneId = str;
            this.phoneNumber = str2;
        }

        public static /* synthetic */ PhoneFactor copy$default(PhoneFactor phoneFactor, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = phoneFactor.phoneId;
            }
            if ((i & 2) != 0) {
                str2 = phoneFactor.phoneNumber;
            }
            return phoneFactor.copy(str, str2);
        }

        public final String component1() {
            return this.phoneId;
        }

        public final String component2() {
            return this.phoneNumber;
        }

        public final PhoneFactor copy(@zm6(name = "phone_id") String str, @zm6(name = "phone_number") String str2) {
            str.getClass();
            str2.getClass();
            return new PhoneFactor(str, str2);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PhoneFactor)) {
                return false;
            }
            PhoneFactor phoneFactor = (PhoneFactor) obj;
            return rg6.d(this.phoneId, phoneFactor.phoneId) && rg6.d(this.phoneNumber, phoneFactor.phoneNumber);
        }

        public final String getPhoneId() {
            return this.phoneId;
        }

        public final String getPhoneNumber() {
            return this.phoneNumber;
        }

        public int hashCode() {
            return this.phoneNumber.hashCode() + (this.phoneId.hashCode() * 31);
        }

        public String toString() {
            return px3.j("PhoneFactor(phoneId=", this.phoneId, ", phoneNumber=", this.phoneNumber, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.phoneId);
            parcel.writeString(this.phoneNumber);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<PhoneFactor> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PhoneFactor createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new PhoneFactor(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PhoneFactor[] newArray(int i) {
                return new PhoneFactor[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @in6(generateAdapter = true)
    public static final class RecoveryCodeFactor implements Parcelable {
        private final String totpRecoveryCodeId;
        public static final Parcelable.Creator<RecoveryCodeFactor> CREATOR = new Creator();
        public static final int $stable = 8;

        public RecoveryCodeFactor(@zm6(name = "totp_recovery_code_id") String str) {
            str.getClass();
            this.totpRecoveryCodeId = str;
        }

        public static /* synthetic */ RecoveryCodeFactor copy$default(RecoveryCodeFactor recoveryCodeFactor, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = recoveryCodeFactor.totpRecoveryCodeId;
            }
            return recoveryCodeFactor.copy(str);
        }

        public final String component1() {
            return this.totpRecoveryCodeId;
        }

        public final RecoveryCodeFactor copy(@zm6(name = "totp_recovery_code_id") String str) {
            str.getClass();
            return new RecoveryCodeFactor(str);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RecoveryCodeFactor) && rg6.d(this.totpRecoveryCodeId, ((RecoveryCodeFactor) obj).totpRecoveryCodeId);
        }

        public final String getTotpRecoveryCodeId() {
            return this.totpRecoveryCodeId;
        }

        public int hashCode() {
            return this.totpRecoveryCodeId.hashCode();
        }

        public String toString() {
            return oe9.m("RecoveryCodeFactor(totpRecoveryCodeId=", this.totpRecoveryCodeId, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.totpRecoveryCodeId);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<RecoveryCodeFactor> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RecoveryCodeFactor createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new RecoveryCodeFactor(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RecoveryCodeFactor[] newArray(int i) {
                return new RecoveryCodeFactor[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @in6(generateAdapter = true)
    public static final class WebAuthnFactor implements Parcelable {
        private final String domain;
        private final String userAgent;
        private final String webauthnRegistrationId;
        public static final Parcelable.Creator<WebAuthnFactor> CREATOR = new Creator();
        public static final int $stable = 8;

        public WebAuthnFactor(@zm6(name = "webauthn_registration_id") String str, String str2, @zm6(name = "user_agent") String str3) {
            ih1.x(str, str2, str3);
            this.webauthnRegistrationId = str;
            this.domain = str2;
            this.userAgent = str3;
        }

        public static /* synthetic */ WebAuthnFactor copy$default(WebAuthnFactor webAuthnFactor, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = webAuthnFactor.webauthnRegistrationId;
            }
            if ((i & 2) != 0) {
                str2 = webAuthnFactor.domain;
            }
            if ((i & 4) != 0) {
                str3 = webAuthnFactor.userAgent;
            }
            return webAuthnFactor.copy(str, str2, str3);
        }

        public final String component1() {
            return this.webauthnRegistrationId;
        }

        public final String component2() {
            return this.domain;
        }

        public final String component3() {
            return this.userAgent;
        }

        public final WebAuthnFactor copy(@zm6(name = "webauthn_registration_id") String str, String str2, @zm6(name = "user_agent") String str3) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            return new WebAuthnFactor(str, str2, str3);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WebAuthnFactor)) {
                return false;
            }
            WebAuthnFactor webAuthnFactor = (WebAuthnFactor) obj;
            return rg6.d(this.webauthnRegistrationId, webAuthnFactor.webauthnRegistrationId) && rg6.d(this.domain, webAuthnFactor.domain) && rg6.d(this.userAgent, webAuthnFactor.userAgent);
        }

        public final String getDomain() {
            return this.domain;
        }

        public final String getUserAgent() {
            return this.userAgent;
        }

        public final String getWebauthnRegistrationId() {
            return this.webauthnRegistrationId;
        }

        public int hashCode() {
            return this.userAgent.hashCode() + ksb.h(this.webauthnRegistrationId.hashCode() * 31, 31, this.domain);
        }

        public String toString() {
            String str = this.webauthnRegistrationId;
            String str2 = this.domain;
            return ch0.l(ch0.o("WebAuthnFactor(webauthnRegistrationId=", str, ", domain=", str2, ", userAgent="), this.userAgent, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.webauthnRegistrationId);
            parcel.writeString(this.domain);
            parcel.writeString(this.userAgent);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<WebAuthnFactor> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final WebAuthnFactor createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new WebAuthnFactor(parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final WebAuthnFactor[] newArray(int i) {
                return new WebAuthnFactor[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<AuthenticationFactor> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AuthenticationFactor createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new AuthenticationFactor(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : EmailFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : PhoneFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OAuthFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OAuthFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OAuthFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OAuthFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OAuthFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OAuthFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OAuthFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OAuthFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OAuthFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OAuthFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OAuthFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OAuthFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OAuthFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OAuthFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OAuthFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OAuthFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OAuthFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OAuthFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OAuthFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : WebAuthnFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : BiometricFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : AuthenticatorAppFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : RecoveryCodeFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : CryptoWalletFactor.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AuthenticationFactor[] newArray(int i) {
            return new AuthenticationFactor[i];
        }
    }
}
