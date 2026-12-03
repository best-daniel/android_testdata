package defpackage;

import com.google.android.libraries.places.internal.a;
import com.google.android.libraries.places.internal.zzbro;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ayd extends aq0 {
    public final byte[] b;
    public final int c;
    public int d;
    public final OutputStream e;

    public ayd(OutputStream outputStream, int i) {
        if (outputStream == null) {
            s16.u("out");
            throw null;
        }
        this.e = outputStream;
        if (i < 0) {
            oq3.n("bufferSize must be >= 0");
            throw null;
        }
        byte[] bArr = new byte[Math.max(i, 20)];
        this.b = bArr;
        this.c = bArr.length;
    }

    public final void A0(long j) {
        int i = this.d;
        int i2 = i + 1;
        long j2 = j & (-128);
        int i3 = (int) j;
        byte[] bArr = this.b;
        if (j2 == 0) {
            bArr[i] = (byte) i3;
            this.d = i2;
            return;
        }
        int i4 = i + 2;
        bArr[i] = (byte) (i3 | 128);
        long j3 = j >>> 7;
        long j4 = j3 & (-128);
        int i5 = (int) j3;
        if (j4 == 0) {
            bArr[i2] = (byte) i5;
            this.d = i4;
            return;
        }
        int i6 = i + 3;
        bArr[i2] = (byte) (i5 | 128);
        long j5 = j >>> 14;
        long j6 = j5 & (-128);
        int i7 = (int) j5;
        if (j6 == 0) {
            bArr[i4] = (byte) i7;
            this.d = i6;
            return;
        }
        int i8 = i + 4;
        bArr[i4] = (byte) (i7 | 128);
        long j7 = j >>> 21;
        long j8 = j7 & (-128);
        int i9 = (int) j7;
        if (j8 == 0) {
            bArr[i6] = (byte) i9;
            this.d = i8;
            return;
        }
        int i10 = i + 5;
        bArr[i6] = (byte) (i9 | 128);
        long j9 = j >>> 28;
        long j10 = j9 & (-128);
        int i11 = (int) j9;
        if (j10 == 0) {
            bArr[i8] = (byte) i11;
            this.d = i10;
            return;
        }
        int i12 = i + 6;
        bArr[i8] = (byte) (i11 | 128);
        long j11 = j >>> 35;
        long j12 = j11 & (-128);
        int i13 = (int) j11;
        if (j12 == 0) {
            bArr[i10] = (byte) i13;
            this.d = i12;
            return;
        }
        int i14 = i + 7;
        bArr[i10] = (byte) (i13 | 128);
        long j13 = j >>> 42;
        long j14 = j13 & (-128);
        int i15 = (int) j13;
        if (j14 == 0) {
            bArr[i12] = (byte) i15;
            this.d = i14;
            return;
        }
        int i16 = i + 8;
        bArr[i12] = (byte) (i15 | 128);
        long j15 = j >>> 49;
        long j16 = j15 & (-128);
        int i17 = (int) j15;
        if (j16 == 0) {
            bArr[i14] = (byte) i17;
            this.d = i16;
            return;
        }
        int i18 = i + 9;
        bArr[i14] = (byte) (i17 | 128);
        long j17 = j >>> 56;
        int i19 = (int) j17;
        if ((j17 & (-128)) == 0) {
            bArr[i16] = (byte) i19;
            this.d = i18;
        } else {
            bArr[i16] = (byte) (i19 | 128);
            bArr[i18] = (byte) (j >>> 63);
            this.d = i + 10;
        }
    }

    public final void B0(int i) {
        int i2 = this.d;
        byte[] bArr = this.b;
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >> 8);
        bArr[i2 + 2] = (byte) (i >> 16);
        bArr[i2 + 3] = (byte) (i >> 24);
        this.d = i2 + 4;
    }

    public final void C0(long j) {
        int i = this.d;
        byte[] bArr = this.b;
        bArr[i] = (byte) j;
        bArr[i + 1] = (byte) (j >> 8);
        bArr[i + 2] = (byte) (j >> 16);
        bArr[i + 3] = (byte) (j >> 24);
        bArr[i + 4] = (byte) (j >> 32);
        bArr[i + 5] = (byte) (j >> 40);
        bArr[i + 6] = (byte) (j >> 48);
        bArr[i + 7] = (byte) (j >> 56);
        this.d = i + 8;
    }

    public final void D0(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.d;
        int i4 = this.c;
        int i5 = i4 - i3;
        byte[] bArr2 = this.b;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.d += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i5);
        int i6 = i + i5;
        this.d = i4;
        F0();
        int i7 = i2 - i5;
        if (i7 > i4) {
            this.e.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.d = i7;
        }
    }

    public final void E0(int i) throws IOException {
        if (this.c - this.d < i) {
            F0();
        }
    }

    public final void F0() throws IOException {
        this.e.write(this.b, 0, this.d);
        this.d = 0;
    }

    public final void G0(int i) {
        int i2 = this.d;
        int i3 = i2 + 1;
        int i4 = i & (-128);
        byte[] bArr = this.b;
        if (i4 == 0) {
            bArr[i2] = (byte) i;
            this.d = i3;
            return;
        }
        int i5 = i2 + 2;
        bArr[i2] = (byte) (i | 128);
        int i6 = i >>> 7;
        if ((i6 & (-128)) == 0) {
            bArr[i3] = (byte) i6;
            this.d = i5;
            return;
        }
        int i7 = i2 + 3;
        bArr[i3] = (byte) (i6 | 128);
        int i8 = i >>> 14;
        if ((i8 & (-128)) == 0) {
            bArr[i5] = (byte) i8;
            this.d = i7;
            return;
        }
        int i9 = i2 + 4;
        bArr[i5] = (byte) (i8 | 128);
        int i10 = i >>> 21;
        if ((i10 & (-128)) == 0) {
            bArr[i7] = (byte) i10;
            this.d = i9;
        } else {
            bArr[i7] = (byte) (i10 | 128);
            bArr[i9] = (byte) (i >>> 28);
            this.d = i2 + 5;
        }
    }

    @Override // defpackage.aq0
    public final void d0(byte[] bArr, int i, int i2) throws IOException {
        D0(bArr, i, i2);
    }

    @Override // defpackage.aq0
    public final void e0(int i, int i2) throws IOException {
        u0((i << 3) | i2);
    }

    @Override // defpackage.aq0
    public final void f0(int i, int i2) throws IOException {
        E0(20);
        G0(i << 3);
        if (i2 >= 0) {
            G0(i2);
        } else {
            A0(i2);
        }
    }

    @Override // defpackage.aq0
    public final void g0(int i, int i2) throws IOException {
        E0(20);
        G0(i << 3);
        G0(i2);
    }

    @Override // defpackage.aq0
    public final void h0(int i, int i2) throws IOException {
        E0(14);
        G0((i << 3) | 5);
        B0(i2);
    }

    @Override // defpackage.aq0
    public final void i0(int i, long j) throws IOException {
        E0(20);
        G0(i << 3);
        A0(j);
    }

    @Override // defpackage.aq0
    public final void j0(int i, long j) throws IOException {
        E0(18);
        G0((i << 3) | 1);
        C0(j);
    }

    @Override // defpackage.aq0
    public final void k0(int i, boolean z) throws IOException {
        E0(11);
        G0(i << 3);
        int i2 = this.d;
        this.b[i2] = z ? (byte) 1 : (byte) 0;
        this.d = i2 + 1;
    }

    @Override // defpackage.aq0
    public final void l0(int i, String str) throws IOException {
        u0((i << 3) | 2);
        y0(str);
    }

    @Override // defpackage.aq0
    public final void m0(int i, wxd wxdVar) throws IOException {
        u0((i << 3) | 2);
        n0(wxdVar);
    }

    @Override // defpackage.aq0
    public final void n0(wxd wxdVar) throws IOException {
        u0(wxdVar.c());
        wxdVar.i(this);
    }

    @Override // defpackage.aq0
    public final void o0(byte[] bArr, int i) throws IOException {
        u0(i);
        D0(bArr, 0, i);
    }

    @Override // defpackage.aq0
    public final void p0(int i, oxd oxdVar) throws IOException {
        u0(11);
        g0(2, i);
        u0(26);
        r0(oxdVar);
        u0(12);
    }

    @Override // defpackage.aq0
    public final void q0(int i, wxd wxdVar) throws IOException {
        u0(11);
        g0(2, i);
        m0(3, wxdVar);
        u0(12);
    }

    @Override // defpackage.aq0
    public final void r0(oxd oxdVar) throws IOException {
        u0(((nyd) oxdVar).b(null));
        ((nyd) oxdVar).l(this);
    }

    @Override // defpackage.aq0
    public final void s0(byte b) throws IOException {
        if (this.d == this.c) {
            F0();
        }
        int i = this.d;
        this.b[i] = b;
        this.d = i + 1;
    }

    @Override // defpackage.aq0
    public final void t0(int i) throws IOException {
        if (i >= 0) {
            u0(i);
        } else {
            w0(i);
        }
    }

    @Override // defpackage.aq0
    public final void u0(int i) throws IOException {
        E0(5);
        G0(i);
    }

    @Override // defpackage.aq0
    public final void v0(int i) throws IOException {
        E0(4);
        B0(i);
    }

    @Override // defpackage.aq0
    public final void w0(long j) throws IOException {
        E0(10);
        A0(j);
    }

    @Override // defpackage.aq0
    public final void x0(long j) throws IOException {
        E0(8);
        C0(j);
    }

    @Override // defpackage.aq0
    public final void y0(String str) throws IOException {
        int length = str.length() * 3;
        int iB = ih1.b(length, 9, 352) >>> 6;
        int i = iB + length;
        int i2 = this.c;
        if (i > i2) {
            byte[] bArr = new byte[length];
            int iC = a.c(str, bArr, 0, length);
            u0(iC);
            D0(bArr, 0, iC);
            return;
        }
        if (i > i2 - this.d) {
            F0();
        }
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(str.length()) * 9;
        int i3 = this.d;
        int i4 = (352 - iNumberOfLeadingZeros) >>> 6;
        byte[] bArr2 = this.b;
        try {
            if (i4 == iB) {
                int i5 = i3 + i4;
                this.d = i5;
                int iC2 = a.c(str, bArr2, i5, i2 - i5);
                this.d = i3;
                G0((iC2 - i3) - i4);
                this.d = iC2;
            } else {
                int iB2 = a.b(str);
                G0(iB2);
                this.d = a.c(str, bArr2, this.d, iB2);
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new zzbro(e);
        }
    }

    @Override // defpackage.aq0
    public final int z0() {
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
    }
}
