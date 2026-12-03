package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class cma extends sg4 {
    public static final BigInteger e = new BigInteger(1, xm5.a("FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFF"));
    public final int[] d;

    public cma(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(e) >= 0) {
            oq3.n("x value invalid for SecP256R1FieldElement");
            throw null;
        }
        int[] iArrQ = mkf.q(bigInteger);
        if (iArrQ[7] == -1) {
            int[] iArr = skf.a;
            if (mkf.r(iArrQ, iArr)) {
                mkf.G(iArr, iArrQ);
            }
        }
        this.d = iArrQ;
    }

    @Override // defpackage.zof
    public final zof B(zof zofVar) {
        int[] iArr = new int[8];
        int[] iArr2 = new int[16];
        mkf.w(this.d, ((cma) zofVar).d, iArr2);
        skf.d(iArr2, iArr);
        return new cma(iArr);
    }

    @Override // defpackage.zof
    public final zof E() {
        int[] iArr = new int[8];
        int[] iArr2 = this.d;
        int iK = ukf.k(iArr2, 8);
        int[] iArr3 = skf.a;
        if (iK != 0) {
            mkf.E(iArr3, iArr3, iArr);
        } else {
            mkf.E(iArr3, iArr2, iArr);
        }
        return new cma(iArr);
    }

    @Override // defpackage.zof
    public final zof L() {
        int[] iArr = this.d;
        if (mkf.u(iArr) || mkf.s(iArr)) {
            return this;
        }
        int[] iArr2 = new int[16];
        int[] iArr3 = new int[8];
        int[] iArr4 = new int[8];
        mkf.D(iArr, iArr2);
        skf.d(iArr2, iArr3);
        mkf.w(iArr3, iArr, iArr2);
        skf.d(iArr2, iArr3);
        skf.f(2, iArr3, iArr4, iArr2);
        mkf.w(iArr4, iArr3, iArr2);
        skf.d(iArr2, iArr4);
        skf.f(4, iArr4, iArr3, iArr2);
        mkf.w(iArr3, iArr4, iArr2);
        skf.d(iArr2, iArr3);
        skf.f(8, iArr3, iArr4, iArr2);
        mkf.w(iArr4, iArr3, iArr2);
        skf.d(iArr2, iArr4);
        skf.f(16, iArr4, iArr3, iArr2);
        mkf.w(iArr3, iArr4, iArr2);
        skf.d(iArr2, iArr3);
        skf.f(32, iArr3, iArr3, iArr2);
        mkf.w(iArr3, iArr, iArr2);
        skf.d(iArr2, iArr3);
        skf.f(96, iArr3, iArr3, iArr2);
        mkf.w(iArr3, iArr, iArr2);
        skf.d(iArr2, iArr3);
        skf.f(94, iArr3, iArr3, iArr2);
        mkf.D(iArr3, iArr2);
        skf.d(iArr2, iArr4);
        if (mkf.n(iArr, iArr4)) {
            return new cma(iArr3);
        }
        return null;
    }

    @Override // defpackage.zof
    public final zof M() {
        int[] iArr = new int[8];
        int[] iArr2 = new int[16];
        mkf.D(this.d, iArr2);
        skf.d(iArr2, iArr);
        return new cma(iArr);
    }

    @Override // defpackage.zof
    public final zof Q(zof zofVar) {
        int[] iArr = new int[8];
        skf.g(this.d, ((cma) zofVar).d, iArr);
        return new cma(iArr);
    }

    @Override // defpackage.zof
    public final boolean R() {
        return (this.d[0] & 1) == 1;
    }

    @Override // defpackage.zof
    public final BigInteger S() {
        return mkf.I(this.d);
    }

    @Override // defpackage.zof
    public final zof a(zof zofVar) {
        int[] iArr = new int[8];
        if (mkf.d(this.d, ((cma) zofVar).d, iArr) != 0 || (iArr[7] == -1 && mkf.r(iArr, skf.a))) {
            skf.a(iArr);
        }
        return new cma(iArr);
    }

    @Override // defpackage.zof
    public final zof c() {
        int[] iArr = new int[8];
        if (ukf.q(8, this.d, iArr) != 0 || (iArr[7] == -1 && mkf.r(iArr, skf.a))) {
            skf.a(iArr);
        }
        return new cma(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cma) {
            return mkf.n(this.d, ((cma) obj).d);
        }
        return false;
    }

    public final int hashCode() {
        return hrd.o(this.d, 8) ^ e.hashCode();
    }

    @Override // defpackage.zof
    public final zof m(zof zofVar) {
        int[] iArr = new int[8];
        ajf.b(skf.a, ((cma) zofVar).d, iArr);
        int[] iArr2 = new int[16];
        mkf.w(iArr, this.d, iArr2);
        skf.d(iArr2, iArr);
        return new cma(iArr);
    }

    @Override // defpackage.zof
    public final void q(byte[] bArr, int i) {
        for (int i2 = 7; i2 >= 0; i2--) {
            eof.b(bArr, this.d[i2], ((7 - i2) << 2) + i);
        }
    }

    @Override // defpackage.zof
    public final int r() {
        return 32;
    }

    @Override // defpackage.zof
    public final int s() {
        return 256;
    }

    @Override // defpackage.zof
    public final zof u() {
        int[] iArr = new int[8];
        ajf.b(skf.a, this.d, iArr);
        return new cma(iArr);
    }

    @Override // defpackage.zof
    public final boolean v() {
        return mkf.s(this.d);
    }

    @Override // defpackage.zof
    public final boolean y() {
        return mkf.u(this.d);
    }

    public cma(int[] iArr) {
        this.d = iArr;
    }
}
