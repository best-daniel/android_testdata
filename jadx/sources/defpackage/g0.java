package defpackage;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class g0 extends q0 {
    public static final v c = new v(2, g0.class);
    public static final g0[] d = new g0[17];
    public static final g0 e;
    public static final g0 f;
    public final byte[] a;
    public final int b;

    static {
        int i = 0;
        while (true) {
            g0[] g0VarArr = d;
            if (i >= 17) {
                e = g0VarArr[0];
                f = g0VarArr[1];
                return;
            } else {
                g0VarArr[i] = new g0(i);
                i++;
            }
        }
    }

    public g0(byte[] bArr) {
        if (C(bArr)) {
            oq3.n("malformed integer");
            throw null;
        }
        this.a = bArr;
        int length = bArr.length - 1;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            if (bArr[i] != (bArr[i2] >> 7)) {
                break;
            } else {
                i = i2;
            }
        }
        this.b = i;
    }

    public static int A(byte[] bArr, int i, int i2) {
        int length = bArr.length;
        int iMax = Math.max(i, length - 4);
        int i3 = i2 & bArr[iMax];
        while (true) {
            iMax++;
            if (iMax >= length) {
                return i3;
            }
            i3 = (i3 << 8) | (bArr[iMax] & 255);
        }
    }

    public static boolean C(byte[] bArr) {
        int length = bArr.length;
        if (length != 0) {
            return (length == 1 || bArr[0] != (bArr[1] >> 7) || ld9.c("org.bouncycastle.asn1.allow_unsafe_integer")) ? false : true;
        }
        return true;
    }

    public static g0 E(int i) {
        return (((long) i) < 0 || i >= 17) ? new g0(i) : d[i];
    }

    public static g0 v(Object obj) {
        if (obj == null || (obj instanceof g0)) {
            return (g0) obj;
        }
        if (!(obj instanceof byte[])) {
            oq3.n("illegal object in getInstance: ".concat(obj.getClass().getName()));
            return null;
        }
        try {
            return (g0) c.b((byte[]) obj);
        } catch (Exception e2) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e2.toString());
        }
    }

    public final int B() {
        byte[] bArr = this.a;
        int length = bArr.length;
        int i = this.b;
        if (length - i <= 4) {
            return A(bArr, i, -1);
        }
        throw new ArithmeticException("ASN.1 Integer out of int range");
    }

    public final long D() {
        byte[] bArr = this.a;
        int length = bArr.length;
        int i = this.b;
        if (length - i > 8) {
            throw new ArithmeticException("ASN.1 Integer out of long range");
        }
        int length2 = bArr.length;
        int iMax = Math.max(i, length2 - 8);
        long j = bArr[iMax];
        while (true) {
            iMax++;
            if (iMax >= length2) {
                return j;
            }
            j = (j << 8) | ((long) (bArr[iMax] & 255));
        }
    }

    @Override // defpackage.q0, defpackage.i0
    public final int hashCode() {
        return hrd.n(this.a);
    }

    @Override // defpackage.q0
    public final boolean l(q0 q0Var) {
        if (q0Var instanceof g0) {
            return Arrays.equals(this.a, ((g0) q0Var).a);
        }
        return false;
    }

    @Override // defpackage.q0
    public final void n(pm7 pm7Var, boolean z) throws IOException {
        pm7Var.e0(2, z, this.a);
    }

    @Override // defpackage.q0
    public final boolean o() {
        return false;
    }

    @Override // defpackage.q0
    public final int q(boolean z) {
        return pm7.S(this.a.length, z);
    }

    public final String toString() {
        return x().toString();
    }

    public final BigInteger w() {
        return new BigInteger(1, this.a);
    }

    public final BigInteger x() {
        return new BigInteger(this.a);
    }

    public final boolean y(int i) {
        byte[] bArr = this.a;
        int length = bArr.length;
        int i2 = this.b;
        return length - i2 <= 4 && A(bArr, i2, -1) == i;
    }

    public final int z() {
        byte[] bArr = this.a;
        int length = bArr.length;
        int i = this.b;
        int i2 = length - i;
        if (i2 > 4 || (i2 == 4 && (bArr[i] & 128) != 0)) {
            throw new ArithmeticException("ASN.1 Integer out of positive int range");
        }
        return A(bArr, i, 255);
    }

    public g0(long j) {
        this.a = BigInteger.valueOf(j).toByteArray();
        this.b = 0;
    }

    public g0(BigInteger bigInteger) {
        this.a = bigInteger.toByteArray();
        this.b = 0;
    }

    public g0(int i) {
        this.a = BigInteger.valueOf(i).toByteArray();
        this.b = 0;
    }
}
