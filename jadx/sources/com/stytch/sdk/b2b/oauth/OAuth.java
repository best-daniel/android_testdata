package com.stytch.sdk.b2b.oauth;

import android.app.Activity;
import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.network.models.DiscoveryAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.OAuthAuthenticateResponseData;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.common.network.models.Locale;
import defpackage.ch0;
import defpackage.g23;
import defpackage.jf3;
import defpackage.oe9;
import defpackage.px3;
import defpackage.qq6;
import defpackage.rg6;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface OAuth {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public interface Discovery {

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class DiscoveryAuthenticateParameters {
            public static final int $stable = 0;
            private final String discoveryOauthToken;

            public DiscoveryAuthenticateParameters(String str) {
                str.getClass();
                this.discoveryOauthToken = str;
            }

            public static /* synthetic */ DiscoveryAuthenticateParameters copy$default(DiscoveryAuthenticateParameters discoveryAuthenticateParameters, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = discoveryAuthenticateParameters.discoveryOauthToken;
                }
                return discoveryAuthenticateParameters.copy(str);
            }

            public final String component1() {
                return this.discoveryOauthToken;
            }

            public final DiscoveryAuthenticateParameters copy(String str) {
                str.getClass();
                return new DiscoveryAuthenticateParameters(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof DiscoveryAuthenticateParameters) && rg6.d(this.discoveryOauthToken, ((DiscoveryAuthenticateParameters) obj).discoveryOauthToken);
            }

            public final String getDiscoveryOauthToken() {
                return this.discoveryOauthToken;
            }

            public int hashCode() {
                return this.discoveryOauthToken.hashCode();
            }

            public String toString() {
                return oe9.m("DiscoveryAuthenticateParameters(discoveryOauthToken=", this.discoveryOauthToken, ")");
            }
        }

        Object authenticate(DiscoveryAuthenticateParameters discoveryAuthenticateParameters, jf3<? super StytchResult<DiscoveryAuthenticateResponseData>> jf3Var);

        void authenticate(DiscoveryAuthenticateParameters discoveryAuthenticateParameters, Function1 function1);

        CompletableFuture<StytchResult<DiscoveryAuthenticateResponseData>> authenticateCompletable(DiscoveryAuthenticateParameters discoveryAuthenticateParameters);
    }

    Object authenticate(AuthenticateParameters authenticateParameters, jf3<? super StytchResult<OAuthAuthenticateResponseData>> jf3Var);

    void authenticate(AuthenticateParameters authenticateParameters, Function1 function1);

    CompletableFuture<StytchResult<OAuthAuthenticateResponseData>> authenticateCompletable(AuthenticateParameters authenticateParameters);

    Discovery getDiscovery();

    Provider getGithub();

    Provider getGoogle();

    Provider getHubspot();

    Provider getMicrosoft();

    Provider getSlack();

    void setOAuthReceiverActivity(g23 g23Var);

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public interface ProviderDiscovery {
        Object getTokenForProvider(GetTokenForProviderParams getTokenForProviderParams, jf3<? super StytchResult<String>> jf3Var);

        void getTokenForProvider(GetTokenForProviderParams getTokenForProviderParams, Function1 function1);

        CompletableFuture<StytchResult<String>> getTokenForProviderCompletable(GetTokenForProviderParams getTokenForProviderParams);

        void start(DiscoveryStartParameters discoveryStartParameters);

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class DiscoveryStartParameters {
            public static final int $stable = 8;
            private final Activity context;
            private final List<String> customScopes;
            private final String discoveryRedirectUrl;
            private final int oAuthRequestIdentifier;
            private final Map<String, String> providerParams;

            public /* synthetic */ DiscoveryStartParameters(Activity activity, int i, String str, List list, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(activity, i, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : list, (i2 & 16) != 0 ? null : map);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ DiscoveryStartParameters copy$default(DiscoveryStartParameters discoveryStartParameters, Activity activity, int i, String str, List list, Map map, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    activity = discoveryStartParameters.context;
                }
                if ((i2 & 2) != 0) {
                    i = discoveryStartParameters.oAuthRequestIdentifier;
                }
                if ((i2 & 4) != 0) {
                    str = discoveryStartParameters.discoveryRedirectUrl;
                }
                if ((i2 & 8) != 0) {
                    list = discoveryStartParameters.customScopes;
                }
                if ((i2 & 16) != 0) {
                    map = discoveryStartParameters.providerParams;
                }
                Map map2 = map;
                String str2 = str;
                return discoveryStartParameters.copy(activity, i, str2, list, map2);
            }

            public final Activity component1() {
                return this.context;
            }

            public final int component2() {
                return this.oAuthRequestIdentifier;
            }

            public final String component3() {
                return this.discoveryRedirectUrl;
            }

            public final List<String> component4() {
                return this.customScopes;
            }

            public final Map<String, String> component5() {
                return this.providerParams;
            }

            public final DiscoveryStartParameters copy(Activity activity, int i, String str, List<String> list, Map<String, String> map) {
                activity.getClass();
                return new DiscoveryStartParameters(activity, i, str, list, map);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof DiscoveryStartParameters)) {
                    return false;
                }
                DiscoveryStartParameters discoveryStartParameters = (DiscoveryStartParameters) obj;
                return rg6.d(this.context, discoveryStartParameters.context) && this.oAuthRequestIdentifier == discoveryStartParameters.oAuthRequestIdentifier && rg6.d(this.discoveryRedirectUrl, discoveryStartParameters.discoveryRedirectUrl) && rg6.d(this.customScopes, discoveryStartParameters.customScopes) && rg6.d(this.providerParams, discoveryStartParameters.providerParams);
            }

            public final Activity getContext() {
                return this.context;
            }

            public final List<String> getCustomScopes() {
                return this.customScopes;
            }

            public final String getDiscoveryRedirectUrl() {
                return this.discoveryRedirectUrl;
            }

            public final int getOAuthRequestIdentifier() {
                return this.oAuthRequestIdentifier;
            }

            public final Map<String, String> getProviderParams() {
                return this.providerParams;
            }

            public int hashCode() {
                int iC = px3.c(this.oAuthRequestIdentifier, this.context.hashCode() * 31, 31);
                String str = this.discoveryRedirectUrl;
                int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
                List<String> list = this.customScopes;
                int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
                Map<String, String> map = this.providerParams;
                return iHashCode2 + (map != null ? map.hashCode() : 0);
            }

            public String toString() {
                return "DiscoveryStartParameters(context=" + this.context + ", oAuthRequestIdentifier=" + this.oAuthRequestIdentifier + ", discoveryRedirectUrl=" + this.discoveryRedirectUrl + ", customScopes=" + this.customScopes + ", providerParams=" + this.providerParams + ")";
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public DiscoveryStartParameters(Activity activity, int i, String str) {
                this(activity, i, str, null, null, 24, null);
                activity.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public DiscoveryStartParameters(Activity activity, int i, String str, List<String> list) {
                this(activity, i, str, list, null, 16, null);
                activity.getClass();
            }

            public DiscoveryStartParameters(Activity activity, int i, String str, List<String> list, Map<String, String> map) {
                activity.getClass();
                this.context = activity;
                this.oAuthRequestIdentifier = i;
                this.discoveryRedirectUrl = str;
                this.customScopes = list;
                this.providerParams = map;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public DiscoveryStartParameters(Activity activity, int i) {
                this(activity, i, null, null, null, 28, null);
                activity.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class GetTokenForProviderParams {
            public static final int $stable = 8;
            private final List<String> customScopes;
            private final String discoveryRedirectUrl;
            private final Map<String, String> providerParams;

            public /* synthetic */ GetTokenForProviderParams(String str, List list, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : map);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ GetTokenForProviderParams copy$default(GetTokenForProviderParams getTokenForProviderParams, String str, List list, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = getTokenForProviderParams.discoveryRedirectUrl;
                }
                if ((i & 2) != 0) {
                    list = getTokenForProviderParams.customScopes;
                }
                if ((i & 4) != 0) {
                    map = getTokenForProviderParams.providerParams;
                }
                return getTokenForProviderParams.copy(str, list, map);
            }

            public final String component1() {
                return this.discoveryRedirectUrl;
            }

            public final List<String> component2() {
                return this.customScopes;
            }

            public final Map<String, String> component3() {
                return this.providerParams;
            }

            public final GetTokenForProviderParams copy(String str, List<String> list, Map<String, String> map) {
                return new GetTokenForProviderParams(str, list, map);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof GetTokenForProviderParams)) {
                    return false;
                }
                GetTokenForProviderParams getTokenForProviderParams = (GetTokenForProviderParams) obj;
                return rg6.d(this.discoveryRedirectUrl, getTokenForProviderParams.discoveryRedirectUrl) && rg6.d(this.customScopes, getTokenForProviderParams.customScopes) && rg6.d(this.providerParams, getTokenForProviderParams.providerParams);
            }

            public final List<String> getCustomScopes() {
                return this.customScopes;
            }

            public final String getDiscoveryRedirectUrl() {
                return this.discoveryRedirectUrl;
            }

            public final Map<String, String> getProviderParams() {
                return this.providerParams;
            }

            public int hashCode() {
                String str = this.discoveryRedirectUrl;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                List<String> list = this.customScopes;
                int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
                Map<String, String> map = this.providerParams;
                return iHashCode2 + (map != null ? map.hashCode() : 0);
            }

            public String toString() {
                return "GetTokenForProviderParams(discoveryRedirectUrl=" + this.discoveryRedirectUrl + ", customScopes=" + this.customScopes + ", providerParams=" + this.providerParams + ")";
            }

            public GetTokenForProviderParams(String str) {
                this(str, null, null, 6, null);
            }

            public GetTokenForProviderParams(String str, List<String> list) {
                this(str, list, null, 4, null);
            }

            public GetTokenForProviderParams(String str, List<String> list, Map<String, String> map) {
                this.discoveryRedirectUrl = str;
                this.customScopes = list;
                this.providerParams = map;
            }

            public GetTokenForProviderParams() {
                this(null, null, null, 7, null);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class AuthenticateParameters {
        public static final int $stable = 0;
        private final Locale locale;
        private final String oauthToken;
        private final int sessionDurationMinutes;

        public /* synthetic */ AuthenticateParameters(String str, Locale locale, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : locale, (i2 & 4) != 0 ? StytchB2BClient.INSTANCE.getConfigurationManager$sdk_release().getOptions$sdk_release().getDefaultSessionDuration() : i);
        }

        public static /* synthetic */ AuthenticateParameters copy$default(AuthenticateParameters authenticateParameters, String str, Locale locale, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = authenticateParameters.oauthToken;
            }
            if ((i2 & 2) != 0) {
                locale = authenticateParameters.locale;
            }
            if ((i2 & 4) != 0) {
                i = authenticateParameters.sessionDurationMinutes;
            }
            return authenticateParameters.copy(str, locale, i);
        }

        public final String component1() {
            return this.oauthToken;
        }

        public final Locale component2() {
            return this.locale;
        }

        public final int component3() {
            return this.sessionDurationMinutes;
        }

        public final AuthenticateParameters copy(String str, Locale locale, int i) {
            str.getClass();
            return new AuthenticateParameters(str, locale, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AuthenticateParameters)) {
                return false;
            }
            AuthenticateParameters authenticateParameters = (AuthenticateParameters) obj;
            return rg6.d(this.oauthToken, authenticateParameters.oauthToken) && this.locale == authenticateParameters.locale && this.sessionDurationMinutes == authenticateParameters.sessionDurationMinutes;
        }

        public final Locale getLocale() {
            return this.locale;
        }

        public final String getOauthToken() {
            return this.oauthToken;
        }

        public final int getSessionDurationMinutes() {
            return this.sessionDurationMinutes;
        }

        public int hashCode() {
            int iHashCode = this.oauthToken.hashCode() * 31;
            Locale locale = this.locale;
            return Integer.hashCode(this.sessionDurationMinutes) + ((iHashCode + (locale == null ? 0 : locale.hashCode())) * 31);
        }

        public String toString() {
            String str = this.oauthToken;
            Locale locale = this.locale;
            int i = this.sessionDurationMinutes;
            StringBuilder sb = new StringBuilder("AuthenticateParameters(oauthToken=");
            sb.append(str);
            sb.append(", locale=");
            sb.append(locale);
            sb.append(", sessionDurationMinutes=");
            return ch0.h(i, ")", sb);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AuthenticateParameters(String str, Locale locale) {
            this(str, locale, 0, 4, null);
            str.getClass();
        }

        public AuthenticateParameters(String str, Locale locale, int i) {
            str.getClass();
            this.oauthToken = str;
            this.locale = locale;
            this.sessionDurationMinutes = i;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AuthenticateParameters(String str) {
            this(str, null, 0, 6, null);
            str.getClass();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public interface Provider {
        ProviderDiscovery getDiscovery();

        Object getTokenForProvider(GetTokenForProviderParams getTokenForProviderParams, jf3<? super StytchResult<String>> jf3Var);

        void getTokenForProvider(GetTokenForProviderParams getTokenForProviderParams, Function1 function1);

        CompletableFuture<StytchResult<String>> getTokenForProviderCompletable(GetTokenForProviderParams getTokenForProviderParams);

        void start(StartParameters startParameters);

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class GetTokenForProviderParams {
            public static final int $stable = 8;
            private final List<String> customScopes;
            private final String loginRedirectUrl;
            private final String organizationId;
            private final String organizationSlug;
            private final Map<String, String> providerParams;
            private final String signupRedirectUrl;

            public /* synthetic */ GetTokenForProviderParams(String str, String str2, String str3, String str4, List list, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : list, (i & 32) != 0 ? null : map);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ GetTokenForProviderParams copy$default(GetTokenForProviderParams getTokenForProviderParams, String str, String str2, String str3, String str4, List list, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = getTokenForProviderParams.organizationId;
                }
                if ((i & 2) != 0) {
                    str2 = getTokenForProviderParams.organizationSlug;
                }
                if ((i & 4) != 0) {
                    str3 = getTokenForProviderParams.loginRedirectUrl;
                }
                if ((i & 8) != 0) {
                    str4 = getTokenForProviderParams.signupRedirectUrl;
                }
                if ((i & 16) != 0) {
                    list = getTokenForProviderParams.customScopes;
                }
                if ((i & 32) != 0) {
                    map = getTokenForProviderParams.providerParams;
                }
                List list2 = list;
                Map map2 = map;
                return getTokenForProviderParams.copy(str, str2, str3, str4, list2, map2);
            }

            public final String component1() {
                return this.organizationId;
            }

            public final String component2() {
                return this.organizationSlug;
            }

            public final String component3() {
                return this.loginRedirectUrl;
            }

            public final String component4() {
                return this.signupRedirectUrl;
            }

            public final List<String> component5() {
                return this.customScopes;
            }

            public final Map<String, String> component6() {
                return this.providerParams;
            }

            public final GetTokenForProviderParams copy(String str, String str2, String str3, String str4, List<String> list, Map<String, String> map) {
                return new GetTokenForProviderParams(str, str2, str3, str4, list, map);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof GetTokenForProviderParams)) {
                    return false;
                }
                GetTokenForProviderParams getTokenForProviderParams = (GetTokenForProviderParams) obj;
                return rg6.d(this.organizationId, getTokenForProviderParams.organizationId) && rg6.d(this.organizationSlug, getTokenForProviderParams.organizationSlug) && rg6.d(this.loginRedirectUrl, getTokenForProviderParams.loginRedirectUrl) && rg6.d(this.signupRedirectUrl, getTokenForProviderParams.signupRedirectUrl) && rg6.d(this.customScopes, getTokenForProviderParams.customScopes) && rg6.d(this.providerParams, getTokenForProviderParams.providerParams);
            }

            public final List<String> getCustomScopes() {
                return this.customScopes;
            }

            public final String getLoginRedirectUrl() {
                return this.loginRedirectUrl;
            }

            public final String getOrganizationId() {
                return this.organizationId;
            }

            public final String getOrganizationSlug() {
                return this.organizationSlug;
            }

            public final Map<String, String> getProviderParams() {
                return this.providerParams;
            }

            public final String getSignupRedirectUrl() {
                return this.signupRedirectUrl;
            }

            public int hashCode() {
                String str = this.organizationId;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.organizationSlug;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.loginRedirectUrl;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.signupRedirectUrl;
                int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                List<String> list = this.customScopes;
                int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
                Map<String, String> map = this.providerParams;
                return iHashCode5 + (map != null ? map.hashCode() : 0);
            }

            public String toString() {
                String str = this.organizationId;
                String str2 = this.organizationSlug;
                String str3 = this.loginRedirectUrl;
                String str4 = this.signupRedirectUrl;
                List<String> list = this.customScopes;
                Map<String, String> map = this.providerParams;
                StringBuilder sbO = ch0.o("GetTokenForProviderParams(organizationId=", str, ", organizationSlug=", str2, ", loginRedirectUrl=");
                qq6.o(sbO, str3, ", signupRedirectUrl=", str4, ", customScopes=");
                sbO.append(list);
                sbO.append(", providerParams=");
                sbO.append(map);
                sbO.append(")");
                return sbO.toString();
            }

            public GetTokenForProviderParams(String str) {
                this(str, null, null, null, null, null, 62, null);
            }

            public GetTokenForProviderParams(String str, String str2) {
                this(str, str2, null, null, null, null, 60, null);
            }

            public GetTokenForProviderParams(String str, String str2, String str3) {
                this(str, str2, str3, null, null, null, 56, null);
            }

            public GetTokenForProviderParams(String str, String str2, String str3, String str4) {
                this(str, str2, str3, str4, null, null, 48, null);
            }

            public GetTokenForProviderParams(String str, String str2, String str3, String str4, List<String> list) {
                this(str, str2, str3, str4, list, null, 32, null);
            }

            public GetTokenForProviderParams(String str, String str2, String str3, String str4, List<String> list, Map<String, String> map) {
                this.organizationId = str;
                this.organizationSlug = str2;
                this.loginRedirectUrl = str3;
                this.signupRedirectUrl = str4;
                this.customScopes = list;
                this.providerParams = map;
            }

            public GetTokenForProviderParams() {
                this(null, null, null, null, null, null, 63, null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class StartParameters {
            public static final int $stable = 8;
            private final Activity context;
            private final List<String> customScopes;
            private final String loginRedirectUrl;
            private final int oAuthRequestIdentifier;
            private final String organizationId;
            private final String organizationSlug;
            private final Map<String, String> providerParams;
            private final String signupRedirectUrl;

            public /* synthetic */ StartParameters(Activity activity, int i, String str, String str2, String str3, String str4, List list, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(activity, i, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : str3, (i2 & 32) != 0 ? null : str4, (i2 & 64) != 0 ? null : list, (i2 & 128) != 0 ? null : map);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ StartParameters copy$default(StartParameters startParameters, Activity activity, int i, String str, String str2, String str3, String str4, List list, Map map, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    activity = startParameters.context;
                }
                if ((i2 & 2) != 0) {
                    i = startParameters.oAuthRequestIdentifier;
                }
                if ((i2 & 4) != 0) {
                    str = startParameters.organizationId;
                }
                if ((i2 & 8) != 0) {
                    str2 = startParameters.organizationSlug;
                }
                if ((i2 & 16) != 0) {
                    str3 = startParameters.loginRedirectUrl;
                }
                if ((i2 & 32) != 0) {
                    str4 = startParameters.signupRedirectUrl;
                }
                if ((i2 & 64) != 0) {
                    list = startParameters.customScopes;
                }
                if ((i2 & 128) != 0) {
                    map = startParameters.providerParams;
                }
                List list2 = list;
                Map map2 = map;
                String str5 = str3;
                String str6 = str4;
                return startParameters.copy(activity, i, str, str2, str5, str6, list2, map2);
            }

            public final Activity component1() {
                return this.context;
            }

            public final int component2() {
                return this.oAuthRequestIdentifier;
            }

            public final String component3() {
                return this.organizationId;
            }

            public final String component4() {
                return this.organizationSlug;
            }

            public final String component5() {
                return this.loginRedirectUrl;
            }

            public final String component6() {
                return this.signupRedirectUrl;
            }

            public final List<String> component7() {
                return this.customScopes;
            }

            public final Map<String, String> component8() {
                return this.providerParams;
            }

            public final StartParameters copy(Activity activity, int i, String str, String str2, String str3, String str4, List<String> list, Map<String, String> map) {
                activity.getClass();
                return new StartParameters(activity, i, str, str2, str3, str4, list, map);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof StartParameters)) {
                    return false;
                }
                StartParameters startParameters = (StartParameters) obj;
                return rg6.d(this.context, startParameters.context) && this.oAuthRequestIdentifier == startParameters.oAuthRequestIdentifier && rg6.d(this.organizationId, startParameters.organizationId) && rg6.d(this.organizationSlug, startParameters.organizationSlug) && rg6.d(this.loginRedirectUrl, startParameters.loginRedirectUrl) && rg6.d(this.signupRedirectUrl, startParameters.signupRedirectUrl) && rg6.d(this.customScopes, startParameters.customScopes) && rg6.d(this.providerParams, startParameters.providerParams);
            }

            public final Activity getContext() {
                return this.context;
            }

            public final List<String> getCustomScopes() {
                return this.customScopes;
            }

            public final String getLoginRedirectUrl() {
                return this.loginRedirectUrl;
            }

            public final int getOAuthRequestIdentifier() {
                return this.oAuthRequestIdentifier;
            }

            public final String getOrganizationId() {
                return this.organizationId;
            }

            public final String getOrganizationSlug() {
                return this.organizationSlug;
            }

            public final Map<String, String> getProviderParams() {
                return this.providerParams;
            }

            public final String getSignupRedirectUrl() {
                return this.signupRedirectUrl;
            }

            public int hashCode() {
                int iC = px3.c(this.oAuthRequestIdentifier, this.context.hashCode() * 31, 31);
                String str = this.organizationId;
                int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.organizationSlug;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.loginRedirectUrl;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.signupRedirectUrl;
                int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                List<String> list = this.customScopes;
                int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
                Map<String, String> map = this.providerParams;
                return iHashCode5 + (map != null ? map.hashCode() : 0);
            }

            public String toString() {
                Activity activity = this.context;
                int i = this.oAuthRequestIdentifier;
                String str = this.organizationId;
                String str2 = this.organizationSlug;
                String str3 = this.loginRedirectUrl;
                String str4 = this.signupRedirectUrl;
                List<String> list = this.customScopes;
                Map<String, String> map = this.providerParams;
                StringBuilder sb = new StringBuilder("StartParameters(context=");
                sb.append(activity);
                sb.append(", oAuthRequestIdentifier=");
                sb.append(i);
                sb.append(", organizationId=");
                qq6.o(sb, str, ", organizationSlug=", str2, ", loginRedirectUrl=");
                qq6.o(sb, str3, ", signupRedirectUrl=", str4, ", customScopes=");
                sb.append(list);
                sb.append(", providerParams=");
                sb.append(map);
                sb.append(")");
                return sb.toString();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public StartParameters(Activity activity, int i, String str) {
                this(activity, i, str, null, null, null, null, null, 248, null);
                activity.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public StartParameters(Activity activity, int i, String str, String str2) {
                this(activity, i, str, str2, null, null, null, null, 240, null);
                activity.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public StartParameters(Activity activity, int i, String str, String str2, String str3) {
                this(activity, i, str, str2, str3, null, null, null, 224, null);
                activity.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public StartParameters(Activity activity, int i, String str, String str2, String str3, String str4) {
                this(activity, i, str, str2, str3, str4, null, null, 192, null);
                activity.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public StartParameters(Activity activity, int i, String str, String str2, String str3, String str4, List<String> list) {
                this(activity, i, str, str2, str3, str4, list, null, 128, null);
                activity.getClass();
            }

            public StartParameters(Activity activity, int i, String str, String str2, String str3, String str4, List<String> list, Map<String, String> map) {
                activity.getClass();
                this.context = activity;
                this.oAuthRequestIdentifier = i;
                this.organizationId = str;
                this.organizationSlug = str2;
                this.loginRedirectUrl = str3;
                this.signupRedirectUrl = str4;
                this.customScopes = list;
                this.providerParams = map;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public StartParameters(Activity activity, int i) {
                this(activity, i, null, null, null, null, null, null, 252, null);
                activity.getClass();
            }
        }
    }
}
