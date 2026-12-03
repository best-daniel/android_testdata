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
@kq3(c = "com.stytch.sdk.consumer.otp.OTPImpl$WhatsAppOTPImpl$send$2", f = "OTPImpl.kt", l = {186, 192}, m = "invokeSuspend")
public final class OTPImpl$WhatsAppOTPImpl$send$2 extends utb implements bb5 {
    final /* synthetic */ OTP.WhatsAppOTP.Parameters $parameters;
    int label;
    final /* synthetic */ OTPImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTPImpl$WhatsAppOTPImpl$send$2(OTPImpl oTPImpl, OTP.WhatsAppOTP.Parameters parameters, jf3<? super OTPImpl$WhatsAppOTPImpl$send$2> jf3Var) {
        super(2, jf3Var);
        this.this$0 = oTPImpl;
        this.$parameters = parameters;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new OTPImpl$WhatsAppOTPImpl$send$2(this.this$0, this.$parameters, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<OTPSendResponseData>> jf3Var) {
        return ((OTPImpl$WhatsAppOTPImpl$send$2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004d, code lost:
    
        if (r6 == r3) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0074, code lost:
    
        if (r6 == r3) goto L19;
     */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            int r0 = r5.label
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L19
            if (r0 == r2) goto L15
            if (r0 != r1) goto Le
            defpackage.mwc.g(r6)
            goto L77
        Le:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r5)
            r5 = 0
            return r5
        L15:
            defpackage.mwc.g(r6)
            goto L50
        L19:
            defpackage.mwc.g(r6)
            com.stytch.sdk.consumer.otp.OTPImpl r6 = r5.this$0
            com.stytch.sdk.consumer.sessions.ConsumerSessionStorage r6 = com.stytch.sdk.consumer.otp.OTPImpl.access$getSessionStorage$p(r6)
            boolean r6 = r6.getPersistedSessionIdentifiersExist()
            com.stytch.sdk.consumer.otp.OTPImpl r0 = r5.this$0
            zh3 r3 = defpackage.zh3.a
            if (r6 == 0) goto L53
            com.stytch.sdk.consumer.network.StytchApi$OTP r6 = com.stytch.sdk.consumer.otp.OTPImpl.access$getApi$p(r0)
            com.stytch.sdk.consumer.otp.OTP$WhatsAppOTP$Parameters r0 = r5.$parameters
            java.lang.String r0 = r0.getPhoneNumber()
            com.stytch.sdk.consumer.otp.OTP$WhatsAppOTP$Parameters r1 = r5.$parameters
            int r1 = r1.getExpirationMinutes()
            java.lang.Integer r4 = new java.lang.Integer
            r4.<init>(r1)
            com.stytch.sdk.consumer.otp.OTP$WhatsAppOTP$Parameters r1 = r5.$parameters
            com.stytch.sdk.common.network.models.Locale r1 = r1.getLocale()
            r5.label = r2
            java.lang.Object r6 = r6.sendOTPWithWhatsAppSecondary(r0, r4, r1, r5)
            if (r6 != r3) goto L50
            goto L76
        L50:
            com.stytch.sdk.common.StytchResult r6 = (com.stytch.sdk.common.StytchResult) r6
            return r6
        L53:
            com.stytch.sdk.consumer.network.StytchApi$OTP r6 = com.stytch.sdk.consumer.otp.OTPImpl.access$getApi$p(r0)
            com.stytch.sdk.consumer.otp.OTP$WhatsAppOTP$Parameters r0 = r5.$parameters
            java.lang.String r0 = r0.getPhoneNumber()
            com.stytch.sdk.consumer.otp.OTP$WhatsAppOTP$Parameters r2 = r5.$parameters
            int r2 = r2.getExpirationMinutes()
            java.lang.Integer r4 = new java.lang.Integer
            r4.<init>(r2)
            com.stytch.sdk.consumer.otp.OTP$WhatsAppOTP$Parameters r2 = r5.$parameters
            com.stytch.sdk.common.network.models.Locale r2 = r2.getLocale()
            r5.label = r1
            java.lang.Object r6 = r6.sendOTPWithWhatsAppPrimary(r0, r4, r2, r5)
            if (r6 != r3) goto L77
        L76:
            return r3
        L77:
            com.stytch.sdk.common.StytchResult r6 = (com.stytch.sdk.common.StytchResult) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.consumer.otp.OTPImpl$WhatsAppOTPImpl$send$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
