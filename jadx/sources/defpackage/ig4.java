package defpackage;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ig4 extends pg4 {
    public BigInteger[] i;

    /* JADX WARN: Illegal instructions before constructor call */
    public ig4(int i, int i2, int i3, int i4) {
        if (i > ld9.a(1142, "org.bouncycastle.ec.max_f2m_field_size")) {
            oq3.n(oe9.j(i, "field size out of range: "));
            throw null;
        }
        int[] iArr = (i3 | i4) == 0 ? new int[]{0, i2, i} : new int[]{0, i2, i3, i4, i};
        j99 j99Var = j05.a;
        if (iArr[0] != 0) {
            oq3.n("Irreducible polynomials in GF(2) must have constant term");
            throw null;
        }
        for (int i5 = 1; i5 < iArr.length; i5++) {
            if (iArr[i5] <= iArr[i5 - 1]) {
                oq3.n("Polynomial exponents must be monotonically increasing");
                throw null;
            }
        }
        super(new td5(j05.a, new yb5(iArr)));
        this.i = null;
        if (ld9.c("org.bouncycastle.ec.disable")) {
            g8a.r("F2M disabled by \"org.bouncycastle.ec.disable\"");
            throw null;
        }
        if (ld9.c("org.bouncycastle.ec.disable_f2m")) {
            g8a.r("F2M disabled by \"org.bouncycastle.ec.disable_f2m\"");
            throw null;
        }
    }

    @Override // defpackage.pg4
    public final hh4 d(BigInteger bigInteger, BigInteger bigInteger2) {
        zof zofVarJ = j(bigInteger);
        zof zofVarJ2 = j(bigInteger2);
        int i = this.f;
        if (i == 5 || i == 6) {
            if (!zofVarJ.y()) {
                zofVarJ2 = zofVarJ2.m(zofVarJ).a(zofVarJ);
            } else if (!zofVarJ2.M().equals(this.c)) {
                g8a.b();
                return null;
            }
        }
        return e(zofVarJ, zofVarJ2);
    }

    @Override // defpackage.pg4
    public final hh4 h(int i, BigInteger bigInteger) {
        zof zofVarA;
        zof zofVarJ = j(bigInteger);
        if (zofVarJ.y()) {
            zofVarA = this.c.L();
        } else {
            zof zofVarV = v(zofVarJ.M().u().B(this.c).a(this.b).a(zofVarJ));
            if (zofVarV != null) {
                if (zofVarV.R() != (i == 1)) {
                    zofVarV = zofVarV.c();
                }
                int i2 = this.f;
                zofVarA = (i2 == 5 || i2 == 6) ? zofVarV.a(zofVarJ) : zofVarV.B(zofVarJ);
            } else {
                zofVarA = null;
            }
        }
        if (zofVarA != null) {
            return e(zofVarJ, zofVarA);
        }
        oq3.n("Invalid point compression");
        return null;
    }

    @Override // defpackage.pg4
    public final boolean o(BigInteger bigInteger) {
        return bigInteger != null && bigInteger.signum() >= 0 && bigInteger.bitLength() <= l();
    }

    @Override // defpackage.pg4
    public final zof r(SecureRandom secureRandom) {
        BigInteger bigIntegerA;
        BigInteger bigIntegerA2;
        int iL = l();
        do {
            bigIntegerA = is0.a(iL, secureRandom);
        } while (bigIntegerA.signum() <= 0);
        zof zofVarJ = j(bigIntegerA);
        do {
            bigIntegerA2 = is0.a(iL, secureRandom);
        } while (bigIntegerA2.signum() <= 0);
        return zofVarJ.B(j(bigIntegerA2));
    }

    public boolean u() {
        if (this.d == null || this.e == null || !this.c.v()) {
            return false;
        }
        return this.b.y() || this.b.v();
    }

    public final zof v(zof zofVar) {
        zof zofVarA;
        rg4 rg4Var = (rg4) zofVar;
        boolean zD0 = rg4Var.d0();
        if (zD0 && rg4Var.e0() != 0) {
            return null;
        }
        int iL = l();
        if ((iL & 1) != 0) {
            zof zofVarC0 = rg4Var.c0();
            if (zD0 || zofVarC0.M().a(zofVarC0).a(zofVar).y()) {
                return zofVarC0;
            }
            return null;
        }
        if (zofVar.y()) {
            return zofVar;
        }
        zof zofVarJ = j(fg4.t);
        Random random = new Random();
        do {
            zof zofVarJ2 = j(new BigInteger(iL, random));
            zof zofVarA2 = zofVar;
            zofVarA = zofVarJ;
            for (int i = 1; i < iL; i++) {
                zof zofVarM = zofVarA2.M();
                zofVarA = zofVarA.M().a(zofVarM.B(zofVarJ2));
                zofVarA2 = zofVarM.a(zofVar);
            }
            if (!zofVarA2.y()) {
                return null;
            }
        } while (zofVarA.M().a(zofVarA).y());
        return zofVarA;
    }
}
