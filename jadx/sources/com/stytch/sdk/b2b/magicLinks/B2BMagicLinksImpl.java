package com.stytch.sdk.b2b.magicLinks;

import com.stytch.sdk.b2b.B2BAuthMethod;
import com.stytch.sdk.b2b.extensions.StytchResultExtKt;
import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.b2b.network.models.B2BEMLAuthenticateData;
import com.stytch.sdk.b2b.network.models.DiscoveryAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.MemberResponseData;
import com.stytch.sdk.b2b.sessions.B2BSessionStorage;
import com.stytch.sdk.common.PKCECodePair;
import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.errors.StytchMissingPKCEError;
import com.stytch.sdk.common.network.models.BasicData;
import com.stytch.sdk.common.pkcePairManager.PKCEPairManager;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.ksb;
import defpackage.mwc;
import defpackage.oh3;
import defpackage.oo9;
import defpackage.oq3;
import defpackage.utb;
import defpackage.wye;
import defpackage.x09;
import defpackage.xh3;
import defpackage.zh3;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BMagicLinksImpl implements B2BMagicLinks {
    public static final int $stable = 8;
    private final StytchB2BApi.MagicLinks.Discovery discoveryApi;
    private final StytchDispatchers dispatchers;
    private final B2BMagicLinks.EmailMagicLinks email;
    private final StytchB2BApi.MagicLinks.Email emailApi;
    private final xh3 externalScope;
    private final PKCEPairManager pkcePairManager;
    private final B2BSessionStorage sessionStorage;

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.magicLinks.B2BMagicLinksImpl$authenticate$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.magicLinks.B2BMagicLinksImpl$authenticate$2", f = "B2BMagicLinksImpl.kt", l = {36}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        final /* synthetic */ B2BMagicLinks.AuthParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(B2BMagicLinks.AuthParameters authParameters, jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return B2BMagicLinksImpl.this.new AnonymousClass2(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BEMLAuthenticateData>> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            AnonymousClass2 anonymousClass2;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchB2BApi.MagicLinks.Email email = B2BMagicLinksImpl.this.emailApi;
                String token = this.$parameters.getToken();
                int sessionDurationMinutes = this.$parameters.getSessionDurationMinutes();
                PKCECodePair pKCECodePair = B2BMagicLinksImpl.this.pkcePairManager.getPKCECodePair();
                String codeVerifier = pKCECodePair != null ? pKCECodePair.getCodeVerifier() : null;
                String intermediateSessionToken = B2BMagicLinksImpl.this.sessionStorage.getIntermediateSessionToken();
                this.label = 1;
                anonymousClass2 = this;
                obj = email.authenticate(token, sessionDurationMinutes, codeVerifier, intermediateSessionToken, anonymousClass2);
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
            B2BMagicLinksImpl b2BMagicLinksImpl = B2BMagicLinksImpl.this;
            b2BMagicLinksImpl.pkcePairManager.clearPKCECodePair();
            b2BMagicLinksImpl.sessionStorage.setLastAuthMethodUsed$sdk_release(B2BAuthMethod.EMAIL_MAGIC_LINKS);
            StytchResultExtKt.launchSessionUpdater((StytchResult) obj, b2BMagicLinksImpl.dispatchers, b2BMagicLinksImpl.sessionStorage);
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.magicLinks.B2BMagicLinksImpl$authenticate$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.magicLinks.B2BMagicLinksImpl$authenticate$3", f = "B2BMagicLinksImpl.kt", l = {53}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ B2BMagicLinks.AuthParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(B2BMagicLinks.AuthParameters authParameters, Function1 function1, jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return B2BMagicLinksImpl.this.new AnonymousClass3(this.$parameters, this.$callback, jf3Var);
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
                B2BMagicLinksImpl b2BMagicLinksImpl = B2BMagicLinksImpl.this;
                B2BMagicLinks.AuthParameters authParameters = this.$parameters;
                this.label = 1;
                obj = b2BMagicLinksImpl.authenticate(authParameters, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.magicLinks.B2BMagicLinksImpl$authenticateCompletable$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.magicLinks.B2BMagicLinksImpl$authenticateCompletable$1", f = "B2BMagicLinksImpl.kt", l = {64}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ B2BMagicLinks.AuthParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(B2BMagicLinks.AuthParameters authParameters, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return B2BMagicLinksImpl.this.new AnonymousClass1(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BEMLAuthenticateData>> jf3Var) {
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
            B2BMagicLinksImpl b2BMagicLinksImpl = B2BMagicLinksImpl.this;
            B2BMagicLinks.AuthParameters authParameters = this.$parameters;
            this.label = 1;
            Object objAuthenticate = b2BMagicLinksImpl.authenticate(authParameters, this);
            zh3 zh3Var = zh3.a;
            return objAuthenticate == zh3Var ? zh3Var : objAuthenticate;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.magicLinks.B2BMagicLinksImpl$discoveryAuthenticate$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.magicLinks.B2BMagicLinksImpl$discoveryAuthenticate$2", f = "B2BMagicLinksImpl.kt", l = {74}, m = "invokeSuspend")
    public static final class C00432 extends utb implements bb5 {
        final /* synthetic */ String $codeVerifier;
        final /* synthetic */ B2BMagicLinks.DiscoveryAuthenticateParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00432(B2BMagicLinks.DiscoveryAuthenticateParameters discoveryAuthenticateParameters, String str, jf3<? super C00432> jf3Var) {
            super(2, jf3Var);
            this.$parameters = discoveryAuthenticateParameters;
            this.$codeVerifier = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return B2BMagicLinksImpl.this.new C00432(this.$parameters, this.$codeVerifier, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<DiscoveryAuthenticateResponseData>> jf3Var) {
            return ((C00432) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchB2BApi.MagicLinks.Discovery discovery = B2BMagicLinksImpl.this.discoveryApi;
                String token = this.$parameters.getToken();
                String str = this.$codeVerifier;
                this.label = 1;
                obj = discovery.authenticate(token, str, this);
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
            B2BMagicLinksImpl b2BMagicLinksImpl = B2BMagicLinksImpl.this;
            StytchResult stytchResult = (StytchResult) obj;
            b2BMagicLinksImpl.sessionStorage.setLastAuthMethodUsed$sdk_release(B2BAuthMethod.EMAIL_MAGIC_LINKS);
            b2BMagicLinksImpl.pkcePairManager.clearPKCECodePair();
            if (stytchResult instanceof StytchResult.Success) {
                b2BMagicLinksImpl.sessionStorage.setIntermediateSessionToken$sdk_release(((DiscoveryAuthenticateResponseData) ((StytchResult.Success) stytchResult).getValue()).getIntermediateSessionToken());
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.magicLinks.B2BMagicLinksImpl$discoveryAuthenticate$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.magicLinks.B2BMagicLinksImpl$discoveryAuthenticate$3", f = "B2BMagicLinksImpl.kt", l = {92}, m = "invokeSuspend")
    public static final class C00443 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ B2BMagicLinks.DiscoveryAuthenticateParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00443(B2BMagicLinks.DiscoveryAuthenticateParameters discoveryAuthenticateParameters, Function1 function1, jf3<? super C00443> jf3Var) {
            super(2, jf3Var);
            this.$parameters = discoveryAuthenticateParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return B2BMagicLinksImpl.this.new C00443(this.$parameters, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C00443) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                B2BMagicLinksImpl b2BMagicLinksImpl = B2BMagicLinksImpl.this;
                B2BMagicLinks.DiscoveryAuthenticateParameters discoveryAuthenticateParameters = this.$parameters;
                this.label = 1;
                obj = b2BMagicLinksImpl.discoveryAuthenticate(discoveryAuthenticateParameters, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.magicLinks.B2BMagicLinksImpl$discoveryAuthenticateCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.magicLinks.B2BMagicLinksImpl$discoveryAuthenticateCompletable$1", f = "B2BMagicLinksImpl.kt", l = {102}, m = "invokeSuspend")
    public static final class C00451 extends utb implements bb5 {
        final /* synthetic */ B2BMagicLinks.DiscoveryAuthenticateParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00451(B2BMagicLinks.DiscoveryAuthenticateParameters discoveryAuthenticateParameters, jf3<? super C00451> jf3Var) {
            super(2, jf3Var);
            this.$parameters = discoveryAuthenticateParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return B2BMagicLinksImpl.this.new C00451(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<DiscoveryAuthenticateResponseData>> jf3Var) {
            return ((C00451) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            B2BMagicLinksImpl b2BMagicLinksImpl = B2BMagicLinksImpl.this;
            B2BMagicLinks.DiscoveryAuthenticateParameters discoveryAuthenticateParameters = this.$parameters;
            this.label = 1;
            Object objDiscoveryAuthenticate = b2BMagicLinksImpl.discoveryAuthenticate(discoveryAuthenticateParameters, this);
            zh3 zh3Var = zh3.a;
            return objDiscoveryAuthenticate == zh3Var ? zh3Var : objDiscoveryAuthenticate;
        }
    }

    public B2BMagicLinksImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, B2BSessionStorage b2BSessionStorage, StytchB2BApi.MagicLinks.Email email, StytchB2BApi.MagicLinks.Discovery discovery, PKCEPairManager pKCEPairManager) {
        xh3Var.getClass();
        stytchDispatchers.getClass();
        b2BSessionStorage.getClass();
        email.getClass();
        discovery.getClass();
        pKCEPairManager.getClass();
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.sessionStorage = b2BSessionStorage;
        this.emailApi = email;
        this.discoveryApi = discovery;
        this.pkcePairManager = pKCEPairManager;
        this.email = new EmailMagicLinksImpl();
    }

    @Override // com.stytch.sdk.b2b.magicLinks.B2BMagicLinks
    public void authenticate(B2BMagicLinks.AuthParameters authParameters, Function1 function1) {
        authParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new AnonymousClass3(authParameters, function1, null), 2);
    }

    @Override // com.stytch.sdk.b2b.magicLinks.B2BMagicLinks
    public CompletableFuture<StytchResult<B2BEMLAuthenticateData>> authenticateCompletable(B2BMagicLinks.AuthParameters authParameters) {
        authParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new AnonymousClass1(authParameters, null), 3));
    }

    @Override // com.stytch.sdk.b2b.magicLinks.B2BMagicLinks
    public Object discoveryAuthenticate(B2BMagicLinks.DiscoveryAuthenticateParameters discoveryAuthenticateParameters, jf3<? super StytchResult<DiscoveryAuthenticateResponseData>> jf3Var) {
        String codeVerifier;
        PKCECodePair pKCECodePair = this.pkcePairManager.getPKCECodePair();
        return (pKCECodePair == null || (codeVerifier = pKCECodePair.getCodeVerifier()) == null) ? new StytchResult.Error(new StytchMissingPKCEError(null)) : wye.g(this.dispatchers.getIo(), new C00432(discoveryAuthenticateParameters, codeVerifier, null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.magicLinks.B2BMagicLinks
    public CompletableFuture<StytchResult<DiscoveryAuthenticateResponseData>> discoveryAuthenticateCompletable(B2BMagicLinks.DiscoveryAuthenticateParameters discoveryAuthenticateParameters) {
        discoveryAuthenticateParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C00451(discoveryAuthenticateParameters, null), 3));
    }

    @Override // com.stytch.sdk.b2b.magicLinks.B2BMagicLinks
    public B2BMagicLinks.EmailMagicLinks getEmail() {
        return this.email;
    }

    @Override // com.stytch.sdk.b2b.magicLinks.B2BMagicLinks
    public Object authenticate(B2BMagicLinks.AuthParameters authParameters, jf3<? super StytchResult<B2BEMLAuthenticateData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new AnonymousClass2(authParameters, null), jf3Var);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public final class EmailMagicLinksImpl implements B2BMagicLinks.EmailMagicLinks {
        public EmailMagicLinksImpl() {
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.stytch.sdk.b2b.magicLinks.B2BMagicLinks.EmailMagicLinks
        public Object discoverySend(B2BMagicLinks.EmailMagicLinks.DiscoverySendParameters discoverySendParameters, jf3<? super StytchResult<BasicData>> jf3Var) {
            B2BMagicLinksImpl$EmailMagicLinksImpl$discoverySend$1 b2BMagicLinksImpl$EmailMagicLinksImpl$discoverySend$1;
            oo9 oo9Var;
            if (jf3Var instanceof B2BMagicLinksImpl$EmailMagicLinksImpl$discoverySend$1) {
                b2BMagicLinksImpl$EmailMagicLinksImpl$discoverySend$1 = (B2BMagicLinksImpl$EmailMagicLinksImpl$discoverySend$1) jf3Var;
                int i = b2BMagicLinksImpl$EmailMagicLinksImpl$discoverySend$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    b2BMagicLinksImpl$EmailMagicLinksImpl$discoverySend$1.label = i - Integer.MIN_VALUE;
                } else {
                    b2BMagicLinksImpl$EmailMagicLinksImpl$discoverySend$1 = new B2BMagicLinksImpl$EmailMagicLinksImpl$discoverySend$1(this, jf3Var);
                }
            } else {
                b2BMagicLinksImpl$EmailMagicLinksImpl$discoverySend$1 = new B2BMagicLinksImpl$EmailMagicLinksImpl$discoverySend$1(this, jf3Var);
            }
            Object obj = b2BMagicLinksImpl$EmailMagicLinksImpl$discoverySend$1.result;
            int i2 = b2BMagicLinksImpl$EmailMagicLinksImpl$discoverySend$1.label;
            if (i2 == 0) {
                oo9 oo9VarL = ksb.l(obj);
                oh3 io2 = B2BMagicLinksImpl.this.dispatchers.getIo();
                B2BMagicLinksImpl$EmailMagicLinksImpl$discoverySend$2 b2BMagicLinksImpl$EmailMagicLinksImpl$discoverySend$2 = new B2BMagicLinksImpl$EmailMagicLinksImpl$discoverySend$2(B2BMagicLinksImpl.this, oo9VarL, discoverySendParameters, null);
                b2BMagicLinksImpl$EmailMagicLinksImpl$discoverySend$1.L$0 = oo9VarL;
                b2BMagicLinksImpl$EmailMagicLinksImpl$discoverySend$1.label = 1;
                Object objG = wye.g(io2, b2BMagicLinksImpl$EmailMagicLinksImpl$discoverySend$2, b2BMagicLinksImpl$EmailMagicLinksImpl$discoverySend$1);
                zh3 zh3Var = zh3.a;
                if (objG == zh3Var) {
                    return zh3Var;
                }
                oo9Var = oo9VarL;
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oo9Var = (oo9) b2BMagicLinksImpl$EmailMagicLinksImpl$discoverySend$1.L$0;
                mwc.g(obj);
            }
            return oo9Var.a;
        }

        @Override // com.stytch.sdk.b2b.magicLinks.B2BMagicLinks.EmailMagicLinks
        public CompletableFuture<StytchResult<BasicData>> discoverySendCompletable(B2BMagicLinks.EmailMagicLinks.DiscoverySendParameters discoverySendParameters) {
            discoverySendParameters.getClass();
            return x09.a(wye.a(B2BMagicLinksImpl.this.externalScope, null, null, new B2BMagicLinksImpl$EmailMagicLinksImpl$discoverySendCompletable$1(this, discoverySendParameters, null), 3));
        }

        @Override // com.stytch.sdk.b2b.magicLinks.B2BMagicLinks.EmailMagicLinks
        public void invite(B2BMagicLinks.EmailMagicLinks.InviteParameters inviteParameters, Function1 function1) {
            inviteParameters.getClass();
            function1.getClass();
            wye.e(B2BMagicLinksImpl.this.externalScope, B2BMagicLinksImpl.this.dispatchers.getUi(), null, new B2BMagicLinksImpl$EmailMagicLinksImpl$invite$3(this, inviteParameters, function1, null), 2);
        }

        @Override // com.stytch.sdk.b2b.magicLinks.B2BMagicLinks.EmailMagicLinks
        public CompletableFuture<StytchResult<MemberResponseData>> inviteCompletable(B2BMagicLinks.EmailMagicLinks.InviteParameters inviteParameters) {
            inviteParameters.getClass();
            return x09.a(wye.a(B2BMagicLinksImpl.this.externalScope, null, null, new B2BMagicLinksImpl$EmailMagicLinksImpl$inviteCompletable$1(this, inviteParameters, null), 3));
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.stytch.sdk.b2b.magicLinks.B2BMagicLinks.EmailMagicLinks
        public Object loginOrSignup(B2BMagicLinks.EmailMagicLinks.Parameters parameters, jf3<? super StytchResult<BasicData>> jf3Var) {
            B2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$1 b2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$1;
            oo9 oo9Var;
            if (jf3Var instanceof B2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$1) {
                b2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$1 = (B2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$1) jf3Var;
                int i = b2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    b2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$1.label = i - Integer.MIN_VALUE;
                } else {
                    b2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$1 = new B2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$1(this, jf3Var);
                }
            } else {
                b2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$1 = new B2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$1(this, jf3Var);
            }
            Object obj = b2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$1.result;
            int i2 = b2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$1.label;
            if (i2 == 0) {
                oo9 oo9VarL = ksb.l(obj);
                oh3 io2 = B2BMagicLinksImpl.this.dispatchers.getIo();
                B2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$2 b2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$2 = new B2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$2(B2BMagicLinksImpl.this, oo9VarL, parameters, null);
                b2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$1.L$0 = oo9VarL;
                b2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$1.label = 1;
                Object objG = wye.g(io2, b2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$2, b2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$1);
                zh3 zh3Var = zh3.a;
                if (objG == zh3Var) {
                    return zh3Var;
                }
                oo9Var = oo9VarL;
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oo9Var = (oo9) b2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$1.L$0;
                mwc.g(obj);
            }
            return oo9Var.a;
        }

        @Override // com.stytch.sdk.b2b.magicLinks.B2BMagicLinks.EmailMagicLinks
        public CompletableFuture<StytchResult<BasicData>> loginOrSignupCompletable(B2BMagicLinks.EmailMagicLinks.Parameters parameters) {
            parameters.getClass();
            return x09.a(wye.a(B2BMagicLinksImpl.this.externalScope, null, null, new B2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignupCompletable$1(this, parameters, null), 3));
        }

        @Override // com.stytch.sdk.b2b.magicLinks.B2BMagicLinks.EmailMagicLinks
        public Object invite(B2BMagicLinks.EmailMagicLinks.InviteParameters inviteParameters, jf3<? super StytchResult<MemberResponseData>> jf3Var) {
            return wye.g(B2BMagicLinksImpl.this.dispatchers.getIo(), new B2BMagicLinksImpl$EmailMagicLinksImpl$invite$2(B2BMagicLinksImpl.this, inviteParameters, null), jf3Var);
        }

        @Override // com.stytch.sdk.b2b.magicLinks.B2BMagicLinks.EmailMagicLinks
        public void discoverySend(B2BMagicLinks.EmailMagicLinks.DiscoverySendParameters discoverySendParameters, Function1 function1) {
            discoverySendParameters.getClass();
            function1.getClass();
            wye.e(B2BMagicLinksImpl.this.externalScope, B2BMagicLinksImpl.this.dispatchers.getUi(), null, new B2BMagicLinksImpl$EmailMagicLinksImpl$discoverySend$3(this, discoverySendParameters, function1, null), 2);
        }

        @Override // com.stytch.sdk.b2b.magicLinks.B2BMagicLinks.EmailMagicLinks
        public void loginOrSignup(B2BMagicLinks.EmailMagicLinks.Parameters parameters, Function1 function1) {
            parameters.getClass();
            function1.getClass();
            wye.e(B2BMagicLinksImpl.this.externalScope, B2BMagicLinksImpl.this.dispatchers.getUi(), null, new B2BMagicLinksImpl$EmailMagicLinksImpl$loginOrSignup$3(this, parameters, function1, null), 2);
        }
    }

    @Override // com.stytch.sdk.b2b.magicLinks.B2BMagicLinks
    public void discoveryAuthenticate(B2BMagicLinks.DiscoveryAuthenticateParameters discoveryAuthenticateParameters, Function1 function1) {
        discoveryAuthenticateParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C00443(discoveryAuthenticateParameters, function1, null), 2);
    }
}
