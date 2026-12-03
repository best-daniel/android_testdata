package defpackage;

import com.kakao.sdk.auth.model.AccessTokenResponse;
import com.kakao.sdk.auth.model.OAuthToken;
import com.kakao.sdk.common.model.ClientError;
import com.kakao.sdk.common.model.ClientErrorCause;
import retrofit2.HttpException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hg0 implements l91 {
    public final /* synthetic */ bb5 a;
    public final /* synthetic */ ig0 b;

    public hg0(bb5 bb5Var, ig0 ig0Var) {
        this.a = bb5Var;
        this.b = ig0Var;
    }

    @Override // defpackage.l91
    public final void f(x61 x61Var, Throwable th) {
        this.a.invoke(null, th);
    }

    @Override // defpackage.l91
    public final void o(x61 x61Var, zu9 zu9Var) {
        boolean z = zu9Var.a.D1;
        bb5 bb5Var = this.a;
        if (!z) {
            xub xubVar = ig0.f;
            bb5Var.invoke(null, sxd.q(new HttpException(zu9Var)));
            return;
        }
        AccessTokenResponse accessTokenResponse = (AccessTokenResponse) zu9Var.b;
        if (accessTokenResponse == null) {
            bb5Var.invoke(null, new ClientError(ClientErrorCause.Unknown, "No body"));
            return;
        }
        OAuthToken.Companion.getClass();
        OAuthToken oAuthTokenA = OAuthToken.Companion.a(accessTokenResponse, null);
        this.b.b.a.c(oAuthTokenA);
        bb5Var.invoke(oAuthTokenA, null);
    }
}
