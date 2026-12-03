package com.stytch.sdk.b2b.otp;

import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.b2b.network.models.B2BDiscoveryOTPEmailAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.B2BDiscoveryOTPEmailSendResponseData;
import com.stytch.sdk.b2b.network.models.B2BOTPsEmailAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.B2BOTPsEmailLoginOrSignupResponseData;
import com.stytch.sdk.b2b.network.models.SMSAuthenticateResponseData;
import com.stytch.sdk.b2b.sessions.B2BSessionStorage;
import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.network.models.BasicData;
import defpackage.jf3;
import defpackage.wye;
import defpackage.x09;
import defpackage.xh3;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class OTPImpl implements OTP {
    public static final int $stable = 8;
    private final StytchB2BApi.OTP api;
    private final StytchDispatchers dispatchers;
    private final OTP.Email email;
    private final xh3 externalScope;
    private final B2BSessionStorage sessionStorage;
    private final OTP.SMS sms;

    public OTPImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, B2BSessionStorage b2BSessionStorage, StytchB2BApi.OTP otp) {
        xh3Var.getClass();
        stytchDispatchers.getClass();
        b2BSessionStorage.getClass();
        otp.getClass();
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.sessionStorage = b2BSessionStorage;
        this.api = otp;
        this.sms = new SMSImpl();
        this.email = new EmailImpl();
    }

    @Override // com.stytch.sdk.b2b.otp.OTP
    public OTP.Email getEmail() {
        return this.email;
    }

    @Override // com.stytch.sdk.b2b.otp.OTP
    public OTP.SMS getSms() {
        return this.sms;
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public final class EmailImpl implements OTP.Email {
        private final OTP.Email.Discovery discovery = new EmailDiscoveryImpl();

        public EmailImpl() {
        }

        @Override // com.stytch.sdk.b2b.otp.OTP.Email
        public void authenticate(OTP.Email.AuthenticateParameters authenticateParameters, Function1 function1) {
            authenticateParameters.getClass();
            function1.getClass();
            wye.e(OTPImpl.this.externalScope, OTPImpl.this.dispatchers.getUi(), null, new OTPImpl$EmailImpl$authenticate$3(function1, this, authenticateParameters, null), 2);
        }

        @Override // com.stytch.sdk.b2b.otp.OTP.Email
        public CompletableFuture<StytchResult<B2BOTPsEmailAuthenticateResponseData>> authenticateCompletable(OTP.Email.AuthenticateParameters authenticateParameters) {
            authenticateParameters.getClass();
            return x09.a(wye.a(OTPImpl.this.externalScope, null, null, new OTPImpl$EmailImpl$authenticateCompletable$1(this, authenticateParameters, null), 3));
        }

        @Override // com.stytch.sdk.b2b.otp.OTP.Email
        public OTP.Email.Discovery getDiscovery() {
            return this.discovery;
        }

        @Override // com.stytch.sdk.b2b.otp.OTP.Email
        public void loginOrSignup(OTP.Email.LoginOrSignupParameters loginOrSignupParameters, Function1 function1) {
            loginOrSignupParameters.getClass();
            function1.getClass();
            wye.e(OTPImpl.this.externalScope, OTPImpl.this.dispatchers.getUi(), null, new OTPImpl$EmailImpl$loginOrSignup$3(function1, this, loginOrSignupParameters, null), 2);
        }

        @Override // com.stytch.sdk.b2b.otp.OTP.Email
        public CompletableFuture<StytchResult<B2BOTPsEmailLoginOrSignupResponseData>> loginOrSignupCompletable(OTP.Email.LoginOrSignupParameters loginOrSignupParameters) {
            loginOrSignupParameters.getClass();
            return x09.a(wye.a(OTPImpl.this.externalScope, null, null, new OTPImpl$EmailImpl$loginOrSignupCompletable$1(this, loginOrSignupParameters, null), 3));
        }

        @Override // com.stytch.sdk.b2b.otp.OTP.Email
        public Object authenticate(OTP.Email.AuthenticateParameters authenticateParameters, jf3<? super StytchResult<B2BOTPsEmailAuthenticateResponseData>> jf3Var) {
            return wye.g(OTPImpl.this.dispatchers.getIo(), new OTPImpl$EmailImpl$authenticate$2(OTPImpl.this, authenticateParameters, null), jf3Var);
        }

        @Override // com.stytch.sdk.b2b.otp.OTP.Email
        public Object loginOrSignup(OTP.Email.LoginOrSignupParameters loginOrSignupParameters, jf3<? super StytchResult<B2BOTPsEmailLoginOrSignupResponseData>> jf3Var) {
            return wye.g(OTPImpl.this.dispatchers.getIo(), new OTPImpl$EmailImpl$loginOrSignup$2(OTPImpl.this, loginOrSignupParameters, null), jf3Var);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public final class EmailDiscoveryImpl implements OTP.Email.Discovery {
            public EmailDiscoveryImpl() {
            }

            @Override // com.stytch.sdk.b2b.otp.OTP.Email.Discovery
            public void authenticate(OTP.Email.Discovery.AuthenticateParameters authenticateParameters, Function1 function1) {
                authenticateParameters.getClass();
                function1.getClass();
                wye.e(OTPImpl.this.externalScope, OTPImpl.this.dispatchers.getUi(), null, new OTPImpl$EmailImpl$EmailDiscoveryImpl$authenticate$3(function1, this, authenticateParameters, null), 2);
            }

            @Override // com.stytch.sdk.b2b.otp.OTP.Email.Discovery
            public CompletableFuture<StytchResult<B2BDiscoveryOTPEmailAuthenticateResponseData>> authenticateCompletable(OTP.Email.Discovery.AuthenticateParameters authenticateParameters) {
                authenticateParameters.getClass();
                return x09.a(wye.a(OTPImpl.this.externalScope, null, null, new OTPImpl$EmailImpl$EmailDiscoveryImpl$authenticateCompletable$1(this, authenticateParameters, null), 3));
            }

            @Override // com.stytch.sdk.b2b.otp.OTP.Email.Discovery
            public void send(OTP.Email.Discovery.SendParameters sendParameters, Function1 function1) {
                sendParameters.getClass();
                function1.getClass();
                wye.e(OTPImpl.this.externalScope, OTPImpl.this.dispatchers.getUi(), null, new OTPImpl$EmailImpl$EmailDiscoveryImpl$send$3(function1, this, sendParameters, null), 2);
            }

            @Override // com.stytch.sdk.b2b.otp.OTP.Email.Discovery
            public CompletableFuture<StytchResult<B2BDiscoveryOTPEmailSendResponseData>> sendCompletable(OTP.Email.Discovery.SendParameters sendParameters) {
                sendParameters.getClass();
                return x09.a(wye.a(OTPImpl.this.externalScope, null, null, new OTPImpl$EmailImpl$EmailDiscoveryImpl$sendCompletable$1(this, sendParameters, null), 3));
            }

            @Override // com.stytch.sdk.b2b.otp.OTP.Email.Discovery
            public Object authenticate(OTP.Email.Discovery.AuthenticateParameters authenticateParameters, jf3<? super StytchResult<B2BDiscoveryOTPEmailAuthenticateResponseData>> jf3Var) {
                return wye.g(OTPImpl.this.dispatchers.getIo(), new OTPImpl$EmailImpl$EmailDiscoveryImpl$authenticate$2(OTPImpl.this, authenticateParameters, null), jf3Var);
            }

            @Override // com.stytch.sdk.b2b.otp.OTP.Email.Discovery
            public Object send(OTP.Email.Discovery.SendParameters sendParameters, jf3<? super StytchResult<B2BDiscoveryOTPEmailSendResponseData>> jf3Var) {
                return wye.g(OTPImpl.this.dispatchers.getIo(), new OTPImpl$EmailImpl$EmailDiscoveryImpl$send$2(OTPImpl.this, sendParameters, null), jf3Var);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public final class SMSImpl implements OTP.SMS {
        public SMSImpl() {
        }

        @Override // com.stytch.sdk.b2b.otp.OTP.SMS
        public void authenticate(OTP.SMS.AuthenticateParameters authenticateParameters, Function1 function1) {
            authenticateParameters.getClass();
            function1.getClass();
            wye.e(OTPImpl.this.externalScope, OTPImpl.this.dispatchers.getUi(), null, new OTPImpl$SMSImpl$authenticate$3(function1, this, authenticateParameters, null), 2);
        }

        @Override // com.stytch.sdk.b2b.otp.OTP.SMS
        public CompletableFuture<StytchResult<SMSAuthenticateResponseData>> authenticateCompletable(OTP.SMS.AuthenticateParameters authenticateParameters) {
            authenticateParameters.getClass();
            return x09.a(wye.a(OTPImpl.this.externalScope, null, null, new OTPImpl$SMSImpl$authenticateCompletable$1(this, authenticateParameters, null), 3));
        }

        @Override // com.stytch.sdk.b2b.otp.OTP.SMS
        public Object send(OTP.SMS.SendParameters sendParameters, jf3<? super StytchResult<BasicData>> jf3Var) {
            if (sendParameters.getEnableAutofill()) {
                StytchB2BClient.INSTANCE.startSmsRetriever$sdk_release(sendParameters.getAutofillSessionDurationMinutes());
            }
            return wye.g(OTPImpl.this.dispatchers.getIo(), new OTPImpl$SMSImpl$send$2(OTPImpl.this, sendParameters, null), jf3Var);
        }

        @Override // com.stytch.sdk.b2b.otp.OTP.SMS
        public CompletableFuture<StytchResult<BasicData>> sendCompletable(OTP.SMS.SendParameters sendParameters) {
            sendParameters.getClass();
            return x09.a(wye.a(OTPImpl.this.externalScope, null, null, new OTPImpl$SMSImpl$sendCompletable$1(this, sendParameters, null), 3));
        }

        @Override // com.stytch.sdk.b2b.otp.OTP.SMS
        public Object authenticate(OTP.SMS.AuthenticateParameters authenticateParameters, jf3<? super StytchResult<SMSAuthenticateResponseData>> jf3Var) {
            return wye.g(OTPImpl.this.dispatchers.getIo(), new OTPImpl$SMSImpl$authenticate$2(OTPImpl.this, authenticateParameters, null), jf3Var);
        }

        @Override // com.stytch.sdk.b2b.otp.OTP.SMS
        public void send(OTP.SMS.SendParameters sendParameters, Function1 function1) {
            sendParameters.getClass();
            function1.getClass();
            wye.e(OTPImpl.this.externalScope, OTPImpl.this.dispatchers.getUi(), null, new OTPImpl$SMSImpl$send$3(function1, this, sendParameters, null), 2);
        }
    }
}
