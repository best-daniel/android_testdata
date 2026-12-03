package com.stytch.sdk.consumer.crypto;

import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.consumer.ConsumerAuthMethod;
import com.stytch.sdk.consumer.extensions.StytchResultExtKt;
import com.stytch.sdk.consumer.network.StytchApi;
import com.stytch.sdk.consumer.network.models.CryptoWalletAuthenticateStartResponseData;
import com.stytch.sdk.consumer.network.models.CryptoWalletType;
import com.stytch.sdk.consumer.network.models.CryptoWalletsAuthenticateResponseData;
import com.stytch.sdk.consumer.sessions.ConsumerSessionStorage;
import defpackage.bb5;
import defpackage.hc7;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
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
public final class CryptoWalletImpl implements CryptoWallet {
    public static final int $stable = 8;
    private final StytchApi.Crypto api;
    private final StytchDispatchers dispatchers;
    private final xh3 externalScope;
    private final ConsumerSessionStorage sessionStorage;

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.crypto.CryptoWalletImpl$authenticate$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.crypto.CryptoWalletImpl$authenticate$2", f = "CryptoWalletImpl.kt", l = {62}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        final /* synthetic */ CryptoWallet.AuthenticateParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(CryptoWallet.AuthenticateParameters authenticateParameters, jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authenticateParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return CryptoWalletImpl.this.new AnonymousClass2(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<CryptoWalletsAuthenticateResponseData>> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            AnonymousClass2 anonymousClass2;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchApi.Crypto crypto = CryptoWalletImpl.this.api;
                String cryptoWalletAddress = this.$parameters.getCryptoWalletAddress();
                CryptoWalletType cryptoWalletType = this.$parameters.getCryptoWalletType();
                String signature = this.$parameters.getSignature();
                int sessionDurationMinutes = this.$parameters.getSessionDurationMinutes();
                this.label = 1;
                anonymousClass2 = this;
                obj = crypto.authenticate(cryptoWalletAddress, cryptoWalletType, signature, sessionDurationMinutes, anonymousClass2);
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
            CryptoWalletImpl cryptoWalletImpl = CryptoWalletImpl.this;
            cryptoWalletImpl.sessionStorage.setLastAuthMethodUsed$sdk_release(ConsumerAuthMethod.CRYPTO);
            StytchResultExtKt.launchSessionUpdater((StytchResult) obj, cryptoWalletImpl.dispatchers, cryptoWalletImpl.sessionStorage);
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.crypto.CryptoWalletImpl$authenticate$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.crypto.CryptoWalletImpl$authenticate$3", f = "CryptoWalletImpl.kt", l = {78}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ CryptoWallet.AuthenticateParameters $parameters;
        Object L$0;
        int label;
        final /* synthetic */ CryptoWalletImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Function1 function1, CryptoWalletImpl cryptoWalletImpl, CryptoWallet.AuthenticateParameters authenticateParameters, jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = cryptoWalletImpl;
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
                CryptoWalletImpl cryptoWalletImpl = this.this$0;
                CryptoWallet.AuthenticateParameters authenticateParameters = this.$parameters;
                this.L$0 = function2;
                this.label = 1;
                Object objAuthenticate = cryptoWalletImpl.authenticate(authenticateParameters, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.crypto.CryptoWalletImpl$authenticateCompletable$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.crypto.CryptoWalletImpl$authenticateCompletable$1", f = "CryptoWalletImpl.kt", l = {87}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ CryptoWallet.AuthenticateParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CryptoWallet.AuthenticateParameters authenticateParameters, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authenticateParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return CryptoWalletImpl.this.new AnonymousClass1(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<CryptoWalletsAuthenticateResponseData>> jf3Var) {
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
            CryptoWalletImpl cryptoWalletImpl = CryptoWalletImpl.this;
            CryptoWallet.AuthenticateParameters authenticateParameters = this.$parameters;
            this.label = 1;
            Object objAuthenticate = cryptoWalletImpl.authenticate(authenticateParameters, this);
            zh3 zh3Var = zh3.a;
            return objAuthenticate == zh3Var ? zh3Var : objAuthenticate;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.crypto.CryptoWalletImpl$authenticateStart$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.crypto.CryptoWalletImpl$authenticateStart$2", f = "CryptoWalletImpl.kt", l = {hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER, 33}, m = "invokeSuspend")
    public static final class C01482 extends utb implements bb5 {
        final /* synthetic */ CryptoWallet.AuthenticateStartParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01482(CryptoWallet.AuthenticateStartParameters authenticateStartParameters, jf3<? super C01482> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authenticateStartParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return CryptoWalletImpl.this.new C01482(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<CryptoWalletAuthenticateStartResponseData>> jf3Var) {
            return ((C01482) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
        
            if (r5 == r3) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x005e, code lost:
        
            if (r5 == r3) goto L19;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                int r0 = r4.label
                r1 = 2
                r2 = 1
                if (r0 == 0) goto L19
                if (r0 == r2) goto L15
                if (r0 != r1) goto Le
                defpackage.mwc.g(r5)
                goto L61
            Le:
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.oq3.j(r4)
                r4 = 0
                return r4
            L15:
                defpackage.mwc.g(r5)
                goto L45
            L19:
                defpackage.mwc.g(r5)
                com.stytch.sdk.consumer.crypto.CryptoWalletImpl r5 = com.stytch.sdk.consumer.crypto.CryptoWalletImpl.this
                com.stytch.sdk.consumer.sessions.ConsumerSessionStorage r5 = com.stytch.sdk.consumer.crypto.CryptoWalletImpl.access$getSessionStorage$p(r5)
                boolean r5 = r5.getPersistedSessionIdentifiersExist()
                com.stytch.sdk.consumer.crypto.CryptoWalletImpl r0 = com.stytch.sdk.consumer.crypto.CryptoWalletImpl.this
                zh3 r3 = defpackage.zh3.a
                if (r5 == 0) goto L48
                com.stytch.sdk.consumer.network.StytchApi$Crypto r5 = com.stytch.sdk.consumer.crypto.CryptoWalletImpl.access$getApi$p(r0)
                com.stytch.sdk.consumer.crypto.CryptoWallet$AuthenticateStartParameters r0 = r4.$parameters
                java.lang.String r0 = r0.getCryptoWalletAddress()
                com.stytch.sdk.consumer.crypto.CryptoWallet$AuthenticateStartParameters r1 = r4.$parameters
                com.stytch.sdk.consumer.network.models.CryptoWalletType r1 = r1.getCryptoWalletType()
                r4.label = r2
                java.lang.Object r5 = r5.authenticateStartSecondary(r0, r1, r4)
                if (r5 != r3) goto L45
                goto L60
            L45:
                com.stytch.sdk.common.StytchResult r5 = (com.stytch.sdk.common.StytchResult) r5
                return r5
            L48:
                com.stytch.sdk.consumer.network.StytchApi$Crypto r5 = com.stytch.sdk.consumer.crypto.CryptoWalletImpl.access$getApi$p(r0)
                com.stytch.sdk.consumer.crypto.CryptoWallet$AuthenticateStartParameters r0 = r4.$parameters
                java.lang.String r0 = r0.getCryptoWalletAddress()
                com.stytch.sdk.consumer.crypto.CryptoWallet$AuthenticateStartParameters r2 = r4.$parameters
                com.stytch.sdk.consumer.network.models.CryptoWalletType r2 = r2.getCryptoWalletType()
                r4.label = r1
                java.lang.Object r5 = r5.authenticateStartPrimary(r0, r2, r4)
                if (r5 != r3) goto L61
            L60:
                return r3
            L61:
                com.stytch.sdk.common.StytchResult r5 = (com.stytch.sdk.common.StytchResult) r5
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.consumer.crypto.CryptoWalletImpl.C01482.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.crypto.CryptoWalletImpl$authenticateStart$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.crypto.CryptoWalletImpl$authenticateStart$3", f = "CryptoWalletImpl.kt", l = {45}, m = "invokeSuspend")
    public static final class C01493 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ CryptoWallet.AuthenticateStartParameters $parameters;
        Object L$0;
        int label;
        final /* synthetic */ CryptoWalletImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01493(Function1 function1, CryptoWalletImpl cryptoWalletImpl, CryptoWallet.AuthenticateStartParameters authenticateStartParameters, jf3<? super C01493> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = cryptoWalletImpl;
            this.$parameters = authenticateStartParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C01493(this.$callback, this.this$0, this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01493) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Function1 function2 = this.$callback;
                CryptoWalletImpl cryptoWalletImpl = this.this$0;
                CryptoWallet.AuthenticateStartParameters authenticateStartParameters = this.$parameters;
                this.L$0 = function2;
                this.label = 1;
                Object objAuthenticateStart = cryptoWalletImpl.authenticateStart(authenticateStartParameters, this);
                zh3 zh3Var = zh3.a;
                if (objAuthenticateStart == zh3Var) {
                    return zh3Var;
                }
                obj = objAuthenticateStart;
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.crypto.CryptoWalletImpl$authenticateStartCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.crypto.CryptoWalletImpl$authenticateStartCompletable$1", f = "CryptoWalletImpl.kt", l = {54}, m = "invokeSuspend")
    public static final class C01501 extends utb implements bb5 {
        final /* synthetic */ CryptoWallet.AuthenticateStartParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01501(CryptoWallet.AuthenticateStartParameters authenticateStartParameters, jf3<? super C01501> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authenticateStartParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return CryptoWalletImpl.this.new C01501(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<CryptoWalletAuthenticateStartResponseData>> jf3Var) {
            return ((C01501) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            CryptoWalletImpl cryptoWalletImpl = CryptoWalletImpl.this;
            CryptoWallet.AuthenticateStartParameters authenticateStartParameters = this.$parameters;
            this.label = 1;
            Object objAuthenticateStart = cryptoWalletImpl.authenticateStart(authenticateStartParameters, this);
            zh3 zh3Var = zh3.a;
            return objAuthenticateStart == zh3Var ? zh3Var : objAuthenticateStart;
        }
    }

    public CryptoWalletImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, ConsumerSessionStorage consumerSessionStorage, StytchApi.Crypto crypto) {
        xh3Var.getClass();
        stytchDispatchers.getClass();
        consumerSessionStorage.getClass();
        crypto.getClass();
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.sessionStorage = consumerSessionStorage;
        this.api = crypto;
    }

    @Override // com.stytch.sdk.consumer.crypto.CryptoWallet
    public void authenticate(CryptoWallet.AuthenticateParameters authenticateParameters, Function1 function1) {
        authenticateParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new AnonymousClass3(function1, this, authenticateParameters, null), 2);
    }

    @Override // com.stytch.sdk.consumer.crypto.CryptoWallet
    public CompletableFuture<StytchResult<CryptoWalletsAuthenticateResponseData>> authenticateCompletable(CryptoWallet.AuthenticateParameters authenticateParameters) {
        authenticateParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new AnonymousClass1(authenticateParameters, null), 3));
    }

    @Override // com.stytch.sdk.consumer.crypto.CryptoWallet
    public void authenticateStart(CryptoWallet.AuthenticateStartParameters authenticateStartParameters, Function1 function1) {
        authenticateStartParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01493(function1, this, authenticateStartParameters, null), 2);
    }

    @Override // com.stytch.sdk.consumer.crypto.CryptoWallet
    public CompletableFuture<StytchResult<CryptoWalletAuthenticateStartResponseData>> authenticateStartCompletable(CryptoWallet.AuthenticateStartParameters authenticateStartParameters) {
        authenticateStartParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01501(authenticateStartParameters, null), 3));
    }

    @Override // com.stytch.sdk.consumer.crypto.CryptoWallet
    public Object authenticate(CryptoWallet.AuthenticateParameters authenticateParameters, jf3<? super StytchResult<CryptoWalletsAuthenticateResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new AnonymousClass2(authenticateParameters, null), jf3Var);
    }

    @Override // com.stytch.sdk.consumer.crypto.CryptoWallet
    public Object authenticateStart(CryptoWallet.AuthenticateStartParameters authenticateStartParameters, jf3<? super StytchResult<CryptoWalletAuthenticateStartResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C01482(authenticateStartParameters, null), jf3Var);
    }
}
