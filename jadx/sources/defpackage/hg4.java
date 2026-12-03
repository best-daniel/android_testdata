package defpackage;

import java.math.BigInteger;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hg4 {
    public final g05 a;
    public yof b;
    public yof c;
    public BigInteger d;
    public BigInteger e;
    public int f;
    public final /* synthetic */ int g;

    /* JADX WARN: Illegal instructions before constructor call */
    public hg4(int i, int i2, int i3, int i4) {
        sd5 sd5VarA;
        this.g = 0;
        if (i2 == 0) {
            oq3.n("k1 must be > 0");
            throw null;
        }
        if (i3 == 0) {
            if (i4 != 0) {
                oq3.n("k3 must be 0 if k2 == 0");
                throw null;
            }
            sd5VarA = i05.a(new int[]{0, i2, i});
        } else {
            if (i3 <= i2) {
                oq3.n("k2 must be > k1");
                throw null;
            }
            if (i4 <= i3) {
                oq3.n("k3 must be > k2");
                throw null;
            }
            sd5VarA = i05.a(new int[]{0, i2, i3, i4, i});
        }
        this(sd5VarA);
    }

    public abstract hg4 a();

    public eh4 b(BigInteger bigInteger, BigInteger bigInteger2, boolean z) {
        switch (this.g) {
            case 0:
                yof yofVarF = f(bigInteger);
                yof yofVarF2 = f(bigInteger2);
                int i = this.f;
                if (i == 5 || i == 6) {
                    if (!yofVarF.h()) {
                        yofVarF2 = yofVarF2.d(yofVarF).a(yofVarF);
                    } else if (!yofVarF2.n().equals(this.c)) {
                        g8a.b();
                        return null;
                    }
                }
                return c(yofVarF, yofVarF2, z);
            default:
                return c(f(bigInteger), f(bigInteger2), z);
        }
    }

    public abstract eh4 c(yof yofVar, yof yofVar2, boolean z);

    public final eh4 d(byte[] bArr) {
        eh4 eh4Var;
        eh4 eh4VarH;
        yof yofVarA;
        int iG = (g() + 7) / 8;
        byte b = bArr[0];
        eh4 eh4Var2 = null;
        if (b == 0) {
            eh4Var = null;
            if (bArr.length != 1) {
                oq3.n("Incorrect length for infinity encoding");
                return null;
            }
            eh4VarH = h();
        } else if (b == 2 || b == 3) {
            if (bArr.length != iG + 1) {
                oq3.n("Incorrect length for compressed encoding");
                return null;
            }
            int i = b & 1;
            BigInteger bigIntegerA = hs0.a(bArr, 1, iG);
            switch (this.g) {
                case 0:
                    yof yofVarF = f(bigIntegerA);
                    if (yofVarF.h()) {
                        yofVarA = this.c.m();
                        eh4Var = null;
                    } else {
                        yof yofVarA2 = yofVarF.n().f().i(this.c).a(this.b).a(yofVarF);
                        if (yofVarA2.h()) {
                            eh4Var = null;
                        } else {
                            yof yofVarF2 = f(eg4.a);
                            int iG2 = g();
                            Random random = new Random();
                            while (true) {
                                yof yofVarF3 = f(new BigInteger(iG2, random));
                                yof yofVarA3 = yofVarA2;
                                int i2 = 1;
                                yof yofVar = yofVarF2;
                                while (i2 < iG2) {
                                    yof yofVarN = yofVarA3.n();
                                    yof yofVarA4 = yofVar.n().a(yofVarN.i(yofVarF3));
                                    yofVarA3 = yofVarN.a(yofVarA2);
                                    i2++;
                                    yofVar = yofVarA4;
                                    eh4Var2 = eh4Var2;
                                }
                                eh4Var = eh4Var2;
                                if (yofVarA3.h()) {
                                    yof yofVar2 = yofVar;
                                    if (yofVar.n().a(yofVar2).h()) {
                                        eh4Var2 = eh4Var;
                                    } else {
                                        yofVarA2 = yofVar2;
                                    }
                                } else {
                                    yofVarA2 = eh4Var;
                                }
                            }
                        }
                        if (yofVarA2 != null) {
                            if (yofVarA2.q() != (i == 1)) {
                                yofVarA2 = yofVarA2.b();
                            }
                            int i3 = this.f;
                            yofVarA = (i3 == 5 || i3 == 6) ? yofVarA2.a(yofVarF) : yofVarA2.i(yofVarF);
                        } else {
                            yofVarA = eh4Var;
                        }
                    }
                    if (yofVarA == null) {
                        oq3.n("Invalid point compression");
                        eh4VarH = eh4Var;
                    } else {
                        eh4VarH = c(yofVarF, yofVarA, true);
                    }
                    break;
                default:
                    yof yofVarF4 = f(bigIntegerA);
                    yof yofVarM = yofVarF4.n().a(this.b).i(yofVarF4).a(this.c).m();
                    if (yofVarM != null) {
                        if (yofVarM.q() != (i == 1)) {
                            yofVarM = yofVarM.l();
                        }
                        eh4VarH = c(yofVarF4, yofVarM, true);
                    } else {
                        oq3.n("Invalid point compression");
                        eh4VarH = null;
                    }
                    eh4Var = null;
                    break;
            }
            if (!eh4VarH.k()) {
                oq3.n("Invalid point");
                return eh4Var;
            }
        } else {
            if (b != 4) {
                if (b != 6 && b != 7) {
                    rr3.h(Integer.toString(b, 16), "Invalid point encoding 0x");
                    return null;
                }
                if (bArr.length != (iG * 2) + 1) {
                    oq3.n("Incorrect length for hybrid encoding");
                    return null;
                }
                BigInteger bigIntegerA2 = hs0.a(bArr, 1, iG);
                BigInteger bigIntegerA3 = hs0.a(bArr, iG + 1, iG);
                if (bigIntegerA3.testBit(0) != (b == 7)) {
                    oq3.n("Inconsistent Y coordinate in hybrid encoding");
                    return null;
                }
                eh4VarH = b(bigIntegerA2, bigIntegerA3, false);
                if (!eh4VarH.f() && eh4VarH.a != null && (!eh4VarH.l() || !eh4VarH.k())) {
                    oq3.n("Invalid point coordinates");
                    return null;
                }
            } else {
                if (bArr.length != (iG * 2) + 1) {
                    oq3.n("Incorrect length for uncompressed encoding");
                    return null;
                }
                eh4VarH = b(hs0.a(bArr, 1, iG), hs0.a(bArr, iG + 1, iG), false);
                if (!eh4VarH.f() && eh4VarH.a != null && (!eh4VarH.l() || !eh4VarH.k())) {
                    oq3.n("Invalid point coordinates");
                    return null;
                }
            }
            eh4Var = null;
        }
        if (b == 0 || !eh4VarH.f()) {
            return eh4VarH;
        }
        oq3.n("Invalid infinity encoding");
        return eh4Var;
    }

    public final boolean e(hg4 hg4Var) {
        if (this != hg4Var) {
            return hg4Var != null && this.a.equals(hg4Var.a) && this.b.r().equals(hg4Var.b.r()) && this.c.r().equals(hg4Var.c.r());
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof hg4) && e((hg4) obj);
        }
        return true;
    }

    public abstract yof f(BigInteger bigInteger);

    public abstract int g();

    public abstract eh4 h();

    public final int hashCode() {
        return Integer.rotateLeft(this.c.r().hashCode(), 16) ^ (this.a.hashCode() ^ Integer.rotateLeft(this.b.r().hashCode(), 8));
    }

    public eh4 i(eh4 eh4Var) {
        if (this == eh4Var.a) {
            return eh4Var;
        }
        if (eh4Var.f()) {
            return h();
        }
        eh4 eh4VarI = eh4Var.i();
        eh4 eh4VarB = b(eh4VarI.b.r(), eh4VarI.d().r(), eh4VarI.e);
        if (eh4VarB.f() || eh4VarB.a == null) {
            return eh4VarB;
        }
        if (eh4VarB.l() && eh4VarB.k()) {
            return eh4VarB;
        }
        oq3.n("Invalid point coordinates");
        return null;
    }

    public abstract boolean j(int i);

    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    /* JADX WARN: Illegal instructions before constructor call */
    public hg4(BigInteger bigInteger) {
        i99 i99Var;
        this.g = 1;
        i99 i99Var2 = i05.a;
        int iBitLength = bigInteger.bitLength();
        if (bigInteger.signum() > 0 && iBitLength >= 2) {
            if (iBitLength < 3) {
                int iIntValue = bigInteger.intValue();
                if (iIntValue == 2) {
                    i99Var = i05.a;
                } else if (iIntValue == 3) {
                    i99Var = i05.b;
                } else {
                    i99Var = new i99(bigInteger);
                }
            } else {
                i99Var = new i99(bigInteger);
            }
            this(i99Var);
            return;
        }
        oq3.n("'characteristic' must be >= 2");
        throw null;
    }

    public hg4(g05 g05Var) {
        this.f = 0;
        this.a = g05Var;
    }
}
