package com.stytch.sdk.b2b.network;

import com.stytch.sdk.b2b.network.models.B2BRequests;
import com.stytch.sdk.b2b.network.models.B2BResponses;
import com.stytch.sdk.common.network.models.Locale;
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
@kq3(c = "com.stytch.sdk.b2b.network.StytchB2BApi$OAuth$authenticate$2", f = "StytchB2BApi.kt", l = {1136}, m = "invokeSuspend")
public final class StytchB2BApi$OAuth$authenticate$2 extends utb implements Function1 {
    final /* synthetic */ String $intermediateSessionToken;
    final /* synthetic */ Locale $locale;
    final /* synthetic */ String $oauthToken;
    final /* synthetic */ String $pkceCodeVerifier;
    final /* synthetic */ int $sessionDurationMinutes;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchB2BApi$OAuth$authenticate$2(String str, Locale locale, int i, String str2, String str3, jf3<? super StytchB2BApi$OAuth$authenticate$2> jf3Var) {
        super(1, jf3Var);
        this.$oauthToken = str;
        this.$locale = locale;
        this.$sessionDurationMinutes = i;
        this.$pkceCodeVerifier = str2;
        this.$intermediateSessionToken = str3;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(jf3<?> jf3Var) {
        return new StytchB2BApi$OAuth$authenticate$2(this.$oauthToken, this.$locale, this.$sessionDurationMinutes, this.$pkceCodeVerifier, this.$intermediateSessionToken, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(jf3<? super B2BResponses.OAuth.AuthenticateResponse> jf3Var) {
        return ((StytchB2BApi$OAuth$authenticate$2) create(jf3Var)).invokeSuspend(iic.a);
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
        B2BRequests.OAuth.AuthenticateRequest authenticateRequest = new B2BRequests.OAuth.AuthenticateRequest(this.$oauthToken, this.$locale, this.$sessionDurationMinutes, this.$pkceCodeVerifier, this.$intermediateSessionToken);
        this.label = 1;
        Object objOauthAuthenticate = apiService$sdk_release.oauthAuthenticate(authenticateRequest, this);
        zh3 zh3Var = zh3.a;
        return objOauthAuthenticate == zh3Var ? zh3Var : objOauthAuthenticate;
    }
}
