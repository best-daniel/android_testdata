package com.stytch.sdk.b2b.network;

import com.stytch.sdk.b2b.network.models.B2BRequests;
import com.stytch.sdk.b2b.network.models.B2BResponses;
import com.stytch.sdk.common.annotations.DFPPAEnabled;
import com.stytch.sdk.common.network.ApiService;
import com.stytch.sdk.common.network.models.CommonRequests;
import com.stytch.sdk.common.network.models.CommonResponses;
import defpackage.eu8;
import defpackage.fi9;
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
public interface StytchB2BApiService extends ApiService.ApiEndpoints {
    @sp8("b2b/sessions/attest")
    Object attestSession(@ww0 B2BRequests.Session.SessionAttestRequest sessionAttestRequest, jf3<? super B2BResponses.Sessions.AttestResponse> jf3Var);

    @sp8("b2b/magic_links/authenticate")
    @DFPPAEnabled
    Object authenticate(@ww0 B2BRequests.MagicLinks.AuthenticateRequest authenticateRequest, jf3<? super B2BResponses.MagicLinks.AuthenticateResponse> jf3Var);

    @sp8("b2b/magic_links/discovery/authenticate")
    @DFPPAEnabled
    Object authenticateDiscoveryMagicLink(@ww0 B2BRequests.MagicLinks.Discovery.AuthenticateRequest authenticateRequest, jf3<? super B2BResponses.MagicLinks.DiscoveryAuthenticateResponse> jf3Var);

    @sp8("b2b/passwords/authenticate")
    @DFPPAEnabled
    Object authenticatePassword(@ww0 B2BRequests.Passwords.AuthenticateRequest authenticateRequest, jf3<? super B2BResponses.Passwords.AuthenticateResponse> jf3Var);

    @sp8("b2b/otps/sms/authenticate")
    @DFPPAEnabled
    Object authenticateSMSOTP(@ww0 B2BRequests.OTP.SMS.AuthenticateRequest authenticateRequest, jf3<? super B2BResponses.OTP.SMS.AuthenticateResponse> jf3Var);

    @sp8("b2b/sessions/authenticate")
    Object authenticateSessions(@ww0 CommonRequests.Sessions.AuthenticateRequest authenticateRequest, jf3<? super B2BResponses.Sessions.AuthenticateResponse> jf3Var);

    @sp8("b2b/totp/authenticate")
    @DFPPAEnabled
    Object authenticateTOTP(@ww0 B2BRequests.TOTP.AuthenticateRequest authenticateRequest, jf3<? super B2BResponses.TOTP.AuthenticateResponse> jf3Var);

    @sp8("b2b/organizations/members")
    Object createMember(@ww0 B2BRequests.Organization.CreateMemberRequest createMemberRequest, jf3<? super B2BResponses.Organizations.CreateMemberResponse> jf3Var);

    @sp8("b2b/discovery/organizations/create")
    Object createOrganization(@ww0 B2BRequests.Discovery.CreateRequest createRequest, jf3<? super B2BResponses.Discovery.CreateOrganizationResponse> jf3Var);

    @sp8("b2b/totp")
    @DFPPAEnabled
    Object createTOTP(@ww0 B2BRequests.TOTP.CreateRequest createRequest, jf3<? super B2BResponses.TOTP.CreateResponse> jf3Var);

    @jm3("b2b/organizations/members/deletePhoneNumber")
    Object deleteMFAPhoneNumber(jf3<? super B2BResponses.Organizations.DeleteMemberAuthenticationFactorResponse> jf3Var);

    @jm3("b2b/organizations/members/deleteTOTP")
    Object deleteMFATOTP(jf3<? super B2BResponses.Organizations.DeleteMemberAuthenticationFactorResponse> jf3Var);

    @jm3("b2b/organizations/me")
    Object deleteOrganization(jf3<? super B2BResponses.Organizations.DeleteOrganizationResponse> jf3Var);

    @jm3("b2b/organizations/members/{memberId}")
    Object deleteOrganizationMember(@eu8("memberId") String str, jf3<? super B2BResponses.Organizations.DeleteMemberResponse> jf3Var);

