package com.stytch.sdk.b2b.otp;

import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.network.models.BasicData;
import com.stytch.sdk.common.network.models.Locale;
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
@kq3(c = "com.stytch.sdk.b2b.otp.OTPImpl$SMSImpl$send$2", f = "OTPImpl.kt", l = {38}, m = "invokeSuspend")
public final class OTPImpl$SMSImpl$send$2 extends utb implements bb5 {
    final /* synthetic */ OTP.SMS.SendParameters $parameters;
    int label;
    final /* synthetic */ OTPImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTPImpl$SMSImpl$send$2(OTPImpl oTPImpl, OTP.SMS.SendParameters sendParameters, jf3<? super OTPImpl$SMSImpl$send$2> jf3Var) {
        super(2, jf3Var);
        this.this$0 = oTPImpl;
        this.$parameters = sendParameters;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new OTPImpl$SMSImpl$send$2(this.this$0, this.$parameters, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<BasicData>> jf3Var) {
        return ((OTPImpl$SMSImpl$send$2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
        StytchB2BApi.OTP otp = this.this$0.api;
        String organizationId = this.$parameters.getOrganizationId();
        String memberId = this.$parameters.getMemberId();
        String mfaPhoneNumber = this.$parameters.getMfaPhoneNumber();
        Locale locale = this.$parameters.getLocale();
        String intermediateSessionToken = this.this$0.sessionStorage.getIntermediateSessionToken();
        boolean enableAutofill = this.$parameters.getEnableAutofill();
        this.label = 1;
        Object objSendSMSOTP = otp.sendSMSOTP(organizationId, memberId, mfaPhoneNumber, locale, intermediateSessionToken, enableAutofill, this);
        zh3 zh3Var = zh3.a;
        return objSendSMSOTP == zh3Var ? zh3Var : objSendSMSOTP;
    }
}
