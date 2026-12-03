package defpackage;

import com.kakao.sdk.auth.AuthApi;
import com.kakao.sdk.common.model.ApplicationInfo;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gg0 {
    public static final xub b = new xub(h1.N1);
    public final ig0 a;

    public gg0() {
        ig0 ig0Var = (ig0) ig0.f.getValue();
        z8c z8cVar = (z8c) z8c.b.getValue();
        ig0Var.getClass();
        z8cVar.getClass();
        this.a = ig0Var;
    }

    public final void a(String str, String str2, bb5 bb5Var) {
        ig0 ig0Var = this.a;
        AuthApi authApi = ig0Var.a;
        ApplicationInfo applicationInfo = ig0Var.c;
        authApi.issueAccessToken(applicationInfo.b(), ig0Var.d.d(), str, applicationInfo.c(), str2, ig0Var.e.a(), "authorization_code").p(new hg0(bb5Var, ig0Var));
    }
}
