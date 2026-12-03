package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gee extends InputStream implements q4e {
    public final v7e a;

    public gee(v7e v7eVar) {
        crf.l(v7eVar, "buffer");
        this.a = v7eVar;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.a.i();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        this.a.c();
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.a.a();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        v7e v7eVar = this.a;
        if (v7eVar.i() == 0) {
            return -1;
        }
        int iMin = Math.min(v7eVar.i(), i2);
        v7eVar.s(bArr, i, iMin);
        return iMin;
    }

    @Override // java.io.InputStream
    public final void reset() {
        this.a.f();
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        v7e v7eVar = this.a;
        int iMin = (int) Math.min(v7eVar.i(), j);
        v7eVar.p(iMin);
        return iMin;
    }

    @Override // java.io.InputStream
    public final int read() {
        v7e v7eVar = this.a;
        if (v7eVar.i() == 0) {
            return -1;
        }
        return v7eVar.l();
    }
}
