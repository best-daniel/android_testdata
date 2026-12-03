package defpackage;

import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ai8 extends ResponseBody {
    public final ResponseBody b;
    public final cm9 c;
    public IOException d;

    public ai8(ResponseBody responseBody) {
        this.b = responseBody;
        this.c = new cm9(new bu0(this, responseBody.m0()));
    }

    @Override // okhttp3.ResponseBody
    public final long c() {
        return this.b.c();
    }

    @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }

    @Override // okhttp3.ResponseBody
    public final MediaType f() {
        return this.b.f();
    }

    @Override // okhttp3.ResponseBody
    public final q21 m0() {
        return this.c;
    }
}
