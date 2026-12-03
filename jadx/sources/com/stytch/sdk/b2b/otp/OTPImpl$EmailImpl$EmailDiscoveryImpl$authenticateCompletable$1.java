package com.stytch.sdk.b2b.otp;

import com.stytch.sdk.b2b.network.models.B2BDiscoveryOTPEmailAuthenticateResponseData;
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
@kq3(c = "com.stytch.sdk.b2b.otp.OTPImpl$EmailImpl$EmailDiscoveryImpl$authenticateCompletable$1", f = "OTPImpl.kt", l = {215}, m = "invokeSuspend")
public final class OTPImpl$EmailImpl$EmailDiscoveryImpl$authenticateCompletable$1 extends utb implements bb5 {
    final /* synthetic */ OTP.Email.Discovery.AuthenticateParameters $parameters;
    int label;
    final /* synthetic */ OTPImpl.EmailImpl.EmailDiscoveryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTPImpl$EmailImpl$EmailDiscoveryImpl$authenticateCompletable$1(OTPImpl.EmailImpl.EmailDiscoveryImpl emailDiscoveryImpl, OTP.Email.Discovery.AuthenticateParameters authenticateParameters, jf3<? super OTPImpl$EmailImpl$EmailDiscoveryImpl$authenticateCompletable$1> jf3Var) {
        super(2, jf3Var);
        this.this$0 = emailDiscoveryImpl;
        this.$parameters = authenticateParameters;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new OTPImpl$EmailImpl$EmailDiscoveryImpl$authenticateCompletable$1(this.this$0, this.$parameters, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BDiscoveryOTPEmailAuthenticateResponseData>> jf3Var) {
        return ((OTPImpl$EmailImpl$EmailDiscoveryImpl$authenticateCompletable$1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
        OTPImpl.EmailImpl.EmailDiscoveryImpl emailDiscoveryImpl = this.this$0;
        OTP.Email.Discovery.AuthenticateParameters authenticateParameters = this.$parameters;
        this.label = 1;
        Object objAuthenticate = emailDiscoveryImpl.authenticate(authenticateParameters, this);
        zh3 zh3Var = zh3.a;
        return objAuthenticate == zh3Var ? zh3Var : objAuthenticate;
    }
}
