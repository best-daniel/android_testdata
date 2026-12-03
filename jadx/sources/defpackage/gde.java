package defpackage;

import com.google.android.libraries.places.internal.zzccy;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gde extends FilterInputStream {
    public final int a;
    public final ige b;
    public long c;
    public long d;
    public long e;

    public gde(InputStream inputStream, int i, ige igeVar) {
        super(inputStream);
        this.e = -1L;
        this.a = i;
        this.b = igeVar;
    }

    public final void a() {
        if (this.d <= this.c) {
            return;
        }
        int i = 0;
        while (true) {
            h7e[] h7eVarArr = this.b.a;
            if (i >= h7eVarArr.length) {
                this.c = this.d;
                return;
            } else {
                h7e h7eVar = h7eVarArr[i];
                i++;
            }
        }
    }

    public final void c() {
        long j = this.d;
        int i = this.a;
        if (j <= i) {
            return;
        }
        f7e f7eVar = f7e.j;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 47);
        sb.append("Decompressed gRPC message exceeds maximum size ");
        sb.append(i);
        throw new zzccy(f7eVar.e(sb.toString()));
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i) {
        ((FilterInputStream) this).in.mark(i);
        this.e = this.d;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i = ((FilterInputStream) this).in.read();
        if (i != -1) {
            this.d++;
        }
        c();
        a();
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (!((FilterInputStream) this).in.markSupported()) {
            throw new IOException("Mark not supported");
        }
        if (this.e == -1) {
            throw new IOException("Mark not set");
        }
        ((FilterInputStream) this).in.reset();
        this.d = this.e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long jSkip = ((FilterInputStream) this).in.skip(j);
        this.d += jSkip;
        c();
        a();
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = ((FilterInputStream) this).in.read(bArr, i, i2);
        if (i3 != -1) {
            this.d += (long) i3;
        }
        c();
        a();
        return i3;
    }
}