    @jm3("b2b/organizations/members/mfa_phone_numbers/{memberId}")
    Object deleteOrganizationMemberMFAPhoneNumber(@eu8("memberId") String str, jf3<? super B2BResponses.Organizations.DeleteOrganizationMemberAuthenticationFactorResponse> jf3Var);

    @jm3("b2b/organizations/members/totp/{memberId}")
    Object deleteOrganizationMemberMFATOTP(@eu8("memberId") String str, jf3<? super B2BResponses.Organizations.DeleteOrganizationMemberAuthenticationFactorResponse> jf3Var);

    @jm3("b2b/organizations/members/passwords/{passwordId}")
    Object deleteOrganizationMemberPassword(@eu8("passwordId") String str, jf3<? super B2BResponses.Organizations.DeleteOrganizationMemberAuthenticationFactorResponse> jf3Var);

    @jm3("b2b/organizations/members/passwords/{id}")
    Object deletePassword(@eu8("id") String str, jf3<? super B2BResponses.Organizations.DeleteMemberAuthenticationFactorResponse> jf3Var);

    @sp8("b2b/discovery/organizations")
    Object discoverOrganizations(@ww0 B2BRequests.Discovery.MembershipsRequest membershipsRequest, jf3<? super B2BResponses.Discovery.DiscoverOrganizationsResponse> jf3Var);

    @sp8("b2b/sessions/exchange")
    Object exchangeSession(@ww0 B2BRequests.Session.ExchangeRequest exchangeRequest, jf3<? super B2BResponses.Sessions.ExchangeResponse> jf3Var);

    @wb5("projects/bootstrap/{publicToken}")
    Object getBootstrapData(@eu8("publicToken") String str, jf3<? super CommonResponses.Bootstrap.BootstrapResponse> jf3Var);

    @wb5("b2b/organizations/members/me")
    Object getMember(jf3<? super B2BResponses.Organizations.GetMemberResponse> jf3Var);

    @wb5("b2b/organizations/me")
    Object getOrganization(jf3<? super B2BResponses.Organizations.GetOrganizationResponse> jf3Var);

    @wb5("b2b/recovery_codes")
    Object getRecoveryCodes(jf3<? super B2BResponses.RecoveryCodes.GetResponse> jf3Var);

    @sp8("b2b/discovery/intermediate_sessions/exchange")
    Object intermediateSessionExchange(@ww0 B2BRequests.Discovery.SessionExchangeRequest sessionExchangeRequest, jf3<? super B2BResponses.Discovery.SessionExchangeResponse> jf3Var);

    @sp8("events")
    Object logEvent(@ww0 List<CommonRequests.Events.Event> list, jf3<? super zu9<iic>> jf3Var);

    @sp8("b2b/magic_links/email/login_or_signup")
    Object loginOrSignupByEmail(@ww0 B2BRequests.MagicLinks.Email.LoginOrSignupRequest loginOrSignupRequest, jf3<? super CommonResponses.BasicResponse> jf3Var);

    @sp8("b2b/oauth/authenticate")
    @DFPPAEnabled
    Object oauthAuthenticate(@ww0 B2BRequests.OAuth.AuthenticateRequest authenticateRequest, jf3<? super B2BResponses.OAuth.AuthenticateResponse> jf3Var);

    @sp8("b2b/oauth/discovery/authenticate")
    @DFPPAEnabled
    Object oauthDiscoveryAuthenticate(@ww0 B2BRequests.OAuth.DiscoveryAuthenticateRequest discoveryAuthenticateRequest, jf3<? super B2BResponses.OAuth.DiscoveryAuthenticateResponse> jf3Var);

    @sp8("b2b/otps/email/authenticate")
    @DFPPAEnabled
    Object otpEmailAuthenticate(@ww0 B2BRequests.OTP.Email.AuthenticateRequest authenticateRequest, jf3<? super B2BResponses.OTP.Email.AuthenticateResponse> jf3Var);

