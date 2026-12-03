package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bm9 implements p21 {
    public final y7b a;
    public final z11 b;
    public boolean c;

    public bm9(y7b y7bVar) {
        y7bVar.getClass();
        this.a = y7bVar;
        this.b = new z11();
    }

    @Override // defpackage.p21
    public final p21 E(byte[] bArr, int i) {
        bArr.getClass();
        if (this.c) {
            oq3.j("closed");
            return null;
        }
        this.b.write(bArr, 0, i);
        a();
        return this;
    }

    @Override // defpackage.p21
    public final p21 L(String str) {
        str.getClass();
        if (this.c) {
            oq3.j("closed");
            return null;
        }
        this.b.G0(str);
        a();
        return this;
    }

    @Override // defpackage.p21
    public final p21 R(long j) {
        if (this.c) {
            oq3.j("closed");
            return null;
        }
        this.b.B0(j);
        a();
        return this;
    }

    @Override // defpackage.p21
    public final p21 V(int i, int i2, String str) {
        str.getClass();
        if (this.c) {
            oq3.j("closed");
            return null;
        }
        this.b.F0(i, i2, str);
        a();
        return this;
    }

    public final p21 a() {
        if (this.c) {
            oq3.j("closed");
            return null;
        }
        z11 z11Var = this.b;
        long jI = z11Var.i();
        if (jI > 0) {
            this.a.i0(z11Var, jI);
        }
        return this;
    }

    @Override // defpackage.p21
    public final z11 b() {
        return this.b;
    }

    public final p21 c(long j) {
        if (this.c) {
            oq3.j("closed");
            return null;
        }
        this.b.A0(j);
        a();
        return this;
    }

    @Override // defpackage.y7b, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        y7b y7bVar = this.a;
        if (this.c) {
            return;
        }
        z11 z11Var = this.b;
        long j = z11Var.b;
        if (j > 0) {
            y7bVar.i0(z11Var, j);
        }
        th = null;
        try {
            y7bVar.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // defpackage.y7b
    public final e8c d() {
        return this.a.d();
    }

    @Override // defpackage.p21, defpackage.y7b, java.io.Flushable
    public final void flush() {
        if (this.c) {
            oq3.j("closed");
            return;
        }
        z11 z11Var = this.b;
        long j = z11Var.b;
        y7b y7bVar = this.a;
        if (j > 0) {
            y7bVar.i0(z11Var, j);
        }
        y7bVar.flush();
    }

    @Override // defpackage.y7b
    public final void i0(z11 z11Var, long j) {
        z11Var.getClass();
        if (this.c) {
            oq3.j("closed");
        } else {
            this.b.i0(z11Var, j);
            a();
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.c;
    }

    public final String toString() {
        return "buffer(" + this.a + ')';
    }

    @Override // defpackage.p21
    public final p21 u0(e51 e51Var) {
        e51Var.getClass();
        if (this.c) {
            oq3.j("closed");
            return null;
        }
        this.b.x0(e51Var);
        a();
        return this;
    }

    @Override // defpackage.p21
    public final p21 write(byte[] bArr) {
        bArr.getClass();
        if (this.c) {
            oq3.j("closed");
            return null;
        }
        this.b.write(bArr, 0, bArr.length);
        a();
        return this;
    }

    @Override // defpackage.p21
    public final p21 writeByte(int i) {
        if (this.c) {
            oq3.j("closed");
            return null;
        }
        this.b.z0(i);
        a();
        return this;
    }

    @Override // defpackage.p21
    public final p21 writeInt(int i) {
        if (this.c) {
            oq3.j("closed");
            return null;
        }
        this.b.C0(i);
        a();
        return this;
    }

    @Override // defpackage.p21
    public final p21 writeShort(int i) {
        if (this.c) {
            oq3.j("closed");
            return null;
        }
        this.b.D0(i);
        a();
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (!this.c) {
            int iWrite = this.b.write(byteBuffer);
            a();
            return iWrite;
        }
        oq3.j("closed");
        return 0;
    }
}
