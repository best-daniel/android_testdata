package com.stytch.sdk.consumer.network;

import com.stytch.sdk.consumer.network.models.ConsumerRequests;
import com.stytch.sdk.consumer.network.models.ConsumerResponses;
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
@kq3(c = "com.stytch.sdk.consumer.network.StytchApi$Sessions$attest$2", f = "StytchApi.kt", l = {528}, m = "invokeSuspend")
public final class StytchApi$Sessions$attest$2 extends utb implements Function1 {
    final /* synthetic */ String $profileId;
    final /* synthetic */ Integer $sessionDurationMinutes;
    final /* synthetic */ String $sessionJwt;
    final /* synthetic */ String $sessionToken;
    final /* synthetic */ String $token;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchApi$Sessions$attest$2(String str, String str2, Integer num, String str3, String str4, jf3<? super StytchApi$Sessions$attest$2> jf3Var) {
        super(1, jf3Var);
        this.$profileId = str;
        this.$token = str2;
        this.$sessionDurationMinutes = num;
        this.$sessionJwt = str3;
        this.$sessionToken = str4;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(jf3<?> jf3Var) {
        return new StytchApi$Sessions$attest$2(this.$profileId, this.$token, this.$sessionDurationMinutes, this.$sessionJwt, this.$sessionToken, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(jf3<? super ConsumerResponses.Session.SessionAttestResponse> jf3Var) {
        return ((StytchApi$Sessions$attest$2) create(jf3Var)).invokeSuspend(iic.a);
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
        StytchApiService apiService$sdk_release = StytchApi.INSTANCE.getApiService$sdk_release();
        ConsumerRequests.Session.SessionAttestRequest sessionAttestRequest = new ConsumerRequests.Session.SessionAttestRequest(this.$profileId, this.$token, this.$sessionDurationMinutes, this.$sessionJwt, this.$sessionToken);
        this.label = 1;
        Object objSessionAttest = apiService$sdk_release.sessionAttest(sessionAttestRequest, this);
        zh3 zh3Var = zh3.a;
        return objSessionAttest == zh3Var ? zh3Var : objSessionAttest;
    }
}
