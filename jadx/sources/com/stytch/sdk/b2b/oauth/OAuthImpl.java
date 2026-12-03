package com.stytch.sdk.b2b.oauth;

import android.content.Intent;
import android.net.Uri;
import com.stytch.sdk.b2b.B2BAuthMethod;
import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.extensions.StytchResultExtKt;
import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.b2b.network.models.DiscoveryAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.OAuthAuthenticateResponseData;
import com.stytch.sdk.b2b.sessions.B2BSessionStorage;
import com.stytch.sdk.common.EndpointOptions;
import com.stytch.sdk.common.PKCECodePair;
import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.errors.NoActivityProvided;
import com.stytch.sdk.common.errors.StytchMissingPKCEError;
import com.stytch.sdk.common.events.Events;
import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.common.pkcePairManager.PKCEPairManager;
import com.stytch.sdk.common.sso.ProvidedReceiverManager;
import com.stytch.sdk.common.sso.SSOManagerActivity;
import com.stytch.sdk.common.utils.GetApiUrlKt;
import com.stytch.sdk.common.utils.URIHelpersKt;
import defpackage.bb5;
import defpackage.g23;
import defpackage.iic;
import defpackage.jf3;
import defpackage.ji1;
import defpackage.jq7;
import defpackage.kq3;
import defpackage.kxe;
import defpackage.lh3;
import defpackage.lr8;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.wye;
import defpackage.x09;
import defpackage.x21;
import defpackage.xb;
import defpackage.xh3;
import defpackage.zh3;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class OAuthImpl implements OAuth {
    public static final int $stable = 8;
    private final StytchB2BApi.OAuth api;
    private final OAuth.Discovery discovery;
    private final StytchDispatchers dispatchers;
    private final xh3 externalScope;
    private final OAuth.Provider github;
    private final OAuth.Provider google;
    private final OAuth.Provider hubspot;
    private final OAuth.Provider microsoft;
    private final PKCEPairManager pkcePairManager;
    private final ProvidedReceiverManager providedReceiverManager;
    private final B2BSessionStorage sessionStorage;
    private final OAuth.Provider slack;

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.oauth.OAuthImpl$authenticate$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.oauth.OAuthImpl$authenticate$2", f = "OAuthImpl.kt", l = {60}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        final /* synthetic */ OAuth.AuthenticateParameters $parameters;
        final /* synthetic */ String $pkce;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(OAuth.AuthenticateParameters authenticateParameters, String str, jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authenticateParameters;
            this.$pkce = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return OAuthImpl.this.new AnonymousClass2(this.$parameters, this.$pkce, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<OAuthAuthenticateResponseData>> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            AnonymousClass2 anonymousClass2;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchB2BApi.OAuth oAuth = OAuthImpl.this.api;
                String oauthToken = this.$parameters.getOauthToken();
                Locale locale = this.$parameters.getLocale();
                int sessionDurationMinutes = this.$parameters.getSessionDurationMinutes();
                String str = this.$pkce;
                String intermediateSessionToken = OAuthImpl.this.sessionStorage.getIntermediateSessionToken();
                this.label = 1;
                anonymousClass2 = this;
                obj = oAuth.authenticate(oauthToken, locale, sessionDurationMinutes, str, intermediateSessionToken, anonymousClass2);
                zh3 zh3Var = zh3.a;
                if (obj == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                anonymousClass2 = this;
            }
            OAuthImpl oAuthImpl = OAuthImpl.this;
            StytchResult stytchResult = (StytchResult) obj;
            oAuthImpl.pkcePairManager.clearPKCECodePair();
            if (stytchResult instanceof StytchResult.Success) {
                Events.DefaultImpls.logEvent$default(StytchB2BClient.INSTANCE.getEvents$sdk_release(), "b2b_oauth_success", null, null, 6, null);
            } else {
                if (!(stytchResult instanceof StytchResult.Error)) {
                    x21.d();
                    return null;
                }
                StytchB2BClient.INSTANCE.getEvents$sdk_release().logEvent("b2b_oauth_failure", null, ((StytchResult.Error) stytchResult).getException());
            }
            oAuthImpl.sessionStorage.setLastAuthMethodUsed$sdk_release(B2BAuthMethod.OAUTH);
            StytchResultExtKt.launchSessionUpdater(stytchResult, oAuthImpl.dispatchers, oAuthImpl.sessionStorage);
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.oauth.OAuthImpl$authenticate$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.oauth.OAuthImpl$authenticate$3", f = "OAuthImpl.kt", l = {88}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ OAuth.AuthenticateParameters $parameters;
        Object L$0;
        int label;
        final /* synthetic */ OAuthImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Function1 function1, OAuthImpl oAuthImpl, OAuth.AuthenticateParameters authenticateParameters, jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = oAuthImpl;
            this.$parameters = authenticateParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new AnonymousClass3(this.$callback, this.this$0, this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass3) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Function1 function2 = this.$callback;
                OAuthImpl oAuthImpl = this.this$0;
                OAuth.AuthenticateParameters authenticateParameters = this.$parameters;
                this.L$0 = function2;
                this.label = 1;
                Object objAuthenticate = oAuthImpl.authenticate(authenticateParameters, this);
                zh3 zh3Var = zh3.a;
                if (objAuthenticate == zh3Var) {
                    return zh3Var;
                }
                obj = objAuthenticate;
                function1 = function2;
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                function1 = (Function1) this.L$0;
                mwc.g(obj);
            }
            function1.invoke(obj);
            return iic.a;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.oauth.OAuthImpl$authenticateCompletable$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.oauth.OAuthImpl$authenticateCompletable$1", f = "OAuthImpl.kt", l = {97}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ OAuth.AuthenticateParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OAuth.AuthenticateParameters authenticateParameters, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authenticateParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return OAuthImpl.this.new AnonymousClass1(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<OAuthAuthenticateResponseData>> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            OAuthImpl oAuthImpl = OAuthImpl.this;
            OAuth.AuthenticateParameters authenticateParameters = this.$parameters;
            this.label = 1;
            Object objAuthenticate = oAuthImpl.authenticate(authenticateParameters, this);
            zh3 zh3Var = zh3.a;
            return objAuthenticate == zh3Var ? zh3Var : objAuthenticate;
        }
    }

    public OAuthImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, B2BSessionStorage b2BSessionStorage, StytchB2BApi.OAuth oAuth, PKCEPairManager pKCEPairManager, ProvidedReceiverManager providedReceiverManager) {
        xh3Var.getClass();
        stytchDispatchers.getClass();
        b2BSessionStorage.getClass();
        oAuth.getClass();
        pKCEPairManager.getClass();
        providedReceiverManager.getClass();
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.sessionStorage = b2BSessionStorage;
        this.api = oAuth;
        this.pkcePairManager = pKCEPairManager;
        this.providedReceiverManager = providedReceiverManager;
        this.google = new ProviderImpl(this, "google", new OAuthImpl$google$1(providedReceiverManager));
        this.microsoft = new ProviderImpl(this, "microsoft", new OAuthImpl$microsoft$1(providedReceiverManager));
        this.hubspot = new ProviderImpl(this, "hubspot", new OAuthImpl$hubspot$1(providedReceiverManager));
        this.slack = new ProviderImpl(this, "slack", new OAuthImpl$slack$1(providedReceiverManager));
        this.github = new ProviderImpl(this, "github", new OAuthImpl$github$1(providedReceiverManager));
        this.discovery = new DiscoveryImpl();
    }

    @Override // com.stytch.sdk.b2b.oauth.OAuth
    public Object authenticate(OAuth.AuthenticateParameters authenticateParameters, jf3<? super StytchResult<OAuthAuthenticateResponseData>> jf3Var) {
        String codeVerifier;
        PKCECodePair pKCECodePair = this.pkcePairManager.getPKCECodePair();
        if (pKCECodePair != null && (codeVerifier = pKCECodePair.getCodeVerifier()) != null) {
            return wye.g(this.dispatchers.getIo(), new AnonymousClass2(authenticateParameters, codeVerifier, null), jf3Var);
        }
        StytchB2BClient.INSTANCE.getEvents$sdk_release().logEvent("b2b_oauth_failure", null, new StytchMissingPKCEError(null));
        return new StytchResult.Error(new StytchMissingPKCEError(null));
    }

    @Override // com.stytch.sdk.b2b.oauth.OAuth
    public CompletableFuture<StytchResult<OAuthAuthenticateResponseData>> authenticateCompletable(OAuth.AuthenticateParameters authenticateParameters) {
        authenticateParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new AnonymousClass1(authenticateParameters, null), 3));
    }

    @Override // com.stytch.sdk.b2b.oauth.OAuth
    public OAuth.Discovery getDiscovery() {
        return this.discovery;
    }

    @Override // com.stytch.sdk.b2b.oauth.OAuth
    public OAuth.Provider getGithub() {
        return this.github;
    }

    @Override // com.stytch.sdk.b2b.oauth.OAuth
    public OAuth.Provider getGoogle() {
        return this.google;
    }

    @Override // com.stytch.sdk.b2b.oauth.OAuth
    public OAuth.Provider getHubspot() {
        return this.hubspot;
    }

    @Override // com.stytch.sdk.b2b.oauth.OAuth
    public OAuth.Provider getMicrosoft() {
        return this.microsoft;
    }

    @Override // com.stytch.sdk.b2b.oauth.OAuth
    public OAuth.Provider getSlack() {
        return this.slack;
    }

    @Override // com.stytch.sdk.b2b.oauth.OAuth
    public void setOAuthReceiverActivity(g23 g23Var) {
        ProvidedReceiverManager.INSTANCE.configureReceiver$sdk_release(g23Var);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public final class DiscoveryImpl implements OAuth.Discovery {
        public DiscoveryImpl() {
        }

        @Override // com.stytch.sdk.b2b.oauth.OAuth.Discovery
        public void authenticate(OAuth.Discovery.DiscoveryAuthenticateParameters discoveryAuthenticateParameters, Function1 function1) {
            discoveryAuthenticateParameters.getClass();
            function1.getClass();
            wye.e(OAuthImpl.this.externalScope, OAuthImpl.this.dispatchers.getUi(), null, new OAuthImpl$DiscoveryImpl$authenticate$3(function1, this, discoveryAuthenticateParameters, null), 2);
        }

        @Override // com.stytch.sdk.b2b.oauth.OAuth.Discovery
        public CompletableFuture<StytchResult<DiscoveryAuthenticateResponseData>> authenticateCompletable(OAuth.Discovery.DiscoveryAuthenticateParameters discoveryAuthenticateParameters) {
            discoveryAuthenticateParameters.getClass();
            return x09.a(wye.a(OAuthImpl.this.externalScope, null, null, new OAuthImpl$DiscoveryImpl$authenticateCompletable$1(this, discoveryAuthenticateParameters, null), 3));
        }

        @Override // com.stytch.sdk.b2b.oauth.OAuth.Discovery
        public Object authenticate(OAuth.Discovery.DiscoveryAuthenticateParameters discoveryAuthenticateParameters, jf3<? super StytchResult<DiscoveryAuthenticateResponseData>> jf3Var) {
            return wye.g(OAuthImpl.this.dispatchers.getIo(), new OAuthImpl$DiscoveryImpl$authenticate$2(OAuthImpl.this, discoveryAuthenticateParameters, null), jf3Var);
        }
    }

    @Override // com.stytch.sdk.b2b.oauth.OAuth
    public void authenticate(OAuth.AuthenticateParameters authenticateParameters, Function1 function1) {
        authenticateParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new AnonymousClass3(function1, this, authenticateParameters, null), 2);
    }

    public /* synthetic */ OAuthImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, B2BSessionStorage b2BSessionStorage, StytchB2BApi.OAuth oAuth, PKCEPairManager pKCEPairManager, ProvidedReceiverManager providedReceiverManager, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(xh3Var, stytchDispatchers, b2BSessionStorage, oAuth, pKCEPairManager, (i & 32) != 0 ? ProvidedReceiverManager.INSTANCE : providedReceiverManager);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public final class ProviderDiscoveryImpl implements OAuth.ProviderDiscovery {
        private final Function1 getOAuthReceiver;
        private final String providerName;
        final /* synthetic */ OAuthImpl this$0;

        public ProviderDiscoveryImpl(OAuthImpl oAuthImpl, String str, Function1 function1) {
            str.getClass();
            function1.getClass();
            this.this$0 = oAuthImpl;
            this.providerName = str;
            this.getOAuthReceiver = function1;
        }

        @Override // com.stytch.sdk.b2b.oauth.OAuth.ProviderDiscovery
        public Object getTokenForProvider(OAuth.ProviderDiscovery.GetTokenForProviderParams getTokenForProviderParams, jf3<? super StytchResult<String>> jf3Var) {
            OAuthImpl oAuthImpl = this.this$0;
            final ji1 ji1Var = new ji1(1, kxe.j(jf3Var));
            ji1Var.u();
            lr8 lr8Var = (lr8) this.getOAuthReceiver.invoke(ji1Var);
            g23 g23Var = (g23) lr8Var.a;
            xb xbVar = (xb) lr8Var.b;
            if (g23Var == null || xbVar == null) {
                ji1Var.k(new StytchResult.Error(NoActivityProvided.INSTANCE), new Function3() { // from class: com.stytch.sdk.b2b.oauth.OAuthImpl$ProviderDiscoveryImpl$getTokenForProvider$2$1$1
                    public final void invoke(Throwable th, StytchResult.Error error, lh3 lh3Var) {
                        th.getClass();
                        error.getClass();
                        lh3Var.getClass();
                        ji1Var.n(th);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((Throwable) obj, (StytchResult.Error) obj2, (lh3) obj3);
                        return iic.a;
                    }
                });
            } else {
                String codeChallenge = oAuthImpl.pkcePairManager.generateAndReturnPKCECodePair().getCodeChallenge();
                StytchB2BClient stytchB2BClient = StytchB2BClient.INSTANCE;
                String cnameDomain = stytchB2BClient.getConfigurationManager$sdk_release().getBootstrapData$sdk_release().getCnameDomain();
                EndpointOptions endpointOptions = stytchB2BClient.getConfigurationManager$sdk_release().getOptions$sdk_release().getEndpointOptions();
                StytchB2BApi stytchB2BApi = StytchB2BApi.INSTANCE;
                Uri uriBuildUri = URIHelpersKt.buildUri(GetApiUrlKt.getApiUrl(cnameDomain, endpointOptions, stytchB2BApi.isTestToken$sdk_release()) + "b2b/public/oauth/" + this.providerName + "/discovery/start", jq7.g(new lr8("public_token", stytchB2BApi.getPublicToken$sdk_release()), new lr8("pkce_code_challenge", codeChallenge), new lr8("discovery_redirect_url", getTokenForProviderParams.getDiscoveryRedirectUrl()), new lr8("custom_scopes", getTokenForProviderParams.getCustomScopes()), new lr8("provider_params", getTokenForProviderParams.getProviderParams())));
                Intent intentCreateBaseIntent$sdk_release = SSOManagerActivity.Companion.createBaseIntent$sdk_release(g23Var);
                intentCreateBaseIntent$sdk_release.putExtra(SSOManagerActivity.URI_KEY, uriBuildUri.toString());
                xbVar.a(intentCreateBaseIntent$sdk_release, null);
            }
            return ji1Var.s();
        }

        @Override // com.stytch.sdk.b2b.oauth.OAuth.ProviderDiscovery
        public CompletableFuture<StytchResult<String>> getTokenForProviderCompletable(OAuth.ProviderDiscovery.GetTokenForProviderParams getTokenForProviderParams) {
            getTokenForProviderParams.getClass();
            return x09.a(wye.a(this.this$0.externalScope, null, null, new OAuthImpl$ProviderDiscoveryImpl$getTokenForProviderCompletable$1(this, getTokenForProviderParams, null), 3));
        }

        @Override // com.stytch.sdk.b2b.oauth.OAuth.ProviderDiscovery
        public void start(OAuth.ProviderDiscovery.DiscoveryStartParameters discoveryStartParameters) {
            discoveryStartParameters.getClass();
            String codeChallenge = this.this$0.pkcePairManager.generateAndReturnPKCECodePair().getCodeChallenge();
            StytchB2BClient stytchB2BClient = StytchB2BClient.INSTANCE;
            String cnameDomain = stytchB2BClient.getConfigurationManager$sdk_release().getBootstrapData$sdk_release().getCnameDomain();
            EndpointOptions endpointOptions = stytchB2BClient.getConfigurationManager$sdk_release().getOptions$sdk_release().getEndpointOptions();
            StytchB2BApi stytchB2BApi = StytchB2BApi.INSTANCE;
            Uri uriBuildUri = URIHelpersKt.buildUri(GetApiUrlKt.getApiUrl(cnameDomain, endpointOptions, stytchB2BApi.isTestToken$sdk_release()) + "b2b/public/oauth/" + this.providerName + "/discovery/start", jq7.g(new lr8("public_token", stytchB2BApi.getPublicToken$sdk_release()), new lr8("pkce_code_challenge", codeChallenge), new lr8("discovery_redirect_url", discoveryStartParameters.getDiscoveryRedirectUrl()), new lr8("custom_scopes", discoveryStartParameters.getCustomScopes()), new lr8("provider_params", discoveryStartParameters.getProviderParams())));
            Intent intentCreateBaseIntent$sdk_release = SSOManagerActivity.Companion.createBaseIntent$sdk_release(discoveryStartParameters.getContext());
            intentCreateBaseIntent$sdk_release.putExtra(SSOManagerActivity.URI_KEY, uriBuildUri.toString());
            discoveryStartParameters.getContext().startActivityForResult(intentCreateBaseIntent$sdk_release, discoveryStartParameters.getOAuthRequestIdentifier());
        }

        @Override // com.stytch.sdk.b2b.oauth.OAuth.ProviderDiscovery
        public void getTokenForProvider(OAuth.ProviderDiscovery.GetTokenForProviderParams getTokenForProviderParams, Function1 function1) {
            getTokenForProviderParams.getClass();
            function1.getClass();
            wye.e(this.this$0.externalScope, this.this$0.dispatchers.getUi(), null, new OAuthImpl$ProviderDiscoveryImpl$getTokenForProvider$3(function1, this, getTokenForProviderParams, null), 2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public final class ProviderImpl implements OAuth.Provider {
        private final OAuth.ProviderDiscovery discovery;
        private final Function1 getOAuthReceiver;
        private final String providerName;
        final /* synthetic */ OAuthImpl this$0;

        public ProviderImpl(OAuthImpl oAuthImpl, String str, Function1 function1) {
            str.getClass();
            function1.getClass();
            this.this$0 = oAuthImpl;
            this.providerName = str;
            this.getOAuthReceiver = function1;
            this.discovery = new ProviderDiscoveryImpl(oAuthImpl, str, new OAuthImpl$ProviderImpl$discovery$1(oAuthImpl.providedReceiverManager));
        }

        @Override // com.stytch.sdk.b2b.oauth.OAuth.Provider
        public OAuth.ProviderDiscovery getDiscovery() {
            return this.discovery;
        }

        @Override // com.stytch.sdk.b2b.oauth.OAuth.Provider
        public Object getTokenForProvider(OAuth.Provider.GetTokenForProviderParams getTokenForProviderParams, jf3<? super StytchResult<String>> jf3Var) {
            OAuthImpl oAuthImpl = this.this$0;
            final ji1 ji1Var = new ji1(1, kxe.j(jf3Var));
            ji1Var.u();
            lr8 lr8Var = (lr8) this.getOAuthReceiver.invoke(ji1Var);
            g23 g23Var = (g23) lr8Var.a;
            xb xbVar = (xb) lr8Var.b;
            if (g23Var == null || xbVar == null) {
                ji1Var.k(new StytchResult.Error(NoActivityProvided.INSTANCE), new Function3() { // from class: com.stytch.sdk.b2b.oauth.OAuthImpl$ProviderImpl$getTokenForProvider$2$1$1
                    public final void invoke(Throwable th, StytchResult.Error error, lh3 lh3Var) {
                        th.getClass();
                        error.getClass();
                        lh3Var.getClass();
                        ji1Var.n(th);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((Throwable) obj, (StytchResult.Error) obj2, (lh3) obj3);
                        return iic.a;
                    }
                });
            } else {
                String codeChallenge = oAuthImpl.pkcePairManager.generateAndReturnPKCECodePair().getCodeChallenge();
                StytchB2BClient stytchB2BClient = StytchB2BClient.INSTANCE;
                String cnameDomain = stytchB2BClient.getConfigurationManager$sdk_release().getBootstrapData$sdk_release().getCnameDomain();
                EndpointOptions endpointOptions = stytchB2BClient.getConfigurationManager$sdk_release().getOptions$sdk_release().getEndpointOptions();
                StytchB2BApi stytchB2BApi = StytchB2BApi.INSTANCE;
                Uri uriBuildUri = URIHelpersKt.buildUri(GetApiUrlKt.getApiUrl(cnameDomain, endpointOptions, stytchB2BApi.isTestToken$sdk_release()) + "b2b/public/oauth/" + this.providerName + "/start", jq7.g(new lr8("public_token", stytchB2BApi.getPublicToken$sdk_release()), new lr8("pkce_code_challenge", codeChallenge), new lr8("organization_id", getTokenForProviderParams.getOrganizationId()), new lr8("slug", getTokenForProviderParams.getOrganizationSlug()), new lr8("custom_scopes", getTokenForProviderParams.getCustomScopes()), new lr8("provider_params", getTokenForProviderParams.getProviderParams()), new lr8("login_redirect_url", getTokenForProviderParams.getLoginRedirectUrl()), new lr8("signup_redirect_url", getTokenForProviderParams.getSignupRedirectUrl())));
                Intent intentCreateBaseIntent$sdk_release = SSOManagerActivity.Companion.createBaseIntent$sdk_release(g23Var);
                intentCreateBaseIntent$sdk_release.putExtra(SSOManagerActivity.URI_KEY, uriBuildUri.toString());
                xbVar.a(intentCreateBaseIntent$sdk_release, null);
            }
            return ji1Var.s();
        }

        @Override // com.stytch.sdk.b2b.oauth.OAuth.Provider
        public CompletableFuture<StytchResult<String>> getTokenForProviderCompletable(OAuth.Provider.GetTokenForProviderParams getTokenForProviderParams) {
            getTokenForProviderParams.getClass();
            return x09.a(wye.a(this.this$0.externalScope, null, null, new OAuthImpl$ProviderImpl$getTokenForProviderCompletable$1(this, getTokenForProviderParams, null), 3));
        }

        @Override // com.stytch.sdk.b2b.oauth.OAuth.Provider
        public void start(OAuth.Provider.StartParameters startParameters) {
            startParameters.getClass();
            String codeChallenge = this.this$0.pkcePairManager.generateAndReturnPKCECodePair().getCodeChallenge();
            StytchB2BClient stytchB2BClient = StytchB2BClient.INSTANCE;
            String cnameDomain = stytchB2BClient.getConfigurationManager$sdk_release().getBootstrapData$sdk_release().getCnameDomain();
            EndpointOptions endpointOptions = stytchB2BClient.getConfigurationManager$sdk_release().getOptions$sdk_release().getEndpointOptions();
            StytchB2BApi stytchB2BApi = StytchB2BApi.INSTANCE;
            Uri uriBuildUri = URIHelpersKt.buildUri(GetApiUrlKt.getApiUrl(cnameDomain, endpointOptions, stytchB2BApi.isTestToken$sdk_release()) + "b2b/public/oauth/" + this.providerName + "/start", jq7.g(new lr8("public_token", stytchB2BApi.getPublicToken$sdk_release()), new lr8("pkce_code_challenge", codeChallenge), new lr8("organization_id", startParameters.getOrganizationId()), new lr8("slug", startParameters.getOrganizationSlug()), new lr8("custom_scopes", startParameters.getCustomScopes()), new lr8("provider_params", startParameters.getProviderParams()), new lr8("login_redirect_url", startParameters.getLoginRedirectUrl()), new lr8("signup_redirect_url", startParameters.getSignupRedirectUrl())));
            Intent intentCreateBaseIntent$sdk_release = SSOManagerActivity.Companion.createBaseIntent$sdk_release(startParameters.getContext());
            intentCreateBaseIntent$sdk_release.putExtra(SSOManagerActivity.URI_KEY, uriBuildUri.toString());
            startParameters.getContext().startActivityForResult(intentCreateBaseIntent$sdk_release, startParameters.getOAuthRequestIdentifier());
        }

        @Override // com.stytch.sdk.b2b.oauth.OAuth.Provider
        public void getTokenForProvider(OAuth.Provider.GetTokenForProviderParams getTokenForProviderParams, Function1 function1) {
            getTokenForProviderParams.getClass();
            function1.getClass();
            wye.e(this.this$0.externalScope, this.this$0.dispatchers.getUi(), null, new OAuthImpl$ProviderImpl$getTokenForProvider$3(function1, this, getTokenForProviderParams, null), 2);
        }
    }
}
