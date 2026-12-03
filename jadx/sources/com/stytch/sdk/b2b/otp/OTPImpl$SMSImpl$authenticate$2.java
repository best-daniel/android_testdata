package com.stytch.sdk.b2b.otp;

import com.stytch.sdk.b2b.extensions.StytchResultExtKt;
import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.b2b.network.models.SMSAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.SetMFAEnrollment;
import com.stytch.sdk.common.StytchResult;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.xh3;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.b2b.otp.OTPImpl$SMSImpl$authenticate$2", f = "OTPImpl.kt", l = {67}, m = "invokeSuspend")
public final class OTPImpl$SMSImpl$authenticate$2 extends utb implements bb5 {
    final /* synthetic */ OTP.SMS.AuthenticateParameters $parameters;
    int label;
    final /* synthetic */ OTPImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTPImpl$SMSImpl$authenticate$2(OTPImpl oTPImpl, OTP.SMS.AuthenticateParameters authenticateParameters, jf3<? super OTPImpl$SMSImpl$authenticate$2> jf3Var) {
        super(2, jf3Var);
        this.this$0 = oTPImpl;
        this.$parameters = authenticateParameters;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new OTPImpl$SMSImpl$authenticate$2(this.this$0, this.$parameters, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<SMSAuthenticateResponseData>> jf3Var) {
        return ((OTPImpl$SMSImpl$authenticate$2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        OTPImpl$SMSImpl$authenticate$2 oTPImpl$SMSImpl$authenticate$2;
        int i = this.label;
        if (i == 0) {
            mwc.g(obj);
            StytchB2BApi.OTP otp = this.this$0.api;
            String organizationId = this.$parameters.getOrganizationId();
            String memberId = this.$parameters.getMemberId();
            String code = this.$parameters.getCode();
            SetMFAEnrollment setMFAEnrollment = this.$parameters.getSetMFAEnrollment();
            int sessionDurationMinutes = this.$parameters.getSessionDurationMinutes();
            String intermediateSessionToken = this.this$0.sessionStorage.getIntermediateSessionToken();
            this.label = 1;
            oTPImpl$SMSImpl$authenticate$2 = this;
            obj = otp.authenticateSMSOTP(organizationId, memberId, code, setMFAEnrollment, sessionDurationMinutes, intermediateSessionToken, oTPImpl$SMSImpl$authenticate$2);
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
            oTPImpl$SMSImpl$authenticate$2 = this;
        }
        OTPImpl oTPImpl = oTPImpl$SMSImpl$authenticate$2.this$0;
        StytchResultExtKt.launchSessionUpdater((StytchResult) obj, oTPImpl.dispatchers, oTPImpl.sessionStorage);
        return obj;
    }
}
