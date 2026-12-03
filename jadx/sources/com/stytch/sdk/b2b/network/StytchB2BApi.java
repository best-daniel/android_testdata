package com.stytch.sdk.b2b.network;

import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.network.models.AllowedAuthMethods;
import com.stytch.sdk.b2b.network.models.AuthMethods;
import com.stytch.sdk.b2b.network.models.B2BDiscoveryOTPEmailAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.B2BDiscoveryOTPEmailSendResponseData;
import com.stytch.sdk.b2b.network.models.B2BEMLAuthenticateData;
import com.stytch.sdk.b2b.network.models.B2BOTPsEmailAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.B2BOTPsEmailLoginOrSignupResponseData;
import com.stytch.sdk.b2b.network.models.B2BPasswordDiscoveryAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.B2BPasswordDiscoveryResetByEmailResponseData;
import com.stytch.sdk.b2b.network.models.B2BRequests;
import com.stytch.sdk.b2b.network.models.B2BSCIMCreateConnectionResponseData;
import com.stytch.sdk.b2b.network.models.B2BSCIMDeleteConnectionResponseData;
import com.stytch.sdk.b2b.network.models.B2BSCIMGetConnectionGroupsResponseData;
import com.stytch.sdk.b2b.network.models.B2BSCIMGetConnectionResponseData;
import com.stytch.sdk.b2b.network.models.B2BSCIMRotateCancelResponseData;
import com.stytch.sdk.b2b.network.models.B2BSCIMRotateCompleteResponseData;
import com.stytch.sdk.b2b.network.models.B2BSCIMRotateStartResponseData;
import com.stytch.sdk.b2b.network.models.B2BSCIMUpdateConnectionResponseData;
import com.stytch.sdk.b2b.network.models.B2BSSODeleteConnectionResponseData;
import com.stytch.sdk.b2b.network.models.B2BSSODiscoveryConnectionResponseData;
import com.stytch.sdk.b2b.network.models.B2BSSOGetConnectionsResponseData;
import com.stytch.sdk.b2b.network.models.B2BSSOOIDCCreateConnectionResponseData;
import com.stytch.sdk.b2b.network.models.B2BSSOOIDCUpdateConnectionResponseData;
import com.stytch.sdk.b2b.network.models.B2BSSOSAMLCreateConnectionResponseData;
import com.stytch.sdk.b2b.network.models.B2BSSOSAMLDeleteVerificationCertificateResponseData;
import com.stytch.sdk.b2b.network.models.B2BSSOSAMLUpdateConnectionByURLResponseData;
import com.stytch.sdk.b2b.network.models.B2BSSOSAMLUpdateConnectionResponseData;
import com.stytch.sdk.b2b.network.models.B2BSearchMemberResponseData;
import com.stytch.sdk.b2b.network.models.B2BSearchOrganizationResponseData;
import com.stytch.sdk.b2b.network.models.B2BSessionAttestResponseData;
import com.stytch.sdk.b2b.network.models.ConnectionRoleAssignment;
import com.stytch.sdk.b2b.network.models.DiscoveredOrganizationsResponseData;
import com.stytch.sdk.b2b.network.models.DiscoveryAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.EmailInvites;
import com.stytch.sdk.b2b.network.models.EmailJitProvisioning;
import com.stytch.sdk.b2b.network.models.EmailResetResponseData;
import com.stytch.sdk.b2b.network.models.GroupRoleAssignment;
import com.stytch.sdk.b2b.network.models.IntermediateSessionExchangeResponseData;
import com.stytch.sdk.b2b.network.models.MemberDeleteAuthenticationFactorData;
import com.stytch.sdk.b2b.network.models.MemberResponseCommonData;
import com.stytch.sdk.b2b.network.models.MemberResponseData;
import com.stytch.sdk.b2b.network.models.MemberSearchResponseData;
import com.stytch.sdk.b2b.network.models.MfaMethod;
import com.stytch.sdk.b2b.network.models.MfaMethods;
import com.stytch.sdk.b2b.network.models.MfaPolicy;
import com.stytch.sdk.b2b.network.models.OAuthAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.OrganizationCreateResponseData;
import com.stytch.sdk.b2b.network.models.OrganizationDeleteResponseData;
import com.stytch.sdk.b2b.network.models.OrganizationMemberDeleteResponseData;
import com.stytch.sdk.b2b.network.models.OrganizationResponseData;
import com.stytch.sdk.b2b.network.models.OrganizationUpdateResponseData;
import com.stytch.sdk.b2b.network.models.PasswordResetByExistingPasswordResponseData;
import com.stytch.sdk.b2b.network.models.PasswordsAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.RecoveryCodeGetResponseData;
import com.stytch.sdk.b2b.network.models.RecoveryCodeRecoverResponseData;
import com.stytch.sdk.b2b.network.models.RecoveryCodeRotateResponseData;
import com.stytch.sdk.b2b.network.models.SCIMGroupImplicitRoleAssignment;
import com.stytch.sdk.b2b.network.models.SMSAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.SSOAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.SessionExchangeResponseData;
import com.stytch.sdk.b2b.network.models.SessionResetResponseData;
import com.stytch.sdk.b2b.network.models.SessionsAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.SetMFAEnrollment;
import com.stytch.sdk.b2b.network.models.SsoJitProvisioning;
import com.stytch.sdk.b2b.network.models.StrengthCheckResponseData;
import com.stytch.sdk.b2b.network.models.TOTPAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.TOTPCreateResponseData;
import com.stytch.sdk.b2b.network.models.UpdateMemberResponseData;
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
import com.stytch.sdk.common.network.models.BootstrapData;
import com.stytch.sdk.common.network.models.CommonResponses;
import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.common.network.models.NoResponseData;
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
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchB2BApi implements CommonApi {
    public static StytchB2BApiService apiService;
    private static ApiService apiServiceClass;
    public static DeviceInfo deviceInfo;
    private static StytchDFPInterceptor dfpInterceptor;
    private static EndpointOptions endpointOptions;
    public static String publicToken;
    public static final StytchB2BApi INSTANCE = new StytchB2BApi();
    private static final ex6 sdkUrl$delegate = new xub(new osa(29));
    public static final int $stable = 8;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Discovery {
        public static final int $stable = 0;
        public static final Discovery INSTANCE = new Discovery();

        private Discovery() {
        }

        public static /* synthetic */ Object createOrganization$default(Discovery discovery, String str, int i, String str2, String str3, String str4, SsoJitProvisioning ssoJitProvisioning, List list, EmailJitProvisioning emailJitProvisioning, EmailInvites emailInvites, AuthMethods authMethods, List list2, jf3 jf3Var, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = null;
            }
            return discovery.createOrganization(str, i, str2, str3, str4, ssoJitProvisioning, list, emailJitProvisioning, emailInvites, authMethods, list2, jf3Var);
        }

        public static /* synthetic */ Object exchangeSession$default(Discovery discovery, String str, String str2, int i, jf3 jf3Var, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = null;
            }
            return discovery.exchangeSession(str, str2, i, jf3Var);
        }

        public final Object createOrganization(String str, int i, String str2, String str3, String str4, SsoJitProvisioning ssoJitProvisioning, List<String> list, EmailJitProvisioning emailJitProvisioning, EmailInvites emailInvites, AuthMethods authMethods, List<? extends AllowedAuthMethods> list2, jf3<? super StytchResult<OrganizationCreateResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Discovery$createOrganization$2(str, i, str2, str3, str4, ssoJitProvisioning, list, emailJitProvisioning, emailInvites, authMethods, list2, null), jf3Var);
        }

        public final Object discoverOrganizations(String str, jf3<? super StytchResult<DiscoveredOrganizationsResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Discovery$discoverOrganizations$2(str, null), jf3Var);
        }

        public final Object exchangeSession(String str, String str2, int i, jf3<? super StytchResult<IntermediateSessionExchangeResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Discovery$exchangeSession$2(str, str2, i, null), jf3Var);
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
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Events$logEvent$2(infoHeaderModel, str, str2, str3, date, str4, str5, map, exc, null), jf3Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class MagicLinks {
        public static final int $stable = 0;
        public static final MagicLinks INSTANCE = new MagicLinks();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Discovery {
            public static final int $stable = 0;
            public static final Discovery INSTANCE = new Discovery();

            private Discovery() {
            }

            public static /* synthetic */ Object send$default(Discovery discovery, String str, String str2, String str3, String str4, Locale locale, jf3 jf3Var, int i, Object obj) {
                if ((i & 16) != 0) {
                    locale = null;
                }
                return discovery.send(str, str2, str3, str4, locale, jf3Var);
            }

            public final Object authenticate(String str, String str2, jf3<? super StytchResult<DiscoveryAuthenticateResponseData>> jf3Var) {
                return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$MagicLinks$Discovery$authenticate$2(str, str2, null), jf3Var);
            }

            public final Object send(String str, String str2, String str3, String str4, Locale locale, jf3<? super StytchResult<BasicData>> jf3Var) {
                return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$MagicLinks$Discovery$send$2(str, str2, str3, str4, locale, null), jf3Var);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Email {
            public static final int $stable = 0;
            public static final Email INSTANCE = new Email();

            private Email() {
            }

            public static /* synthetic */ Object authenticate$default(Email email, String str, int i, String str2, String str3, jf3 jf3Var, int i2, Object obj) {
                if ((i2 & 2) != 0) {
                    i = StytchB2BClient.INSTANCE.getConfigurationManager$sdk_release().getOptions$sdk_release().getDefaultSessionDuration();
                }
                return email.authenticate(str, i, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, jf3Var);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Object invite$default(Email email, String str, String str2, String str3, String str4, Map map, Locale locale, List list, jf3 jf3Var, int i, Object obj) {
                if ((i & 2) != 0) {
                    str2 = null;
                }
                if ((i & 4) != 0) {
                    str3 = null;
                }
                if ((i & 8) != 0) {
                    str4 = null;
                }
                if ((i & 16) != 0) {
                    map = null;
                }
                if ((i & 32) != 0) {
                    locale = null;
                }
                if ((i & 64) != 0) {
                    list = null;
                }
                return email.invite(str, str2, str3, str4, map, locale, list, jf3Var);
            }

            public final Object authenticate(String str, int i, String str2, String str3, jf3<? super StytchResult<B2BEMLAuthenticateData>> jf3Var) {
                return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$MagicLinks$Email$authenticate$2(str, str2, i, str3, null), jf3Var);
            }

            public final Object invite(String str, String str2, String str3, String str4, Map<String, ? extends Object> map, Locale locale, List<String> list, jf3<? super StytchResult<MemberResponseData>> jf3Var) {
                return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$MagicLinks$Email$invite$2(str, str2, str3, str4, map, locale, list, null), jf3Var);
            }

            public final Object loginOrSignupByEmail(String str, String str2, String str3, String str4, String str5, String str6, String str7, Locale locale, jf3<? super StytchResult<BasicData>> jf3Var) {
                return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$MagicLinks$Email$loginOrSignupByEmail$2(str, str2, str3, str4, str5, str6, str7, locale, null), jf3Var);
            }
        }

        private MagicLinks() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Member {
        public static final int $stable = 0;
        public static final Member INSTANCE = new Member();

        private Member() {
        }

        public final Object deleteMFAPhoneNumber(jf3<? super StytchResult<MemberDeleteAuthenticationFactorData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Member$deleteMFAPhoneNumber$2(null), jf3Var);
        }

        public final Object deleteMFATOTP(jf3<? super StytchResult<MemberDeleteAuthenticationFactorData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Member$deleteMFATOTP$2(null), jf3Var);
        }

        public final Object deletePassword(String str, jf3<? super StytchResult<MemberDeleteAuthenticationFactorData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Member$deletePassword$2(str, null), jf3Var);
        }

        public final Object getMember(jf3<? super StytchResult<MemberResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Member$getMember$2(null), jf3Var);
        }

        public final Object updateMember(String str, Map<String, ? extends Object> map, Boolean bool, String str2, MfaMethod mfaMethod, jf3<? super StytchResult<UpdateMemberResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Member$updateMember$2(str, map, bool, str2, mfaMethod, null), jf3Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class OAuth {
        public static final int $stable = 0;
        public static final OAuth INSTANCE = new OAuth();

        private OAuth() {
        }

        public static /* synthetic */ Object authenticate$default(OAuth oAuth, String str, Locale locale, int i, String str2, String str3, jf3 jf3Var, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                locale = null;
            }
            if ((i2 & 16) != 0) {
                str3 = null;
            }
            return oAuth.authenticate(str, locale, i, str2, str3, jf3Var);
        }

        public final Object authenticate(String str, Locale locale, int i, String str2, String str3, jf3<? super StytchResult<OAuthAuthenticateResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$OAuth$authenticate$2(str, locale, i, str2, str3, null), jf3Var);
        }

        public final Object discoveryAuthenticate(String str, String str2, jf3<? super StytchResult<DiscoveryAuthenticateResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$OAuth$discoveryAuthenticate$2(str, str2, null), jf3Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class OTP {
        public static final int $stable = 0;
        public static final OTP INSTANCE = new OTP();

        private OTP() {
        }

        public static /* synthetic */ Object authenticateSMSOTP$default(OTP otp, String str, String str2, String str3, SetMFAEnrollment setMFAEnrollment, int i, String str4, jf3 jf3Var, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                setMFAEnrollment = null;
            }
            if ((i2 & 32) != 0) {
                str4 = null;
            }
            return otp.authenticateSMSOTP(str, str2, str3, setMFAEnrollment, i, str4, jf3Var);
        }

        public static /* synthetic */ Object sendSMSOTP$default(OTP otp, String str, String str2, String str3, Locale locale, String str4, boolean z, jf3 jf3Var, int i, Object obj) {
            if ((i & 4) != 0) {
                str3 = null;
            }
            if ((i & 8) != 0) {
                locale = null;
            }
            if ((i & 16) != 0) {
                str4 = null;
            }
            if ((i & 32) != 0) {
                z = false;
            }
            return otp.sendSMSOTP(str, str2, str3, locale, str4, z, jf3Var);
        }

        public final Object authenticateSMSOTP(String str, String str2, String str3, SetMFAEnrollment setMFAEnrollment, int i, String str4, jf3<? super StytchResult<SMSAuthenticateResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$OTP$authenticateSMSOTP$2(str, str2, str3, setMFAEnrollment, i, str4, null), jf3Var);
        }

        public final Object otpEmailAuthenticate(String str, String str2, String str3, Locale locale, int i, jf3<? super StytchResult<B2BOTPsEmailAuthenticateResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$OTP$otpEmailAuthenticate$2(str, str2, str3, locale, i, null), jf3Var);
        }

        public final Object otpEmailDiscoveryAuthenticate(String str, String str2, jf3<? super StytchResult<B2BDiscoveryOTPEmailAuthenticateResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$OTP$otpEmailDiscoveryAuthenticate$2(str, str2, null), jf3Var);
        }

        public final Object otpEmailDiscoverySend(String str, String str2, Locale locale, jf3<? super StytchResult<B2BDiscoveryOTPEmailSendResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$OTP$otpEmailDiscoverySend$2(str, str2, locale, null), jf3Var);
        }

        public final Object otpEmailLoginOrSignup(String str, String str2, String str3, String str4, Locale locale, jf3<? super StytchResult<B2BOTPsEmailLoginOrSignupResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$OTP$otpEmailLoginOrSignup$2(str, str2, str3, str4, locale, null), jf3Var);
        }

        public final Object sendSMSOTP(String str, String str2, String str3, Locale locale, String str4, boolean z, jf3<? super StytchResult<BasicData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$OTP$sendSMSOTP$2(str, str2, str3, locale, str4, z, null), jf3Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Organization {
        public static final int $stable = 0;
        public static final Organization INSTANCE = new Organization();

        private Organization() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object createOrganizationMember$default(Organization organization, String str, String str2, Boolean bool, Boolean bool2, String str3, Map map, Boolean bool3, List list, jf3 jf3Var, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = null;
            }
            if ((i & 4) != 0) {
                bool = null;
            }
            if ((i & 8) != 0) {
                bool2 = null;
            }
            if ((i & 16) != 0) {
                str3 = null;
            }
            if ((i & 32) != 0) {
                map = null;
            }
            if ((i & 64) != 0) {
                bool3 = null;
            }
            if ((i & 128) != 0) {
                list = null;
            }
            return organization.createOrganizationMember(str, str2, bool, bool2, str3, map, bool3, list, jf3Var);
        }

        public static /* synthetic */ Object search$default(Organization organization, String str, Integer num, B2BRequests.SearchQuery searchQuery, jf3 jf3Var, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                num = null;
            }
            if ((i & 4) != 0) {
                searchQuery = null;
            }
            return organization.search(str, num, searchQuery, jf3Var);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object updateOrganizationMember$default(Organization organization, String str, String str2, String str3, Boolean bool, Boolean bool2, String str4, Map map, List list, Boolean bool3, MfaMethod mfaMethod, jf3 jf3Var, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = null;
            }
            if ((i & 4) != 0) {
                str3 = null;
            }
            if ((i & 8) != 0) {
                bool = null;
            }
            if ((i & 16) != 0) {
                bool2 = null;
            }
            if ((i & 32) != 0) {
                str4 = null;
            }
            if ((i & 64) != 0) {
                map = null;
            }
            if ((i & 128) != 0) {
                list = null;
            }
            if ((i & 256) != 0) {
                bool3 = null;
            }
            if ((i & 512) != 0) {
                mfaMethod = null;
            }
            return organization.updateOrganizationMember(str, str2, str3, bool, bool2, str4, map, list, bool3, mfaMethod, jf3Var);
        }

        public final Object createOrganizationMember(String str, String str2, Boolean bool, Boolean bool2, String str3, Map<String, ? extends Object> map, Boolean bool3, List<String> list, jf3<? super StytchResult<MemberResponseCommonData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Organization$createOrganizationMember$2(str, str2, bool, bool2, str3, map, bool3, list, null), jf3Var);
        }

        public final Object deleteOrganization(jf3<? super StytchResult<OrganizationDeleteResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Organization$deleteOrganization$2(null), jf3Var);
        }

        public final Object deleteOrganizationMember(String str, jf3<? super StytchResult<OrganizationMemberDeleteResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Organization$deleteOrganizationMember$2(str, null), jf3Var);
        }

        public final Object deleteOrganizationMemberMFAPhoneNumber(String str, jf3<? super StytchResult<MemberResponseCommonData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Organization$deleteOrganizationMemberMFAPhoneNumber$2(str, null), jf3Var);
        }

        public final Object deleteOrganizationMemberMFATOTP(String str, jf3<? super StytchResult<MemberResponseCommonData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Organization$deleteOrganizationMemberMFATOTP$2(str, null), jf3Var);
        }

        public final Object deleteOrganizationMemberPassword(String str, jf3<? super StytchResult<MemberResponseCommonData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Organization$deleteOrganizationMemberPassword$2(str, null), jf3Var);
        }

        public final Object getOrganization(jf3<? super StytchResult<OrganizationResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Organization$getOrganization$2(null), jf3Var);
        }

        public final Object reactivateOrganizationMember(String str, jf3<? super StytchResult<MemberResponseCommonData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Organization$reactivateOrganizationMember$2(str, null), jf3Var);
        }

        public final Object search(String str, Integer num, B2BRequests.SearchQuery searchQuery, jf3<? super StytchResult<MemberSearchResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Organization$search$2(str, num, searchQuery, null), jf3Var);
        }

        public final Object updateOrganization(String str, String str2, String str3, String str4, SsoJitProvisioning ssoJitProvisioning, List<String> list, List<String> list2, EmailJitProvisioning emailJitProvisioning, EmailInvites emailInvites, AuthMethods authMethods, List<? extends AllowedAuthMethods> list3, MfaMethods mfaMethods, List<? extends MfaMethod> list4, MfaPolicy mfaPolicy, List<String> list5, jf3<? super StytchResult<OrganizationUpdateResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Organization$updateOrganization$2(str, str2, str3, str4, ssoJitProvisioning, list, list2, emailJitProvisioning, emailInvites, authMethods, list3, mfaMethods, list4, mfaPolicy, list5, null), jf3Var);
        }

        public final Object updateOrganizationMember(String str, String str2, String str3, Boolean bool, Boolean bool2, String str4, Map<String, ? extends Object> map, List<String> list, Boolean bool3, MfaMethod mfaMethod, jf3<? super StytchResult<MemberResponseCommonData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Organization$updateOrganizationMember$2(str, str2, str3, bool, bool2, str4, map, list, bool3, mfaMethod, null), jf3Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Passwords {
        public static final int $stable = 0;
        public static final Passwords INSTANCE = new Passwords();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Discovery {
            public static final int $stable = 0;
            public static final Discovery INSTANCE = new Discovery();

            private Discovery() {
            }

            public final Object authenticate(String str, String str2, jf3<? super StytchResult<B2BPasswordDiscoveryAuthenticateResponseData>> jf3Var) {
                return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Passwords$Discovery$authenticate$2(str, str2, null), jf3Var);
            }

            public final Object resetByEmail(String str, String str2, String str3, String str4, Locale locale, jf3<? super StytchResult<B2BPasswordDiscoveryResetByEmailResponseData>> jf3Var) {
                return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Passwords$Discovery$resetByEmail$2(str, str2, str3, str4, locale, null), jf3Var);
            }

            public final Object resetByEmailStart(String str, String str2, String str3, Integer num, String str4, String str5, Locale locale, String str6, jf3<? super StytchResult<BasicData>> jf3Var) {
                return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Passwords$Discovery$resetByEmailStart$2(str, str2, str3, num, str4, str5, locale, str6, null), jf3Var);
            }
        }

        private Passwords() {
        }

        public static /* synthetic */ Object authenticate$default(Passwords passwords, String str, String str2, String str3, Locale locale, int i, String str4, jf3 jf3Var, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                locale = null;
            }
            if ((i2 & 16) != 0) {
                i = StytchB2BClient.INSTANCE.getConfigurationManager$sdk_release().getOptions$sdk_release().getDefaultSessionDuration();
            }
            if ((i2 & 32) != 0) {
                str4 = null;
            }
            return passwords.authenticate(str, str2, str3, locale, i, str4, jf3Var);
        }

        public static /* synthetic */ Object resetByEmail$default(Passwords passwords, String str, String str2, int i, String str3, String str4, Locale locale, jf3 jf3Var, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                i = StytchB2BClient.INSTANCE.getConfigurationManager$sdk_release().getOptions$sdk_release().getDefaultSessionDuration();
            }
            return passwords.resetByEmail(str, str2, i, str3, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : locale, jf3Var);
        }

        public static /* synthetic */ Object resetByExisting$default(Passwords passwords, String str, String str2, String str3, String str4, int i, Locale locale, jf3 jf3Var, int i2, Object obj) {
            if ((i2 & 16) != 0) {
                i = StytchB2BClient.INSTANCE.getConfigurationManager$sdk_release().getOptions$sdk_release().getDefaultSessionDuration();
            }
            int i3 = i;
            if ((i2 & 32) != 0) {
                locale = null;
            }
            return passwords.resetByExisting(str, str2, str3, str4, i3, locale, jf3Var);
        }

        public final Object authenticate(String str, String str2, String str3, Locale locale, int i, String str4, jf3<? super StytchResult<PasswordsAuthenticateResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Passwords$authenticate$2(str, str2, str3, i, str4, locale, null), jf3Var);
        }

        public final Object resetByEmail(String str, String str2, int i, String str3, String str4, Locale locale, jf3<? super StytchResult<EmailResetResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Passwords$resetByEmail$2(str, str2, i, str3, str4, locale, null), jf3Var);
        }

        public final Object resetByEmailStart(String str, String str2, String str3, String str4, Integer num, String str5, String str6, Locale locale, String str7, jf3<? super StytchResult<BasicData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Passwords$resetByEmailStart$2(str, str2, str3, str4, num, str5, str6, locale, str7, null), jf3Var);
        }

        public final Object resetByExisting(String str, String str2, String str3, String str4, int i, Locale locale, jf3<? super StytchResult<PasswordResetByExistingPasswordResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Passwords$resetByExisting$2(str, str2, str3, str4, i, locale, null), jf3Var);
        }

        public final Object resetBySession(String str, String str2, Locale locale, jf3<? super StytchResult<SessionResetResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Passwords$resetBySession$2(str, str2, locale, null), jf3Var);
        }

        public final Object strengthCheck(String str, String str2, jf3<? super StytchResult<StrengthCheckResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Passwords$strengthCheck$2(str, str2, null), jf3Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class RecoveryCodes {
        public static final int $stable = 0;
        public static final RecoveryCodes INSTANCE = new RecoveryCodes();

        private RecoveryCodes() {
        }

        public static /* synthetic */ Object recover$default(RecoveryCodes recoveryCodes, String str, String str2, int i, String str3, String str4, jf3 jf3Var, int i2, Object obj) {
            if ((i2 & 16) != 0) {
                str4 = null;
            }
            return recoveryCodes.recover(str, str2, i, str3, str4, jf3Var);
        }

        public final Object get(jf3<? super StytchResult<RecoveryCodeGetResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$RecoveryCodes$get$2(null), jf3Var);
        }

        public final Object recover(String str, String str2, int i, String str3, String str4, jf3<? super StytchResult<RecoveryCodeRecoverResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$RecoveryCodes$recover$2(str, str2, i, str3, str4, null), jf3Var);
        }

        public final Object rotate(jf3<? super StytchResult<RecoveryCodeRotateResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$RecoveryCodes$rotate$2(null), jf3Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class SCIM {
        public static final int $stable = 0;
        public static final SCIM INSTANCE = new SCIM();

        private SCIM() {
        }

        public final Object createConnection(String str, String str2, jf3<? super StytchResult<B2BSCIMCreateConnectionResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$SCIM$createConnection$2(str, str2, null), jf3Var);
        }

        public final Object deleteConection(String str, jf3<? super StytchResult<B2BSCIMDeleteConnectionResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$SCIM$deleteConection$2(str, null), jf3Var);
        }

        public final Object getConnection(jf3<? super StytchResult<B2BSCIMGetConnectionResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$SCIM$getConnection$2(null), jf3Var);
        }

        public final Object getConnectionGroups(String str, Integer num, jf3<? super StytchResult<B2BSCIMGetConnectionGroupsResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$SCIM$getConnectionGroups$2(num, str, null), jf3Var);
        }

        public final Object rotateCancel(String str, jf3<? super StytchResult<B2BSCIMRotateCancelResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$SCIM$rotateCancel$2(str, null), jf3Var);
        }

        public final Object rotateComplete(String str, jf3<? super StytchResult<B2BSCIMRotateCompleteResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$SCIM$rotateComplete$2(str, null), jf3Var);
        }

        public final Object rotateStart(String str, jf3<? super StytchResult<B2BSCIMRotateStartResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$SCIM$rotateStart$2(str, null), jf3Var);
        }

        public final Object updateConnection(String str, String str2, String str3, List<SCIMGroupImplicitRoleAssignment> list, jf3<? super StytchResult<B2BSCIMUpdateConnectionResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$SCIM$updateConnection$2(str, str2, str3, list, null), jf3Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class SSO {
        public static final int $stable = 0;
        public static final SSO INSTANCE = new SSO();

        private SSO() {
        }

        public static /* synthetic */ Object authenticate$default(SSO sso, String str, int i, String str2, String str3, Locale locale, jf3 jf3Var, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                str3 = null;
            }
            if ((i2 & 16) != 0) {
                locale = null;
            }
            return sso.authenticate(str, i, str2, str3, locale, jf3Var);
        }

        public static /* synthetic */ Object oidcCreateConnection$default(SSO sso, String str, jf3 jf3Var, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            return sso.oidcCreateConnection(str, jf3Var);
        }

        public static /* synthetic */ Object oidcUpdateConnection$default(SSO sso, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, jf3 jf3Var, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = null;
            }
            if ((i & 4) != 0) {
                str3 = null;
            }
            if ((i & 8) != 0) {
                str4 = null;
            }
            if ((i & 16) != 0) {
                str5 = null;
            }
            if ((i & 32) != 0) {
                str6 = null;
            }
            if ((i & 64) != 0) {
                str7 = null;
            }
            if ((i & 128) != 0) {
                str8 = null;
            }
            if ((i & 256) != 0) {
                str9 = null;
            }
            return sso.oidcUpdateConnection(str, str2, str3, str4, str5, str6, str7, str8, str9, jf3Var);
        }

        public static /* synthetic */ Object samlCreateConnection$default(SSO sso, String str, jf3 jf3Var, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            return sso.samlCreateConnection(str, jf3Var);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object samlUpdateConnection$default(SSO sso, String str, String str2, String str3, Map map, String str4, String str5, List list, List list2, jf3 jf3Var, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = null;
            }
            if ((i & 4) != 0) {
                str3 = null;
            }
            if ((i & 8) != 0) {
                map = null;
            }
            if ((i & 16) != 0) {
                str4 = null;
            }
            if ((i & 32) != 0) {
                str5 = null;
            }
            if ((i & 64) != 0) {
                list = null;
            }
            if ((i & 128) != 0) {
                list2 = null;
            }
            return sso.samlUpdateConnection(str, str2, str3, map, str4, str5, list, list2, jf3Var);
        }

        public final Object authenticate(String str, int i, String str2, String str3, Locale locale, jf3<? super StytchResult<SSOAuthenticateResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$SSO$authenticate$2(str, i, str2, str3, locale, null), jf3Var);
        }

        public final Object deleteConnection(String str, jf3<? super StytchResult<B2BSSODeleteConnectionResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$SSO$deleteConnection$2(str, null), jf3Var);
        }

        public final Object discoveryConnections(String str, jf3<? super StytchResult<B2BSSODiscoveryConnectionResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$SSO$discoveryConnections$2(str, null), jf3Var);
        }

        public final Object getConnections(jf3<? super StytchResult<B2BSSOGetConnectionsResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$SSO$getConnections$2(null), jf3Var);
        }

        public final Object oidcCreateConnection(String str, jf3<? super StytchResult<B2BSSOOIDCCreateConnectionResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$SSO$oidcCreateConnection$2(str, null), jf3Var);
        }

        public final Object oidcUpdateConnection(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, jf3<? super StytchResult<B2BSSOOIDCUpdateConnectionResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$SSO$oidcUpdateConnection$2(str, str2, str3, str4, str5, str6, str7, str8, str9, null), jf3Var);
        }

        public final Object samlCreateConnection(String str, jf3<? super StytchResult<B2BSSOSAMLCreateConnectionResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$SSO$samlCreateConnection$2(str, null), jf3Var);
        }

        public final Object samlDeleteVerificationCertificate(String str, String str2, jf3<? super StytchResult<B2BSSOSAMLDeleteVerificationCertificateResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$SSO$samlDeleteVerificationCertificate$2(str, str2, null), jf3Var);
        }

        public final Object samlUpdateByUrl(String str, String str2, jf3<? super StytchResult<B2BSSOSAMLUpdateConnectionByURLResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$SSO$samlUpdateByUrl$2(str, str2, null), jf3Var);
        }

        public final Object samlUpdateConnection(String str, String str2, String str3, Map<String, String> map, String str4, String str5, List<ConnectionRoleAssignment> list, List<GroupRoleAssignment> list2, jf3<? super StytchResult<B2BSSOSAMLUpdateConnectionResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$SSO$samlUpdateConnection$2(str, str2, str3, map, str4, str5, list, list2, null), jf3Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class SearchManager {
        public static final int $stable = 0;
        public static final SearchManager INSTANCE = new SearchManager();

        private SearchManager() {
        }

        public final Object searchMembers(String str, String str2, jf3<? super StytchResult<B2BSearchMemberResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$SearchManager$searchMembers$2(str, str2, null), jf3Var);
        }

        public final Object searchOrganizations(String str, jf3<? super StytchResult<B2BSearchOrganizationResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$SearchManager$searchOrganizations$2(str, null), jf3Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Sessions {
        public static final int $stable = 0;
        public static final Sessions INSTANCE = new Sessions();

        private Sessions() {
        }

        public static /* synthetic */ Object attest$default(Sessions sessions, String str, String str2, String str3, String str4, String str5, jf3 jf3Var, int i, Object obj) {
            if ((i & 4) != 0) {
                str3 = null;
            }
            if ((i & 8) != 0) {
                str4 = null;
            }
            if ((i & 16) != 0) {
                str5 = null;
            }
            return sessions.attest(str, str2, str3, str4, str5, jf3Var);
        }

        public static /* synthetic */ Object authenticate$default(Sessions sessions, Integer num, jf3 jf3Var, int i, Object obj) {
            if ((i & 1) != 0) {
                num = null;
            }
            return sessions.authenticate(num, jf3Var);
        }

        public static /* synthetic */ Object exchange$default(Sessions sessions, String str, int i, Locale locale, jf3 jf3Var, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                locale = null;
            }
            return sessions.exchange(str, i, locale, jf3Var);
        }

        public final Object attest(String str, String str2, String str3, String str4, String str5, jf3<? super StytchResult<B2BSessionAttestResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Sessions$attest$2(str, str2, str3, str4, str5, null), jf3Var);
        }

        public final Object authenticate(Integer num, jf3<? super StytchResult<SessionsAuthenticateResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Sessions$authenticate$2(num, null), jf3Var);
        }

        public final Object exchange(String str, int i, Locale locale, jf3<? super StytchResult<SessionExchangeResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Sessions$exchange$2(str, locale, i, null), jf3Var);
        }

        public final Object revoke(jf3<? super StytchResult<BasicData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$Sessions$revoke$2(null), jf3Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class TOTP {
        public static final int $stable = 0;
        public static final TOTP INSTANCE = new TOTP();

        private TOTP() {
        }

        public static /* synthetic */ Object authenticate$default(TOTP totp, String str, String str2, String str3, SetMFAEnrollment setMFAEnrollment, Boolean bool, int i, String str4, jf3 jf3Var, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                setMFAEnrollment = null;
            }
            if ((i2 & 16) != 0) {
                bool = null;
            }
            if ((i2 & 64) != 0) {
                str4 = null;
            }
            return totp.authenticate(str, str2, str3, setMFAEnrollment, bool, i, str4, jf3Var);
        }

        public static /* synthetic */ Object create$default(TOTP totp, String str, String str2, Integer num, String str3, jf3 jf3Var, int i, Object obj) {
            if ((i & 4) != 0) {
                num = null;
            }
            if ((i & 8) != 0) {
                str3 = null;
            }
            return totp.create(str, str2, num, str3, jf3Var);
        }

        public final Object authenticate(String str, String str2, String str3, SetMFAEnrollment setMFAEnrollment, Boolean bool, int i, String str4, jf3<? super StytchResult<TOTPAuthenticateResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$TOTP$authenticate$2(str, str2, str3, setMFAEnrollment, bool, i, str4, null), jf3Var);
        }

        public final Object create(String str, String str2, Integer num, String str3, jf3<? super StytchResult<TOTPCreateResponseData>> jf3Var) {
            return StytchB2BApi.INSTANCE.safeB2BApiCall$sdk_release(new StytchB2BApi$TOTP$create$2(str, str2, num, str3, null), jf3Var);
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.network.StytchB2BApi$getBootstrapData$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.network.StytchB2BApi$getBootstrapData$2", f = "StytchB2BApi.kt", l = {939}, m = "invokeSuspend")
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
            StytchB2BApi stytchB2BApi = StytchB2BApi.INSTANCE;
            StytchB2BApiService apiService$sdk_release = stytchB2BApi.getApiService$sdk_release();
            String publicToken$sdk_release = stytchB2BApi.getPublicToken$sdk_release();
            this.label = 1;
            Object bootstrapData = apiService$sdk_release.getBootstrapData(publicToken$sdk_release, this);
            zh3 zh3Var = zh3.a;
            return bootstrapData == zh3Var ? zh3Var : bootstrapData;
        }
    }

    private StytchB2BApi() {
    }

    private final String getSdkUrl() {
        return (String) sdkUrl$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic safeB2BApiCall$lambda$1() {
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
            throw new StytchSDKNotConfiguredError("StytchB2BClient");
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
        setApiService$sdk_release((StytchB2BApiService) apiService2.getRetrofit$sdk_release().b(StytchB2BApiService.class));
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

    public final StytchB2BApiService getApiService$sdk_release() {
        StytchB2BApiService stytchB2BApiService = apiService;
        if (stytchB2BApiService != null) {
            return stytchB2BApiService;
        }
        rg6.l("apiService");
        throw null;
    }

    @Override // com.stytch.sdk.common.network.CommonApi
    public Object getBootstrapData(jf3<? super StytchResult<BootstrapData>> jf3Var) {
        return safeB2BApiCall$sdk_release(new AnonymousClass2(null), jf3Var);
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

    public final <T1, T extends StytchDataResponse<T1>> Object safeB2BApiCall$sdk_release(Function1 function1, jf3<? super StytchResult<? extends T1>> jf3Var) {
        return SafeApiCallKt.safeApiCall(new osa(28), new StytchB2BApi$safeB2BApiCall$3(function1, null), jf3Var);
    }

    public final void setApiService$sdk_release(StytchB2BApiService stytchB2BApiService) {
        stytchB2BApiService.getClass();
        apiService = stytchB2BApiService;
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
