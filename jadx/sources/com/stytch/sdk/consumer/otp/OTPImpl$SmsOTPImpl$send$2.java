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
@kq3(c = "com.stytch.sdk.consumer.otp.OTPImpl$SmsOTPImpl$send$2", f = "OTPImpl.kt", l = {111, 122}, m = "invokeSuspend")
public final class OTPImpl$SmsOTPImpl$send$2 extends utb implements bb5 {
    final /* synthetic */ OTP.SmsOTP.Parameters $parameters;
    int label;
    final /* synthetic */ OTPImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTPImpl$SmsOTPImpl$send$2(OTP.SmsOTP.Parameters parameters, OTPImpl oTPImpl, jf3<? super OTPImpl$SmsOTPImpl$send$2> jf3Var) {
        super(2, jf3Var);
        this.$parameters = parameters;
        this.this$0 = oTPImpl;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new OTPImpl$SmsOTPImpl$send$2(this.$parameters, this.this$0, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<OTPSendResponseData>> jf3Var) {
        return ((OTPImpl$SmsOTPImpl$send$2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0061, code lost:
    
        if (r6 == r3) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00aa, code lost:
    
        if (r6 == r3) goto L26;
     */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.consumer.otp.OTPImpl$SmsOTPImpl$send$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
