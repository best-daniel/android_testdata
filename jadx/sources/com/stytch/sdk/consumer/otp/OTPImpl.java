package com.stytch.sdk.consumer.otp;

import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.network.models.LoginOrCreateOTPData;
import com.stytch.sdk.common.network.models.OTPSendResponseData;
import com.stytch.sdk.consumer.ConsumerAuthMethod;
import com.stytch.sdk.consumer.StytchClient;
import com.stytch.sdk.consumer.extensions.StytchResultExtKt;
import com.stytch.sdk.consumer.network.StytchApi;
import com.stytch.sdk.consumer.network.models.OTPsAuthenticateResponseData;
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
public final class OTPImpl implements OTP {
    public static final int $stable = 8;
    private final StytchApi.OTP api;
    private final StytchDispatchers dispatchers;
    private final OTP.EmailOTP email;
    private final xh3 externalScope;
    private final ConsumerSessionStorage sessionStorage;
    private final OTP.SmsOTP sms;
    private final OTP.WhatsAppOTP whatsapp;

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.otp.OTPImpl$authenticate$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.otp.OTPImpl$authenticate$2", f = "OTPImpl.kt", l = {35}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        final /* synthetic */ OTP.AuthParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(OTP.AuthParameters authParameters, jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return OTPImpl.this.new AnonymousClass2(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<OTPsAuthenticateResponseData>> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchApi.OTP otp = OTPImpl.this.api;
                String token = this.$parameters.getToken();
                String methodId = this.$parameters.getMethodId();
                int sessionDurationMinutes = this.$parameters.getSessionDurationMinutes();
                this.label = 1;
                obj = otp.authenticateWithOTP(token, methodId, sessionDurationMinutes, this);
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
            OTPImpl oTPImpl = OTPImpl.this;
            oTPImpl.sessionStorage.setMethodId(null);
            oTPImpl.sessionStorage.setLastAuthMethodUsed$sdk_release(ConsumerAuthMethod.OTP);
            StytchResultExtKt.launchSessionUpdater((StytchResult) obj, oTPImpl.dispatchers, oTPImpl.sessionStorage);
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.otp.OTPImpl$authenticate$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.otp.OTPImpl$authenticate$3", f = "OTPImpl.kt", l = {51}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ OTP.AuthParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(OTP.AuthParameters authParameters, Function1 function1, jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authParameters;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return OTPImpl.this.new AnonymousClass3(this.$parameters, this.$callback, jf3Var);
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
                OTPImpl oTPImpl = OTPImpl.this;
                OTP.AuthParameters authParameters = this.$parameters;
                this.label = 1;
                obj = oTPImpl.authenticate(authParameters, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.otp.OTPImpl$authenticateCompletable$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.otp.OTPImpl$authenticateCompletable$1", f = "OTPImpl.kt", l = {59}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ OTP.AuthParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OTP.AuthParameters authParameters, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$parameters = authParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return OTPImpl.this.new AnonymousClass1(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<OTPsAuthenticateResponseData>> jf3Var) {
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
            OTPImpl oTPImpl = OTPImpl.this;
            OTP.AuthParameters authParameters = this.$parameters;
            this.label = 1;
            Object objAuthenticate = oTPImpl.authenticate(authParameters, this);
            zh3 zh3Var = zh3.a;
            return objAuthenticate == zh3Var ? zh3Var : objAuthenticate;
        }
    }

    public OTPImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, ConsumerSessionStorage consumerSessionStorage, StytchApi.OTP otp) {
        xh3Var.getClass();
        stytchDispatchers.getClass();
        consumerSessionStorage.getClass();
        otp.getClass();
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.sessionStorage = consumerSessionStorage;
        this.api = otp;
        this.sms = new SmsOTPImpl();
        this.whatsapp = new WhatsAppOTPImpl();
        this.email = new EmailOTPImpl();
    }

    @Override // com.stytch.sdk.consumer.otp.OTP
    public void authenticate(OTP.AuthParameters authParameters, Function1 function1) {
        authParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new AnonymousClass3(authParameters, function1, null), 2);
    }

    @Override // com.stytch.sdk.consumer.otp.OTP
    public CompletableFuture<StytchResult<OTPsAuthenticateResponseData>> authenticateCompletable(OTP.AuthParameters authParameters) {
        authParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new AnonymousClass1(authParameters, null), 3));
    }

    @Override // com.stytch.sdk.consumer.otp.OTP
    public OTP.EmailOTP getEmail() {
        return this.email;
    }

    @Override // com.stytch.sdk.consumer.otp.OTP
    public OTP.SmsOTP getSms() {
        return this.sms;
    }

    @Override // com.stytch.sdk.consumer.otp.OTP
    public OTP.WhatsAppOTP getWhatsapp() {
        return this.whatsapp;
    }

    @Override // com.stytch.sdk.consumer.otp.OTP
    public Object authenticate(OTP.AuthParameters authParameters, jf3<? super StytchResult<OTPsAuthenticateResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new AnonymousClass2(authParameters, null), jf3Var);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public final class EmailOTPImpl implements OTP.EmailOTP {
        public EmailOTPImpl() {
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.stytch.sdk.consumer.otp.OTP.EmailOTP
        public Object loginOrCreate(OTP.EmailOTP.Parameters parameters, jf3<? super StytchResult<LoginOrCreateOTPData>> jf3Var) {
            OTPImpl$EmailOTPImpl$loginOrCreate$1 oTPImpl$EmailOTPImpl$loginOrCreate$1;
            oo9 oo9Var;
            if (jf3Var instanceof OTPImpl$EmailOTPImpl$loginOrCreate$1) {
                oTPImpl$EmailOTPImpl$loginOrCreate$1 = (OTPImpl$EmailOTPImpl$loginOrCreate$1) jf3Var;
                int i = oTPImpl$EmailOTPImpl$loginOrCreate$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    oTPImpl$EmailOTPImpl$loginOrCreate$1.label = i - Integer.MIN_VALUE;
                } else {
                    oTPImpl$EmailOTPImpl$loginOrCreate$1 = new OTPImpl$EmailOTPImpl$loginOrCreate$1(this, jf3Var);
                }
            } else {
                oTPImpl$EmailOTPImpl$loginOrCreate$1 = new OTPImpl$EmailOTPImpl$loginOrCreate$1(this, jf3Var);
            }
            Object obj = oTPImpl$EmailOTPImpl$loginOrCreate$1.result;
            int i2 = oTPImpl$EmailOTPImpl$loginOrCreate$1.label;
            if (i2 == 0) {
                oo9 oo9VarL = ksb.l(obj);
                oh3 io2 = OTPImpl.this.dispatchers.getIo();
                OTPImpl$EmailOTPImpl$loginOrCreate$2 oTPImpl$EmailOTPImpl$loginOrCreate$2 = new OTPImpl$EmailOTPImpl$loginOrCreate$2(oo9VarL, OTPImpl.this, parameters, null);
                oTPImpl$EmailOTPImpl$loginOrCreate$1.L$0 = oo9VarL;
                oTPImpl$EmailOTPImpl$loginOrCreate$1.label = 1;
                Object objG = wye.g(io2, oTPImpl$EmailOTPImpl$loginOrCreate$2, oTPImpl$EmailOTPImpl$loginOrCreate$1);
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
                oo9Var = (oo9) oTPImpl$EmailOTPImpl$loginOrCreate$1.L$0;
                mwc.g(obj);
            }
            return oo9Var.a;
        }

        @Override // com.stytch.sdk.consumer.otp.OTP.EmailOTP
        public CompletableFuture<StytchResult<LoginOrCreateOTPData>> loginOrCreateCompletable(OTP.EmailOTP.Parameters parameters) {
            parameters.getClass();
            return x09.a(wye.a(OTPImpl.this.externalScope, null, null, new OTPImpl$EmailOTPImpl$loginOrCreateCompletable$1(this, parameters, null), 3));
        }

        @Override // com.stytch.sdk.consumer.otp.OTP.EmailOTP
        public void send(OTP.EmailOTP.Parameters parameters, Function1 function1) {
            parameters.getClass();
            function1.getClass();
            wye.e(OTPImpl.this.externalScope, OTPImpl.this.dispatchers.getUi(), null, new OTPImpl$EmailOTPImpl$send$3(this, parameters, function1, null), 2);
        }

        @Override // com.stytch.sdk.consumer.otp.OTP.EmailOTP
        public CompletableFuture<StytchResult<OTPSendResponseData>> sendCompletable(OTP.EmailOTP.Parameters parameters) {
            parameters.getClass();
            return x09.a(wye.a(OTPImpl.this.externalScope, null, null, new OTPImpl$EmailOTPImpl$sendCompletable$1(this, parameters, null), 3));
        }

        @Override // com.stytch.sdk.consumer.otp.OTP.EmailOTP
        public Object send(OTP.EmailOTP.Parameters parameters, jf3<? super StytchResult<OTPSendResponseData>> jf3Var) {
            return wye.g(OTPImpl.this.dispatchers.getIo(), new OTPImpl$EmailOTPImpl$send$2(OTPImpl.this, parameters, null), jf3Var);
        }

        @Override // com.stytch.sdk.consumer.otp.OTP.EmailOTP
        public void loginOrCreate(OTP.EmailOTP.Parameters parameters, Function1 function1) {
            parameters.getClass();
            function1.getClass();
            wye.e(OTPImpl.this.externalScope, OTPImpl.this.dispatchers.getUi(), null, new OTPImpl$EmailOTPImpl$loginOrCreate$3(this, parameters, function1, null), 2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public final class SmsOTPImpl implements OTP.SmsOTP {
        public SmsOTPImpl() {
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.stytch.sdk.consumer.otp.OTP.SmsOTP
        public Object loginOrCreate(OTP.SmsOTP.Parameters parameters, jf3<? super StytchResult<LoginOrCreateOTPData>> jf3Var) {
            OTPImpl$SmsOTPImpl$loginOrCreate$1 oTPImpl$SmsOTPImpl$loginOrCreate$1;
            oo9 oo9Var;
            if (jf3Var instanceof OTPImpl$SmsOTPImpl$loginOrCreate$1) {
                oTPImpl$SmsOTPImpl$loginOrCreate$1 = (OTPImpl$SmsOTPImpl$loginOrCreate$1) jf3Var;
                int i = oTPImpl$SmsOTPImpl$loginOrCreate$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    oTPImpl$SmsOTPImpl$loginOrCreate$1.label = i - Integer.MIN_VALUE;
                } else {
                    oTPImpl$SmsOTPImpl$loginOrCreate$1 = new OTPImpl$SmsOTPImpl$loginOrCreate$1(this, jf3Var);
                }
            } else {
                oTPImpl$SmsOTPImpl$loginOrCreate$1 = new OTPImpl$SmsOTPImpl$loginOrCreate$1(this, jf3Var);
            }
            Object obj = oTPImpl$SmsOTPImpl$loginOrCreate$1.result;
            int i2 = oTPImpl$SmsOTPImpl$loginOrCreate$1.label;
            if (i2 == 0) {
                oo9 oo9VarL = ksb.l(obj);
                if (parameters.getEnableAutofill()) {
                    StytchClient.INSTANCE.startSmsRetriever$sdk_release(parameters.getAutofillSessionDurationMinutes());
                }
                oh3 io2 = OTPImpl.this.dispatchers.getIo();
                OTPImpl$SmsOTPImpl$loginOrCreate$2 oTPImpl$SmsOTPImpl$loginOrCreate$2 = new OTPImpl$SmsOTPImpl$loginOrCreate$2(oo9VarL, OTPImpl.this, parameters, null);
                oTPImpl$SmsOTPImpl$loginOrCreate$1.L$0 = oo9VarL;
                oTPImpl$SmsOTPImpl$loginOrCreate$1.label = 1;
                Object objG = wye.g(io2, oTPImpl$SmsOTPImpl$loginOrCreate$2, oTPImpl$SmsOTPImpl$loginOrCreate$1);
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
                oo9Var = (oo9) oTPImpl$SmsOTPImpl$loginOrCreate$1.L$0;
                mwc.g(obj);
            }
            return oo9Var.a;
        }

        @Override // com.stytch.sdk.consumer.otp.OTP.SmsOTP
        public CompletableFuture<StytchResult<LoginOrCreateOTPData>> loginOrCreateCompletable(OTP.SmsOTP.Parameters parameters) {
            parameters.getClass();
            return x09.a(wye.a(OTPImpl.this.externalScope, null, null, new OTPImpl$SmsOTPImpl$loginOrCreateCompletable$1(this, parameters, null), 3));
        }

        @Override // com.stytch.sdk.consumer.otp.OTP.SmsOTP
        public void send(OTP.SmsOTP.Parameters parameters, Function1 function1) {
            parameters.getClass();
            function1.getClass();
            wye.e(OTPImpl.this.externalScope, OTPImpl.this.dispatchers.getUi(), null, new OTPImpl$SmsOTPImpl$send$3(this, parameters, function1, null), 2);
        }

        @Override // com.stytch.sdk.consumer.otp.OTP.SmsOTP
        public CompletableFuture<StytchResult<OTPSendResponseData>> sendCompletable(OTP.SmsOTP.Parameters parameters) {
            parameters.getClass();
            return x09.a(wye.a(OTPImpl.this.externalScope, null, null, new OTPImpl$SmsOTPImpl$sendCompletable$1(this, parameters, null), 3));
        }

        @Override // com.stytch.sdk.consumer.otp.OTP.SmsOTP
        public Object send(OTP.SmsOTP.Parameters parameters, jf3<? super StytchResult<OTPSendResponseData>> jf3Var) {
            return wye.g(OTPImpl.this.dispatchers.getIo(), new OTPImpl$SmsOTPImpl$send$2(parameters, OTPImpl.this, null), jf3Var);
        }

        @Override // com.stytch.sdk.consumer.otp.OTP.SmsOTP
        public void loginOrCreate(OTP.SmsOTP.Parameters parameters, Function1 function1) {
            parameters.getClass();
            function1.getClass();
            wye.e(OTPImpl.this.externalScope, OTPImpl.this.dispatchers.getUi(), null, new OTPImpl$SmsOTPImpl$loginOrCreate$3(this, parameters, function1, null), 2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public final class WhatsAppOTPImpl implements OTP.WhatsAppOTP {
        public WhatsAppOTPImpl() {
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.stytch.sdk.consumer.otp.OTP.WhatsAppOTP
        public Object loginOrCreate(OTP.WhatsAppOTP.Parameters parameters, jf3<? super StytchResult<LoginOrCreateOTPData>> jf3Var) {
            OTPImpl$WhatsAppOTPImpl$loginOrCreate$1 oTPImpl$WhatsAppOTPImpl$loginOrCreate$1;
            oo9 oo9Var;
            if (jf3Var instanceof OTPImpl$WhatsAppOTPImpl$loginOrCreate$1) {
                oTPImpl$WhatsAppOTPImpl$loginOrCreate$1 = (OTPImpl$WhatsAppOTPImpl$loginOrCreate$1) jf3Var;
                int i = oTPImpl$WhatsAppOTPImpl$loginOrCreate$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    oTPImpl$WhatsAppOTPImpl$loginOrCreate$1.label = i - Integer.MIN_VALUE;
                } else {
                    oTPImpl$WhatsAppOTPImpl$loginOrCreate$1 = new OTPImpl$WhatsAppOTPImpl$loginOrCreate$1(this, jf3Var);
                }
            } else {
                oTPImpl$WhatsAppOTPImpl$loginOrCreate$1 = new OTPImpl$WhatsAppOTPImpl$loginOrCreate$1(this, jf3Var);
            }
            Object obj = oTPImpl$WhatsAppOTPImpl$loginOrCreate$1.result;
            int i2 = oTPImpl$WhatsAppOTPImpl$loginOrCreate$1.label;
            if (i2 == 0) {
                oo9 oo9VarL = ksb.l(obj);
                oh3 io2 = OTPImpl.this.dispatchers.getIo();
                OTPImpl$WhatsAppOTPImpl$loginOrCreate$2 oTPImpl$WhatsAppOTPImpl$loginOrCreate$2 = new OTPImpl$WhatsAppOTPImpl$loginOrCreate$2(oo9VarL, OTPImpl.this, parameters, null);
                oTPImpl$WhatsAppOTPImpl$loginOrCreate$1.L$0 = oo9VarL;
                oTPImpl$WhatsAppOTPImpl$loginOrCreate$1.label = 1;
                Object objG = wye.g(io2, oTPImpl$WhatsAppOTPImpl$loginOrCreate$2, oTPImpl$WhatsAppOTPImpl$loginOrCreate$1);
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
                oo9Var = (oo9) oTPImpl$WhatsAppOTPImpl$loginOrCreate$1.L$0;
                mwc.g(obj);
            }
            return oo9Var.a;
        }

        @Override // com.stytch.sdk.consumer.otp.OTP.WhatsAppOTP
        public CompletableFuture<StytchResult<LoginOrCreateOTPData>> loginOrCreateCompletable(OTP.WhatsAppOTP.Parameters parameters) {
            parameters.getClass();
            return x09.a(wye.a(OTPImpl.this.externalScope, null, null, new OTPImpl$WhatsAppOTPImpl$loginOrCreateCompletable$1(this, parameters, null), 3));
        }

        @Override // com.stytch.sdk.consumer.otp.OTP.WhatsAppOTP
        public void send(OTP.WhatsAppOTP.Parameters parameters, Function1 function1) {
            parameters.getClass();
            function1.getClass();
            wye.e(OTPImpl.this.externalScope, OTPImpl.this.dispatchers.getUi(), null, new OTPImpl$WhatsAppOTPImpl$send$3(this, parameters, function1, null), 2);
        }

        @Override // com.stytch.sdk.consumer.otp.OTP.WhatsAppOTP
        public CompletableFuture<StytchResult<OTPSendResponseData>> sendCompletable(OTP.WhatsAppOTP.Parameters parameters) {
            parameters.getClass();
            return x09.a(wye.a(OTPImpl.this.externalScope, null, null, new OTPImpl$WhatsAppOTPImpl$sendCompletable$1(this, parameters, null), 3));
        }

        @Override // com.stytch.sdk.consumer.otp.OTP.WhatsAppOTP
        public Object send(OTP.WhatsAppOTP.Parameters parameters, jf3<? super StytchResult<OTPSendResponseData>> jf3Var) {
            return wye.g(OTPImpl.this.dispatchers.getIo(), new OTPImpl$WhatsAppOTPImpl$send$2(OTPImpl.this, parameters, null), jf3Var);
        }

        @Override // com.stytch.sdk.consumer.otp.OTP.WhatsAppOTP
        public void loginOrCreate(OTP.WhatsAppOTP.Parameters parameters, Function1 function1) {
            parameters.getClass();
            function1.getClass();
            wye.e(OTPImpl.this.externalScope, OTPImpl.this.dispatchers.getUi(), null, new OTPImpl$WhatsAppOTPImpl$loginOrCreate$3(this, parameters, function1, null), 2);
        }
    }
}
