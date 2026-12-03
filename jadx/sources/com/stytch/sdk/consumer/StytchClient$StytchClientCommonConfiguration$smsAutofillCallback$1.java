package com.stytch.sdk.consumer;

import com.stytch.sdk.consumer.otp.OTP;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oe9;
import defpackage.oq3;
import defpackage.utb;
import defpackage.xh3;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.consumer.StytchClient$StytchClientCommonConfiguration$smsAutofillCallback$1", f = "StytchClient.kt", l = {635}, m = "invokeSuspend")
public final class StytchClient$StytchClientCommonConfiguration$smsAutofillCallback$1 extends utb implements bb5 {
    final /* synthetic */ String $methodId;
    final /* synthetic */ String $parsedCode;
    final /* synthetic */ Integer $sessionDurationMinutes;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchClient$StytchClientCommonConfiguration$smsAutofillCallback$1(String str, String str2, Integer num, jf3<? super StytchClient$StytchClientCommonConfiguration$smsAutofillCallback$1> jf3Var) {
        super(2, jf3Var);
        this.$parsedCode = str;
        this.$methodId = str2;
        this.$sessionDurationMinutes = num;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new StytchClient$StytchClientCommonConfiguration$smsAutofillCallback$1(this.$parsedCode, this.$methodId, this.$sessionDurationMinutes, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
        return ((StytchClient$StytchClientCommonConfiguration$smsAutofillCallback$1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.label;
        if (i == 0) {
            mwc.g(obj);
            OTP otps = StytchClient.getOtps();
            String str = this.$parsedCode;
            String str2 = this.$methodId;
            Integer num = this.$sessionDurationMinutes;
            OTP.AuthParameters authParameters = new OTP.AuthParameters(str, str2, num != null ? num.intValue() : oe9.g(StytchClient.INSTANCE));
            this.label = 1;
            Object objAuthenticate = otps.authenticate(authParameters, this);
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