    @sp8("b2b/otps/email/discovery/authenticate")
    @DFPPAEnabled
    Object otpEmailDiscoveryAuthenticate(@ww0 B2BRequests.OTP.Email.Discovery.AuthenticateRequest authenticateRequest, jf3<? super B2BResponses.OTP.Email.Discovery.AuthenticateResponse> jf3Var);

    @sp8("b2b/otps/email/discovery/send")
    @DFPPAEnabled
    Object otpEmailDiscoverySend(@ww0 B2BRequests.OTP.Email.Discovery.SendRequest sendRequest, jf3<? super B2BResponses.OTP.Email.Discovery.SendResponse> jf3Var);

    @sp8("b2b/otps/email/login_or_signup")
    @DFPPAEnabled
    Object otpEmailLoginOrSignup(@ww0 B2BRequests.OTP.Email.LoginOrSignupRequest loginOrSignupRequest, jf3<? super B2BResponses.OTP.Email.LoginOrSignupResponse> jf3Var);

    @sp8("b2b/passwords/discovery/authenticate")
    @DFPPAEnabled
    Object passwordDiscoveryAuthenticate(@ww0 B2BRequests.Passwords.Discovery.AuthenticateRequest authenticateRequest, jf3<? super B2BResponses.Passwords.Discovery.AuthenticateResponse> jf3Var);

    @sp8("b2b/passwords/discovery/reset")
    @DFPPAEnabled
    Object passwordDiscoveryResetByEmail(@ww0 B2BRequests.Passwords.Discovery.ResetByEmailRequest resetByEmailRequest, jf3<? super B2BResponses.Passwords.Discovery.ResetByEmailResponse> jf3Var);

    @sp8("b2b/passwords/discovery/reset/start")
    @DFPPAEnabled
    Object passwordDiscoveryResetByEmailStart(@ww0 B2BRequests.Passwords.Discovery.ResetByEmailStartRequest resetByEmailStartRequest, jf3<? super B2BResponses.Passwords.Discovery.ResetByEmailStartResponse> jf3Var);

    @sp8("b2b/passwords/strength_check")
    Object passwordStrengthCheck(@ww0 B2BRequests.Passwords.StrengthCheckRequest strengthCheckRequest, jf3<? super B2BResponses.Passwords.StrengthCheckResponse> jf3Var);

    @vp8("b2b/organizations/members/{memberId}/reactivate")
    Object reactivateOrganizationMember(@eu8("memberId") String str, jf3<? super B2BResponses.Organizations.ReactivateMemberResponse> jf3Var);

    @sp8("b2b/recovery_codes/recover")
    @DFPPAEnabled
    Object recoverRecoveryCodes(@ww0 B2BRequests.RecoveryCodes.RecoverRequest recoverRequest, jf3<? super B2BResponses.RecoveryCodes.RecoverResponse> jf3Var);

    @sp8("b2b/passwords/email/reset")
    @DFPPAEnabled
    Object resetPasswordByEmail(@ww0 B2BRequests.Passwords.ResetByEmailRequest resetByEmailRequest, jf3<? super B2BResponses.Passwords.ResetByEmailResponse> jf3Var);

    @sp8("b2b/passwords/email/reset/start")
    @DFPPAEnabled
    Object resetPasswordByEmailStart(@ww0 B2BRequests.Passwords.ResetByEmailStartRequest resetByEmailStartRequest, jf3<? super B2BResponses.Passwords.ResetByEmailStartResponse> jf3Var);

    @sp8("b2b/passwords/existing_password/reset")
    @DFPPAEnabled
    Object resetPasswordByExisting(@ww0 B2BRequests.Passwords.ResetByExistingPasswordRequest resetByExistingPasswordRequest, jf3<? super B2BResponses.Passwords.ResetByExistingPasswordResponse> jf3Var);

    @sp8("b2b/passwords/session/reset")
    @DFPPAEnabled
    Object resetPasswordBySession(@ww0 B2BRequests.Passwords.ResetBySessionRequest resetBySessionRequest, jf3<? super B2BResponses.Passwords.ResetBySessionResponse> jf3Var);

