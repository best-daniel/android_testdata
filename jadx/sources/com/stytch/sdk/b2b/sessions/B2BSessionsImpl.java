package com.stytch.sdk.b2b.sessions;

import com.stytch.sdk.b2b.extensions.StytchResultExtKt;
import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.b2b.network.models.B2BSessionAttestResponseData;
import com.stytch.sdk.b2b.network.models.B2BSessionData;
import com.stytch.sdk.b2b.network.models.SessionExchangeResponseData;
import com.stytch.sdk.b2b.network.models.SessionsAuthenticateResponseData;
import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.StytchObjectInfo;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.errors.StytchAPIError;
import com.stytch.sdk.common.errors.StytchFailedToDecryptDataError;
import com.stytch.sdk.common.errors.StytchInternalError;
import com.stytch.sdk.common.network.models.BasicData;
import com.stytch.sdk.common.network.models.Locale;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.lc;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.p93;
import defpackage.qj1;
import defpackage.qkb;
import defpackage.rg6;
import defpackage.rr3;
import defpackage.utb;
import defpackage.wye;
import defpackage.x09;
import defpackage.x21;
import defpackage.x25;
import defpackage.xh3;
import defpackage.zh3;
import defpackage.zkb;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BSessionsImpl implements B2BSessions {
    public static final int $stable = 8;
    private final StytchB2BApi.Sessions api;
    private final List<Function1> callbacks;
    private final StytchDispatchers dispatchers;
    private final xh3 externalScope;
    private final zkb onChange;
    private final B2BSessionStorage sessionStorage;

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sessions.B2BSessionsImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sessions.B2BSessionsImpl$1", f = "B2BSessionsImpl.kt", l = {62}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        int label;

        public AnonymousClass1(jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return B2BSessionsImpl.this.new AnonymousClass1(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                zkb onChange = B2BSessionsImpl.this.getOnChange();
                final B2BSessionsImpl b2BSessionsImpl = B2BSessionsImpl.this;
                x25 x25Var = new x25() { // from class: com.stytch.sdk.b2b.sessions.B2BSessionsImpl.1.1
                    public final Object emit(StytchObjectInfo<B2BSessionData> stytchObjectInfo, jf3<? super iic> jf3Var) {
                        Iterator<T> it = b2BSessionsImpl.callbacks.iterator();
                        while (it.hasNext()) {
                            ((Function1) it.next()).invoke(stytchObjectInfo);
                        }
                        return iic.a;
                    }

                    @Override // defpackage.x25
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, jf3 jf3Var) {
                        return emit((StytchObjectInfo<B2BSessionData>) obj2, (jf3<? super iic>) jf3Var);
                    }
                };
                this.label = 1;
                Object objCollect = onChange.collect(x25Var, this);
                zh3 zh3Var = zh3.a;
                if (objCollect == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
            }
            rr3.d();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sessions.B2BSessionsImpl$attest$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sessions.B2BSessionsImpl$attest$2", f = "B2BSessionsImpl.kt", l = {223}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        final /* synthetic */ B2BSessions.AttestParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(B2BSessions.AttestParams attestParams, jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
            this.$params = attestParams;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return B2BSessionsImpl.this.new AnonymousClass2(this.$params, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSessionAttestResponseData>> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            AnonymousClass2 anonymousClass2;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchB2BApi.Sessions sessions = B2BSessionsImpl.this.api;
                String profileId = this.$params.getProfileId();
                String token = this.$params.getToken();
                String organizationId = this.$params.getOrganizationId();
                String sessionJwt = this.$params.getSessionJwt();
                String sessionToken = this.$params.getSessionToken();
                this.label = 1;
                anonymousClass2 = this;
                obj = sessions.attest(profileId, token, organizationId, sessionJwt, sessionToken, anonymousClass2);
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
            B2BSessionsImpl b2BSessionsImpl = B2BSessionsImpl.this;
            StytchResultExtKt.launchSessionUpdater((StytchResult) obj, b2BSessionsImpl.dispatchers, b2BSessionsImpl.sessionStorage);
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sessions.B2BSessionsImpl$attest$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sessions.B2BSessionsImpl$attest$3", f = "B2BSessionsImpl.kt", l = {239}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ B2BSessions.AttestParams $params;
        Object L$0;
        int label;
        final /* synthetic */ B2BSessionsImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Function1 function1, B2BSessionsImpl b2BSessionsImpl, B2BSessions.AttestParams attestParams, jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = b2BSessionsImpl;
            this.$params = attestParams;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new AnonymousClass3(this.$callback, this.this$0, this.$params, jf3Var);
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
                B2BSessionsImpl b2BSessionsImpl = this.this$0;
                B2BSessions.AttestParams attestParams = this.$params;
                this.L$0 = function2;
                this.label = 1;
                Object objAttest = b2BSessionsImpl.attest(attestParams, this);
                zh3 zh3Var = zh3.a;
                if (objAttest == zh3Var) {
                    return zh3Var;
                }
                obj = objAttest;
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sessions.B2BSessionsImpl$attestCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sessions.B2BSessionsImpl$attestCompletable$1", f = "B2BSessionsImpl.kt", l = {244}, m = "invokeSuspend")
    public static final class C01121 extends utb implements bb5 {
        final /* synthetic */ B2BSessions.AttestParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01121(B2BSessions.AttestParams attestParams, jf3<? super C01121> jf3Var) {
            super(2, jf3Var);
            this.$params = attestParams;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return B2BSessionsImpl.this.new C01121(this.$params, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSessionAttestResponseData>> jf3Var) {
            return ((C01121) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            B2BSessionsImpl b2BSessionsImpl = B2BSessionsImpl.this;
            B2BSessions.AttestParams attestParams = this.$params;
            this.label = 1;
            Object objAttest = b2BSessionsImpl.attest(attestParams, this);
            zh3 zh3Var = zh3.a;
            return objAttest == zh3Var ? zh3Var : objAttest;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sessions.B2BSessionsImpl$authenticate$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sessions.B2BSessionsImpl$authenticate$2", f = "B2BSessionsImpl.kt", l = {95, 99, 111}, m = "invokeSuspend")
    public static final class C01132 extends utb implements bb5 {
        final /* synthetic */ B2BSessions.AuthParams $authParams;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01132(B2BSessions.AuthParams authParams, jf3<? super C01132> jf3Var) {
            super(2, jf3Var);
            this.$authParams = authParams;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return B2BSessionsImpl.this.new C01132(this.$authParams, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<SessionsAuthenticateResponseData>> jf3Var) {
            return ((C01132) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            String memberSessionId;
            int i = this.label;
            zh3 zh3Var = zh3.a;
            if (i == 0) {
                mwc.g(obj);
                B2BSessionData memberSession = B2BSessionsImpl.this.sessionStorage.getMemberSession();
                memberSessionId = memberSession != null ? memberSession.getMemberSessionId() : null;
                StytchB2BApi.Sessions sessions = B2BSessionsImpl.this.api;
                Integer sessionDurationMinutes = this.$authParams.getSessionDurationMinutes();
                this.L$0 = memberSessionId;
                this.label = 1;
                obj = sessions.authenticate(sessionDurationMinutes, this);
                if (obj != zh3Var) {
                }
                return zh3Var;
            }
            if (i != 1) {
                if (i == 2) {
                    mwc.g(obj);
                    return obj;
                }
                if (i == 3) {
                    mwc.g(obj);
                    return obj;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            memberSessionId = (String) this.L$0;
            mwc.g(obj);
            StytchResult stytchResult = (StytchResult) obj;
            B2BSessionData memberSession2 = B2BSessionsImpl.this.sessionStorage.getMemberSession();
            if (!rg6.d(memberSessionId, memberSession2 != null ? memberSession2.getMemberSessionId() : null)) {
                B2BSessionsImpl b2BSessionsImpl = B2BSessionsImpl.this;
                B2BSessions.AuthParams authParams = this.$authParams;
                this.L$0 = null;
                this.label = 2;
                Object objAuthenticate = b2BSessionsImpl.authenticate(authParams, this);
                if (objAuthenticate != zh3Var) {
                    return objAuthenticate;
                }
            } else {
                if (stytchResult instanceof StytchResult.Success) {
                    B2BSessionsImpl b2BSessionsImpl2 = B2BSessionsImpl.this;
                    StytchResultExtKt.launchSessionUpdater((StytchResult.Success) stytchResult, b2BSessionsImpl2.dispatchers, b2BSessionsImpl2.sessionStorage);
                    return stytchResult;
                }
                if (!(stytchResult instanceof StytchResult.Error)) {
                    x21.d();
                    return null;
                }
                B2BSessionData memberSession3 = B2BSessionsImpl.this.sessionStorage.getMemberSession();
                boolean zD = rg6.d(memberSessionId, memberSession3 != null ? memberSession3.getMemberSessionId() : null);
                B2BSessionsImpl b2BSessionsImpl3 = B2BSessionsImpl.this;
                if (zD) {
                    StytchResult.Error error = (StytchResult.Error) stytchResult;
                    if (!(error.getException() instanceof StytchAPIError) || !((StytchAPIError) error.getException()).isUnrecoverableError$sdk_release()) {
                        return error;
                    }
                    try {
                        b2BSessionsImpl3.sessionStorage.revoke();
                        return error;
                    } catch (Exception e) {
                        return new StytchResult.Error(new StytchInternalError(e, null, 2, null));
                    }
                }
                B2BSessions.AuthParams authParams2 = this.$authParams;
                this.L$0 = null;
                this.label = 3;
                Object objAuthenticate2 = b2BSessionsImpl3.authenticate(authParams2, this);
                if (objAuthenticate2 != zh3Var) {
                    return objAuthenticate2;
                }
            }
            return zh3Var;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sessions.B2BSessionsImpl$authenticate$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sessions.B2BSessionsImpl$authenticate$3", f = "B2BSessionsImpl.kt", l = {125}, m = "invokeSuspend")
    public static final class C01143 extends utb implements bb5 {
        final /* synthetic */ B2BSessions.AuthParams $authParams;
        final /* synthetic */ Function1 $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01143(B2BSessions.AuthParams authParams, Function1 function1, jf3<? super C01143> jf3Var) {
            super(2, jf3Var);
            this.$authParams = authParams;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return B2BSessionsImpl.this.new C01143(this.$authParams, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01143) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                B2BSessionsImpl b2BSessionsImpl = B2BSessionsImpl.this;
                B2BSessions.AuthParams authParams = this.$authParams;
                this.label = 1;
                obj = b2BSessionsImpl.authenticate(authParams, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sessions.B2BSessionsImpl$authenticateCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sessions.B2BSessionsImpl$authenticateCompletable$1", f = "B2BSessionsImpl.kt", l = {136}, m = "invokeSuspend")
    public static final class C01151 extends utb implements bb5 {
        final /* synthetic */ B2BSessions.AuthParams $authParams;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01151(B2BSessions.AuthParams authParams, jf3<? super C01151> jf3Var) {
            super(2, jf3Var);
            this.$authParams = authParams;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return B2BSessionsImpl.this.new C01151(this.$authParams, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<SessionsAuthenticateResponseData>> jf3Var) {
            return ((C01151) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            B2BSessionsImpl b2BSessionsImpl = B2BSessionsImpl.this;
            B2BSessions.AuthParams authParams = this.$authParams;
            this.label = 1;
            Object objAuthenticate = b2BSessionsImpl.authenticate(authParams, this);
            zh3 zh3Var = zh3.a;
            return objAuthenticate == zh3Var ? zh3Var : objAuthenticate;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sessions.B2BSessionsImpl$exchange$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sessions.B2BSessionsImpl$exchange$2", f = "B2BSessionsImpl.kt", l = {192}, m = "invokeSuspend")
    public static final class C01162 extends utb implements bb5 {
        final /* synthetic */ B2BSessions.ExchangeParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01162(B2BSessions.ExchangeParameters exchangeParameters, jf3<? super C01162> jf3Var) {
            super(2, jf3Var);
            this.$parameters = exchangeParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return B2BSessionsImpl.this.new C01162(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<SessionExchangeResponseData>> jf3Var) {
            return ((C01162) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchB2BApi.Sessions sessions = B2BSessionsImpl.this.api;
                String organizationId = this.$parameters.getOrganizationId();
                Locale locale = this.$parameters.getLocale();
                int sessionDurationMinutes = this.$parameters.getSessionDurationMinutes();
                this.label = 1;
                obj = sessions.exchange(organizationId, sessionDurationMinutes, locale, this);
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
            B2BSessionsImpl b2BSessionsImpl = B2BSessionsImpl.this;
            StytchResultExtKt.launchSessionUpdater((StytchResult) obj, b2BSessionsImpl.dispatchers, b2BSessionsImpl.sessionStorage);
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sessions.B2BSessionsImpl$exchange$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sessions.B2BSessionsImpl$exchange$3", f = "B2BSessionsImpl.kt", l = {206}, m = "invokeSuspend")
    public static final class C01173 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ B2BSessions.ExchangeParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01173(B2BSessions.ExchangeParameters exchangeParameters, Function1 function1, jf3<? super C01173> jf3Var) {
            super(2, jf3Var);
            this.$parameters = exchangeParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return B2BSessionsImpl.this.new C01173(this.$parameters, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01173) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                B2BSessionsImpl b2BSessionsImpl = B2BSessionsImpl.this;
                B2BSessions.ExchangeParameters exchangeParameters = this.$parameters;
                this.label = 1;
                obj = b2BSessionsImpl.exchange(exchangeParameters, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sessions.B2BSessionsImpl$exchangeCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sessions.B2BSessionsImpl$exchangeCompletable$1", f = "B2BSessionsImpl.kt", l = {217}, m = "invokeSuspend")
    public static final class C01181 extends utb implements bb5 {
        final /* synthetic */ B2BSessions.ExchangeParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01181(B2BSessions.ExchangeParameters exchangeParameters, jf3<? super C01181> jf3Var) {
            super(2, jf3Var);
            this.$parameters = exchangeParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return B2BSessionsImpl.this.new C01181(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<SessionExchangeResponseData>> jf3Var) {
            return ((C01181) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            B2BSessionsImpl b2BSessionsImpl = B2BSessionsImpl.this;
            B2BSessions.ExchangeParameters exchangeParameters = this.$parameters;
            this.label = 1;
            Object objExchange = b2BSessionsImpl.exchange(exchangeParameters, this);
            zh3 zh3Var = zh3.a;
            return objExchange == zh3Var ? zh3Var : objExchange;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sessions.B2BSessionsImpl$revoke$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sessions.B2BSessionsImpl$revoke$2", f = "B2BSessionsImpl.kt", l = {141}, m = "invokeSuspend")
    public static final class C01202 extends utb implements bb5 {
        final /* synthetic */ B2BSessions.RevokeParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01202(B2BSessions.RevokeParams revokeParams, jf3<? super C01202> jf3Var) {
            super(2, jf3Var);
            this.$params = revokeParams;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return B2BSessionsImpl.this.new C01202(this.$params, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<BasicData>> jf3Var) {
            return ((C01202) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchB2BApi.Sessions sessions = B2BSessionsImpl.this.api;
                this.label = 1;
                obj = sessions.revoke(this);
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
            StytchResult stytchResult = (StytchResult) obj;
            try {
                if (stytchResult instanceof StytchResult.Success) {
                    B2BSessionsImpl.this.sessionStorage.revoke();
                    return stytchResult;
                }
                if (!(stytchResult instanceof StytchResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                B2BSessionsImpl b2BSessionsImpl = B2BSessionsImpl.this;
                StytchResult.Error error = (StytchResult.Error) stytchResult;
                if (!this.$params.getForceClear() && (!(error.getException() instanceof StytchAPIError) || !((StytchAPIError) error.getException()).isUnrecoverableError$sdk_release())) {
                    return error;
                }
                try {
                    b2BSessionsImpl.sessionStorage.revoke();
                    return error;
                } catch (Exception e) {
                    return new StytchResult.Error(new StytchInternalError(e, null, 2, null));
                }
            } catch (Exception e2) {
                return new StytchResult.Error(new StytchInternalError(e2, null, 2, null));
            }
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sessions.B2BSessionsImpl$revoke$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sessions.B2BSessionsImpl$revoke$3", f = "B2BSessionsImpl.kt", l = {161}, m = "invokeSuspend")
    public static final class C01213 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ B2BSessions.RevokeParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01213(B2BSessions.RevokeParams revokeParams, Function1 function1, jf3<? super C01213> jf3Var) {
            super(2, jf3Var);
            this.$params = revokeParams;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return B2BSessionsImpl.this.new C01213(this.$params, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01213) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                B2BSessionsImpl b2BSessionsImpl = B2BSessionsImpl.this;
                B2BSessions.RevokeParams revokeParams = this.$params;
                this.label = 1;
                obj = b2BSessionsImpl.revoke(revokeParams, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sessions.B2BSessionsImpl$revokeCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.sessions.B2BSessionsImpl$revokeCompletable$1", f = "B2BSessionsImpl.kt", l = {170}, m = "invokeSuspend")
    public static final class C01221 extends utb implements bb5 {
        final /* synthetic */ B2BSessions.RevokeParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01221(B2BSessions.RevokeParams revokeParams, jf3<? super C01221> jf3Var) {
            super(2, jf3Var);
            this.$params = revokeParams;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return B2BSessionsImpl.this.new C01221(this.$params, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<BasicData>> jf3Var) {
            return ((C01221) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            B2BSessionsImpl b2BSessionsImpl = B2BSessionsImpl.this;
            B2BSessions.RevokeParams revokeParams = this.$params;
            this.label = 1;
            Object objRevoke = b2BSessionsImpl.revoke(revokeParams, this);
            zh3 zh3Var = zh3.a;
            return objRevoke == zh3Var ? zh3Var : objRevoke;
        }
    }

    public B2BSessionsImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, B2BSessionStorage b2BSessionStorage, StytchB2BApi.Sessions sessions) {
        xh3Var.getClass();
        stytchDispatchers.getClass();
        b2BSessionStorage.getClass();
        sessions.getClass();
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.sessionStorage = b2BSessionStorage;
        this.api = sessions;
        this.callbacks = new ArrayList();
        this.onChange = qj1.h(new p93(b2BSessionStorage.getSessionFlow(), b2BSessionStorage.getLastValidatedAtFlow(), C01191.INSTANCE, 1), xh3Var, new qkb(Long.MAX_VALUE), StytchObjectInfo.Loading.INSTANCE);
        wye.e(xh3Var, null, null, new AnonymousClass1(null), 3);
    }

    public static /* synthetic */ StytchResult maybeForceClearSession$sdk_release$default(B2BSessionsImpl b2BSessionsImpl, StytchResult.Error error, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        error.getClass();
        if (!z && (!(error.getException() instanceof StytchAPIError) || !((StytchAPIError) error.getException()).isUnrecoverableError$sdk_release())) {
            return error;
        }
        try {
            b2BSessionsImpl.sessionStorage.revoke();
            return error;
        } catch (Exception e) {
            return new StytchResult.Error(new StytchInternalError(e, null, 2, null));
        }
    }

    private static final /* synthetic */ Object onChange$stytchObjectMapper(B2BSessionData b2BSessionData, Date date, jf3<? super StytchObjectInfo<B2BSessionData>> jf3Var) {
        return b2BSessionData != null ? new StytchObjectInfo.Available(date, b2BSessionData) : StytchObjectInfo.Unavailable.INSTANCE;
    }

    @Override // com.stytch.sdk.b2b.sessions.B2BSessions
    public void attest(B2BSessions.AttestParams attestParams, Function1 function1) {
        attestParams.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new AnonymousClass3(function1, this, attestParams, null), 2);
    }

    @Override // com.stytch.sdk.b2b.sessions.B2BSessions
    public CompletableFuture<StytchResult<B2BSessionAttestResponseData>> attestCompletable(B2BSessions.AttestParams attestParams) {
        attestParams.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01121(attestParams, null), 3));
    }

    @Override // com.stytch.sdk.b2b.sessions.B2BSessions
    public void authenticate(B2BSessions.AuthParams authParams, Function1 function1) {
        authParams.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01143(authParams, function1, null), 2);
    }

    @Override // com.stytch.sdk.b2b.sessions.B2BSessions
    public CompletableFuture<StytchResult<SessionsAuthenticateResponseData>> authenticateCompletable(B2BSessions.AuthParams authParams) {
        authParams.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01151(authParams, null), 3));
    }

    @Override // com.stytch.sdk.b2b.sessions.B2BSessions
    public void exchange(B2BSessions.ExchangeParameters exchangeParameters, Function1 function1) {
        exchangeParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01173(exchangeParameters, function1, null), 2);
    }

    @Override // com.stytch.sdk.b2b.sessions.B2BSessions
    public CompletableFuture<StytchResult<SessionExchangeResponseData>> exchangeCompletable(B2BSessions.ExchangeParameters exchangeParameters) {
        exchangeParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01181(exchangeParameters, null), 3));
    }

    @Override // com.stytch.sdk.b2b.sessions.B2BSessions
    public zkb getOnChange() {
        return this.onChange;
    }

    @Override // com.stytch.sdk.b2b.sessions.B2BSessions
    public String getSessionJwt() throws StytchFailedToDecryptDataError {
        try {
            return this.sessionStorage.getSessionJwt();
        } catch (Exception e) {
            throw new StytchFailedToDecryptDataError(e);
        }
    }

    @Override // com.stytch.sdk.b2b.sessions.B2BSessions
    public String getSessionToken() throws StytchFailedToDecryptDataError {
        try {
            return this.sessionStorage.getSessionToken();
        } catch (Exception e) {
            throw new StytchFailedToDecryptDataError(e);
        }
    }

    @Override // com.stytch.sdk.b2b.sessions.B2BSessions
    public B2BSessionData getSync() {
        return this.sessionStorage.getMemberSession();
    }

    public final /* synthetic */ <T> StytchResult<T> maybeForceClearSession$sdk_release(StytchResult.Error error, boolean z) {
        error.getClass();
        if (!z && (!(error.getException() instanceof StytchAPIError) || !((StytchAPIError) error.getException()).isUnrecoverableError$sdk_release())) {
            return error;
        }
        try {
            this.sessionStorage.revoke();
            return error;
        } catch (Exception e) {
            return new StytchResult.Error(new StytchInternalError(e, null, 2, null));
        }
    }

    @Override // com.stytch.sdk.b2b.sessions.B2BSessions
    public void onChange(Function1 function1) {
        function1.getClass();
        this.callbacks.add(function1);
    }

    @Override // com.stytch.sdk.b2b.sessions.B2BSessions
    public void revoke(B2BSessions.RevokeParams revokeParams, Function1 function1) {
        revokeParams.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01213(revokeParams, function1, null), 2);
    }

    @Override // com.stytch.sdk.b2b.sessions.B2BSessions
    public CompletableFuture<StytchResult<BasicData>> revokeCompletable(B2BSessions.RevokeParams revokeParams) {
        revokeParams.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01221(revokeParams, null), 3));
    }

    @Override // com.stytch.sdk.b2b.sessions.B2BSessions
    public void updateSession(String str, String str2) throws StytchInternalError {
        str.getClass();
        try {
            B2BSessionStorage.updateSession$default(this.sessionStorage, str, str2, null, null, 12, null);
        } catch (Exception e) {
            throw new StytchInternalError(e, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.sessions.B2BSessionsImpl$onChange$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public /* synthetic */ class C01191 extends lc implements Function3 {
        public static final C01191 INSTANCE = new C01191();

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(B2BSessionData b2BSessionData, Date date, jf3<? super StytchObjectInfo<B2BSessionData>> jf3Var) {
            if (b2BSessionData != null) {
                return new StytchObjectInfo.Available(date, b2BSessionData);
            }
            return StytchObjectInfo.Unavailable.INSTANCE;
        }
    }

    @Override // com.stytch.sdk.b2b.sessions.B2BSessions
    public Object attest(B2BSessions.AttestParams attestParams, jf3<? super StytchResult<B2BSessionAttestResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new AnonymousClass2(attestParams, null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.sessions.B2BSessions
    public Object authenticate(B2BSessions.AuthParams authParams, jf3<? super StytchResult<SessionsAuthenticateResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C01132(authParams, null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.sessions.B2BSessions
    public Object exchange(B2BSessions.ExchangeParameters exchangeParameters, jf3<? super StytchResult<SessionExchangeResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C01162(exchangeParameters, null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.sessions.B2BSessions
    public Object revoke(B2BSessions.RevokeParams revokeParams, jf3<? super StytchResult<BasicData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C01202(revokeParams, null), jf3Var);
    }
}
