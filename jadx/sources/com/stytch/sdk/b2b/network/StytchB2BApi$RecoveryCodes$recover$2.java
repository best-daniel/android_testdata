package com.stytch.sdk.b2b.network;

import com.stytch.sdk.b2b.network.models.B2BRequests;
import com.stytch.sdk.b2b.network.models.B2BResponses;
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
@kq3(c = "com.stytch.sdk.b2b.network.StytchB2BApi$RecoveryCodes$recover$2", f = "StytchB2BApi.kt", l = {1115}, m = "invokeSuspend")
public final class StytchB2BApi$RecoveryCodes$recover$2 extends utb implements Function1 {
    final /* synthetic */ String $intermediateSessionToken;
    final /* synthetic */ String $memberId;
    final /* synthetic */ String $organizationId;
    final /* synthetic */ String $recoveryCode;
    final /* synthetic */ int $sessionDurationMinutes;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchB2BApi$RecoveryCodes$recover$2(String str, String str2, int i, String str3, String str4, jf3<? super StytchB2BApi$RecoveryCodes$recover$2> jf3Var) {
        super(1, jf3Var);
        this.$organizationId = str;
        this.$memberId = str2;
        this.$sessionDurationMinutes = i;
        this.$recoveryCode = str3;
        this.$intermediateSessionToken = str4;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(jf3<?> jf3Var) {
        return new StytchB2BApi$RecoveryCodes$recover$2(this.$organizationId, this.$memberId, this.$sessionDurationMinutes, this.$recoveryCode, this.$intermediateSessionToken, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(jf3<? super B2BResponses.RecoveryCodes.RecoverResponse> jf3Var) {
        return ((StytchB2BApi$RecoveryCodes$recover$2) create(jf3Var)).invokeSuspend(iic.a);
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
        StytchB2BApiService apiService$sdk_release = StytchB2BApi.INSTANCE.getApiService$sdk_release();
        B2BRequests.RecoveryCodes.RecoverRequest recoverRequest = new B2BRequests.RecoveryCodes.RecoverRequest(this.$organizationId, this.$memberId, this.$sessionDurationMinutes, this.$recoveryCode, this.$intermediateSessionToken);
        this.label = 1;
        Object objRecoverRecoveryCodes = apiService$sdk_release.recoverRecoveryCodes(recoverRequest, this);
        zh3 zh3Var = zh3.a;
        return objRecoverRecoveryCodes == zh3Var ? zh3Var : objRecoverRecoveryCodes;
    }
}
