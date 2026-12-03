package defpackage;

import com.kakao.sdk.auth.AuthApi;
import com.kakao.sdk.auth.model.AccessTokenResponse;
import com.kakao.sdk.auth.model.OAuthToken;
import com.kakao.sdk.common.model.ApplicationContextInfo;
import com.kakao.sdk.common.model.ApplicationInfo;
import com.kakao.sdk.common.model.ApprovalType;
import com.kakao.sdk.common.model.ContextInfo;
import retrofit2.HttpException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ig0 {
    public static final xub f = new xub(h1.O1);
    public final AuthApi a;
    public final z8c b;
    public final ApplicationInfo c;
    public final ContextInfo d;
    public final ApprovalType e;

    public ig0() {
        xub xubVar = kv.a;
        Object objB = ((vv9) ov.b.getValue()).b(AuthApi.class);
        objB.getClass();
        AuthApi authApi = (AuthApi) objB;
        z8c z8cVar = (z8c) z8c.b.getValue();
        ApplicationContextInfo applicationContextInfoA = nq6.a();
        ApplicationContextInfo applicationContextInfoA2 = nq6.a();
        ApprovalType approvalType = nq6.d;
        if (approvalType == null) {
            rg6.l("approvalType");
            throw null;
        }
        z8cVar.getClass();
        this.a = authApi;
        this.b = z8cVar;
        this.c = applicationContextInfoA;
        this.d = applicationContextInfoA2;
        this.e = approvalType;
    }

    public final OAuthToken a(OAuthToken oAuthToken) throws Throwable {
        oAuthToken.getClass();
        zu9 zu9VarC = this.a.refreshToken(this.c.b(), this.d.d(), oAuthToken.d(), this.e.a(), "refresh_token").c();
        AccessTokenResponse accessTokenResponse = (AccessTokenResponse) zu9VarC.b;
        if (accessTokenResponse == null) {
            throw sxd.q(new HttpException(zu9VarC));
        }
        OAuthToken.Companion.getClass();
        OAuthToken oAuthTokenA = OAuthToken.Companion.a(accessTokenResponse, oAuthToken);
        this.b.a.c(oAuthTokenA);
        return oAuthTokenA;
    }
}
