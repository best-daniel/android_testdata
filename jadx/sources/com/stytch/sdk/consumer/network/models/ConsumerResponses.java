package com.stytch.sdk.consumer.network.models;

import com.stytch.sdk.common.network.StytchDataResponse;
import com.stytch.sdk.common.network.models.LoginOrCreateOTPData;
import com.stytch.sdk.common.network.models.OTPSendResponseData;
import defpackage.in6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ConsumerResponses {
    public static final int $stable = 0;
    public static final ConsumerResponses INSTANCE = new ConsumerResponses();

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @in6(generateAdapter = true)
    public static final class AuthenticateResponse extends StytchDataResponse<AuthData> {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AuthenticateResponse(AuthData authData) {
            super(authData);
            authData.getClass();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Biometrics {
        public static final int $stable = 0;
        public static final Biometrics INSTANCE = new Biometrics();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class AuthenticateResponse extends StytchDataResponse<BiometricsAuthData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AuthenticateResponse(BiometricsAuthData biometricsAuthData) {
                super(biometricsAuthData);
                biometricsAuthData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class RegisterResponse extends StytchDataResponse<BiometricsAuthData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RegisterResponse(BiometricsAuthData biometricsAuthData) {
                super(biometricsAuthData);
                biometricsAuthData.getClass();
            }
        }

        private Biometrics() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Crypto {
        public static final int $stable = 0;
        public static final Crypto INSTANCE = new Crypto();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class AuthenticateResponse extends StytchDataResponse<CryptoWalletsAuthenticateResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AuthenticateResponse(CryptoWalletsAuthenticateResponseData cryptoWalletsAuthenticateResponseData) {
                super(cryptoWalletsAuthenticateResponseData);
                cryptoWalletsAuthenticateResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class AuthenticateStartResponse extends StytchDataResponse<CryptoWalletAuthenticateStartResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AuthenticateStartResponse(CryptoWalletAuthenticateStartResponseData cryptoWalletAuthenticateStartResponseData) {
                super(cryptoWalletAuthenticateStartResponseData);
                cryptoWalletAuthenticateStartResponseData.getClass();
            }
        }

        private Crypto() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @in6(generateAdapter = true)
    public static final class LoginOrCreateOTPResponse extends StytchDataResponse<LoginOrCreateOTPData> {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoginOrCreateOTPResponse(LoginOrCreateOTPData loginOrCreateOTPData) {
            super(loginOrCreateOTPData);
            loginOrCreateOTPData.getClass();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class OAuth {
        public static final int $stable = 0;
        public static final OAuth INSTANCE = new OAuth();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class AttachResponse extends StytchDataResponse<OAuthAttachResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AttachResponse(OAuthAttachResponseData oAuthAttachResponseData) {
                super(oAuthAttachResponseData);
                oAuthAttachResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class NativeOAuthAuthenticateResponse extends StytchDataResponse<NativeOAuthData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NativeOAuthAuthenticateResponse(NativeOAuthData nativeOAuthData) {
                super(nativeOAuthData);
                nativeOAuthData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class OAuthAuthenticateResponse extends StytchDataResponse<OAuthData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OAuthAuthenticateResponse(OAuthData oAuthData) {
                super(oAuthData);
                oAuthData.getClass();
            }
        }

        private OAuth() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class OTP {
        public static final int $stable = 0;
        public static final OTP INSTANCE = new OTP();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class OTPsAuthenticateResponse extends StytchDataResponse<OTPsAuthenticateResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OTPsAuthenticateResponse(OTPsAuthenticateResponseData oTPsAuthenticateResponseData) {
                super(oTPsAuthenticateResponseData);
                oTPsAuthenticateResponseData.getClass();
            }
        }

        private OTP() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @in6(generateAdapter = true)
    public static final class OTPSendResponse extends StytchDataResponse<OTPSendResponseData> {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OTPSendResponse(OTPSendResponseData oTPSendResponseData) {
            super(oTPSendResponseData);
            oTPSendResponseData.getClass();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Passwords {
        public static final int $stable = 0;
        public static final Passwords INSTANCE = new Passwords();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class B2CPasswordsAuthenticateResponse extends StytchDataResponse<B2CPasswordsAuthenticateResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B2CPasswordsAuthenticateResponse(B2CPasswordsAuthenticateResponseData b2CPasswordsAuthenticateResponseData) {
                super(b2CPasswordsAuthenticateResponseData);
                b2CPasswordsAuthenticateResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class PasswordsCreateResponse extends StytchDataResponse<CreateResponse> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PasswordsCreateResponse(CreateResponse createResponse) {
                super(createResponse);
                createResponse.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class PasswordsEmailResetResponse extends StytchDataResponse<PasswordsEmailResetResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PasswordsEmailResetResponse(PasswordsEmailResetResponseData passwordsEmailResetResponseData) {
                super(passwordsEmailResetResponseData);
                passwordsEmailResetResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class PasswordsExistingPasswordResetResponse extends StytchDataResponse<PasswordsExistingPasswordResetResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PasswordsExistingPasswordResetResponse(PasswordsExistingPasswordResetResponseData passwordsExistingPasswordResetResponseData) {
                super(passwordsExistingPasswordResetResponseData);
                passwordsExistingPasswordResetResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class PasswordsSessionResetResponse extends StytchDataResponse<PasswordsSessionResetResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PasswordsSessionResetResponse(PasswordsSessionResetResponseData passwordsSessionResetResponseData) {
                super(passwordsSessionResetResponseData);
                passwordsSessionResetResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class PasswordsStrengthCheckResponse extends StytchDataResponse<StrengthCheckResponse> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PasswordsStrengthCheckResponse(StrengthCheckResponse strengthCheckResponse) {
                super(strengthCheckResponse);
                strengthCheckResponse.getClass();
            }
        }

        private Passwords() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Session {
        public static final int $stable = 0;
        public static final Session INSTANCE = new Session();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class SessionAttestResponse extends StytchDataResponse<SessionAttestResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SessionAttestResponse(SessionAttestResponseData sessionAttestResponseData) {
                super(sessionAttestResponseData);
                sessionAttestResponseData.getClass();
            }
        }

        private Session() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class TOTP {
        public static final int $stable = 0;
        public static final TOTP INSTANCE = new TOTP();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class TOTPAuthenticateResponse extends StytchDataResponse<TOTPAuthenticateResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TOTPAuthenticateResponse(TOTPAuthenticateResponseData tOTPAuthenticateResponseData) {
                super(tOTPAuthenticateResponseData);
                tOTPAuthenticateResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class TOTPCreateResponse extends StytchDataResponse<TOTPCreateResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TOTPCreateResponse(TOTPCreateResponseData tOTPCreateResponseData) {
                super(tOTPCreateResponseData);
                tOTPCreateResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class TOTPRecoverResponse extends StytchDataResponse<TOTPRecoverResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TOTPRecoverResponse(TOTPRecoverResponseData tOTPRecoverResponseData) {
                super(tOTPRecoverResponseData);
                tOTPRecoverResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class TOTPRecoveryCodesResponse extends StytchDataResponse<TOTPRecoveryCodesResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TOTPRecoveryCodesResponse(TOTPRecoveryCodesResponseData tOTPRecoveryCodesResponseData) {
                super(tOTPRecoveryCodesResponseData);
                tOTPRecoveryCodesResponseData.getClass();
            }
        }

        private TOTP() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class User {
        public static final int $stable = 0;
        public static final User INSTANCE = new User();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class DeleteFactorResponse extends StytchDataResponse<DeleteAuthenticationFactorData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DeleteFactorResponse(DeleteAuthenticationFactorData deleteAuthenticationFactorData) {
                super(deleteAuthenticationFactorData);
                deleteAuthenticationFactorData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class UpdateUserResponse extends StytchDataResponse<UpdateUserResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UpdateUserResponse(UpdateUserResponseData updateUserResponseData) {
                super(updateUserResponseData);
                updateUserResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class UserResponse extends StytchDataResponse<UserData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UserResponse(UserData userData) {
                super(userData);
                userData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class UserSearchResponse extends StytchDataResponse<UserSearchResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UserSearchResponse(UserSearchResponseData userSearchResponseData) {
                super(userSearchResponseData);
                userSearchResponseData.getClass();
            }
        }

        private User() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class WebAuthn {
        public static final int $stable = 0;
        public static final WebAuthn INSTANCE = new WebAuthn();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class AuthenticateResponse extends StytchDataResponse<WebAuthnAuthenticateStartData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AuthenticateResponse(WebAuthnAuthenticateStartData webAuthnAuthenticateStartData) {
                super(webAuthnAuthenticateStartData);
                webAuthnAuthenticateStartData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class RegisterResponse extends StytchDataResponse<WebAuthnRegisterData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RegisterResponse(WebAuthnRegisterData webAuthnRegisterData) {
                super(webAuthnRegisterData);
                webAuthnRegisterData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class RegisterStartResponse extends StytchDataResponse<WebAuthnRegisterStartData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RegisterStartResponse(WebAuthnRegisterStartData webAuthnRegisterStartData) {
                super(webAuthnRegisterStartData);
                webAuthnRegisterStartData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class UpdateResponse extends StytchDataResponse<WebAuthnUpdateResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UpdateResponse(WebAuthnUpdateResponseData webAuthnUpdateResponseData) {
                super(webAuthnUpdateResponseData);
                webAuthnUpdateResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class WebAuthnAuthenticateResponse extends StytchDataResponse<WebAuthnAuthenticateResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WebAuthnAuthenticateResponse(WebAuthnAuthenticateResponseData webAuthnAuthenticateResponseData) {
                super(webAuthnAuthenticateResponseData);
                webAuthnAuthenticateResponseData.getClass();
            }
        }

        private WebAuthn() {
        }
    }

    private ConsumerResponses() {
    }
}
