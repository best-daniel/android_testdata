package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class eh4 {
    public static final yof[] g = new yof[0];
    public final hg4 a;
    public final yof b;
    public final yof c;
    public final yof[] d;
    public boolean e;
    public final /* synthetic */ int f;

    /* JADX WARN: Illegal instructions before constructor call */
    public eh4(hg4 hg4Var, yof yofVar, yof yofVar2, int i) {
        yof[] yofVarArr;
        this.f = i;
        int i2 = hg4Var == null ? 0 : hg4Var.f;
        if (i2 == 0 || i2 == 5) {
            yofVarArr = g;
        } else {
            yof yofVarF = hg4Var.f(eg4.b);
            if (i2 == 1 || i2 == 2) {
                yofVarArr = new yof[]{yofVarF};
            } else if (i2 == 3) {
                yofVarArr = new yof[]{yofVarF, yofVarF, yofVarF};
            } else if (i2 != 4) {
                if (i2 != 6) {
                    oq3.n("unknown coordinate system");
                    throw null;
                }
                yofVarArr = new yof[]{yofVarF};
            } else {
                yofVarArr = new yof[]{yofVarF, hg4Var.b};
            }
        }
        this(hg4Var, yofVar, yofVar2, yofVarArr);
    }

    public abstract eh4 a(eh4 eh4Var);

    /* JADX WARN: Code duplicated, block: B:72:0x00fa A[RETURN] */
    public final boolean b(eh4 eh4Var) {
        if (eh4Var != null) {
            hg4 hg4Var = eh4Var.a;
            hg4 hg4Var2 = this.a;
            boolean z = hg4Var2 == null;
            boolean z2 = hg4Var == null;
            boolean zF = f();
            boolean zF2 = eh4Var.f();
            if (zF || zF2) {
                if (zF && zF2 && (z || z2 || hg4Var2.e(hg4Var))) {
                    return true;
                }
            } else if (!z || !z2) {
                if (z) {
                    eh4Var = eh4Var.i();
                } else if (z2) {
                    this = i();
                } else if (hg4Var2.e(hg4Var)) {
                    eh4[] eh4VarArr = new eh4[2];
                    eh4VarArr[0] = this;
                    eh4VarArr[1] = hg4Var2.i(eh4Var);
                    for (int i = 0; i < 2; i++) {
                        eh4 eh4Var2 = eh4VarArr[i];
                        if (eh4Var2 != null && hg4Var2 != eh4Var2.a) {
                            oq3.n("'points' entries must be null or on this curve");
                            return false;
                        }
                    }
                    int i2 = hg4Var2.f;
                    if (i2 != 0 && i2 != 5) {
                        yof[] yofVarArr = new yof[2];
                        int[] iArr = new int[2];
                        int i3 = 0;
                        for (int i4 = 0; i4 < 2; i4++) {
                            eh4 eh4Var3 = eh4VarArr[i4];
                            if (eh4Var3 != null && !eh4Var3.g()) {
                                yofVarArr[i3] = eh4Var3.e();
                                iArr[i3] = i4;
                                i3++;
                            }
                        }
                        if (i3 != 0) {
                            yof[] yofVarArr2 = new yof[i3];
                            yofVarArr2[0] = yofVarArr[0];
                            int i5 = 0;
                            while (true) {
                                int i6 = i5 + 1;
                                if (i6 >= i3) {
                                    break;
                                }
                                yofVarArr2[i6] = yofVarArr2[i5].i(yofVarArr[i6]);
                                i5 = i6;
                            }
                            yof yofVarF = yofVarArr2[i5].f();
                            while (i5 > 0) {
                                int i7 = i5 - 1;
                                yof yofVar = yofVarArr[i5];
                                yofVarArr[i5] = yofVarArr2[i7].i(yofVarF);
                                yofVarF = yofVarF.i(yofVar);
                                i5 = i7;
                            }
                            yofVarArr[0] = yofVarF;
                            for (int i8 = 0; i8 < i3; i8++) {
                                int i9 = iArr[i8];
                                eh4VarArr[i9] = eh4VarArr[i9].j(yofVarArr[i8]);
                            }
                        }
                    }
                    this = eh4VarArr[0];
                    eh4Var = eh4VarArr[1];
                }
                if (!this.b.equals(eh4Var.b) && this.d().equals(eh4Var.d())) {
                    return true;
                }
            } else if (!this.b.equals(eh4Var.b)) {
            }
        }
        return false;
    }

    public final int c() {
        hg4 hg4Var = this.a;
        if (hg4Var == null) {
            return 0;
        }
        return hg4Var.f;
    }

    public yof d() {
        return this.c;
    }

    public yof e() {
        yof[] yofVarArr = this.d;
        if (yofVarArr.length <= 0) {
            return null;
        }
        return yofVarArr[0];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof eh4) {
            return b((eh4) obj);
        }
        return false;
    }

    public final boolean f() {
        if (this.b == null || this.c == null) {
            return true;
        }
        yof[] yofVarArr = this.d;
        return yofVarArr.length > 0 && yofVarArr[0].h();
    }

    public final boolean g() {
        int iC = c();
        return iC == 0 || iC == 5 || f() || this.d[0].g();
    }

    public abstract eh4 h();

    public final int hashCode() {
        hg4 hg4Var = this.a;
        int i = hg4Var == null ? 0 : ~hg4Var.hashCode();
        if (f()) {
            return i;
        }
        eh4 eh4VarI = i();
        return (eh4VarI.d().hashCode() * 257) ^ (i ^ (eh4VarI.b.hashCode() * 17));
    }

    public final eh4 i() {
        int iC;
        if (f() || (iC = c()) == 0 || iC == 5) {
            return this;
        }
        yof yofVarE = e();
        return yofVarE.g() ? this : j(yofVarE.f());
    }

    public final eh4 j(yof yofVar) {
        int iC = c();
        yof yofVar2 = this.c;
        yof yofVar3 = this.b;
        hg4 hg4Var = this.a;
        if (iC != 1) {
            if (iC == 2 || iC == 3 || iC == 4) {
                yof yofVarN = yofVar.n();
                return hg4Var.c(yofVar3.i(yofVarN), yofVar2.i(yofVarN.i(yofVar)), this.e);
            }
            if (iC != 6) {
                oq3.j("not a projective coordinate system");
                return null;
            }
        }
        return hg4Var.c(yofVar3.i(yofVar), yofVar2.i(yofVar), this.e);
    }

    public final boolean k() {
        hg4 hg4Var = this.a;
        BigInteger bigInteger = hg4Var.e;
        if (bigInteger != null && !bigInteger.equals(eg4.b)) {
            BigInteger bigIntegerAbs = bigInteger.abs();
            eh4 eh4VarH = hg4Var.h();
            int iBitLength = bigIntegerAbs.bitLength();
            if (iBitLength > 0) {
                if (bigIntegerAbs.testBit(0)) {
                    eh4VarH = this;
                }
                for (int i = 1; i < iBitLength; i++) {
                    this = this.m();
                    if (bigIntegerAbs.testBit(i)) {
                        eh4VarH = eh4VarH.a(this);
                    }
                }
            }
            if (bigInteger.signum() < 0) {
                eh4VarH = eh4VarH.h();
            }
            if (eh4VarH.f()) {
                return false;
            }
        }
        return true;
    }

    public final boolean l() {
        yof yofVarK;
        yof yofVarO;
        int i = this.f;
        hg4 hg4Var = this.a;
        yof yofVar = this.c;
        yof yofVar2 = this.b;
        yof[] yofVarArr = this.d;
        switch (i) {
            case 0:
                yof yofVarI = hg4Var.b;
                yof yofVarI2 = hg4Var.c;
                int i2 = hg4Var.f;
                if (i2 != 6) {
                    yof yofVarI3 = yofVar.a(yofVar2).i(yofVar);
                    if (i2 != 0) {
                        if (i2 != 1) {
                            oq3.j("unsupported coordinate system");
                            return false;
                        }
                        yof yofVar3 = yofVarArr[0];
                        if (!yofVar3.g()) {
                            yof yofVarI4 = yofVar3.i(yofVar3.n());
                            yofVarI3 = yofVarI3.i(yofVar3);
                            yofVarI = yofVarI.i(yofVar3);
                            yofVarI2 = yofVarI2.i(yofVarI4);
                        }
                    }
                    return yofVarI3.equals(yofVar2.a(yofVarI).i(yofVar2.n()).a(yofVarI2));
                }
                yof yofVar4 = yofVarArr[0];
                boolean zG = yofVar4.g();
                if (yofVar2.h()) {
                    yof yofVarN = yofVar.n();
                    if (!zG) {
                        yofVarI2 = yofVarI2.i(yofVar4.n());
                    }
                    return yofVarN.equals(yofVarI2);
                }
                yof yofVarN2 = yofVar2.n();
                if (zG) {
                    yofVarK = px3.n(yofVar, yofVar, yofVarI);
                    yofVarO = yofVarN2.n().a(yofVarI2);
                } else {
                    yof yofVarN3 = yofVar4.n();
                    yof yofVarN4 = yofVarN3.n();
                    yofVarK = yofVar.a(yofVar4).k(yofVar, yofVarI, yofVarN3);
                    yofVarO = yofVarN2.o(yofVarI2, yofVarN4);
                }
                return yofVarK.i(yofVarN2).equals(yofVarO);
            default:
                yof yofVarI5 = hg4Var.b;
                yof yofVarI6 = hg4Var.c;
                yof yofVarN5 = yofVar.n();
                int iC = c();
                if (iC != 0) {
                    if (iC == 1) {
                        yof yofVar5 = yofVarArr[0];
                        if (!yofVar5.g()) {
                            yof yofVarN6 = yofVar5.n();
                            yof yofVarI7 = yofVar5.i(yofVarN6);
                            yofVarN5 = yofVarN5.i(yofVar5);
                            yofVarI5 = yofVarI5.i(yofVarN6);
                            yofVarI6 = yofVarI6.i(yofVarI7);
                        }
                    } else {
                        if (iC != 2 && iC != 3 && iC != 4) {
                            oq3.j("unsupported coordinate system");
                            return false;
                        }
                        yof yofVar6 = yofVarArr[0];
                        if (!yofVar6.g()) {
                            yof yofVarN7 = yofVar6.n();
                            yof yofVarN8 = yofVarN7.n();
                            yof yofVarI8 = yofVarN7.i(yofVarN8);
                            yofVarI5 = yofVarI5.i(yofVarN8);
                            yofVarI6 = yofVarI6.i(yofVarI8);
                        }
                    }
                }
                return yofVarN5.equals(yofVar2.n().a(yofVarI5).i(yofVar2).a(yofVarI6));
        }
    }

    public abstract eh4 m();

    public final String toString() {
        if (f()) {
            return "INF";
        }
        StringBuffer stringBuffer = new StringBuffer("(");
        stringBuffer.append(this.b);
        stringBuffer.append(',');
        stringBuffer.append(this.c);
        int i = 0;
        while (true) {
            yof[] yofVarArr = this.d;
            if (i >= yofVarArr.length) {
                stringBuffer.append(')');
                return stringBuffer.toString();
            }
            stringBuffer.append(',');
            stringBuffer.append(yofVarArr[i]);
            i++;
        }
    }

    public eh4(hg4 hg4Var, yof yofVar, yof yofVar2, yof[] yofVarArr) {
        this.a = hg4Var;
        this.b = yofVar;
        this.c = yofVar2;
        this.d = yofVarArr;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eh4(hg4 hg4Var, yof yofVar, yof yofVar2, yof[] yofVarArr, int i) {
        this(hg4Var, yofVar, yofVar2, yofVarArr);
        this.f = i;
    }
}
