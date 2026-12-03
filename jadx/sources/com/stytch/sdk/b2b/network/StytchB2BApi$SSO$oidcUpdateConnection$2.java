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
@kq3(c = "com.stytch.sdk.b2b.network.StytchB2BApi$SSO$oidcUpdateConnection$2", f = "StytchB2BApi.kt", l = {855}, m = "invokeSuspend")
public final class StytchB2BApi$SSO$oidcUpdateConnection$2 extends utb implements Function1 {
    final /* synthetic */ String $authorizationUrl;
    final /* synthetic */ String $clientId;
    final /* synthetic */ String $clientSecret;
    final /* synthetic */ String $connectionId;
    final /* synthetic */ String $displayName;
    final /* synthetic */ String $issuer;
    final /* synthetic */ String $jwksUrl;
    final /* synthetic */ String $tokenUrl;
    final /* synthetic */ String $userInfoUrl;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchB2BApi$SSO$oidcUpdateConnection$2(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, jf3<? super StytchB2BApi$SSO$oidcUpdateConnection$2> jf3Var) {
        super(1, jf3Var);
        this.$connectionId = str;
        this.$displayName = str2;
        this.$issuer = str3;
        this.$clientId = str4;
        this.$clientSecret = str5;
        this.$authorizationUrl = str6;
        this.$tokenUrl = str7;
        this.$userInfoUrl = str8;
        this.$jwksUrl = str9;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(jf3<?> jf3Var) {
        return new StytchB2BApi$SSO$oidcUpdateConnection$2(this.$connectionId, this.$displayName, this.$issuer, this.$clientId, this.$clientSecret, this.$authorizationUrl, this.$tokenUrl, this.$userInfoUrl, this.$jwksUrl, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(jf3<? super B2BResponses.SSO.B2BSSOOIDCUpdateConnectionResponse> jf3Var) {
        return ((StytchB2BApi$SSO$oidcUpdateConnection$2) create(jf3Var)).invokeSuspend(iic.a);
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
        String str = this.$connectionId;
        B2BRequests.SSO.OIDCUpdateRequest oIDCUpdateRequest = new B2BRequests.SSO.OIDCUpdateRequest(str, this.$displayName, this.$issuer, this.$clientId, this.$clientSecret, this.$authorizationUrl, this.$tokenUrl, this.$userInfoUrl, this.$jwksUrl);
        this.label = 1;
        Object objSsoOidcUpdate = apiService$sdk_release.ssoOidcUpdate(str, oIDCUpdateRequest, this);
        zh3 zh3Var = zh3.a;
        return objSsoOidcUpdate == zh3Var ? zh3Var : objSsoOidcUpdate;
    }
}
