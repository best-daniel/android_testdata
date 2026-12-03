package com.stytch.sdk.b2b.oauth;

import com.stytch.sdk.b2b.B2BAuthMethod;
import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.b2b.network.models.DiscoveryAuthenticateResponseData;
import com.stytch.sdk.common.PKCECodePair;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.errors.StytchMissingPKCEError;
import com.stytch.sdk.common.events.Events;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.x21;
import defpackage.xh3;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.b2b.oauth.OAuthImpl$DiscoveryImpl$authenticate$2", f = "OAuthImpl.kt", l = {287}, m = "invokeSuspend")
public final class OAuthImpl$DiscoveryImpl$authenticate$2 extends utb implements bb5 {
    final /* synthetic */ OAuth.Discovery.DiscoveryAuthenticateParameters $parameters;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OAuthImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OAuthImpl$DiscoveryImpl$authenticate$2(OAuthImpl oAuthImpl, OAuth.Discovery.DiscoveryAuthenticateParameters discoveryAuthenticateParameters, jf3<? super OAuthImpl$DiscoveryImpl$authenticate$2> jf3Var) {
        super(2, jf3Var);
        this.this$0 = oAuthImpl;
        this.$parameters = discoveryAuthenticateParameters;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        OAuthImpl$DiscoveryImpl$authenticate$2 oAuthImpl$DiscoveryImpl$authenticate$2 = new OAuthImpl$DiscoveryImpl$authenticate$2(this.this$0, this.$parameters, jf3Var);
        oAuthImpl$DiscoveryImpl$authenticate$2.L$0 = obj;
        return oAuthImpl$DiscoveryImpl$authenticate$2;
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<DiscoveryAuthenticateResponseData>> jf3Var) {
        return ((OAuthImpl$DiscoveryImpl$authenticate$2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        String codeVerifier;
        int i = this.label;
        if (i == 0) {
            mwc.g(obj);
            PKCECodePair pKCECodePair = this.this$0.pkcePairManager.getPKCECodePair();
            if (pKCECodePair == null || (codeVerifier = pKCECodePair.getCodeVerifier()) == null) {
                StytchB2BClient.INSTANCE.getEvents$sdk_release().logEvent("b2b_discovery_oauth_failure", null, new StytchMissingPKCEError(null));
                return new StytchResult.Error(new StytchMissingPKCEError(null));
            }
            StytchB2BApi.OAuth oAuth = this.this$0.api;
            String discoveryOauthToken = this.$parameters.getDiscoveryOauthToken();
            this.label = 1;
            obj = oAuth.discoveryAuthenticate(discoveryOauthToken, codeVerifier, this);
            zh3 zh3Var = zh3.a;
            if (obj == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        OAuthImpl oAuthImpl = this.this$0;
        StytchResult stytchResult = (StytchResult) obj;
        oAuthImpl.pkcePairManager.clearPKCECodePair();
        oAuthImpl.sessionStorage.setLastAuthMethodUsed$sdk_release(B2BAuthMethod.OAUTH);
        if (stytchResult instanceof StytchResult.Success) {
            Events.DefaultImpls.logEvent$default(StytchB2BClient.INSTANCE.getEvents$sdk_release(), "b2b_discovery_oauth_success", null, null, 6, null);
            oAuthImpl.sessionStorage.setIntermediateSessionToken$sdk_release(((DiscoveryAuthenticateResponseData) ((StytchResult.Success) stytchResult).getValue()).getIntermediateSessionToken());
            return obj;
        }
        if (stytchResult instanceof StytchResult.Error) {
            StytchB2BClient.INSTANCE.getEvents$sdk_release().logEvent("b2b_discovery_oauth_failure", null, ((StytchResult.Error) stytchResult).getException());
            return obj;
        }
        x21.d();
        return null;
    }
}
