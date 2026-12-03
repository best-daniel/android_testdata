package com.stytch.sdk.b2b.recoveryCodes;

import com.stytch.sdk.b2b.extensions.StytchResultExtKt;
import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.b2b.network.models.RecoveryCodeGetResponseData;
import com.stytch.sdk.b2b.network.models.RecoveryCodeRecoverResponseData;
import com.stytch.sdk.b2b.network.models.RecoveryCodeRotateResponseData;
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
public final class RecoveryCodesImpl implements RecoveryCodes {
    public static final int $stable = 8;
    private final StytchB2BApi.RecoveryCodes api;
    private final StytchDispatchers dispatchers;
    private final xh3 externalScope;
    private final B2BSessionStorage sessionStorage;

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.recoveryCodes.RecoveryCodesImpl$get$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.recoveryCodes.RecoveryCodesImpl$get$2", f = "RecoveryCodesImpl.kt", l = {hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        int label;

        public AnonymousClass2(jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return RecoveryCodesImpl.this.new AnonymousClass2(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<RecoveryCodeGetResponseData>> jf3Var) {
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
            StytchB2BApi.RecoveryCodes recoveryCodes = RecoveryCodesImpl.this.api;
            this.label = 1;
            Object obj2 = recoveryCodes.get(this);
            zh3 zh3Var = zh3.a;
            return obj2 == zh3Var ? zh3Var : obj2;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.recoveryCodes.RecoveryCodesImpl$get$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.recoveryCodes.RecoveryCodesImpl$get$3", f = "RecoveryCodesImpl.kt", l = {30}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        Object L$0;
        int label;
        final /* synthetic */ RecoveryCodesImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Function1 function1, RecoveryCodesImpl recoveryCodesImpl, jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = recoveryCodesImpl;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new AnonymousClass3(this.$callback, this.this$0, jf3Var);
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
                RecoveryCodesImpl recoveryCodesImpl = this.this$0;
                this.L$0 = function2;
                this.label = 1;
                Object obj2 = recoveryCodesImpl.get(this);
                zh3 zh3Var = zh3.a;
                if (obj2 == zh3Var) {
                    return zh3Var;
                }
                obj = obj2;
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.recoveryCodes.RecoveryCodesImpl$getCompletable$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.recoveryCodes.RecoveryCodesImpl$getCompletable$1", f = "RecoveryCodesImpl.kt", l = {37}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        int label;

        public AnonymousClass1(jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return RecoveryCodesImpl.this.new AnonymousClass1(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<RecoveryCodeGetResponseData>> jf3Var) {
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
            RecoveryCodesImpl recoveryCodesImpl = RecoveryCodesImpl.this;
            this.label = 1;
            Object obj2 = recoveryCodesImpl.get(this);
            zh3 zh3Var = zh3.a;
            return obj2 == zh3Var ? zh3Var : obj2;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.recoveryCodes.RecoveryCodesImpl$recover$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.recoveryCodes.RecoveryCodesImpl$recover$2", f = "RecoveryCodesImpl.kt", l = {60}, m = "invokeSuspend")
    public static final class C00822 extends utb implements bb5 {
        final /* synthetic */ RecoveryCodes.RecoverParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00822(RecoveryCodes.RecoverParameters recoverParameters, jf3<? super C00822> jf3Var) {
            super(2, jf3Var);
            this.$parameters = recoverParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return RecoveryCodesImpl.this.new C00822(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<RecoveryCodeRecoverResponseData>> jf3Var) {
            return ((C00822) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            C00822 c00822;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchB2BApi.RecoveryCodes recoveryCodes = RecoveryCodesImpl.this.api;
                String organizationId = this.$parameters.getOrganizationId();
                String memberId = this.$parameters.getMemberId();
                int sessionDurationMinutes = this.$parameters.getSessionDurationMinutes();
                String recoveryCode = this.$parameters.getRecoveryCode();
                String intermediateSessionToken = RecoveryCodesImpl.this.sessionStorage.getIntermediateSessionToken();
                this.label = 1;
                c00822 = this;
                obj = recoveryCodes.recover(organizationId, memberId, sessionDurationMinutes, recoveryCode, intermediateSessionToken, c00822);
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
                c00822 = this;
            }
            RecoveryCodesImpl recoveryCodesImpl = RecoveryCodesImpl.this;
            StytchResultExtKt.launchSessionUpdater((StytchResult) obj, recoveryCodesImpl.dispatchers, recoveryCodesImpl.sessionStorage);
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.recoveryCodes.RecoveryCodesImpl$recover$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.recoveryCodes.RecoveryCodesImpl$recover$3", f = "RecoveryCodesImpl.kt", l = {76}, m = "invokeSuspend")
    public static final class C00833 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ RecoveryCodes.RecoverParameters $parameters;
        Object L$0;
        int label;
        final /* synthetic */ RecoveryCodesImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00833(Function1 function1, RecoveryCodesImpl recoveryCodesImpl, RecoveryCodes.RecoverParameters recoverParameters, jf3<? super C00833> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = recoveryCodesImpl;
            this.$parameters = recoverParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C00833(this.$callback, this.this$0, this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C00833) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Function1 function2 = this.$callback;
                RecoveryCodesImpl recoveryCodesImpl = this.this$0;
                RecoveryCodes.RecoverParameters recoverParameters = this.$parameters;
                this.L$0 = function2;
                this.label = 1;
                Object objRecover = recoveryCodesImpl.recover(recoverParameters, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.recoveryCodes.RecoveryCodesImpl$recoverCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.recoveryCodes.RecoveryCodesImpl$recoverCompletable$1", f = "RecoveryCodesImpl.kt", l = {85}, m = "invokeSuspend")
    public static final class C00841 extends utb implements bb5 {
        final /* synthetic */ RecoveryCodes.RecoverParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00841(RecoveryCodes.RecoverParameters recoverParameters, jf3<? super C00841> jf3Var) {
            super(2, jf3Var);
            this.$parameters = recoverParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return RecoveryCodesImpl.this.new C00841(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<RecoveryCodeRecoverResponseData>> jf3Var) {
            return ((C00841) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            RecoveryCodesImpl recoveryCodesImpl = RecoveryCodesImpl.this;
            RecoveryCodes.RecoverParameters recoverParameters = this.$parameters;
            this.label = 1;
            Object objRecover = recoveryCodesImpl.recover(recoverParameters, this);
            zh3 zh3Var = zh3.a;
            return objRecover == zh3Var ? zh3Var : objRecover;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.recoveryCodes.RecoveryCodesImpl$rotate$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.recoveryCodes.RecoveryCodesImpl$rotate$2", f = "RecoveryCodesImpl.kt", l = {42}, m = "invokeSuspend")
    public static final class C00852 extends utb implements bb5 {
        int label;

        public C00852(jf3<? super C00852> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return RecoveryCodesImpl.this.new C00852(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<RecoveryCodeRotateResponseData>> jf3Var) {
            return ((C00852) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            StytchB2BApi.RecoveryCodes recoveryCodes = RecoveryCodesImpl.this.api;
            this.label = 1;
            Object objRotate = recoveryCodes.rotate(this);
            zh3 zh3Var = zh3.a;
            return objRotate == zh3Var ? zh3Var : objRotate;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.recoveryCodes.RecoveryCodesImpl$rotate$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.recoveryCodes.RecoveryCodesImpl$rotate$3", f = "RecoveryCodesImpl.kt", l = {47}, m = "invokeSuspend")
    public static final class C00863 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        Object L$0;
        int label;
        final /* synthetic */ RecoveryCodesImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00863(Function1 function1, RecoveryCodesImpl recoveryCodesImpl, jf3<? super C00863> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = recoveryCodesImpl;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C00863(this.$callback, this.this$0, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C00863) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Function1 function2 = this.$callback;
                RecoveryCodesImpl recoveryCodesImpl = this.this$0;
                this.L$0 = function2;
                this.label = 1;
                Object objRotate = recoveryCodesImpl.rotate(this);
                zh3 zh3Var = zh3.a;
                if (objRotate == zh3Var) {
                    return zh3Var;
                }
                obj = objRotate;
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.recoveryCodes.RecoveryCodesImpl$rotateCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.recoveryCodes.RecoveryCodesImpl$rotateCompletable$1", f = "RecoveryCodesImpl.kt", l = {54}, m = "invokeSuspend")
    public static final class C00871 extends utb implements bb5 {
        int label;

        public C00871(jf3<? super C00871> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return RecoveryCodesImpl.this.new C00871(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<RecoveryCodeRotateResponseData>> jf3Var) {
            return ((C00871) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            RecoveryCodesImpl recoveryCodesImpl = RecoveryCodesImpl.this;
            this.label = 1;
            Object objRotate = recoveryCodesImpl.rotate(this);
            zh3 zh3Var = zh3.a;
            return objRotate == zh3Var ? zh3Var : objRotate;
        }
    }

    public RecoveryCodesImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, B2BSessionStorage b2BSessionStorage, StytchB2BApi.RecoveryCodes recoveryCodes) {
        xh3Var.getClass();
        stytchDispatchers.getClass();
        b2BSessionStorage.getClass();
        recoveryCodes.getClass();
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.sessionStorage = b2BSessionStorage;
        this.api = recoveryCodes;
    }

    @Override // com.stytch.sdk.b2b.recoveryCodes.RecoveryCodes
    public void get(Function1 function1) {
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new AnonymousClass3(function1, this, null), 2);
    }

    @Override // com.stytch.sdk.b2b.recoveryCodes.RecoveryCodes
    public CompletableFuture<StytchResult<RecoveryCodeGetResponseData>> getCompletable() {
        return x09.a(wye.a(this.externalScope, null, null, new AnonymousClass1(null), 3));
    }

    @Override // com.stytch.sdk.b2b.recoveryCodes.RecoveryCodes
    public void recover(RecoveryCodes.RecoverParameters recoverParameters, Function1 function1) {
        recoverParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C00833(function1, this, recoverParameters, null), 2);
    }

    @Override // com.stytch.sdk.b2b.recoveryCodes.RecoveryCodes
    public CompletableFuture<StytchResult<RecoveryCodeRecoverResponseData>> recoverCompletable(RecoveryCodes.RecoverParameters recoverParameters) {
        recoverParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C00841(recoverParameters, null), 3));
    }

    @Override // com.stytch.sdk.b2b.recoveryCodes.RecoveryCodes
    public void rotate(Function1 function1) {
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C00863(function1, this, null), 2);
    }

    @Override // com.stytch.sdk.b2b.recoveryCodes.RecoveryCodes
    public CompletableFuture<StytchResult<RecoveryCodeRotateResponseData>> rotateCompletable() {
        return x09.a(wye.a(this.externalScope, null, null, new C00871(null), 3));
    }

    @Override // com.stytch.sdk.b2b.recoveryCodes.RecoveryCodes
    public Object get(jf3<? super StytchResult<RecoveryCodeGetResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new AnonymousClass2(null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.recoveryCodes.RecoveryCodes
    public Object rotate(jf3<? super StytchResult<RecoveryCodeRotateResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C00852(null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.recoveryCodes.RecoveryCodes
    public Object recover(RecoveryCodes.RecoverParameters recoverParameters, jf3<? super StytchResult<RecoveryCodeRecoverResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C00822(recoverParameters, null), jf3Var);
    }
}
