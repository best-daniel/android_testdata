package com.stytch.sdk.consumer.sessions;

import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.StytchObjectInfo;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.errors.StytchAPIError;
import com.stytch.sdk.common.errors.StytchFailedToDecryptDataError;
import com.stytch.sdk.common.errors.StytchInternalError;
import com.stytch.sdk.common.network.models.BasicData;
import com.stytch.sdk.consumer.extensions.StytchResultExtKt;
import com.stytch.sdk.consumer.network.StytchApi;
import com.stytch.sdk.consumer.network.models.IAuthData;
import com.stytch.sdk.consumer.network.models.SessionAttestResponseData;
import com.stytch.sdk.consumer.network.models.SessionData;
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
public final class SessionsImpl implements Sessions {
    public static final int $stable = 8;
    private final StytchApi.Sessions api;
    private final List<Function1> callbacks;
    private final StytchDispatchers dispatchers;
    private final xh3 externalScope;
    private final zkb onChange;
    private final ConsumerSessionStorage sessionStorage;

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.sessions.SessionsImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.sessions.SessionsImpl$1", f = "SessionsImpl.kt", l = {61}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        int label;

        public AnonymousClass1(jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SessionsImpl.this.new AnonymousClass1(jf3Var);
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
                zkb onChange = SessionsImpl.this.getOnChange();
                final SessionsImpl sessionsImpl = SessionsImpl.this;
                x25 x25Var = new x25() { // from class: com.stytch.sdk.consumer.sessions.SessionsImpl.1.1
                    public final Object emit(StytchObjectInfo<SessionData> stytchObjectInfo, jf3<? super iic> jf3Var) {
                        Iterator<T> it = sessionsImpl.callbacks.iterator();
                        while (it.hasNext()) {
                            ((Function1) it.next()).invoke(stytchObjectInfo);
                        }
                        return iic.a;
                    }

                    @Override // defpackage.x25
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, jf3 jf3Var) {
                        return emit((StytchObjectInfo<SessionData>) obj2, (jf3<? super iic>) jf3Var);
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.sessions.SessionsImpl$attest$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.sessions.SessionsImpl$attest$2", f = "SessionsImpl.kt", l = {189}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        final /* synthetic */ Sessions.AttestParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Sessions.AttestParams attestParams, jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
            this.$params = attestParams;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SessionsImpl.this.new AnonymousClass2(this.$params, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<SessionAttestResponseData>> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            AnonymousClass2 anonymousClass2;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchApi.Sessions sessions = SessionsImpl.this.api;
                String profileId = this.$params.getProfileId();
                String token = this.$params.getToken();
                Integer sessionDurationMinutes = this.$params.getSessionDurationMinutes();
                String sessionJwt = this.$params.getSessionJwt();
                this.label = 1;
                anonymousClass2 = this;
                obj = StytchApi.Sessions.attest$default(sessions, profileId, token, sessionDurationMinutes, sessionJwt, null, anonymousClass2, 16, null);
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
            SessionsImpl sessionsImpl = SessionsImpl.this;
            StytchResultExtKt.launchSessionUpdater((StytchResult) obj, sessionsImpl.dispatchers, sessionsImpl.sessionStorage);
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.sessions.SessionsImpl$attest$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.sessions.SessionsImpl$attest$3", f = "SessionsImpl.kt", l = {204}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ Sessions.AttestParams $params;
        Object L$0;
        int label;
        final /* synthetic */ SessionsImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Function1 function1, SessionsImpl sessionsImpl, Sessions.AttestParams attestParams, jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = sessionsImpl;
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
                SessionsImpl sessionsImpl = this.this$0;
                Sessions.AttestParams attestParams = this.$params;
                this.L$0 = function2;
                this.label = 1;
                Object objAttest = sessionsImpl.attest(attestParams, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.sessions.SessionsImpl$attestCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.sessions.SessionsImpl$attestCompletable$1", f = "SessionsImpl.kt", l = {209}, m = "invokeSuspend")
    public static final class C01871 extends utb implements bb5 {
        final /* synthetic */ Sessions.AttestParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01871(Sessions.AttestParams attestParams, jf3<? super C01871> jf3Var) {
            super(2, jf3Var);
            this.$params = attestParams;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SessionsImpl.this.new C01871(this.$params, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<SessionAttestResponseData>> jf3Var) {
            return ((C01871) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            SessionsImpl sessionsImpl = SessionsImpl.this;
            Sessions.AttestParams attestParams = this.$params;
            this.label = 1;
            Object objAttest = sessionsImpl.attest(attestParams, this);
            zh3 zh3Var = zh3.a;
            return objAttest == zh3Var ? zh3Var : objAttest;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.sessions.SessionsImpl$authenticate$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.sessions.SessionsImpl$authenticate$2", f = "SessionsImpl.kt", l = {96, 100, 112}, m = "invokeSuspend")
    public static final class C01882 extends utb implements bb5 {
        final /* synthetic */ Sessions.AuthParams $authParams;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01882(Sessions.AuthParams authParams, jf3<? super C01882> jf3Var) {
            super(2, jf3Var);
            this.$authParams = authParams;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SessionsImpl.this.new C01882(this.$authParams, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<? extends IAuthData>> jf3Var) {
            return ((C01882) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            String sessionId;
            int i = this.label;
            zh3 zh3Var = zh3.a;
            if (i == 0) {
                mwc.g(obj);
                SessionData session = SessionsImpl.this.sessionStorage.getSession();
                sessionId = session != null ? session.getSessionId() : null;
                StytchApi.Sessions sessions = SessionsImpl.this.api;
                Integer sessionDurationMinutes = this.$authParams.getSessionDurationMinutes();
                this.L$0 = sessionId;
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
            sessionId = (String) this.L$0;
            mwc.g(obj);
            StytchResult stytchResult = (StytchResult) obj;
            SessionData session2 = SessionsImpl.this.sessionStorage.getSession();
            if (!rg6.d(sessionId, session2 != null ? session2.getSessionId() : null)) {
                SessionsImpl sessionsImpl = SessionsImpl.this;
                Sessions.AuthParams authParams = this.$authParams;
                this.L$0 = null;
                this.label = 2;
                Object objAuthenticate = sessionsImpl.authenticate(authParams, this);
                if (objAuthenticate != zh3Var) {
                    return objAuthenticate;
                }
            } else {
                if (stytchResult instanceof StytchResult.Success) {
                    SessionsImpl sessionsImpl2 = SessionsImpl.this;
                    StytchResultExtKt.launchSessionUpdater((StytchResult.Success) stytchResult, sessionsImpl2.dispatchers, sessionsImpl2.sessionStorage);
                    return stytchResult;
                }
                if (!(stytchResult instanceof StytchResult.Error)) {
                    x21.d();
                    return null;
                }
                SessionData session3 = SessionsImpl.this.sessionStorage.getSession();
                boolean zD = rg6.d(sessionId, session3 != null ? session3.getSessionId() : null);
                SessionsImpl sessionsImpl3 = SessionsImpl.this;
                if (zD) {
                    StytchResult.Error error = (StytchResult.Error) stytchResult;
                    if (!(error.getException() instanceof StytchAPIError) || !((StytchAPIError) error.getException()).isUnrecoverableError$sdk_release()) {
                        return error;
                    }
                    try {
                        sessionsImpl3.sessionStorage.revoke();
                        return error;
                    } catch (Exception e) {
                        return new StytchResult.Error(new StytchInternalError(e, null, 2, null));
                    }
                }
                Sessions.AuthParams authParams2 = this.$authParams;
                this.L$0 = null;
                this.label = 3;
                Object objAuthenticate2 = sessionsImpl3.authenticate(authParams2, this);
                if (objAuthenticate2 != zh3Var) {
                    return objAuthenticate2;
                }
            }
            return zh3Var;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.sessions.SessionsImpl$authenticate$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.sessions.SessionsImpl$authenticate$3", f = "SessionsImpl.kt", l = {126}, m = "invokeSuspend")
    public static final class C01893 extends utb implements bb5 {
        final /* synthetic */ Sessions.AuthParams $authParams;
        final /* synthetic */ Function1 $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01893(Sessions.AuthParams authParams, Function1 function1, jf3<? super C01893> jf3Var) {
            super(2, jf3Var);
            this.$authParams = authParams;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SessionsImpl.this.new C01893(this.$authParams, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01893) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                SessionsImpl sessionsImpl = SessionsImpl.this;
                Sessions.AuthParams authParams = this.$authParams;
                this.label = 1;
                obj = sessionsImpl.authenticate(authParams, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.sessions.SessionsImpl$authenticateCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.sessions.SessionsImpl$authenticateCompletable$1", f = "SessionsImpl.kt", l = {135}, m = "invokeSuspend")
    public static final class C01901 extends utb implements bb5 {
        final /* synthetic */ Sessions.AuthParams $authParams;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01901(Sessions.AuthParams authParams, jf3<? super C01901> jf3Var) {
            super(2, jf3Var);
            this.$authParams = authParams;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SessionsImpl.this.new C01901(this.$authParams, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<? extends IAuthData>> jf3Var) {
            return ((C01901) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            SessionsImpl sessionsImpl = SessionsImpl.this;
            Sessions.AuthParams authParams = this.$authParams;
            this.label = 1;
            Object objAuthenticate = sessionsImpl.authenticate(authParams, this);
            zh3 zh3Var = zh3.a;
            return objAuthenticate == zh3Var ? zh3Var : objAuthenticate;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.sessions.SessionsImpl$revoke$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.sessions.SessionsImpl$revoke$2", f = "SessionsImpl.kt", l = {140}, m = "invokeSuspend")
    public static final class C01922 extends utb implements bb5 {
        final /* synthetic */ Sessions.RevokeParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01922(Sessions.RevokeParams revokeParams, jf3<? super C01922> jf3Var) {
            super(2, jf3Var);
            this.$params = revokeParams;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SessionsImpl.this.new C01922(this.$params, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<BasicData>> jf3Var) {
            return ((C01922) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchApi.Sessions sessions = SessionsImpl.this.api;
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
                    SessionsImpl.this.sessionStorage.revoke();
                    return stytchResult;
                }
                if (!(stytchResult instanceof StytchResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                SessionsImpl sessionsImpl = SessionsImpl.this;
                StytchResult.Error error = (StytchResult.Error) stytchResult;
                if (!this.$params.getForceClear() && (!(error.getException() instanceof StytchAPIError) || !((StytchAPIError) error.getException()).isUnrecoverableError$sdk_release())) {
                    return error;
                }
                try {
                    sessionsImpl.sessionStorage.revoke();
                    return error;
                } catch (Exception e) {
                    return new StytchResult.Error(new StytchInternalError(e, null, 2, null));
                }
            } catch (Exception e2) {
                return new StytchResult.Error(new StytchInternalError(e2, null, 2, null));
            }
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.sessions.SessionsImpl$revoke$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.sessions.SessionsImpl$revoke$3", f = "SessionsImpl.kt", l = {160}, m = "invokeSuspend")
    public static final class C01933 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ Sessions.RevokeParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01933(Sessions.RevokeParams revokeParams, Function1 function1, jf3<? super C01933> jf3Var) {
            super(2, jf3Var);
            this.$params = revokeParams;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SessionsImpl.this.new C01933(this.$params, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01933) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                SessionsImpl sessionsImpl = SessionsImpl.this;
                Sessions.RevokeParams revokeParams = this.$params;
                this.label = 1;
                obj = sessionsImpl.revoke(revokeParams, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.sessions.SessionsImpl$revokeCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.sessions.SessionsImpl$revokeCompletable$1", f = "SessionsImpl.kt", l = {169}, m = "invokeSuspend")
    public static final class C01941 extends utb implements bb5 {
        final /* synthetic */ Sessions.RevokeParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01941(Sessions.RevokeParams revokeParams, jf3<? super C01941> jf3Var) {
            super(2, jf3Var);
            this.$params = revokeParams;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SessionsImpl.this.new C01941(this.$params, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<BasicData>> jf3Var) {
            return ((C01941) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            SessionsImpl sessionsImpl = SessionsImpl.this;
            Sessions.RevokeParams revokeParams = this.$params;
            this.label = 1;
            Object objRevoke = sessionsImpl.revoke(revokeParams, this);
            zh3 zh3Var = zh3.a;
            return objRevoke == zh3Var ? zh3Var : objRevoke;
        }
    }

    public SessionsImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, ConsumerSessionStorage consumerSessionStorage, StytchApi.Sessions sessions) {
        xh3Var.getClass();
        stytchDispatchers.getClass();
        consumerSessionStorage.getClass();
        sessions.getClass();
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.sessionStorage = consumerSessionStorage;
        this.api = sessions;
        this.callbacks = new ArrayList();
        this.onChange = qj1.h(new p93(consumerSessionStorage.getSessionFlow(), consumerSessionStorage.getLastValidatedAtFlow(), C01911.INSTANCE, 1), xh3Var, new qkb(Long.MAX_VALUE), StytchObjectInfo.Loading.INSTANCE);
        wye.e(xh3Var, null, null, new AnonymousClass1(null), 3);
    }

    public static /* synthetic */ StytchResult maybeForceClearSession$sdk_release$default(SessionsImpl sessionsImpl, StytchResult.Error error, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        error.getClass();
        if (!z && (!(error.getException() instanceof StytchAPIError) || !((StytchAPIError) error.getException()).isUnrecoverableError$sdk_release())) {
            return error;
        }
        try {
            sessionsImpl.sessionStorage.revoke();
            return error;
        } catch (Exception e) {
            return new StytchResult.Error(new StytchInternalError(e, null, 2, null));
        }
    }

    private static final /* synthetic */ Object onChange$stytchObjectMapper(SessionData sessionData, Date date, jf3<? super StytchObjectInfo<SessionData>> jf3Var) {
        return sessionData != null ? new StytchObjectInfo.Available(date, sessionData) : StytchObjectInfo.Unavailable.INSTANCE;
    }

    @Override // com.stytch.sdk.consumer.sessions.Sessions
    public void attest(Sessions.AttestParams attestParams, Function1 function1) {
        attestParams.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new AnonymousClass3(function1, this, attestParams, null), 2);
    }

    @Override // com.stytch.sdk.consumer.sessions.Sessions
    public CompletableFuture<StytchResult<SessionAttestResponseData>> attestCompletable(Sessions.AttestParams attestParams) {
        attestParams.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01871(attestParams, null), 3));
    }

    @Override // com.stytch.sdk.consumer.sessions.Sessions
    public void authenticate(Sessions.AuthParams authParams, Function1 function1) {
        authParams.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01893(authParams, function1, null), 2);
    }

    @Override // com.stytch.sdk.consumer.sessions.Sessions
    public CompletableFuture<StytchResult<IAuthData>> authenticateCompletable(Sessions.AuthParams authParams) {
        authParams.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01901(authParams, null), 3));
    }

    @Override // com.stytch.sdk.consumer.sessions.Sessions
    public zkb getOnChange() {
        return this.onChange;
    }

    @Override // com.stytch.sdk.consumer.sessions.Sessions
    public String getSessionJwt() throws StytchFailedToDecryptDataError {
        try {
            return this.sessionStorage.getSessionJwt();
        } catch (Exception e) {
            throw new StytchFailedToDecryptDataError(e);
        }
    }

    @Override // com.stytch.sdk.consumer.sessions.Sessions
    public String getSessionToken() throws StytchFailedToDecryptDataError {
        try {
            return this.sessionStorage.getSessionToken();
        } catch (Exception e) {
            throw new StytchFailedToDecryptDataError(e);
        }
    }

    @Override // com.stytch.sdk.consumer.sessions.Sessions
    public SessionData getSync() {
        return this.sessionStorage.getSession();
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

    @Override // com.stytch.sdk.consumer.sessions.Sessions
    public void onChange(Function1 function1) {
        function1.getClass();
        this.callbacks.add(function1);
    }

    @Override // com.stytch.sdk.consumer.sessions.Sessions
    public void revoke(Sessions.RevokeParams revokeParams, Function1 function1) {
        revokeParams.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01933(revokeParams, function1, null), 2);
    }

    @Override // com.stytch.sdk.consumer.sessions.Sessions
    public CompletableFuture<StytchResult<BasicData>> revokeCompletable(Sessions.RevokeParams revokeParams) {
        revokeParams.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01941(revokeParams, null), 3));
    }

    @Override // com.stytch.sdk.consumer.sessions.Sessions
    public void updateSession(String str, String str2) throws StytchInternalError {
        str.getClass();
        try {
            ConsumerSessionStorage.updateSession$default(this.sessionStorage, str, str2, null, 4, null);
        } catch (Exception e) {
            throw new StytchInternalError(e, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.sessions.SessionsImpl$onChange$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public /* synthetic */ class C01911 extends lc implements Function3 {
        public static final C01911 INSTANCE = new C01911();

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(SessionData sessionData, Date date, jf3<? super StytchObjectInfo<SessionData>> jf3Var) {
            if (sessionData != null) {
                return new StytchObjectInfo.Available(date, sessionData);
            }
            return StytchObjectInfo.Unavailable.INSTANCE;
        }
    }

    @Override // com.stytch.sdk.consumer.sessions.Sessions
    public Object attest(Sessions.AttestParams attestParams, jf3<? super StytchResult<SessionAttestResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new AnonymousClass2(attestParams, null), jf3Var);
    }

    @Override // com.stytch.sdk.consumer.sessions.Sessions
    public Object authenticate(Sessions.AuthParams authParams, jf3<? super StytchResult<? extends IAuthData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C01882(authParams, null), jf3Var);
    }

    @Override // com.stytch.sdk.consumer.sessions.Sessions
    public Object revoke(Sessions.RevokeParams revokeParams, jf3<? super StytchResult<BasicData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C01922(revokeParams, null), jf3Var);
    }
}
