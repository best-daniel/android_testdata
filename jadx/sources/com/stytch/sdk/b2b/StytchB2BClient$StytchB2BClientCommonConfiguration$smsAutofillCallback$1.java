package com.stytch.sdk.b2b;

import com.stytch.sdk.b2b.otp.OTP;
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
@kq3(c = "com.stytch.sdk.b2b.StytchB2BClient$StytchB2BClientCommonConfiguration$smsAutofillCallback$1", f = "StytchB2BClient.kt", l = {736}, m = "invokeSuspend")
public final class StytchB2BClient$StytchB2BClientCommonConfiguration$smsAutofillCallback$1 extends utb implements bb5 {
    final /* synthetic */ String $memberId;
    final /* synthetic */ String $organizationId;
    final /* synthetic */ String $parsedCode;
    final /* synthetic */ Integer $sessionDurationMinutes;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchB2BClient$StytchB2BClientCommonConfiguration$smsAutofillCallback$1(String str, String str2, String str3, Integer num, jf3<? super StytchB2BClient$StytchB2BClientCommonConfiguration$smsAutofillCallback$1> jf3Var) {
        super(2, jf3Var);
        this.$organizationId = str;
        this.$memberId = str2;
        this.$parsedCode = str3;
        this.$sessionDurationMinutes = num;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new StytchB2BClient$StytchB2BClientCommonConfiguration$smsAutofillCallback$1(this.$organizationId, this.$memberId, this.$parsedCode, this.$sessionDurationMinutes, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
        return ((StytchB2BClient$StytchB2BClientCommonConfiguration$smsAutofillCallback$1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.label;
        if (i == 0) {
            mwc.g(obj);
            OTP.SMS sms = StytchB2BClient.getOtp().getSms();
            String str = this.$organizationId;
            String str2 = this.$memberId;
            String str3 = this.$parsedCode;
            Integer num = this.$sessionDurationMinutes;
            OTP.SMS.AuthenticateParameters authenticateParameters = new OTP.SMS.AuthenticateParameters(str, str2, str3, null, num != null ? num.intValue() : StytchB2BClient.INSTANCE.getConfigurationManager$sdk_release().getOptions$sdk_release().getDefaultSessionDuration(), 8, null);
            this.label = 1;
            Object objAuthenticate = sms.authenticate(authenticateParameters, this);
            zh3 zh3Var = zh3.a;
            if (objAuthenticate == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        return iic.a;
    }
}
