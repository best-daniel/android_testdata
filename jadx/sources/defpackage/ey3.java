package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class ey3 extends p37 {
    public static final byte[] e = new byte[0];
    public final long c;
    public long d;

    public ey3(InputStream inputStream, long j, int i) {
        super(inputStream, i);
        if (j <= 0) {
            if (j < 0) {
                oq3.n("negative lengths not allowed");
                throw null;
            }
            a();
        }
        this.c = j;
        this.d = j;
    }

    public final int c() {
        long j = this.d;
        if (j <= 2147483647L) {
            return (int) j;
        }
        throw new IllegalStateException("definite-length too large for int: " + this.d);
    }

    public final void f(byte[] bArr) {
        long j = this.d;
        if (j == 0) {
            return;
        }
        l3f.d(j, this.b);
        long j2 = this.d;
        if (j2 > bArr.length) {
            oq3.n("buffer length insufficient for data");
            return;
        }
        int i = (int) j2;
        int i2 = 0;
        while (i2 < i) {
            int i3 = this.a.read(bArr, i2, i - i2);
            if (i3 < 0) {
                break;
            } else {
                i2 += i3;
            }
        }
        long j3 = j2 - ((long) i2);
        this.d = j3;
        if (j3 == 0) {
            a();
        } else {
            rr3.e(this.c, this.d);
        }
    }

    public final byte[] h() {
        long j = this.d;
        if (j == 0) {
            return e;
        }
        l3f.d(j, this.b);
        int i = (int) this.d;
        if (i < 0) {
            oq3.n("len cannot be negative");
            return null;
        }
        byte[] bArr = new byte[Math.min(i, 4096)];
        int i2 = 0;
        while (i2 < i) {
            if (i2 == bArr.length) {
                byte[] bArr2 = new byte[(int) Math.min(i, ((long) bArr.length) * 8)];
                System.arraycopy(bArr, 0, bArr2, 0, i2);
                bArr = bArr2;
            }
            int i3 = read(bArr, i2, bArr.length - i2);
            if (i3 < 0) {
                throw new EOFException("premature end of stream");
            }
            i2 += i3;
        }
        return bArr;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        long j = this.d;
        if (j == 0) {
            return -1;
        }
        int i3 = this.a.read(bArr, i, (int) Math.min(i2, j));
        if (i3 < 0) {
            rr3.e(this.c, this.d);
            return 0;
        }
        long j2 = this.d - ((long) i3);
        this.d = j2;
        if (j2 == 0) {
            a();
        }
        return i3;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.d == 0) {
            return -1;
        }
        int i = this.a.read();
        if (i < 0) {
            rr3.e(this.c, this.d);
            return 0;
        }
        long j = this.d - 1;
        this.d = j;
        if (j == 0) {
            a();
        }
        return i;
    }
}
