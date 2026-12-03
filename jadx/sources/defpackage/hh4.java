package defpackage;

import java.math.BigInteger;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class hh4 {
    public static final zof[] f = new zof[0];
    public final pg4 a;
    public final zof b;
    public final zof c;
    public final zof[] d;
    public Hashtable e;

    /* JADX WARN: Illegal instructions before constructor call */
    public hh4(pg4 pg4Var, zof zofVar, zof zofVar2) {
        zof[] zofVarArr;
        int i = pg4Var == null ? 0 : pg4Var.f;
        if (i == 0 || i == 5) {
            zofVarArr = f;
        } else {
            zof zofVarJ = pg4Var.j(fg4.u);
            if (i == 1 || i == 2) {
                zofVarArr = new zof[]{zofVarJ};
            } else if (i == 3) {
                zofVarArr = new zof[]{zofVarJ, zofVarJ, zofVarJ};
            } else if (i != 4) {
                if (i != 6) {
                    oq3.n("unknown coordinate system");
                    throw null;
                }
                zofVarArr = new zof[]{zofVarJ};
            } else {
                zofVarArr = new zof[]{zofVarJ, pg4Var.b};
            }
        }
        this(pg4Var, zofVar, zofVar2, zofVarArr);
    }

    public abstract hh4 a(hh4 hh4Var);

    public final void b() {
        if (j()) {
            return;
        }
        oq3.j("point not in normal form");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0076 A[RETURN] */
    public final boolean c(hh4 hh4Var) {
        if (hh4Var != null) {
            pg4 pg4Var = hh4Var.a;
            pg4 pg4Var2 = this.a;
            boolean z = pg4Var2 == null;
            boolean z2 = pg4Var == null;
            boolean zI = i();
            boolean zI2 = hh4Var.i();
            if (zI || zI2) {
                if (zI && zI2 && (z || z2 || pg4Var2.i(pg4Var))) {
                    return true;
                }
            } else if (!z || !z2) {
                if (z) {
                    hh4Var = hh4Var.l();
                } else if (z2) {
                    this = l();
                } else if (pg4Var2.i(pg4Var)) {
                    hh4[] hh4VarArr = {this, pg4Var2.n(hh4Var)};
                    pg4Var2.p(hh4VarArr, 0, 2, null);
                    hh4 hh4Var2 = hh4VarArr[0];
                    hh4Var = hh4VarArr[1];
                    this = hh4Var2;
                }
                if (!this.b.equals(hh4Var.b) && this.f().equals(hh4Var.f())) {
                    return true;
                }
            } else if (!this.b.equals(hh4Var.b)) {
            }
        }
        return false;
    }

    public final int d() {
        pg4 pg4Var = this.a;
        if (pg4Var == null) {
            return 0;
        }
        return pg4Var.f;
    }

    public final byte[] e() {
        int iR;
        if (i()) {
            return new byte[1];
        }
        if (i()) {
            iR = 1;
        } else {
            iR = f().r() + this.b.r() + 1;
        }
        byte[] bArr = new byte[iR];
        if (i()) {
            bArr[0] = 0;
            return bArr;
        }
        hh4 hh4VarL = l();
        zof zofVar = hh4VarL.b;
        zof zofVarF = hh4VarL.f();
        bArr[0] = 4;
        zofVar.q(bArr, 1);
        zofVarF.q(bArr, zofVar.r() + 1);
        return bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hh4) {
            return c((hh4) obj);
        }
        return false;
    }

    public zof f() {
        return this.c;
    }

    public zof g() {
        zof[] zofVarArr = this.d;
        if (zofVarArr.length <= 0) {
            return null;
        }
        return zofVarArr[0];
    }

    public final boolean h(boolean z, boolean z2) {
        if (i()) {
            return true;
        }
        dh4 dh4Var = new dh4();
        dh4Var.a = z;
        dh4Var.b = z2;
        dh4Var.c = this;
        return !((nnc) this.a.q(this, "bc_validity", dh4Var)).a;
    }

    public final int hashCode() {
        pg4 pg4Var = this.a;
        int i = pg4Var == null ? 0 : ~pg4Var.hashCode();
        if (i()) {
            return i;
        }
        hh4 hh4VarL = l();
        return (hh4VarL.f().hashCode() * 257) ^ (i ^ (hh4VarL.b.hashCode() * 17));
    }

    public final boolean i() {
        if (this.b == null || this.c == null) {
            return true;
        }
        zof[] zofVarArr = this.d;
        return zofVarArr.length > 0 && zofVarArr[0].y();
    }

    public final boolean j() {
        int iD = d();
        return iD == 0 || iD == 5 || i() || this.d[0].v();
    }

    public abstract hh4 k();

    public final hh4 l() {
        int iD;
        if (i() || (iD = d()) == 0 || iD == 5) {
            return this;
        }
        zof zofVarG = g();
        if (zofVarG.v()) {
            return this;
        }
        pg4 pg4Var = this.a;
        if (pg4Var != null) {
            zof zofVarR = pg4Var.r(tk3.b());
            return m(zofVarG.B(zofVarR).u().B(zofVarR));
        }
        oq3.j("Detached points must be in affine coordinates");
        return null;
    }

    public final hh4 m(zof zofVar) {
        int iD = d();
        zof zofVar2 = this.c;
        zof zofVar3 = this.b;
        pg4 pg4Var = this.a;
        if (iD != 1) {
            if (iD == 2 || iD == 3 || iD == 4) {
                zof zofVarM = zofVar.M();
                return pg4Var.e(zofVar3.B(zofVarM), zofVar2.B(zofVarM.B(zofVar)));
            }
            if (iD != 6) {
                oq3.j("not a projective coordinate system");
                return null;
            }
        }
        return pg4Var.e(zofVar3.B(zofVar), zofVar2.B(zofVar));
    }

    public abstract boolean n();

    public boolean o() {
        BigInteger bigInteger;
        BigInteger bigInteger2 = fg4.u;
        pg4 pg4Var = this.a;
        if (!bigInteger2.equals(pg4Var.e) && (bigInteger = pg4Var.d) != null) {
            BigInteger bigIntegerAbs = bigInteger.abs();
            hh4 hh4VarM = pg4Var.m();
            int iBitLength = bigIntegerAbs.bitLength();
            if (iBitLength > 0) {
                if (bigIntegerAbs.testBit(0)) {
                    hh4VarM = this;
                }
                for (int i = 1; i < iBitLength; i++) {
                    this = this.u();
                    if (bigIntegerAbs.testBit(i)) {
                        hh4VarM = hh4VarM.a(this);
                    }
                }
            }
            if (bigInteger.signum() < 0) {
                hh4VarM = hh4VarM.k();
            }
            if (!hh4VarM.i()) {
                return false;
            }
        }
        return true;
    }

    public hh4 p(zof zofVar) {
        if (i()) {
            return this;
        }
        return this.a.f(this.b.B(zofVar), this.c, this.d);
    }

    public hh4 q(zof zofVar) {
        if (i()) {
            return this;
        }
        return this.a.f(this.b, this.c.B(zofVar), this.d);
    }

    public abstract hh4 r(hh4 hh4Var);

    public hh4 s() {
        return v(this);
    }

    public hh4 t(int i) {
        if (i < 0) {
            oq3.n("'e' cannot be negative");
            return null;
        }
        while (true) {
            i--;
            if (i < 0) {
                return this;
            }
            this = this.u();
        }
    }

    public final String toString() {
        if (i()) {
            return "INF";
        }
        StringBuilder sb = new StringBuilder("(");
        sb.append(this.b);
        sb.append(',');
        sb.append(this.c);
        int i = 0;
        while (true) {
            zof[] zofVarArr = this.d;
            if (i >= zofVarArr.length) {
                sb.append(')');
                return sb.toString();
            }
            sb.append(',');
            sb.append(zofVarArr[i]);
            i++;
        }
    }

    public abstract hh4 u();

    public abstract hh4 v(hh4 hh4Var);

    public hh4(pg4 pg4Var, zof zofVar, zof zofVar2, zof[] zofVarArr) {
        this.e = null;
        this.a = pg4Var;
        this.b = zofVar;
        this.c = zofVar2;
        this.d = zofVarArr;
    }
}
