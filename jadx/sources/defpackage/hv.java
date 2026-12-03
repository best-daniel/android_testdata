package defpackage;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hv extends mv6 implements ma5 {
    public static final hv a = new hv(0);

    @Override // defpackage.ma5
    public final Object invoke() {
        xub xubVar = kv.a;
        String strI = ch0.i("https://", nq6.b().a());
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.a((kq6) kv.a.getValue());
        builder.a((e20) kv.b.getValue());
        builder.a((HttpLoggingInterceptor) kv.c.getValue());
        return kv.a(strI, builder);
    }
}
