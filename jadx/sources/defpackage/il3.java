package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class il3 extends sg4 {
    public static final BigInteger e = mkf.I(twe.b);
    public static final int[] f = {1242472624, -991028441, -1389370248, 792926214, 1039914919, 726466713, 1338105611, 730014848};
    public int[] d;

    public il3(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(e) >= 0) {
            oq3.n("x value invalid for Curve25519FieldElement");
            throw null;
        }
        int[] iArrQ = mkf.q(bigInteger);
        while (true) {
            int[] iArr = twe.b;
            if (!mkf.r(iArrQ, iArr)) {
                this.d = iArrQ;
                return;
            }
            mkf.G(iArr, iArrQ);
        }
    }

    @Override // defpackage.zof
    public final zof B(zof zofVar) {
        int[] iArr = new int[8];
        twe.f(this.d, ((il3) zofVar).d, iArr);
        return new il3(iArr);
    }

    @Override // defpackage.zof
    public final zof E() {
        int[] iArr = new int[8];
        int[] iArr2 = this.d;
        int iK = ukf.k(iArr2, 8);
        int[] iArr3 = twe.b;
        if (iK != 0) {
            mkf.E(iArr3, iArr3, iArr);
        } else {
            mkf.E(iArr3, iArr2, iArr);
        }
        return new il3(iArr);
    }

    @Override // defpackage.zof
    public final zof L() {
        int[] iArr = this.d;
        if (mkf.u(iArr) || mkf.s(iArr)) {
            return this;
        }
        int[] iArr2 = new int[8];
        twe.i(iArr, iArr2);
        twe.f(iArr2, iArr, iArr2);
        twe.i(iArr2, iArr2);
        twe.f(iArr2, iArr, iArr2);
        int[] iArr3 = new int[8];
        twe.i(iArr2, iArr3);
        twe.f(iArr3, iArr, iArr3);
        int[] iArr4 = new int[8];
        twe.j(3, iArr3, iArr4);
        twe.f(iArr4, iArr2, iArr4);
        twe.j(4, iArr4, iArr2);
        twe.f(iArr2, iArr3, iArr2);
        twe.j(4, iArr2, iArr4);
        twe.f(iArr4, iArr3, iArr4);
        twe.j(15, iArr4, iArr3);
        twe.f(iArr3, iArr4, iArr3);
        twe.j(30, iArr3, iArr4);
        twe.f(iArr4, iArr3, iArr4);
        twe.j(60, iArr4, iArr3);
        twe.f(iArr3, iArr4, iArr3);
        twe.j(11, iArr3, iArr4);
        twe.f(iArr4, iArr2, iArr4);
        twe.j(120, iArr4, iArr2);
        twe.f(iArr2, iArr3, iArr2);
        twe.i(iArr2, iArr2);
        twe.i(iArr2, iArr3);
        if (mkf.n(iArr, iArr3)) {
            return new il3(iArr2);
        }
        twe.f(iArr2, f, iArr2);
        twe.i(iArr2, iArr3);
        if (mkf.n(iArr, iArr3)) {
            return new il3(iArr2);
        }
        return null;
    }

    @Override // defpackage.zof
    public final zof M() {
        int[] iArr = new int[8];
        twe.i(this.d, iArr);
        return new il3(iArr);
    }

    @Override // defpackage.zof
    public final zof Q(zof zofVar) {
        int[] iArr = new int[8];
        twe.l(this.d, ((il3) zofVar).d, iArr);
        return new il3(iArr);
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
        mkf.d(this.d, ((il3) zofVar).d, iArr);
        if (mkf.r(iArr, twe.b)) {
            twe.k(iArr);
        }
        return new il3(iArr);
    }

    @Override // defpackage.zof
    public final zof c() {
        int[] iArr = new int[8];
        ukf.q(8, this.d, iArr);
        if (mkf.r(iArr, twe.b)) {
            twe.k(iArr);
        }
        return new il3(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof il3) {
            return mkf.n(this.d, ((il3) obj).d);
        }
        return false;
    }

    public final int hashCode() {
        return hrd.o(this.d, 8) ^ e.hashCode();
    }

    @Override // defpackage.zof
    public final zof m(zof zofVar) {
        int[] iArr = new int[8];
        ajf.b(twe.b, ((il3) zofVar).d, iArr);
        twe.f(iArr, this.d, iArr);
        return new il3(iArr);
    }

    @Override // defpackage.zof
    public final int s() {
        return e.bitLength();
    }

    @Override // defpackage.zof
    public final zof u() {
        int[] iArr = new int[8];
        ajf.b(twe.b, this.d, iArr);
        return new il3(iArr);
    }

    @Override // defpackage.zof
    public final boolean v() {
        return mkf.s(this.d);
    }

    @Override // defpackage.zof
    public final boolean y() {
        return mkf.u(this.d);
    }

    public il3(int[] iArr) {
        this.d = iArr;
    }
}
