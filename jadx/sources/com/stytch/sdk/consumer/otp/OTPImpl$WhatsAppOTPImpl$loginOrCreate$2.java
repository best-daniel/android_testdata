package com.stytch.sdk.consumer.otp;

import com.stytch.sdk.consumer.network.StytchApi;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oo9;
import defpackage.oq3;
import defpackage.utb;
import defpackage.xh3;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.consumer.otp.OTPImpl$WhatsAppOTPImpl$loginOrCreate$2", f = "OTPImpl.kt", l = {156}, m = "invokeSuspend")
public final class OTPImpl$WhatsAppOTPImpl$loginOrCreate$2 extends utb implements bb5 {
    final /* synthetic */ OTP.WhatsAppOTP.Parameters $parameters;
    final /* synthetic */ oo9 $result;
    Object L$0;
    int label;
    final /* synthetic */ OTPImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTPImpl$WhatsAppOTPImpl$loginOrCreate$2(oo9 oo9Var, OTPImpl oTPImpl, OTP.WhatsAppOTP.Parameters parameters, jf3<? super OTPImpl$WhatsAppOTPImpl$loginOrCreate$2> jf3Var) {
        super(2, jf3Var);
        this.$result = oo9Var;
        this.this$0 = oTPImpl;
        this.$parameters = parameters;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new OTPImpl$WhatsAppOTPImpl$loginOrCreate$2(this.$result, this.this$0, this.$parameters, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
        return ((OTPImpl$WhatsAppOTPImpl$loginOrCreate$2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        oo9 oo9Var;
        int i = this.label;
        if (i == 0) {
            mwc.g(obj);
            oo9 oo9Var2 = this.$result;
            StytchApi.OTP otp = this.this$0.api;
            String phoneNumber = this.$parameters.getPhoneNumber();
            int expirationMinutes = this.$parameters.getExpirationMinutes();
            this.L$0 = oo9Var2;
            this.label = 1;
            Object objLoginOrCreateUserByOTPWithWhatsApp = otp.loginOrCreateUserByOTPWithWhatsApp(phoneNumber, expirationMinutes, this);
            zh3 zh3Var = zh3.a;
            if (objLoginOrCreateUserByOTPWithWhatsApp == zh3Var) {
                return zh3Var;
            }
            obj = objLoginOrCreateUserByOTPWithWhatsApp;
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
