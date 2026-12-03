package com.stytch.sdk.consumer.magicLinks;

import com.stytch.sdk.common.PKCECodePair;
import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.errors.StytchMissingPKCEError;
import com.stytch.sdk.common.network.models.BasicData;
import com.stytch.sdk.common.pkcePairManager.PKCEPairManager;
import com.stytch.sdk.consumer.ConsumerAuthMethod;
import com.stytch.sdk.consumer.extensions.StytchResultExtKt;
import com.stytch.sdk.consumer.network.StytchApi;
import com.stytch.sdk.consumer.network.models.AuthData;
import com.stytch.sdk.consumer.network.models.IAuthData;
import com.stytch.sdk.consumer.sessions.ConsumerSessionStorage;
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
public final class MagicLinksImpl implements MagicLinks {
    public static final int $stable = 8;
    private final StytchApi.MagicLinks.Email api;
    private final StytchDispatchers dispatchers;
    private final MagicLinks.EmailMagicLinks email;
    private final xh3 externalScope;
    private final PKCEPairManager pkcePairManager;
    private final ConsumerSessionStorage sessionStorage;

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.magicLinks.MagicLinksImpl$authenticate$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.magicLinks.MagicLinksImpl$authenticate$2", f = "MagicLinksImpl.kt", l = {35}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        final /* synthetic */ String $codeVerifier;
        final /* synthetic */ MagicLinks.AuthParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MagicLinks.AuthParameters authParameters, String str, jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authParameters;
            this.$codeVerifier = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return MagicLinksImpl.this.new AnonymousClass2(this.$parameters, this.$codeVerifier, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<AuthData>> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchApi.MagicLinks.Email email = MagicLinksImpl.this.api;
                String token = this.$parameters.getToken();
                int sessionDurationMinutes = this.$parameters.getSessionDurationMinutes();
                String str = this.$codeVerifier;
                this.label = 1;
                obj = email.authenticate(token, sessionDurationMinutes, str, this);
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
            MagicLinksImpl magicLinksImpl = MagicLinksImpl.this;
            magicLinksImpl.pkcePairManager.clearPKCECodePair();
            magicLinksImpl.sessionStorage.setLastAuthMethodUsed$sdk_release(ConsumerAuthMethod.EMAIL_MAGIC_LINKS);
            StytchResultExtKt.launchSessionUpdater((StytchResult) obj, magicLinksImpl.dispatchers, magicLinksImpl.sessionStorage);
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.magicLinks.MagicLinksImpl$authenticate$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.magicLinks.MagicLinksImpl$authenticate$3", f = "MagicLinksImpl.kt", l = {52}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ MagicLinks.AuthParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(MagicLinks.AuthParameters authParameters, Function1 function1, jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return MagicLinksImpl.this.new AnonymousClass3(this.$parameters, this.$callback, jf3Var);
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
                MagicLinksImpl magicLinksImpl = MagicLinksImpl.this;
                MagicLinks.AuthParameters authParameters = this.$parameters;
                this.label = 1;
                obj = magicLinksImpl.authenticate(authParameters, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.magicLinks.MagicLinksImpl$authenticateCompletable$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.magicLinks.MagicLinksImpl$authenticateCompletable$1", f = "MagicLinksImpl.kt", l = {61}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ MagicLinks.AuthParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MagicLinks.AuthParameters authParameters, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return MagicLinksImpl.this.new AnonymousClass1(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<? extends IAuthData>> jf3Var) {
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
            MagicLinksImpl magicLinksImpl = MagicLinksImpl.this;
            MagicLinks.AuthParameters authParameters = this.$parameters;
            this.label = 1;
            Object objAuthenticate = magicLinksImpl.authenticate(authParameters, this);
            zh3 zh3Var = zh3.a;
            return objAuthenticate == zh3Var ? zh3Var : objAuthenticate;
        }
    }

