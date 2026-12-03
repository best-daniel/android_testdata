package defpackage;

import com.kakao.sdk.common.model.ApiError;
import com.kakao.sdk.common.model.ApiErrorCause;
import com.kakao.sdk.common.model.ApiErrorResponse;
import com.kakao.sdk.network.ExceptionWrapper;
import okhttp3.ResponseBody;
import retrofit2.HttpException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gv implements l91, as2 {
    public final boolean a;

    public /* synthetic */ gv(boolean z) {
        this.a = z;
    }

    public abstract void a(Object obj, Throwable th);

    @Override // defpackage.l91
    public void f(x61 x61Var, Throwable th) {
        if (th instanceof ExceptionWrapper) {
            th = ((ExceptionWrapper) th).a;
        }
        if (this.a) {
            xub xubVar = bka.d;
            mvd.d(th);
        }
        a(null, th);
    }

    @Override // defpackage.l91
    public void o(x61 x61Var, zu9 zu9Var) {
        ApiError apiError;
        Object obj = zu9Var.b;
        if (obj != null) {
            if (this.a) {
                xub xubVar = bka.d;
                mvd.f(obj);
            }
            a(obj, null);
            return;
        }
        HttpException httpException = new HttpException(zu9Var);
        try {
            ResponseBody responseBody = httpException.b.c;
            String strH = responseBody != null ? responseBody.h() : null;
            ao6 ao6Var = mq6.a;
            strH.getClass();
            ao6 ao6Var2 = mq6.a;
            ao6Var2.getClass();
            ApiErrorResponse apiErrorResponse = (ApiErrorResponse) ao6Var2.b(strH, ApiErrorResponse.Companion.serializer());
            ApiErrorCause apiErrorCause = (ApiErrorCause) ao6Var2.b(String.valueOf(apiErrorResponse.b()), zye.g(ApiErrorCause.Companion.serializer()));
            if (apiErrorCause == null) {
                apiErrorCause = ApiErrorCause.Unknown;
            }
            apiError = new ApiError(httpException.a, apiErrorCause, apiErrorResponse);
        } catch (Throwable th) {
            apiError = th;
        }
        f(x61Var, apiError);
    }
}
