package com.stytch.sdk.consumer.oauth;

import android.content.Intent;
import android.net.Uri;
import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.errors.NoActivityProvided;
import com.stytch.sdk.common.pkcePairManager.PKCEPairManager;
import com.stytch.sdk.common.pkcePairManager.PKCEPairManagerImplKt;
import com.stytch.sdk.common.sso.SSOManagerActivity;
import com.stytch.sdk.common.utils.GetApiUrlKt;
import com.stytch.sdk.common.utils.URIHelpersKt;
import com.stytch.sdk.consumer.StytchClient;
import com.stytch.sdk.consumer.network.StytchApi;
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
import defpackage.xb;
import defpackage.xh3;
import defpackage.zh3;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ThirdPartyOAuthImpl implements OAuth.ThirdParty {
    public static final int $stable = 8;
    private final StytchDispatchers dispatchers;
    private final xh3 externalScope;
    private final Function1 getOAuthReceiver;
    private final PKCEPairManager pkcePairManager;
    private final String providerName;

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.oauth.ThirdPartyOAuthImpl$getTokenForProvider$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.oauth.ThirdPartyOAuthImpl$getTokenForProvider$3", f = "ThirdPartyOAuthImpl.kt", l = {101}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ OAuth.ThirdParty.GetTokenForProviderParams $parameters;
        Object L$0;
        int label;
        final /* synthetic */ ThirdPartyOAuthImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Function1 function1, ThirdPartyOAuthImpl thirdPartyOAuthImpl, OAuth.ThirdParty.GetTokenForProviderParams getTokenForProviderParams, jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = thirdPartyOAuthImpl;
            this.$parameters = getTokenForProviderParams;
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
                ThirdPartyOAuthImpl thirdPartyOAuthImpl = this.this$0;
                OAuth.ThirdParty.GetTokenForProviderParams getTokenForProviderParams = this.$parameters;
                this.L$0 = function2;
                this.label = 1;
                Object tokenForProvider = thirdPartyOAuthImpl.getTokenForProvider(getTokenForProviderParams, this);
                zh3 zh3Var = zh3.a;
                if (tokenForProvider == zh3Var) {
                    return zh3Var;
                }
                obj = tokenForProvider;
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.oauth.ThirdPartyOAuthImpl$getTokenForProviderCompletable$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.oauth.ThirdPartyOAuthImpl$getTokenForProviderCompletable$1", f = "ThirdPartyOAuthImpl.kt", l = {110}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ OAuth.ThirdParty.GetTokenForProviderParams $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OAuth.ThirdParty.GetTokenForProviderParams getTokenForProviderParams, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$parameters = getTokenForProviderParams;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return ThirdPartyOAuthImpl.this.new AnonymousClass1(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<String>> jf3Var) {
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
            ThirdPartyOAuthImpl thirdPartyOAuthImpl = ThirdPartyOAuthImpl.this;
            OAuth.ThirdParty.GetTokenForProviderParams getTokenForProviderParams = this.$parameters;
            this.label = 1;
            Object tokenForProvider = thirdPartyOAuthImpl.getTokenForProvider(getTokenForProviderParams, this);
            zh3 zh3Var = zh3.a;
            return tokenForProvider == zh3Var ? zh3Var : tokenForProvider;
        }
    }

    public ThirdPartyOAuthImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, PKCEPairManager pKCEPairManager, String str, Function1 function1) {
        xh3Var.getClass();
        stytchDispatchers.getClass();
        pKCEPairManager.getClass();
        str.getClass();
        function1.getClass();
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.pkcePairManager = pKCEPairManager;
        this.providerName = str;
        this.getOAuthReceiver = function1;
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth.ThirdParty
    public String getProviderName() {
        return this.providerName;
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth.ThirdParty
    public Object getTokenForProvider(OAuth.ThirdParty.GetTokenForProviderParams getTokenForProviderParams, jf3<? super StytchResult<String>> jf3Var) {
        final ji1 ji1Var = new ji1(1, kxe.j(jf3Var));
        ji1Var.u();
        lr8 lr8Var = (lr8) this.getOAuthReceiver.invoke(ji1Var);
        g23 g23Var = (g23) lr8Var.a;
        xb xbVar = (xb) lr8Var.b;
        if (g23Var == null || xbVar == null) {
            ji1Var.k(new StytchResult.Error(NoActivityProvided.INSTANCE), new Function3() { // from class: com.stytch.sdk.consumer.oauth.ThirdPartyOAuthImpl$getTokenForProvider$2$1$1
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
            String codeChallenge = this.pkcePairManager.generateAndReturnPKCECodePair().getCodeChallenge();
            StytchApi stytchApi = StytchApi.INSTANCE;
            String publicToken$sdk_release = stytchApi.getPublicToken$sdk_release();
            StytchClient stytchClient = StytchClient.INSTANCE;
            Uri uriBuildUri = URIHelpersKt.buildUri(GetApiUrlKt.getApiUrl(stytchClient.getConfigurationManager$sdk_release().getBootstrapData$sdk_release().getCnameDomain(), stytchClient.getConfigurationManager$sdk_release().getOptions$sdk_release().getEndpointOptions(), stytchApi.isTestToken$sdk_release()) + "public/oauth/" + getProviderName() + "/start", jq7.g(new lr8("public_token", publicToken$sdk_release), new lr8(PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE, codeChallenge), new lr8("login_redirect_url", getTokenForProviderParams.getLoginRedirectUrl()), new lr8("signup_redirect_url", getTokenForProviderParams.getSignupRedirectUrl()), new lr8("custom_scopes", getTokenForProviderParams.getCustomScopes()), new lr8("provider_params", getTokenForProviderParams.getProviderParams()), new lr8("oauth_attach_token", getTokenForProviderParams.getOauthAttachToken())));
            Intent intentCreateBaseIntent$sdk_release = SSOManagerActivity.Companion.createBaseIntent$sdk_release(g23Var);
            intentCreateBaseIntent$sdk_release.putExtra(SSOManagerActivity.URI_KEY, uriBuildUri.toString());
            xbVar.a(intentCreateBaseIntent$sdk_release, null);
        }
        return ji1Var.s();
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth.ThirdParty
    public CompletableFuture<StytchResult<String>> getTokenForProviderCompletable(OAuth.ThirdParty.GetTokenForProviderParams getTokenForProviderParams) {
        getTokenForProviderParams.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new AnonymousClass1(getTokenForProviderParams, null), 3));
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth.ThirdParty
    public void start(OAuth.ThirdParty.StartParameters startParameters) {
        startParameters.getClass();
        String codeChallenge = this.pkcePairManager.generateAndReturnPKCECodePair().getCodeChallenge();
        StytchApi stytchApi = StytchApi.INSTANCE;
        String publicToken$sdk_release = stytchApi.getPublicToken$sdk_release();
        StytchClient stytchClient = StytchClient.INSTANCE;
        Uri uriBuildUri = URIHelpersKt.buildUri(GetApiUrlKt.getApiUrl(stytchClient.getConfigurationManager$sdk_release().getBootstrapData$sdk_release().getCnameDomain(), stytchClient.getConfigurationManager$sdk_release().getOptions$sdk_release().getEndpointOptions(), stytchApi.isTestToken$sdk_release()) + "public/oauth/" + getProviderName() + "/start", jq7.g(new lr8("public_token", publicToken$sdk_release), new lr8(PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE, codeChallenge), new lr8("login_redirect_url", startParameters.getLoginRedirectUrl()), new lr8("signup_redirect_url", startParameters.getSignupRedirectUrl()), new lr8("custom_scopes", startParameters.getCustomScopes()), new lr8("provider_params", startParameters.getProviderParams()), new lr8("oauth_attach_token", startParameters.getOauthAttachToken())));
        Intent intentCreateBaseIntent$sdk_release = SSOManagerActivity.Companion.createBaseIntent$sdk_release(startParameters.getContext());
        intentCreateBaseIntent$sdk_release.putExtra(SSOManagerActivity.URI_KEY, uriBuildUri.toString());
        startParameters.getContext().startActivityForResult(intentCreateBaseIntent$sdk_release, startParameters.getOAuthRequestIdentifier());
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth.ThirdParty
    public void getTokenForProvider(OAuth.ThirdParty.GetTokenForProviderParams getTokenForProviderParams, Function1 function1) {
        getTokenForProviderParams.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new AnonymousClass3(function1, this, getTokenForProviderParams, null), 2);
    }
}
