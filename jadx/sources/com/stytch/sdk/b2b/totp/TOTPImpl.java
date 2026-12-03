package com.stytch.sdk.b2b.totp;

import com.stytch.sdk.b2b.extensions.StytchResultExtKt;
import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.b2b.network.models.SetMFAEnrollment;
import com.stytch.sdk.b2b.network.models.TOTPAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.TOTPCreateResponseData;
import com.stytch.sdk.b2b.sessions.B2BSessionStorage;
import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.StytchResult;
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
    private final StytchB2BApi.TOTP api;
    private final StytchDispatchers dispatchers;
    private final xh3 externalScope;
    private final B2BSessionStorage sessionStorage;

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.totp.TOTPImpl$authenticate$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.totp.TOTPImpl$authenticate$2", f = "TOTPImpl.kt", l = {50}, m = "invokeSuspend")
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
            AnonymousClass2 anonymousClass2;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchB2BApi.TOTP totp = TOTPImpl.this.api;
                String organizationId = this.$parameters.getOrganizationId();
                String memberId = this.$parameters.getMemberId();
                String code = this.$parameters.getCode();
                SetMFAEnrollment setMFAEnrollment = this.$parameters.getSetMFAEnrollment();
                Boolean setDefaultMFAMethod = this.$parameters.getSetDefaultMFAMethod();
                int sessionDurationMinutes = this.$parameters.getSessionDurationMinutes();
                String intermediateSessionToken = TOTPImpl.this.sessionStorage.getIntermediateSessionToken();
                this.label = 1;
                anonymousClass2 = this;
                obj = totp.authenticate(organizationId, memberId, code, setMFAEnrollment, setDefaultMFAMethod, sessionDurationMinutes, intermediateSessionToken, anonymousClass2);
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
            TOTPImpl tOTPImpl = TOTPImpl.this;
            StytchResultExtKt.launchSessionUpdater((StytchResult) obj, tOTPImpl.dispatchers, tOTPImpl.sessionStorage);
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.totp.TOTPImpl$authenticate$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.totp.TOTPImpl$authenticate$3", f = "TOTPImpl.kt", l = {68}, m = "invokeSuspend")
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.totp.TOTPImpl$authenticateCompletable$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.totp.TOTPImpl$authenticateCompletable$1", f = "TOTPImpl.kt", l = {77}, m = "invokeSuspend")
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.totp.TOTPImpl$create$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.totp.TOTPImpl$create$2", f = "TOTPImpl.kt", l = {hc7.ROOM_MOVED_FIELD_NUMBER}, m = "invokeSuspend")
    public static final class C01342 extends utb implements bb5 {
        final /* synthetic */ TOTP.CreateParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01342(TOTP.CreateParameters createParameters, jf3<? super C01342> jf3Var) {
            super(2, jf3Var);
            this.$parameters = createParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return TOTPImpl.this.new C01342(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<TOTPCreateResponseData>> jf3Var) {
            return ((C01342) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            StytchB2BApi.TOTP totp = TOTPImpl.this.api;
            String organizationId = this.$parameters.getOrganizationId();
            String memberId = this.$parameters.getMemberId();
            Integer expirationMinutes = this.$parameters.getExpirationMinutes();
            String intermediateSessionToken = TOTPImpl.this.sessionStorage.getIntermediateSessionToken();
            this.label = 1;
            Object objCreate = totp.create(organizationId, memberId, expirationMinutes, intermediateSessionToken, this);
            zh3 zh3Var = zh3.a;
            return objCreate == zh3Var ? zh3Var : objCreate;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.totp.TOTPImpl$create$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.totp.TOTPImpl$create$3", f = "TOTPImpl.kt", l = {37}, m = "invokeSuspend")
    public static final class C01353 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ TOTP.CreateParameters $parameters;
        Object L$0;
        int label;
        final /* synthetic */ TOTPImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01353(Function1 function1, TOTPImpl tOTPImpl, TOTP.CreateParameters createParameters, jf3<? super C01353> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = tOTPImpl;
            this.$parameters = createParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C01353(this.$callback, this.this$0, this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01353) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.totp.TOTPImpl$createCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.totp.TOTPImpl$createCompletable$1", f = "TOTPImpl.kt", l = {44}, m = "invokeSuspend")
    public static final class C01361 extends utb implements bb5 {
        final /* synthetic */ TOTP.CreateParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01361(TOTP.CreateParameters createParameters, jf3<? super C01361> jf3Var) {
            super(2, jf3Var);
            this.$parameters = createParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return TOTPImpl.this.new C01361(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<TOTPCreateResponseData>> jf3Var) {
            return ((C01361) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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

    public TOTPImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, B2BSessionStorage b2BSessionStorage, StytchB2BApi.TOTP totp) {
        xh3Var.getClass();
        stytchDispatchers.getClass();
        b2BSessionStorage.getClass();
        totp.getClass();
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.sessionStorage = b2BSessionStorage;
        this.api = totp;
    }

    @Override // com.stytch.sdk.b2b.totp.TOTP
    public void authenticate(TOTP.AuthenticateParameters authenticateParameters, Function1 function1) {
        authenticateParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new AnonymousClass3(function1, this, authenticateParameters, null), 2);
    }

    @Override // com.stytch.sdk.b2b.totp.TOTP
    public CompletableFuture<StytchResult<TOTPAuthenticateResponseData>> authenticateCompletable(TOTP.AuthenticateParameters authenticateParameters) {
        authenticateParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new AnonymousClass1(authenticateParameters, null), 3));
    }

    @Override // com.stytch.sdk.b2b.totp.TOTP
    public void create(TOTP.CreateParameters createParameters, Function1 function1) {
        createParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01353(function1, this, createParameters, null), 2);
    }

    @Override // com.stytch.sdk.b2b.totp.TOTP
    public CompletableFuture<StytchResult<TOTPCreateResponseData>> createCompletable(TOTP.CreateParameters createParameters) {
        createParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01361(createParameters, null), 3));
    }

    @Override // com.stytch.sdk.b2b.totp.TOTP
    public Object authenticate(TOTP.AuthenticateParameters authenticateParameters, jf3<? super StytchResult<TOTPAuthenticateResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new AnonymousClass2(authenticateParameters, null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.totp.TOTP
    public Object create(TOTP.CreateParameters createParameters, jf3<? super StytchResult<TOTPCreateResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C01342(createParameters, null), jf3Var);
    }
}
