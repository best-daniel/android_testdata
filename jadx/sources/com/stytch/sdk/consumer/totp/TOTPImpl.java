package com.stytch.sdk.consumer.totp;

import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.consumer.ConsumerAuthMethod;
import com.stytch.sdk.consumer.extensions.StytchResultExtKt;
import com.stytch.sdk.consumer.network.StytchApi;
import com.stytch.sdk.consumer.network.models.TOTPAuthenticateResponseData;
import com.stytch.sdk.consumer.network.models.TOTPCreateResponseData;
import com.stytch.sdk.consumer.network.models.TOTPRecoverResponseData;
import com.stytch.sdk.consumer.network.models.TOTPRecoveryCodesResponseData;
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
public final class TOTPImpl implements TOTP {
    public static final int $stable = 8;
    private final StytchApi.TOTP api;
    private final StytchDispatchers dispatchers;
    private final xh3 externalScope;
    private final ConsumerSessionStorage sessionStorage;

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.totp.TOTPImpl$authenticate$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.totp.TOTPImpl$authenticate$2", f = "TOTPImpl.kt", l = {50}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        final /* synthetic */ TOTP.AuthenticateParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TOTP.AuthenticateParameters authenticateParameters, jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authenticateParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return TOTPImpl.this.new AnonymousClass2(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<TOTPAuthenticateResponseData>> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchApi.TOTP totp = TOTPImpl.this.api;
                String totpCode = this.$parameters.getTotpCode();
                int sessionDurationMinutes = this.$parameters.getSessionDurationMinutes();
                this.label = 1;
                obj = totp.authenticate(totpCode, sessionDurationMinutes, this);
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
            TOTPImpl tOTPImpl = TOTPImpl.this;
            tOTPImpl.sessionStorage.setLastAuthMethodUsed$sdk_release(ConsumerAuthMethod.TOTP);
            StytchResultExtKt.launchSessionUpdater((StytchResult) obj, tOTPImpl.dispatchers, tOTPImpl.sessionStorage);
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.totp.TOTPImpl$authenticate$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.totp.TOTPImpl$authenticate$3", f = "TOTPImpl.kt", l = {64}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ TOTP.AuthenticateParameters $parameters;
        Object L$0;
        int label;
        final /* synthetic */ TOTPImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Function1 function1, TOTPImpl tOTPImpl, TOTP.AuthenticateParameters authenticateParameters, jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = tOTPImpl;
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
                TOTPImpl tOTPImpl = this.this$0;
                TOTP.AuthenticateParameters authenticateParameters = this.$parameters;
                this.L$0 = function2;
                this.label = 1;
                Object objAuthenticate = tOTPImpl.authenticate(authenticateParameters, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.totp.TOTPImpl$authenticateCompletable$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.totp.TOTPImpl$authenticateCompletable$1", f = "TOTPImpl.kt", l = {73}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ TOTP.AuthenticateParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TOTP.AuthenticateParameters authenticateParameters, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authenticateParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return TOTPImpl.this.new AnonymousClass1(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<TOTPAuthenticateResponseData>> jf3Var) {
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
            TOTPImpl tOTPImpl = TOTPImpl.this;
            TOTP.AuthenticateParameters authenticateParameters = this.$parameters;
            this.label = 1;
            Object objAuthenticate = tOTPImpl.authenticate(authenticateParameters, this);
            zh3 zh3Var = zh3.a;
            return objAuthenticate == zh3Var ? zh3Var : objAuthenticate;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.totp.TOTPImpl$create$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.totp.TOTPImpl$create$2", f = "TOTPImpl.kt", l = {hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER}, m = "invokeSuspend")
    public static final class C01952 extends utb implements bb5 {
        final /* synthetic */ TOTP.CreateParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01952(TOTP.CreateParameters createParameters, jf3<? super C01952> jf3Var) {
            super(2, jf3Var);
            this.$parameters = createParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return TOTPImpl.this.new C01952(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<TOTPCreateResponseData>> jf3Var) {
            return ((C01952) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            StytchApi.TOTP totp = TOTPImpl.this.api;
            int expirationMinutes = this.$parameters.getExpirationMinutes();
            this.label = 1;
            Object objCreate = totp.create(expirationMinutes, this);
            zh3 zh3Var = zh3.a;
            return objCreate == zh3Var ? zh3Var : objCreate;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.totp.TOTPImpl$create$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.totp.TOTPImpl$create$3", f = "TOTPImpl.kt", l = {37}, m = "invokeSuspend")
    public static final class C01963 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ TOTP.CreateParameters $parameters;
        Object L$0;
        int label;
        final /* synthetic */ TOTPImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01963(Function1 function1, TOTPImpl tOTPImpl, TOTP.CreateParameters createParameters, jf3<? super C01963> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = tOTPImpl;
            this.$parameters = createParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C01963(this.$callback, this.this$0, this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01963) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Function1 function2 = this.$callback;
                TOTPImpl tOTPImpl = this.this$0;
                TOTP.CreateParameters createParameters = this.$parameters;
                this.L$0 = function2;
                this.label = 1;
                Object objCreate = tOTPImpl.create(createParameters, this);
                zh3 zh3Var = zh3.a;
                if (objCreate == zh3Var) {
                    return zh3Var;
                }
                obj = objCreate;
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.totp.TOTPImpl$createCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.totp.TOTPImpl$createCompletable$1", f = "TOTPImpl.kt", l = {44}, m = "invokeSuspend")
    public static final class C01971 extends utb implements bb5 {
        final /* synthetic */ TOTP.CreateParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01971(TOTP.CreateParameters createParameters, jf3<? super C01971> jf3Var) {
            super(2, jf3Var);
            this.$parameters = createParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return TOTPImpl.this.new C01971(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<TOTPCreateResponseData>> jf3Var) {
            return ((C01971) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            TOTPImpl tOTPImpl = TOTPImpl.this;
            TOTP.CreateParameters createParameters = this.$parameters;
            this.label = 1;
            Object objCreate = tOTPImpl.create(createParameters, this);
            zh3 zh3Var = zh3.a;
            return objCreate == zh3Var ? zh3Var : objCreate;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.totp.TOTPImpl$recover$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.totp.TOTPImpl$recover$2", f = "TOTPImpl.kt", l = {96}, m = "invokeSuspend")
    public static final class C01982 extends utb implements bb5 {
        final /* synthetic */ TOTP.RecoverParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01982(TOTP.RecoverParameters recoverParameters, jf3<? super C01982> jf3Var) {
            super(2, jf3Var);
            this.$parameters = recoverParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return TOTPImpl.this.new C01982(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<TOTPRecoverResponseData>> jf3Var) {
            return ((C01982) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchApi.TOTP totp = TOTPImpl.this.api;
                String recoveryCode = this.$parameters.getRecoveryCode();
                int sessionDurationMinutes = this.$parameters.getSessionDurationMinutes();
                this.label = 1;
                obj = totp.recover(recoveryCode, sessionDurationMinutes, this);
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
            TOTPImpl tOTPImpl = TOTPImpl.this;
            tOTPImpl.sessionStorage.setLastAuthMethodUsed$sdk_release(ConsumerAuthMethod.TOTP);
            StytchResultExtKt.launchSessionUpdater((StytchResult) obj, tOTPImpl.dispatchers, tOTPImpl.sessionStorage);
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.totp.TOTPImpl$recover$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.totp.TOTPImpl$recover$3", f = "TOTPImpl.kt", l = {110}, m = "invokeSuspend")
    public static final class C01993 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ TOTP.RecoverParameters $parameters;
        Object L$0;
        int label;
        final /* synthetic */ TOTPImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01993(Function1 function1, TOTPImpl tOTPImpl, TOTP.RecoverParameters recoverParameters, jf3<? super C01993> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = tOTPImpl;
            this.$parameters = recoverParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C01993(this.$callback, this.this$0, this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01993) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Function1 function2 = this.$callback;
                TOTPImpl tOTPImpl = this.this$0;
                TOTP.RecoverParameters recoverParameters = this.$parameters;
                this.L$0 = function2;
                this.label = 1;
                Object objRecover = tOTPImpl.recover(recoverParameters, this);
                zh3 zh3Var = zh3.a;
                if (objRecover == zh3Var) {
                    return zh3Var;
                }
                obj = objRecover;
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.totp.TOTPImpl$recoverCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.totp.TOTPImpl$recoverCompletable$1", f = "TOTPImpl.kt", l = {117}, m = "invokeSuspend")
    public static final class C02001 extends utb implements bb5 {
        final /* synthetic */ TOTP.RecoverParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02001(TOTP.RecoverParameters recoverParameters, jf3<? super C02001> jf3Var) {
            super(2, jf3Var);
            this.$parameters = recoverParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return TOTPImpl.this.new C02001(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<TOTPRecoverResponseData>> jf3Var) {
            return ((C02001) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            TOTPImpl tOTPImpl = TOTPImpl.this;
            TOTP.RecoverParameters recoverParameters = this.$parameters;
            this.label = 1;
            Object objRecover = tOTPImpl.recover(recoverParameters, this);
            zh3 zh3Var = zh3.a;
            return objRecover == zh3Var ? zh3Var : objRecover;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.totp.TOTPImpl$recoveryCodes$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.totp.TOTPImpl$recoveryCodes$2", f = "TOTPImpl.kt", l = {78}, m = "invokeSuspend")
    public static final class C02012 extends utb implements bb5 {
        int label;

        public C02012(jf3<? super C02012> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return TOTPImpl.this.new C02012(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<TOTPRecoveryCodesResponseData>> jf3Var) {
            return ((C02012) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            StytchApi.TOTP totp = TOTPImpl.this.api;
            this.label = 1;
            Object objRecoveryCodes = totp.recoveryCodes(this);
            zh3 zh3Var = zh3.a;
            return objRecoveryCodes == zh3Var ? zh3Var : objRecoveryCodes;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.totp.TOTPImpl$recoveryCodes$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.totp.TOTPImpl$recoveryCodes$3", f = "TOTPImpl.kt", l = {83}, m = "invokeSuspend")
    public static final class C02023 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        Object L$0;
        int label;
        final /* synthetic */ TOTPImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02023(Function1 function1, TOTPImpl tOTPImpl, jf3<? super C02023> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = tOTPImpl;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C02023(this.$callback, this.this$0, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C02023) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Function1 function2 = this.$callback;
                TOTPImpl tOTPImpl = this.this$0;
                this.L$0 = function2;
                this.label = 1;
                Object objRecoveryCodes = tOTPImpl.recoveryCodes(this);
                zh3 zh3Var = zh3.a;
                if (objRecoveryCodes == zh3Var) {
                    return zh3Var;
                }
                obj = objRecoveryCodes;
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.totp.TOTPImpl$recoveryCodesCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.totp.TOTPImpl$recoveryCodesCompletable$1", f = "TOTPImpl.kt", l = {90}, m = "invokeSuspend")
    public static final class C02031 extends utb implements bb5 {
        int label;

        public C02031(jf3<? super C02031> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return TOTPImpl.this.new C02031(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<TOTPRecoveryCodesResponseData>> jf3Var) {
            return ((C02031) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            TOTPImpl tOTPImpl = TOTPImpl.this;
            this.label = 1;
            Object objRecoveryCodes = tOTPImpl.recoveryCodes(this);
            zh3 zh3Var = zh3.a;
            return objRecoveryCodes == zh3Var ? zh3Var : objRecoveryCodes;
        }
    }

    public TOTPImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, ConsumerSessionStorage consumerSessionStorage, StytchApi.TOTP totp) {
        xh3Var.getClass();
        stytchDispatchers.getClass();
        consumerSessionStorage.getClass();
        totp.getClass();
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.sessionStorage = consumerSessionStorage;
        this.api = totp;
    }

    @Override // com.stytch.sdk.consumer.totp.TOTP
    public void authenticate(TOTP.AuthenticateParameters authenticateParameters, Function1 function1) {
        authenticateParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new AnonymousClass3(function1, this, authenticateParameters, null), 2);
    }

    @Override // com.stytch.sdk.consumer.totp.TOTP
    public CompletableFuture<StytchResult<TOTPAuthenticateResponseData>> authenticateCompletable(TOTP.AuthenticateParameters authenticateParameters) {
        authenticateParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new AnonymousClass1(authenticateParameters, null), 3));
    }

    @Override // com.stytch.sdk.consumer.totp.TOTP
    public void create(TOTP.CreateParameters createParameters, Function1 function1) {
        createParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01963(function1, this, createParameters, null), 2);
    }

    @Override // com.stytch.sdk.consumer.totp.TOTP
    public CompletableFuture<StytchResult<TOTPCreateResponseData>> createCompletable(TOTP.CreateParameters createParameters) {
        createParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01971(createParameters, null), 3));
    }

    @Override // com.stytch.sdk.consumer.totp.TOTP
    public void recover(TOTP.RecoverParameters recoverParameters, Function1 function1) {
        recoverParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01993(function1, this, recoverParameters, null), 2);
    }

    @Override // com.stytch.sdk.consumer.totp.TOTP
    public CompletableFuture<StytchResult<TOTPRecoverResponseData>> recoverCompletable(TOTP.RecoverParameters recoverParameters) {
        recoverParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C02001(recoverParameters, null), 3));
    }

    @Override // com.stytch.sdk.consumer.totp.TOTP
    public void recoveryCodes(Function1 function1) {
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C02023(function1, this, null), 2);
    }

    @Override // com.stytch.sdk.consumer.totp.TOTP
    public CompletableFuture<StytchResult<TOTPRecoveryCodesResponseData>> recoveryCodesCompletable() {
        return x09.a(wye.a(this.externalScope, null, null, new C02031(null), 3));
    }

    @Override // com.stytch.sdk.consumer.totp.TOTP
    public Object recoveryCodes(jf3<? super StytchResult<TOTPRecoveryCodesResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C02012(null), jf3Var);
    }

    @Override // com.stytch.sdk.consumer.totp.TOTP
    public Object authenticate(TOTP.AuthenticateParameters authenticateParameters, jf3<? super StytchResult<TOTPAuthenticateResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new AnonymousClass2(authenticateParameters, null), jf3Var);
    }

    @Override // com.stytch.sdk.consumer.totp.TOTP
    public Object create(TOTP.CreateParameters createParameters, jf3<? super StytchResult<TOTPCreateResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C01952(createParameters, null), jf3Var);
    }

    @Override // com.stytch.sdk.consumer.totp.TOTP
    public Object recover(TOTP.RecoverParameters recoverParameters, jf3<? super StytchResult<TOTPRecoverResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C01982(recoverParameters, null), jf3Var);
    }
}
