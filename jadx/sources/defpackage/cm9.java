package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cm9 implements q21 {
    public final ygb a;
    public final z11 b;
    public boolean c;

    public cm9(ygb ygbVar) {
        ygbVar.getClass();
        this.a = ygbVar;
        this.b = new z11();
    }

    @Override // defpackage.q21
    public final long F(p21 p21Var) {
        z11 z11Var;
        long j = 0;
        while (true) {
            ygb ygbVar = this.a;
            z11Var = this.b;
            if (ygbVar.H(z11Var, 8192L) == -1) {
                break;
            }
            long jI = z11Var.i();
            if (jI > 0) {
                j += jI;
                p21Var.i0(z11Var, jI);
            }
        }
        long j2 = z11Var.b;
        if (j2 <= 0) {
            return j;
        }
        long j3 = j + j2;
        p21Var.i0(z11Var, j2);
        return j3;
    }

    @Override // defpackage.ygb
    public final long H(z11 z11Var, long j) {
        z11Var.getClass();
        if (j < 0) {
            oq3.m(px3.h(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.c) {
            oq3.j("closed");
            return 0L;
        }
        z11 z11Var2 = this.b;
        if (z11Var2.b == 0) {
            if (j == 0) {
                return 0L;
            }
            if (this.a.H(z11Var2, 8192L) == -1) {
                return -1L;
            }
        }
        return z11Var2.H(z11Var, Math.min(j, z11Var2.b));
    }

    @Override // defpackage.q21
    public final long I(long j, e51 e51Var) {
        e51Var.getClass();
        return grf.b(this, e51Var, e51Var.d(), 0L, j);
    }

    @Override // defpackage.q21
    public final String P(Charset charset) {
        charset.getClass();
        ygb ygbVar = this.a;
        z11 z11Var = this.b;
        z11Var.y0(ygbVar);
        return z11Var.N(z11Var.b, charset);
    }

    @Override // defpackage.q21
    public final boolean W(long j) {
        z11 z11Var;
        if (j < 0) {
            oq3.m(px3.h(j, "byteCount < 0: "));
            return false;
        }
        if (this.c) {
            oq3.j("closed");
            return false;
        }
        do {
            z11Var = this.b;
            if (z11Var.b >= j) {
                return true;
            }
        } while (this.a.H(z11Var, 8192L) != -1);
        return false;
    }

    @Override // defpackage.q21
    public final String Z() {
        return x(Long.MAX_VALUE);
    }

    public final long a(byte b, long j, long j2) {
        if (this.c) {
            oq3.j("closed");
            return 0L;
        }
        if (0 > j2) {
            oq3.m(px3.h(j2, "fromIndex=0 toIndex="));
            return 0L;
        }
        long jMax = 0;
        while (jMax < j2) {
            z11 z11Var = this.b;
            byte b2 = b;
            long j3 = j2;
            long jZ = z11Var.z(b2, jMax, j3);
            if (jZ != -1) {
                return jZ;
            }
            long j4 = z11Var.b;
            if (j4 >= j3 || this.a.H(z11Var, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, j4);
            b = b2;
            j2 = j3;
        }
        return -1L;
    }

    @Override // defpackage.q21
    public final z11 b() {
        return this.b;
    }

    public final int c() throws EOFException {
        q0(4L);
        return irf.g(this.b.readInt());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        if (this.c) {
            return;
        }
        this.c = true;
        this.a.close();
        this.b.h();
    }

    @Override // defpackage.ygb
    public final e8c d() {
        return this.a.d();
    }

    public final long f() throws EOFException {
        q0(8L);
        long j = this.b.readLong();
        return ((j & 255) << 56) | (((-72057594037927936L) & j) >>> 56) | ((71776119061217280L & j) >>> 40) | ((280375465082880L & j) >>> 24) | ((1095216660480L & j) >>> 8) | ((4278190080L & j) << 8) | ((16711680 & j) << 24) | ((65280 & j) << 40);
    }

    public final short h() throws EOFException {
        q0(2L);
        return this.b.K();
    }

    public final String i(long j) throws EOFException {
        q0(j);
        return this.b.N(j, zq1.a);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.c;
    }

    @Override // defpackage.q21
    public final e51 j(long j) throws EOFException {
        q0(j);
        return this.b.j(j);
    }

    @Override // defpackage.q21
    public final int k(um8 um8Var) throws EOFException {
        z11 z11Var;
        um8Var.getClass();
        if (this.c) {
            oq3.j("closed");
            return 0;
        }
        do {
            z11Var = this.b;
            int iD = e.d(z11Var, um8Var, true);
            if (iD != -2) {
                if (iD == -1) {
                    break;
                }
                z11Var.skip(um8Var.a[iD].d());
                return iD;
            }
        } while (this.a.H(z11Var, 8192L) != -1);
        return -1;
    }

    @Override // defpackage.q21
    public final long l0(e51 e51Var) {
        e51Var.getClass();
        return I(Long.MAX_VALUE, e51Var);
    }

    @Override // defpackage.q21
    public final boolean n(long j, e51 e51Var) {
        e51Var.getClass();
        int iD = e51Var.d();
        if (!this.c) {
            return iD >= 0 && j >= 0 && iD <= e51Var.d() && (iD == 0 || grf.b(this, e51Var, iD, j, j + 1) != -1);
        }
        oq3.j("closed");
        return false;
    }

    @Override // defpackage.q21
    public final byte[] o() {
        ygb ygbVar = this.a;
        z11 z11Var = this.b;
        z11Var.y0(ygbVar);
        return z11Var.J(z11Var.b);
    }

    @Override // defpackage.q21
    public final cm9 peek() {
        return new cm9(new tv8(this));
    }

    @Override // defpackage.q21
    public final boolean q() {
        if (this.c) {
            oq3.j("closed");
            return false;
        }
        z11 z11Var = this.b;
        return z11Var.q() && this.a.H(z11Var, 8192L) == -1;
    }

    @Override // defpackage.q21
    public final void q0(long j) throws EOFException {
        if (W(j)) {
            return;
        }
        oq3.l();
    }

    @Override // defpackage.q21
    public final int read(byte[] bArr, int i, int i2) {
        bArr.getClass();
        long j = i2;
        irf.c(bArr.length, 0L, j);
        z11 z11Var = this.b;
        if (z11Var.b == 0) {
            if (i2 == 0) {
                return 0;
            }
            if (this.a.H(z11Var, 8192L) == -1) {
                return -1;
            }
        }
        return z11Var.read(bArr, 0, (int) Math.min(j, z11Var.b));
    }

    @Override // defpackage.q21
    public final byte readByte() throws EOFException {
        q0(1L);
        return this.b.readByte();
    }

    @Override // defpackage.q21
    public final void readFully(byte[] bArr) throws EOFException {
        z11 z11Var = this.b;
        bArr.getClass();
        try {
            q0(bArr.length);
            z11Var.readFully(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                long j = z11Var.b;
                if (j <= 0) {
                    throw e;
                }
                int i2 = z11Var.read(bArr, i, (int) j);
                if (i2 == -1) {
                    lb8.q();
                    return;
                }
                i += i2;
            }
        }
    }

    @Override // defpackage.q21
    public final int readInt() throws EOFException {
        q0(4L);
        return this.b.readInt();
    }

    @Override // defpackage.q21
    public final long readLong() throws EOFException {
        q0(8L);
        return this.b.readLong();
    }

    @Override // defpackage.q21
    public final short readShort() throws EOFException {
        q0(2L);
        return this.b.readShort();
    }

    @Override // defpackage.q21
    public final long s0() throws EOFException {
        z11 z11Var;
        q0(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            boolean zW = W(i2);
            z11Var = this.b;
            if (!zW) {
                break;
            }
            byte bU = z11Var.u(i);
            if ((bU < 48 || bU > 57) && ((bU < 97 || bU > 102) && (bU < 65 || bU > 70))) {
                if (i != 0) {
                    break;
                }
                g5f.b(16);
                String string = Integer.toString(bU, 16);
                string.getClass();
                throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
            }
            i = i2;
        }
        return z11Var.s0();
    }

    @Override // defpackage.q21
    public final void skip(long j) throws EOFException {
        if (this.c) {
            oq3.j("closed");
            return;
        }
        while (j > 0) {
            z11 z11Var = this.b;
            if (z11Var.b == 0 && this.a.H(z11Var, 8192L) == -1) {
                oq3.l();
                return;
            } else {
                long jMin = Math.min(j, z11Var.b);
                z11Var.skip(jMin);
                j -= jMin;
            }
        }
    }

    public final String toString() {
        return "buffer(" + this.a + ')';
    }

    @Override // defpackage.q21
    public final InputStream v0() {
        return new y11(this, 1);
    }

    @Override // defpackage.q21
    public final long w(e51 e51Var) {
        e51Var.getClass();
        long jMax = 0;
        if (this.c) {
            oq3.j("closed");
            return 0L;
        }
        while (true) {
            z11 z11Var = this.b;
            long jB = z11Var.B(jMax, e51Var);
            if (jB != -1) {
                return jB;
            }
            long j = z11Var.b;
            if (this.a.H(z11Var, 8192L) == -1) {
                return -1L;
            }
            jMax = Math.max(jMax, j);
        }
    }

    @Override // defpackage.q21
    public final void w0(z11 z11Var, long j) throws EOFException {
        z11 z11Var2 = this.b;
        try {
            q0(j);
            z11Var2.w0(z11Var, j);
        } catch (EOFException e) {
            z11Var.y0(z11Var2);
            throw e;
        }
    }

    @Override // defpackage.q21
    public final String x(long j) throws EOFException {
        if (j < 0) {
            oq3.m(px3.h(j, "limit < 0: "));
            return null;
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jA = a((byte) 10, 0L, j2);
        z11 z11Var = this.b;
        if (jA != -1) {
            return e.c(z11Var, jA);
        }
        if (j2 < Long.MAX_VALUE && W(j2) && z11Var.u(j2 - 1) == 13 && W(j2 + 1) && z11Var.u(j2) == 10) {
            return e.c(z11Var, j2);
        }
        z11 z11Var2 = new z11();
        z11Var.t(z11Var2, 0L, Math.min(32L, z11Var.b));
        throw new EOFException("\\n not found: limit=" + Math.min(z11Var.b, j) + " content=" + z11Var2.j(z11Var2.b).e() + (char) 8230);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        z11 z11Var = this.b;
        if (z11Var.b == 0 && this.a.H(z11Var, 8192L) == -1) {
            return -1;
        }
        return z11Var.read(byteBuffer);
    }
}
