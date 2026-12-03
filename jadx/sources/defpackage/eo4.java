package defpackage;

import java.time.Duration;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class eo4 {
    public final z86 a;
    public final OkHttpClient b;
    public final AtomicBoolean c;
    public final vo2 d;

    public eo4(z86 z86Var, OkHttpClient okHttpClient) {
        okHttpClient.getClass();
        this.a = z86Var;
        this.b = okHttpClient;
        this.c = new AtomicBoolean(false);
        this.d = new vo2(28);
    }

    public final do4 a() {
        String strD = ((t8) this.a.a).d("endpoint_resolver.payload");
        return co4.b(strD != null ? zob.j(strD) : null);
    }

    public final void b(boolean z) {
        if (!z) {
            String strD = ((t8) this.a.a).d("endpoint_resolver.fetched_at");
            Long lX = strD != null ? zob.x(10, strD) : null;
            if (lX != null) {
                do4 do4VarA = a();
                if ((((Number) this.d.invoke()).longValue() - lX.longValue()) / 1000.0d < (do4VarA != null ? do4VarA.e : 300.0d)) {
                    return;
                }
            }
        }
        if (this.c.compareAndSet(false, true)) {
            Request.Builder builder = new Request.Builder();
            builder.c("https://pickle.com/api/backend-endpoints");
            builder.b("GET", null);
            Request request = new Request(builder);
            OkHttpClient.Builder builderC = this.b.c();
            Duration durationOfMillis = Duration.ofMillis(5000L);
            durationOfMillis.getClass();
            builderC.c(durationOfMillis);
            new RealCall(new OkHttpClient(builderC), request, false).l(new yn7(this, 25));
        }
    }
}
