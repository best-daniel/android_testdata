package com.stytch.sdk.b2b.sso;

import android.content.Intent;
import android.net.Uri;
import com.stytch.sdk.b2b.B2BAuthMethod;
import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.extensions.StytchResultExtKt;
import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.b2b.network.models.B2BSSODeleteConnectionResponseData;
import com.stytch.sdk.b2b.network.models.B2BSSODiscoveryConnectionResponseData;
import com.stytch.sdk.b2b.network.models.B2BSSOGetConnectionsResponseData;
import com.stytch.sdk.b2b.network.models.B2BSSOOIDCCreateConnectionResponseData;
import com.stytch.sdk.b2b.network.models.B2BSSOOIDCUpdateConnectionResponseData;
import com.stytch.sdk.b2b.network.models.B2BSSOSAMLCreateConnectionResponseData;
import com.stytch.sdk.b2b.network.models.B2BSSOSAMLDeleteVerificationCertificateResponseData;
import com.stytch.sdk.b2b.network.models.B2BSSOSAMLUpdateConnectionByURLResponseData;
import com.stytch.sdk.b2b.network.models.B2BSSOSAMLUpdateConnectionResponseData;
import com.stytch.sdk.b2b.network.models.SSOAuthenticateResponseData;
import com.stytch.sdk.b2b.sessions.B2BSessionStorage;
import com.stytch.sdk.common.EndpointOptions;
import com.stytch.sdk.common.PKCECodePair;
import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.errors.NoActivityProvided;
import com.stytch.sdk.common.errors.StytchMissingPKCEError;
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
import defpackage.xb;
import defpackage.xh3;
import defpackage.zh3;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SSOImpl implements SSO {
    public static final int $stable = 8;
    private final StytchB2BApi.SSO api;
    private final StytchDispatchers dispatchers;
    private final xh3 externalScope;
    private final SSO.OIDC oidc;
    private final PKCEPairManager pkcePairManager;
    private final ProvidedReceiverManager providedReceiverManager;
    private final SSO.SAML saml;
    private final B2BSessionStorage sessionStorage;

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sso.SSOImpl$authenticate$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sso.SSOImpl$authenticate$2", f = "SSOImpl.kt", l = {121}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        final /* synthetic */ String $codeVerifier;
        final /* synthetic */ SSO.AuthenticateParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(SSO.AuthenticateParams authenticateParams, String str, jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
            this.$params = authenticateParams;
            this.$codeVerifier = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SSOImpl.this.new AnonymousClass2(this.$params, this.$codeVerifier, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<SSOAuthenticateResponseData>> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            AnonymousClass2 anonymousClass2;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchB2BApi.SSO sso = SSOImpl.this.api;
                String ssoToken = this.$params.getSsoToken();
                int sessionDurationMinutes = this.$params.getSessionDurationMinutes();
                String str = this.$codeVerifier;
                String intermediateSessionToken = SSOImpl.this.sessionStorage.getIntermediateSessionToken();
                Locale locale = this.$params.getLocale();
                this.label = 1;
                anonymousClass2 = this;
                obj = sso.authenticate(ssoToken, sessionDurationMinutes, str, intermediateSessionToken, locale, anonymousClass2);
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
            SSOImpl sSOImpl = SSOImpl.this;
            sSOImpl.pkcePairManager.clearPKCECodePair();
            sSOImpl.sessionStorage.setLastAuthMethodUsed$sdk_release(B2BAuthMethod.SSO);
            StytchResultExtKt.launchSessionUpdater((StytchResult) obj, sSOImpl.dispatchers, sSOImpl.sessionStorage);
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sso.SSOImpl$authenticate$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sso.SSOImpl$authenticate$3", f = "SSOImpl.kt", l = {140}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ SSO.AuthenticateParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(SSO.AuthenticateParams authenticateParams, Function1 function1, jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
            this.$params = authenticateParams;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SSOImpl.this.new AnonymousClass3(this.$params, this.$callback, jf3Var);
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
                SSOImpl sSOImpl = SSOImpl.this;
                SSO.AuthenticateParams authenticateParams = this.$params;
                this.label = 1;
                obj = sSOImpl.authenticate(authenticateParams, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sso.SSOImpl$authenticateCompletable$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sso.SSOImpl$authenticateCompletable$1", f = "SSOImpl.kt", l = {148}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ SSO.AuthenticateParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SSO.AuthenticateParams authenticateParams, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$params = authenticateParams;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SSOImpl.this.new AnonymousClass1(this.$params, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<SSOAuthenticateResponseData>> jf3Var) {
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
            SSOImpl sSOImpl = SSOImpl.this;
            SSO.AuthenticateParams authenticateParams = this.$params;
            this.label = 1;
            Object objAuthenticate = sSOImpl.authenticate(authenticateParams, this);
            zh3 zh3Var = zh3.a;
            return objAuthenticate == zh3Var ? zh3Var : objAuthenticate;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sso.SSOImpl$deleteConnection$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sso.SSOImpl$deleteConnection$2", f = "SSOImpl.kt", l = {170}, m = "invokeSuspend")
    public static final class C01232 extends utb implements bb5 {
        final /* synthetic */ String $connectionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01232(String str, jf3<? super C01232> jf3Var) {
            super(2, jf3Var);
            this.$connectionId = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SSOImpl.this.new C01232(this.$connectionId, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSSODeleteConnectionResponseData>> jf3Var) {
            return ((C01232) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            StytchB2BApi.SSO sso = SSOImpl.this.api;
            String str = this.$connectionId;
            this.label = 1;
            Object objDeleteConnection = sso.deleteConnection(str, this);
            zh3 zh3Var = zh3.a;
            return objDeleteConnection == zh3Var ? zh3Var : objDeleteConnection;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sso.SSOImpl$deleteConnection$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sso.SSOImpl$deleteConnection$3", f = "SSOImpl.kt", l = {178}, m = "invokeSuspend")
    public static final class C01243 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ String $connectionId;
        Object L$0;
        int label;
        final /* synthetic */ SSOImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01243(Function1 function1, SSOImpl sSOImpl, String str, jf3<? super C01243> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = sSOImpl;
            this.$connectionId = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C01243(this.$callback, this.this$0, this.$connectionId, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01243) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Function1 function2 = this.$callback;
                SSOImpl sSOImpl = this.this$0;
                String str = this.$connectionId;
                this.L$0 = function2;
                this.label = 1;
                Object objDeleteConnection = sSOImpl.deleteConnection(str, this);
                zh3 zh3Var = zh3.a;
                if (objDeleteConnection == zh3Var) {
                    return zh3Var;
                }
                obj = objDeleteConnection;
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sso.SSOImpl$deleteConnectionCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sso.SSOImpl$deleteConnectionCompletable$1", f = "SSOImpl.kt", l = {185}, m = "invokeSuspend")
    public static final class C01251 extends utb implements bb5 {
        final /* synthetic */ String $connectionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01251(String str, jf3<? super C01251> jf3Var) {
            super(2, jf3Var);
            this.$connectionId = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SSOImpl.this.new C01251(this.$connectionId, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSSODeleteConnectionResponseData>> jf3Var) {
            return ((C01251) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            SSOImpl sSOImpl = SSOImpl.this;
            String str = this.$connectionId;
            this.label = 1;
            Object objDeleteConnection = sSOImpl.deleteConnection(str, this);
            zh3 zh3Var = zh3.a;
            return objDeleteConnection == zh3Var ? zh3Var : objDeleteConnection;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sso.SSOImpl$discoverConnections$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sso.SSOImpl$discoverConnections$2", f = "SSOImpl.kt", l = {190}, m = "invokeSuspend")
    public static final class C01262 extends utb implements bb5 {
        final /* synthetic */ String $emailAddress;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01262(String str, jf3<? super C01262> jf3Var) {
            super(2, jf3Var);
            this.$emailAddress = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SSOImpl.this.new C01262(this.$emailAddress, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSSODiscoveryConnectionResponseData>> jf3Var) {
            return ((C01262) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            StytchB2BApi.SSO sso = SSOImpl.this.api;
            String str = this.$emailAddress;
            this.label = 1;
            Object objDiscoveryConnections = sso.discoveryConnections(str, this);
            zh3 zh3Var = zh3.a;
            return objDiscoveryConnections == zh3Var ? zh3Var : objDiscoveryConnections;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sso.SSOImpl$discoverConnections$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sso.SSOImpl$discoverConnections$3", f = "SSOImpl.kt", l = {198}, m = "invokeSuspend")
    public static final class C01273 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ String $emailAddress;
        Object L$0;
        int label;
        final /* synthetic */ SSOImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01273(Function1 function1, SSOImpl sSOImpl, String str, jf3<? super C01273> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = sSOImpl;
            this.$emailAddress = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C01273(this.$callback, this.this$0, this.$emailAddress, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01273) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Function1 function2 = this.$callback;
                SSOImpl sSOImpl = this.this$0;
                String str = this.$emailAddress;
                this.L$0 = function2;
                this.label = 1;
                Object objDiscoverConnections = sSOImpl.discoverConnections(str, this);
                zh3 zh3Var = zh3.a;
                if (objDiscoverConnections == zh3Var) {
                    return zh3Var;
                }
                obj = objDiscoverConnections;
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sso.SSOImpl$discoverConnectionsCompletable$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sso.SSOImpl$discoverConnectionsCompletable$2", f = "SSOImpl.kt", l = {205}, m = "invokeSuspend")
    public static final class C01282 extends utb implements bb5 {
        final /* synthetic */ String $emailAddress;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01282(String str, jf3<? super C01282> jf3Var) {
            super(2, jf3Var);
            this.$emailAddress = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SSOImpl.this.new C01282(this.$emailAddress, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSSODiscoveryConnectionResponseData>> jf3Var) {
            return ((C01282) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            SSOImpl sSOImpl = SSOImpl.this;
            String str = this.$emailAddress;
            this.label = 1;
            Object objDiscoverConnections = sSOImpl.discoverConnections(str, this);
            zh3 zh3Var = zh3.a;
            return objDiscoverConnections == zh3Var ? zh3Var : objDiscoverConnections;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sso.SSOImpl$getConnections$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sso.SSOImpl$getConnections$2", f = "SSOImpl.kt", l = {153}, m = "invokeSuspend")
    public static final class C01292 extends utb implements bb5 {
        int label;

        public C01292(jf3<? super C01292> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SSOImpl.this.new C01292(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSSOGetConnectionsResponseData>> jf3Var) {
            return ((C01292) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            StytchB2BApi.SSO sso = SSOImpl.this.api;
            this.label = 1;
            Object connections = sso.getConnections(this);
            zh3 zh3Var = zh3.a;
            return connections == zh3Var ? zh3Var : connections;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sso.SSOImpl$getConnections$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sso.SSOImpl$getConnections$3", f = "SSOImpl.kt", l = {158}, m = "invokeSuspend")
    public static final class C01303 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        Object L$0;
        int label;
        final /* synthetic */ SSOImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01303(Function1 function1, SSOImpl sSOImpl, jf3<? super C01303> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = sSOImpl;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C01303(this.$callback, this.this$0, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01303) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Function1 function2 = this.$callback;
                SSOImpl sSOImpl = this.this$0;
                this.L$0 = function2;
                this.label = 1;
                Object connections = sSOImpl.getConnections(this);
                zh3 zh3Var = zh3.a;
                if (connections == zh3Var) {
                    return zh3Var;
                }
                obj = connections;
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sso.SSOImpl$getConnectionsCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sso.SSOImpl$getConnectionsCompletable$1", f = "SSOImpl.kt", l = {165}, m = "invokeSuspend")
    public static final class C01311 extends utb implements bb5 {
        int label;

        public C01311(jf3<? super C01311> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SSOImpl.this.new C01311(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSSOGetConnectionsResponseData>> jf3Var) {
            return ((C01311) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            SSOImpl sSOImpl = SSOImpl.this;
            this.label = 1;
            Object connections = sSOImpl.getConnections(this);
            zh3 zh3Var = zh3.a;
            return connections == zh3Var ? zh3Var : connections;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sso.SSOImpl$getTokenForProvider$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sso.SSOImpl$getTokenForProvider$3", f = "SSOImpl.kt", l = {104}, m = "invokeSuspend")
    public static final class C01323 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ SSO.GetTokenForProviderParams $parameters;
        Object L$0;
        int label;
        final /* synthetic */ SSOImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01323(Function1 function1, SSOImpl sSOImpl, SSO.GetTokenForProviderParams getTokenForProviderParams, jf3<? super C01323> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = sSOImpl;
            this.$parameters = getTokenForProviderParams;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C01323(this.$callback, this.this$0, this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01323) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Function1 function2 = this.$callback;
                SSOImpl sSOImpl = this.this$0;
                SSO.GetTokenForProviderParams getTokenForProviderParams = this.$parameters;
                this.L$0 = function2;
                this.label = 1;
                Object tokenForProvider = sSOImpl.getTokenForProvider(getTokenForProviderParams, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sso.SSOImpl$getTokenForProviderCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sso.SSOImpl$getTokenForProviderCompletable$1", f = "SSOImpl.kt", l = {113}, m = "invokeSuspend")
    public static final class C01331 extends utb implements bb5 {
        final /* synthetic */ SSO.GetTokenForProviderParams $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01331(SSO.GetTokenForProviderParams getTokenForProviderParams, jf3<? super C01331> jf3Var) {
            super(2, jf3Var);
            this.$parameters = getTokenForProviderParams;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SSOImpl.this.new C01331(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<String>> jf3Var) {
            return ((C01331) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            SSOImpl sSOImpl = SSOImpl.this;
            SSO.GetTokenForProviderParams getTokenForProviderParams = this.$parameters;
            this.label = 1;
            Object tokenForProvider = sSOImpl.getTokenForProvider(getTokenForProviderParams, this);
            zh3 zh3Var = zh3.a;
            return tokenForProvider == zh3Var ? zh3Var : tokenForProvider;
        }
    }

    public SSOImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, B2BSessionStorage b2BSessionStorage, StytchB2BApi.SSO sso, PKCEPairManager pKCEPairManager, ProvidedReceiverManager providedReceiverManager) {
        xh3Var.getClass();
        stytchDispatchers.getClass();
        b2BSessionStorage.getClass();
        sso.getClass();
        pKCEPairManager.getClass();
        providedReceiverManager.getClass();
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.sessionStorage = b2BSessionStorage;
        this.api = sso;
        this.pkcePairManager = pKCEPairManager;
        this.providedReceiverManager = providedReceiverManager;
        this.saml = new SAMLImpl();
        this.oidc = new OIDCImpl();
    }

    @Override // com.stytch.sdk.b2b.sso.SSO
    public Object authenticate(SSO.AuthenticateParams authenticateParams, jf3<? super StytchResult<SSOAuthenticateResponseData>> jf3Var) {
        String codeVerifier;
        PKCECodePair pKCECodePair = this.pkcePairManager.getPKCECodePair();
        return (pKCECodePair == null || (codeVerifier = pKCECodePair.getCodeVerifier()) == null) ? new StytchResult.Error(new StytchMissingPKCEError(null)) : wye.g(this.dispatchers.getIo(), new AnonymousClass2(authenticateParams, codeVerifier, null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.sso.SSO
    public CompletableFuture<StytchResult<SSOAuthenticateResponseData>> authenticateCompletable(SSO.AuthenticateParams authenticateParams) {
        authenticateParams.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new AnonymousClass1(authenticateParams, null), 3));
    }

    @Override // com.stytch.sdk.b2b.sso.SSO
    public void deleteConnection(String str, Function1 function1) {
        str.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01243(function1, this, str, null), 2);
    }

    @Override // com.stytch.sdk.b2b.sso.SSO
    public CompletableFuture<StytchResult<B2BSSODeleteConnectionResponseData>> deleteConnectionCompletable(String str) {
        str.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01251(str, null), 3));
    }

    @Override // com.stytch.sdk.b2b.sso.SSO
    public void discoverConnections(String str, Function1 function1) {
        str.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01273(function1, this, str, null), 2);
    }

    @Override // com.stytch.sdk.b2b.sso.SSO
    public Object discoverConnectionsCompletable(String str, jf3<? super CompletableFuture<StytchResult<B2BSSODiscoveryConnectionResponseData>>> jf3Var) {
        return x09.a(wye.a(this.externalScope, null, null, new C01282(str, null), 3));
    }

    @Override // com.stytch.sdk.b2b.sso.SSO
    public void getConnections(Function1 function1) {
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01303(function1, this, null), 2);
    }

    @Override // com.stytch.sdk.b2b.sso.SSO
    public CompletableFuture<StytchResult<B2BSSOGetConnectionsResponseData>> getConnectionsCompletable() {
        return x09.a(wye.a(this.externalScope, null, null, new C01311(null), 3));
    }

    @Override // com.stytch.sdk.b2b.sso.SSO
    public SSO.OIDC getOidc() {
        return this.oidc;
    }

    @Override // com.stytch.sdk.b2b.sso.SSO
    public SSO.SAML getSaml() {
        return this.saml;
    }

    @Override // com.stytch.sdk.b2b.sso.SSO
    public Object getTokenForProvider(SSO.GetTokenForProviderParams getTokenForProviderParams, jf3<? super StytchResult<String>> jf3Var) {
        final ji1 ji1Var = new ji1(1, kxe.j(jf3Var));
        ji1Var.u();
        lr8 receiverConfiguration$sdk_release = this.providedReceiverManager.getReceiverConfiguration$sdk_release(ji1Var);
        g23 g23Var = (g23) receiverConfiguration$sdk_release.a;
        xb xbVar = (xb) receiverConfiguration$sdk_release.b;
        if (g23Var == null || xbVar == null) {
            ji1Var.k(new StytchResult.Error(NoActivityProvided.INSTANCE), new Function3() { // from class: com.stytch.sdk.b2b.sso.SSOImpl$getTokenForProvider$2$1$1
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
            StytchB2BClient stytchB2BClient = StytchB2BClient.INSTANCE;
            String cnameDomain = stytchB2BClient.getConfigurationManager$sdk_release().getBootstrapData$sdk_release().getCnameDomain();
            EndpointOptions endpointOptions = stytchB2BClient.getConfigurationManager$sdk_release().getOptions$sdk_release().getEndpointOptions();
            StytchB2BApi stytchB2BApi = StytchB2BApi.INSTANCE;
            String apiUrl = GetApiUrlKt.getApiUrl(cnameDomain, endpointOptions, stytchB2BApi.isTestToken$sdk_release());
            Uri uriBuildUri = URIHelpersKt.buildUri(apiUrl + "public/sso/start", jq7.g(new lr8("connection_id", getTokenForProviderParams.getConnectionId()), new lr8("public_token", stytchB2BApi.getPublicToken$sdk_release()), new lr8("pkce_code_challenge", this.pkcePairManager.generateAndReturnPKCECodePair().getCodeChallenge()), new lr8("login_redirect_url", getTokenForProviderParams.getLoginRedirectUrl()), new lr8("signup_redirect_url", getTokenForProviderParams.getSignupRedirectUrl())));
            Intent intentCreateBaseIntent$sdk_release = SSOManagerActivity.Companion.createBaseIntent$sdk_release(g23Var);
            intentCreateBaseIntent$sdk_release.putExtra(SSOManagerActivity.URI_KEY, uriBuildUri.toString());
            xbVar.a(intentCreateBaseIntent$sdk_release, null);
        }
        return ji1Var.s();
    }

    @Override // com.stytch.sdk.b2b.sso.SSO
    public CompletableFuture<StytchResult<String>> getTokenForProviderCompletable(SSO.GetTokenForProviderParams getTokenForProviderParams) {
        getTokenForProviderParams.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01331(getTokenForProviderParams, null), 3));
    }

    @Override // com.stytch.sdk.b2b.sso.SSO
    public void setSSOReceiverActivity(g23 g23Var) {
        this.providedReceiverManager.configureReceiver$sdk_release(g23Var);
    }

    @Override // com.stytch.sdk.b2b.sso.SSO
    public void start(SSO.StartParams startParams) {
        startParams.getClass();
        StytchB2BClient stytchB2BClient = StytchB2BClient.INSTANCE;
        String cnameDomain = stytchB2BClient.getConfigurationManager$sdk_release().getBootstrapData$sdk_release().getCnameDomain();
        EndpointOptions endpointOptions = stytchB2BClient.getConfigurationManager$sdk_release().getOptions$sdk_release().getEndpointOptions();
        StytchB2BApi stytchB2BApi = StytchB2BApi.INSTANCE;
        String apiUrl = GetApiUrlKt.getApiUrl(cnameDomain, endpointOptions, stytchB2BApi.isTestToken$sdk_release());
        Uri uriBuildUri = URIHelpersKt.buildUri(apiUrl + "public/sso/start", jq7.g(new lr8("connection_id", startParams.getConnectionId()), new lr8("public_token", stytchB2BApi.getPublicToken$sdk_release()), new lr8("pkce_code_challenge", this.pkcePairManager.generateAndReturnPKCECodePair().getCodeChallenge()), new lr8("login_redirect_url", startParams.getLoginRedirectUrl()), new lr8("signup_redirect_url", startParams.getSignupRedirectUrl())));
        Intent intentCreateBaseIntent$sdk_release = SSOManagerActivity.Companion.createBaseIntent$sdk_release(startParams.getContext());
        intentCreateBaseIntent$sdk_release.putExtra(SSOManagerActivity.URI_KEY, uriBuildUri.toString());
        startParams.getContext().startActivityForResult(intentCreateBaseIntent$sdk_release, startParams.getSsoAuthRequestIdentifier());
    }

    @Override // com.stytch.sdk.b2b.sso.SSO
    public Object getConnections(jf3<? super StytchResult<B2BSSOGetConnectionsResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C01292(null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.sso.SSO
    public Object deleteConnection(String str, jf3<? super StytchResult<B2BSSODeleteConnectionResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C01232(str, null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.sso.SSO
    public Object discoverConnections(String str, jf3<? super StytchResult<B2BSSODiscoveryConnectionResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C01262(str, null), jf3Var);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public final class OIDCImpl implements SSO.OIDC {
        public OIDCImpl() {
        }

        @Override // com.stytch.sdk.b2b.sso.SSO.OIDC
        public void createConnection(SSO.OIDC.CreateParameters createParameters, Function1 function1) {
            createParameters.getClass();
            function1.getClass();
            wye.e(SSOImpl.this.externalScope, SSOImpl.this.dispatchers.getUi(), null, new SSOImpl$OIDCImpl$createConnection$3(function1, this, createParameters, null), 2);
        }

        @Override // com.stytch.sdk.b2b.sso.SSO.OIDC
        public CompletableFuture<StytchResult<B2BSSOOIDCCreateConnectionResponseData>> createConnectionCompletable(SSO.OIDC.CreateParameters createParameters) {
            createParameters.getClass();
            return x09.a(wye.a(SSOImpl.this.externalScope, null, null, new SSOImpl$OIDCImpl$createConnectionCompletable$1(this, createParameters, null), 3));
        }

        @Override // com.stytch.sdk.b2b.sso.SSO.OIDC
        public void updateConnection(SSO.OIDC.UpdateParameters updateParameters, Function1 function1) {
            updateParameters.getClass();
            function1.getClass();
            wye.e(SSOImpl.this.externalScope, SSOImpl.this.dispatchers.getUi(), null, new SSOImpl$OIDCImpl$updateConnection$3(function1, this, updateParameters, null), 2);
        }

        @Override // com.stytch.sdk.b2b.sso.SSO.OIDC
        public CompletableFuture<StytchResult<B2BSSOOIDCUpdateConnectionResponseData>> updateConnectionCompletable(SSO.OIDC.UpdateParameters updateParameters) {
            updateParameters.getClass();
            return x09.a(wye.a(SSOImpl.this.externalScope, null, null, new SSOImpl$OIDCImpl$updateConnectionCompletable$1(this, updateParameters, null), 3));
        }

        @Override // com.stytch.sdk.b2b.sso.SSO.OIDC
        public Object createConnection(SSO.OIDC.CreateParameters createParameters, jf3<? super StytchResult<B2BSSOOIDCCreateConnectionResponseData>> jf3Var) {
            return wye.g(SSOImpl.this.dispatchers.getIo(), new SSOImpl$OIDCImpl$createConnection$2(SSOImpl.this, createParameters, null), jf3Var);
        }

        @Override // com.stytch.sdk.b2b.sso.SSO.OIDC
        public Object updateConnection(SSO.OIDC.UpdateParameters updateParameters, jf3<? super StytchResult<B2BSSOOIDCUpdateConnectionResponseData>> jf3Var) {
            return wye.g(SSOImpl.this.dispatchers.getIo(), new SSOImpl$OIDCImpl$updateConnection$2(SSOImpl.this, updateParameters, null), jf3Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public final class SAMLImpl implements SSO.SAML {
        public SAMLImpl() {
        }

        @Override // com.stytch.sdk.b2b.sso.SSO.SAML
        public void createConnection(SSO.SAML.CreateParameters createParameters, Function1 function1) {
            createParameters.getClass();
            function1.getClass();
            wye.e(SSOImpl.this.externalScope, SSOImpl.this.dispatchers.getUi(), null, new SSOImpl$SAMLImpl$createConnection$3(function1, this, createParameters, null), 2);
        }

        @Override // com.stytch.sdk.b2b.sso.SSO.SAML
        public CompletableFuture<StytchResult<B2BSSOSAMLCreateConnectionResponseData>> createConnectionCompletable(SSO.SAML.CreateParameters createParameters) {
            createParameters.getClass();
            return x09.a(wye.a(SSOImpl.this.externalScope, null, null, new SSOImpl$SAMLImpl$createConnectionCompletable$1(this, createParameters, null), 3));
        }

        @Override // com.stytch.sdk.b2b.sso.SSO.SAML
        public void deleteVerificationCertificate(SSO.SAML.DeleteVerificationCertificateParameters deleteVerificationCertificateParameters, Function1 function1) {
            deleteVerificationCertificateParameters.getClass();
            function1.getClass();
            wye.e(SSOImpl.this.externalScope, SSOImpl.this.dispatchers.getUi(), null, new SSOImpl$SAMLImpl$deleteVerificationCertificate$3(function1, this, deleteVerificationCertificateParameters, null), 2);
        }

        @Override // com.stytch.sdk.b2b.sso.SSO.SAML
        public CompletableFuture<StytchResult<B2BSSOSAMLDeleteVerificationCertificateResponseData>> deleteVerificationCertificateCompletable(SSO.SAML.DeleteVerificationCertificateParameters deleteVerificationCertificateParameters) {
            deleteVerificationCertificateParameters.getClass();
            return x09.a(wye.a(SSOImpl.this.externalScope, null, null, new SSOImpl$SAMLImpl$deleteVerificationCertificateCompletable$1(this, deleteVerificationCertificateParameters, null), 3));
        }

        @Override // com.stytch.sdk.b2b.sso.SSO.SAML
        public void updateConnection(SSO.SAML.UpdateParameters updateParameters, Function1 function1) {
            updateParameters.getClass();
            function1.getClass();
            wye.e(SSOImpl.this.externalScope, SSOImpl.this.dispatchers.getUi(), null, new SSOImpl$SAMLImpl$updateConnection$3(function1, this, updateParameters, null), 2);
        }

        @Override // com.stytch.sdk.b2b.sso.SSO.SAML
        public void updateConnectionByUrl(SSO.SAML.UpdateByURLParameters updateByURLParameters, Function1 function1) {
            updateByURLParameters.getClass();
            function1.getClass();
            wye.e(SSOImpl.this.externalScope, SSOImpl.this.dispatchers.getUi(), null, new SSOImpl$SAMLImpl$updateConnectionByUrl$3(function1, this, updateByURLParameters, null), 2);
        }

        @Override // com.stytch.sdk.b2b.sso.SSO.SAML
        public CompletableFuture<StytchResult<B2BSSOSAMLUpdateConnectionByURLResponseData>> updateConnectionByUrlCompletable(SSO.SAML.UpdateByURLParameters updateByURLParameters) {
            updateByURLParameters.getClass();
            return x09.a(wye.a(SSOImpl.this.externalScope, null, null, new SSOImpl$SAMLImpl$updateConnectionByUrlCompletable$1(this, updateByURLParameters, null), 3));
        }

        @Override // com.stytch.sdk.b2b.sso.SSO.SAML
        public CompletableFuture<StytchResult<B2BSSOSAMLUpdateConnectionResponseData>> updateConnectionCompletable(SSO.SAML.UpdateParameters updateParameters) {
            updateParameters.getClass();
            return x09.a(wye.a(SSOImpl.this.externalScope, null, null, new SSOImpl$SAMLImpl$updateConnectionCompletable$1(this, updateParameters, null), 3));
        }

        @Override // com.stytch.sdk.b2b.sso.SSO.SAML
        public Object createConnection(SSO.SAML.CreateParameters createParameters, jf3<? super StytchResult<B2BSSOSAMLCreateConnectionResponseData>> jf3Var) {
            return wye.g(SSOImpl.this.dispatchers.getIo(), new SSOImpl$SAMLImpl$createConnection$2(SSOImpl.this, createParameters, null), jf3Var);
        }

        @Override // com.stytch.sdk.b2b.sso.SSO.SAML
        public Object deleteVerificationCertificate(SSO.SAML.DeleteVerificationCertificateParameters deleteVerificationCertificateParameters, jf3<? super StytchResult<B2BSSOSAMLDeleteVerificationCertificateResponseData>> jf3Var) {
            return wye.g(SSOImpl.this.dispatchers.getIo(), new SSOImpl$SAMLImpl$deleteVerificationCertificate$2(SSOImpl.this, deleteVerificationCertificateParameters, null), jf3Var);
        }

        @Override // com.stytch.sdk.b2b.sso.SSO.SAML
        public Object updateConnection(SSO.SAML.UpdateParameters updateParameters, jf3<? super StytchResult<B2BSSOSAMLUpdateConnectionResponseData>> jf3Var) {
            return wye.g(SSOImpl.this.dispatchers.getIo(), new SSOImpl$SAMLImpl$updateConnection$2(SSOImpl.this, updateParameters, null), jf3Var);
        }

        @Override // com.stytch.sdk.b2b.sso.SSO.SAML
        public Object updateConnectionByUrl(SSO.SAML.UpdateByURLParameters updateByURLParameters, jf3<? super StytchResult<B2BSSOSAMLUpdateConnectionByURLResponseData>> jf3Var) {
            return wye.g(SSOImpl.this.dispatchers.getIo(), new SSOImpl$SAMLImpl$updateConnectionByUrl$2(SSOImpl.this, updateByURLParameters, null), jf3Var);
        }
    }

    @Override // com.stytch.sdk.b2b.sso.SSO
    public void authenticate(SSO.AuthenticateParams authenticateParams, Function1 function1) {
        authenticateParams.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new AnonymousClass3(authenticateParams, function1, null), 2);
    }

    public /* synthetic */ SSOImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, B2BSessionStorage b2BSessionStorage, StytchB2BApi.SSO sso, PKCEPairManager pKCEPairManager, ProvidedReceiverManager providedReceiverManager, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(xh3Var, stytchDispatchers, b2BSessionStorage, sso, pKCEPairManager, (i & 32) != 0 ? ProvidedReceiverManager.INSTANCE : providedReceiverManager);
    }

    @Override // com.stytch.sdk.b2b.sso.SSO
    public void getTokenForProvider(SSO.GetTokenForProviderParams getTokenForProviderParams, Function1 function1) {
        getTokenForProviderParams.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01323(function1, this, getTokenForProviderParams, null), 2);
    }
}
