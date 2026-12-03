package com.stytch.sdk.common.network;

import com.stytch.sdk.common.dfp.CaptchaProvider;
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
@kq3(c = "com.stytch.sdk.common.network.StytchDFPInterceptor$handleDisabledDFPStatus$newRequest$1", f = "StytchDFPInterceptor.kt", l = {45}, m = "invokeSuspend")
public final class StytchDFPInterceptor$handleDisabledDFPStatus$newRequest$1 extends utb implements bb5 {
    int label;
    final /* synthetic */ StytchDFPInterceptor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchDFPInterceptor$handleDisabledDFPStatus$newRequest$1(StytchDFPInterceptor stytchDFPInterceptor, jf3<? super StytchDFPInterceptor$handleDisabledDFPStatus$newRequest$1> jf3Var) {
        super(2, jf3Var);
        this.this$0 = stytchDFPInterceptor;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new StytchDFPInterceptor$handleDisabledDFPStatus$newRequest$1(this.this$0, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super String> jf3Var) {
        return ((StytchDFPInterceptor$handleDisabledDFPStatus$newRequest$1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
        CaptchaProvider captchaProvider = this.this$0.getDfpConfiguration$sdk_release().getCaptchaProvider();
        this.label = 1;
        Object objExecuteRecaptcha = captchaProvider.executeRecaptcha(this);
        zh3 zh3Var = zh3.a;
        return objExecuteRecaptcha == zh3Var ? zh3Var : objExecuteRecaptcha;
    }
}
