package com.google.crypto.tink.shaded.protobuf;

import defpackage.c51;
import defpackage.cu2;
import defpackage.ub6;
import defpackage.z41;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends cu2 {
    public final int X;
    public int Y;
    public int Z;
    public final byte[] d;
    public int e;
    public int f;
    public int g;

    public b(byte[] bArr, int i, int i2, boolean z) {
        super(0, (byte) 0);
        this.Z = Integer.MAX_VALUE;
        this.d = bArr;
        this.e = i2 + i;
        this.g = i;
        this.X = i;
    }

    @Override // defpackage.cu2
    public final long B() {
        return R();
    }

    @Override // defpackage.cu2
    public final float C() {
        return Float.intBitsToFloat(Q());
    }

    @Override // defpackage.cu2
    public final int D() {
        return S();
    }

    @Override // defpackage.cu2
    public final long E() {
        return T();
    }

    @Override // defpackage.cu2
    public final int F() {
        return Q();
    }

    @Override // defpackage.cu2
    public final long G() {
        return R();
    }

    @Override // defpackage.cu2
    public final int H() {
        return cu2.g(S());
    }

    @Override // defpackage.cu2
    public final long I() {
        return cu2.i(T());
    }

    @Override // defpackage.cu2
    public final String J() throws InvalidProtocolBufferException {
        int iS = S();
        if (iS > 0) {
            int i = this.e;
            int i2 = this.g;
            if (iS <= i - i2) {
                String str = new String(this.d, i2, iS, ub6.a);
                this.g += iS;
                return str;
            }
        }
        if (iS == 0) {
            return "";
        }
        if (iS < 0) {
            throw InvalidProtocolBufferException.e();
        }
        throw InvalidProtocolBufferException.g();
    }

    @Override // defpackage.cu2
    public final String K() throws InvalidProtocolBufferException {
        int iS = S();
        if (iS > 0) {
            int i = this.e;
            int i2 = this.g;
            if (iS <= i - i2) {
                String strA = o.a.a(this.d, i2, iS);
                this.g += iS;
                return strA;
            }
        }
        if (iS == 0) {
            return "";
        }
        if (iS <= 0) {
            throw InvalidProtocolBufferException.e();
        }
        throw InvalidProtocolBufferException.g();
    }

    @Override // defpackage.cu2
    public final int L() throws InvalidProtocolBufferException {
        if (l()) {
            this.Y = 0;
            return 0;
        }
        int iS = S();
        this.Y = iS;
        if ((iS >>> 3) != 0) {
            return iS;
        }
        throw InvalidProtocolBufferException.a();
    }

    @Override // defpackage.cu2
    public final int M() {
        return S();
    }

    @Override // defpackage.cu2
    public final long N() {
        return T();
    }

    public final int Q() throws InvalidProtocolBufferException {
        int i = this.g;
        if (this.e - i < 4) {
            throw InvalidProtocolBufferException.g();
        }
        this.g = i + 4;
        byte[] bArr = this.d;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public final long R() throws InvalidProtocolBufferException {
        int i = this.g;
        if (this.e - i < 8) {
            throw InvalidProtocolBufferException.g();
        }
        this.g = i + 8;
        byte[] bArr = this.d;
        return ((((long) bArr[i + 1]) & 255) << 8) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    public final int S() {
        int i;
        int i2 = this.g;
        int i3 = this.e;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.d;
            byte b = bArr[i2];
            if (b >= 0) {
                this.g = i4;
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
                this.g = i5;
                return i;
            }
        }
        return (int) U();
    }

    public final long T() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.g;
        int i2 = this.e;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.d;
            byte b = bArr[i];
            if (b >= 0) {
                this.g = i3;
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
                this.g = i4;
                return j;
            }
        }
        return U();
    }

    public final long U() throws InvalidProtocolBufferException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            int i2 = this.g;
            if (i2 == this.e) {
                throw InvalidProtocolBufferException.g();
            }
            this.g = i2 + 1;
            byte b = this.d[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferException.d();
    }

    public final void V() {
        int i = this.e + this.f;
        this.e = i;
        int i2 = i - this.X;
        int i3 = this.Z;
        if (i2 <= i3) {
            this.f = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f = i4;
        this.e = i - i4;
    }

    @Override // defpackage.cu2
    public final void b(int i) {
        if (this.Y != i) {
            throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // defpackage.cu2
    public final int k() {
        return this.g - this.X;
    }

    @Override // defpackage.cu2
    public final boolean l() {
        return this.g == this.e;
    }

    @Override // defpackage.cu2
    public final void r(int i) {
        this.Z = i;
        V();
    }

    @Override // defpackage.cu2
    public final int t(int i) {
        if (i < 0) {
            throw InvalidProtocolBufferException.e();
        }
        int iK = k() + i;
        if (iK < 0) {
            throw InvalidProtocolBufferException.f();
        }
        int i2 = this.Z;
        if (iK > i2) {
            throw InvalidProtocolBufferException.g();
        }
        this.Z = iK;
        V();
        return i2;
    }

    @Override // defpackage.cu2
    public final boolean u() {
        return T() != 0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    @Override // defpackage.cu2
    public final z41 v() throws InvalidProtocolBufferException {
        byte[] bArrCopyOfRange;
        int iS = S();
        byte[] bArr = this.d;
        if (iS > 0) {
            int i = this.e;
            int i2 = this.g;
            if (iS <= i - i2) {
                z41 z41VarF = c51.f(bArr, i2, iS);
                this.g += iS;
                return z41VarF;
            }
        }
        if (iS == 0) {
            return c51.b;
        }
        if (iS > 0) {
            int i3 = this.e;
            int i4 = this.g;
            if (iS <= i3 - i4) {
                int i5 = iS + i4;
                this.g = i5;
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, i5);
            } else {
                if (iS <= 0) {
                    throw InvalidProtocolBufferException.g();
                }
                if (iS == 0) {
                    throw InvalidProtocolBufferException.e();
                }
                bArrCopyOfRange = ub6.b;
            }
        } else {
            if (iS <= 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (iS == 0) {
                throw InvalidProtocolBufferException.e();
            }
            bArrCopyOfRange = ub6.b;
        }
        z41 z41Var = c51.b;
        return new z41(bArrCopyOfRange);
    }

    @Override // defpackage.cu2
    public final double x() {
        return Double.longBitsToDouble(R());
    }

    @Override // defpackage.cu2
    public final int y() {
        return S();
    }

    @Override // defpackage.cu2
    public final int z() {
        return Q();
    }
}
