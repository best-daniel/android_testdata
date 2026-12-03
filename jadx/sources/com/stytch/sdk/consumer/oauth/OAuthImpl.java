package com.stytch.sdk.consumer.oauth;

import com.stytch.sdk.common.PKCECodePair;
import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.errors.StytchMissingPKCEError;
import com.stytch.sdk.common.events.Events;
import com.stytch.sdk.common.pkcePairManager.PKCEPairManager;
import com.stytch.sdk.common.sso.ProvidedReceiverManager;
import com.stytch.sdk.consumer.ConsumerAuthMethod;
import com.stytch.sdk.consumer.StytchClient;
import com.stytch.sdk.consumer.extensions.StytchResultExtKt;
import com.stytch.sdk.consumer.network.StytchApi;
import com.stytch.sdk.consumer.network.models.OAuthAttachResponseData;
import com.stytch.sdk.consumer.network.models.OAuthData;
import com.stytch.sdk.consumer.sessions.ConsumerSessionStorage;
import defpackage.bb5;
import defpackage.g23;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.wye;
import defpackage.x09;
import defpackage.x21;
import defpackage.xh3;
import defpackage.zh3;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class OAuthImpl implements OAuth {
    public static final int $stable = 8;
    private final OAuth.ThirdParty amazon;
    private final StytchApi.OAuth api;
    private final OAuth.ThirdParty apple;
    private final OAuth.ThirdParty bitbucket;
    private final OAuth.ThirdParty coinbase;
    private final OAuth.ThirdParty discord;
    private final StytchDispatchers dispatchers;
    private final xh3 externalScope;
    private final OAuth.ThirdParty facebook;
    private final OAuth.ThirdParty figma;
    private final OAuth.ThirdParty github;
    private final OAuth.ThirdParty gitlab;
    private final OAuth.ThirdParty google;
    private final OAuth.GoogleOneTap googleOneTap;
    private final OAuth.ThirdParty linkedin;
    private final OAuth.ThirdParty microsoft;
    private final PKCEPairManager pkcePairManager;
    private final ProvidedReceiverManager providedReceiverManager;
    private final OAuth.ThirdParty salesforce;
    private final ConsumerSessionStorage sessionStorage;
    private final OAuth.ThirdParty slack;
    private final OAuth.ThirdParty snapchat;
    private final OAuth.ThirdParty tiktok;
    private final OAuth.ThirdParty twitch;
    private final OAuth.ThirdParty twitter;
    private final OAuth.ThirdParty yahoo;

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.oauth.OAuthImpl$attach$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.oauth.OAuthImpl$attach$2", f = "OAuthImpl.kt", l = {242}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        final /* synthetic */ OAuth.AttachParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(OAuth.AttachParameters attachParameters, jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
            this.$parameters = attachParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return OAuthImpl.this.new AnonymousClass2(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<OAuthAttachResponseData>> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            StytchApi.OAuth oAuth = OAuthImpl.this.api;
            String provider = this.$parameters.getProvider();
            this.label = 1;
            Object objAttach = oAuth.attach(provider, this);
            zh3 zh3Var = zh3.a;
            return objAttach == zh3Var ? zh3Var : objAttach;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.oauth.OAuthImpl$attach$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.oauth.OAuthImpl$attach$3", f = "OAuthImpl.kt", l = {252}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        final /* synthetic */ OAuth.AttachParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(OAuth.AttachParameters attachParameters, jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
            this.$parameters = attachParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return OAuthImpl.this.new AnonymousClass3(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass3) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                OAuthImpl oAuthImpl = OAuthImpl.this;
                OAuth.AttachParameters attachParameters = this.$parameters;
                this.label = 1;
                Object objAttach = oAuthImpl.attach(attachParameters, this);
                zh3 zh3Var = zh3.a;
                if (objAttach == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
            }
            return iic.a;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.oauth.OAuthImpl$attachCompletable$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.oauth.OAuthImpl$attachCompletable$1", f = "OAuthImpl.kt", l = {259}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ OAuth.AttachParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OAuth.AttachParameters attachParameters, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$parameters = attachParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return OAuthImpl.this.new AnonymousClass1(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<OAuthAttachResponseData>> jf3Var) {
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
            OAuth.AttachParameters attachParameters = this.$parameters;
            this.label = 1;
            Object objAttach = oAuthImpl.attach(attachParameters, this);
            zh3 zh3Var = zh3.a;
            return objAttach == zh3Var ? zh3Var : objAttach;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.oauth.OAuthImpl$authenticate$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.oauth.OAuthImpl$authenticate$2", f = "OAuthImpl.kt", l = {206}, m = "invokeSuspend")
    public static final class C01532 extends utb implements bb5 {
        final /* synthetic */ OAuth.ThirdParty.AuthenticateParameters $parameters;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01532(OAuth.ThirdParty.AuthenticateParameters authenticateParameters, jf3<? super C01532> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authenticateParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            C01532 c01532 = OAuthImpl.this.new C01532(this.$parameters, jf3Var);
            c01532.L$0 = obj;
            return c01532;
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<OAuthData>> jf3Var) {
            return ((C01532) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            String codeVerifier;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                PKCECodePair pKCECodePair = OAuthImpl.this.pkcePairManager.getPKCECodePair();
                if (pKCECodePair == null || (codeVerifier = pKCECodePair.getCodeVerifier()) == null) {
                    StytchClient.INSTANCE.getEvents$sdk_release().logEvent("oauth_failure", null, new StytchMissingPKCEError(null));
                    return new StytchResult.Error(new StytchMissingPKCEError(null));
                }
                StytchApi.OAuth oAuth = OAuthImpl.this.api;
                String token = this.$parameters.getToken();
                int sessionDurationMinutes = this.$parameters.getSessionDurationMinutes();
                this.label = 1;
                obj = oAuth.authenticateWithThirdPartyToken(token, sessionDurationMinutes, codeVerifier, this);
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
            }
            OAuthImpl oAuthImpl = OAuthImpl.this;
            StytchResult stytchResult = (StytchResult) obj;
            oAuthImpl.pkcePairManager.clearPKCECodePair();
            if (stytchResult instanceof StytchResult.Success) {
                Events.DefaultImpls.logEvent$default(StytchClient.INSTANCE.getEvents$sdk_release(), "oauth_success", null, null, 6, null);
            } else {
                if (!(stytchResult instanceof StytchResult.Error)) {
                    x21.d();
                    return null;
                }
                StytchClient.INSTANCE.getEvents$sdk_release().logEvent("oauth_failure", null, ((StytchResult.Error) stytchResult).getException());
            }
            oAuthImpl.sessionStorage.setLastAuthMethodUsed$sdk_release(ConsumerAuthMethod.OAUTH);
            StytchResultExtKt.launchSessionUpdater(stytchResult, oAuthImpl.dispatchers, oAuthImpl.sessionStorage);
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.oauth.OAuthImpl$authenticate$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.oauth.OAuthImpl$authenticate$3", f = "OAuthImpl.kt", l = {227}, m = "invokeSuspend")
    public static final class C01543 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ OAuth.ThirdParty.AuthenticateParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01543(OAuth.ThirdParty.AuthenticateParameters authenticateParameters, Function1 function1, jf3<? super C01543> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authenticateParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return OAuthImpl.this.new C01543(this.$parameters, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01543) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                OAuthImpl oAuthImpl = OAuthImpl.this;
                OAuth.ThirdParty.AuthenticateParameters authenticateParameters = this.$parameters;
                this.label = 1;
                obj = oAuthImpl.authenticate(authenticateParameters, this);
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
            }
            this.$callback.invoke((StytchResult) obj);
            return iic.a;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.oauth.OAuthImpl$authenticateCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.oauth.OAuthImpl$authenticateCompletable$1", f = "OAuthImpl.kt", l = {237}, m = "invokeSuspend")
    public static final class C01551 extends utb implements bb5 {
        final /* synthetic */ OAuth.ThirdParty.AuthenticateParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01551(OAuth.ThirdParty.AuthenticateParameters authenticateParameters, jf3<? super C01551> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authenticateParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return OAuthImpl.this.new C01551(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<OAuthData>> jf3Var) {
            return ((C01551) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            OAuth.ThirdParty.AuthenticateParameters authenticateParameters = this.$parameters;
            this.label = 1;
            Object objAuthenticate = oAuthImpl.authenticate(authenticateParameters, this);
            zh3 zh3Var = zh3.a;
            return objAuthenticate == zh3Var ? zh3Var : objAuthenticate;
        }
    }

    public OAuthImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, ConsumerSessionStorage consumerSessionStorage, StytchApi.OAuth oAuth, PKCEPairManager pKCEPairManager, ProvidedReceiverManager providedReceiverManager) {
        xh3Var.getClass();
        stytchDispatchers.getClass();
        consumerSessionStorage.getClass();
        oAuth.getClass();
        pKCEPairManager.getClass();
        providedReceiverManager.getClass();
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.sessionStorage = consumerSessionStorage;
        this.api = oAuth;
        this.pkcePairManager = pKCEPairManager;
        this.providedReceiverManager = providedReceiverManager;
        this.googleOneTap = new GoogleOneTapImpl(xh3Var, stytchDispatchers, consumerSessionStorage, oAuth, new GoogleCredentialManagerProviderImpl(), pKCEPairManager);
        this.apple = new ThirdPartyOAuthImpl(xh3Var, stytchDispatchers, pKCEPairManager, "apple", new OAuthImpl$apple$1(providedReceiverManager));
        this.amazon = new ThirdPartyOAuthImpl(xh3Var, stytchDispatchers, pKCEPairManager, "amazon", new OAuthImpl$amazon$1(providedReceiverManager));
        this.bitbucket = new ThirdPartyOAuthImpl(xh3Var, stytchDispatchers, pKCEPairManager, "bitbucket", new OAuthImpl$bitbucket$1(providedReceiverManager));
        this.coinbase = new ThirdPartyOAuthImpl(xh3Var, stytchDispatchers, pKCEPairManager, "coinbase", new OAuthImpl$coinbase$1(providedReceiverManager));
        this.discord = new ThirdPartyOAuthImpl(xh3Var, stytchDispatchers, pKCEPairManager, "discord", new OAuthImpl$discord$1(providedReceiverManager));
        this.facebook = new ThirdPartyOAuthImpl(xh3Var, stytchDispatchers, pKCEPairManager, "facebook", new OAuthImpl$facebook$1(providedReceiverManager));
        this.figma = new ThirdPartyOAuthImpl(xh3Var, stytchDispatchers, pKCEPairManager, "figma", new OAuthImpl$figma$1(providedReceiverManager));
        this.github = new ThirdPartyOAuthImpl(xh3Var, stytchDispatchers, pKCEPairManager, "github", new OAuthImpl$github$1(providedReceiverManager));
        this.gitlab = new ThirdPartyOAuthImpl(xh3Var, stytchDispatchers, pKCEPairManager, "gitlab", new OAuthImpl$gitlab$1(providedReceiverManager));
        this.google = new ThirdPartyOAuthImpl(xh3Var, stytchDispatchers, pKCEPairManager, "google", new OAuthImpl$google$1(providedReceiverManager));
        this.linkedin = new ThirdPartyOAuthImpl(xh3Var, stytchDispatchers, pKCEPairManager, "linkedin", new OAuthImpl$linkedin$1(providedReceiverManager));
        this.microsoft = new ThirdPartyOAuthImpl(xh3Var, stytchDispatchers, pKCEPairManager, "microsoft", new OAuthImpl$microsoft$1(providedReceiverManager));
        this.salesforce = new ThirdPartyOAuthImpl(xh3Var, stytchDispatchers, pKCEPairManager, "salesforce", new OAuthImpl$salesforce$1(providedReceiverManager));
        this.slack = new ThirdPartyOAuthImpl(xh3Var, stytchDispatchers, pKCEPairManager, "slack", new OAuthImpl$slack$1(providedReceiverManager));
        this.snapchat = new ThirdPartyOAuthImpl(xh3Var, stytchDispatchers, pKCEPairManager, "snapchat", new OAuthImpl$snapchat$1(providedReceiverManager));
        this.tiktok = new ThirdPartyOAuthImpl(xh3Var, stytchDispatchers, pKCEPairManager, "tiktok", new OAuthImpl$tiktok$1(providedReceiverManager));
        this.twitch = new ThirdPartyOAuthImpl(xh3Var, stytchDispatchers, pKCEPairManager, "twitch", new OAuthImpl$twitch$1(providedReceiverManager));
        this.twitter = new ThirdPartyOAuthImpl(xh3Var, stytchDispatchers, pKCEPairManager, "twitter", new OAuthImpl$twitter$1(providedReceiverManager));
        this.yahoo = new ThirdPartyOAuthImpl(xh3Var, stytchDispatchers, pKCEPairManager, "yahoo", new OAuthImpl$yahoo$1(providedReceiverManager));
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public void attach(OAuth.AttachParameters attachParameters, Function1 function1) {
        attachParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new AnonymousClass3(attachParameters, null), 2);
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public CompletableFuture<StytchResult<OAuthAttachResponseData>> attachCompletable(OAuth.AttachParameters attachParameters) {
        attachParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new AnonymousClass1(attachParameters, null), 3));
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public void authenticate(OAuth.ThirdParty.AuthenticateParameters authenticateParameters, Function1 function1) {
        authenticateParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01543(authenticateParameters, function1, null), 2);
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public CompletableFuture<StytchResult<OAuthData>> authenticateCompletable(OAuth.ThirdParty.AuthenticateParameters authenticateParameters) {
        authenticateParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01551(authenticateParameters, null), 3));
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public OAuth.ThirdParty getAmazon() {
        return this.amazon;
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public OAuth.ThirdParty getApple() {
        return this.apple;
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public OAuth.ThirdParty getBitbucket() {
        return this.bitbucket;
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public OAuth.ThirdParty getCoinbase() {
        return this.coinbase;
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public OAuth.ThirdParty getDiscord() {
        return this.discord;
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public OAuth.ThirdParty getFacebook() {
        return this.facebook;
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public OAuth.ThirdParty getFigma() {
        return this.figma;
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public OAuth.ThirdParty getGithub() {
        return this.github;
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public OAuth.ThirdParty getGitlab() {
        return this.gitlab;
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public OAuth.ThirdParty getGoogle() {
        return this.google;
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public OAuth.GoogleOneTap getGoogleOneTap() {
        return this.googleOneTap;
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public OAuth.ThirdParty getLinkedin() {
        return this.linkedin;
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public OAuth.ThirdParty getMicrosoft() {
        return this.microsoft;
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public OAuth.ThirdParty getSalesforce() {
        return this.salesforce;
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public OAuth.ThirdParty getSlack() {
        return this.slack;
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public OAuth.ThirdParty getSnapchat() {
        return this.snapchat;
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public OAuth.ThirdParty getTiktok() {
        return this.tiktok;
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public OAuth.ThirdParty getTwitch() {
        return this.twitch;
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public OAuth.ThirdParty getTwitter() {
        return this.twitter;
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public OAuth.ThirdParty getYahoo() {
        return this.yahoo;
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public void setOAuthReceiverActivity(g23 g23Var) {
        ProvidedReceiverManager.INSTANCE.configureReceiver$sdk_release(g23Var);
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public Object attach(OAuth.AttachParameters attachParameters, jf3<? super StytchResult<OAuthAttachResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new AnonymousClass2(attachParameters, null), jf3Var);
    }

    @Override // com.stytch.sdk.consumer.oauth.OAuth
    public Object authenticate(OAuth.ThirdParty.AuthenticateParameters authenticateParameters, jf3<? super StytchResult<OAuthData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C01532(authenticateParameters, null), jf3Var);
    }

    public /* synthetic */ OAuthImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, ConsumerSessionStorage consumerSessionStorage, StytchApi.OAuth oAuth, PKCEPairManager pKCEPairManager, ProvidedReceiverManager providedReceiverManager, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(xh3Var, stytchDispatchers, consumerSessionStorage, oAuth, pKCEPairManager, (i & 32) != 0 ? ProvidedReceiverManager.INSTANCE : providedReceiverManager);
    }
}
