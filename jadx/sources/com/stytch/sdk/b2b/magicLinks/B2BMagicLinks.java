package com.stytch.sdk.b2b.magicLinks;

import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.network.models.B2BEMLAuthenticateData;
import com.stytch.sdk.b2b.network.models.DiscoveryAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.MemberResponseData;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.common.network.models.BasicData;
import com.stytch.sdk.common.network.models.Locale;
import defpackage.ch0;
import defpackage.ih1;
import defpackage.jf3;
import defpackage.ksb;
import defpackage.oe9;
import defpackage.qq6;
import defpackage.rg6;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface B2BMagicLinks {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class DiscoveryAuthenticateParameters {
        public static final int $stable = 0;
        private final String token;

        public DiscoveryAuthenticateParameters(String str) {
            str.getClass();
            this.token = str;
        }

        public static /* synthetic */ DiscoveryAuthenticateParameters copy$default(DiscoveryAuthenticateParameters discoveryAuthenticateParameters, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = discoveryAuthenticateParameters.token;
            }
            return discoveryAuthenticateParameters.copy(str);
        }

        public final String component1() {
            return this.token;
        }

        public final DiscoveryAuthenticateParameters copy(String str) {
            str.getClass();
            return new DiscoveryAuthenticateParameters(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DiscoveryAuthenticateParameters) && rg6.d(this.token, ((DiscoveryAuthenticateParameters) obj).token);
        }

        public final String getToken() {
            return this.token;
        }

        public int hashCode() {
            return this.token.hashCode();
        }

        public String toString() {
            return oe9.m("DiscoveryAuthenticateParameters(token=", this.token, ")");
        }
    }

    Object authenticate(AuthParameters authParameters, jf3<? super StytchResult<B2BEMLAuthenticateData>> jf3Var);

    void authenticate(AuthParameters authParameters, Function1 function1);

    CompletableFuture<StytchResult<B2BEMLAuthenticateData>> authenticateCompletable(AuthParameters authParameters);

    Object discoveryAuthenticate(DiscoveryAuthenticateParameters discoveryAuthenticateParameters, jf3<? super StytchResult<DiscoveryAuthenticateResponseData>> jf3Var);

    void discoveryAuthenticate(DiscoveryAuthenticateParameters discoveryAuthenticateParameters, Function1 function1);

    CompletableFuture<StytchResult<DiscoveryAuthenticateResponseData>> discoveryAuthenticateCompletable(DiscoveryAuthenticateParameters discoveryAuthenticateParameters);

    EmailMagicLinks getEmail();

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public interface EmailMagicLinks {
        Object discoverySend(DiscoverySendParameters discoverySendParameters, jf3<? super StytchResult<BasicData>> jf3Var);

        void discoverySend(DiscoverySendParameters discoverySendParameters, Function1 function1);

        CompletableFuture<StytchResult<BasicData>> discoverySendCompletable(DiscoverySendParameters discoverySendParameters);

        Object invite(InviteParameters inviteParameters, jf3<? super StytchResult<MemberResponseData>> jf3Var);

        void invite(InviteParameters inviteParameters, Function1 function1);

        CompletableFuture<StytchResult<MemberResponseData>> inviteCompletable(InviteParameters inviteParameters);

        Object loginOrSignup(Parameters parameters, jf3<? super StytchResult<BasicData>> jf3Var);

        void loginOrSignup(Parameters parameters, Function1 function1);

        CompletableFuture<StytchResult<BasicData>> loginOrSignupCompletable(Parameters parameters);

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class DiscoverySendParameters {
            public static final int $stable = 0;
            private final String discoveryRedirectUrl;
            private final String emailAddress;
            private final Locale locale;
            private final String loginTemplateId;

            public /* synthetic */ DiscoverySendParameters(String str, String str2, String str3, Locale locale, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : locale);
            }

            public static /* synthetic */ DiscoverySendParameters copy$default(DiscoverySendParameters discoverySendParameters, String str, String str2, String str3, Locale locale, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = discoverySendParameters.emailAddress;
                }
                if ((i & 2) != 0) {
                    str2 = discoverySendParameters.discoveryRedirectUrl;
                }
                if ((i & 4) != 0) {
                    str3 = discoverySendParameters.loginTemplateId;
                }
                if ((i & 8) != 0) {
                    locale = discoverySendParameters.locale;
                }
                return discoverySendParameters.copy(str, str2, str3, locale);
            }

            public final String component1() {
                return this.emailAddress;
            }

            public final String component2() {
                return this.discoveryRedirectUrl;
            }

            public final String component3() {
                return this.loginTemplateId;
            }

            public final Locale component4() {
                return this.locale;
            }

            public final DiscoverySendParameters copy(String str, String str2, String str3, Locale locale) {
                str.getClass();
                return new DiscoverySendParameters(str, str2, str3, locale);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof DiscoverySendParameters)) {
                    return false;
                }
                DiscoverySendParameters discoverySendParameters = (DiscoverySendParameters) obj;
                return rg6.d(this.emailAddress, discoverySendParameters.emailAddress) && rg6.d(this.discoveryRedirectUrl, discoverySendParameters.discoveryRedirectUrl) && rg6.d(this.loginTemplateId, discoverySendParameters.loginTemplateId) && this.locale == discoverySendParameters.locale;
            }

            public final String getDiscoveryRedirectUrl() {
                return this.discoveryRedirectUrl;
            }

            public final String getEmailAddress() {
                return this.emailAddress;
            }

            public final Locale getLocale() {
                return this.locale;
            }

            public final String getLoginTemplateId() {
                return this.loginTemplateId;
            }

            public int hashCode() {
                int iHashCode = this.emailAddress.hashCode() * 31;
                String str = this.discoveryRedirectUrl;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.loginTemplateId;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                Locale locale = this.locale;
                return iHashCode3 + (locale != null ? locale.hashCode() : 0);
            }

            public String toString() {
                String str = this.emailAddress;
                String str2 = this.discoveryRedirectUrl;
                String str3 = this.loginTemplateId;
                Locale locale = this.locale;
                StringBuilder sbO = ch0.o("DiscoverySendParameters(emailAddress=", str, ", discoveryRedirectUrl=", str2, ", loginTemplateId=");
                sbO.append(str3);
                sbO.append(", locale=");
                sbO.append(locale);
                sbO.append(")");
                return sbO.toString();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public DiscoverySendParameters(String str, String str2) {
                this(str, str2, null, null, 12, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public DiscoverySendParameters(String str, String str2, String str3) {
                this(str, str2, str3, null, 8, null);
                str.getClass();
            }

            public DiscoverySendParameters(String str, String str2, String str3, Locale locale) {
                str.getClass();
                this.emailAddress = str;
                this.discoveryRedirectUrl = str2;
                this.loginTemplateId = str3;
                this.locale = locale;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public DiscoverySendParameters(String str) {
                this(str, null, null, null, 14, null);
                str.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class Parameters {
            public static final int $stable = 0;
            private final String email;
            private final Locale locale;
            private final String loginRedirectUrl;
            private final String loginTemplateId;
            private final String organizationId;
            private final String signupRedirectUrl;
            private final String signupTemplateId;

            public /* synthetic */ Parameters(String str, String str2, String str3, String str4, String str5, String str6, Locale locale, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : locale);
            }

            public static /* synthetic */ Parameters copy$default(Parameters parameters, String str, String str2, String str3, String str4, String str5, String str6, Locale locale, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = parameters.email;
                }
                if ((i & 2) != 0) {
                    str2 = parameters.organizationId;
                }
                if ((i & 4) != 0) {
                    str3 = parameters.loginRedirectUrl;
                }
                if ((i & 8) != 0) {
                    str4 = parameters.signupRedirectUrl;
                }
                if ((i & 16) != 0) {
                    str5 = parameters.loginTemplateId;
                }
                if ((i & 32) != 0) {
                    str6 = parameters.signupTemplateId;
                }
                if ((i & 64) != 0) {
                    locale = parameters.locale;
                }
                String str7 = str6;
                Locale locale2 = locale;
                String str8 = str5;
                String str9 = str3;
                return parameters.copy(str, str2, str9, str4, str8, str7, locale2);
            }

            public final String component1() {
                return this.email;
            }

            public final String component2() {
                return this.organizationId;
            }

            public final String component3() {
                return this.loginRedirectUrl;
            }

            public final String component4() {
                return this.signupRedirectUrl;
            }

            public final String component5() {
                return this.loginTemplateId;
            }

            public final String component6() {
                return this.signupTemplateId;
            }

            public final Locale component7() {
                return this.locale;
            }

            public final Parameters copy(String str, String str2, String str3, String str4, String str5, String str6, Locale locale) {
                str.getClass();
                str2.getClass();
                return new Parameters(str, str2, str3, str4, str5, str6, locale);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Parameters)) {
                    return false;
                }
                Parameters parameters = (Parameters) obj;
                return rg6.d(this.email, parameters.email) && rg6.d(this.organizationId, parameters.organizationId) && rg6.d(this.loginRedirectUrl, parameters.loginRedirectUrl) && rg6.d(this.signupRedirectUrl, parameters.signupRedirectUrl) && rg6.d(this.loginTemplateId, parameters.loginTemplateId) && rg6.d(this.signupTemplateId, parameters.signupTemplateId) && this.locale == parameters.locale;
            }

            public final String getEmail() {
                return this.email;
            }

            public final Locale getLocale() {
                return this.locale;
            }

            public final String getLoginRedirectUrl() {
                return this.loginRedirectUrl;
            }

            public final String getLoginTemplateId() {
                return this.loginTemplateId;
            }

            public final String getOrganizationId() {
                return this.organizationId;
            }

            public final String getSignupRedirectUrl() {
                return this.signupRedirectUrl;
            }

            public final String getSignupTemplateId() {
                return this.signupTemplateId;
            }

            public int hashCode() {
                int iH = ksb.h(this.email.hashCode() * 31, 31, this.organizationId);
                String str = this.loginRedirectUrl;
                int iHashCode = (iH + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.signupRedirectUrl;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.loginTemplateId;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.signupTemplateId;
                int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                Locale locale = this.locale;
                return iHashCode4 + (locale != null ? locale.hashCode() : 0);
            }

            public String toString() {
                String str = this.email;
                String str2 = this.organizationId;
                String str3 = this.loginRedirectUrl;
                String str4 = this.signupRedirectUrl;
                String str5 = this.loginTemplateId;
                String str6 = this.signupTemplateId;
                Locale locale = this.locale;
                StringBuilder sbO = ch0.o("Parameters(email=", str, ", organizationId=", str2, ", loginRedirectUrl=");
                qq6.o(sbO, str3, ", signupRedirectUrl=", str4, ", loginTemplateId=");
                qq6.o(sbO, str5, ", signupTemplateId=", str6, ", locale=");
                return ch0.k(sbO, locale, ")");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Parameters(String str, String str2, String str3) {
                this(str, str2, str3, null, null, null, null, 120, null);
                str.getClass();
                str2.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Parameters(String str, String str2, String str3, String str4) {
                this(str, str2, str3, str4, null, null, null, 112, null);
                str.getClass();
                str2.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Parameters(String str, String str2, String str3, String str4, String str5) {
                this(str, str2, str3, str4, str5, null, null, 96, null);
                str.getClass();
                str2.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Parameters(String str, String str2, String str3, String str4, String str5, String str6) {
                this(str, str2, str3, str4, str5, str6, null, 64, null);
                str.getClass();
                str2.getClass();
            }

            public Parameters(String str, String str2, String str3, String str4, String str5, String str6, Locale locale) {
                str.getClass();
                str2.getClass();
                this.email = str;
                this.organizationId = str2;
                this.loginRedirectUrl = str3;
                this.signupRedirectUrl = str4;
                this.loginTemplateId = str5;
                this.signupTemplateId = str6;
                this.locale = locale;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Parameters(String str, String str2) {
                this(str, str2, null, null, null, null, null, 124, null);
                str.getClass();
                str2.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class InviteParameters {
            public static final int $stable = 8;
            private final String emailAddress;
            private final String inviteRedirectUrl;
            private final String inviteTemplateId;
            private final Locale locale;
            private final String name;
            private final List<String> roles;
            private final Map<String, Object> untrustedMetadata;

            public /* synthetic */ InviteParameters(String str, String str2, String str3, String str4, Map map, Locale locale, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : map, (i & 32) != 0 ? null : locale, (i & 64) != 0 ? null : list);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ InviteParameters copy$default(InviteParameters inviteParameters, String str, String str2, String str3, String str4, Map map, Locale locale, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = inviteParameters.emailAddress;
                }
                if ((i & 2) != 0) {
                    str2 = inviteParameters.inviteRedirectUrl;
                }
                if ((i & 4) != 0) {
                    str3 = inviteParameters.inviteTemplateId;
                }
                if ((i & 8) != 0) {
                    str4 = inviteParameters.name;
                }
                if ((i & 16) != 0) {
                    map = inviteParameters.untrustedMetadata;
                }
                if ((i & 32) != 0) {
                    locale = inviteParameters.locale;
                }
                if ((i & 64) != 0) {
                    list = inviteParameters.roles;
                }
                Locale locale2 = locale;
                List list2 = list;
                Map map2 = map;
                String str5 = str3;
                return inviteParameters.copy(str, str2, str5, str4, map2, locale2, list2);
            }

            public final String component1() {
                return this.emailAddress;
            }

            public final String component2() {
                return this.inviteRedirectUrl;
            }

            public final String component3() {
                return this.inviteTemplateId;
            }

            public final String component4() {
                return this.name;
            }

            public final Map<String, Object> component5() {
                return this.untrustedMetadata;
            }

            public final Locale component6() {
                return this.locale;
            }

            public final List<String> component7() {
                return this.roles;
            }

            public final InviteParameters copy(String str, String str2, String str3, String str4, Map<String, ? extends Object> map, Locale locale, List<String> list) {
                str.getClass();
                return new InviteParameters(str, str2, str3, str4, map, locale, list);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof InviteParameters)) {
                    return false;
                }
                InviteParameters inviteParameters = (InviteParameters) obj;
                return rg6.d(this.emailAddress, inviteParameters.emailAddress) && rg6.d(this.inviteRedirectUrl, inviteParameters.inviteRedirectUrl) && rg6.d(this.inviteTemplateId, inviteParameters.inviteTemplateId) && rg6.d(this.name, inviteParameters.name) && rg6.d(this.untrustedMetadata, inviteParameters.untrustedMetadata) && this.locale == inviteParameters.locale && rg6.d(this.roles, inviteParameters.roles);
            }

            public final String getEmailAddress() {
                return this.emailAddress;
            }

            public final String getInviteRedirectUrl() {
                return this.inviteRedirectUrl;
            }

            public final String getInviteTemplateId() {
                return this.inviteTemplateId;
            }

            public final Locale getLocale() {
                return this.locale;
            }

            public final String getName() {
                return this.name;
            }

            public final List<String> getRoles() {
                return this.roles;
            }

            public final Map<String, Object> getUntrustedMetadata() {
                return this.untrustedMetadata;
            }

            public int hashCode() {
                int iHashCode = this.emailAddress.hashCode() * 31;
                String str = this.inviteRedirectUrl;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.inviteTemplateId;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.name;
                int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
                Map<String, Object> map = this.untrustedMetadata;
                int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
                Locale locale = this.locale;
                int iHashCode6 = (iHashCode5 + (locale == null ? 0 : locale.hashCode())) * 31;
                List<String> list = this.roles;
                return iHashCode6 + (list != null ? list.hashCode() : 0);
            }

            public String toString() {
                String str = this.emailAddress;
                String str2 = this.inviteRedirectUrl;
                String str3 = this.inviteTemplateId;
                String str4 = this.name;
                Map<String, Object> map = this.untrustedMetadata;
                Locale locale = this.locale;
                List<String> list = this.roles;
                StringBuilder sbO = ch0.o("InviteParameters(emailAddress=", str, ", inviteRedirectUrl=", str2, ", inviteTemplateId=");
                qq6.o(sbO, str3, ", name=", str4, ", untrustedMetadata=");
                sbO.append(map);
                sbO.append(", locale=");
                sbO.append(locale);
                sbO.append(", roles=");
                return ih1.k(sbO, list, ")");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public InviteParameters(String str, String str2) {
                this(str, str2, null, null, null, null, null, 124, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public InviteParameters(String str, String str2, String str3) {
                this(str, str2, str3, null, null, null, null, 120, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public InviteParameters(String str, String str2, String str3, String str4) {
                this(str, str2, str3, str4, null, null, null, 112, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public InviteParameters(String str, String str2, String str3, String str4, Map<String, ? extends Object> map) {
                this(str, str2, str3, str4, map, null, null, 96, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public InviteParameters(String str, String str2, String str3, String str4, Map<String, ? extends Object> map, Locale locale) {
                this(str, str2, str3, str4, map, locale, null, 64, null);
                str.getClass();
            }

            public InviteParameters(String str, String str2, String str3, String str4, Map<String, ? extends Object> map, Locale locale, List<String> list) {
                str.getClass();
                this.emailAddress = str;
                this.inviteRedirectUrl = str2;
                this.inviteTemplateId = str3;
                this.name = str4;
                this.untrustedMetadata = map;
                this.locale = locale;
                this.roles = list;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public InviteParameters(String str) {
                this(str, null, null, null, null, null, null, 126, null);
                str.getClass();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class AuthParameters {
        public static final int $stable = 0;
        private final int sessionDurationMinutes;
        private final String token;

        public /* synthetic */ AuthParameters(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? StytchB2BClient.INSTANCE.getConfigurationManager$sdk_release().getOptions$sdk_release().getDefaultSessionDuration() : i);
        }

        public static /* synthetic */ AuthParameters copy$default(AuthParameters authParameters, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = authParameters.token;
            }
            if ((i2 & 2) != 0) {
                i = authParameters.sessionDurationMinutes;
            }
            return authParameters.copy(str, i);
        }

        public final String component1() {
            return this.token;
        }

        public final int component2() {
            return this.sessionDurationMinutes;
        }

        public final AuthParameters copy(String str, int i) {
            str.getClass();
            return new AuthParameters(str, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AuthParameters)) {
                return false;
            }
            AuthParameters authParameters = (AuthParameters) obj;
            return rg6.d(this.token, authParameters.token) && this.sessionDurationMinutes == authParameters.sessionDurationMinutes;
        }

        public final int getSessionDurationMinutes() {
            return this.sessionDurationMinutes;
        }

        public final String getToken() {
            return this.token;
        }

        public int hashCode() {
            return Integer.hashCode(this.sessionDurationMinutes) + (this.token.hashCode() * 31);
        }

        public String toString() {
            return oe9.k(this.sessionDurationMinutes, "AuthParameters(token=", this.token, ", sessionDurationMinutes=", ")");
        }

        public AuthParameters(String str, int i) {
            str.getClass();
            this.token = str;
            this.sessionDurationMinutes = i;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AuthParameters(String str) {
            this(str, 0, 2, null);
            str.getClass();
        }
    }
}
