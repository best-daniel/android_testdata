package com.stytch.sdk.consumer.otp;

import defpackage.jf3;
import defpackage.kf3;
import defpackage.kq3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.consumer.otp.OTPImpl$WhatsAppOTPImpl", f = "OTPImpl.kt", l = {154}, m = "loginOrCreate")
public final class OTPImpl$WhatsAppOTPImpl$loginOrCreate$1 extends kf3 {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ OTPImpl.WhatsAppOTPImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTPImpl$WhatsAppOTPImpl$loginOrCreate$1(OTPImpl.WhatsAppOTPImpl whatsAppOTPImpl, jf3<? super OTPImpl$WhatsAppOTPImpl$loginOrCreate$1> jf3Var) {
        super(jf3Var);
        this.this$0 = whatsAppOTPImpl;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.loginOrCreate((OTP.WhatsAppOTP.Parameters) null, this);
    }
}
