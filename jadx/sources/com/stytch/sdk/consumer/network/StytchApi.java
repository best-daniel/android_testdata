package com.stytch.sdk.consumer.network;

import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.DeviceInfo;
import com.stytch.sdk.common.EndpointOptions;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.dfp.DFPConfiguration;
import com.stytch.sdk.common.errors.StytchSDKNotConfiguredError;
import com.stytch.sdk.common.events.EventsAPI;
import com.stytch.sdk.common.network.ApiService;
import com.stytch.sdk.common.network.CommonApi;
import com.stytch.sdk.common.network.InfoHeaderModel;
import com.stytch.sdk.common.network.SafeApiCallKt;
import com.stytch.sdk.common.network.StytchAuthHeaderInterceptor;
import com.stytch.sdk.common.network.StytchDFPInterceptor;
import com.stytch.sdk.common.network.StytchDataResponse;
import com.stytch.sdk.common.network.ThreadingInterceptor;
import com.stytch.sdk.common.network.models.BasicData;
import com.stytch.sdk.common.network.models.BiometricsStartResponse;
import com.stytch.sdk.common.network.models.BootstrapData;
import com.stytch.sdk.common.network.models.CommonResponses;
import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.common.network.models.LoginOrCreateOTPData;
import com.stytch.sdk.common.network.models.NameData;
import com.stytch.sdk.common.network.models.NoResponseData;
import com.stytch.sdk.common.network.models.OTPSendResponseData;
import com.stytch.sdk.consumer.StytchClient;
import com.stytch.sdk.consumer.network.models.AuthData;
import com.stytch.sdk.consumer.network.models.B2CPasswordsAuthenticateResponseData;
import com.stytch.sdk.consumer.network.models.BiometricsAuthData;
import com.stytch.sdk.consumer.network.models.CreateResponse;
import com.stytch.sdk.consumer.network.models.CryptoWalletAuthenticateStartResponseData;
import com.stytch.sdk.consumer.network.models.CryptoWalletType;
import com.stytch.sdk.consumer.network.models.CryptoWalletsAuthenticateResponseData;
import com.stytch.sdk.consumer.network.models.DeleteAuthenticationFactorData;
import com.stytch.sdk.consumer.network.models.NativeOAuthData;
import com.stytch.sdk.consumer.network.models.OAuthAttachResponseData;
import com.stytch.sdk.consumer.network.models.OAuthData;
import com.stytch.sdk.consumer.network.models.OTPsAuthenticateResponseData;
import com.stytch.sdk.consumer.network.models.PasswordsEmailResetResponseData;
import com.stytch.sdk.consumer.network.models.PasswordsExistingPasswordResetResponseData;
import com.stytch.sdk.consumer.network.models.PasswordsSessionResetResponseData;
import com.stytch.sdk.consumer.network.models.SessionAttestResponseData;
import com.stytch.sdk.consumer.network.models.StrengthCheckResponse;
import com.stytch.sdk.consumer.network.models.TOTPAuthenticateResponseData;
import com.stytch.sdk.consumer.network.models.TOTPCreateResponseData;
import com.stytch.sdk.consumer.network.models.TOTPRecoverResponseData;
import com.stytch.sdk.consumer.network.models.TOTPRecoveryCodesResponseData;
import com.stytch.sdk.consumer.network.models.UpdateUserResponseData;
import com.stytch.sdk.consumer.network.models.UserData;
import com.stytch.sdk.consumer.network.models.UserSearchResponseData;
import com.stytch.sdk.consumer.network.models.WebAuthnAuthenticateResponseData;
import com.stytch.sdk.consumer.network.models.WebAuthnAuthenticateStartData;
import com.stytch.sdk.consumer.network.models.WebAuthnRegisterData;
import com.stytch.sdk.consumer.network.models.WebAuthnRegisterStartData;
import com.stytch.sdk.consumer.network.models.WebAuthnUpdateResponseData;
import defpackage.ex6;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.kv2;
import defpackage.ma5;
import defpackage.mwc;
import defpackage.oe9;
import defpackage.oq3;
import defpackage.osa;
import defpackage.rg6;
import defpackage.sob;
import defpackage.utb;
import defpackage.xub;
import defpackage.zh3;
import java.util.Date;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchApi implements CommonApi {
    public static StytchApiService apiService;
    private static ApiService apiServiceClass;
    public static DeviceInfo deviceInfo;
    private static StytchDFPInterceptor dfpInterceptor;
    private static EndpointOptions endpointOptions;
    public static String publicToken;
    public static final StytchApi INSTANCE = new StytchApi();
    private static final ex6 sdkUrl$delegate = new xub(new osa(26));
    public static final int $stable = 8;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Biometrics {
        public static final int $stable = 0;
        public static final Biometrics INSTANCE = new Biometrics();

        private Biometrics() {
        }

        public final Object authenticate(String str, String str2, int i, jf3<? super StytchResult<BiometricsAuthData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$Biometrics$authenticate$2(str, str2, i, null), jf3Var);
        }

        public final Object authenticateStart(String str, jf3<? super StytchResult<BiometricsStartResponse>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$Biometrics$authenticateStart$2(str, null), jf3Var);
        }

        public final Object register(String str, String str2, int i, jf3<? super StytchResult<BiometricsAuthData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$Biometrics$register$2(str, str2, i, null), jf3Var);
        }

        public final Object registerStart(String str, jf3<? super StytchResult<BiometricsStartResponse>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$Biometrics$registerStart$2(str, null), jf3Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Crypto {
        public static final int $stable = 0;
        public static final Crypto INSTANCE = new Crypto();

        private Crypto() {
        }

        public final Object authenticate(String str, CryptoWalletType cryptoWalletType, String str2, int i, jf3<? super StytchResult<CryptoWalletsAuthenticateResponseData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$Crypto$authenticate$2(str, cryptoWalletType, str2, i, null), jf3Var);
        }

        public final Object authenticateStartPrimary(String str, CryptoWalletType cryptoWalletType, jf3<? super StytchResult<CryptoWalletAuthenticateStartResponseData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$Crypto$authenticateStartPrimary$2(str, cryptoWalletType, null), jf3Var);
        }

        public final Object authenticateStartSecondary(String str, CryptoWalletType cryptoWalletType, jf3<? super StytchResult<CryptoWalletAuthenticateStartResponseData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$Crypto$authenticateStartSecondary$2(str, cryptoWalletType, null), jf3Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Events implements EventsAPI {
        public static final int $stable = 0;
        public static final Events INSTANCE = new Events();

        private Events() {
        }

        @Override // com.stytch.sdk.common.events.EventsAPI
        public Object logEvent(String str, String str2, String str3, Date date, String str4, String str5, InfoHeaderModel infoHeaderModel, Map<String, ? extends Object> map, Exception exc, jf3<? super StytchResult<NoResponseData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$Events$logEvent$2(infoHeaderModel, str, str2, str3, date, str4, str5, map, exc, null), jf3Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class MagicLinks {
        public static final int $stable = 0;
        public static final MagicLinks INSTANCE = new MagicLinks();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Email {
            public static final int $stable = 0;
            public static final Email INSTANCE = new Email();

            private Email() {
            }

            public static /* synthetic */ Object authenticate$default(Email email, String str, int i, String str2, jf3 jf3Var, int i2, Object obj) {
                if ((i2 & 2) != 0) {
                    i = oe9.g(StytchClient.INSTANCE);
                }
                return email.authenticate(str, i, str2, jf3Var);
            }

            public final Object authenticate(String str, int i, String str2, jf3<? super StytchResult<AuthData>> jf3Var) {
                return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$MagicLinks$Email$authenticate$2(str, str2, i, null), jf3Var);
            }

            public final Object loginOrCreate(String str, String str2, String str3, String str4, String str5, String str6, Locale locale, jf3<? super StytchResult<BasicData>> jf3Var) {
                return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$MagicLinks$Email$loginOrCreate$2(str, str2, str3, str4, str5, str6, locale, null), jf3Var);
            }

            public final Object sendPrimary(String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, String str6, Locale locale, jf3<? super StytchResult<BasicData>> jf3Var) {
                return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$MagicLinks$Email$sendPrimary$2(str, str2, str3, num, num2, str4, str5, str6, locale, null), jf3Var);
            }

            public final Object sendSecondary(String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, String str6, Locale locale, jf3<? super StytchResult<BasicData>> jf3Var) {
                return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$MagicLinks$Email$sendSecondary$2(str, str2, str3, num, num2, str4, str5, str6, locale, null), jf3Var);
            }
        }

        private MagicLinks() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class OAuth {
        public static final int $stable = 0;
        public static final OAuth INSTANCE = new OAuth();

        private OAuth() {
        }

        public static /* synthetic */ Object authenticateWithGoogleIdToken$default(OAuth oAuth, String str, String str2, int i, String str3, jf3 jf3Var, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                str3 = null;
            }
            return oAuth.authenticateWithGoogleIdToken(str, str2, i, str3, jf3Var);
        }

        public final Object attach(String str, jf3<? super StytchResult<OAuthAttachResponseData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$OAuth$attach$2(str, null), jf3Var);
        }

        public final Object authenticateWithGoogleIdToken(String str, String str2, int i, String str3, jf3<? super StytchResult<NativeOAuthData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$OAuth$authenticateWithGoogleIdToken$2(str, str2, i, str3, null), jf3Var);
        }

        public final Object authenticateWithThirdPartyToken(String str, int i, String str2, jf3<? super StytchResult<OAuthData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$OAuth$authenticateWithThirdPartyToken$2(str, i, str2, null), jf3Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class OTP {
        public static final int $stable = 0;
        public static final OTP INSTANCE = new OTP();

        private OTP() {
        }

        public static /* synthetic */ Object authenticateWithOTP$default(OTP otp, String str, String str2, int i, jf3 jf3Var, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                i = oe9.g(StytchClient.INSTANCE);
            }
            return otp.authenticateWithOTP(str, str2, i, jf3Var);
        }

        public static /* synthetic */ Object loginOrCreateByOTPWithSMS$default(OTP otp, String str, int i, boolean z, Locale locale, jf3 jf3Var, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                z = false;
            }
            boolean z2 = z;
            if ((i2 & 8) != 0) {
                locale = null;
            }
            return otp.loginOrCreateByOTPWithSMS(str, i, z2, locale, jf3Var);
        }

        public static /* synthetic */ Object sendOTPWithSMSPrimary$default(OTP otp, String str, Integer num, Locale locale, jf3 jf3Var, int i, Object obj) {
            if ((i & 4) != 0) {
                locale = null;
            }
            return otp.sendOTPWithSMSPrimary(str, num, locale, jf3Var);
        }

        public static /* synthetic */ Object sendOTPWithSMSSecondary$default(OTP otp, String str, Integer num, Locale locale, jf3 jf3Var, int i, Object obj) {
            if ((i & 4) != 0) {
                locale = null;
            }
            return otp.sendOTPWithSMSSecondary(str, num, locale, jf3Var);
        }

        public final Object authenticateWithOTP(String str, String str2, int i, jf3<? super StytchResult<OTPsAuthenticateResponseData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$OTP$authenticateWithOTP$2(str, str2, i, null), jf3Var);
        }

        public final Object loginOrCreateByOTPWithSMS(String str, int i, boolean z, Locale locale, jf3<? super StytchResult<LoginOrCreateOTPData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$OTP$loginOrCreateByOTPWithSMS$2(str, i, z, locale, null), jf3Var);
        }

        public final Object loginOrCreateUserByOTPWithEmail(String str, int i, String str2, String str3, Locale locale, jf3<? super StytchResult<LoginOrCreateOTPData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$OTP$loginOrCreateUserByOTPWithEmail$2(str, i, str2, str3, locale, null), jf3Var);
        }

        public final Object loginOrCreateUserByOTPWithWhatsApp(String str, int i, jf3<? super StytchResult<LoginOrCreateOTPData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$OTP$loginOrCreateUserByOTPWithWhatsApp$2(str, i, null), jf3Var);
        }

        public final Object sendOTPWithEmailPrimary(String str, Integer num, String str2, String str3, jf3<? super StytchResult<OTPSendResponseData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$OTP$sendOTPWithEmailPrimary$2(str, num, str2, str3, null), jf3Var);
        }

        public final Object sendOTPWithEmailSecondary(String str, Integer num, String str2, String str3, jf3<? super StytchResult<OTPSendResponseData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$OTP$sendOTPWithEmailSecondary$2(str, num, str2, str3, null), jf3Var);
        }

        public final Object sendOTPWithSMSPrimary(String str, Integer num, Locale locale, jf3<? super StytchResult<OTPSendResponseData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$OTP$sendOTPWithSMSPrimary$2(str, num, locale, null), jf3Var);
        }

        public final Object sendOTPWithSMSSecondary(String str, Integer num, Locale locale, jf3<? super StytchResult<OTPSendResponseData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$OTP$sendOTPWithSMSSecondary$2(str, num, locale, null), jf3Var);
        }

        public final Object sendOTPWithWhatsAppPrimary(String str, Integer num, Locale locale, jf3<? super StytchResult<OTPSendResponseData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$OTP$sendOTPWithWhatsAppPrimary$2(str, num, locale, null), jf3Var);
        }

        public final Object sendOTPWithWhatsAppSecondary(String str, Integer num, Locale locale, jf3<? super StytchResult<OTPSendResponseData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$OTP$sendOTPWithWhatsAppSecondary$2(str, num, locale, null), jf3Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Passwords {
        public static final int $stable = 0;
        public static final Passwords INSTANCE = new Passwords();

        private Passwords() {
        }

        public final Object authenticate(String str, String str2, int i, jf3<? super StytchResult<B2CPasswordsAuthenticateResponseData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$Passwords$authenticate$2(str, str2, i, null), jf3Var);
        }

        public final Object create(String str, String str2, int i, jf3<? super StytchResult<CreateResponse>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$Passwords$create$2(str, str2, i, null), jf3Var);
        }

        public final Object resetByEmail(String str, String str2, int i, String str3, Locale locale, jf3<? super StytchResult<PasswordsEmailResetResponseData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$Passwords$resetByEmail$2(str, str2, i, str3, locale, null), jf3Var);
        }

        public final Object resetByEmailStart(String str, String str2, String str3, Integer num, String str4, Integer num2, String str5, Locale locale, jf3<? super StytchResult<BasicData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$Passwords$resetByEmailStart$2(str, str2, str3, num, str4, num2, str5, locale, null), jf3Var);
        }

        public final Object resetByExisting(String str, String str2, String str3, int i, jf3<? super StytchResult<PasswordsExistingPasswordResetResponseData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$Passwords$resetByExisting$2(str, str2, str3, i, null), jf3Var);
        }

        public final Object resetBySession(String str, int i, Locale locale, jf3<? super StytchResult<PasswordsSessionResetResponseData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$Passwords$resetBySession$2(str, i, locale, null), jf3Var);
        }

        public final Object strengthCheck(String str, String str2, jf3<? super StytchResult<StrengthCheckResponse>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$Passwords$strengthCheck$2(str, str2, null), jf3Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Sessions {
        public static final int $stable = 0;
        public static final Sessions INSTANCE = new Sessions();

        private Sessions() {
        }

        public static /* synthetic */ Object attest$default(Sessions sessions, String str, String str2, Integer num, String str3, String str4, jf3 jf3Var, int i, Object obj) {
            if ((i & 4) != 0) {
                num = null;
            }
            if ((i & 8) != 0) {
                str3 = null;
            }
            if ((i & 16) != 0) {
                str4 = null;
            }
            return sessions.attest(str, str2, num, str3, str4, jf3Var);
        }

        public static /* synthetic */ Object authenticate$default(Sessions sessions, Integer num, jf3 jf3Var, int i, Object obj) {
            if ((i & 1) != 0) {
                num = null;
            }
            return sessions.authenticate(num, jf3Var);
        }

        public final Object attest(String str, String str2, Integer num, String str3, String str4, jf3<? super StytchResult<SessionAttestResponseData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$Sessions$attest$2(str, str2, num, str3, str4, null), jf3Var);
        }

        public final Object authenticate(Integer num, jf3<? super StytchResult<AuthData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$Sessions$authenticate$2(num, null), jf3Var);
        }

        public final Object revoke(jf3<? super StytchResult<BasicData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$Sessions$revoke$2(null), jf3Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class TOTP {
        public static final int $stable = 0;
        public static final TOTP INSTANCE = new TOTP();

        private TOTP() {
        }

        public final Object authenticate(String str, int i, jf3<? super StytchResult<TOTPAuthenticateResponseData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$TOTP$authenticate$2(str, i, null), jf3Var);
        }

        public final Object create(int i, jf3<? super StytchResult<TOTPCreateResponseData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$TOTP$create$2(i, null), jf3Var);
        }

        public final Object recover(String str, int i, jf3<? super StytchResult<TOTPRecoverResponseData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$TOTP$recover$2(str, i, null), jf3Var);
        }

        public final Object recoveryCodes(jf3<? super StytchResult<TOTPRecoveryCodesResponseData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$TOTP$recoveryCodes$2(null), jf3Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class UserManagement {
        public static final int $stable = 0;
        public static final UserManagement INSTANCE = new UserManagement();

        private UserManagement() {
        }

        public final Object deleteBiometricRegistrationById(String str, jf3<? super StytchResult<DeleteAuthenticationFactorData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$UserManagement$deleteBiometricRegistrationById$2(str, null), jf3Var);
        }

        public final Object deleteCryptoWalletById(String str, jf3<? super StytchResult<DeleteAuthenticationFactorData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$UserManagement$deleteCryptoWalletById$2(str, null), jf3Var);
        }

        public final Object deleteEmailById(String str, jf3<? super StytchResult<DeleteAuthenticationFactorData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$UserManagement$deleteEmailById$2(str, null), jf3Var);
        }

        public final Object deleteOAuthById(String str, jf3<? super StytchResult<DeleteAuthenticationFactorData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$UserManagement$deleteOAuthById$2(str, null), jf3Var);
        }

        public final Object deletePhoneNumberById(String str, jf3<? super StytchResult<DeleteAuthenticationFactorData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$UserManagement$deletePhoneNumberById$2(str, null), jf3Var);
        }

        public final Object deleteTotpById(String str, jf3<? super StytchResult<DeleteAuthenticationFactorData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$UserManagement$deleteTotpById$2(str, null), jf3Var);
        }

        public final Object deleteWebAuthnById(String str, jf3<? super StytchResult<DeleteAuthenticationFactorData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$UserManagement$deleteWebAuthnById$2(str, null), jf3Var);
        }

        public final Object getUser(jf3<? super StytchResult<UserData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$UserManagement$getUser$2(null), jf3Var);
        }

        public final Object searchUsers(String str, jf3<? super StytchResult<UserSearchResponseData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$UserManagement$searchUsers$2(str, null), jf3Var);
        }

        public final Object updateUser(NameData nameData, Map<String, ? extends Object> map, jf3<? super StytchResult<UpdateUserResponseData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$UserManagement$updateUser$2(nameData, map, null), jf3Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class WebAuthn {
        public static final int $stable = 0;
        public static final WebAuthn INSTANCE = new WebAuthn();

        private WebAuthn() {
        }

        public static /* synthetic */ Object authenticateStartPrimary$default(WebAuthn webAuthn, String str, boolean z, jf3 jf3Var, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return webAuthn.authenticateStartPrimary(str, z, jf3Var);
        }

        public static /* synthetic */ Object authenticateStartSecondary$default(WebAuthn webAuthn, String str, boolean z, jf3 jf3Var, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return webAuthn.authenticateStartSecondary(str, z, jf3Var);
        }

        public static /* synthetic */ Object registerStart$default(WebAuthn webAuthn, String str, String str2, String str3, boolean z, jf3 jf3Var, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = null;
            }
            if ((i & 4) != 0) {
                str3 = null;
            }
            if ((i & 8) != 0) {
                z = false;
            }
            return webAuthn.registerStart(str, str2, str3, z, jf3Var);
        }

        public final Object authenticate(String str, int i, jf3<? super StytchResult<WebAuthnAuthenticateResponseData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$WebAuthn$authenticate$2(str, i, null), jf3Var);
        }

        public final Object authenticateStartPrimary(String str, boolean z, jf3<? super StytchResult<WebAuthnAuthenticateStartData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$WebAuthn$authenticateStartPrimary$2(str, z, null), jf3Var);
        }

        public final Object authenticateStartSecondary(String str, boolean z, jf3<? super StytchResult<WebAuthnAuthenticateStartData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$WebAuthn$authenticateStartSecondary$2(str, z, null), jf3Var);
        }

        public final Object register(String str, jf3<? super StytchResult<WebAuthnRegisterData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$WebAuthn$register$2(str, null), jf3Var);
        }

        public final Object registerStart(String str, String str2, String str3, boolean z, jf3<? super StytchResult<WebAuthnRegisterStartData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$WebAuthn$registerStart$2(str, str2, str3, z, null), jf3Var);
        }

        public final Object update(String str, String str2, jf3<? super StytchResult<WebAuthnUpdateResponseData>> jf3Var) {
            return StytchApi.INSTANCE.safeConsumerApiCall$sdk_release(new StytchApi$WebAuthn$update$2(str, str2, null), jf3Var);
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.network.StytchApi$getBootstrapData$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.network.StytchApi$getBootstrapData$2", f = "StytchApi.kt", l = {866}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements Function1 {
        int label;

        public AnonymousClass2(jf3<? super AnonymousClass2> jf3Var) {
            super(1, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(jf3<?> jf3Var) {
            return new AnonymousClass2(jf3Var);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(jf3<? super CommonResponses.Bootstrap.BootstrapResponse> jf3Var) {
            return ((AnonymousClass2) create(jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    mwc.g(obj);
                    return obj;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
            StytchApi stytchApi = StytchApi.INSTANCE;
            StytchApiService apiService$sdk_release = stytchApi.getApiService$sdk_release();
            String publicToken$sdk_release = stytchApi.getPublicToken$sdk_release();
            this.label = 1;
            Object bootstrapData = apiService$sdk_release.getBootstrapData(publicToken$sdk_release, this);
            zh3 zh3Var = zh3.a;
            return bootstrapData == zh3Var ? zh3Var : bootstrapData;
        }
    }

    private StytchApi() {
    }

    private final String getSdkUrl() {
        return (String) sdkUrl$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic safeConsumerApiCall$lambda$1() {
        INSTANCE.assertInitialized$sdk_release();
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String sdkUrl_delegate$lambda$0() {
        String liveDomain;
        if (INSTANCE.isTestToken$sdk_release()) {
            EndpointOptions endpointOptions2 = endpointOptions;
            if (endpointOptions2 == null) {
                rg6.l("endpointOptions");
                throw null;
            }
            liveDomain = endpointOptions2.getTestDomain();
        } else {
            EndpointOptions endpointOptions3 = endpointOptions;
            if (endpointOptions3 == null) {
                rg6.l("endpointOptions");
                throw null;
            }
            liveDomain = endpointOptions3.getLiveDomain();
        }
        return oe9.m("https://", liveDomain, ConstantsKt.SDK_URL_PATH);
    }

    public final void assertInitialized$sdk_release() {
        if (!isInitialized$sdk_release()) {
            throw new StytchSDKNotConfiguredError("StytchClient");
        }
    }

    @Override // com.stytch.sdk.common.network.CommonApi
    public void configure(String str, DeviceInfo deviceInfo2, EndpointOptions endpointOptions2, ma5 ma5Var, DFPConfiguration dFPConfiguration) {
        str.getClass();
        deviceInfo2.getClass();
        endpointOptions2.getClass();
        ma5Var.getClass();
        dFPConfiguration.getClass();
        setPublicToken$sdk_release(str);
        setDeviceInfo$sdk_release(deviceInfo2);
        dfpInterceptor = new StytchDFPInterceptor(dFPConfiguration);
        endpointOptions = endpointOptions2;
        String sdkUrl = getSdkUrl();
        ThreadingInterceptor threadingInterceptor = new ThreadingInterceptor();
        StytchAuthHeaderInterceptor stytchAuthHeaderInterceptor = new StytchAuthHeaderInterceptor(deviceInfo2, str, ma5Var);
        StytchDFPInterceptor stytchDFPInterceptor = dfpInterceptor;
        if (stytchDFPInterceptor == null) {
            rg6.l("dfpInterceptor");
            throw null;
        }
        ApiService apiService2 = new ApiService(sdkUrl, kv2.n(threadingInterceptor, stytchAuthHeaderInterceptor, stytchDFPInterceptor));
        apiServiceClass = apiService2;
        setApiService$sdk_release((StytchApiService) apiService2.getRetrofit$sdk_release().b(StytchApiService.class));
    }

    @Override // com.stytch.sdk.common.network.CommonApi
    public void configureDFP(DFPConfiguration dFPConfiguration) {
        dFPConfiguration.getClass();
        StytchDFPInterceptor stytchDFPInterceptor = dfpInterceptor;
        if (stytchDFPInterceptor != null) {
            stytchDFPInterceptor.setDfpConfiguration$sdk_release(dFPConfiguration);
        } else {
            rg6.l("dfpInterceptor");
            throw null;
        }
    }

    public final StytchApiService getApiService$sdk_release() {
        StytchApiService stytchApiService = apiService;
        if (stytchApiService != null) {
            return stytchApiService;
        }
        rg6.l("apiService");
        throw null;
    }

    @Override // com.stytch.sdk.common.network.CommonApi
    public Object getBootstrapData(jf3<? super StytchResult<BootstrapData>> jf3Var) {
        return safeConsumerApiCall$sdk_release(new AnonymousClass2(null), jf3Var);
    }

    public final DeviceInfo getDeviceInfo$sdk_release() {
        DeviceInfo deviceInfo2 = deviceInfo;
        if (deviceInfo2 != null) {
            return deviceInfo2;
        }
        rg6.l("deviceInfo");
        throw null;
    }

    public final String getPublicToken$sdk_release() {
        String str = publicToken;
        if (str != null) {
            return str;
        }
        rg6.l("publicToken");
        throw null;
    }

    public final boolean isInitialized$sdk_release() {
        return (publicToken == null || deviceInfo == null) ? false : true;
    }

    public final boolean isTestToken$sdk_release() {
        assertInitialized$sdk_release();
        return sob.z(getPublicToken$sdk_release(), "public-token-test", false);
    }

    public final <T1, T extends StytchDataResponse<T1>> Object safeConsumerApiCall$sdk_release(Function1 function1, jf3<? super StytchResult<? extends T1>> jf3Var) {
        return SafeApiCallKt.safeApiCall(new osa(27), new StytchApi$safeConsumerApiCall$3(function1, null), jf3Var);
    }

    public final void setApiService$sdk_release(StytchApiService stytchApiService) {
        stytchApiService.getClass();
        apiService = stytchApiService;
    }

    public final void setDeviceInfo$sdk_release(DeviceInfo deviceInfo2) {
        deviceInfo2.getClass();
        deviceInfo = deviceInfo2;
    }

    public final void setPublicToken$sdk_release(String str) {
        str.getClass();
        publicToken = str;
    }
}
