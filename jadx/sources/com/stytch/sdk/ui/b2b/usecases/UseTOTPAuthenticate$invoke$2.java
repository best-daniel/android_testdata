package com.stytch.sdk.ui.b2b.usecases;

import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.network.models.TOTPAuthenticateResponseData;
import com.stytch.sdk.b2b.totp.TOTP;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.MFAPrimaryInfoState;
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
@kq3(c = "com.stytch.sdk.ui.b2b.usecases.UseTOTPAuthenticate$invoke$2", f = "UseTOTPAuthenticate.kt", l = {18}, m = "invokeSuspend")
public final class UseTOTPAuthenticate$invoke$2 extends utb implements Function1 {
    final /* synthetic */ String $code;
    int label;
    final /* synthetic */ UseTOTPAuthenticate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UseTOTPAuthenticate$invoke$2(UseTOTPAuthenticate useTOTPAuthenticate, String str, jf3<? super UseTOTPAuthenticate$invoke$2> jf3Var) {
        super(1, jf3Var);
        this.this$0 = useTOTPAuthenticate;
        this.$code = str;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(jf3<?> jf3Var) {
        return new UseTOTPAuthenticate$invoke$2(this.this$0, this.$code, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(jf3<? super StytchResult<TOTPAuthenticateResponseData>> jf3Var) {
        return ((UseTOTPAuthenticate$invoke$2) create(jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        String organizationId;
        String memberId;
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
        TOTP totp = StytchB2BClient.getTotp();
        MFAPrimaryInfoState mfaPrimaryInfoState = ((B2BUIState) this.this$0.state.getValue()).getMfaPrimaryInfoState();
        if (mfaPrimaryInfoState == null || (organizationId = mfaPrimaryInfoState.getOrganizationId()) == null) {
            organizationId = "";
        }
        MFAPrimaryInfoState mfaPrimaryInfoState2 = ((B2BUIState) this.this$0.state.getValue()).getMfaPrimaryInfoState();
        if (mfaPrimaryInfoState2 == null || (memberId = mfaPrimaryInfoState2.getMemberId()) == null) {
            memberId = "";
        }
        TOTP.AuthenticateParameters authenticateParameters = new TOTP.AuthenticateParameters(organizationId, memberId, this.$code, null, null, this.this$0.productConfig.getSessionOptions().getSessionDurationMinutes(), 24, null);
        this.label = 1;
        Object objAuthenticate = totp.authenticate(authenticateParameters, (jf3<? super StytchResult<TOTPAuthenticateResponseData>>) this);
        zh3 zh3Var = zh3.a;
        return objAuthenticate == zh3Var ? zh3Var : objAuthenticate;
    }
}
