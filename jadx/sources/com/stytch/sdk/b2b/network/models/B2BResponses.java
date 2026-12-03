package com.stytch.sdk.b2b.network.models;

import com.stytch.sdk.common.network.StytchDataResponse;
import com.stytch.sdk.common.network.models.BasicData;
import com.stytch.sdk.common.network.models.OTPSendResponseData;
import defpackage.in6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BResponses {
    public static final int $stable = 0;
    public static final B2BResponses INSTANCE = new B2BResponses();

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Discovery {
        public static final int $stable = 0;
        public static final Discovery INSTANCE = new Discovery();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class CreateOrganizationResponse extends StytchDataResponse<OrganizationCreateResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CreateOrganizationResponse(OrganizationCreateResponseData organizationCreateResponseData) {
                super(organizationCreateResponseData);
                organizationCreateResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class DiscoverOrganizationsResponse extends StytchDataResponse<DiscoveredOrganizationsResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DiscoverOrganizationsResponse(DiscoveredOrganizationsResponseData discoveredOrganizationsResponseData) {
                super(discoveredOrganizationsResponseData);
                discoveredOrganizationsResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class SessionExchangeResponse extends StytchDataResponse<IntermediateSessionExchangeResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SessionExchangeResponse(IntermediateSessionExchangeResponseData intermediateSessionExchangeResponseData) {
                super(intermediateSessionExchangeResponseData);
                intermediateSessionExchangeResponseData.getClass();
            }
        }

        private Discovery() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class MagicLinks {
        public static final int $stable = 0;
        public static final MagicLinks INSTANCE = new MagicLinks();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class AuthenticateResponse extends StytchDataResponse<B2BEMLAuthenticateData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AuthenticateResponse(B2BEMLAuthenticateData b2BEMLAuthenticateData) {
                super(b2BEMLAuthenticateData);
                b2BEMLAuthenticateData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class DiscoveryAuthenticateResponse extends StytchDataResponse<DiscoveryAuthenticateResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DiscoveryAuthenticateResponse(DiscoveryAuthenticateResponseData discoveryAuthenticateResponseData) {
                super(discoveryAuthenticateResponseData);
                discoveryAuthenticateResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class InviteResponse extends StytchDataResponse<MemberResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public InviteResponse(MemberResponseData memberResponseData) {
                super(memberResponseData);
                memberResponseData.getClass();
            }
        }

        private MagicLinks() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class OAuth {
        public static final int $stable = 0;
        public static final OAuth INSTANCE = new OAuth();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class AuthenticateResponse extends StytchDataResponse<OAuthAuthenticateResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AuthenticateResponse(OAuthAuthenticateResponseData oAuthAuthenticateResponseData) {
                super(oAuthAuthenticateResponseData);
                oAuthAuthenticateResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class DiscoveryAuthenticateResponse extends StytchDataResponse<DiscoveryAuthenticateResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DiscoveryAuthenticateResponse(DiscoveryAuthenticateResponseData discoveryAuthenticateResponseData) {
                super(discoveryAuthenticateResponseData);
                discoveryAuthenticateResponseData.getClass();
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
        public static final class Email {
            public static final int $stable = 0;
            public static final Email INSTANCE = new Email();

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @in6(generateAdapter = true)
            public static final class AuthenticateResponse extends StytchDataResponse<B2BOTPsEmailAuthenticateResponseData> {
                public static final int $stable = 0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AuthenticateResponse(B2BOTPsEmailAuthenticateResponseData b2BOTPsEmailAuthenticateResponseData) {
                    super(b2BOTPsEmailAuthenticateResponseData);
                    b2BOTPsEmailAuthenticateResponseData.getClass();
                }
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            public static final class Discovery {
                public static final int $stable = 0;
                public static final Discovery INSTANCE = new Discovery();

                /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
                @in6(generateAdapter = true)
                public static final class AuthenticateResponse extends StytchDataResponse<B2BDiscoveryOTPEmailAuthenticateResponseData> {
                    public static final int $stable = 0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AuthenticateResponse(B2BDiscoveryOTPEmailAuthenticateResponseData b2BDiscoveryOTPEmailAuthenticateResponseData) {
                        super(b2BDiscoveryOTPEmailAuthenticateResponseData);
                        b2BDiscoveryOTPEmailAuthenticateResponseData.getClass();
                    }
                }

                /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
                @in6(generateAdapter = true)
                public static final class SendResponse extends StytchDataResponse<B2BDiscoveryOTPEmailSendResponseData> {
                    public static final int $stable = 0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public SendResponse(B2BDiscoveryOTPEmailSendResponseData b2BDiscoveryOTPEmailSendResponseData) {
                        super(b2BDiscoveryOTPEmailSendResponseData);
                        b2BDiscoveryOTPEmailSendResponseData.getClass();
                    }
                }

                private Discovery() {
                }
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @in6(generateAdapter = true)
            public static final class LoginOrSignupResponse extends StytchDataResponse<B2BOTPsEmailLoginOrSignupResponseData> {
                public static final int $stable = 0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public LoginOrSignupResponse(B2BOTPsEmailLoginOrSignupResponseData b2BOTPsEmailLoginOrSignupResponseData) {
                    super(b2BOTPsEmailLoginOrSignupResponseData);
                    b2BOTPsEmailLoginOrSignupResponseData.getClass();
                }
            }

            private Email() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class SMS {
            public static final int $stable = 0;
            public static final SMS INSTANCE = new SMS();

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @in6(generateAdapter = true)
            public static final class AuthenticateResponse extends StytchDataResponse<SMSAuthenticateResponseData> {
                public static final int $stable = 0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AuthenticateResponse(SMSAuthenticateResponseData sMSAuthenticateResponseData) {
                    super(sMSAuthenticateResponseData);
                    sMSAuthenticateResponseData.getClass();
                }
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @in6(generateAdapter = true)
            public static final class SendResponse extends StytchDataResponse<OTPSendResponseData> {
                public static final int $stable = 0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public SendResponse(OTPSendResponseData oTPSendResponseData) {
                    super(oTPSendResponseData);
                    oTPSendResponseData.getClass();
                }
            }

            private SMS() {
            }
        }

        private OTP() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Organizations {
        public static final int $stable = 0;
        public static final Organizations INSTANCE = new Organizations();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class CreateMemberResponse extends StytchDataResponse<MemberResponseCommonData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CreateMemberResponse(MemberResponseCommonData memberResponseCommonData) {
                super(memberResponseCommonData);
                memberResponseCommonData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class DeleteMemberAuthenticationFactorResponse extends StytchDataResponse<MemberDeleteAuthenticationFactorData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DeleteMemberAuthenticationFactorResponse(MemberDeleteAuthenticationFactorData memberDeleteAuthenticationFactorData) {
                super(memberDeleteAuthenticationFactorData);
                memberDeleteAuthenticationFactorData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class DeleteMemberResponse extends StytchDataResponse<OrganizationMemberDeleteResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DeleteMemberResponse(OrganizationMemberDeleteResponseData organizationMemberDeleteResponseData) {
                super(organizationMemberDeleteResponseData);
                organizationMemberDeleteResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class DeleteOrganizationMemberAuthenticationFactorResponse extends StytchDataResponse<MemberResponseCommonData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DeleteOrganizationMemberAuthenticationFactorResponse(MemberResponseCommonData memberResponseCommonData) {
                super(memberResponseCommonData);
                memberResponseCommonData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class DeleteOrganizationResponse extends StytchDataResponse<OrganizationDeleteResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DeleteOrganizationResponse(OrganizationDeleteResponseData organizationDeleteResponseData) {
                super(organizationDeleteResponseData);
                organizationDeleteResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class GetMemberResponse extends StytchDataResponse<MemberResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GetMemberResponse(MemberResponseData memberResponseData) {
                super(memberResponseData);
                memberResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class GetOrganizationResponse extends StytchDataResponse<OrganizationResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GetOrganizationResponse(OrganizationResponseData organizationResponseData) {
                super(organizationResponseData);
                organizationResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class MemberSearchResponse extends StytchDataResponse<MemberSearchResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MemberSearchResponse(MemberSearchResponseData memberSearchResponseData) {
                super(memberSearchResponseData);
                memberSearchResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class ReactivateMemberResponse extends StytchDataResponse<MemberResponseCommonData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ReactivateMemberResponse(MemberResponseCommonData memberResponseCommonData) {
                super(memberResponseCommonData);
                memberResponseCommonData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class UpdateMemberResponse extends StytchDataResponse<UpdateMemberResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UpdateMemberResponse(UpdateMemberResponseData updateMemberResponseData) {
                super(updateMemberResponseData);
                updateMemberResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class UpdateOrganizationMemberResponse extends StytchDataResponse<MemberResponseCommonData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UpdateOrganizationMemberResponse(MemberResponseCommonData memberResponseCommonData) {
                super(memberResponseCommonData);
                memberResponseCommonData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class UpdateOrganizationResponse extends StytchDataResponse<OrganizationUpdateResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UpdateOrganizationResponse(OrganizationUpdateResponseData organizationUpdateResponseData) {
                super(organizationUpdateResponseData);
                organizationUpdateResponseData.getClass();
            }
        }

        private Organizations() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Passwords {
        public static final int $stable = 0;
        public static final Passwords INSTANCE = new Passwords();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class AuthenticateResponse extends StytchDataResponse<PasswordsAuthenticateResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AuthenticateResponse(PasswordsAuthenticateResponseData passwordsAuthenticateResponseData) {
                super(passwordsAuthenticateResponseData);
                passwordsAuthenticateResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Discovery {
            public static final int $stable = 0;
            public static final Discovery INSTANCE = new Discovery();

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @in6(generateAdapter = true)
            public static final class AuthenticateResponse extends StytchDataResponse<B2BPasswordDiscoveryAuthenticateResponseData> {
                public static final int $stable = 0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AuthenticateResponse(B2BPasswordDiscoveryAuthenticateResponseData b2BPasswordDiscoveryAuthenticateResponseData) {
                    super(b2BPasswordDiscoveryAuthenticateResponseData);
                    b2BPasswordDiscoveryAuthenticateResponseData.getClass();
                }
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @in6(generateAdapter = true)
            public static final class ResetByEmailResponse extends StytchDataResponse<B2BPasswordDiscoveryResetByEmailResponseData> {
                public static final int $stable = 0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public ResetByEmailResponse(B2BPasswordDiscoveryResetByEmailResponseData b2BPasswordDiscoveryResetByEmailResponseData) {
                    super(b2BPasswordDiscoveryResetByEmailResponseData);
                    b2BPasswordDiscoveryResetByEmailResponseData.getClass();
                }
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @in6(generateAdapter = true)
            public static final class ResetByEmailStartResponse extends StytchDataResponse<BasicData> {
                public static final int $stable = 0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public ResetByEmailStartResponse(BasicData basicData) {
                    super(basicData);
                    basicData.getClass();
                }
            }

            private Discovery() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class ResetByEmailResponse extends StytchDataResponse<EmailResetResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ResetByEmailResponse(EmailResetResponseData emailResetResponseData) {
                super(emailResetResponseData);
                emailResetResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class ResetByEmailStartResponse extends StytchDataResponse<BasicData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ResetByEmailStartResponse(BasicData basicData) {
                super(basicData);
                basicData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class ResetByExistingPasswordResponse extends StytchDataResponse<PasswordResetByExistingPasswordResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ResetByExistingPasswordResponse(PasswordResetByExistingPasswordResponseData passwordResetByExistingPasswordResponseData) {
                super(passwordResetByExistingPasswordResponseData);
                passwordResetByExistingPasswordResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class ResetBySessionResponse extends StytchDataResponse<SessionResetResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ResetBySessionResponse(SessionResetResponseData sessionResetResponseData) {
                super(sessionResetResponseData);
                sessionResetResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class StrengthCheckResponse extends StytchDataResponse<StrengthCheckResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public StrengthCheckResponse(StrengthCheckResponseData strengthCheckResponseData) {
                super(strengthCheckResponseData);
                strengthCheckResponseData.getClass();
            }
        }

        private Passwords() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class RecoveryCodes {
        public static final int $stable = 0;
        public static final RecoveryCodes INSTANCE = new RecoveryCodes();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class GetResponse extends StytchDataResponse<RecoveryCodeGetResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GetResponse(RecoveryCodeGetResponseData recoveryCodeGetResponseData) {
                super(recoveryCodeGetResponseData);
                recoveryCodeGetResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class RecoverResponse extends StytchDataResponse<RecoveryCodeRecoverResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RecoverResponse(RecoveryCodeRecoverResponseData recoveryCodeRecoverResponseData) {
                super(recoveryCodeRecoverResponseData);
                recoveryCodeRecoverResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class RotateResponse extends StytchDataResponse<RecoveryCodeRotateResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RotateResponse(RecoveryCodeRotateResponseData recoveryCodeRotateResponseData) {
                super(recoveryCodeRotateResponseData);
                recoveryCodeRotateResponseData.getClass();
            }
        }

        private RecoveryCodes() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class SCIM {
        public static final int $stable = 0;
        public static final SCIM INSTANCE = new SCIM();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class B2BSCIMCreateConnectionResponse extends StytchDataResponse<B2BSCIMCreateConnectionResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B2BSCIMCreateConnectionResponse(B2BSCIMCreateConnectionResponseData b2BSCIMCreateConnectionResponseData) {
                super(b2BSCIMCreateConnectionResponseData);
                b2BSCIMCreateConnectionResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class B2BSCIMDeleteConnectionResponse extends StytchDataResponse<B2BSCIMDeleteConnectionResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B2BSCIMDeleteConnectionResponse(B2BSCIMDeleteConnectionResponseData b2BSCIMDeleteConnectionResponseData) {
                super(b2BSCIMDeleteConnectionResponseData);
                b2BSCIMDeleteConnectionResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class B2BSCIMGetConnectionGroupsResponse extends StytchDataResponse<B2BSCIMGetConnectionGroupsResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B2BSCIMGetConnectionGroupsResponse(B2BSCIMGetConnectionGroupsResponseData b2BSCIMGetConnectionGroupsResponseData) {
                super(b2BSCIMGetConnectionGroupsResponseData);
                b2BSCIMGetConnectionGroupsResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class B2BSCIMGetConnectionResponse extends StytchDataResponse<B2BSCIMGetConnectionResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B2BSCIMGetConnectionResponse(B2BSCIMGetConnectionResponseData b2BSCIMGetConnectionResponseData) {
                super(b2BSCIMGetConnectionResponseData);
                b2BSCIMGetConnectionResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class B2BSCIMRotateCancelResponse extends StytchDataResponse<B2BSCIMRotateCancelResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B2BSCIMRotateCancelResponse(B2BSCIMRotateCancelResponseData b2BSCIMRotateCancelResponseData) {
                super(b2BSCIMRotateCancelResponseData);
                b2BSCIMRotateCancelResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class B2BSCIMRotateCompleteResponse extends StytchDataResponse<B2BSCIMRotateCompleteResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B2BSCIMRotateCompleteResponse(B2BSCIMRotateCompleteResponseData b2BSCIMRotateCompleteResponseData) {
                super(b2BSCIMRotateCompleteResponseData);
                b2BSCIMRotateCompleteResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class B2BSCIMRotateStartResponse extends StytchDataResponse<B2BSCIMRotateStartResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B2BSCIMRotateStartResponse(B2BSCIMRotateStartResponseData b2BSCIMRotateStartResponseData) {
                super(b2BSCIMRotateStartResponseData);
                b2BSCIMRotateStartResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class B2BSCIMUpdateConnectionResponse extends StytchDataResponse<B2BSCIMUpdateConnectionResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B2BSCIMUpdateConnectionResponse(B2BSCIMUpdateConnectionResponseData b2BSCIMUpdateConnectionResponseData) {
                super(b2BSCIMUpdateConnectionResponseData);
                b2BSCIMUpdateConnectionResponseData.getClass();
            }
        }

        private SCIM() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class SSO {
        public static final int $stable = 0;
        public static final SSO INSTANCE = new SSO();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class AuthenticateResponse extends StytchDataResponse<SSOAuthenticateResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AuthenticateResponse(SSOAuthenticateResponseData sSOAuthenticateResponseData) {
                super(sSOAuthenticateResponseData);
                sSOAuthenticateResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class B2BSSODeleteConnectionResponse extends StytchDataResponse<B2BSSODeleteConnectionResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B2BSSODeleteConnectionResponse(B2BSSODeleteConnectionResponseData b2BSSODeleteConnectionResponseData) {
                super(b2BSSODeleteConnectionResponseData);
                b2BSSODeleteConnectionResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class B2BSSODiscoveryConnectionResponse extends StytchDataResponse<B2BSSODiscoveryConnectionResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B2BSSODiscoveryConnectionResponse(B2BSSODiscoveryConnectionResponseData b2BSSODiscoveryConnectionResponseData) {
                super(b2BSSODiscoveryConnectionResponseData);
                b2BSSODiscoveryConnectionResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class B2BSSOGetConnectionsResponse extends StytchDataResponse<B2BSSOGetConnectionsResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B2BSSOGetConnectionsResponse(B2BSSOGetConnectionsResponseData b2BSSOGetConnectionsResponseData) {
                super(b2BSSOGetConnectionsResponseData);
                b2BSSOGetConnectionsResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class B2BSSOOIDCCreateConnectionResponse extends StytchDataResponse<B2BSSOOIDCCreateConnectionResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B2BSSOOIDCCreateConnectionResponse(B2BSSOOIDCCreateConnectionResponseData b2BSSOOIDCCreateConnectionResponseData) {
                super(b2BSSOOIDCCreateConnectionResponseData);
                b2BSSOOIDCCreateConnectionResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class B2BSSOOIDCUpdateConnectionResponse extends StytchDataResponse<B2BSSOOIDCUpdateConnectionResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B2BSSOOIDCUpdateConnectionResponse(B2BSSOOIDCUpdateConnectionResponseData b2BSSOOIDCUpdateConnectionResponseData) {
                super(b2BSSOOIDCUpdateConnectionResponseData);
                b2BSSOOIDCUpdateConnectionResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class B2BSSOSAMLCreateConnectionResponse extends StytchDataResponse<B2BSSOSAMLCreateConnectionResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B2BSSOSAMLCreateConnectionResponse(B2BSSOSAMLCreateConnectionResponseData b2BSSOSAMLCreateConnectionResponseData) {
                super(b2BSSOSAMLCreateConnectionResponseData);
                b2BSSOSAMLCreateConnectionResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class B2BSSOSAMLDeleteVerificationCertificateResponse extends StytchDataResponse<B2BSSOSAMLDeleteVerificationCertificateResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B2BSSOSAMLDeleteVerificationCertificateResponse(B2BSSOSAMLDeleteVerificationCertificateResponseData b2BSSOSAMLDeleteVerificationCertificateResponseData) {
                super(b2BSSOSAMLDeleteVerificationCertificateResponseData);
                b2BSSOSAMLDeleteVerificationCertificateResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class B2BSSOSAMLUpdateConnectionByURLResponse extends StytchDataResponse<B2BSSOSAMLUpdateConnectionByURLResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B2BSSOSAMLUpdateConnectionByURLResponse(B2BSSOSAMLUpdateConnectionByURLResponseData b2BSSOSAMLUpdateConnectionByURLResponseData) {
                super(b2BSSOSAMLUpdateConnectionByURLResponseData);
                b2BSSOSAMLUpdateConnectionByURLResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class B2BSSOSAMLUpdateConnectionResponse extends StytchDataResponse<B2BSSOSAMLUpdateConnectionResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B2BSSOSAMLUpdateConnectionResponse(B2BSSOSAMLUpdateConnectionResponseData b2BSSOSAMLUpdateConnectionResponseData) {
                super(b2BSSOSAMLUpdateConnectionResponseData);
                b2BSSOSAMLUpdateConnectionResponseData.getClass();
            }
        }

        private SSO() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class SearchManager {
        public static final int $stable = 0;
        public static final SearchManager INSTANCE = new SearchManager();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class SearchMemberResponse extends StytchDataResponse<B2BSearchMemberResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SearchMemberResponse(B2BSearchMemberResponseData b2BSearchMemberResponseData) {
                super(b2BSearchMemberResponseData);
                b2BSearchMemberResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class SearchOrganizationResponse extends StytchDataResponse<B2BSearchOrganizationResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SearchOrganizationResponse(B2BSearchOrganizationResponseData b2BSearchOrganizationResponseData) {
                super(b2BSearchOrganizationResponseData);
                b2BSearchOrganizationResponseData.getClass();
            }
        }

        private SearchManager() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Sessions {
        public static final int $stable = 0;
        public static final Sessions INSTANCE = new Sessions();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class AttestResponse extends StytchDataResponse<B2BSessionAttestResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AttestResponse(B2BSessionAttestResponseData b2BSessionAttestResponseData) {
                super(b2BSessionAttestResponseData);
                b2BSessionAttestResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class AuthenticateResponse extends StytchDataResponse<SessionsAuthenticateResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AuthenticateResponse(SessionsAuthenticateResponseData sessionsAuthenticateResponseData) {
                super(sessionsAuthenticateResponseData);
                sessionsAuthenticateResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class ExchangeResponse extends StytchDataResponse<SessionExchangeResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ExchangeResponse(SessionExchangeResponseData sessionExchangeResponseData) {
                super(sessionExchangeResponseData);
                sessionExchangeResponseData.getClass();
            }
        }

        private Sessions() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class TOTP {
        public static final int $stable = 0;
        public static final TOTP INSTANCE = new TOTP();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class AuthenticateResponse extends StytchDataResponse<TOTPAuthenticateResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AuthenticateResponse(TOTPAuthenticateResponseData tOTPAuthenticateResponseData) {
                super(tOTPAuthenticateResponseData);
                tOTPAuthenticateResponseData.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class CreateResponse extends StytchDataResponse<TOTPCreateResponseData> {
            public static final int $stable = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CreateResponse(TOTPCreateResponseData tOTPCreateResponseData) {
                super(tOTPCreateResponseData);
                tOTPCreateResponseData.getClass();
            }
        }

        private TOTP() {
        }
    }

    private B2BResponses() {
    }
}