    public MagicLinksImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, ConsumerSessionStorage consumerSessionStorage, StytchApi.MagicLinks.Email email, PKCEPairManager pKCEPairManager) {
        xh3Var.getClass();
        stytchDispatchers.getClass();
        consumerSessionStorage.getClass();
        email.getClass();
        pKCEPairManager.getClass();
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.sessionStorage = consumerSessionStorage;
        this.api = email;
        this.pkcePairManager = pKCEPairManager;
        this.email = new EmailMagicLinksImpl();
    }

    @Override // com.stytch.sdk.consumer.magicLinks.MagicLinks
    public Object authenticate(MagicLinks.AuthParameters authParameters, jf3<? super StytchResult<? extends IAuthData>> jf3Var) {
        String codeVerifier;
        PKCECodePair pKCECodePair = this.pkcePairManager.getPKCECodePair();
        return (pKCECodePair == null || (codeVerifier = pKCECodePair.getCodeVerifier()) == null) ? new StytchResult.Error(new StytchMissingPKCEError(null)) : wye.g(this.dispatchers.getIo(), new AnonymousClass2(authParameters, codeVerifier, null), jf3Var);
    }

    @Override // com.stytch.sdk.consumer.magicLinks.MagicLinks
    public CompletableFuture<StytchResult<IAuthData>> authenticateCompletable(MagicLinks.AuthParameters authParameters) {
        authParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new AnonymousClass1(authParameters, null), 3));
    }

    @Override // com.stytch.sdk.consumer.magicLinks.MagicLinks
    public MagicLinks.EmailMagicLinks getEmail() {
        return this.email;
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public final class EmailMagicLinksImpl implements MagicLinks.EmailMagicLinks {
        public EmailMagicLinksImpl() {
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.stytch.sdk.consumer.magicLinks.MagicLinks.EmailMagicLinks
        public Object loginOrCreate(MagicLinks.EmailMagicLinks.Parameters parameters, jf3<? super StytchResult<BasicData>> jf3Var) {
            MagicLinksImpl$EmailMagicLinksImpl$loginOrCreate$1 magicLinksImpl$EmailMagicLinksImpl$loginOrCreate$1;
            oo9 oo9Var;
            if (jf3Var instanceof MagicLinksImpl$EmailMagicLinksImpl$loginOrCreate$1) {
                magicLinksImpl$EmailMagicLinksImpl$loginOrCreate$1 = (MagicLinksImpl$EmailMagicLinksImpl$loginOrCreate$1) jf3Var;
                int i = magicLinksImpl$EmailMagicLinksImpl$loginOrCreate$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    magicLinksImpl$EmailMagicLinksImpl$loginOrCreate$1.label = i - Integer.MIN_VALUE;
                } else {
                    magicLinksImpl$EmailMagicLinksImpl$loginOrCreate$1 = new MagicLinksImpl$EmailMagicLinksImpl$loginOrCreate$1(this, jf3Var);
                }
            } else {
                magicLinksImpl$EmailMagicLinksImpl$loginOrCreate$1 = new MagicLinksImpl$EmailMagicLinksImpl$loginOrCreate$1(this, jf3Var);
            }
            Object obj = magicLinksImpl$EmailMagicLinksImpl$loginOrCreate$1.result;
            int i2 = magicLinksImpl$EmailMagicLinksImpl$loginOrCreate$1.label;
            if (i2 == 0) {
                oo9 oo9VarL = ksb.l(obj);
                oh3 io2 = MagicLinksImpl.this.dispatchers.getIo();
                MagicLinksImpl$EmailMagicLinksImpl$loginOrCreate$2 magicLinksImpl$EmailMagicLinksImpl$loginOrCreate$2 = new MagicLinksImpl$EmailMagicLinksImpl$loginOrCreate$2(MagicLinksImpl.this, oo9VarL, parameters, null);
                magicLinksImpl$EmailMagicLinksImpl$loginOrCreate$1.L$0 = oo9VarL;
                magicLinksImpl$EmailMagicLinksImpl$loginOrCreate$1.label = 1;
                Object objG = wye.g(io2, magicLinksImpl$EmailMagicLinksImpl$loginOrCreate$2, magicLinksImpl$EmailMagicLinksImpl$loginOrCreate$1);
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
                oo9Var = (oo9) magicLinksImpl$EmailMagicLinksImpl$loginOrCreate$1.L$0;
                mwc.g(obj);
            }
            return oo9Var.a;
        }

        @Override // com.stytch.sdk.consumer.magicLinks.MagicLinks.EmailMagicLinks
        public CompletableFuture<StytchResult<BasicData>> loginOrCreateCompletable(MagicLinks.EmailMagicLinks.Parameters parameters) {
            parameters.getClass();
            return x09.a(wye.a(MagicLinksImpl.this.externalScope, null, null, new MagicLinksImpl$EmailMagicLinksImpl$loginOrCreateCompletable$1(this, parameters, null), 3));
        }

        @Override // com.stytch.sdk.consumer.magicLinks.MagicLinks.EmailMagicLinks
        public void send(MagicLinks.EmailMagicLinks.Parameters parameters, Function1 function1) {
            parameters.getClass();
            function1.getClass();
            wye.e(MagicLinksImpl.this.externalScope, MagicLinksImpl.this.dispatchers.getUi(), null, new MagicLinksImpl$EmailMagicLinksImpl$send$3(this, parameters, function1, null), 2);
        }

        @Override // com.stytch.sdk.consumer.magicLinks.MagicLinks.EmailMagicLinks
        public CompletableFuture<StytchResult<BasicData>> sendCompletable(MagicLinks.EmailMagicLinks.Parameters parameters) {
            parameters.getClass();
            return x09.a(wye.a(MagicLinksImpl.this.externalScope, null, null, new MagicLinksImpl$EmailMagicLinksImpl$sendCompletable$1(this, parameters, null), 3));
        }

        @Override // com.stytch.sdk.consumer.magicLinks.MagicLinks.EmailMagicLinks
        public Object send(MagicLinks.EmailMagicLinks.Parameters parameters, jf3<? super StytchResult<BasicData>> jf3Var) {
            return wye.g(MagicLinksImpl.this.dispatchers.getIo(), new MagicLinksImpl$EmailMagicLinksImpl$send$2(MagicLinksImpl.this, parameters, null), jf3Var);
        }

        @Override // com.stytch.sdk.consumer.magicLinks.MagicLinks.EmailMagicLinks
        public void loginOrCreate(MagicLinks.EmailMagicLinks.Parameters parameters, Function1 function1) {
            parameters.getClass();
            function1.getClass();
            wye.e(MagicLinksImpl.this.externalScope, MagicLinksImpl.this.dispatchers.getUi(), null, new MagicLinksImpl$EmailMagicLinksImpl$loginOrCreate$3(this, parameters, function1, null), 2);
        }
    }

    @Override // com.stytch.sdk.consumer.magicLinks.MagicLinks
    public void authenticate(MagicLinks.AuthParameters authParameters, Function1 function1) {
        authParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new AnonymousClass3(authParameters, function1, null), 2);
    }
}
