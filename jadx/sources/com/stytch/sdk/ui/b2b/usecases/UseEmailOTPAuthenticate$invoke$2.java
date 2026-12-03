package com.stytch.sdk.ui.b2b.usecases;

import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.network.models.B2BOTPsEmailAuthenticateResponseData;
import com.stytch.sdk.b2b.network.models.InternalOrganizationData;
import com.stytch.sdk.b2b.otp.OTP;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.MFAPrimaryInfoState;
import defpackage.hc7;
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
@kq3(c = "com.stytch.sdk.ui.b2b.usecases.UseEmailOTPAuthenticate$invoke$2", f = "UseEmailOTPAuthenticate.kt", l = {hc7.REQUEST_RESPONSE_FIELD_NUMBER}, m = "invokeSuspend")
public final class UseEmailOTPAuthenticate$invoke$2 extends utb implements Function1 {
    final /* synthetic */ String $code;
    int label;
    final /* synthetic */ UseEmailOTPAuthenticate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UseEmailOTPAuthenticate$invoke$2(UseEmailOTPAuthenticate useEmailOTPAuthenticate, String str, jf3<? super UseEmailOTPAuthenticate$invoke$2> jf3Var) {
        super(1, jf3Var);
        this.this$0 = useEmailOTPAuthenticate;
        this.$code = str;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(jf3<?> jf3Var) {
        return new UseEmailOTPAuthenticate$invoke$2(this.this$0, this.$code, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(jf3<? super StytchResult<B2BOTPsEmailAuthenticateResponseData>> jf3Var) {
        return ((UseEmailOTPAuthenticate$invoke$2) create(jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        String organizationId;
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
        MFAPrimaryInfoState mfaPrimaryInfoState = ((B2BUIState) this.this$0.state.getValue()).getMfaPrimaryInfoState();
        if (mfaPrimaryInfoState == null || (organizationId = mfaPrimaryInfoState.getOrganizationId()) == null) {
            InternalOrganizationData activeOrganization = ((B2BUIState) this.this$0.state.getValue()).getActiveOrganization();
            organizationId = activeOrganization != null ? activeOrganization.getOrganizationId() : "";
        }
        String str = organizationId;
        OTP.Email email = StytchB2BClient.getOtp().getEmail();
        OTP.Email.AuthenticateParameters authenticateParameters = new OTP.Email.AuthenticateParameters(this.$code, str, ((B2BUIState) this.this$0.state.getValue()).getEmailState().getEmailAddress(), null, this.this$0.productConfig.getSessionOptions().getSessionDurationMinutes(), 8, null);
        this.label = 1;
        Object objAuthenticate = email.authenticate(authenticateParameters, (jf3<? super StytchResult<B2BOTPsEmailAuthenticateResponseData>>) this);
        zh3 zh3Var = zh3.a;
        return objAuthenticate == zh3Var ? zh3Var : objAuthenticate;
    }
}