    @sp8("b2b/sessions/revoke")
    Object revokeSessions(jf3<? super CommonResponses.Sessions.RevokeResponse> jf3Var);

    @sp8("b2b/recovery_codes/rotate")
    @DFPPAEnabled
    Object rotateRecoveryCodes(jf3<? super B2BResponses.RecoveryCodes.RotateResponse> jf3Var);

    @sp8("b2b/scim")
    Object scimCreateConnection(@ww0 B2BRequests.SCIM.B2BSCIMCreateConnection b2BSCIMCreateConnection, jf3<? super B2BResponses.SCIM.B2BSCIMCreateConnectionResponse> jf3Var);

    @jm3("b2b/scim/{connectionId}")
    Object scimDeleteConnection(@eu8("connectionId") String str, jf3<? super B2BResponses.SCIM.B2BSCIMDeleteConnectionResponse> jf3Var);

    @wb5("b2b/scim")
    Object scimGetConnection(jf3<? super B2BResponses.SCIM.B2BSCIMGetConnectionResponse> jf3Var);

    @sp8("b2b/scim/groups")
    Object scimGetConnectionGroups(@ww0 B2BRequests.SCIM.B2BSCIMGetConnectionGroups b2BSCIMGetConnectionGroups, jf3<? super B2BResponses.SCIM.B2BSCIMGetConnectionGroupsResponse> jf3Var);

    @sp8("b2b/scim/rotate/cancel")
    Object scimRotateCancel(@ww0 B2BRequests.SCIM.B2BSCIMRotateConnectionRequest b2BSCIMRotateConnectionRequest, jf3<? super B2BResponses.SCIM.B2BSCIMRotateCancelResponse> jf3Var);

    @sp8("b2b/scim/rotate/complete")
    Object scimRotateComplete(@ww0 B2BRequests.SCIM.B2BSCIMRotateConnectionRequest b2BSCIMRotateConnectionRequest, jf3<? super B2BResponses.SCIM.B2BSCIMRotateCompleteResponse> jf3Var);

    @sp8("b2b/scim/rotate/start")
    Object scimRotateStart(@ww0 B2BRequests.SCIM.B2BSCIMRotateConnectionRequest b2BSCIMRotateConnectionRequest, jf3<? super B2BResponses.SCIM.B2BSCIMRotateStartResponse> jf3Var);

    @vp8("b2b/scim/{connectionId}")
    Object scimUpdateConnection(@eu8("connectionId") String str, @ww0 B2BRequests.SCIM.B2BSCIMUpdateConnection b2BSCIMUpdateConnection, jf3<? super B2BResponses.SCIM.B2BSCIMUpdateConnectionResponse> jf3Var);

    @sp8("b2b/organizations/me/members/search")
    Object searchMembers(@ww0 B2BRequests.Organization.SearchMembersRequest searchMembersRequest, jf3<? super B2BResponses.Organizations.MemberSearchResponse> jf3Var);

    @sp8("b2b/organizations/members/search")
    Object searchOrganizationMembers(@ww0 B2BRequests.SearchManager.SearchMember searchMember, jf3<? super B2BResponses.SearchManager.SearchMemberResponse> jf3Var);

    @sp8("b2b/organizations/search")
    Object searchOrganizations(@ww0 B2BRequests.SearchManager.SearchOrganization searchOrganization, jf3<? super B2BResponses.SearchManager.SearchOrganizationResponse> jf3Var);

    @sp8("b2b/magic_links/email/discovery/send")
    @DFPPAEnabled
    Object sendDiscoveryMagicLink(@ww0 B2BRequests.MagicLinks.Discovery.SendRequest sendRequest, jf3<? super CommonResponses.BasicResponse> jf3Var);

    @sp8("b2b/magic_links/email/invite")
    Object sendInviteMagicLink(@ww0 B2BRequests.MagicLinks.Invite.InviteRequest inviteRequest, jf3<? super B2BResponses.MagicLinks.InviteResponse> jf3Var);

