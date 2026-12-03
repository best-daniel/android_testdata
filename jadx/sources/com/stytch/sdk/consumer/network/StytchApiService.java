package com.stytch.sdk.consumer.network;

import com.stytch.sdk.common.annotations.DFPPAEnabled;
import com.stytch.sdk.common.network.ApiService;
import com.stytch.sdk.common.network.models.CommonRequests;
import com.stytch.sdk.common.network.models.CommonResponses;
import com.stytch.sdk.consumer.network.models.ConsumerRequests;
import com.stytch.sdk.consumer.network.models.ConsumerResponses;
import defpackage.eu8;
import defpackage.iic;
import defpackage.jf3;
import defpackage.jm3;
import defpackage.sp8;
import defpackage.vp8;
import defpackage.wb5;
import defpackage.ww0;
import defpackage.zu9;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface StytchApiService extends ApiService.ApiEndpoints {
    @sp8("magic_links/authenticate")
    Object authenticate(@ww0 ConsumerRequests.MagicLinks.AuthenticateRequest authenticateRequest, jf3<? super ConsumerResponses.AuthenticateResponse> jf3Var);

    @sp8("sessions/authenticate")
    Object authenticateSessions(@ww0 CommonRequests.Sessions.AuthenticateRequest authenticateRequest, jf3<? super ConsumerResponses.AuthenticateResponse> jf3Var);

    @sp8("oauth/google/id_token/authenticate")
    Object authenticateWithGoogleIdToken(@ww0 ConsumerRequests.OAuth.Google.AuthenticateRequest authenticateRequest, jf3<? super ConsumerResponses.OAuth.NativeOAuthAuthenticateResponse> jf3Var);

    @sp8("otps/authenticate")
    @DFPPAEnabled
    Object authenticateWithOTP(@ww0 ConsumerRequests.OTP.Authenticate authenticate, jf3<? super ConsumerResponses.OTP.OTPsAuthenticateResponse> jf3Var);

    @sp8("passwords/authenticate")
    @DFPPAEnabled
    Object authenticateWithPasswords(@ww0 ConsumerRequests.Passwords.AuthenticateRequest authenticateRequest, jf3<? super ConsumerResponses.Passwords.B2CPasswordsAuthenticateResponse> jf3Var);

    @sp8("oauth/authenticate")
    Object authenticateWithThirdPartyToken(@ww0 ConsumerRequests.OAuth.ThirdParty.AuthenticateRequest authenticateRequest, jf3<? super ConsumerResponses.OAuth.OAuthAuthenticateResponse> jf3Var);

    @sp8("biometrics/authenticate")
    @DFPPAEnabled
    Object biometricsAuthenticate(@ww0 ConsumerRequests.Biometrics.AuthenticateRequest authenticateRequest, jf3<? super ConsumerResponses.Biometrics.AuthenticateResponse> jf3Var);

    @sp8("biometrics/authenticate/start")
    Object biometricsAuthenticateStart(@ww0 ConsumerRequests.Biometrics.AuthenticateStartRequest authenticateStartRequest, jf3<? super CommonResponses.Biometrics.AuthenticateStartResponse> jf3Var);

    @sp8("biometrics/register")
    Object biometricsRegister(@ww0 ConsumerRequests.Biometrics.RegisterRequest registerRequest, jf3<? super ConsumerResponses.Biometrics.RegisterResponse> jf3Var);

    @sp8("biometrics/register/start")
    Object biometricsRegisterStart(@ww0 ConsumerRequests.Biometrics.RegisterStartRequest registerStartRequest, jf3<? super CommonResponses.Biometrics.RegisterStartResponse> jf3Var);

    @sp8("crypto_wallets/authenticate")
    @DFPPAEnabled
    Object cryptoWalletAuthenticate(@ww0 ConsumerRequests.Crypto.CryptoWalletAuthenticateRequest cryptoWalletAuthenticateRequest, jf3<? super ConsumerResponses.Crypto.AuthenticateResponse> jf3Var);

    @sp8("crypto_wallets/authenticate/start/primary")
    Object cryptoWalletAuthenticateStartPrimary(@ww0 ConsumerRequests.Crypto.CryptoWalletAuthenticateStartRequest cryptoWalletAuthenticateStartRequest, jf3<? super ConsumerResponses.Crypto.AuthenticateStartResponse> jf3Var);

    @sp8("crypto_wallets/authenticate/start/secondary")
    Object cryptoWalletAuthenticateStartSecondary(@ww0 ConsumerRequests.Crypto.CryptoWalletAuthenticateStartRequest cryptoWalletAuthenticateStartRequest, jf3<? super ConsumerResponses.Crypto.AuthenticateStartResponse> jf3Var);

    @jm3("users/biometric_registrations/{id}")
    Object deleteBiometricRegistrationById(@eu8("id") String str, jf3<? super ConsumerResponses.User.DeleteFactorResponse> jf3Var);

    @jm3("users/crypto_wallets/{id}")
    Object deleteCryptoWalletById(@eu8("id") String str, jf3<? super ConsumerResponses.User.DeleteFactorResponse> jf3Var);

    @jm3("users/emails/{id}")
    Object deleteEmailById(@eu8("id") String str, jf3<? super ConsumerResponses.User.DeleteFactorResponse> jf3Var);

    @jm3("users/oauth/{id}")
    Object deleteOAuthById(@eu8("id") String str, jf3<? super ConsumerResponses.User.DeleteFactorResponse> jf3Var);

    @jm3("users/phone_numbers/{id}")
    Object deletePhoneNumberById(@eu8("id") String str, jf3<? super ConsumerResponses.User.DeleteFactorResponse> jf3Var);

    @jm3("users/totps/{id}")
    Object deleteTOTPById(@eu8("id") String str, jf3<? super ConsumerResponses.User.DeleteFactorResponse> jf3Var);

    @jm3("users/webauthn_registrations/{id}")
    Object deleteWebAuthnById(@eu8("id") String str, jf3<? super ConsumerResponses.User.DeleteFactorResponse> jf3Var);

    @wb5("projects/bootstrap/{publicToken}")
    Object getBootstrapData(@eu8("publicToken") String str, jf3<? super CommonResponses.Bootstrap.BootstrapResponse> jf3Var);

    @wb5("users/me")
    Object getUser(jf3<? super ConsumerResponses.User.UserResponse> jf3Var);

    @sp8("events")
    Object logEvent(@ww0 List<CommonRequests.Events.Event> list, jf3<? super zu9<iic>> jf3Var);

    @sp8("magic_links/email/login_or_create")
    @DFPPAEnabled
    Object loginOrCreateUserByEmail(@ww0 ConsumerRequests.MagicLinks.Email.LoginOrCreateUserRequest loginOrCreateUserRequest, jf3<? super CommonResponses.BasicResponse> jf3Var);

    @sp8("otps/email/login_or_create")
    @DFPPAEnabled
    Object loginOrCreateUserByOTPWithEmail(@ww0 ConsumerRequests.OTP.Email email, jf3<? super ConsumerResponses.LoginOrCreateOTPResponse> jf3Var);

    @sp8("otps/sms/login_or_create")
    @DFPPAEnabled
    Object loginOrCreateUserByOTPWithSMS(@ww0 ConsumerRequests.OTP.SMS sms, jf3<? super ConsumerResponses.LoginOrCreateOTPResponse> jf3Var);

    @sp8("otps/whatsapp/login_or_create")
    @DFPPAEnabled
    Object loginOrCreateUserByOTPWithWhatsApp(@ww0 ConsumerRequests.OTP.WhatsApp whatsApp, jf3<? super ConsumerResponses.LoginOrCreateOTPResponse> jf3Var);

    @sp8("oauth/attach")
    Object oauthAttach(@ww0 ConsumerRequests.OAuth.AttachRequest attachRequest, jf3<? super ConsumerResponses.OAuth.AttachResponse> jf3Var);

    @sp8("passwords")
    @DFPPAEnabled
    Object passwords(@ww0 ConsumerRequests.Passwords.CreateRequest createRequest, jf3<? super ConsumerResponses.Passwords.PasswordsCreateResponse> jf3Var);

    @sp8("passwords/email/reset")
    @DFPPAEnabled
    Object resetByEmail(@ww0 ConsumerRequests.Passwords.ResetByEmailRequest resetByEmailRequest, jf3<? super ConsumerResponses.Passwords.PasswordsEmailResetResponse> jf3Var);

    @sp8("passwords/email/reset/start")
    @DFPPAEnabled
    Object resetByEmailStart(@ww0 ConsumerRequests.Passwords.ResetByEmailStartRequest resetByEmailStartRequest, jf3<? super CommonResponses.BasicResponse> jf3Var);

    @sp8("passwords/existing_password/reset")
    @DFPPAEnabled
    Object resetByExistingPassword(@ww0 ConsumerRequests.Passwords.PasswordResetByExistingPasswordRequest passwordResetByExistingPasswordRequest, jf3<? super ConsumerResponses.Passwords.PasswordsExistingPasswordResetResponse> jf3Var);

    @sp8("passwords/session/reset")
    @DFPPAEnabled
    Object resetBySession(@ww0 ConsumerRequests.Passwords.ResetBySessionRequest resetBySessionRequest, jf3<? super ConsumerResponses.Passwords.PasswordsSessionResetResponse> jf3Var);

    @sp8("sessions/revoke")
    Object revokeSessions(jf3<? super CommonResponses.Sessions.RevokeResponse> jf3Var);

    @sp8("users/search")
    Object searchUsers(@ww0 ConsumerRequests.User.SearchRequest searchRequest, jf3<? super ConsumerResponses.User.UserSearchResponse> jf3Var);

    @sp8("magic_links/email/send/primary")
    @DFPPAEnabled
    Object sendEmailMagicLinkPrimary(@ww0 ConsumerRequests.MagicLinks.SendRequest sendRequest, jf3<? super CommonResponses.SendResponse> jf3Var);

    @sp8("magic_links/email/send/secondary")
    @DFPPAEnabled
    Object sendEmailMagicLinkSecondary(@ww0 ConsumerRequests.MagicLinks.SendRequest sendRequest, jf3<? super CommonResponses.SendResponse> jf3Var);

    @sp8("otps/email/send/primary")
    @DFPPAEnabled
    Object sendOTPWithEmailPrimary(@ww0 ConsumerRequests.OTP.Email email, jf3<? super ConsumerResponses.OTPSendResponse> jf3Var);

    @sp8("otps/email/send/secondary")
    @DFPPAEnabled
    Object sendOTPWithEmailSecondary(@ww0 ConsumerRequests.OTP.Email email, jf3<? super ConsumerResponses.OTPSendResponse> jf3Var);

    @sp8("otps/sms/send/primary")
    @DFPPAEnabled
    Object sendOTPWithSMSPrimary(@ww0 ConsumerRequests.OTP.SMS sms, jf3<? super ConsumerResponses.OTPSendResponse> jf3Var);

    @sp8("otps/sms/send/secondary")
    @DFPPAEnabled
    Object sendOTPWithSMSSecondary(@ww0 ConsumerRequests.OTP.SMS sms, jf3<? super ConsumerResponses.OTPSendResponse> jf3Var);

    @sp8("otps/whatsapp/send/primary")
    @DFPPAEnabled
    Object sendOTPWithWhatsAppPrimary(@ww0 ConsumerRequests.OTP.WhatsApp whatsApp, jf3<? super ConsumerResponses.OTPSendResponse> jf3Var);

    @sp8("otps/whatsapp/send/secondary")
    @DFPPAEnabled
    Object sendOTPWithWhatsAppSecondary(@ww0 ConsumerRequests.OTP.WhatsApp whatsApp, jf3<? super ConsumerResponses.OTPSendResponse> jf3Var);

    @sp8("sessions/attest")
    Object sessionAttest(@ww0 ConsumerRequests.Session.SessionAttestRequest sessionAttestRequest, jf3<? super ConsumerResponses.Session.SessionAttestResponse> jf3Var);

    @sp8("passwords/strength_check")
    Object strengthCheck(@ww0 ConsumerRequests.Passwords.StrengthCheckRequest strengthCheckRequest, jf3<? super ConsumerResponses.Passwords.PasswordsStrengthCheckResponse> jf3Var);

    @sp8("totps/authenticate")
    @DFPPAEnabled
    Object totpsAuthenticate(@ww0 ConsumerRequests.TOTP.TOTPAuthenticateRequest tOTPAuthenticateRequest, jf3<? super ConsumerResponses.TOTP.TOTPAuthenticateResponse> jf3Var);

    @sp8("totps")
    Object totpsCreate(@ww0 ConsumerRequests.TOTP.TOTPCreateRequest tOTPCreateRequest, jf3<? super ConsumerResponses.TOTP.TOTPCreateResponse> jf3Var);

    @sp8("totps/recover")
    @DFPPAEnabled
    Object totpsRecover(@ww0 ConsumerRequests.TOTP.TOTPRecoverRequest tOTPRecoverRequest, jf3<? super ConsumerResponses.TOTP.TOTPRecoverResponse> jf3Var);

    @sp8("totps/recovery_codes")
    Object totpsRecoveryCodes(jf3<? super ConsumerResponses.TOTP.TOTPRecoveryCodesResponse> jf3Var);

    @vp8("users/me")
    Object updateUser(@ww0 ConsumerRequests.User.UpdateRequest updateRequest, jf3<? super ConsumerResponses.User.UpdateUserResponse> jf3Var);

    @sp8("webauthn/authenticate")
    @DFPPAEnabled
    Object webAuthnAuthenticate(@ww0 ConsumerRequests.WebAuthn.AuthenticateRequest authenticateRequest, jf3<? super ConsumerResponses.WebAuthn.WebAuthnAuthenticateResponse> jf3Var);

    @sp8("webauthn/authenticate/start/primary")
    Object webAuthnAuthenticateStartPrimary(@ww0 ConsumerRequests.WebAuthn.AuthenticateStartRequest authenticateStartRequest, jf3<? super ConsumerResponses.WebAuthn.AuthenticateResponse> jf3Var);

    @sp8("webauthn/authenticate/start/secondary")
    Object webAuthnAuthenticateStartSecondary(@ww0 ConsumerRequests.WebAuthn.AuthenticateStartRequest authenticateStartRequest, jf3<? super ConsumerResponses.WebAuthn.AuthenticateResponse> jf3Var);

    @sp8("webauthn/register")
    Object webAuthnRegister(@ww0 ConsumerRequests.WebAuthn.RegisterRequest registerRequest, jf3<? super ConsumerResponses.WebAuthn.RegisterResponse> jf3Var);

    @sp8("webauthn/register/start")
    Object webAuthnRegisterStart(@ww0 ConsumerRequests.WebAuthn.RegisterStartRequest registerStartRequest, jf3<? super ConsumerResponses.WebAuthn.RegisterStartResponse> jf3Var);

    @vp8("webauthn/update/{id}")
    Object webAuthnUpdate(@eu8("id") String str, @ww0 ConsumerRequests.WebAuthn.UpdateRequest updateRequest, jf3<? super ConsumerResponses.WebAuthn.UpdateResponse> jf3Var);
}
