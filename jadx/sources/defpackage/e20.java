package defpackage;

import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.http.RealInterceptorChain;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e20 implements Interceptor {
    public final String a;

    public e20() {
        String strB = nq6.a().b();
        strB.getClass();
        this.a = strB;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Request.Builder builderA = realInterceptorChain.e.a();
        builderA.c.a("Authorization", "KakaoAK ".concat(this.a));
        return realInterceptorChain.b(new Request(builderA));
    }
}
