package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class et3 implements jw4 {
    public final cp3 b;
    public final long c;
    public long d;
    public int f;
    public int g;
    public byte[] e = new byte[65536];
    public final byte[] a = new byte[4096];

    static {
        yt7.a("media3.extractor");
    }

    public et3(cp3 cp3Var, long j, long j2) {
        this.b = cp3Var;
        this.d = j;
        this.c = j2;
    }

    @Override // defpackage.jw4
    public final void B(byte[] bArr, int i, int i2) {
        i(bArr, i, i2, false);
    }

    public final void a(int i) {
        int i2 = this.f + i;
        byte[] bArr = this.e;
        if (i2 > bArr.length) {
            this.e = Arrays.copyOf(this.e, mmc.g(bArr.length * 2, 65536 + i2, i2 + 524288));
        }
    }

    public final int b(byte[] bArr, int i, int i2, int i3, boolean z) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i4 = this.b.read(bArr, i + i3, i2 - i3);
        if (i4 != -1) {
            return i3 + i4;
        }
        if (i3 == 0 && z) {
            return -1;
        }
        oq3.l();
        return 0;
    }

    public final void c(int i) {
        int i2 = this.g - i;
        this.g = i2;
        this.f = 0;
        byte[] bArr = this.e;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.e = bArr2;
    }

    @Override // defpackage.jw4
    public final boolean e(byte[] bArr, int i, int i2, boolean z) throws EOFException, InterruptedIOException {
        int iMin;
        int i3 = this.g;
        if (i3 == 0) {
            iMin = 0;
        } else {
            iMin = Math.min(i3, i2);
            System.arraycopy(this.e, 0, bArr, i, iMin);
            c(iMin);
        }
        int iB = iMin;
        while (iB < i2 && iB != -1) {
            iB = b(bArr, i, i2, iB, z);
        }
        if (iB != -1) {
            this.d += (long) iB;
        }
        return iB != -1;
    }

    @Override // defpackage.jw4
    public final long getLength() {
        return this.c;
    }

    @Override // defpackage.jw4
    public final long getPosition() {
        return this.d;
    }

    @Override // defpackage.jw4
    public final boolean h(int i, boolean z) {
        int iMin = Math.min(this.g, i);
        c(iMin);
        int iB = iMin;
        while (iB < i && iB != -1) {
            byte[] bArr = this.a;
            iB = b(bArr, -iB, Math.min(i, bArr.length + iB), iB, z);
        }
        if (iB != -1) {
            this.d += (long) iB;
        }
        return iB != -1;
    }

    @Override // defpackage.jw4
    public final boolean i(byte[] bArr, int i, int i2, boolean z) {
        if (!x(i2, z)) {
            return false;
        }
        System.arraycopy(this.e, this.f - i2, bArr, i, i2);
        return true;
    }

    @Override // defpackage.jw4
    public final long j() {
        return this.d + ((long) this.f);
    }

    @Override // defpackage.jw4
    public final void k(int i) {
        x(i, false);
    }

    @Override // defpackage.jw4
    public final int m(int i) throws EOFException, InterruptedIOException {
        et3 et3Var;
        int iMin = Math.min(this.g, i);
        c(iMin);
        if (iMin == 0) {
            byte[] bArr = this.a;
            et3Var = this;
            iMin = et3Var.b(bArr, 0, Math.min(i, bArr.length), 0, true);
        } else {
            et3Var = this;
        }
        if (iMin != -1) {
            et3Var.d += (long) iMin;
        }
        return iMin;
    }

    @Override // defpackage.jw4
    public final int q(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        et3 et3Var;
        int iMin;
        a(i2);
        int i3 = this.g;
        int i4 = this.f;
        int i5 = i3 - i4;
        if (i5 == 0) {
            et3Var = this;
            iMin = et3Var.b(this.e, i4, i2, 0, true);
            if (iMin == -1) {
                return -1;
            }
            et3Var.g += iMin;
        } else {
            et3Var = this;
            iMin = Math.min(i2, i5);
        }
        System.arraycopy(et3Var.e, et3Var.f, bArr, i, iMin);
        et3Var.f += iMin;
        return iMin;
    }

    @Override // defpackage.cp3
    public final int read(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        et3 et3Var;
        int i3 = this.g;
        int iB = 0;
        if (i3 != 0) {
            int iMin = Math.min(i3, i2);
            System.arraycopy(this.e, 0, bArr, i, iMin);
            c(iMin);
            iB = iMin;
        }
        if (iB == 0) {
            et3Var = this;
            iB = et3Var.b(bArr, i, i2, 0, true);
        } else {
            et3Var = this;
        }
        if (iB != -1) {
            et3Var.d += (long) iB;
        }
        return iB;
    }

    @Override // defpackage.jw4
    public final void readFully(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        e(bArr, i, i2, false);
    }

    @Override // defpackage.jw4
    public final void t() {
        this.f = 0;
    }

    @Override // defpackage.jw4
    public final void u(int i) {
        h(i, false);
    }

    @Override // defpackage.jw4
    public final boolean x(int i, boolean z) {
        a(i);
        int iB = this.g - this.f;
        while (iB < i) {
            et3 et3Var = this;
            int i2 = i;
            boolean z2 = z;
            iB = et3Var.b(this.e, this.f, i2, iB, z2);
            if (iB == -1) {
                return false;
            }
            et3Var.g = et3Var.f + iB;
            this = et3Var;
            i = i2;
            z = z2;
        }
        this.f += i;
        return true;
    }
}