    @sp8("b2b/otps/sms/send")
    @DFPPAEnabled
    Object sendSMSOTP(@ww0 B2BRequests.OTP.SMS.SendRequest sendRequest, jf3<? super CommonResponses.BasicResponse> jf3Var);

    @sp8("b2b/sso/authenticate")
    @DFPPAEnabled
    Object ssoAuthenticate(@ww0 B2BRequests.SSO.AuthenticateRequest authenticateRequest, jf3<? super B2BResponses.SSO.AuthenticateResponse> jf3Var);

    @jm3("b2b/sso/{connectionId}")
    Object ssoDeleteConnection(@eu8("connectionId") String str, jf3<? super B2BResponses.SSO.B2BSSODeleteConnectionResponse> jf3Var);

    @wb5("b2b/sso/discovery/connections")
    Object ssoDiscoveryConnections(@fi9("email_address") String str, jf3<? super B2BResponses.SSO.B2BSSODiscoveryConnectionResponse> jf3Var);

    @wb5("b2b/sso")
    Object ssoGetConnections(jf3<? super B2BResponses.SSO.B2BSSOGetConnectionsResponse> jf3Var);

    @sp8("b2b/sso/oidc")
    Object ssoOidcCreate(@ww0 B2BRequests.SSO.OIDCCreateRequest oIDCCreateRequest, jf3<? super B2BResponses.SSO.B2BSSOOIDCCreateConnectionResponse> jf3Var);

    @vp8("b2b/sso/oidc/{connectionId}")
    Object ssoOidcUpdate(@eu8("connectionId") String str, @ww0 B2BRequests.SSO.OIDCUpdateRequest oIDCUpdateRequest, jf3<? super B2BResponses.SSO.B2BSSOOIDCUpdateConnectionResponse> jf3Var);

    @sp8("b2b/sso/saml")
    Object ssoSamlCreate(@ww0 B2BRequests.SSO.SAMLCreateRequest sAMLCreateRequest, jf3<? super B2BResponses.SSO.B2BSSOSAMLCreateConnectionResponse> jf3Var);

    @jm3("b2b/sso/saml/{connectionId}/verification_certificates/{certificateId}")
    Object ssoSamlDeleteVerificationCertificate(@eu8("connectionId") String str, @eu8("certificateId") String str2, jf3<? super B2BResponses.SSO.B2BSSOSAMLDeleteVerificationCertificateResponse> jf3Var);

    @vp8("b2b/sso/saml/{connectionId}")
    Object ssoSamlUpdate(@eu8("connectionId") String str, @ww0 B2BRequests.SSO.SAMLUpdateRequest sAMLUpdateRequest, jf3<? super B2BResponses.SSO.B2BSSOSAMLUpdateConnectionResponse> jf3Var);

    @vp8("b2b/sso/saml/{connectionId}/url")
    Object ssoSamlUpdateByUrl(@eu8("connectionId") String str, @ww0 B2BRequests.SSO.B2BSSOSAMLUpdateConnectionByURLRequest b2BSSOSAMLUpdateConnectionByURLRequest, jf3<? super B2BResponses.SSO.B2BSSOSAMLUpdateConnectionByURLResponse> jf3Var);

    @vp8("b2b/organizations/members/update")
    Object updateMember(@ww0 B2BRequests.Member.UpdateRequest updateRequest, jf3<? super B2BResponses.Organizations.UpdateMemberResponse> jf3Var);

    @vp8("b2b/organizations/me")
    Object updateOrganization(@ww0 B2BRequests.Organization.UpdateRequest updateRequest, jf3<? super B2BResponses.Organizations.UpdateOrganizationResponse> jf3Var);

    @vp8("b2b/organizations/members/{memberId}")
    Object updateOrganizationMember(@eu8("memberId") String str, @ww0 B2BRequests.Organization.UpdateMemberRequest updateMemberRequest, jf3<? super B2BResponses.Organizations.UpdateOrganizationMemberResponse> jf3Var);
}
