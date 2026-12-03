package com.stytch.sdk.b2b.discovery;

import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.network.models.AllowedAuthMethods;
import com.stytch.sdk.b2b.network.models.AuthMethods;
import com.stytch.sdk.b2b.network.models.DiscoveredOrganizationsResponseData;
import com.stytch.sdk.b2b.network.models.EmailInvites;
import com.stytch.sdk.b2b.network.models.EmailJitProvisioning;
import com.stytch.sdk.b2b.network.models.IntermediateSessionExchangeResponseData;
import com.stytch.sdk.b2b.network.models.OrganizationCreateResponseData;
import com.stytch.sdk.b2b.network.models.SsoJitProvisioning;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.ch0;
import defpackage.jf3;
import defpackage.oe9;
import defpackage.px3;
import defpackage.rg6;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface Discovery {
    Object createOrganization(CreateOrganizationParameters createOrganizationParameters, jf3<? super StytchResult<OrganizationCreateResponseData>> jf3Var);

    void createOrganization(CreateOrganizationParameters createOrganizationParameters, Function1 function1);

    CompletableFuture<StytchResult<OrganizationCreateResponseData>> createOrganizationCompletable(CreateOrganizationParameters createOrganizationParameters);

    Object exchangeIntermediateSession(SessionExchangeParameters sessionExchangeParameters, jf3<? super StytchResult<IntermediateSessionExchangeResponseData>> jf3Var);

    void exchangeIntermediateSession(SessionExchangeParameters sessionExchangeParameters, Function1 function1);

    CompletableFuture<StytchResult<IntermediateSessionExchangeResponseData>> exchangeIntermediateSessionCompletable(SessionExchangeParameters sessionExchangeParameters);

    Object listOrganizations(jf3<? super StytchResult<DiscoveredOrganizationsResponseData>> jf3Var);

    void listOrganizations(Function1 function1);

    CompletableFuture<StytchResult<DiscoveredOrganizationsResponseData>> listOrganizationsCompletable();

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class SessionExchangeParameters {
        public static final int $stable = 0;
        private final String organizationId;
        private final int sessionDurationMinutes;

        public /* synthetic */ SessionExchangeParameters(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? StytchB2BClient.INSTANCE.getConfigurationManager$sdk_release().getOptions$sdk_release().getDefaultSessionDuration() : i);
        }

        public static /* synthetic */ SessionExchangeParameters copy$default(SessionExchangeParameters sessionExchangeParameters, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = sessionExchangeParameters.organizationId;
            }
            if ((i2 & 2) != 0) {
                i = sessionExchangeParameters.sessionDurationMinutes;
            }
            return sessionExchangeParameters.copy(str, i);
        }

        public final String component1() {
            return this.organizationId;
        }

        public final int component2() {
            return this.sessionDurationMinutes;
        }

        public final SessionExchangeParameters copy(String str, int i) {
            str.getClass();
            return new SessionExchangeParameters(str, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SessionExchangeParameters)) {
                return false;
            }
            SessionExchangeParameters sessionExchangeParameters = (SessionExchangeParameters) obj;
            return rg6.d(this.organizationId, sessionExchangeParameters.organizationId) && this.sessionDurationMinutes == sessionExchangeParameters.sessionDurationMinutes;
        }

        public final String getOrganizationId() {
            return this.organizationId;
        }

        public final int getSessionDurationMinutes() {
            return this.sessionDurationMinutes;
        }

        public int hashCode() {
            return Integer.hashCode(this.sessionDurationMinutes) + (this.organizationId.hashCode() * 31);
        }

        public String toString() {
            return oe9.k(this.sessionDurationMinutes, "SessionExchangeParameters(organizationId=", this.organizationId, ", sessionDurationMinutes=", ")");
        }

        public SessionExchangeParameters(String str, int i) {
            str.getClass();
            this.organizationId = str;
            this.sessionDurationMinutes = i;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public SessionExchangeParameters(String str) {
            this(str, 0, 2, null);
            str.getClass();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class CreateOrganizationParameters {
        public static final int $stable = 8;
        private final List<AllowedAuthMethods> allowedAuthMethods;
        private final AuthMethods authMethods;
        private final List<String> emailAllowedDomains;
        private final EmailInvites emailInvites;
        private final EmailJitProvisioning emailJitProvisioning;
        private final String organizationLogoUrl;
        private final String organizationName;
        private final String organizationSlug;
        private final int sessionDurationMinutes;
        private final SsoJitProvisioning ssoJitProvisioning;

        public /* synthetic */ CreateOrganizationParameters(String str, String str2, String str3, int i, SsoJitProvisioning ssoJitProvisioning, List list, EmailJitProvisioning emailJitProvisioning, EmailInvites emailInvites, AuthMethods authMethods, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? StytchB2BClient.INSTANCE.getConfigurationManager$sdk_release().getOptions$sdk_release().getDefaultSessionDuration() : i, (i2 & 16) != 0 ? null : ssoJitProvisioning, (i2 & 32) != 0 ? null : list, (i2 & 64) != 0 ? null : emailJitProvisioning, (i2 & 128) != 0 ? null : emailInvites, (i2 & 256) != 0 ? null : authMethods, (i2 & 512) != 0 ? null : list2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CreateOrganizationParameters copy$default(CreateOrganizationParameters createOrganizationParameters, String str, String str2, String str3, int i, SsoJitProvisioning ssoJitProvisioning, List list, EmailJitProvisioning emailJitProvisioning, EmailInvites emailInvites, AuthMethods authMethods, List list2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = createOrganizationParameters.organizationName;
            }
            if ((i2 & 2) != 0) {
                str2 = createOrganizationParameters.organizationSlug;
            }
            if ((i2 & 4) != 0) {
                str3 = createOrganizationParameters.organizationLogoUrl;
            }
            if ((i2 & 8) != 0) {
                i = createOrganizationParameters.sessionDurationMinutes;
            }
            if ((i2 & 16) != 0) {
                ssoJitProvisioning = createOrganizationParameters.ssoJitProvisioning;
            }
            if ((i2 & 32) != 0) {
                list = createOrganizationParameters.emailAllowedDomains;
            }
            if ((i2 & 64) != 0) {
                emailJitProvisioning = createOrganizationParameters.emailJitProvisioning;
            }
            if ((i2 & 128) != 0) {
                emailInvites = createOrganizationParameters.emailInvites;
            }
            if ((i2 & 256) != 0) {
                authMethods = createOrganizationParameters.authMethods;
            }
            if ((i2 & 512) != 0) {
                list2 = createOrganizationParameters.allowedAuthMethods;
            }
            AuthMethods authMethods2 = authMethods;
            List list3 = list2;
            EmailJitProvisioning emailJitProvisioning2 = emailJitProvisioning;
            EmailInvites emailInvites2 = emailInvites;
            SsoJitProvisioning ssoJitProvisioning2 = ssoJitProvisioning;
            List list4 = list;
            return createOrganizationParameters.copy(str, str2, str3, i, ssoJitProvisioning2, list4, emailJitProvisioning2, emailInvites2, authMethods2, list3);
        }

        public final String component1() {
            return this.organizationName;
        }

        public final List<AllowedAuthMethods> component10() {
            return this.allowedAuthMethods;
        }

        public final String component2() {
            return this.organizationSlug;
        }

        public final String component3() {
            return this.organizationLogoUrl;
        }

        public final int component4() {
            return this.sessionDurationMinutes;
        }

        public final SsoJitProvisioning component5() {
            return this.ssoJitProvisioning;
        }

        public final List<String> component6() {
            return this.emailAllowedDomains;
        }

        public final EmailJitProvisioning component7() {
            return this.emailJitProvisioning;
        }

        public final EmailInvites component8() {
            return this.emailInvites;
        }

        public final AuthMethods component9() {
            return this.authMethods;
        }

        public final CreateOrganizationParameters copy(String str, String str2, String str3, int i, SsoJitProvisioning ssoJitProvisioning, List<String> list, EmailJitProvisioning emailJitProvisioning, EmailInvites emailInvites, AuthMethods authMethods, List<? extends AllowedAuthMethods> list2) {
            return new CreateOrganizationParameters(str, str2, str3, i, ssoJitProvisioning, list, emailJitProvisioning, emailInvites, authMethods, list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CreateOrganizationParameters)) {
                return false;
            }
            CreateOrganizationParameters createOrganizationParameters = (CreateOrganizationParameters) obj;
            return rg6.d(this.organizationName, createOrganizationParameters.organizationName) && rg6.d(this.organizationSlug, createOrganizationParameters.organizationSlug) && rg6.d(this.organizationLogoUrl, createOrganizationParameters.organizationLogoUrl) && this.sessionDurationMinutes == createOrganizationParameters.sessionDurationMinutes && this.ssoJitProvisioning == createOrganizationParameters.ssoJitProvisioning && rg6.d(this.emailAllowedDomains, createOrganizationParameters.emailAllowedDomains) && this.emailJitProvisioning == createOrganizationParameters.emailJitProvisioning && this.emailInvites == createOrganizationParameters.emailInvites && this.authMethods == createOrganizationParameters.authMethods && rg6.d(this.allowedAuthMethods, createOrganizationParameters.allowedAuthMethods);
        }

        public final List<AllowedAuthMethods> getAllowedAuthMethods() {
            return this.allowedAuthMethods;
        }

        public final AuthMethods getAuthMethods() {
            return this.authMethods;
        }

        public final List<String> getEmailAllowedDomains() {
            return this.emailAllowedDomains;
        }

        public final EmailInvites getEmailInvites() {
            return this.emailInvites;
        }

        public final EmailJitProvisioning getEmailJitProvisioning() {
            return this.emailJitProvisioning;
        }

        public final String getOrganizationLogoUrl() {
            return this.organizationLogoUrl;
        }

        public final String getOrganizationName() {
            return this.organizationName;
        }

        public final String getOrganizationSlug() {
            return this.organizationSlug;
        }

        public final int getSessionDurationMinutes() {
            return this.sessionDurationMinutes;
        }

        public final SsoJitProvisioning getSsoJitProvisioning() {
            return this.ssoJitProvisioning;
        }

        public int hashCode() {
            String str = this.organizationName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.organizationSlug;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.organizationLogoUrl;
            int iC = px3.c(this.sessionDurationMinutes, (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
            SsoJitProvisioning ssoJitProvisioning = this.ssoJitProvisioning;
            int iHashCode3 = (iC + (ssoJitProvisioning == null ? 0 : ssoJitProvisioning.hashCode())) * 31;
            List<String> list = this.emailAllowedDomains;
            int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            EmailJitProvisioning emailJitProvisioning = this.emailJitProvisioning;
            int iHashCode5 = (iHashCode4 + (emailJitProvisioning == null ? 0 : emailJitProvisioning.hashCode())) * 31;
            EmailInvites emailInvites = this.emailInvites;
            int iHashCode6 = (iHashCode5 + (emailInvites == null ? 0 : emailInvites.hashCode())) * 31;
            AuthMethods authMethods = this.authMethods;
            int iHashCode7 = (iHashCode6 + (authMethods == null ? 0 : authMethods.hashCode())) * 31;
            List<AllowedAuthMethods> list2 = this.allowedAuthMethods;
            return iHashCode7 + (list2 != null ? list2.hashCode() : 0);
        }

        public String toString() {
            String str = this.organizationName;
            String str2 = this.organizationSlug;
            String str3 = this.organizationLogoUrl;
            int i = this.sessionDurationMinutes;
            SsoJitProvisioning ssoJitProvisioning = this.ssoJitProvisioning;
            List<String> list = this.emailAllowedDomains;
            EmailJitProvisioning emailJitProvisioning = this.emailJitProvisioning;
            EmailInvites emailInvites = this.emailInvites;
            AuthMethods authMethods = this.authMethods;
            List<AllowedAuthMethods> list2 = this.allowedAuthMethods;
            StringBuilder sbO = ch0.o("CreateOrganizationParameters(organizationName=", str, ", organizationSlug=", str2, ", organizationLogoUrl=");
            sbO.append(str3);
            sbO.append(", sessionDurationMinutes=");
            sbO.append(i);
            sbO.append(", ssoJitProvisioning=");
            sbO.append(ssoJitProvisioning);
            sbO.append(", emailAllowedDomains=");
            sbO.append(list);
            sbO.append(", emailJitProvisioning=");
            sbO.append(emailJitProvisioning);
            sbO.append(", emailInvites=");
            sbO.append(emailInvites);
            sbO.append(", authMethods=");
            sbO.append(authMethods);
            sbO.append(", allowedAuthMethods=");
            sbO.append(list2);
            sbO.append(")");
            return sbO.toString();
        }

        public CreateOrganizationParameters(String str) {
            this(str, null, null, 0, null, null, null, null, null, null, 1022, null);
        }

        public CreateOrganizationParameters(String str, String str2) {
            this(str, str2, null, 0, null, null, null, null, null, null, 1020, null);
        }

        public CreateOrganizationParameters(String str, String str2, String str3) {
            this(str, str2, str3, 0, null, null, null, null, null, null, 1016, null);
        }

        public CreateOrganizationParameters(String str, String str2, String str3, int i) {
            this(str, str2, str3, i, null, null, null, null, null, null, 1008, null);
        }

        public CreateOrganizationParameters(String str, String str2, String str3, int i, SsoJitProvisioning ssoJitProvisioning) {
            this(str, str2, str3, i, ssoJitProvisioning, null, null, null, null, null, 992, null);
        }

        public CreateOrganizationParameters(String str, String str2, String str3, int i, SsoJitProvisioning ssoJitProvisioning, List<String> list) {
            this(str, str2, str3, i, ssoJitProvisioning, list, null, null, null, null, 960, null);
        }

        public CreateOrganizationParameters(String str, String str2, String str3, int i, SsoJitProvisioning ssoJitProvisioning, List<String> list, EmailJitProvisioning emailJitProvisioning) {
            this(str, str2, str3, i, ssoJitProvisioning, list, emailJitProvisioning, null, null, null, 896, null);
        }

        public CreateOrganizationParameters(String str, String str2, String str3, int i, SsoJitProvisioning ssoJitProvisioning, List<String> list, EmailJitProvisioning emailJitProvisioning, EmailInvites emailInvites) {
            this(str, str2, str3, i, ssoJitProvisioning, list, emailJitProvisioning, emailInvites, null, null, 768, null);
        }

        public CreateOrganizationParameters(String str, String str2, String str3, int i, SsoJitProvisioning ssoJitProvisioning, List<String> list, EmailJitProvisioning emailJitProvisioning, EmailInvites emailInvites, AuthMethods authMethods) {
            this(str, str2, str3, i, ssoJitProvisioning, list, emailJitProvisioning, emailInvites, authMethods, null, 512, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public CreateOrganizationParameters(String str, String str2, String str3, int i, SsoJitProvisioning ssoJitProvisioning, List<String> list, EmailJitProvisioning emailJitProvisioning, EmailInvites emailInvites, AuthMethods authMethods, List<? extends AllowedAuthMethods> list2) {
            this.organizationName = str;
            this.organizationSlug = str2;
            this.organizationLogoUrl = str3;
            this.sessionDurationMinutes = i;
            this.ssoJitProvisioning = ssoJitProvisioning;
            this.emailAllowedDomains = list;
            this.emailJitProvisioning = emailJitProvisioning;
            this.emailInvites = emailInvites;
            this.authMethods = authMethods;
            this.allowedAuthMethods = list2;
        }

        public CreateOrganizationParameters() {
            this(null, null, null, 0, null, null, null, null, null, null, 1023, null);
        }
    }
}
