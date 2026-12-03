package com.stytch.sdk.consumer.passwords;

import com.stytch.sdk.common.PKCECodePair;
import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.errors.StytchFailedToCreateCodeChallengeError;
import com.stytch.sdk.common.errors.StytchMissingPKCEError;
import com.stytch.sdk.common.network.models.BasicData;
import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.common.pkcePairManager.PKCEPairManager;
import com.stytch.sdk.consumer.ConsumerAuthMethod;
import com.stytch.sdk.consumer.extensions.StytchResultExtKt;
import com.stytch.sdk.consumer.network.StytchApi;
import com.stytch.sdk.consumer.network.models.B2CPasswordsAuthenticateResponseData;
import com.stytch.sdk.consumer.network.models.CreateResponse;
import com.stytch.sdk.consumer.network.models.PasswordsEmailResetResponseData;
import com.stytch.sdk.consumer.network.models.PasswordsExistingPasswordResetResponseData;
import com.stytch.sdk.consumer.network.models.PasswordsSessionResetResponseData;
import com.stytch.sdk.consumer.network.models.StrengthCheckResponse;
import com.stytch.sdk.consumer.sessions.ConsumerSessionStorage;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kf3;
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
public final class PasswordsImpl implements Passwords {
    public static final int $stable = 8;
    private final StytchApi.Passwords api;
    private final StytchDispatchers dispatchers;
    private final xh3 externalScope;
    private final PKCEPairManager pkcePairManager;
    private final ConsumerSessionStorage sessionStorage;

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passwords.PasswordsImpl$authenticate$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passwords.PasswordsImpl$authenticate$2", f = "PasswordsImpl.kt", l = {37}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        final /* synthetic */ Passwords.AuthParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Passwords.AuthParameters authParameters, jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new AnonymousClass2(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2CPasswordsAuthenticateResponseData>> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchApi.Passwords passwords = PasswordsImpl.this.api;
                String email = this.$parameters.getEmail();
                String password = this.$parameters.getPassword();
                int sessionDurationMinutes = this.$parameters.getSessionDurationMinutes();
                this.label = 1;
                obj = passwords.authenticate(email, password, sessionDurationMinutes, this);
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
            PasswordsImpl passwordsImpl = PasswordsImpl.this;
            passwordsImpl.sessionStorage.setLastAuthMethodUsed$sdk_release(ConsumerAuthMethod.PASSWORDS);
            StytchResultExtKt.launchSessionUpdater((StytchResult) obj, passwordsImpl.dispatchers, passwordsImpl.sessionStorage);
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passwords.PasswordsImpl$authenticate$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passwords.PasswordsImpl$authenticate$3", f = "PasswordsImpl.kt", l = {52}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ Passwords.AuthParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Passwords.AuthParameters authParameters, Function1 function1, jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new AnonymousClass3(this.$parameters, this.$callback, jf3Var);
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
                PasswordsImpl passwordsImpl = PasswordsImpl.this;
                Passwords.AuthParameters authParameters = this.$parameters;
                this.label = 1;
                obj = passwordsImpl.authenticate(authParameters, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passwords.PasswordsImpl$authenticateCompletable$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passwords.PasswordsImpl$authenticateCompletable$1", f = "PasswordsImpl.kt", l = {62}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ Passwords.AuthParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Passwords.AuthParameters authParameters, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new AnonymousClass1(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2CPasswordsAuthenticateResponseData>> jf3Var) {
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
            PasswordsImpl passwordsImpl = PasswordsImpl.this;
            Passwords.AuthParameters authParameters = this.$parameters;
            this.label = 1;
            Object objAuthenticate = passwordsImpl.authenticate(authParameters, this);
            zh3 zh3Var = zh3.a;
            return objAuthenticate == zh3Var ? zh3Var : objAuthenticate;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passwords.PasswordsImpl$create$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passwords.PasswordsImpl", f = "PasswordsImpl.kt", l = {68}, m = "create")
    public static final class C01661 extends kf3 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01661(jf3<? super C01661> jf3Var) {
            super(jf3Var);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PasswordsImpl.this.create((Passwords.CreateParameters) null, this);
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passwords.PasswordsImpl$create$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passwords.PasswordsImpl$create$2", f = "PasswordsImpl.kt", l = {71}, m = "invokeSuspend")
    public static final class C01672 extends utb implements bb5 {
        final /* synthetic */ Passwords.CreateParameters $parameters;
        final /* synthetic */ oo9 $result;
        Object L$0;
        int label;
        final /* synthetic */ PasswordsImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01672(oo9 oo9Var, PasswordsImpl passwordsImpl, Passwords.CreateParameters createParameters, jf3<? super C01672> jf3Var) {
            super(2, jf3Var);
            this.$result = oo9Var;
            this.this$0 = passwordsImpl;
            this.$parameters = createParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C01672(this.$result, this.this$0, this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01672) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            oo9 oo9Var;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                oo9Var = this.$result;
                StytchApi.Passwords passwords = this.this$0.api;
                String email = this.$parameters.getEmail();
                String password = this.$parameters.getPassword();
                int sessionDurationMinutes = this.$parameters.getSessionDurationMinutes();
                this.L$0 = oo9Var;
                this.label = 1;
                obj = passwords.create(email, password, sessionDurationMinutes, this);
                zh3 zh3Var = zh3.a;
                if (obj == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oo9Var = (oo9) this.L$0;
                mwc.g(obj);
            }
            PasswordsImpl passwordsImpl = this.this$0;
            passwordsImpl.sessionStorage.setLastAuthMethodUsed$sdk_release(ConsumerAuthMethod.PASSWORDS);
            StytchResultExtKt.launchSessionUpdater((StytchResult) obj, passwordsImpl.dispatchers, passwordsImpl.sessionStorage);
            oo9Var.a = obj;
            return iic.a;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passwords.PasswordsImpl$create$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passwords.PasswordsImpl$create$3", f = "PasswordsImpl.kt", l = {89}, m = "invokeSuspend")
    public static final class C01683 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ Passwords.CreateParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01683(Passwords.CreateParameters createParameters, Function1 function1, jf3<? super C01683> jf3Var) {
            super(2, jf3Var);
            this.$parameters = createParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C01683(this.$parameters, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01683) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                PasswordsImpl passwordsImpl = PasswordsImpl.this;
                Passwords.CreateParameters createParameters = this.$parameters;
                this.label = 1;
                obj = passwordsImpl.create(createParameters, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passwords.PasswordsImpl$createCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passwords.PasswordsImpl$createCompletable$1", f = "PasswordsImpl.kt", l = {97}, m = "invokeSuspend")
    public static final class C01691 extends utb implements bb5 {
        final /* synthetic */ Passwords.CreateParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01691(Passwords.CreateParameters createParameters, jf3<? super C01691> jf3Var) {
            super(2, jf3Var);
            this.$parameters = createParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C01691(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<CreateResponse>> jf3Var) {
            return ((C01691) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            PasswordsImpl passwordsImpl = PasswordsImpl.this;
            Passwords.CreateParameters createParameters = this.$parameters;
            this.label = 1;
            Object objCreate = passwordsImpl.create(createParameters, this);
            zh3 zh3Var = zh3.a;
            return objCreate == zh3Var ? zh3Var : objCreate;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passwords.PasswordsImpl$resetByEmail$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passwords.PasswordsImpl$resetByEmail$2", f = "PasswordsImpl.kt", l = {152}, m = "invokeSuspend")
    public static final class C01702 extends utb implements bb5 {
        final /* synthetic */ String $codeVerifier;
        final /* synthetic */ Passwords.ResetByEmailParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01702(Passwords.ResetByEmailParameters resetByEmailParameters, String str, jf3<? super C01702> jf3Var) {
            super(2, jf3Var);
            this.$parameters = resetByEmailParameters;
            this.$codeVerifier = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C01702(this.$parameters, this.$codeVerifier, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<PasswordsEmailResetResponseData>> jf3Var) {
            return ((C01702) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            C01702 c01702;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchApi.Passwords passwords = PasswordsImpl.this.api;
                String token = this.$parameters.getToken();
                String password = this.$parameters.getPassword();
                int sessionDurationMinutes = this.$parameters.getSessionDurationMinutes();
                String str = this.$codeVerifier;
                Locale locale = this.$parameters.getLocale();
                this.label = 1;
                c01702 = this;
                obj = passwords.resetByEmail(token, password, sessionDurationMinutes, str, locale, c01702);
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
                c01702 = this;
            }
            PasswordsImpl passwordsImpl = PasswordsImpl.this;
            passwordsImpl.pkcePairManager.clearPKCECodePair();
            StytchResultExtKt.launchSessionUpdater((StytchResult) obj, passwordsImpl.dispatchers, passwordsImpl.sessionStorage);
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passwords.PasswordsImpl$resetByEmail$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passwords.PasswordsImpl$resetByEmail$3", f = "PasswordsImpl.kt", l = {170}, m = "invokeSuspend")
    public static final class C01713 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ Passwords.ResetByEmailParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01713(Passwords.ResetByEmailParameters resetByEmailParameters, Function1 function1, jf3<? super C01713> jf3Var) {
            super(2, jf3Var);
            this.$parameters = resetByEmailParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C01713(this.$parameters, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01713) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                PasswordsImpl passwordsImpl = PasswordsImpl.this;
                Passwords.ResetByEmailParameters resetByEmailParameters = this.$parameters;
                this.label = 1;
                obj = passwordsImpl.resetByEmail(resetByEmailParameters, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passwords.PasswordsImpl$resetByEmailCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passwords.PasswordsImpl$resetByEmailCompletable$1", f = "PasswordsImpl.kt", l = {180}, m = "invokeSuspend")
    public static final class C01721 extends utb implements bb5 {
        final /* synthetic */ Passwords.ResetByEmailParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01721(Passwords.ResetByEmailParameters resetByEmailParameters, jf3<? super C01721> jf3Var) {
            super(2, jf3Var);
            this.$parameters = resetByEmailParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C01721(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<PasswordsEmailResetResponseData>> jf3Var) {
            return ((C01721) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            PasswordsImpl passwordsImpl = PasswordsImpl.this;
            Passwords.ResetByEmailParameters resetByEmailParameters = this.$parameters;
            this.label = 1;
            Object objResetByEmail = passwordsImpl.resetByEmail(resetByEmailParameters, this);
            zh3 zh3Var = zh3.a;
            return objResetByEmail == zh3Var ? zh3Var : objResetByEmail;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passwords.PasswordsImpl$resetByEmailStart$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passwords.PasswordsImpl", f = "PasswordsImpl.kt", l = {103}, m = "resetByEmailStart")
    public static final class C01731 extends kf3 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01731(jf3<? super C01731> jf3Var) {
            super(jf3Var);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PasswordsImpl.this.resetByEmailStart((Passwords.ResetByEmailStartParameters) null, this);
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passwords.PasswordsImpl$resetByEmailStart$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passwords.PasswordsImpl$resetByEmailStart$2", f = "PasswordsImpl.kt", l = {115}, m = "invokeSuspend")
    public static final class C01742 extends utb implements bb5 {
        final /* synthetic */ Passwords.ResetByEmailStartParameters $parameters;
        final /* synthetic */ oo9 $result;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01742(oo9 oo9Var, Passwords.ResetByEmailStartParameters resetByEmailStartParameters, jf3<? super C01742> jf3Var) {
            super(2, jf3Var);
            this.$result = oo9Var;
            this.$parameters = resetByEmailStartParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C01742(this.$result, this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01742) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            oo9 oo9Var;
            int i = this.label;
            iic iicVar = iic.a;
            if (i == 0) {
                mwc.g(obj);
                try {
                    String codeChallenge = PasswordsImpl.this.pkcePairManager.generateAndReturnPKCECodePair().getCodeChallenge();
                    oo9 oo9Var2 = this.$result;
                    StytchApi.Passwords passwords = PasswordsImpl.this.api;
                    String email = this.$parameters.getEmail();
                    String loginRedirectUrl = this.$parameters.getLoginRedirectUrl();
                    Integer loginExpirationMinutes = this.$parameters.getLoginExpirationMinutes();
                    String resetPasswordRedirectUrl = this.$parameters.getResetPasswordRedirectUrl();
                    Integer resetPasswordExpirationMinutes = this.$parameters.getResetPasswordExpirationMinutes();
                    String resetPasswordTemplateId = this.$parameters.getResetPasswordTemplateId();
                    Locale locale = this.$parameters.getLocale();
                    this.L$0 = oo9Var2;
                    this.label = 1;
                    Object objResetByEmailStart = passwords.resetByEmailStart(email, codeChallenge, loginRedirectUrl, loginExpirationMinutes, resetPasswordRedirectUrl, resetPasswordExpirationMinutes, resetPasswordTemplateId, locale, this);
                    zh3 zh3Var = zh3.a;
                    if (objResetByEmailStart == zh3Var) {
                        return zh3Var;
                    }
                    obj = objResetByEmailStart;
                    oo9Var = oo9Var2;
                } catch (Exception e) {
                    this.$result.a = new StytchResult.Error(new StytchFailedToCreateCodeChallengeError(e));
                    return iicVar;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oo9Var = (oo9) this.L$0;
                mwc.g(obj);
            }
            oo9Var.a = obj;
            return iicVar;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passwords.PasswordsImpl$resetByEmailStart$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passwords.PasswordsImpl$resetByEmailStart$3", f = "PasswordsImpl.kt", l = {134}, m = "invokeSuspend")
    public static final class C01753 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ Passwords.ResetByEmailStartParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01753(Passwords.ResetByEmailStartParameters resetByEmailStartParameters, Function1 function1, jf3<? super C01753> jf3Var) {
            super(2, jf3Var);
            this.$parameters = resetByEmailStartParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C01753(this.$parameters, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01753) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                PasswordsImpl passwordsImpl = PasswordsImpl.this;
                Passwords.ResetByEmailStartParameters resetByEmailStartParameters = this.$parameters;
                this.label = 1;
                obj = passwordsImpl.resetByEmailStart(resetByEmailStartParameters, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passwords.PasswordsImpl$resetByEmailStartCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passwords.PasswordsImpl$resetByEmailStartCompletable$1", f = "PasswordsImpl.kt", l = {144}, m = "invokeSuspend")
    public static final class C01761 extends utb implements bb5 {
        final /* synthetic */ Passwords.ResetByEmailStartParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01761(Passwords.ResetByEmailStartParameters resetByEmailStartParameters, jf3<? super C01761> jf3Var) {
            super(2, jf3Var);
            this.$parameters = resetByEmailStartParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C01761(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<BasicData>> jf3Var) {
            return ((C01761) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            PasswordsImpl passwordsImpl = PasswordsImpl.this;
            Passwords.ResetByEmailStartParameters resetByEmailStartParameters = this.$parameters;
            this.label = 1;
            Object objResetByEmailStart = passwordsImpl.resetByEmailStart(resetByEmailStartParameters, this);
            zh3 zh3Var = zh3.a;
            return objResetByEmailStart == zh3Var ? zh3Var : objResetByEmailStart;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passwords.PasswordsImpl$resetByExistingPassword$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passwords.PasswordsImpl$resetByExistingPassword$2", f = "PasswordsImpl.kt", l = {188}, m = "invokeSuspend")
    public static final class C01772 extends utb implements bb5 {
        final /* synthetic */ Passwords.ResetByExistingPasswordParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01772(Passwords.ResetByExistingPasswordParameters resetByExistingPasswordParameters, jf3<? super C01772> jf3Var) {
            super(2, jf3Var);
            this.$parameters = resetByExistingPasswordParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C01772(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<PasswordsExistingPasswordResetResponseData>> jf3Var) {
            return ((C01772) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            C01772 c01772;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchApi.Passwords passwords = PasswordsImpl.this.api;
                String email = this.$parameters.getEmail();
                String existingPassword = this.$parameters.getExistingPassword();
                String newPassword = this.$parameters.getNewPassword();
                int sessionDurationMinutes = this.$parameters.getSessionDurationMinutes();
                this.label = 1;
                c01772 = this;
                obj = passwords.resetByExisting(email, existingPassword, newPassword, sessionDurationMinutes, c01772);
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
                c01772 = this;
            }
            PasswordsImpl passwordsImpl = PasswordsImpl.this;
            StytchResultExtKt.launchSessionUpdater((StytchResult) obj, passwordsImpl.dispatchers, passwordsImpl.sessionStorage);
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passwords.PasswordsImpl$resetByExistingPassword$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passwords.PasswordsImpl$resetByExistingPassword$3", f = "PasswordsImpl.kt", l = {203}, m = "invokeSuspend")
    public static final class C01783 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ Passwords.ResetByExistingPasswordParameters $parameters;
        Object L$0;
        int label;
        final /* synthetic */ PasswordsImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01783(Function1 function1, PasswordsImpl passwordsImpl, Passwords.ResetByExistingPasswordParameters resetByExistingPasswordParameters, jf3<? super C01783> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = passwordsImpl;
            this.$parameters = resetByExistingPasswordParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C01783(this.$callback, this.this$0, this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01783) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Function1 function2 = this.$callback;
                PasswordsImpl passwordsImpl = this.this$0;
                Passwords.ResetByExistingPasswordParameters resetByExistingPasswordParameters = this.$parameters;
                this.L$0 = function2;
                this.label = 1;
                Object objResetByExistingPassword = passwordsImpl.resetByExistingPassword(resetByExistingPasswordParameters, this);
                zh3 zh3Var = zh3.a;
                if (objResetByExistingPassword == zh3Var) {
                    return zh3Var;
                }
                obj = objResetByExistingPassword;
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passwords.PasswordsImpl$resetByExistingPasswordCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passwords.PasswordsImpl$resetByExistingPasswordCompletable$1", f = "PasswordsImpl.kt", l = {212}, m = "invokeSuspend")
    public static final class C01791 extends utb implements bb5 {
        final /* synthetic */ Passwords.ResetByExistingPasswordParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01791(Passwords.ResetByExistingPasswordParameters resetByExistingPasswordParameters, jf3<? super C01791> jf3Var) {
            super(2, jf3Var);
            this.$parameters = resetByExistingPasswordParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C01791(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<PasswordsExistingPasswordResetResponseData>> jf3Var) {
            return ((C01791) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            PasswordsImpl passwordsImpl = PasswordsImpl.this;
            Passwords.ResetByExistingPasswordParameters resetByExistingPasswordParameters = this.$parameters;
            this.label = 1;
            Object objResetByExistingPassword = passwordsImpl.resetByExistingPassword(resetByExistingPasswordParameters, this);
            zh3 zh3Var = zh3.a;
            return objResetByExistingPassword == zh3Var ? zh3Var : objResetByExistingPassword;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passwords.PasswordsImpl$resetBySession$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passwords.PasswordsImpl$resetBySession$2", f = "PasswordsImpl.kt", l = {218}, m = "invokeSuspend")
    public static final class C01802 extends utb implements bb5 {
        final /* synthetic */ Passwords.ResetBySessionParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01802(Passwords.ResetBySessionParameters resetBySessionParameters, jf3<? super C01802> jf3Var) {
            super(2, jf3Var);
            this.$parameters = resetBySessionParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C01802(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<PasswordsSessionResetResponseData>> jf3Var) {
            return ((C01802) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchApi.Passwords passwords = PasswordsImpl.this.api;
                String password = this.$parameters.getPassword();
                int sessionDurationMinutes = this.$parameters.getSessionDurationMinutes();
                Locale locale = this.$parameters.getLocale();
                this.label = 1;
                obj = passwords.resetBySession(password, sessionDurationMinutes, locale, this);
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
            PasswordsImpl passwordsImpl = PasswordsImpl.this;
            StytchResultExtKt.launchSessionUpdater((StytchResult) obj, passwordsImpl.dispatchers, passwordsImpl.sessionStorage);
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passwords.PasswordsImpl$resetBySession$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passwords.PasswordsImpl$resetBySession$3", f = "PasswordsImpl.kt", l = {232}, m = "invokeSuspend")
    public static final class C01813 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ Passwords.ResetBySessionParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01813(Passwords.ResetBySessionParameters resetBySessionParameters, Function1 function1, jf3<? super C01813> jf3Var) {
            super(2, jf3Var);
            this.$parameters = resetBySessionParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C01813(this.$parameters, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01813) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                PasswordsImpl passwordsImpl = PasswordsImpl.this;
                Passwords.ResetBySessionParameters resetBySessionParameters = this.$parameters;
                this.label = 1;
                obj = passwordsImpl.resetBySession(resetBySessionParameters, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passwords.PasswordsImpl$resetBySessionCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passwords.PasswordsImpl$resetBySessionCompletable$1", f = "PasswordsImpl.kt", l = {242}, m = "invokeSuspend")
    public static final class C01821 extends utb implements bb5 {
        final /* synthetic */ Passwords.ResetBySessionParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01821(Passwords.ResetBySessionParameters resetBySessionParameters, jf3<? super C01821> jf3Var) {
            super(2, jf3Var);
            this.$parameters = resetBySessionParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C01821(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<PasswordsSessionResetResponseData>> jf3Var) {
            return ((C01821) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            PasswordsImpl passwordsImpl = PasswordsImpl.this;
            Passwords.ResetBySessionParameters resetBySessionParameters = this.$parameters;
            this.label = 1;
            Object objResetBySession = passwordsImpl.resetBySession(resetBySessionParameters, this);
            zh3 zh3Var = zh3.a;
            return objResetBySession == zh3Var ? zh3Var : objResetBySession;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passwords.PasswordsImpl$strengthCheck$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passwords.PasswordsImpl", f = "PasswordsImpl.kt", l = {247}, m = "strengthCheck")
    public static final class C01831 extends kf3 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01831(jf3<? super C01831> jf3Var) {
            super(jf3Var);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PasswordsImpl.this.strengthCheck((Passwords.StrengthCheckParameters) null, this);
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passwords.PasswordsImpl$strengthCheck$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passwords.PasswordsImpl$strengthCheck$2", f = "PasswordsImpl.kt", l = {249}, m = "invokeSuspend")
    public static final class C01842 extends utb implements bb5 {
        final /* synthetic */ Passwords.StrengthCheckParameters $parameters;
        final /* synthetic */ oo9 $result;
        Object L$0;
        int label;
        final /* synthetic */ PasswordsImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01842(oo9 oo9Var, PasswordsImpl passwordsImpl, Passwords.StrengthCheckParameters strengthCheckParameters, jf3<? super C01842> jf3Var) {
            super(2, jf3Var);
            this.$result = oo9Var;
            this.this$0 = passwordsImpl;
            this.$parameters = strengthCheckParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C01842(this.$result, this.this$0, this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01842) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            oo9 oo9Var;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                oo9 oo9Var2 = this.$result;
                StytchApi.Passwords passwords = this.this$0.api;
                String email = this.$parameters.getEmail();
                String password = this.$parameters.getPassword();
                this.L$0 = oo9Var2;
                this.label = 1;
                Object objStrengthCheck = passwords.strengthCheck(email, password, this);
                zh3 zh3Var = zh3.a;
                if (objStrengthCheck == zh3Var) {
                    return zh3Var;
                }
                obj = objStrengthCheck;
                oo9Var = oo9Var2;
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oo9Var = (oo9) this.L$0;
                mwc.g(obj);
            }
            oo9Var.a = obj;
            return iic.a;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passwords.PasswordsImpl$strengthCheck$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passwords.PasswordsImpl$strengthCheck$3", f = "PasswordsImpl.kt", l = {262}, m = "invokeSuspend")
    public static final class C01853 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ Passwords.StrengthCheckParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01853(Passwords.StrengthCheckParameters strengthCheckParameters, Function1 function1, jf3<? super C01853> jf3Var) {
            super(2, jf3Var);
            this.$parameters = strengthCheckParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C01853(this.$parameters, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01853) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                PasswordsImpl passwordsImpl = PasswordsImpl.this;
                Passwords.StrengthCheckParameters strengthCheckParameters = this.$parameters;
                this.label = 1;
                obj = passwordsImpl.strengthCheck(strengthCheckParameters, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passwords.PasswordsImpl$strengthCheckCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passwords.PasswordsImpl$strengthCheckCompletable$1", f = "PasswordsImpl.kt", l = {272}, m = "invokeSuspend")
    public static final class C01861 extends utb implements bb5 {
        final /* synthetic */ Passwords.StrengthCheckParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01861(Passwords.StrengthCheckParameters strengthCheckParameters, jf3<? super C01861> jf3Var) {
            super(2, jf3Var);
            this.$parameters = strengthCheckParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordsImpl.this.new C01861(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<StrengthCheckResponse>> jf3Var) {
            return ((C01861) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            PasswordsImpl passwordsImpl = PasswordsImpl.this;
            Passwords.StrengthCheckParameters strengthCheckParameters = this.$parameters;
            this.label = 1;
            Object objStrengthCheck = passwordsImpl.strengthCheck(strengthCheckParameters, this);
            zh3 zh3Var = zh3.a;
            return objStrengthCheck == zh3Var ? zh3Var : objStrengthCheck;
        }
    }

    public PasswordsImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, ConsumerSessionStorage consumerSessionStorage, StytchApi.Passwords passwords, PKCEPairManager pKCEPairManager) {
        xh3Var.getClass();
        stytchDispatchers.getClass();
        consumerSessionStorage.getClass();
        passwords.getClass();
        pKCEPairManager.getClass();
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.sessionStorage = consumerSessionStorage;
        this.api = passwords;
        this.pkcePairManager = pKCEPairManager;
    }

    @Override // com.stytch.sdk.consumer.passwords.Passwords
    public void authenticate(Passwords.AuthParameters authParameters, Function1 function1) {
        authParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new AnonymousClass3(authParameters, function1, null), 2);
    }

    @Override // com.stytch.sdk.consumer.passwords.Passwords
    public CompletableFuture<StytchResult<B2CPasswordsAuthenticateResponseData>> authenticateCompletable(Passwords.AuthParameters authParameters) {
        authParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new AnonymousClass1(authParameters, null), 3));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.stytch.sdk.consumer.passwords.Passwords
    public Object create(Passwords.CreateParameters createParameters, jf3<? super StytchResult<CreateResponse>> jf3Var) {
        C01661 c01661;
        oo9 oo9Var;
        if (jf3Var instanceof C01661) {
            c01661 = (C01661) jf3Var;
            int i = c01661.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01661.label = i - Integer.MIN_VALUE;
            } else {
                c01661 = new C01661(jf3Var);
            }
        } else {
            c01661 = new C01661(jf3Var);
        }
        Object obj = c01661.result;
        int i2 = c01661.label;
        if (i2 == 0) {
            oo9 oo9VarL = ksb.l(obj);
            oh3 io2 = this.dispatchers.getIo();
            C01672 c01672 = new C01672(oo9VarL, this, createParameters, null);
            c01661.L$0 = oo9VarL;
            c01661.label = 1;
            Object objG = wye.g(io2, c01672, c01661);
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
            oo9Var = (oo9) c01661.L$0;
            mwc.g(obj);
        }
        return oo9Var.a;
    }

    @Override // com.stytch.sdk.consumer.passwords.Passwords
    public CompletableFuture<StytchResult<CreateResponse>> createCompletable(Passwords.CreateParameters createParameters) {
        createParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01691(createParameters, null), 3));
    }

    @Override // com.stytch.sdk.consumer.passwords.Passwords
    public Object resetByEmail(Passwords.ResetByEmailParameters resetByEmailParameters, jf3<? super StytchResult<PasswordsEmailResetResponseData>> jf3Var) {
        String codeVerifier;
        PKCECodePair pKCECodePair = this.pkcePairManager.getPKCECodePair();
        return (pKCECodePair == null || (codeVerifier = pKCECodePair.getCodeVerifier()) == null) ? new StytchResult.Error(new StytchMissingPKCEError(null)) : wye.g(this.dispatchers.getIo(), new C01702(resetByEmailParameters, codeVerifier, null), jf3Var);
    }

    @Override // com.stytch.sdk.consumer.passwords.Passwords
    public CompletableFuture<StytchResult<PasswordsEmailResetResponseData>> resetByEmailCompletable(Passwords.ResetByEmailParameters resetByEmailParameters) {
        resetByEmailParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01721(resetByEmailParameters, null), 3));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.stytch.sdk.consumer.passwords.Passwords
    public Object resetByEmailStart(Passwords.ResetByEmailStartParameters resetByEmailStartParameters, jf3<? super StytchResult<BasicData>> jf3Var) {
        C01731 c01731;
        oo9 oo9Var;
        if (jf3Var instanceof C01731) {
            c01731 = (C01731) jf3Var;
            int i = c01731.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01731.label = i - Integer.MIN_VALUE;
            } else {
                c01731 = new C01731(jf3Var);
            }
        } else {
            c01731 = new C01731(jf3Var);
        }
        Object obj = c01731.result;
        int i2 = c01731.label;
        if (i2 == 0) {
            oo9 oo9VarL = ksb.l(obj);
            oh3 io2 = this.dispatchers.getIo();
            C01742 c01742 = new C01742(oo9VarL, resetByEmailStartParameters, null);
            c01731.L$0 = oo9VarL;
            c01731.label = 1;
            Object objG = wye.g(io2, c01742, c01731);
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
            oo9Var = (oo9) c01731.L$0;
            mwc.g(obj);
        }
        return oo9Var.a;
    }

    @Override // com.stytch.sdk.consumer.passwords.Passwords
    public CompletableFuture<StytchResult<BasicData>> resetByEmailStartCompletable(Passwords.ResetByEmailStartParameters resetByEmailStartParameters) {
        resetByEmailStartParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01761(resetByEmailStartParameters, null), 3));
    }

    @Override // com.stytch.sdk.consumer.passwords.Passwords
    public void resetByExistingPassword(Passwords.ResetByExistingPasswordParameters resetByExistingPasswordParameters, Function1 function1) {
        resetByExistingPasswordParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01783(function1, this, resetByExistingPasswordParameters, null), 2);
    }

    @Override // com.stytch.sdk.consumer.passwords.Passwords
    public CompletableFuture<StytchResult<PasswordsExistingPasswordResetResponseData>> resetByExistingPasswordCompletable(Passwords.ResetByExistingPasswordParameters resetByExistingPasswordParameters) {
        resetByExistingPasswordParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01791(resetByExistingPasswordParameters, null), 3));
    }

    @Override // com.stytch.sdk.consumer.passwords.Passwords
    public void resetBySession(Passwords.ResetBySessionParameters resetBySessionParameters, Function1 function1) {
        resetBySessionParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01813(resetBySessionParameters, function1, null), 2);
    }

    @Override // com.stytch.sdk.consumer.passwords.Passwords
    public CompletableFuture<StytchResult<PasswordsSessionResetResponseData>> resetBySessionCompletable(Passwords.ResetBySessionParameters resetBySessionParameters) {
        resetBySessionParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01821(resetBySessionParameters, null), 3));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.stytch.sdk.consumer.passwords.Passwords
    public Object strengthCheck(Passwords.StrengthCheckParameters strengthCheckParameters, jf3<? super StytchResult<StrengthCheckResponse>> jf3Var) {
        C01831 c01831;
        oo9 oo9Var;
        if (jf3Var instanceof C01831) {
            c01831 = (C01831) jf3Var;
            int i = c01831.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01831.label = i - Integer.MIN_VALUE;
            } else {
                c01831 = new C01831(jf3Var);
            }
        } else {
            c01831 = new C01831(jf3Var);
        }
        Object obj = c01831.result;
        int i2 = c01831.label;
        if (i2 == 0) {
            oo9 oo9VarL = ksb.l(obj);
            oh3 io2 = this.dispatchers.getIo();
            C01842 c01842 = new C01842(oo9VarL, this, strengthCheckParameters, null);
            c01831.L$0 = oo9VarL;
            c01831.label = 1;
            Object objG = wye.g(io2, c01842, c01831);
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
            oo9Var = (oo9) c01831.L$0;
            mwc.g(obj);
        }
        return oo9Var.a;
    }

    @Override // com.stytch.sdk.consumer.passwords.Passwords
    public CompletableFuture<StytchResult<StrengthCheckResponse>> strengthCheckCompletable(Passwords.StrengthCheckParameters strengthCheckParameters) {
        strengthCheckParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01861(strengthCheckParameters, null), 3));
    }

    @Override // com.stytch.sdk.consumer.passwords.Passwords
    public Object authenticate(Passwords.AuthParameters authParameters, jf3<? super StytchResult<B2CPasswordsAuthenticateResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new AnonymousClass2(authParameters, null), jf3Var);
    }

    @Override // com.stytch.sdk.consumer.passwords.Passwords
    public Object resetByExistingPassword(Passwords.ResetByExistingPasswordParameters resetByExistingPasswordParameters, jf3<? super StytchResult<PasswordsExistingPasswordResetResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C01772(resetByExistingPasswordParameters, null), jf3Var);
    }

    @Override // com.stytch.sdk.consumer.passwords.Passwords
    public Object resetBySession(Passwords.ResetBySessionParameters resetBySessionParameters, jf3<? super StytchResult<PasswordsSessionResetResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C01802(resetBySessionParameters, null), jf3Var);
    }

    @Override // com.stytch.sdk.consumer.passwords.Passwords
    public void resetByEmail(Passwords.ResetByEmailParameters resetByEmailParameters, Function1 function1) {
        resetByEmailParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01713(resetByEmailParameters, function1, null), 2);
    }

    @Override // com.stytch.sdk.consumer.passwords.Passwords
    public void create(Passwords.CreateParameters createParameters, Function1 function1) {
        createParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01683(createParameters, function1, null), 2);
    }

    @Override // com.stytch.sdk.consumer.passwords.Passwords
    public void resetByEmailStart(Passwords.ResetByEmailStartParameters resetByEmailStartParameters, Function1 function1) {
        resetByEmailStartParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01753(resetByEmailStartParameters, function1, null), 2);
    }

    @Override // com.stytch.sdk.consumer.passwords.Passwords
    public void strengthCheck(Passwords.StrengthCheckParameters strengthCheckParameters, Function1 function1) {
        strengthCheckParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01853(strengthCheckParameters, function1, null), 2);
    }
}
