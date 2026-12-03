package defpackage;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.e;
import com.google.protobuf.g;
import com.google.protobuf.l;
import com.google.protobuf.o;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class epd {
    public static final apc a = apc.b;

    public static final long a(float f, boolean z, boolean z2) {
        return (((z ? 1L : 0L) | (z2 ? 2L : 0L)) & 4294967295L) | (((long) Float.floatToRawIntBits(f)) << 32);
    }

    public static int b(byte[] bArr, int i, e40 e40Var) {
        int iL = l(bArr, i, e40Var);
        int i2 = e40Var.a;
        if (i2 < 0) {
            throw InvalidProtocolBufferException.c();
        }
        if (i2 > bArr.length - iL) {
            throw InvalidProtocolBufferException.e();
        }
        if (i2 == 0) {
            e40Var.c = d51.b;
            return iL;
        }
        e40Var.c = d51.f(bArr, iL, i2);
        return iL + i2;
    }

    public static int c(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public static long d(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    public static int e(aba abaVar, byte[] bArr, int i, int i2, int i3, e40 e40Var) {
        e eVarD = abaVar.d();
        int iO = o(eVarD, abaVar, bArr, i, i2, i3, e40Var);
        abaVar.b(eVarD);
        e40Var.c = eVarD;
        return iO;
    }

    public static int f(aba abaVar, byte[] bArr, int i, int i2, e40 e40Var) {
        e eVarD = abaVar.d();
        int iP = p(eVarD, abaVar, bArr, i, i2, e40Var);
        abaVar.b(eVarD);
        e40Var.c = eVarD;
        return iP;
    }

    public static int g(aba abaVar, int i, byte[] bArr, int i2, int i3, sb6 sb6Var, e40 e40Var) {
        int iF = f(abaVar, bArr, i2, i3, e40Var);
        sb6Var.add(e40Var.c);
        while (iF < i3) {
            int iL = l(bArr, iF, e40Var);
            if (i != e40Var.a) {
                break;
            }
            iF = f(abaVar, bArr, iL, i3, e40Var);
            sb6Var.add(e40Var.c);
        }
        return iF;
    }

    public static int h(byte[] bArr, int i, e40 e40Var) throws InvalidProtocolBufferException {
        int iL = l(bArr, i, e40Var);
        int i2 = e40Var.a;
        if (i2 < 0) {
            throw InvalidProtocolBufferException.c();
        }
        if (i2 == 0) {
            e40Var.c = "";
            return iL;
        }
        e40Var.c = new String(bArr, iL, i2, vb6.a);
        return iL + i2;
    }

    public static int i(byte[] bArr, int i, e40 e40Var) throws InvalidProtocolBufferException {
        int iL = l(bArr, i, e40Var);
        int i2 = e40Var.a;
        if (i2 < 0) {
            throw InvalidProtocolBufferException.c();
        }
        if (i2 == 0) {
            e40Var.c = "";
            return iL;
        }
        e40Var.c = o.a.c(bArr, iL, i2);
        return iL + i2;
    }

    public static int j(int i, byte[] bArr, int i2, int i3, l lVar, e40 e40Var) throws InvalidProtocolBufferException {
        if ((i >>> 3) == 0) {
            throw new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iN = n(bArr, i2, e40Var);
            lVar.d(i, Long.valueOf(e40Var.b));
            return iN;
        }
        if (i4 == 1) {
            lVar.d(i, Long.valueOf(d(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iL = l(bArr, i2, e40Var);
            int i5 = e40Var.a;
            if (i5 < 0) {
                throw InvalidProtocolBufferException.c();
            }
            if (i5 > bArr.length - iL) {
                throw InvalidProtocolBufferException.e();
            }
            if (i5 == 0) {
                lVar.d(i, d51.b);
            } else {
                lVar.d(i, d51.f(bArr, iL, i5));
            }
            return iL + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
            }
            lVar.d(i, Integer.valueOf(c(bArr, i2)));
            return i2 + 4;
        }
        l lVarC = l.c();
        int i6 = (i & (-8)) | 4;
        int i7 = 0;
        while (i2 < i3) {
            int iL2 = l(bArr, i2, e40Var);
            int i8 = e40Var.a;
            if (i8 == i6) {
                i7 = i8;
                i2 = iL2;
                break;
            }
            i2 = j(i8, bArr, iL2, i3, lVarC, e40Var);
            i7 = i8;
        }
        if (i2 > i3 || i7 != i6) {
            throw InvalidProtocolBufferException.d();
        }
        lVar.d(i, lVarC);
        return i2;
    }

    public static int k(int i, byte[] bArr, int i2, e40 e40Var) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            e40Var.a = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            e40Var.a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            e40Var.a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            e40Var.a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                e40Var.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int l(byte[] bArr, int i, e40 e40Var) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return k(b, bArr, i2, e40Var);
        }
        e40Var.a = b;
        return i2;
    }

    public static int m(int i, byte[] bArr, int i2, int i3, sb6 sb6Var, e40 e40Var) {
        ha6 ha6Var = (ha6) sb6Var;
        int iL = l(bArr, i2, e40Var);
        ha6Var.c(e40Var.a);
        while (iL < i3) {
            int iL2 = l(bArr, iL, e40Var);
            if (i != e40Var.a) {
                break;
            }
            iL = l(bArr, iL2, e40Var);
            ha6Var.c(e40Var.a);
        }
        return iL;
    }

    public static int n(byte[] bArr, int i, e40 e40Var) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            e40Var.b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & 127)) << i4;
            b = b2;
            i3 = i5;
        }
        e40Var.b = j2;
        return i3;
    }

    public static int o(Object obj, aba abaVar, byte[] bArr, int i, int i2, int i3, e40 e40Var) {
        int iF = ((g) abaVar).F(obj, bArr, i, i2, i3, e40Var);
        e40Var.c = obj;
        return iF;
    }

    public static int p(Object obj, aba abaVar, byte[] bArr, int i, int i2, e40 e40Var) {
        int iK = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iK = k(i3, bArr, iK, e40Var);
            i3 = e40Var.a;
        }
        int i4 = iK;
        if (i3 < 0 || i3 > i2 - i4) {
            throw InvalidProtocolBufferException.e();
        }
        int i5 = i4 + i3;
        abaVar.f(obj, bArr, i4, i5, e40Var);
        e40Var.c = obj;
        return i5;
    }

    public static int q(int i, byte[] bArr, int i2, int i3, e40 e40Var) {
        if ((i >>> 3) == 0) {
            throw new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return n(bArr, i2, e40Var);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return l(bArr, i2, e40Var) + e40Var.a;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = l(bArr, i2, e40Var);
            i6 = e40Var.a;
            if (i6 == i5) {
                break;
            }
            i2 = q(i6, bArr, i2, i3, e40Var);
        }
        if (i2 > i3 || i6 != i5) {
            throw InvalidProtocolBufferException.d();
        }
        return i2;
    }

    public static final long r(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) * Float.intBitsToFloat((int) (j >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)) * Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }
}
