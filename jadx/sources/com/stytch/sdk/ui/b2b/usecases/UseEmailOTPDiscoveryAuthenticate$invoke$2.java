package com.stytch.sdk.ui.b2b.usecases;

import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.network.models.B2BDiscoveryOTPEmailAuthenticateResponseData;
import com.stytch.sdk.b2b.otp.OTP;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.zh3;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.ui.b2b.usecases.UseEmailOTPDiscoveryAuthenticate$invoke$2", f = "UseEmailOTPDiscoveryAuthenticate.kt", l = {16}, m = "invokeSuspend")
public final class UseEmailOTPDiscoveryAuthenticate$invoke$2 extends utb implements Function1 {
    final /* synthetic */ String $code;
    int label;
    final /* synthetic */ UseEmailOTPDiscoveryAuthenticate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UseEmailOTPDiscoveryAuthenticate$invoke$2(String str, UseEmailOTPDiscoveryAuthenticate useEmailOTPDiscoveryAuthenticate, jf3<? super UseEmailOTPDiscoveryAuthenticate$invoke$2> jf3Var) {
        super(1, jf3Var);
        this.$code = str;
        this.this$0 = useEmailOTPDiscoveryAuthenticate;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(jf3<?> jf3Var) {
        return new UseEmailOTPDiscoveryAuthenticate$invoke$2(this.$code, this.this$0, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(jf3<? super StytchResult<B2BDiscoveryOTPEmailAuthenticateResponseData>> jf3Var) {
        return ((UseEmailOTPDiscoveryAuthenticate$invoke$2) create(jf3Var)).invokeSuspend(iic.a);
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
        OTP.Email.Discovery discovery = StytchB2BClient.getOtp().getEmail().getDiscovery();
        OTP.Email.Discovery.AuthenticateParameters authenticateParameters = new OTP.Email.Discovery.AuthenticateParameters(this.$code, ((B2BUIState) this.this$0.state.getValue()).getEmailState().getEmailAddress());
        this.label = 1;
        Object objAuthenticate = discovery.authenticate(authenticateParameters, (jf3<? super StytchResult<B2BDiscoveryOTPEmailAuthenticateResponseData>>) this);
        zh3 zh3Var = zh3.a;
        return objAuthenticate == zh3Var ? zh3Var : objAuthenticate;
    }
}
