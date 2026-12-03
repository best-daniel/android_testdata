package com.stytch.sdk.consumer.oauth;

import android.app.Activity;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.consumer.StytchClient;
import com.stytch.sdk.consumer.network.models.INativeOAuthData;
import com.stytch.sdk.consumer.network.models.OAuthAttachResponseData;
import com.stytch.sdk.consumer.network.models.OAuthData;
import defpackage.ch0;
import defpackage.g23;
import defpackage.jf3;
import defpackage.ksb;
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
    public static final class AttachParameters {
        public static final int $stable = 0;
        private final String provider;

        public AttachParameters(String str) {
            str.getClass();
            this.provider = str;
        }

        public static /* synthetic */ AttachParameters copy$default(AttachParameters attachParameters, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = attachParameters.provider;
            }
            return attachParameters.copy(str);
        }

        public final String component1() {
            return this.provider;
        }

        public final AttachParameters copy(String str) {
            str.getClass();
            return new AttachParameters(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AttachParameters) && rg6.d(this.provider, ((AttachParameters) obj).provider);
        }

        public final String getProvider() {
            return this.provider;
        }

        public int hashCode() {
            return this.provider.hashCode();
        }

        public String toString() {
            return oe9.m("AttachParameters(provider=", this.provider, ")");
        }
    }

    Object attach(AttachParameters attachParameters, jf3<? super StytchResult<OAuthAttachResponseData>> jf3Var);

    void attach(AttachParameters attachParameters, Function1 function1);

    CompletableFuture<StytchResult<OAuthAttachResponseData>> attachCompletable(AttachParameters attachParameters);

    Object authenticate(ThirdParty.AuthenticateParameters authenticateParameters, jf3<? super StytchResult<OAuthData>> jf3Var);

    void authenticate(ThirdParty.AuthenticateParameters authenticateParameters, Function1 function1);

    CompletableFuture<StytchResult<OAuthData>> authenticateCompletable(ThirdParty.AuthenticateParameters authenticateParameters);

    ThirdParty getAmazon();

    ThirdParty getApple();

    ThirdParty getBitbucket();

    ThirdParty getCoinbase();

    ThirdParty getDiscord();

    ThirdParty getFacebook();

    ThirdParty getFigma();

    ThirdParty getGithub();

    ThirdParty getGitlab();

    ThirdParty getGoogle();

    GoogleOneTap getGoogleOneTap();

    ThirdParty getLinkedin();

    ThirdParty getMicrosoft();

    ThirdParty getSalesforce();

    ThirdParty getSlack();

    ThirdParty getSnapchat();

    ThirdParty getTiktok();

    ThirdParty getTwitch();

    ThirdParty getTwitter();

    ThirdParty getYahoo();

    void setOAuthReceiverActivity(g23 g23Var);

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public interface ThirdParty {
        String getProviderName();

        Object getTokenForProvider(GetTokenForProviderParams getTokenForProviderParams, jf3<? super StytchResult<String>> jf3Var);

        void getTokenForProvider(GetTokenForProviderParams getTokenForProviderParams, Function1 function1);

        CompletableFuture<StytchResult<String>> getTokenForProviderCompletable(GetTokenForProviderParams getTokenForProviderParams);

        void start(StartParameters startParameters);

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class AuthenticateParameters {
            public static final int $stable = 0;
            private final int sessionDurationMinutes;
            private final String token;

            public /* synthetic */ AuthenticateParameters(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i2 & 2) != 0 ? oe9.g(StytchClient.INSTANCE) : i);
            }

            public static /* synthetic */ AuthenticateParameters copy$default(AuthenticateParameters authenticateParameters, String str, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = authenticateParameters.token;
                }
                if ((i2 & 2) != 0) {
                    i = authenticateParameters.sessionDurationMinutes;
                }
                return authenticateParameters.copy(str, i);
            }

            public final String component1() {
                return this.token;
            }

            public final int component2() {
                return this.sessionDurationMinutes;
            }

            public final AuthenticateParameters copy(String str, int i) {
                str.getClass();
                return new AuthenticateParameters(str, i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AuthenticateParameters)) {
                    return false;
                }
                AuthenticateParameters authenticateParameters = (AuthenticateParameters) obj;
                return rg6.d(this.token, authenticateParameters.token) && this.sessionDurationMinutes == authenticateParameters.sessionDurationMinutes;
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
                return oe9.k(this.sessionDurationMinutes, "AuthenticateParameters(token=", this.token, ", sessionDurationMinutes=", ")");
            }

            public AuthenticateParameters(String str, int i) {
                str.getClass();
                this.token = str;
                this.sessionDurationMinutes = i;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public AuthenticateParameters(String str) {
                this(str, 0, 2, null);
                str.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class GetTokenForProviderParams {
            public static final int $stable = 8;
            private final List<String> customScopes;
            private final String loginRedirectUrl;
            private final String oauthAttachToken;
            private final Map<String, String> providerParams;
            private final String signupRedirectUrl;

            public /* synthetic */ GetTokenForProviderParams(String str, String str2, List list, Map map, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : map, (i & 16) != 0 ? null : str3);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ GetTokenForProviderParams copy$default(GetTokenForProviderParams getTokenForProviderParams, String str, String str2, List list, Map map, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = getTokenForProviderParams.loginRedirectUrl;
                }
                if ((i & 2) != 0) {
                    str2 = getTokenForProviderParams.signupRedirectUrl;
                }
                if ((i & 4) != 0) {
                    list = getTokenForProviderParams.customScopes;
                }
                if ((i & 8) != 0) {
                    map = getTokenForProviderParams.providerParams;
                }
                if ((i & 16) != 0) {
                    str3 = getTokenForProviderParams.oauthAttachToken;
                }
                String str4 = str3;
                List list2 = list;
                return getTokenForProviderParams.copy(str, str2, list2, map, str4);
            }

            public final String component1() {
                return this.loginRedirectUrl;
            }

            public final String component2() {
                return this.signupRedirectUrl;
            }

            public final List<String> component3() {
                return this.customScopes;
            }

            public final Map<String, String> component4() {
                return this.providerParams;
            }

            public final String component5() {
                return this.oauthAttachToken;
            }

            public final GetTokenForProviderParams copy(String str, String str2, List<String> list, Map<String, String> map, String str3) {
                return new GetTokenForProviderParams(str, str2, list, map, str3);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof GetTokenForProviderParams)) {
                    return false;
                }
                GetTokenForProviderParams getTokenForProviderParams = (GetTokenForProviderParams) obj;
                return rg6.d(this.loginRedirectUrl, getTokenForProviderParams.loginRedirectUrl) && rg6.d(this.signupRedirectUrl, getTokenForProviderParams.signupRedirectUrl) && rg6.d(this.customScopes, getTokenForProviderParams.customScopes) && rg6.d(this.providerParams, getTokenForProviderParams.providerParams) && rg6.d(this.oauthAttachToken, getTokenForProviderParams.oauthAttachToken);
            }

            public final List<String> getCustomScopes() {
                return this.customScopes;
            }

            public final String getLoginRedirectUrl() {
                return this.loginRedirectUrl;
            }

            public final String getOauthAttachToken() {
                return this.oauthAttachToken;
            }

            public final Map<String, String> getProviderParams() {
                return this.providerParams;
            }

            public final String getSignupRedirectUrl() {
                return this.signupRedirectUrl;
            }

            public int hashCode() {
                String str = this.loginRedirectUrl;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.signupRedirectUrl;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                List<String> list = this.customScopes;
                int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
                Map<String, String> map = this.providerParams;
                int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
                String str3 = this.oauthAttachToken;
                return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
            }

            public String toString() {
                String str = this.loginRedirectUrl;
                String str2 = this.signupRedirectUrl;
                List<String> list = this.customScopes;
                Map<String, String> map = this.providerParams;
                String str3 = this.oauthAttachToken;
                StringBuilder sbO = ch0.o("GetTokenForProviderParams(loginRedirectUrl=", str, ", signupRedirectUrl=", str2, ", customScopes=");
                sbO.append(list);
                sbO.append(", providerParams=");
                sbO.append(map);
                sbO.append(", oauthAttachToken=");
                return ch0.l(sbO, str3, ")");
            }

            public GetTokenForProviderParams(String str) {
                this(str, null, null, null, null, 30, null);
            }

            public GetTokenForProviderParams(String str, String str2) {
                this(str, str2, null, null, null, 28, null);
            }

            public GetTokenForProviderParams(String str, String str2, List<String> list) {
                this(str, str2, list, null, null, 24, null);
            }

            public GetTokenForProviderParams(String str, String str2, List<String> list, Map<String, String> map) {
                this(str, str2, list, map, null, 16, null);
            }

            public GetTokenForProviderParams(String str, String str2, List<String> list, Map<String, String> map, String str3) {
                this.loginRedirectUrl = str;
                this.signupRedirectUrl = str2;
                this.customScopes = list;
                this.providerParams = map;
                this.oauthAttachToken = str3;
            }

            public GetTokenForProviderParams() {
                this(null, null, null, null, null, 31, null);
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
            private final String oauthAttachToken;
            private final Map<String, String> providerParams;
            private final String signupRedirectUrl;

            public /* synthetic */ StartParameters(Activity activity, int i, String str, String str2, List list, Map map, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(activity, i, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : list, (i2 & 32) != 0 ? null : map, (i2 & 64) != 0 ? null : str3);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ StartParameters copy$default(StartParameters startParameters, Activity activity, int i, String str, String str2, List list, Map map, String str3, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    activity = startParameters.context;
                }
                if ((i2 & 2) != 0) {
                    i = startParameters.oAuthRequestIdentifier;
                }
                if ((i2 & 4) != 0) {
                    str = startParameters.loginRedirectUrl;
                }
                if ((i2 & 8) != 0) {
                    str2 = startParameters.signupRedirectUrl;
                }
                if ((i2 & 16) != 0) {
                    list = startParameters.customScopes;
                }
                if ((i2 & 32) != 0) {
                    map = startParameters.providerParams;
                }
                if ((i2 & 64) != 0) {
                    str3 = startParameters.oauthAttachToken;
                }
                Map map2 = map;
                String str4 = str3;
                List list2 = list;
                String str5 = str;
                return startParameters.copy(activity, i, str5, str2, list2, map2, str4);
            }

            public final Activity component1() {
                return this.context;
            }

            public final int component2() {
                return this.oAuthRequestIdentifier;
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

            public final String component7() {
                return this.oauthAttachToken;
            }

            public final StartParameters copy(Activity activity, int i, String str, String str2, List<String> list, Map<String, String> map, String str3) {
                activity.getClass();
                return new StartParameters(activity, i, str, str2, list, map, str3);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof StartParameters)) {
                    return false;
                }
                StartParameters startParameters = (StartParameters) obj;
                return rg6.d(this.context, startParameters.context) && this.oAuthRequestIdentifier == startParameters.oAuthRequestIdentifier && rg6.d(this.loginRedirectUrl, startParameters.loginRedirectUrl) && rg6.d(this.signupRedirectUrl, startParameters.signupRedirectUrl) && rg6.d(this.customScopes, startParameters.customScopes) && rg6.d(this.providerParams, startParameters.providerParams) && rg6.d(this.oauthAttachToken, startParameters.oauthAttachToken);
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

            public final String getOauthAttachToken() {
                return this.oauthAttachToken;
            }

            public final Map<String, String> getProviderParams() {
                return this.providerParams;
            }

            public final String getSignupRedirectUrl() {
                return this.signupRedirectUrl;
            }

            public int hashCode() {
                int iC = px3.c(this.oAuthRequestIdentifier, this.context.hashCode() * 31, 31);
                String str = this.loginRedirectUrl;
                int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.signupRedirectUrl;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                List<String> list = this.customScopes;
                int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
                Map<String, String> map = this.providerParams;
                int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
                String str3 = this.oauthAttachToken;
                return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
            }

            public String toString() {
                Activity activity = this.context;
                int i = this.oAuthRequestIdentifier;
                String str = this.loginRedirectUrl;
                String str2 = this.signupRedirectUrl;
                List<String> list = this.customScopes;
                Map<String, String> map = this.providerParams;
                String str3 = this.oauthAttachToken;
                StringBuilder sb = new StringBuilder("StartParameters(context=");
                sb.append(activity);
                sb.append(", oAuthRequestIdentifier=");
                sb.append(i);
                sb.append(", loginRedirectUrl=");
                qq6.o(sb, str, ", signupRedirectUrl=", str2, ", customScopes=");
                sb.append(list);
                sb.append(", providerParams=");
                sb.append(map);
                sb.append(", oauthAttachToken=");
                return ch0.l(sb, str3, ")");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public StartParameters(Activity activity, int i, String str) {
                this(activity, i, str, null, null, null, null, 120, null);
                activity.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public StartParameters(Activity activity, int i, String str, String str2) {
                this(activity, i, str, str2, null, null, null, 112, null);
                activity.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public StartParameters(Activity activity, int i, String str, String str2, List<String> list) {
                this(activity, i, str, str2, list, null, null, 96, null);
                activity.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public StartParameters(Activity activity, int i, String str, String str2, List<String> list, Map<String, String> map) {
                this(activity, i, str, str2, list, map, null, 64, null);
                activity.getClass();
            }

            public StartParameters(Activity activity, int i, String str, String str2, List<String> list, Map<String, String> map, String str3) {
                activity.getClass();
                this.context = activity;
                this.oAuthRequestIdentifier = i;
                this.loginRedirectUrl = str;
                this.signupRedirectUrl = str2;
                this.customScopes = list;
                this.providerParams = map;
                this.oauthAttachToken = str3;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public StartParameters(Activity activity, int i) {
                this(activity, i, null, null, null, null, null, 124, null);
                activity.getClass();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public interface GoogleOneTap {
        void signOut(Activity activity);

        Object start(StartParameters startParameters, jf3<? super StytchResult<? extends INativeOAuthData>> jf3Var);

        void start(StartParameters startParameters, Function1 function1);

        CompletableFuture<StytchResult<INativeOAuthData>> startCompletable(StartParameters startParameters);

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class StartParameters {
            public static final int $stable = 8;
            private final boolean autoSelectEnabled;
            private final String clientId;
            private final Activity context;
            private final String oauthAttachToken;
            private final int sessionDurationMinutes;

            public /* synthetic */ StartParameters(Activity activity, String str, boolean z, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(activity, str, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? oe9.g(StytchClient.INSTANCE) : i, (i2 & 16) != 0 ? null : str2);
            }

            public static /* synthetic */ StartParameters copy$default(StartParameters startParameters, Activity activity, String str, boolean z, int i, String str2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    activity = startParameters.context;
                }
                if ((i2 & 2) != 0) {
                    str = startParameters.clientId;
                }
                if ((i2 & 4) != 0) {
                    z = startParameters.autoSelectEnabled;
                }
                if ((i2 & 8) != 0) {
                    i = startParameters.sessionDurationMinutes;
                }
                if ((i2 & 16) != 0) {
                    str2 = startParameters.oauthAttachToken;
                }
                String str3 = str2;
                boolean z2 = z;
                return startParameters.copy(activity, str, z2, i, str3);
            }

            public final Activity component1() {
                return this.context;
            }

            public final String component2() {
                return this.clientId;
            }

            public final boolean component3() {
                return this.autoSelectEnabled;
            }

            public final int component4() {
                return this.sessionDurationMinutes;
            }

            public final String component5() {
                return this.oauthAttachToken;
            }

            public final StartParameters copy(Activity activity, String str, boolean z, int i, String str2) {
                activity.getClass();
                str.getClass();
                return new StartParameters(activity, str, z, i, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof StartParameters)) {
                    return false;
                }
                StartParameters startParameters = (StartParameters) obj;
                return rg6.d(this.context, startParameters.context) && rg6.d(this.clientId, startParameters.clientId) && this.autoSelectEnabled == startParameters.autoSelectEnabled && this.sessionDurationMinutes == startParameters.sessionDurationMinutes && rg6.d(this.oauthAttachToken, startParameters.oauthAttachToken);
            }

            public final boolean getAutoSelectEnabled() {
                return this.autoSelectEnabled;
            }

            public final String getClientId() {
                return this.clientId;
            }

            public final Activity getContext() {
                return this.context;
            }

            public final String getOauthAttachToken() {
                return this.oauthAttachToken;
            }

            public final int getSessionDurationMinutes() {
                return this.sessionDurationMinutes;
            }

            public int hashCode() {
                int iC = px3.c(this.sessionDurationMinutes, ksb.i(ksb.h(this.context.hashCode() * 31, 31, this.clientId), 31, this.autoSelectEnabled), 31);
                String str = this.oauthAttachToken;
                return iC + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                Activity activity = this.context;
                String str = this.clientId;
                boolean z = this.autoSelectEnabled;
                int i = this.sessionDurationMinutes;
                String str2 = this.oauthAttachToken;
                StringBuilder sb = new StringBuilder("StartParameters(context=");
                sb.append(activity);
                sb.append(", clientId=");
                sb.append(str);
                sb.append(", autoSelectEnabled=");
                sb.append(z);
                sb.append(", sessionDurationMinutes=");
                sb.append(i);
                sb.append(", oauthAttachToken=");
                return ch0.l(sb, str2, ")");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public StartParameters(Activity activity, String str, boolean z) {
                this(activity, str, z, 0, null, 24, null);
                activity.getClass();
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public StartParameters(Activity activity, String str, boolean z, int i) {
                this(activity, str, z, i, null, 16, null);
                activity.getClass();
                str.getClass();
            }

            public StartParameters(Activity activity, String str, boolean z, int i, String str2) {
                activity.getClass();
                str.getClass();
                this.context = activity;
                this.clientId = str;
                this.autoSelectEnabled = z;
                this.sessionDurationMinutes = i;
                this.oauthAttachToken = str2;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public StartParameters(Activity activity, String str) {
                this(activity, str, false, 0, null, 28, null);
                activity.getClass();
                str.getClass();
            }
        }
    }
}
