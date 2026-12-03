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
@kq3(c = "com.stytch.sdk.consumer.network.StytchApi$WebAuthn$registerStart$2", f = "StytchApi.kt", l = {705}, m = "invokeSuspend")
public final class StytchApi$WebAuthn$registerStart$2 extends utb implements Function1 {
    final /* synthetic */ String $authenticatorType;
    final /* synthetic */ String $domain;
    final /* synthetic */ boolean $isPasskey;
    final /* synthetic */ String $userAgent;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchApi$WebAuthn$registerStart$2(String str, String str2, String str3, boolean z, jf3<? super StytchApi$WebAuthn$registerStart$2> jf3Var) {
        super(1, jf3Var);
        this.$domain = str;
        this.$userAgent = str2;
        this.$authenticatorType = str3;
        this.$isPasskey = z;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(jf3<?> jf3Var) {
        return new StytchApi$WebAuthn$registerStart$2(this.$domain, this.$userAgent, this.$authenticatorType, this.$isPasskey, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(jf3<? super ConsumerResponses.WebAuthn.RegisterStartResponse> jf3Var) {
        return ((StytchApi$WebAuthn$registerStart$2) create(jf3Var)).invokeSuspend(iic.a);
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
        ConsumerRequests.WebAuthn.RegisterStartRequest registerStartRequest = new ConsumerRequests.WebAuthn.RegisterStartRequest(this.$domain, this.$userAgent, this.$authenticatorType, Boolean.valueOf(this.$isPasskey));
        this.label = 1;
        Object objWebAuthnRegisterStart = apiService$sdk_release.webAuthnRegisterStart(registerStartRequest, this);
        zh3 zh3Var = zh3.a;
        return objWebAuthnRegisterStart == zh3Var ? zh3Var : objWebAuthnRegisterStart;
    }
}
