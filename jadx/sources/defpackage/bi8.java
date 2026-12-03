package defpackage;

import okhttp3.MediaType;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bi8 extends ResponseBody {
    public final MediaType b;
    public final long c;

    public bi8(MediaType mediaType, long j) {
        this.b = mediaType;
        this.c = j;
    }

    @Override // okhttp3.ResponseBody
    public final long c() {
        return this.c;
    }

    @Override // okhttp3.ResponseBody
    public final MediaType f() {
        return this.b;
    }

    @Override // okhttp3.ResponseBody
    public final q21 m0() {
        throw new IllegalStateException("Cannot read raw response body of a converted body.");
    }
}
