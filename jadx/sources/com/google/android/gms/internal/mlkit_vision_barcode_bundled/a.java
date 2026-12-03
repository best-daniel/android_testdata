package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.bqe;
import defpackage.cye;
import defpackage.eme;
import defpackage.ih1;
import defpackage.omc;
import defpackage.r0d;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final Logger e = Logger.getLogger(a.class.getName());
    public static final boolean f = cye.e;
    public r0d a;
    public final byte[] b;
    public final int c;
    public int d;

    public a(byte[] bArr, int i) {
        int length = bArr.length;
        if (((length - i) | i) < 0) {
            omc.k("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(length), 0, Integer.valueOf(i)});
            throw null;
        }
        this.b = bArr;
        this.d = 0;
        this.c = i;
    }

    public static int a(int i) {
        return ih1.b(i, 9, 352) >>> 6;
    }

    public static int b(long j) {
        return ih1.c(9, j, 640) >>> 6;
    }

    public static int r(String str) {
        int length;
        try {
            length = b.c(str);
        } catch (zzhd unused) {
            length = str.getBytes(bqe.a).length;
        }
        return a(length) + length;
    }

    public final void c(byte b) throws zzdl {
        try {
            byte[] bArr = this.b;
            int i = this.d;
            this.d = i + 1;
            bArr[i] = b;
        } catch (IndexOutOfBoundsException e2) {
            throw new zzdl(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), 1), e2);
        }
    }

    public final void d(byte[] bArr, int i, int i2) {
        try {
            System.arraycopy(bArr, i, this.b, this.d, i2);
            this.d += i2;
        } catch (IndexOutOfBoundsException e2) {
            throw new zzdl(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), Integer.valueOf(i2)), e2);
        }
    }

    public final void e(int i, eme emeVar) throws zzdl {
        o((i << 3) | 2);
        o(emeVar.h());
        emeVar.r(this);
    }

    public final void f(int i, int i2) throws zzdl {
        o((i << 3) | 5);
        g(i2);
    }

    public final void g(int i) throws zzdl {
        try {
            byte[] bArr = this.b;
            int i2 = this.d;
            int i3 = i2 + 1;
            this.d = i3;
            bArr[i2] = (byte) (i & 255);
            int i4 = i2 + 2;
            this.d = i4;
            bArr[i3] = (byte) ((i >> 8) & 255);
            int i5 = i2 + 3;
            this.d = i5;
            bArr[i4] = (byte) ((i >> 16) & 255);
            this.d = i2 + 4;
            bArr[i5] = (byte) ((i >> 24) & 255);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzdl(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), 1), e2);
        }
    }

    public final void h(int i, long j) throws zzdl {
        o((i << 3) | 1);
        i(j);
    }

    public final void i(long j) throws zzdl {
        try {
            byte[] bArr = this.b;
            int i = this.d;
            int i2 = i + 1;
            this.d = i2;
            bArr[i] = (byte) (((int) j) & 255);
            int i3 = i + 2;
            this.d = i3;
            bArr[i2] = (byte) (((int) (j >> 8)) & 255);
            int i4 = i + 3;
            this.d = i4;
            bArr[i3] = (byte) (((int) (j >> 16)) & 255);
            int i5 = i + 4;
            this.d = i5;
            bArr[i4] = (byte) (((int) (j >> 24)) & 255);
            int i6 = i + 5;
            this.d = i6;
            bArr[i5] = (byte) (((int) (j >> 32)) & 255);
            int i7 = i + 6;
            this.d = i7;
            bArr[i6] = (byte) (((int) (j >> 40)) & 255);
            int i8 = i + 7;
            this.d = i8;
            bArr[i7] = (byte) (((int) (j >> 48)) & 255);
            this.d = i + 8;
            bArr[i8] = (byte) (((int) (j >> 56)) & 255);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzdl(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), 1), e2);
        }
    }

    public final void j(int i, int i2) throws zzdl {
        o(i << 3);
        k(i2);
    }

    public final void k(int i) throws zzdl {
        if (i >= 0) {
            o(i);
        } else {
            q(i);
        }
    }

    public final void l(int i, String str) throws zzdl {
        o((i << 3) | 2);
        int i2 = this.d;
        try {
            int iA = a(str.length() * 3);
            int iA2 = a(str.length());
            int i3 = this.c;
            byte[] bArr = this.b;
            if (iA2 != iA) {
                o(b.c(str));
                int i4 = this.d;
                this.d = b.b(str, bArr, i4, i3 - i4);
            } else {
                int i5 = i2 + iA2;
                this.d = i5;
                int iB = b.b(str, bArr, i5, i3 - i5);
                this.d = i2;
                o((iB - i2) - iA2);
                this.d = iB;
            }
        } catch (zzhd e2) {
            this.d = i2;
            e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
            byte[] bytes = str.getBytes(bqe.a);
            try {
                int length = bytes.length;
                o(length);
                d(bytes, 0, length);
            } catch (IndexOutOfBoundsException e3) {
                throw new zzdl(e3);
            }
        } catch (IndexOutOfBoundsException e4) {
            throw new zzdl(e4);
        }
    }

    public final void m(int i, int i2) throws zzdl {
        o((i << 3) | i2);
    }

    public final void n(int i, int i2) throws zzdl {
        o(i << 3);
        o(i2);
    }

    public final void o(int i) throws zzdl {
        while (true) {
            int i2 = i & (-128);
            int i3 = this.d;
            byte[] bArr = this.b;
            if (i2 == 0) {
                this.d = i3 + 1;
                bArr[i3] = (byte) i;
                return;
            } else {
                try {
                    this.d = i3 + 1;
                    bArr[i3] = (byte) ((i | 128) & 255);
                    i >>>= 7;
                } catch (IndexOutOfBoundsException e2) {
                    throw new zzdl(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), 1), e2);
                }
            }
            throw new zzdl(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), 1), e2);
        }
    }

    public final void p(int i, long j) throws zzdl {
        o(i << 3);
        q(j);
    }

    public final void q(long j) throws zzdl {
        boolean z = f;
        byte[] bArr = this.b;
        int i = this.c;
        if (!z || i - this.d < 10) {
            while (true) {
                long j2 = j & (-128);
                int i2 = this.d;
                if (j2 == 0) {
                    this.d = i2 + 1;
                    bArr[i2] = (byte) j;
                    return;
                } else {
                    try {
                        this.d = i2 + 1;
                        bArr[i2] = (byte) ((((int) j) | 128) & 255);
                        j >>>= 7;
                    } catch (IndexOutOfBoundsException e2) {
                        throw new zzdl(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(i), 1), e2);
                    }
                }
                throw new zzdl(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(i), 1), e2);
            }
        }
        while (true) {
            long j3 = j & (-128);
            int i3 = (int) j;
            int i4 = this.d;
            if (j3 == 0) {
                this.d = i4 + 1;
                cye.c.q(bArr, cye.f + ((long) i4), (byte) i3);
                return;
            }
            this.d = i4 + 1;
            cye.c.q(bArr, cye.f + ((long) i4), (byte) ((i3 | 128) & 255));
            j >>>= 7;
        }
    }
}
