package com.stytch.sdk.consumer.otp;

import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.network.models.OTPSendResponseData;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.utb;
import defpackage.xh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.consumer.otp.OTPImpl$EmailOTPImpl$send$2", f = "OTPImpl.kt", l = {255, 262}, m = "invokeSuspend")
public final class OTPImpl$EmailOTPImpl$send$2 extends utb implements bb5 {
    final /* synthetic */ OTP.EmailOTP.Parameters $parameters;
    int label;
    final /* synthetic */ OTPImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTPImpl$EmailOTPImpl$send$2(OTPImpl oTPImpl, OTP.EmailOTP.Parameters parameters, jf3<? super OTPImpl$EmailOTPImpl$send$2> jf3Var) {
        super(2, jf3Var);
        this.this$0 = oTPImpl;
        this.$parameters = parameters;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new OTPImpl$EmailOTPImpl$send$2(this.this$0, this.$parameters, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<OTPSendResponseData>> jf3Var) {
        return ((OTPImpl$EmailOTPImpl$send$2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0055, code lost:
    
        if (r11 == r3) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:
    
        if (r11 == r3) goto L19;
     */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            int r0 = r10.label
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L1a
            if (r0 == r2) goto L16
            if (r0 != r1) goto Lf
            defpackage.mwc.g(r11)
            goto L86
        Lf:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r10)
            r10 = 0
            return r10
        L16:
            defpackage.mwc.g(r11)
            goto L58
        L1a:
            defpackage.mwc.g(r11)
            com.stytch.sdk.consumer.otp.OTPImpl r11 = r10.this$0
            com.stytch.sdk.consumer.sessions.ConsumerSessionStorage r11 = com.stytch.sdk.consumer.otp.OTPImpl.access$getSessionStorage$p(r11)
            boolean r11 = r11.getPersistedSessionIdentifiersExist()
            com.stytch.sdk.consumer.otp.OTPImpl r0 = r10.this$0
            zh3 r3 = defpackage.zh3.a
            if (r11 == 0) goto L5b
            com.stytch.sdk.consumer.network.StytchApi$OTP r4 = com.stytch.sdk.consumer.otp.OTPImpl.access$getApi$p(r0)
            com.stytch.sdk.consumer.otp.OTP$EmailOTP$Parameters r11 = r10.$parameters
            java.lang.String r5 = r11.getEmail()
            com.stytch.sdk.consumer.otp.OTP$EmailOTP$Parameters r11 = r10.$parameters
            int r11 = r11.getExpirationMinutes()
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r11)
            com.stytch.sdk.consumer.otp.OTP$EmailOTP$Parameters r11 = r10.$parameters
            java.lang.String r7 = r11.getLoginTemplateId()
            com.stytch.sdk.consumer.otp.OTP$EmailOTP$Parameters r11 = r10.$parameters
            java.lang.String r8 = r11.getSignupTemplateId()
            r10.label = r2
            r9 = r10
            java.lang.Object r11 = r4.sendOTPWithEmailSecondary(r5, r6, r7, r8, r9)
            if (r11 != r3) goto L58
            goto L85
        L58:
            com.stytch.sdk.common.StytchResult r11 = (com.stytch.sdk.common.StytchResult) r11
            return r11
        L5b:
            r9 = r10
            com.stytch.sdk.consumer.network.StytchApi$OTP r4 = com.stytch.sdk.consumer.otp.OTPImpl.access$getApi$p(r0)
            com.stytch.sdk.consumer.otp.OTP$EmailOTP$Parameters r10 = r9.$parameters
            java.lang.String r5 = r10.getEmail()
            com.stytch.sdk.consumer.otp.OTP$EmailOTP$Parameters r10 = r9.$parameters
            int r10 = r10.getExpirationMinutes()
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r10)
            com.stytch.sdk.consumer.otp.OTP$EmailOTP$Parameters r10 = r9.$parameters
            java.lang.String r7 = r10.getLoginTemplateId()
            com.stytch.sdk.consumer.otp.OTP$EmailOTP$Parameters r10 = r9.$parameters
            java.lang.String r8 = r10.getSignupTemplateId()
            r9.label = r1
            java.lang.Object r11 = r4.sendOTPWithEmailPrimary(r5, r6, r7, r8, r9)
            if (r11 != r3) goto L86
        L85:
            return r3
        L86:
            com.stytch.sdk.common.StytchResult r11 = (com.stytch.sdk.common.StytchResult) r11
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.consumer.otp.OTPImpl$EmailOTPImpl$send$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
