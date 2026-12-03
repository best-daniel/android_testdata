package com.stytch.sdk.b2b.sso;

import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.b2b.network.models.B2BSSOOIDCUpdateConnectionResponseData;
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
@kq3(c = "com.stytch.sdk.b2b.sso.SSOImpl$OIDCImpl$updateConnection$2", f = "SSOImpl.kt", l = {353}, m = "invokeSuspend")
public final class SSOImpl$OIDCImpl$updateConnection$2 extends utb implements bb5 {
    final /* synthetic */ SSO.OIDC.UpdateParameters $parameters;
    int label;
    final /* synthetic */ SSOImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SSOImpl$OIDCImpl$updateConnection$2(SSOImpl sSOImpl, SSO.OIDC.UpdateParameters updateParameters, jf3<? super SSOImpl$OIDCImpl$updateConnection$2> jf3Var) {
        super(2, jf3Var);
        this.this$0 = sSOImpl;
        this.$parameters = updateParameters;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new SSOImpl$OIDCImpl$updateConnection$2(this.this$0, this.$parameters, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSSOOIDCUpdateConnectionResponseData>> jf3Var) {
        return ((SSOImpl$OIDCImpl$updateConnection$2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
        StytchB2BApi.SSO sso = this.this$0.api;
        String connectionId = this.$parameters.getConnectionId();
        String displayName = this.$parameters.getDisplayName();
        String issuer = this.$parameters.getIssuer();
        String clientId = this.$parameters.getClientId();
        String clientSecret = this.$parameters.getClientSecret();
        String authorizationUrl = this.$parameters.getAuthorizationUrl();
        String tokenUrl = this.$parameters.getTokenUrl();
        String userInfoUrl = this.$parameters.getUserInfoUrl();
        String jwksUrl = this.$parameters.getJwksUrl();
        this.label = 1;
        Object objOidcUpdateConnection = sso.oidcUpdateConnection(connectionId, displayName, issuer, clientId, clientSecret, authorizationUrl, tokenUrl, userInfoUrl, jwksUrl, this);
        zh3 zh3Var = zh3.a;
        return objOidcUpdateConnection == zh3Var ? zh3Var : objOidcUpdateConnection;
    }
}
