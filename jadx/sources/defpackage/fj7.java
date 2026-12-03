package defpackage;

import java.io.IOException;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fj7 extends utb implements bb5 {
    public final /* synthetic */ OkHttpClient a;
    public final /* synthetic */ Request.Builder b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj7(OkHttpClient okHttpClient, Request.Builder builder, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = okHttpClient;
        this.b = builder;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new fj7(this.a, this.b, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((fj7) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws IOException {
        mwc.g(obj);
        Request request = new Request(this.b);
        OkHttpClient okHttpClient = this.a;
        okHttpClient.getClass();
        Response responseC = new RealCall(okHttpClient, request, false).c();
        try {
            lr8 lr8Var = new lr8(new Integer(responseC.d), responseC.g.a());
            responseC.close();
            return lr8Var;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                fcf.e(responseC, th);
                throw th2;
            }
        }
    }
}
