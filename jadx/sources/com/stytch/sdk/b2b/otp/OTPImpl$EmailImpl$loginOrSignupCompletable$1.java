package com.stytch.sdk.b2b.otp;

import com.stytch.sdk.b2b.network.models.B2BOTPsEmailLoginOrSignupResponseData;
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
@kq3(c = "com.stytch.sdk.b2b.otp.OTPImpl$EmailImpl$loginOrSignupCompletable$1", f = "OTPImpl.kt", l = {125}, m = "invokeSuspend")
public final class OTPImpl$EmailImpl$loginOrSignupCompletable$1 extends utb implements bb5 {
    final /* synthetic */ OTP.Email.LoginOrSignupParameters $parameters;
    int label;
    final /* synthetic */ OTPImpl.EmailImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTPImpl$EmailImpl$loginOrSignupCompletable$1(OTPImpl.EmailImpl emailImpl, OTP.Email.LoginOrSignupParameters loginOrSignupParameters, jf3<? super OTPImpl$EmailImpl$loginOrSignupCompletable$1> jf3Var) {
        super(2, jf3Var);
        this.this$0 = emailImpl;
        this.$parameters = loginOrSignupParameters;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new OTPImpl$EmailImpl$loginOrSignupCompletable$1(this.this$0, this.$parameters, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BOTPsEmailLoginOrSignupResponseData>> jf3Var) {
        return ((OTPImpl$EmailImpl$loginOrSignupCompletable$1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
        OTPImpl.EmailImpl emailImpl = this.this$0;
        OTP.Email.LoginOrSignupParameters loginOrSignupParameters = this.$parameters;
        this.label = 1;
        Object objLoginOrSignup = emailImpl.loginOrSignup(loginOrSignupParameters, this);
        zh3 zh3Var = zh3.a;
        return objLoginOrSignup == zh3Var ? zh3Var : objLoginOrSignup;
    }
}
