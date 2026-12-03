package androidx.datastore.preferences.protobuf;

import defpackage.b51;
import defpackage.cu2;
import defpackage.oq3;
import defpackage.qq6;
import defpackage.wb6;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends cu2 {
    public int X;
    public int Y;
    public int Z;
    public final FileInputStream d;
    public final byte[] e;
    public int f;
    public int g;
    public int y1;

    public c(FileInputStream fileInputStream) {
        super(2, (byte) 0);
        this.y1 = Integer.MAX_VALUE;
        Charset charset = wb6.a;
        this.d = fileInputStream;
        this.e = new byte[4096];
        this.f = 0;
        this.X = 0;
        this.Z = 0;
    }

    @Override // defpackage.cu2
    public final long B() {
        return U();
    }

    @Override // defpackage.cu2
    public final float C() {
        return Float.intBitsToFloat(T());
    }

    @Override // defpackage.cu2
    public final int D() {
        return V();
    }

    @Override // defpackage.cu2
    public final long E() {
        return W();
    }

    @Override // defpackage.cu2
    public final int F() {
        return T();
    }

    @Override // defpackage.cu2
    public final long G() {
        return U();
    }

    @Override // defpackage.cu2
    public final int H() {
        int iV = V();
        return (-(iV & 1)) ^ (iV >>> 1);
    }

    @Override // defpackage.cu2
    public final long I() {
        long jW = W();
        return (-(jW & 1)) ^ (jW >>> 1);
    }

    @Override // defpackage.cu2
    public final String J() throws InvalidProtocolBufferException {
        int iV = V();
        byte[] bArr = this.e;
        if (iV > 0) {
            int i = this.f;
            int i2 = this.X;
            if (iV <= i - i2) {
                String str = new String(bArr, i2, iV, wb6.a);
                this.X += iV;
                return str;
            }
        }
        if (iV == 0) {
            return "";
        }
        if (iV < 0) {
            throw InvalidProtocolBufferException.d();
        }
        if (iV > this.f) {
            return new String(Q(iV), wb6.a);
        }
        Z(iV);
        String str2 = new String(bArr, this.X, iV, wb6.a);
        this.X += iV;
        return str2;
    }

    @Override // defpackage.cu2
    public final String K() throws IOException {
        int iV = V();
        int i = this.X;
        int i2 = this.f;
        int i3 = i2 - i;
        byte[] bArrQ = this.e;
        if (iV <= i3 && iV > 0) {
            this.X = i + iV;
        } else {
            if (iV == 0) {
                return "";
            }
            if (iV < 0) {
                throw InvalidProtocolBufferException.d();
            }
            i = 0;
            if (iV <= i2) {
                Z(iV);
                this.X = iV;
            } else {
                bArrQ = Q(iV);
            }
        }
        return o.a.e(bArrQ, i, iV);
    }

    @Override // defpackage.cu2
    public final int L() throws InvalidProtocolBufferException {
        if (l()) {
            this.Y = 0;
            return 0;
        }
        int iV = V();
        this.Y = iV;
        if ((iV >>> 3) != 0) {
            return iV;
        }
        throw new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
    }

    @Override // defpackage.cu2
    public final int M() {
        return V();
    }

    @Override // defpackage.cu2
    public final long N() {
        return W();
    }

    @Override // defpackage.cu2
    public final boolean O(int i) throws InvalidProtocolBufferException {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                a0(8);
                return true;
            }
            if (i2 == 2) {
                a0(V());
                return true;
            }
            if (i2 == 3) {
                P();
                b(((i >>> 3) << 3) | 4);
                return true;
            }
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw InvalidProtocolBufferException.b();
            }
            a0(4);
            return true;
        }
        int i4 = this.f - this.X;
        byte[] bArr = this.e;
        if (i4 >= 10) {
            while (i3 < 10) {
                int i5 = this.X;
                this.X = i5 + 1;
                if (bArr[i5] < 0) {
                    i3++;
                }
            }
            throw InvalidProtocolBufferException.c();
        }
        while (i3 < 10) {
            if (this.X == this.f) {
                Z(1);
            }
            int i6 = this.X;
            this.X = i6 + 1;
            if (bArr[i6] < 0) {
                i3++;
            }
        }
        throw InvalidProtocolBufferException.c();
        return true;
    }

    public final byte[] Q(int i) throws IOException {
        byte[] bArrR = R(i);
        if (bArrR != null) {
            return bArrR;
        }
        int i2 = this.X;
        int i3 = this.f;
        int length = i3 - i2;
        this.Z += i3;
        this.X = 0;
        this.f = 0;
        ArrayList arrayListS = S(i - length);
        byte[] bArr = new byte[i];
        System.arraycopy(this.e, i2, bArr, 0, length);
        int size = arrayListS.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListS.get(i4);
            i4++;
            byte[] bArr2 = (byte[]) obj;
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    public final byte[] R(int i) throws IOException {
        if (i == 0) {
            return wb6.b;
        }
        if (i < 0) {
            throw InvalidProtocolBufferException.d();
        }
        int i2 = this.Z;
        int i3 = this.X;
        int i4 = i2 + i3 + i;
        if (i4 - Integer.MAX_VALUE > 0) {
            throw new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i5 = this.y1;
        if (i4 > i5) {
            a0((i5 - i2) - i3);
            throw InvalidProtocolBufferException.e();
        }
        int i6 = this.f - i3;
        int i7 = i - i6;
        FileInputStream fileInputStream = this.d;
        if (i7 >= 4096) {
            try {
                if (i7 > fileInputStream.available()) {
                    return null;
                }
            } catch (InvalidProtocolBufferException e) {
                e.a = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.e, this.X, bArr, 0, i6);
        this.Z += this.f;
        this.X = 0;
        this.f = 0;
        while (i6 < i) {
            try {
                int i8 = fileInputStream.read(bArr, i6, i - i6);
                if (i8 == -1) {
                    throw InvalidProtocolBufferException.e();
                }
                this.Z += i8;
                i6 += i8;
            } catch (InvalidProtocolBufferException e2) {
                e2.a = true;
                throw e2;
            }
        }
        return bArr;
    }

    public final ArrayList S(int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int iMin = Math.min(i, 4096);
            byte[] bArr = new byte[iMin];
            int i2 = 0;
            while (i2 < iMin) {
                int i3 = this.d.read(bArr, i2, iMin - i2);
                if (i3 == -1) {
                    throw InvalidProtocolBufferException.e();
                }
                this.Z += i3;
                i2 += i3;
            }
            i -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int T() throws InvalidProtocolBufferException {
        int i = this.X;
        if (this.f - i < 4) {
            Z(4);
            i = this.X;
        }
        this.X = i + 4;
        byte[] bArr = this.e;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public final long U() throws InvalidProtocolBufferException {
        int i = this.X;
        if (this.f - i < 8) {
            Z(8);
            i = this.X;
        }
        this.X = i + 8;
        byte[] bArr = this.e;
        return ((((long) bArr[i + 1]) & 255) << 8) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    public final int V() {
        int i;
        int i2 = this.X;
        int i3 = this.f;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.e;
            byte b = bArr[i2];
            if (b >= 0) {
                this.X = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                if (i6 < 0) {
                    i = i6 ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    if (i8 >= 0) {
                        i = i8 ^ 16256;
                    } else {
                        int i9 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            i = (-2080896) ^ i10;
                        } else {
                            i7 = i2 + 5;
                            byte b2 = bArr[i9];
                            int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i9 = i2 + 6;
                                if (bArr[i7] < 0) {
                                    i7 = i2 + 7;
                                    if (bArr[i9] < 0) {
                                        i9 = i2 + 8;
                                        if (bArr[i7] < 0) {
                                            i7 = i2 + 9;
                                            if (bArr[i9] < 0) {
                                                int i12 = i2 + 10;
                                                if (bArr[i7] >= 0) {
                                                    i5 = i12;
                                                    i = i11;
                                                }
                                            }
                                        }
                                    }
                                }
                                i = i11;
                            }
                            i = i11;
                        }
                        i5 = i9;
                    }
                    i5 = i7;
                }
                this.X = i5;
                return i;
            }
        }
        return (int) X();
    }

    public final long W() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.X;
        int i2 = this.f;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.e;
            byte b = bArr[i];
            if (b >= 0) {
                this.X = i3;
                return b;
            }
            if (i2 - i3 >= 9) {
                int i4 = i + 2;
                int i5 = (bArr[i3] << 7) ^ b;
                if (i5 < 0) {
                    j = i5 ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = (bArr[i4] << 14) ^ i5;
                    if (i7 >= 0) {
                        j = i7 ^ 16256;
                        i4 = i6;
                    } else {
                        int i8 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            j4 = (-2080896) ^ i9;
                        } else {
                            long j5 = i9;
                            i4 = i + 5;
                            long j6 = j5 ^ (((long) bArr[i8]) << 28);
                            if (j6 >= 0) {
                                j3 = 266354560;
                            } else {
                                i8 = i + 6;
                                long j7 = j6 ^ (((long) bArr[i4]) << 35);
                                if (j7 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    i4 = i + 7;
                                    j6 = j7 ^ (((long) bArr[i8]) << 42);
                                    if (j6 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        i8 = i + 8;
                                        j7 = j6 ^ (((long) bArr[i4]) << 49);
                                        if (j7 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            i4 = i + 9;
                                            long j8 = (j7 ^ (((long) bArr[i8]) << 56)) ^ 71499008037633920L;
                                            if (j8 < 0) {
                                                int i10 = i + 10;
                                                if (bArr[i4] >= 0) {
                                                    i4 = i10;
                                                }
                                            }
                                            j = j8;
                                        }
                                    }
                                }
                                j4 = j2 ^ j7;
                            }
                            j = j3 ^ j6;
                        }
                        i4 = i8;
                        j = j4;
                    }
                }
                this.X = i4;
                return j;
            }
        }
        return X();
    }

    public final long X() throws InvalidProtocolBufferException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.X == this.f) {
                Z(1);
            }
            int i2 = this.X;
            this.X = i2 + 1;
            byte b = this.e[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferException.c();
    }

    public final void Y() {
        int i = this.f + this.g;
        this.f = i;
        int i2 = this.Z + i;
        int i3 = this.y1;
        if (i2 <= i3) {
            this.g = 0;
            return;
        }
        int i4 = i2 - i3;
        this.g = i4;
        this.f = i - i4;
    }

    public final void Z(int i) throws InvalidProtocolBufferException {
        if (b0(i)) {
            return;
        }
        if (i <= (Integer.MAX_VALUE - this.Z) - this.X) {
            throw InvalidProtocolBufferException.e();
        }
        throw new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public final void a0(int i) throws InvalidProtocolBufferException {
        int i2 = this.f;
        int i3 = this.X;
        int i4 = i2 - i3;
        if (i <= i4 && i >= 0) {
            this.X = i3 + i;
            return;
        }
        FileInputStream fileInputStream = this.d;
        if (i < 0) {
            throw InvalidProtocolBufferException.d();
        }
        int i5 = this.Z;
        int i6 = i5 + i3;
        int i7 = i6 + i;
        int i8 = this.y1;
        if (i7 > i8) {
            a0((i8 - i5) - i3);
            throw InvalidProtocolBufferException.e();
        }
        this.Z = i6;
        this.f = 0;
        this.X = 0;
        while (i4 < i) {
            long j = i - i4;
            try {
                try {
                    long jSkip = fileInputStream.skip(j);
                    if (jSkip < 0 || jSkip > j) {
                        throw new IllegalStateException(fileInputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i4 += (int) jSkip;
                    }
                } catch (InvalidProtocolBufferException e) {
                    e.a = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.Z += i4;
                Y();
                throw th;
            }
        }
        this.Z += i4;
        Y();
        if (i4 >= i) {
            return;
        }
        int i9 = this.f;
        int i10 = i9 - this.X;
        this.X = i9;
        Z(1);
        while (true) {
            int i11 = i - i10;
            int i12 = this.f;
            if (i11 <= i12) {
                this.X = i11;
                return;
            } else {
                i10 += i12;
                this.X = i12;
                Z(1);
            }
        }
    }

    @Override // defpackage.cu2
    public final void b(int i) throws InvalidProtocolBufferException {
        if (this.Y != i) {
            throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
        }
    }

    public final boolean b0(int i) throws IOException {
        FileInputStream fileInputStream = this.d;
        int i2 = this.X;
        int i3 = i2 + i;
        int i4 = this.f;
        if (i3 <= i4) {
            oq3.j(qq6.f(i, "refillBuffer() called when ", " bytes were already available in buffer"));
            return false;
        }
        int i5 = this.Z;
        if (i <= (Integer.MAX_VALUE - i5) - i2 && i5 + i2 + i <= this.y1) {
            byte[] bArr = this.e;
            if (i2 > 0) {
                if (i4 > i2) {
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                i5 = this.Z + i2;
                this.Z = i5;
                i4 = this.f - i2;
                this.f = i4;
                this.X = 0;
            }
            try {
                int i6 = fileInputStream.read(bArr, i4, Math.min(bArr.length - i4, (Integer.MAX_VALUE - i5) - i4));
                if (i6 == 0 || i6 < -1 || i6 > bArr.length) {
                    throw new IllegalStateException(fileInputStream.getClass() + "#read(byte[]) returned invalid result: " + i6 + "\nThe InputStream implementation is buggy.");
                }
                if (i6 > 0) {
                    this.f += i6;
                    Y();
                    if (this.f >= i) {
                        return true;
                    }
                    return b0(i);
                }
            } catch (InvalidProtocolBufferException e) {
                e.a = true;
                throw e;
            }
        }
        return false;
    }

    @Override // defpackage.cu2
    public final int k() {
        return this.Z + this.X;
    }

    @Override // defpackage.cu2
    public final boolean l() {
        return this.X == this.f && !b0(1);
    }

    @Override // defpackage.cu2
    public final void r(int i) {
        this.y1 = i;
        Y();
    }

    @Override // defpackage.cu2
    public final int t(int i) throws InvalidProtocolBufferException {
        if (i < 0) {
            throw InvalidProtocolBufferException.d();
        }
        int i2 = this.Z + this.X + i;
        if (i2 < 0) {
            throw new InvalidProtocolBufferException("Failed to parse the message.");
        }
        int i3 = this.y1;
        if (i2 > i3) {
            throw InvalidProtocolBufferException.e();
        }
        this.y1 = i2;
        Y();
        return i3;
    }

    @Override // defpackage.cu2
    public final boolean u() {
        return W() != 0;
    }

    @Override // defpackage.cu2
    public final b51 w() throws IOException {
        int iV = V();
        int i = this.f;
        int i2 = this.X;
        int i3 = i - i2;
        byte[] bArr = this.e;
        if (iV <= i3 && iV > 0) {
            b51 b51VarF = b51.f(bArr, i2, iV);
            this.X += iV;
            return b51VarF;
        }
        if (iV == 0) {
            return b51.c;
        }
        if (iV < 0) {
            throw InvalidProtocolBufferException.d();
        }
        byte[] bArrR = R(iV);
        if (bArrR != null) {
            return b51.f(bArrR, 0, bArrR.length);
        }
        int i4 = this.X;
        int i5 = this.f;
        int length = i5 - i4;
        this.Z += i5;
        this.X = 0;
        this.f = 0;
        ArrayList arrayListS = S(iV - length);
        byte[] bArr2 = new byte[iV];
        System.arraycopy(bArr, i4, bArr2, 0, length);
        int size = arrayListS.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayListS.get(i6);
            i6++;
            byte[] bArr3 = (byte[]) obj;
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        b51 b51Var = b51.c;
        return new b51(bArr2);
    }

    @Override // defpackage.cu2
    public final double x() {
        return Double.longBitsToDouble(U());
    }

    @Override // defpackage.cu2
    public final int y() {
        return V();
    }

    @Override // defpackage.cu2
    public final int z() {
        return T();
    }
}
