package com.stytch.sdk.consumer.passkeys;

import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.errors.StytchInternalError;
import com.stytch.sdk.common.errors.StytchPasskeysNotSupportedError;
import com.stytch.sdk.consumer.network.StytchApi;
import com.stytch.sdk.consumer.network.models.WebAuthnAuthenticateResponseData;
import com.stytch.sdk.consumer.network.models.WebAuthnRegisterData;
import com.stytch.sdk.consumer.network.models.WebAuthnUpdateResponseData;
import com.stytch.sdk.consumer.sessions.ConsumerSessionStorage;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oh3;
import defpackage.oq3;
import defpackage.utb;
import defpackage.wye;
import defpackage.x09;
import defpackage.xh3;
import defpackage.zh3;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class PasskeysImpl implements Passkeys {
    public static final int $stable = 8;
    private final StytchApi.WebAuthn api;
    private final StytchDispatchers dispatchers;
    private final xh3 externalScope;
    private final PasskeysProvider provider;
    private final ConsumerSessionStorage sessionStorage;

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passkeys.PasskeysImpl$authenticate$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passkeys.PasskeysImpl", f = "PasskeysImpl.kt", l = {161}, m = "authenticate")
    public static final class AnonymousClass1 extends kf3 {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(jf3<? super AnonymousClass1> jf3Var) {
            super(jf3Var);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PasskeysImpl.this.authenticate((Passkeys.AuthenticateParameters) null, this);
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passkeys.PasskeysImpl$authenticate$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passkeys.PasskeysImpl$authenticate$2", f = "PasskeysImpl.kt", l = {165, 171, 177, 184}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        final /* synthetic */ Passkeys.AuthenticateParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Passkeys.AuthenticateParameters authenticateParameters, jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authenticateParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasskeysImpl.this.new AnonymousClass2(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<WebAuthnAuthenticateResponseData>> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
        
            if (r13 == r5) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x006b, code lost:
        
            if (r13 == r5) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00af, code lost:
        
            if (r13 == r5) goto L30;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 204
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.consumer.passkeys.PasskeysImpl.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passkeys.PasskeysImpl$authenticate$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passkeys.PasskeysImpl$authenticate$3", f = "PasskeysImpl.kt", l = {202}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ Passkeys.AuthenticateParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Passkeys.AuthenticateParameters authenticateParameters, Function1 function1, jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authenticateParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasskeysImpl.this.new AnonymousClass3(this.$parameters, this.$callback, jf3Var);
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
                PasskeysImpl passkeysImpl = PasskeysImpl.this;
                Passkeys.AuthenticateParameters authenticateParameters = this.$parameters;
                this.label = 1;
                obj = passkeysImpl.authenticate(authenticateParameters, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passkeys.PasskeysImpl$authenticateCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passkeys.PasskeysImpl$authenticateCompletable$1", f = "PasskeysImpl.kt", l = {212}, m = "invokeSuspend")
    public static final class C01561 extends utb implements bb5 {
        final /* synthetic */ Passkeys.AuthenticateParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01561(Passkeys.AuthenticateParameters authenticateParameters, jf3<? super C01561> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authenticateParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasskeysImpl.this.new C01561(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<WebAuthnAuthenticateResponseData>> jf3Var) {
            return ((C01561) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            PasskeysImpl passkeysImpl = PasskeysImpl.this;
            Passkeys.AuthenticateParameters authenticateParameters = this.$parameters;
            this.label = 1;
            Object objAuthenticate = passkeysImpl.authenticate(authenticateParameters, this);
            zh3 zh3Var = zh3.a;
            return objAuthenticate == zh3Var ? zh3Var : objAuthenticate;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passkeys.PasskeysImpl$register$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passkeys.PasskeysImpl", f = "PasskeysImpl.kt", l = {111}, m = "register")
    public static final class C01571 extends kf3 {
        int label;
        /* synthetic */ Object result;

        public C01571(jf3<? super C01571> jf3Var) {
            super(jf3Var);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PasskeysImpl.this.register((Passkeys.RegisterParameters) null, this);
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passkeys.PasskeysImpl$register$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passkeys.PasskeysImpl$register$2", f = "PasskeysImpl.kt", l = {114, 121, 128}, m = "invokeSuspend")
    public static final class C01582 extends utb implements bb5 {
        final /* synthetic */ Passkeys.RegisterParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01582(Passkeys.RegisterParameters registerParameters, jf3<? super C01582> jf3Var) {
            super(2, jf3Var);
            this.$parameters = registerParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasskeysImpl.this.new C01582(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<WebAuthnRegisterData>> jf3Var) {
            return ((C01582) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0086, code lost:
        
            if (r12 == r4) goto L20;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                int r0 = r11.label
                r1 = 3
                r2 = 2
                r3 = 1
                zh3 r4 = defpackage.zh3.a
                if (r0 == 0) goto L26
                if (r0 == r3) goto L21
                if (r0 == r2) goto L1c
                if (r0 != r1) goto L15
                defpackage.mwc.g(r12)
                r10 = r11
                goto L89
            L15:
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.oq3.j(r11)
                r11 = 0
                return r11
            L1c:
                defpackage.mwc.g(r12)
                r10 = r11
                goto L76
            L21:
                defpackage.mwc.g(r12)
                r10 = r11
                goto L4c
            L26:
                defpackage.mwc.g(r12)
                com.stytch.sdk.consumer.passkeys.PasskeysImpl r12 = com.stytch.sdk.consumer.passkeys.PasskeysImpl.this
                com.stytch.sdk.consumer.network.StytchApi$WebAuthn r5 = com.stytch.sdk.consumer.passkeys.PasskeysImpl.access$getApi$p(r12)
                com.stytch.sdk.consumer.passkeys.Passkeys$RegisterParameters r12 = r11.$parameters
                java.lang.String r6 = r12.getDomain()
                com.stytch.sdk.consumer.passkeys.Passkeys$RegisterParameters r12 = r11.$parameters
                android.app.Activity r12 = r12.getActivity()
                java.lang.String r7 = android.webkit.WebSettings.getDefaultUserAgent(r12)
                r11.label = r3
                java.lang.String r8 = "platform"
                r9 = 1
                r10 = r11
                java.lang.Object r12 = r5.registerStart(r6, r7, r8, r9, r10)
                if (r12 != r4) goto L4c
                goto L88
            L4c:
                com.stytch.sdk.common.StytchResult r12 = (com.stytch.sdk.common.StytchResult) r12
                java.lang.Object r11 = com.stytch.sdk.common.StytchResultKt.getValueOrThrow(r12)
                r6 = r11
                com.stytch.sdk.consumer.network.models.WebAuthnRegisterStartData r6 = (com.stytch.sdk.consumer.network.models.WebAuthnRegisterStartData) r6
                com.stytch.sdk.consumer.passkeys.PasskeysImpl r11 = com.stytch.sdk.consumer.passkeys.PasskeysImpl.this
                com.stytch.sdk.consumer.passkeys.PasskeysProvider r5 = com.stytch.sdk.consumer.passkeys.PasskeysImpl.access$getProvider$p(r11)
                com.stytch.sdk.consumer.passkeys.Passkeys$RegisterParameters r11 = r10.$parameters
                com.stytch.sdk.consumer.passkeys.Passkeys$PasskeyCredentialOptions r7 = r11.getOptions()
                com.stytch.sdk.consumer.passkeys.Passkeys$RegisterParameters r11 = r10.$parameters
                android.app.Activity r8 = r11.getActivity()
                com.stytch.sdk.consumer.passkeys.PasskeysImpl r11 = com.stytch.sdk.consumer.passkeys.PasskeysImpl.this
                com.stytch.sdk.common.StytchDispatchers r9 = com.stytch.sdk.consumer.passkeys.PasskeysImpl.access$getDispatchers$p(r11)
                r10.label = r2
                java.lang.Object r12 = r5.createPublicKeyCredential(r6, r7, r8, r9, r10)
                if (r12 != r4) goto L76
                goto L88
            L76:
                oi3 r12 = (defpackage.oi3) r12
                com.stytch.sdk.consumer.passkeys.PasskeysImpl r11 = com.stytch.sdk.consumer.passkeys.PasskeysImpl.this
                com.stytch.sdk.consumer.network.StytchApi$WebAuthn r11 = com.stytch.sdk.consumer.passkeys.PasskeysImpl.access$getApi$p(r11)
                java.lang.String r12 = r12.a
                r10.label = r1
                java.lang.Object r12 = r11.register(r12, r10)
                if (r12 != r4) goto L89
            L88:
                return r4
            L89:
                com.stytch.sdk.consumer.passkeys.PasskeysImpl r11 = com.stytch.sdk.consumer.passkeys.PasskeysImpl.this
                r0 = r12
                com.stytch.sdk.common.StytchResult r0 = (com.stytch.sdk.common.StytchResult) r0
                com.stytch.sdk.consumer.sessions.ConsumerSessionStorage r1 = com.stytch.sdk.consumer.passkeys.PasskeysImpl.access$getSessionStorage$p(r11)
                com.stytch.sdk.consumer.ConsumerAuthMethod r2 = com.stytch.sdk.consumer.ConsumerAuthMethod.PASSKEYS
                r1.setLastAuthMethodUsed$sdk_release(r2)
                com.stytch.sdk.common.StytchDispatchers r1 = com.stytch.sdk.consumer.passkeys.PasskeysImpl.access$getDispatchers$p(r11)
                com.stytch.sdk.consumer.sessions.ConsumerSessionStorage r11 = com.stytch.sdk.consumer.passkeys.PasskeysImpl.access$getSessionStorage$p(r11)
                com.stytch.sdk.consumer.extensions.StytchResultExtKt.launchSessionUpdater(r0, r1, r11)
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.consumer.passkeys.PasskeysImpl.C01582.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passkeys.PasskeysImpl$register$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passkeys.PasskeysImpl$register$3", f = "PasskeysImpl.kt", l = {145}, m = "invokeSuspend")
    public static final class C01593 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ Passkeys.RegisterParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01593(Passkeys.RegisterParameters registerParameters, Function1 function1, jf3<? super C01593> jf3Var) {
            super(2, jf3Var);
            this.$parameters = registerParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasskeysImpl.this.new C01593(this.$parameters, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01593) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                PasskeysImpl passkeysImpl = PasskeysImpl.this;
                Passkeys.RegisterParameters registerParameters = this.$parameters;
                this.label = 1;
                obj = passkeysImpl.register(registerParameters, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passkeys.PasskeysImpl$registerCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passkeys.PasskeysImpl$registerCompletable$1", f = "PasskeysImpl.kt", l = {155}, m = "invokeSuspend")
    public static final class C01601 extends utb implements bb5 {
        final /* synthetic */ Passkeys.RegisterParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01601(Passkeys.RegisterParameters registerParameters, jf3<? super C01601> jf3Var) {
            super(2, jf3Var);
            this.$parameters = registerParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasskeysImpl.this.new C01601(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<WebAuthnRegisterData>> jf3Var) {
            return ((C01601) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            PasskeysImpl passkeysImpl = PasskeysImpl.this;
            Passkeys.RegisterParameters registerParameters = this.$parameters;
            this.label = 1;
            Object objRegister = passkeysImpl.register(registerParameters, this);
            zh3 zh3Var = zh3.a;
            return objRegister == zh3Var ? zh3Var : objRegister;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passkeys.PasskeysImpl$update$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passkeys.PasskeysImpl$update$2", f = "PasskeysImpl.kt", l = {217}, m = "invokeSuspend")
    public static final class C01612 extends utb implements bb5 {
        final /* synthetic */ Passkeys.UpdateParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01612(Passkeys.UpdateParameters updateParameters, jf3<? super C01612> jf3Var) {
            super(2, jf3Var);
            this.$parameters = updateParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasskeysImpl.this.new C01612(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<WebAuthnUpdateResponseData>> jf3Var) {
            return ((C01612) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            StytchApi.WebAuthn webAuthn = PasskeysImpl.this.api;
            String id = this.$parameters.getId();
            String name = this.$parameters.getName();
            this.label = 1;
            Object objUpdate = webAuthn.update(id, name, this);
            zh3 zh3Var = zh3.a;
            return objUpdate == zh3Var ? zh3Var : objUpdate;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passkeys.PasskeysImpl$update$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passkeys.PasskeysImpl$update$3", f = "PasskeysImpl.kt", l = {228}, m = "invokeSuspend")
    public static final class C01623 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ Passkeys.UpdateParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01623(Passkeys.UpdateParameters updateParameters, Function1 function1, jf3<? super C01623> jf3Var) {
            super(2, jf3Var);
            this.$parameters = updateParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasskeysImpl.this.new C01623(this.$parameters, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01623) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                PasskeysImpl passkeysImpl = PasskeysImpl.this;
                Passkeys.UpdateParameters updateParameters = this.$parameters;
                this.label = 1;
                obj = passkeysImpl.update(updateParameters, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passkeys.PasskeysImpl$updateCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passkeys.PasskeysImpl$updateCompletable$1", f = "PasskeysImpl.kt", l = {236}, m = "invokeSuspend")
    public static final class C01631 extends utb implements bb5 {
        final /* synthetic */ Passkeys.UpdateParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01631(Passkeys.UpdateParameters updateParameters, jf3<? super C01631> jf3Var) {
            super(2, jf3Var);
            this.$parameters = updateParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasskeysImpl.this.new C01631(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<WebAuthnUpdateResponseData>> jf3Var) {
            return ((C01631) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            PasskeysImpl passkeysImpl = PasskeysImpl.this;
            Passkeys.UpdateParameters updateParameters = this.$parameters;
            this.label = 1;
            Object objUpdate = passkeysImpl.update(updateParameters, this);
            zh3 zh3Var = zh3.a;
            return objUpdate == zh3Var ? zh3Var : objUpdate;
        }
    }

    public PasskeysImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, ConsumerSessionStorage consumerSessionStorage, StytchApi.WebAuthn webAuthn, PasskeysProvider passkeysProvider) {
        xh3Var.getClass();
        stytchDispatchers.getClass();
        consumerSessionStorage.getClass();
        webAuthn.getClass();
        passkeysProvider.getClass();
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.sessionStorage = consumerSessionStorage;
        this.api = webAuthn;
        this.provider = passkeysProvider;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.stytch.sdk.consumer.passkeys.Passkeys
    public Object authenticate(Passkeys.AuthenticateParameters authenticateParameters, jf3<? super StytchResult<WebAuthnAuthenticateResponseData>> jf3Var) {
        AnonymousClass1 anonymousClass1;
        if (jf3Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) jf3Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(jf3Var);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(jf3Var);
        }
        Object objG = anonymousClass1.result;
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                mwc.g(objG);
                if (!isSupported()) {
                    return new StytchResult.Error(new StytchPasskeysNotSupportedError());
                }
                oh3 io2 = this.dispatchers.getIo();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(authenticateParameters, null);
                anonymousClass1.label = 1;
                objG = wye.g(io2, anonymousClass2, anonymousClass1);
                zh3 zh3Var = zh3.a;
                if (objG == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(objG);
            }
            return (StytchResult) objG;
        } catch (Exception e) {
            return new StytchResult.Error(new StytchInternalError(e, null, 2, null));
        }
    }

    @Override // com.stytch.sdk.consumer.passkeys.Passkeys
    public CompletableFuture<StytchResult<WebAuthnAuthenticateResponseData>> authenticateCompletable(Passkeys.AuthenticateParameters authenticateParameters) {
        authenticateParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01561(authenticateParameters, null), 3));
    }

    @Override // com.stytch.sdk.consumer.passkeys.Passkeys
    public boolean isSupported() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.stytch.sdk.consumer.passkeys.Passkeys
    public Object register(Passkeys.RegisterParameters registerParameters, jf3<? super StytchResult<WebAuthnRegisterData>> jf3Var) {
        C01571 c01571;
        if (jf3Var instanceof C01571) {
            c01571 = (C01571) jf3Var;
            int i = c01571.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01571.label = i - Integer.MIN_VALUE;
            } else {
                c01571 = new C01571(jf3Var);
            }
        } else {
            c01571 = new C01571(jf3Var);
        }
        Object objG = c01571.result;
        int i2 = c01571.label;
        try {
            if (i2 == 0) {
                mwc.g(objG);
                if (!isSupported()) {
                    return new StytchResult.Error(new StytchPasskeysNotSupportedError());
                }
                oh3 io2 = this.dispatchers.getIo();
                C01582 c01582 = new C01582(registerParameters, null);
                c01571.label = 1;
                objG = wye.g(io2, c01582, c01571);
                zh3 zh3Var = zh3.a;
                if (objG == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(objG);
            }
            return (StytchResult) objG;
        } catch (Exception e) {
            return new StytchResult.Error(new StytchInternalError(e, null, 2, null));
        }
    }

    @Override // com.stytch.sdk.consumer.passkeys.Passkeys
    public CompletableFuture<StytchResult<WebAuthnRegisterData>> registerCompletable(Passkeys.RegisterParameters registerParameters) {
        registerParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01601(registerParameters, null), 3));
    }

    @Override // com.stytch.sdk.consumer.passkeys.Passkeys
    public void update(Passkeys.UpdateParameters updateParameters, Function1 function1) {
        updateParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01623(updateParameters, function1, null), 2);
    }

    @Override // com.stytch.sdk.consumer.passkeys.Passkeys
    public CompletableFuture<StytchResult<WebAuthnUpdateResponseData>> updateCompletable(Passkeys.UpdateParameters updateParameters) {
        updateParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01631(updateParameters, null), 3));
    }

    @Override // com.stytch.sdk.consumer.passkeys.Passkeys
    public Object update(Passkeys.UpdateParameters updateParameters, jf3<? super StytchResult<WebAuthnUpdateResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C01612(updateParameters, null), jf3Var);
    }

    public /* synthetic */ PasskeysImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, ConsumerSessionStorage consumerSessionStorage, StytchApi.WebAuthn webAuthn, PasskeysProvider passkeysProvider, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(xh3Var, stytchDispatchers, consumerSessionStorage, webAuthn, (i & 16) != 0 ? new PasskeysProviderImpl() : passkeysProvider);
    }

    @Override // com.stytch.sdk.consumer.passkeys.Passkeys
    public void authenticate(Passkeys.AuthenticateParameters authenticateParameters, Function1 function1) {
        authenticateParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new AnonymousClass3(authenticateParameters, function1, null), 2);
    }

    @Override // com.stytch.sdk.consumer.passkeys.Passkeys
    public void register(Passkeys.RegisterParameters registerParameters, Function1 function1) {
        registerParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01593(registerParameters, function1, null), 2);
    }
}
