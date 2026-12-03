package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class gh4 extends hh4 {
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gh4(pg4 pg4Var, zof zofVar, zof zofVar2, int i) {
        super(pg4Var, zofVar, zofVar2);
        this.g = i;
    }

    private final hh4 A(hh4 hh4Var) {
        long[] jArr;
        long[] jArr2;
        long[] jArr3;
        tna tnaVar;
        tna tnaVar2;
        tna tnaVar3;
        if (i()) {
            return hh4Var;
        }
        if (hh4Var.i()) {
            return this;
        }
        tna tnaVar4 = (tna) this.b;
        tna tnaVar5 = (tna) hh4Var.b;
        boolean zD = tkf.d(tnaVar4.d);
        pg4 pg4Var = this.a;
        if (zD) {
            return tkf.d(tnaVar5.d) ? pg4Var.m() : hh4Var.a(this);
        }
        tna tnaVar6 = (tna) this.c;
        tna tnaVar7 = (tna) this.d[0];
        tna tnaVar8 = (tna) hh4Var.c;
        tna tnaVar9 = (tna) hh4Var.g();
        long[] jArr4 = new long[9];
        long[] jArr5 = new long[9];
        long[] jArr6 = new long[9];
        long[] jArr7 = new long[9];
        boolean zV = tnaVar7.v();
        long[] jArr8 = tnaVar7.d;
        long[] jArrN = zV ? null : qlf.n(jArr8);
        if (jArrN == null) {
            jArr2 = tnaVar5.d;
            jArr = tnaVar8.d;
        } else {
            qlf.m(tnaVar5.d, jArrN, jArr5);
            qlf.m(tnaVar8.d, jArrN, jArr7);
            jArr = jArr7;
            jArr2 = jArr5;
        }
        long[] jArrN2 = tnaVar9.v() ? null : qlf.n(tnaVar9.d);
        long[] jArr9 = tnaVar4.d;
        if (jArrN2 == null) {
            jArr3 = tnaVar6.d;
        } else {
            qlf.m(jArr9, jArrN2, jArr4);
            qlf.m(tnaVar6.d, jArrN2, jArr6);
            jArr9 = jArr4;
            jArr3 = jArr6;
        }
        qlf.a(jArr3, jArr, jArr6);
        qlf.a(jArr9, jArr2, jArr7);
        if (tkf.d(jArr7)) {
            return tkf.d(jArr6) ? u() : pg4Var.m();
        }
        boolean zD2 = tkf.d(tnaVar5.d);
        int i = 17;
        if (zD2) {
            hh4 hh4VarL = l();
            tna tnaVar10 = (tna) hh4VarL.b;
            zof zofVarF = hh4VarL.f();
            zof zofVarM = zofVarF.a(tnaVar8).m(tnaVar10);
            tna tnaVar11 = (tna) zofVarM.M().a(zofVarM).a(tnaVar10);
            if (tkf.d(tnaVar11.d)) {
                return new gh4(pg4Var, tnaVar11, pg4Var.c, i);
            }
            tnaVar = (tna) zofVarM.B(tnaVar10.a(tnaVar11)).a(tnaVar11).a(zofVarF).m(tnaVar11).a(tnaVar11);
            tnaVar3 = (tna) pg4Var.j(fg4.u);
            tnaVar2 = tnaVar11;
        } else {
            qlf.p(jArr7, jArr7);
            long[] jArrN3 = qlf.n(jArr6);
            qlf.m(jArr9, jArrN3, jArr4);
            qlf.m(jArr2, jArrN3, jArr5);
            tna tnaVar12 = new tna(jArr4);
            qlf.k(jArr4, jArr5, jArr4);
            if (tkf.d(jArr4)) {
                return new gh4(pg4Var, tnaVar12, pg4Var.c, i);
            }
            tna tnaVar13 = new tna(jArr6);
            qlf.m(jArr7, jArrN3, jArr6);
            if (jArrN2 != null) {
                qlf.m(jArr6, jArrN2, jArr6);
            }
            long[] jArr10 = new long[18];
            qlf.a(jArr5, jArr7, jArr7);
            long[] jArr11 = new long[18];
            qlf.i(jArr7, jArr11);
            qlf.d(jArr10, jArr11, jArr10);
            qlf.a(tnaVar6.d, jArr8, jArr7);
            qlf.l(jArr7, jArr6, jArr10);
            tnaVar = new tna(jArr7);
            qlf.o(jArr10, jArr7);
            if (jArrN != null) {
                qlf.m(jArr6, jArrN, jArr6);
            }
            tnaVar2 = tnaVar12;
            tnaVar3 = tnaVar13;
        }
        return new gh4(pg4Var, tnaVar2, tnaVar, new zof[]{tnaVar3}, 17);
    }

    private final hh4 w(hh4 hh4Var) {
        zof zofVarB;
        zof zofVarB2;
        zof zofVarB3;
        zof zofVarB4;
        zof zofVar;
        zof zofVar2;
        if (i()) {
            return hh4Var;
        }
        if (hh4Var.i()) {
            return this;
        }
        zof zofVar3 = hh4Var.b;
        zof zofVarB5 = this.b;
        boolean zY = zofVarB5.y();
        pg4 pg4Var = this.a;
        if (zY) {
            return zofVar3.y() ? pg4Var.m() : hh4Var.a(this);
        }
        zof zofVar4 = this.d[0];
        zof zofVar5 = hh4Var.c;
        zof zofVarG = hh4Var.g();
        boolean zV = zofVar4.v();
        if (zV) {
            zofVarB = zofVar3;
            zofVarB2 = zofVar5;
        } else {
            zofVarB = zofVar3.B(zofVar4);
            zofVarB2 = zofVar5.B(zofVar4);
        }
        boolean zV2 = zofVarG.v();
        zof zofVar6 = this.c;
        if (zV2) {
            zofVarB3 = zofVar6;
        } else {
            zofVarB5 = zofVarB5.B(zofVarG);
            zofVarB3 = zofVar6.B(zofVarG);
        }
        zof zofVarA = zofVarB3.a(zofVarB2);
        zof zofVarA2 = zofVarB5.a(zofVarB);
        if (zofVarA2.y()) {
            return zofVarA.y() ? u() : pg4Var.m();
        }
        int i = 13;
        if (zofVar3.y()) {
            hh4 hh4VarL = l();
            zof zofVar7 = hh4VarL.b;
            zof zofVarF = hh4VarL.f();
            zof zofVarM = zofVarF.a(zofVar5).m(zofVar7);
            zof zofVarO = px3.o(zofVarM, zofVarM, zofVar7);
            if (zofVarO.y()) {
                return new gh4(pg4Var, zofVarO, pg4Var.c, i);
            }
            zof zofVarA3 = zofVarM.B(zofVar7.a(zofVarO)).a(zofVarO).a(zofVarF).m(zofVarO).a(zofVarO);
            zofVarB4 = pg4Var.j(fg4.u);
            zofVar = zofVarA3;
            zofVar2 = zofVarO;
        } else {
            zof zofVarM2 = zofVarA2.M();
            zof zofVarB6 = zofVarA.B(zofVarB5);
            zof zofVarB7 = zofVarA.B(zofVarB);
            zof zofVarB8 = zofVarB6.B(zofVarB7);
            if (zofVarB8.y()) {
                return new gh4(pg4Var, zofVarB8, pg4Var.c, i);
            }
            zof zofVarB9 = zofVarA.B(zofVarM2);
            zofVarB4 = !zV2 ? zofVarB9.B(zofVarG) : zofVarB9;
            zof zofVarN = zofVarB7.a(zofVarM2).N(zofVarB4, zofVar6.a(zofVar4));
            if (!zV) {
                zofVarB4 = zofVarB4.B(zofVar4);
            }
            zofVar = zofVarN;
            zofVar2 = zofVarB8;
        }
        return new gh4(pg4Var, zofVar2, zofVar, new zof[]{zofVarB4}, 13);
    }

    private final hh4 x(hh4 hh4Var) {
        zof zofVarB;
        zof zofVarB2;
        zof zofVarB3;
        zof zofVarB4;
        zof zofVar;
        zof zofVar2;
        if (i()) {
            return hh4Var;
        }
        if (hh4Var.i()) {
            return this;
        }
        zof zofVar3 = hh4Var.b;
        zof zofVarB5 = this.b;
        boolean zY = zofVarB5.y();
        pg4 pg4Var = this.a;
        if (zY) {
            return zofVar3.y() ? pg4Var.m() : hh4Var.a(this);
        }
        zof zofVar4 = this.d[0];
        zof zofVar5 = hh4Var.c;
        zof zofVarG = hh4Var.g();
        boolean zV = zofVar4.v();
        if (zV) {
            zofVarB = zofVar3;
            zofVarB2 = zofVar5;
        } else {
            zofVarB = zofVar3.B(zofVar4);
            zofVarB2 = zofVar5.B(zofVar4);
        }
        boolean zV2 = zofVarG.v();
        zof zofVar6 = this.c;
        if (zV2) {
            zofVarB3 = zofVar6;
        } else {
            zofVarB5 = zofVarB5.B(zofVarG);
            zofVarB3 = zofVar6.B(zofVarG);
        }
        zof zofVarA = zofVarB3.a(zofVarB2);
        zof zofVarA2 = zofVarB5.a(zofVarB);
        if (zofVarA2.y()) {
            return zofVarA.y() ? u() : pg4Var.m();
        }
        int i = 14;
        if (zofVar3.y()) {
            hh4 hh4VarL = l();
            zof zofVar7 = hh4VarL.b;
            zof zofVarF = hh4VarL.f();
            zof zofVarM = zofVarF.a(zofVar5).m(zofVar7);
            zof zofVarC = zofVarM.M().a(zofVarM).a(zofVar7).c();
            if (zofVarC.y()) {
                return new gh4(pg4Var, zofVarC, pg4Var.c.L(), i);
            }
            zof zofVarA3 = zofVarM.B(zofVar7.a(zofVarC)).a(zofVarC).a(zofVarF).m(zofVarC).a(zofVarC);
            zofVarB4 = pg4Var.j(fg4.u);
            zofVar = zofVarA3;
            zofVar2 = zofVarC;
        } else {
            zof zofVarM2 = zofVarA2.M();
            zof zofVarB6 = zofVarA.B(zofVarB5);
            zof zofVarB7 = zofVarA.B(zofVarB);
            zof zofVarB8 = zofVarB6.B(zofVarB7);
            if (zofVarB8.y()) {
                return new gh4(pg4Var, zofVarB8, pg4Var.c.L(), i);
            }
            zof zofVarB9 = zofVarA.B(zofVarM2);
            zofVarB4 = !zV2 ? zofVarB9.B(zofVarG) : zofVarB9;
            zof zofVarN = zofVarB7.a(zofVarM2).N(zofVarB4, zofVar6.a(zofVar4));
            if (!zV) {
                zofVarB4 = zofVarB4.B(zofVar4);
            }
            zofVar = zofVarN;
            zofVar2 = zofVarB8;
        }
        return new gh4(pg4Var, zofVar2, zofVar, new zof[]{zofVarB4}, 14);
    }

    private final hh4 y(hh4 hh4Var) {
        zof zofVarB;
        zof zofVarB2;
        zof zofVarB3;
        zof zofVarB4;
        zof zofVar;
        zof zofVar2;
        if (i()) {
            return hh4Var;
        }
        if (hh4Var.i()) {
            return this;
        }
        zof zofVar3 = hh4Var.b;
        zof zofVarB5 = this.b;
        boolean zY = zofVarB5.y();
        pg4 pg4Var = this.a;
        if (zY) {
            return zofVar3.y() ? pg4Var.m() : hh4Var.a(this);
        }
        zof zofVar4 = this.d[0];
        zof zofVar5 = hh4Var.c;
        zof zofVarG = hh4Var.g();
        boolean zV = zofVar4.v();
        if (zV) {
            zofVarB = zofVar3;
            zofVarB2 = zofVar5;
        } else {
            zofVarB = zofVar3.B(zofVar4);
            zofVarB2 = zofVar5.B(zofVar4);
        }
        boolean zV2 = zofVarG.v();
        zof zofVar6 = this.c;
        if (zV2) {
            zofVarB3 = zofVar6;
        } else {
            zofVarB5 = zofVarB5.B(zofVarG);
            zofVarB3 = zofVar6.B(zofVarG);
        }
        zof zofVarA = zofVarB3.a(zofVarB2);
        zof zofVarA2 = zofVarB5.a(zofVarB);
        if (zofVarA2.y()) {
            return zofVarA.y() ? u() : pg4Var.m();
        }
        int i = 15;
        if (zofVar3.y()) {
            hh4 hh4VarL = l();
            zof zofVar7 = hh4VarL.b;
            zof zofVarF = hh4VarL.f();
            zof zofVarM = zofVarF.a(zofVar5).m(zofVar7);
            zof zofVarO = px3.o(zofVarM, zofVarM, zofVar7);
            if (zofVarO.y()) {
                return new gh4(pg4Var, zofVarO, pg4Var.c, i);
            }
            zof zofVarA3 = zofVarM.B(zofVar7.a(zofVarO)).a(zofVarO).a(zofVarF).m(zofVarO).a(zofVarO);
            zofVarB4 = pg4Var.j(fg4.u);
            zofVar = zofVarA3;
            zofVar2 = zofVarO;
        } else {
            zof zofVarM2 = zofVarA2.M();
            zof zofVarB6 = zofVarA.B(zofVarB5);
            zof zofVarB7 = zofVarA.B(zofVarB);
            zof zofVarB8 = zofVarB6.B(zofVarB7);
            if (zofVarB8.y()) {
                return new gh4(pg4Var, zofVarB8, pg4Var.c, i);
            }
            zof zofVarB9 = zofVarA.B(zofVarM2);
            zofVarB4 = !zV2 ? zofVarB9.B(zofVarG) : zofVarB9;
            zof zofVarN = zofVarB7.a(zofVarM2).N(zofVarB4, zofVar6.a(zofVar4));
            if (!zV) {
                zofVarB4 = zofVarB4.B(zofVar4);
            }
            zofVar = zofVarN;
            zofVar2 = zofVarB8;
        }
        return new gh4(pg4Var, zofVar2, zofVar, new zof[]{zofVarB4}, 15);
    }

    private final hh4 z(hh4 hh4Var) {
        zof zofVarB;
        zof zofVarB2;
        zof zofVarB3;
        zof zofVarB4;
        zof zofVar;
        zof zofVar2;
        if (i()) {
            return hh4Var;
        }
        if (hh4Var.i()) {
            return this;
        }
        zof zofVar3 = hh4Var.b;
        zof zofVarB5 = this.b;
        boolean zY = zofVarB5.y();
        pg4 pg4Var = this.a;
        if (zY) {
            return zofVar3.y() ? pg4Var.m() : hh4Var.a(this);
        }
        zof zofVar4 = this.d[0];
        zof zofVar5 = hh4Var.c;
        zof zofVarG = hh4Var.g();
        boolean zV = zofVar4.v();
        if (zV) {
            zofVarB = zofVar3;
            zofVarB2 = zofVar5;
        } else {
            zofVarB = zofVar3.B(zofVar4);
            zofVarB2 = zofVar5.B(zofVar4);
        }
        boolean zV2 = zofVarG.v();
        zof zofVar6 = this.c;
        if (zV2) {
            zofVarB3 = zofVar6;
        } else {
            zofVarB5 = zofVarB5.B(zofVarG);
            zofVarB3 = zofVar6.B(zofVarG);
        }
        zof zofVarA = zofVarB3.a(zofVarB2);
        zof zofVarA2 = zofVarB5.a(zofVarB);
        if (zofVarA2.y()) {
            return zofVarA.y() ? u() : pg4Var.m();
        }
        int i = 16;
        if (zofVar3.y()) {
            hh4 hh4VarL = l();
            zof zofVar7 = hh4VarL.b;
            zof zofVarF = hh4VarL.f();
            zof zofVarM = zofVarF.a(zofVar5).m(zofVar7);
            zof zofVarC = zofVarM.M().a(zofVarM).a(zofVar7).c();
            if (zofVarC.y()) {
                return new gh4(pg4Var, zofVarC, pg4Var.c.L(), i);
            }
            zof zofVarA3 = zofVarM.B(zofVar7.a(zofVarC)).a(zofVarC).a(zofVarF).m(zofVarC).a(zofVarC);
            zofVarB4 = pg4Var.j(fg4.u);
            zofVar = zofVarA3;
            zofVar2 = zofVarC;
        } else {
            zof zofVarM2 = zofVarA2.M();
            zof zofVarB6 = zofVarA.B(zofVarB5);
            zof zofVarB7 = zofVarA.B(zofVarB);
            zof zofVarB8 = zofVarB6.B(zofVarB7);
            if (zofVarB8.y()) {
                return new gh4(pg4Var, zofVarB8, pg4Var.c.L(), i);
            }
            zof zofVarB9 = zofVarA.B(zofVarM2);
            zofVarB4 = !zV2 ? zofVarB9.B(zofVarG) : zofVarB9;
            zof zofVarN = zofVarB7.a(zofVarM2).N(zofVarB4, zofVar6.a(zofVar4));
            if (!zV) {
                zofVarB4 = zofVarB4.B(zofVar4);
            }
            zofVar = zofVarN;
            zofVar2 = zofVarB8;
        }
        return new gh4(pg4Var, zofVar2, zofVar, new zof[]{zofVarB4}, 16);
    }

    public final gh4 B(int i) {
        if (i()) {
            return this;
        }
        pg4 pg4Var = this.a;
        int i2 = pg4Var.f;
        zof zofVar = this.c;
        zof zofVar2 = this.b;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 5) {
                    if (i2 != 6) {
                        oq3.j("unsupported coordinate system");
                        return null;
                    }
                }
            }
            return (gh4) pg4Var.f(zofVar2.O(i), zofVar.O(i), new zof[]{this.d[0].O(i)});
        }
        return (gh4) pg4Var.e(zofVar2.O(i), zofVar.O(i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:621:0x0f1b, code lost:
    
        if (r7.y() != false) goto L622;
     */
    /* JADX WARN: Code restructure failed: missing block: B:655:0x100a, code lost:
    
        if (r4.y() != false) goto L622;
     */
    /* JADX WARN: Code restructure failed: missing block: B:669:0x1064, code lost:
    
        if (r2.y() != false) goto L622;
     */
    /* JADX WARN: Code restructure failed: missing block: B:767:?, code lost:
    
        return u();
     */
    @Override // defpackage.hh4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.hh4 a(defpackage.hh4 r20) {
        /*
            Method dump skipped, instruction units count: 4278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gh4.a(hh4):hh4");
    }

    @Override // defpackage.hh4
    public final zof f() {
        int i = this.g;
        zof[] zofVarArr = this.d;
        zof zofVar = this.c;
        zof zofVar2 = this.b;
        switch (i) {
            case 0:
                int iD = d();
                if ((iD != 5 && iD != 6) || i() || zofVar2.y()) {
                    return zofVar;
                }
                zof zofVarB = zofVar.a(zofVar2).B(zofVar2);
                if (6 != iD) {
                    return zofVarB;
                }
                zof zofVar3 = zofVarArr[0];
                return !zofVar3.v() ? zofVarB.m(zofVar3) : zofVarB;
            case 1:
                if (i() || zofVar2.y()) {
                    return zofVar;
                }
                zof zofVarB2 = zofVar.a(zofVar2).B(zofVar2);
                zof zofVar4 = zofVarArr[0];
                return !zofVar4.v() ? zofVarB2.m(zofVar4) : zofVarB2;
            case 2:
                if (i() || zofVar2.y()) {
                    return zofVar;
                }
                zof zofVarB3 = zofVar.a(zofVar2).B(zofVar2);
                zof zofVar5 = zofVarArr[0];
                return !zofVar5.v() ? zofVarB3.m(zofVar5) : zofVarB3;
            case 3:
                if (i() || zofVar2.y()) {
                    return zofVar;
                }
                zof zofVarB4 = zofVar.a(zofVar2).B(zofVar2);
                zof zofVar6 = zofVarArr[0];
                return !zofVar6.v() ? zofVarB4.m(zofVar6) : zofVarB4;
            case 4:
                if (i() || zofVar2.y()) {
                    return zofVar;
                }
                zof zofVarB5 = zofVar.a(zofVar2).B(zofVar2);
                zof zofVar7 = zofVarArr[0];
                return !zofVar7.v() ? zofVarB5.m(zofVar7) : zofVarB5;
            case 5:
                if (i() || zofVar2.y()) {
                    return zofVar;
                }
                zof zofVarB6 = zofVar.a(zofVar2).B(zofVar2);
                zof zofVar8 = zofVarArr[0];
                return !zofVar8.v() ? zofVarB6.m(zofVar8) : zofVarB6;
            case 6:
                if (i() || zofVar2.y()) {
                    return zofVar;
                }
                zof zofVarB7 = zofVar.a(zofVar2).B(zofVar2);
                zof zofVar9 = zofVarArr[0];
                return !zofVar9.v() ? zofVarB7.m(zofVar9) : zofVarB7;
            case 7:
                if (i() || zofVar2.y()) {
                    return zofVar;
                }
                zof zofVarB8 = zofVar.a(zofVar2).B(zofVar2);
                zof zofVar10 = zofVarArr[0];
                return !zofVar10.v() ? zofVarB8.m(zofVar10) : zofVarB8;
            case 8:
                if (i() || zofVar2.y()) {
                    return zofVar;
                }
                zof zofVarB9 = zofVar.a(zofVar2).B(zofVar2);
                zof zofVar11 = zofVarArr[0];
                return !zofVar11.v() ? zofVarB9.m(zofVar11) : zofVarB9;
            case 9:
                if (i() || zofVar2.y()) {
                    return zofVar;
                }
                zof zofVarB10 = zofVar.a(zofVar2).B(zofVar2);
                zof zofVar12 = zofVarArr[0];
                return !zofVar12.v() ? zofVarB10.m(zofVar12) : zofVarB10;
            case 10:
                if (i() || zofVar2.y()) {
                    return zofVar;
                }
                zof zofVarB11 = zofVar.a(zofVar2).B(zofVar2);
                zof zofVar13 = zofVarArr[0];
                return !zofVar13.v() ? zofVarB11.m(zofVar13) : zofVarB11;
            case 11:
                if (i() || zofVar2.y()) {
                    return zofVar;
                }
                zof zofVarB12 = zofVar.a(zofVar2).B(zofVar2);
                zof zofVar14 = zofVarArr[0];
                return !zofVar14.v() ? zofVarB12.m(zofVar14) : zofVarB12;
            case 12:
                if (i() || zofVar2.y()) {
                    return zofVar;
                }
                zof zofVarB13 = zofVar.a(zofVar2).B(zofVar2);
                zof zofVar15 = zofVarArr[0];
                return !zofVar15.v() ? zofVarB13.m(zofVar15) : zofVarB13;
            case 13:
                if (i() || zofVar2.y()) {
                    return zofVar;
                }
                zof zofVarB14 = zofVar.a(zofVar2).B(zofVar2);
                zof zofVar16 = zofVarArr[0];
                return !zofVar16.v() ? zofVarB14.m(zofVar16) : zofVarB14;
            case 14:
                if (i() || zofVar2.y()) {
                    return zofVar;
                }
                zof zofVarB15 = zofVar.a(zofVar2).B(zofVar2);
                zof zofVar17 = zofVarArr[0];
                return !zofVar17.v() ? zofVarB15.m(zofVar17) : zofVarB15;
            case 15:
                if (i() || zofVar2.y()) {
                    return zofVar;
                }
                zof zofVarB16 = zofVar.a(zofVar2).B(zofVar2);
                zof zofVar18 = zofVarArr[0];
                return !zofVar18.v() ? zofVarB16.m(zofVar18) : zofVarB16;
            case 16:
                if (i() || zofVar2.y()) {
                    return zofVar;
                }
                zof zofVarB17 = zofVar.a(zofVar2).B(zofVar2);
                zof zofVar19 = zofVarArr[0];
                return !zofVar19.v() ? zofVarB17.m(zofVar19) : zofVarB17;
            case 17:
                if (i() || zofVar2.y()) {
                    return zofVar;
                }
                zof zofVarB18 = zofVar.a(zofVar2).B(zofVar2);
                zof zofVar20 = zofVarArr[0];
                return !zofVar20.v() ? zofVarB18.m(zofVar20) : zofVarB18;
            default:
                if (i() || zofVar2.y()) {
                    return zofVar;
                }
                zof zofVarB19 = zofVar.a(zofVar2).B(zofVar2);
                zof zofVar21 = zofVarArr[0];
                return !zofVar21.v() ? zofVarB19.m(zofVar21) : zofVarB19;
        }
    }

    @Override // defpackage.hh4
    public final hh4 k() {
        gh4 gh4Var;
        int i = this.g;
        zof[] zofVarArr = this.d;
        zof zofVar = this.c;
        int i2 = 0;
        switch (i) {
            case 0:
                if (i()) {
                    return this;
                }
                zof zofVar2 = this.b;
                if (zofVar2.y()) {
                    return this;
                }
                int iD = d();
                pg4 pg4Var = this.a;
                if (iD == 0) {
                    return new gh4(pg4Var, zofVar2, zofVar.a(zofVar2), i2);
                }
                if (iD == 1) {
                    gh4Var = new gh4(pg4Var, zofVar2, zofVar.a(zofVar2), new zof[]{zofVarArr[0]}, 0);
                } else {
                    if (iD == 5) {
                        return new gh4(pg4Var, zofVar2, zofVar.c(), i2);
                    }
                    if (iD != 6) {
                        oq3.j("unsupported coordinate system");
                        return null;
                    }
                    zof zofVar3 = zofVarArr[0];
                    gh4Var = new gh4(pg4Var, zofVar2, zofVar.a(zofVar3), new zof[]{zofVar3}, 0);
                }
                return gh4Var;
            case 1:
                if (i()) {
                    return this;
                }
                zof zofVar4 = this.b;
                if (zofVar4.y()) {
                    return this;
                }
                zof zofVar5 = zofVarArr[0];
                return new gh4(this.a, zofVar4, zofVar.a(zofVar5), new zof[]{zofVar5}, 1);
            case 2:
                if (i()) {
                    return this;
                }
                zof zofVar6 = this.b;
                if (zofVar6.y()) {
                    return this;
                }
                zof zofVar7 = zofVarArr[0];
                return new gh4(this.a, zofVar6, zofVar.a(zofVar7), new zof[]{zofVar7}, 2);
            case 3:
                if (i()) {
                    return this;
                }
                zof zofVar8 = this.b;
                if (zofVar8.y()) {
                    return this;
                }
                zof zofVar9 = zofVarArr[0];
                return new gh4(this.a, zofVar8, zofVar.a(zofVar9), new zof[]{zofVar9}, 3);
            case 4:
                if (i()) {
                    return this;
                }
                zof zofVar10 = this.b;
                if (zofVar10.y()) {
                    return this;
                }
                zof zofVar11 = zofVarArr[0];
                return new gh4(this.a, zofVar10, zofVar.a(zofVar11), new zof[]{zofVar11}, 4);
            case 5:
                if (i()) {
                    return this;
                }
                zof zofVar12 = this.b;
                if (zofVar12.y()) {
                    return this;
                }
                zof zofVar13 = zofVarArr[0];
                return new gh4(this.a, zofVar12, zofVar.a(zofVar13), new zof[]{zofVar13}, 5);
            case 6:
                if (i()) {
                    return this;
                }
                zof zofVar14 = this.b;
                if (zofVar14.y()) {
                    return this;
                }
                zof zofVar15 = zofVarArr[0];
                return new gh4(this.a, zofVar14, zofVar.a(zofVar15), new zof[]{zofVar15}, 6);
            case 7:
                if (i()) {
                    return this;
                }
                zof zofVar16 = this.b;
                if (zofVar16.y()) {
                    return this;
                }
                zof zofVar17 = zofVarArr[0];
                return new gh4(this.a, zofVar16, zofVar.a(zofVar17), new zof[]{zofVar17}, 7);
            case 8:
                if (i()) {
                    return this;
                }
                zof zofVar18 = this.b;
                if (zofVar18.y()) {
                    return this;
                }
                zof zofVar19 = zofVarArr[0];
                return new gh4(this.a, zofVar18, zofVar.a(zofVar19), new zof[]{zofVar19}, 8);
            case 9:
                if (i()) {
                    return this;
                }
                zof zofVar20 = this.b;
                if (zofVar20.y()) {
                    return this;
                }
                zof zofVar21 = zofVarArr[0];
                return new gh4(this.a, zofVar20, zofVar.a(zofVar21), new zof[]{zofVar21}, 9);
            case 10:
                if (i()) {
                    return this;
                }
                zof zofVar22 = this.b;
                if (zofVar22.y()) {
                    return this;
                }
                zof zofVar23 = zofVarArr[0];
                return new gh4(this.a, zofVar22, zofVar.a(zofVar23), new zof[]{zofVar23}, 10);
            case 11:
                if (i()) {
                    return this;
                }
                zof zofVar24 = this.b;
                if (zofVar24.y()) {
                    return this;
                }
                zof zofVar25 = zofVarArr[0];
                return new gh4(this.a, zofVar24, zofVar.a(zofVar25), new zof[]{zofVar25}, 11);
            case 12:
                if (i()) {
                    return this;
                }
                zof zofVar26 = this.b;
                if (zofVar26.y()) {
                    return this;
                }
                zof zofVar27 = zofVarArr[0];
                return new gh4(this.a, zofVar26, zofVar.a(zofVar27), new zof[]{zofVar27}, 12);
            case 13:
                if (i()) {
                    return this;
                }
                zof zofVar28 = this.b;
                if (zofVar28.y()) {
                    return this;
                }
                zof zofVar29 = zofVarArr[0];
                return new gh4(this.a, zofVar28, zofVar.a(zofVar29), new zof[]{zofVar29}, 13);
            case 14:
                if (i()) {
                    return this;
                }
                zof zofVar30 = this.b;
                if (zofVar30.y()) {
                    return this;
                }
                zof zofVar31 = zofVarArr[0];
                return new gh4(this.a, zofVar30, zofVar.a(zofVar31), new zof[]{zofVar31}, 14);
            case 15:
                if (i()) {
                    return this;
                }
                zof zofVar32 = this.b;
                if (zofVar32.y()) {
                    return this;
                }
                zof zofVar33 = zofVarArr[0];
                return new gh4(this.a, zofVar32, zofVar.a(zofVar33), new zof[]{zofVar33}, 15);
            case 16:
                if (i()) {
                    return this;
                }
                zof zofVar34 = this.b;
                if (zofVar34.y()) {
                    return this;
                }
                zof zofVar35 = zofVarArr[0];
                return new gh4(this.a, zofVar34, zofVar.a(zofVar35), new zof[]{zofVar35}, 16);
            case 17:
                if (i()) {
                    return this;
                }
                zof zofVar36 = this.b;
                if (zofVar36.y()) {
                    return this;
                }
                zof zofVar37 = zofVarArr[0];
                return new gh4(this.a, zofVar36, zofVar.a(zofVar37), new zof[]{zofVar37}, 17);
            default:
                if (i()) {
                    return this;
                }
                zof zofVar38 = this.b;
                if (zofVar38.y()) {
                    return this;
                }
                zof zofVar39 = zofVarArr[0];
                return new gh4(this.a, zofVar38, zofVar.a(zofVar39), new zof[]{zofVar39}, 18);
        }
    }

    @Override // defpackage.hh4
    public final boolean n() {
        zof zofVarD;
        zof zofVarN;
        pg4 pg4Var = this.a;
        zof zofVarB = pg4Var.b;
        zof zofVarB2 = pg4Var.c;
        int i = pg4Var.f;
        zof zofVar = this.c;
        zof[] zofVarArr = this.d;
        zof zofVar2 = this.b;
        if (i != 6) {
            zof zofVarB3 = zofVar.a(zofVar2).B(zofVar);
            if (i != 0) {
                if (i != 1) {
                    oq3.j("unsupported coordinate system");
                    return false;
                }
                zof zofVar3 = zofVarArr[0];
                if (!zofVar3.v()) {
                    zof zofVarB4 = zofVar3.B(zofVar3.M());
                    zofVarB3 = zofVarB3.B(zofVar3);
                    zofVarB = zofVarB.B(zofVar3);
                    zofVarB2 = zofVarB2.B(zofVarB4);
                }
            }
            return zofVarB3.equals(zofVar2.a(zofVarB).B(zofVar2.M()).a(zofVarB2));
        }
        zof zofVar4 = zofVarArr[0];
        boolean zV = zofVar4.v();
        if (zofVar2.y()) {
            zof zofVarM = zofVar.M();
            if (!zV) {
                zofVarB2 = zofVarB2.B(zofVar4.M());
            }
            return zofVarM.equals(zofVarB2);
        }
        zof zofVarM2 = zofVar2.M();
        if (zV) {
            zofVarD = px3.o(zofVar, zofVar, zofVarB);
            zofVarN = zofVarM2.M().a(zofVarB2);
        } else {
            zof zofVarM3 = zofVar4.M();
            zof zofVarM4 = zofVarM3.M();
            zofVarD = zofVar.a(zofVar4).D(zofVar, zofVarB, zofVarM3);
            zofVarN = zofVarM2.N(zofVarB2, zofVarM4);
        }
        return zofVarD.B(zofVarM2).equals(zofVarN);
    }

    @Override // defpackage.hh4
    public final boolean o() {
        pg4 pg4Var = this.a;
        BigInteger bigInteger = pg4Var.e;
        if (fg4.v.equals(bigInteger)) {
            hh4 hh4VarL = l();
            hh4VarL.b();
            return ((rg4) hh4VarL.b).e0() != 0;
        }
        if (!fg4.x.equals(bigInteger)) {
            return super.o();
        }
        hh4 hh4VarL2 = l();
        hh4VarL2.b();
        zof zofVar = hh4VarL2.b;
        zof zofVarV = ((ig4) pg4Var).v(zofVar.a(pg4Var.b));
        if (zofVarV == null) {
            return false;
        }
        hh4VarL2.b();
        return ((rg4) zofVar.B(zofVarV).a(hh4VarL2.f())).e0() == 0;
    }

    @Override // defpackage.hh4
    public final hh4 p(zof zofVar) {
        if (i()) {
            return this;
        }
        int iD = d();
        pg4 pg4Var = this.a;
        zof[] zofVarArr = this.d;
        zof zofVar2 = this.c;
        zof zofVar3 = this.b;
        if (iD == 5) {
            return pg4Var.f(zofVar3, zofVar2.a(zofVar3).m(zofVar).a(zofVar3.B(zofVar)), zofVarArr);
        }
        if (iD != 6) {
            return super.p(zofVar);
        }
        zof zofVar4 = zofVarArr[0];
        zof zofVarB = zofVar3.B(zofVar.M());
        return pg4Var.f(zofVarB, zofVar2.a(zofVar3).a(zofVarB), new zof[]{zofVar4.B(zofVar)});
    }

    @Override // defpackage.hh4
    public final hh4 q(zof zofVar) {
        if (i()) {
            return this;
        }
        int iD = d();
        if (iD != 5 && iD != 6) {
            return super.q(zofVar);
        }
        zof zofVar2 = this.c;
        zof zofVar3 = this.b;
        return this.a.f(zofVar3, zofVar2.a(zofVar3).B(zofVar).a(zofVar3), this.d);
    }

    @Override // defpackage.hh4
    public final hh4 r(hh4 hh4Var) {
        return hh4Var.i() ? this : a(hh4Var.k());
    }

    @Override // defpackage.hh4
    public final hh4 u() {
        gh4 gh4Var;
        zof zofVarA;
        int i = this.g;
        int i2 = 6;
        int i3 = 9;
        int i4 = 1;
        zof[] zofVarArr = this.d;
        zof zofVarB = this.c;
        zof zofVarB2 = this.b;
        int i5 = 0;
        switch (i) {
            case 0:
                if (i()) {
                    return this;
                }
                boolean zY = zofVarB2.y();
                pg4 pg4Var = this.a;
                if (zY) {
                    return pg4Var.m();
                }
                int i6 = pg4Var.f;
                if (i6 == 0) {
                    zof zofVarA2 = zofVarB.m(zofVarB2).a(zofVarB2);
                    zof zofVarA3 = zofVarA2.M().a(zofVarA2).a(pg4Var.b);
                    return new gh4(pg4Var, zofVarA3, zofVarB2.N(zofVarA3, zofVarA2.c()), i5);
                }
                if (i6 == 1) {
                    zof zofVar = zofVarArr[0];
                    boolean zV = zofVar.v();
                    zof zofVarB3 = zV ? zofVarB2 : zofVarB2.B(zofVar);
                    if (!zV) {
                        zofVarB = zofVarB.B(zofVar);
                    }
                    zof zofVarM = zofVarB2.M();
                    zof zofVarA4 = zofVarM.a(zofVarB);
                    zof zofVarM2 = zofVarB3.M();
                    zof zofVarA5 = zofVarA4.a(zofVarB3);
                    zof zofVarD = zofVarA5.D(zofVarA4, zofVarM2, pg4Var.b);
                    gh4Var = new gh4(pg4Var, zofVarB3.B(zofVarD), zofVarM.M().D(zofVarB3, zofVarD, zofVarA5), new zof[]{zofVarB3.B(zofVarM2)}, 0);
                } else {
                    if (i6 != 6) {
                        oq3.j("unsupported coordinate system");
                        return null;
                    }
                    zof zofVar2 = zofVarArr[0];
                    boolean zV2 = zofVar2.v();
                    zof zofVarB4 = zV2 ? zofVarB : zofVarB.B(zofVar2);
                    zof zofVarM3 = zV2 ? zofVar2 : zofVar2.M();
                    zof zofVar3 = pg4Var.b;
                    zof zofVarB5 = zV2 ? zofVar3 : zofVar3.B(zofVarM3);
                    zof zofVarO = px3.o(zofVarB, zofVarB4, zofVarB5);
                    if (zofVarO.y()) {
                        return new gh4(pg4Var, zofVarO, pg4Var.c.L(), i5);
                    }
                    zof zofVarM4 = zofVarO.M();
                    zof zofVarB6 = zV2 ? zofVarO : zofVarO.B(zofVarM3);
                    zof zofVar4 = pg4Var.c;
                    if (zofVar4.e() < (pg4Var.l() >> 1)) {
                        zof zofVarM5 = zofVarB.a(zofVarB2).M();
                        zofVarA = zofVarM5.a(zofVarO).a(zofVarM3).B(zofVarM5).a(zofVar4.v() ? zofVarB5.a(zofVarM3).M() : zofVarB5.N(zofVar4, zofVarM3.M())).a(zofVarM4);
                        if (!zofVar3.y()) {
                            if (!zofVar3.v()) {
                                zofVarA = zofVarA.a(zofVar3.c().B(zofVarB6));
                            }
                        }
                        gh4Var = new gh4(pg4Var, zofVarM4, zofVarA, new zof[]{zofVarB6}, 0);
                    } else {
                        if (!zV2) {
                            zofVarB2 = zofVarB2.B(zofVar2);
                        }
                        zofVarA = zofVarB2.N(zofVarO, zofVarB4).a(zofVarM4);
                    }
                    zofVarA = zofVarA.a(zofVarB6);
                    gh4Var = new gh4(pg4Var, zofVarM4, zofVarA, new zof[]{zofVarB6}, 0);
                }
                return gh4Var;
            case 1:
                if (i()) {
                    return this;
                }
                boolean zY2 = zofVarB2.y();
                pg4 pg4Var2 = this.a;
                if (zY2) {
                    return pg4Var2.m();
                }
                zof zofVar5 = zofVarArr[0];
                boolean zV3 = zofVar5.v();
                zof zofVarB7 = zV3 ? zofVarB : zofVarB.B(zofVar5);
                zof zofVarM6 = zV3 ? zofVar5 : zofVar5.M();
                zof zofVarB8 = pg4Var2.b;
                if (!zV3) {
                    zofVarB8 = zofVarB8.B(zofVarM6);
                }
                zof zofVarO2 = px3.o(zofVarB, zofVarB7, zofVarB8);
                if (zofVarO2.y()) {
                    return new gh4(pg4Var2, zofVarO2, pg4Var2.c.L(), i4);
                }
                zof zofVarM7 = zofVarO2.M();
                zof zofVarB9 = zV3 ? zofVarO2 : zofVarO2.B(zofVarM6);
                if (!zV3) {
                    zofVarB2 = zofVarB2.B(zofVar5);
                }
                return new gh4(pg4Var2, zofVarM7, zofVarB2.N(zofVarO2, zofVarB7).a(zofVarM7).a(zofVarB9), new zof[]{zofVarB9}, 1);
            case 2:
                if (i()) {
                    return this;
                }
                boolean zY3 = zofVarB2.y();
                pg4 pg4Var3 = this.a;
                if (zY3) {
                    return pg4Var3.m();
                }
                zof zofVar6 = zofVarArr[0];
                boolean zV4 = zofVar6.v();
                zof zofVarB10 = zV4 ? zofVarB : zofVarB.B(zofVar6);
                zof zofVarM8 = zV4 ? zofVar6 : zofVar6.M();
                zof zofVarB11 = pg4Var3.b;
                if (!zV4) {
                    zofVarB11 = zofVarB11.B(zofVarM8);
                }
                zof zofVarO3 = px3.o(zofVarB, zofVarB10, zofVarB11);
                if (zofVarO3.y()) {
                    return new gh4(pg4Var3, zofVarO3, pg4Var3.c.L(), 2);
                }
                zof zofVarM9 = zofVarO3.M();
                zof zofVarB12 = zV4 ? zofVarO3 : zofVarO3.B(zofVarM8);
                if (!zV4) {
                    zofVarB2 = zofVarB2.B(zofVar6);
                }
                return new gh4(pg4Var3, zofVarM9, zofVarB2.N(zofVarO3, zofVarB10).a(zofVarM9).a(zofVarB12), new zof[]{zofVarB12}, 2);
            case 3:
                if (i()) {
                    return this;
                }
                boolean zY4 = zofVarB2.y();
                pg4 pg4Var4 = this.a;
                if (zY4) {
                    return pg4Var4.m();
                }
                zof zofVar7 = zofVarArr[0];
                boolean zV5 = zofVar7.v();
                zof zofVarB13 = zV5 ? zofVarB : zofVarB.B(zofVar7);
                zof zofVarM10 = zV5 ? zofVar7 : zofVar7.M();
                zof zofVarB14 = pg4Var4.b;
                if (!zV5) {
                    zofVarB14 = zofVarB14.B(zofVarM10);
                }
                zof zofVarO4 = px3.o(zofVarB, zofVarB13, zofVarB14);
                if (zofVarO4.y()) {
                    return new gh4(pg4Var4, zofVarO4, pg4Var4.c.L(), 3);
                }
                zof zofVarM11 = zofVarO4.M();
                zof zofVarB15 = zV5 ? zofVarO4 : zofVarO4.B(zofVarM10);
                if (!zV5) {
                    zofVarB2 = zofVarB2.B(zofVar7);
                }
                return new gh4(pg4Var4, zofVarM11, zofVarB2.N(zofVarO4, zofVarB13).a(zofVarM11).a(zofVarB15), new zof[]{zofVarB15}, 3);
            case 4:
                if (i()) {
                    return this;
                }
                boolean zY5 = zofVarB2.y();
                pg4 pg4Var5 = this.a;
                if (zY5) {
                    return pg4Var5.m();
                }
                zof zofVar8 = zofVarArr[0];
                boolean zV6 = zofVar8.v();
                zof zofVarB16 = zV6 ? zofVarB : zofVarB.B(zofVar8);
                zof zofVarM12 = zV6 ? zofVar8 : zofVar8.M();
                zof zofVarB17 = pg4Var5.b;
                if (!zV6) {
                    zofVarB17 = zofVarB17.B(zofVarM12);
                }
                zof zofVarO5 = px3.o(zofVarB, zofVarB16, zofVarB17);
                if (zofVarO5.y()) {
                    return new gh4(pg4Var5, zofVarO5, pg4Var5.c.L(), 4);
                }
                zof zofVarM13 = zofVarO5.M();
                zof zofVarB18 = zV6 ? zofVarO5 : zofVarO5.B(zofVarM12);
                if (!zV6) {
                    zofVarB2 = zofVarB2.B(zofVar8);
                }
                return new gh4(pg4Var5, zofVarM13, zofVarB2.N(zofVarO5, zofVarB16).a(zofVarM13).a(zofVarB18), new zof[]{zofVarB18}, 4);
            case 5:
                if (i()) {
                    return this;
                }
                boolean zY6 = zofVarB2.y();
                pg4 pg4Var6 = this.a;
                if (zY6) {
                    return pg4Var6.m();
                }
                zof zofVarM14 = zofVarArr[0];
                boolean zV7 = zofVarM14.v();
                zof zofVarB19 = zV7 ? zofVarB : zofVarB.B(zofVarM14);
                if (!zV7) {
                    zofVarM14 = zofVarM14.M();
                }
                zof zofVarO6 = px3.o(zofVarB, zofVarB19, zofVarM14);
                if (zofVarO6.y()) {
                    return new gh4(pg4Var6, zofVarO6, pg4Var6.c, 5);
                }
                zof zofVarM15 = zofVarO6.M();
                zof zofVarB20 = zV7 ? zofVarO6 : zofVarO6.B(zofVarM14);
                zof zofVarM16 = zofVarB.a(zofVarB2).M();
                return new gh4(pg4Var6, zofVarM15, zofVarM16.a(zofVarO6).a(zofVarM14).B(zofVarM16).a(zofVarM15), new zof[]{zofVarB20}, 5);
            case 6:
                if (i()) {
                    return this;
                }
                boolean zY7 = zofVarB2.y();
                pg4 pg4Var7 = this.a;
                if (zY7) {
                    return pg4Var7.m();
                }
                zof zofVar9 = zofVarArr[0];
                boolean zV8 = zofVar9.v();
                zof zofVarB21 = zV8 ? zofVarB : zofVarB.B(zofVar9);
                zof zofVarM17 = zV8 ? zofVar9 : zofVar9.M();
                zof zofVarB22 = pg4Var7.b;
                if (!zV8) {
                    zofVarB22 = zofVarB22.B(zofVarM17);
                }
                zof zofVarO7 = px3.o(zofVarB, zofVarB21, zofVarB22);
                if (zofVarO7.y()) {
                    return new gh4(pg4Var7, zofVarO7, pg4Var7.c.L(), i2);
                }
                zof zofVarM18 = zofVarO7.M();
                zof zofVarB23 = zV8 ? zofVarO7 : zofVarO7.B(zofVarM17);
                if (!zV8) {
                    zofVarB2 = zofVarB2.B(zofVar9);
                }
                return new gh4(pg4Var7, zofVarM18, zofVarB2.N(zofVarO7, zofVarB21).a(zofVarM18).a(zofVarB23), new zof[]{zofVarB23}, 6);
            case 7:
                if (i()) {
                    return this;
                }
                boolean zY8 = zofVarB2.y();
                pg4 pg4Var8 = this.a;
                if (zY8) {
                    return pg4Var8.m();
                }
                zof zofVar10 = zofVarArr[0];
                boolean zV9 = zofVar10.v();
                zof zofVarB24 = zV9 ? zofVarB : zofVarB.B(zofVar10);
                zof zofVarM19 = zV9 ? zofVar10 : zofVar10.M();
                zof zofVarO8 = px3.o(zofVarB, zofVarB24, zofVarM19);
                if (zofVarO8.y()) {
                    return new gh4(pg4Var8, zofVarO8, pg4Var8.c.L(), 7);
                }
                zof zofVarM20 = zofVarO8.M();
                zof zofVarB25 = zV9 ? zofVarO8 : zofVarO8.B(zofVarM19);
                if (!zV9) {
                    zofVarB2 = zofVarB2.B(zofVar10);
                }
                return new gh4(pg4Var8, zofVarM20, zofVarB2.N(zofVarO8, zofVarB24).a(zofVarM20).a(zofVarB25), new zof[]{zofVarB25}, 7);
            case 8:
                if (i()) {
                    return this;
                }
                boolean zY9 = zofVarB2.y();
                pg4 pg4Var9 = this.a;
                if (zY9) {
                    return pg4Var9.m();
                }
                zof zofVar11 = zofVarArr[0];
                boolean zV10 = zofVar11.v();
                zof zofVarB26 = zV10 ? zofVarB : zofVarB.B(zofVar11);
                zof zofVarM21 = zV10 ? zofVar11 : zofVar11.M();
                zof zofVarB27 = pg4Var9.b;
                if (!zV10) {
                    zofVarB27 = zofVarB27.B(zofVarM21);
                }
                zof zofVarO9 = px3.o(zofVarB, zofVarB26, zofVarB27);
                if (zofVarO9.y()) {
                    return new gh4(pg4Var9, zofVarO9, pg4Var9.c.L(), 8);
                }
                zof zofVarM22 = zofVarO9.M();
                zof zofVarB28 = zV10 ? zofVarO9 : zofVarO9.B(zofVarM21);
                if (!zV10) {
                    zofVarB2 = zofVarB2.B(zofVar11);
                }
                return new gh4(pg4Var9, zofVarM22, zofVarB2.N(zofVarO9, zofVarB26).a(zofVarM22).a(zofVarB28), new zof[]{zofVarB28}, 8);
            case 9:
                if (i()) {
                    return this;
                }
                boolean zY10 = zofVarB2.y();
                pg4 pg4Var10 = this.a;
                if (zY10) {
                    return pg4Var10.m();
                }
                zof zofVar12 = zofVarArr[0];
                boolean zV11 = zofVar12.v();
                zof zofVarB29 = zV11 ? zofVarB : zofVarB.B(zofVar12);
                zof zofVarM23 = zV11 ? zofVar12 : zofVar12.M();
                zof zofVarB30 = pg4Var10.b;
                if (!zV11) {
                    zofVarB30 = zofVarB30.B(zofVarM23);
                }
                zof zofVarO10 = px3.o(zofVarB, zofVarB29, zofVarB30);
                if (zofVarO10.y()) {
                    return new gh4(pg4Var10, zofVarO10, pg4Var10.c.L(), i3);
                }
                zof zofVarM24 = zofVarO10.M();
                zof zofVarB31 = zV11 ? zofVarO10 : zofVarO10.B(zofVarM23);
                if (!zV11) {
                    zofVarB2 = zofVarB2.B(zofVar12);
                }
                return new gh4(pg4Var10, zofVarM24, zofVarB2.N(zofVarO10, zofVarB29).a(zofVarM24).a(zofVarB31), new zof[]{zofVarB31}, 9);
            case 10:
                if (i()) {
                    return this;
                }
                boolean zY11 = zofVarB2.y();
                pg4 pg4Var11 = this.a;
                if (zY11) {
                    return pg4Var11.m();
                }
                zof zofVarM25 = zofVarArr[0];
                boolean zV12 = zofVarM25.v();
                zof zofVarM26 = zV12 ? zofVarM25 : zofVarM25.M();
                zof zofVarA6 = zV12 ? zofVarB.M().a(zofVarB) : zofVarB.a(zofVarM25).B(zofVarB);
                if (zofVarA6.y()) {
                    return new gh4(pg4Var11, zofVarA6, pg4Var11.c, 10);
                }
                zof zofVarM27 = zofVarA6.M();
                zof zofVarB32 = zV12 ? zofVarA6 : zofVarA6.B(zofVarM26);
                zof zofVarM28 = zofVarB.a(zofVarB2).M();
                if (!zV12) {
                    zofVarM25 = zofVarM26.M();
                }
                return new gh4(pg4Var11, zofVarM27, zofVarM28.a(zofVarA6).a(zofVarM26).B(zofVarM28).a(zofVarM25).a(zofVarM27).a(zofVarB32), new zof[]{zofVarB32}, 10);
            case 11:
                if (i()) {
                    return this;
                }
                boolean zY12 = zofVarB2.y();
                pg4 pg4Var12 = this.a;
                if (zY12) {
                    return pg4Var12.m();
                }
                zof zofVar13 = zofVarArr[0];
                boolean zV13 = zofVar13.v();
                zof zofVarB33 = zV13 ? zofVarB : zofVarB.B(zofVar13);
                zof zofVarM29 = zV13 ? zofVar13 : zofVar13.M();
                zof zofVarO11 = px3.o(zofVarB, zofVarB33, zofVarM29);
                if (zofVarO11.y()) {
                    return new gh4(pg4Var12, zofVarO11, pg4Var12.c.L(), 11);
                }
                zof zofVarM30 = zofVarO11.M();
                zof zofVarB34 = zV13 ? zofVarO11 : zofVarO11.B(zofVarM29);
                if (!zV13) {
                    zofVarB2 = zofVarB2.B(zofVar13);
                }
                return new gh4(pg4Var12, zofVarM30, zofVarB2.N(zofVarO11, zofVarB33).a(zofVarM30).a(zofVarB34), new zof[]{zofVarB34}, 11);
            case 12:
                if (i()) {
                    return this;
                }
                boolean zY13 = zofVarB2.y();
                pg4 pg4Var13 = this.a;
                if (zY13) {
                    return pg4Var13.m();
                }
                zof zofVarM31 = zofVarArr[0];
                boolean zV14 = zofVarM31.v();
                zof zofVarM32 = zV14 ? zofVarM31 : zofVarM31.M();
                zof zofVarA7 = zV14 ? zofVarB.M().a(zofVarB) : zofVarB.a(zofVarM31).B(zofVarB);
                if (zofVarA7.y()) {
                    return new gh4(pg4Var13, zofVarA7, pg4Var13.c, 12);
                }
                zof zofVarM33 = zofVarA7.M();
                zof zofVarB35 = zV14 ? zofVarA7 : zofVarA7.B(zofVarM32);
                zof zofVarM34 = zofVarB.a(zofVarB2).M();
                if (!zV14) {
                    zofVarM31 = zofVarM32.M();
                }
                return new gh4(pg4Var13, zofVarM33, zofVarM34.a(zofVarA7).a(zofVarM32).B(zofVarM34).a(zofVarM31).a(zofVarM33).a(zofVarB35), new zof[]{zofVarB35}, 12);
            case 13:
                if (i()) {
                    return this;
                }
                boolean zY14 = zofVarB2.y();
                pg4 pg4Var14 = this.a;
                if (zY14) {
                    return pg4Var14.m();
                }
                zof zofVarM35 = zofVarArr[0];
                boolean zV15 = zofVarM35.v();
                zof zofVarM36 = zV15 ? zofVarM35 : zofVarM35.M();
                zof zofVarA8 = zV15 ? zofVarB.M().a(zofVarB) : zofVarB.a(zofVarM35).B(zofVarB);
                if (zofVarA8.y()) {
                    return new gh4(pg4Var14, zofVarA8, pg4Var14.c, 13);
                }
                zof zofVarM37 = zofVarA8.M();
                zof zofVarB36 = zV15 ? zofVarA8 : zofVarA8.B(zofVarM36);
                zof zofVarM38 = zofVarB.a(zofVarB2).M();
                if (!zV15) {
                    zofVarM35 = zofVarM36.M();
                }
                return new gh4(pg4Var14, zofVarM37, zofVarM38.a(zofVarA8).a(zofVarM36).B(zofVarM38).a(zofVarM35).a(zofVarM37).a(zofVarB36), new zof[]{zofVarB36}, 13);
            case 14:
                if (i()) {
                    return this;
                }
                boolean zY15 = zofVarB2.y();
                pg4 pg4Var15 = this.a;
                if (zY15) {
                    return pg4Var15.m();
                }
                zof zofVar14 = zofVarArr[0];
                boolean zV16 = zofVar14.v();
                zof zofVarB37 = zV16 ? zofVarB : zofVarB.B(zofVar14);
                zof zofVarM39 = zV16 ? zofVar14 : zofVar14.M();
                zof zofVarO12 = px3.o(zofVarB, zofVarB37, zofVarM39);
                if (zofVarO12.y()) {
                    return new gh4(pg4Var15, zofVarO12, pg4Var15.c.L(), 14);
                }
                zof zofVarM40 = zofVarO12.M();
                zof zofVarB38 = zV16 ? zofVarO12 : zofVarO12.B(zofVarM39);
                if (!zV16) {
                    zofVarB2 = zofVarB2.B(zofVar14);
                }
                return new gh4(pg4Var15, zofVarM40, zofVarB2.N(zofVarO12, zofVarB37).a(zofVarM40).a(zofVarB38), new zof[]{zofVarB38}, 14);
            case 15:
                if (i()) {
                    return this;
                }
                boolean zY16 = zofVarB2.y();
                pg4 pg4Var16 = this.a;
                if (zY16) {
                    return pg4Var16.m();
                }
                zof zofVarM41 = zofVarArr[0];
                boolean zV17 = zofVarM41.v();
                zof zofVarM42 = zV17 ? zofVarM41 : zofVarM41.M();
                zof zofVarA9 = zV17 ? zofVarB.M().a(zofVarB) : zofVarB.a(zofVarM41).B(zofVarB);
                if (zofVarA9.y()) {
                    return new gh4(pg4Var16, zofVarA9, pg4Var16.c, 15);
                }
                zof zofVarM43 = zofVarA9.M();
                zof zofVarB39 = zV17 ? zofVarA9 : zofVarA9.B(zofVarM42);
                zof zofVarM44 = zofVarB.a(zofVarB2).M();
                if (!zV17) {
                    zofVarM41 = zofVarM42.M();
                }
                return new gh4(pg4Var16, zofVarM43, zofVarM44.a(zofVarA9).a(zofVarM42).B(zofVarM44).a(zofVarM41).a(zofVarM43).a(zofVarB39), new zof[]{zofVarB39}, 15);
            case 16:
                if (i()) {
                    return this;
                }
                boolean zY17 = zofVarB2.y();
                pg4 pg4Var17 = this.a;
                if (zY17) {
                    return pg4Var17.m();
                }
                zof zofVar15 = zofVarArr[0];
                boolean zV18 = zofVar15.v();
                zof zofVarB40 = zV18 ? zofVarB : zofVarB.B(zofVar15);
                zof zofVarM45 = zV18 ? zofVar15 : zofVar15.M();
                zof zofVarO13 = px3.o(zofVarB, zofVarB40, zofVarM45);
                if (zofVarO13.y()) {
                    return new gh4(pg4Var17, zofVarO13, pg4Var17.c.L(), 16);
                }
                zof zofVarM46 = zofVarO13.M();
                zof zofVarB41 = zV18 ? zofVarO13 : zofVarO13.B(zofVarM45);
                if (!zV18) {
                    zofVarB2 = zofVarB2.B(zofVar15);
                }
                return new gh4(pg4Var17, zofVarM46, zofVarB2.N(zofVarO13, zofVarB40).a(zofVarM46).a(zofVarB41), new zof[]{zofVarB41}, 16);
            case 17:
                if (i()) {
                    return this;
                }
                boolean zY18 = zofVarB2.y();
                pg4 pg4Var18 = this.a;
                if (zY18) {
                    return pg4Var18.m();
                }
                zof zofVarM47 = zofVarArr[0];
                boolean zV19 = zofVarM47.v();
                zof zofVarM48 = zV19 ? zofVarM47 : zofVarM47.M();
                zof zofVarA10 = zV19 ? zofVarB.M().a(zofVarB) : zofVarB.a(zofVarM47).B(zofVarB);
                if (zofVarA10.y()) {
                    return new gh4(pg4Var18, zofVarA10, pg4Var18.c, 17);
                }
                zof zofVarM49 = zofVarA10.M();
                zof zofVarB42 = zV19 ? zofVarA10 : zofVarA10.B(zofVarM48);
                zof zofVarM50 = zofVarB.a(zofVarB2).M();
                if (!zV19) {
                    zofVarM47 = zofVarM48.M();
                }
                return new gh4(pg4Var18, zofVarM49, zofVarM50.a(zofVarA10).a(zofVarM48).B(zofVarM50).a(zofVarM47).a(zofVarM49).a(zofVarB42), new zof[]{zofVarB42}, 17);
            default:
                if (i()) {
                    return this;
                }
                tna tnaVar = (tna) zofVarB2;
                boolean zD = tkf.d(tnaVar.d);
                pg4 pg4Var19 = this.a;
                if (zD) {
                    return pg4Var19.m();
                }
                tna tnaVar2 = (tna) zofVarB;
                tna tnaVar3 = (tna) zofVarArr[0];
                long[] jArr = new long[9];
                long[] jArr2 = new long[9];
                boolean zV20 = tnaVar3.v();
                long[] jArr3 = tnaVar3.d;
                long[] jArrN = zV20 ? null : qlf.n(jArr3);
                long[] jArr4 = tnaVar2.d;
                if (jArrN != null) {
                    qlf.m(jArr4, jArrN, jArr);
                    qlf.p(jArr3, jArr2);
                    jArr4 = jArr;
                    jArr3 = jArr2;
                }
                long[] jArr5 = new long[9];
                qlf.p(tnaVar2.d, jArr5);
                qlf.c(jArr4, jArr3, jArr5);
                int i7 = 18;
                if (tkf.d(jArr5)) {
                    return new gh4(pg4Var19, new tna(jArr5), xna.m, i7);
                }
                long[] jArr6 = new long[18];
                qlf.l(jArr5, jArr4, jArr6);
                tna tnaVar4 = new tna(jArr);
                qlf.p(jArr5, jArr);
                tna tnaVar5 = new tna(jArr5);
                if (jArrN != null) {
                    qlf.k(jArr5, jArr3, jArr5);
                }
                long[] jArr7 = tnaVar.d;
                if (jArrN != null) {
                    qlf.m(jArr7, jArrN, jArr2);
                    jArr7 = jArr2;
                }
                long[] jArr8 = new long[18];
                qlf.i(jArr7, jArr8);
                qlf.d(jArr6, jArr8, jArr6);
                qlf.o(jArr6, jArr2);
                qlf.c(jArr, jArr5, jArr2);
                return new gh4(pg4Var19, tnaVar4, new tna(jArr2), new zof[]{tnaVar5}, 18);
        }
    }

    @Override // defpackage.hh4
    public final hh4 v(hh4 hh4Var) {
        int i = this.g;
        int i2 = 6;
        int i3 = 9;
        int i4 = 1;
        zof[] zofVarArr = this.d;
        zof zofVar = this.c;
        zof zofVar2 = this.b;
        int i5 = 0;
        switch (i) {
            case 0:
                if (!i()) {
                    if (hh4Var.i()) {
                        return u();
                    }
                    if (!zofVar2.y()) {
                        pg4 pg4Var = this.a;
                        if (pg4Var.f == 6) {
                            zof zofVar3 = hh4Var.b;
                            zof zofVar4 = hh4Var.d[0];
                            if (!zofVar3.y() && zofVar4.v()) {
                                zof zofVar5 = zofVarArr[0];
                                zof zofVar6 = hh4Var.c;
                                zof zofVarM = zofVar2.M();
                                zof zofVarM2 = zofVar.M();
                                zof zofVarM3 = zofVar5.M();
                                zof zofVarA = pg4Var.b.B(zofVarM3).a(zofVarM2).a(zofVar.B(zofVar5));
                                zof zofVarC = zofVar6.c();
                                zof zofVarD = pg4Var.b.a(zofVarC).B(zofVarM3).a(zofVarM2).D(zofVarA, zofVarM, zofVarM3);
                                zof zofVarB = zofVar3.B(zofVarM3);
                                zof zofVarM4 = zofVarB.a(zofVarA).M();
                                if (zofVarM4.y()) {
                                    return zofVarD.y() ? hh4Var.u() : pg4Var.m();
                                }
                                if (zofVarD.y()) {
                                    return new gh4(pg4Var, zofVarD, pg4Var.c.L(), i5);
                                }
                                zof zofVarB2 = zofVarD.M().B(zofVarB);
                                zof zofVarB3 = zofVarD.B(zofVarM4).B(zofVarM3);
                                return new gh4(pg4Var, zofVarB2, zofVarD.a(zofVarM4).M().D(zofVarA, zofVarC, zofVarB3), new zof[]{zofVarB3}, 0);
                            }
                        }
                        return u().a(hh4Var);
                    }
                }
                return hh4Var;
            case 1:
                if (!i()) {
                    if (hh4Var.i()) {
                        return u();
                    }
                    if (!zofVar2.y()) {
                        zof zofVar7 = hh4Var.b;
                        zof zofVarG = hh4Var.g();
                        if (zofVar7.y() || !zofVarG.v()) {
                            return u().a(hh4Var);
                        }
                        zof zofVar8 = zofVarArr[0];
                        zof zofVar9 = hh4Var.c;
                        zof zofVarM5 = zofVar2.M();
                        zof zofVarM6 = zofVar.M();
                        zof zofVarM7 = zofVar8.M();
                        zof zofVarB4 = zofVar.B(zofVar8);
                        pg4 pg4Var2 = this.a;
                        zof zofVarA2 = pg4Var2.b.B(zofVarM7).a(zofVarM6).a(zofVarB4);
                        zof zofVarC2 = zofVar9.c();
                        zof zofVarD2 = pg4Var2.b.a(zofVarC2).B(zofVarM7).a(zofVarM6).D(zofVarA2, zofVarM5, zofVarM7);
                        zof zofVarB5 = zofVar7.B(zofVarM7);
                        zof zofVarM8 = zofVarB5.a(zofVarA2).M();
                        if (zofVarM8.y()) {
                            return zofVarD2.y() ? hh4Var.u() : pg4Var2.m();
                        }
                        if (zofVarD2.y()) {
                            return new gh4(pg4Var2, zofVarD2, pg4Var2.c.L(), i4);
                        }
                        zof zofVarB6 = zofVarD2.M().B(zofVarB5);
                        zof zofVarB7 = zofVarD2.B(zofVarM8).B(zofVarM7);
                        return new gh4(pg4Var2, zofVarB6, zofVarD2.a(zofVarM8).M().D(zofVarA2, zofVarC2, zofVarB7), new zof[]{zofVarB7}, 1);
                    }
                }
                return hh4Var;
            case 2:
                if (!i()) {
                    if (hh4Var.i()) {
                        return u();
                    }
                    if (!zofVar2.y()) {
                        zof zofVar10 = hh4Var.b;
                        zof zofVarG2 = hh4Var.g();
                        if (zofVar10.y() || !zofVarG2.v()) {
                            return u().a(hh4Var);
                        }
                        zof zofVar11 = zofVarArr[0];
                        zof zofVar12 = hh4Var.c;
                        zof zofVarM9 = zofVar2.M();
                        zof zofVarM10 = zofVar.M();
                        zof zofVarM11 = zofVar11.M();
                        zof zofVarB8 = zofVar.B(zofVar11);
                        pg4 pg4Var3 = this.a;
                        zof zofVarA3 = pg4Var3.b.B(zofVarM11).a(zofVarM10).a(zofVarB8);
                        zof zofVarC3 = zofVar12.c();
                        zof zofVarD3 = pg4Var3.b.a(zofVarC3).B(zofVarM11).a(zofVarM10).D(zofVarA3, zofVarM9, zofVarM11);
                        zof zofVarB9 = zofVar10.B(zofVarM11);
                        zof zofVarM12 = zofVarB9.a(zofVarA3).M();
                        if (zofVarM12.y()) {
                            return zofVarD3.y() ? hh4Var.u() : pg4Var3.m();
                        }
                        if (zofVarD3.y()) {
                            return new gh4(pg4Var3, zofVarD3, pg4Var3.c.L(), 2);
                        }
                        zof zofVarB10 = zofVarD3.M().B(zofVarB9);
                        zof zofVarB11 = zofVarD3.B(zofVarM12).B(zofVarM11);
                        return new gh4(pg4Var3, zofVarB10, zofVarD3.a(zofVarM12).M().D(zofVarA3, zofVarC3, zofVarB11), new zof[]{zofVarB11}, 2);
                    }
                }
                return hh4Var;
            case 3:
                if (!i()) {
                    if (hh4Var.i()) {
                        return u();
                    }
                    if (!zofVar2.y()) {
                        zof zofVar13 = hh4Var.b;
                        zof zofVarG3 = hh4Var.g();
                        if (zofVar13.y() || !zofVarG3.v()) {
                            return u().a(hh4Var);
                        }
                        zof zofVar14 = zofVarArr[0];
                        zof zofVar15 = hh4Var.c;
                        zof zofVarM13 = zofVar2.M();
                        zof zofVarM14 = zofVar.M();
                        zof zofVarM15 = zofVar14.M();
                        zof zofVarB12 = zofVar.B(zofVar14);
                        pg4 pg4Var4 = this.a;
                        zof zofVarA4 = pg4Var4.b.B(zofVarM15).a(zofVarM14).a(zofVarB12);
                        zof zofVarC4 = zofVar15.c();
                        zof zofVarD4 = pg4Var4.b.a(zofVarC4).B(zofVarM15).a(zofVarM14).D(zofVarA4, zofVarM13, zofVarM15);
                        zof zofVarB13 = zofVar13.B(zofVarM15);
                        zof zofVarM16 = zofVarB13.a(zofVarA4).M();
                        if (zofVarM16.y()) {
                            return zofVarD4.y() ? hh4Var.u() : pg4Var4.m();
                        }
                        if (zofVarD4.y()) {
                            return new gh4(pg4Var4, zofVarD4, pg4Var4.c.L(), 3);
                        }
                        zof zofVarB14 = zofVarD4.M().B(zofVarB13);
                        zof zofVarB15 = zofVarD4.B(zofVarM16).B(zofVarM15);
                        return new gh4(pg4Var4, zofVarB14, zofVarD4.a(zofVarM16).M().D(zofVarA4, zofVarC4, zofVarB15), new zof[]{zofVarB15}, 3);
                    }
                }
                return hh4Var;
            case 4:
                if (!i()) {
                    if (hh4Var.i()) {
                        return u();
                    }
                    if (!zofVar2.y()) {
                        zof zofVar16 = hh4Var.b;
                        zof zofVarG4 = hh4Var.g();
                        if (zofVar16.y() || !zofVarG4.v()) {
                            return u().a(hh4Var);
                        }
                        zof zofVar17 = zofVarArr[0];
                        zof zofVar18 = hh4Var.c;
                        zof zofVarM17 = zofVar2.M();
                        zof zofVarM18 = zofVar.M();
                        zof zofVarM19 = zofVar17.M();
                        zof zofVarB16 = zofVar.B(zofVar17);
                        pg4 pg4Var5 = this.a;
                        zof zofVarA5 = pg4Var5.b.B(zofVarM19).a(zofVarM18).a(zofVarB16);
                        zof zofVarC5 = zofVar18.c();
                        zof zofVarD5 = pg4Var5.b.a(zofVarC5).B(zofVarM19).a(zofVarM18).D(zofVarA5, zofVarM17, zofVarM19);
                        zof zofVarB17 = zofVar16.B(zofVarM19);
                        zof zofVarM20 = zofVarB17.a(zofVarA5).M();
                        if (zofVarM20.y()) {
                            return zofVarD5.y() ? hh4Var.u() : pg4Var5.m();
                        }
                        if (zofVarD5.y()) {
                            return new gh4(pg4Var5, zofVarD5, pg4Var5.c.L(), 4);
                        }
                        zof zofVarB18 = zofVarD5.M().B(zofVarB17);
                        zof zofVarB19 = zofVarD5.B(zofVarM20).B(zofVarM19);
                        return new gh4(pg4Var5, zofVarB18, zofVarD5.a(zofVarM20).M().D(zofVarA5, zofVarC5, zofVarB19), new zof[]{zofVarB19}, 4);
                    }
                }
                return hh4Var;
            case 5:
                if (!i()) {
                    if (hh4Var.i()) {
                        return u();
                    }
                    if (!zofVar2.y()) {
                        zof zofVar19 = hh4Var.b;
                        zof zofVarG5 = hh4Var.g();
                        if (zofVar19.y() || !zofVarG5.v()) {
                            return u().a(hh4Var);
                        }
                        zof zofVar20 = zofVarArr[0];
                        zof zofVar21 = hh4Var.c;
                        zof zofVarM21 = zofVar2.M();
                        zof zofVarM22 = zofVar.M();
                        zof zofVarM23 = zofVar20.M();
                        zof zofVarA6 = zofVarM23.a(zofVarM22).a(zofVar.B(zofVar20));
                        zof zofVarD6 = zofVar21.B(zofVarM23).a(zofVarM22).D(zofVarA6, zofVarM21, zofVarM23);
                        zof zofVarB20 = zofVar19.B(zofVarM23);
                        zof zofVarM24 = zofVarB20.a(zofVarA6).M();
                        boolean zY = zofVarM24.y();
                        pg4 pg4Var6 = this.a;
                        boolean zY2 = zofVarD6.y();
                        if (zY) {
                            return zY2 ? hh4Var.u() : pg4Var6.m();
                        }
                        if (zY2) {
                            return new gh4(pg4Var6, zofVarD6, pg4Var6.c, 5);
                        }
                        zof zofVarB21 = zofVarD6.M().B(zofVarB20);
                        zof zofVarB22 = zofVarD6.B(zofVarM24).B(zofVarM23);
                        return new gh4(pg4Var6, zofVarB21, zofVarD6.a(zofVarM24).M().D(zofVarA6, zofVar21.c(), zofVarB22), new zof[]{zofVarB22}, 5);
                    }
                }
                return hh4Var;
            case 6:
                if (!i()) {
                    if (hh4Var.i()) {
                        return u();
                    }
                    if (!zofVar2.y()) {
                        zof zofVar22 = hh4Var.b;
                        zof zofVarG6 = hh4Var.g();
                        if (zofVar22.y() || !zofVarG6.v()) {
                            return u().a(hh4Var);
                        }
                        zof zofVar23 = zofVarArr[0];
                        zof zofVar24 = hh4Var.c;
                        zof zofVarM25 = zofVar2.M();
                        zof zofVarM26 = zofVar.M();
                        zof zofVarM27 = zofVar23.M();
                        zof zofVarB23 = zofVar.B(zofVar23);
                        pg4 pg4Var7 = this.a;
                        zof zofVarA7 = pg4Var7.b.B(zofVarM27).a(zofVarM26).a(zofVarB23);
                        zof zofVarC6 = zofVar24.c();
                        zof zofVarD7 = pg4Var7.b.a(zofVarC6).B(zofVarM27).a(zofVarM26).D(zofVarA7, zofVarM25, zofVarM27);
                        zof zofVarB24 = zofVar22.B(zofVarM27);
                        zof zofVarM28 = zofVarB24.a(zofVarA7).M();
                        if (zofVarM28.y()) {
                            return zofVarD7.y() ? hh4Var.u() : pg4Var7.m();
                        }
                        if (zofVarD7.y()) {
                            return new gh4(pg4Var7, zofVarD7, pg4Var7.c.L(), i2);
                        }
                        zof zofVarB25 = zofVarD7.M().B(zofVarB24);
                        zof zofVarB26 = zofVarD7.B(zofVarM28).B(zofVarM27);
                        return new gh4(pg4Var7, zofVarB25, zofVarD7.a(zofVarM28).M().D(zofVarA7, zofVarC6, zofVarB26), new zof[]{zofVarB26}, 6);
                    }
                }
                return hh4Var;
            case 7:
                if (!i()) {
                    if (hh4Var.i()) {
                        return u();
                    }
                    if (!zofVar2.y()) {
                        zof zofVar25 = hh4Var.b;
                        zof zofVarG7 = hh4Var.g();
                        if (zofVar25.y() || !zofVarG7.v()) {
                            return u().a(hh4Var);
                        }
                        zof zofVar26 = zofVarArr[0];
                        zof zofVar27 = hh4Var.c;
                        zof zofVarM29 = zofVar2.M();
                        zof zofVarM30 = zofVar.M();
                        zof zofVarM31 = zofVar26.M();
                        zof zofVarA8 = zofVarM31.a(zofVarM30).a(zofVar.B(zofVar26));
                        zof zofVarD8 = zofVar27.B(zofVarM31).a(zofVarM30).D(zofVarA8, zofVarM29, zofVarM31);
                        zof zofVarB27 = zofVar25.B(zofVarM31);
                        zof zofVarM32 = zofVarB27.a(zofVarA8).M();
                        boolean zY3 = zofVarM32.y();
                        pg4 pg4Var8 = this.a;
                        boolean zY4 = zofVarD8.y();
                        if (zY3) {
                            return zY4 ? hh4Var.u() : pg4Var8.m();
                        }
                        if (zY4) {
                            return new gh4(pg4Var8, zofVarD8, pg4Var8.c.L(), 7);
                        }
                        zof zofVarB28 = zofVarD8.M().B(zofVarB27);
                        zof zofVarB29 = zofVarD8.B(zofVarM32).B(zofVarM31);
                        return new gh4(pg4Var8, zofVarB28, zofVarD8.a(zofVarM32).M().D(zofVarA8, zofVar27.c(), zofVarB29), new zof[]{zofVarB29}, 7);
                    }
                }
                return hh4Var;
            case 8:
                if (!i()) {
                    if (hh4Var.i()) {
                        return u();
                    }
                    if (!zofVar2.y()) {
                        zof zofVar28 = hh4Var.b;
                        zof zofVarG8 = hh4Var.g();
                        if (zofVar28.y() || !zofVarG8.v()) {
                            return u().a(hh4Var);
                        }
                        zof zofVar29 = zofVarArr[0];
                        zof zofVar30 = hh4Var.c;
                        zof zofVarM33 = zofVar2.M();
                        zof zofVarM34 = zofVar.M();
                        zof zofVarM35 = zofVar29.M();
                        zof zofVarB30 = zofVar.B(zofVar29);
                        pg4 pg4Var9 = this.a;
                        zof zofVarA9 = pg4Var9.b.B(zofVarM35).a(zofVarM34).a(zofVarB30);
                        zof zofVarC7 = zofVar30.c();
                        zof zofVarD9 = pg4Var9.b.a(zofVarC7).B(zofVarM35).a(zofVarM34).D(zofVarA9, zofVarM33, zofVarM35);
                        zof zofVarB31 = zofVar28.B(zofVarM35);
                        zof zofVarM36 = zofVarB31.a(zofVarA9).M();
                        if (zofVarM36.y()) {
                            return zofVarD9.y() ? hh4Var.u() : pg4Var9.m();
                        }
                        if (zofVarD9.y()) {
                            return new gh4(pg4Var9, zofVarD9, pg4Var9.c.L(), 8);
                        }
                        zof zofVarB32 = zofVarD9.M().B(zofVarB31);
                        zof zofVarB33 = zofVarD9.B(zofVarM36).B(zofVarM35);
                        return new gh4(pg4Var9, zofVarB32, zofVarD9.a(zofVarM36).M().D(zofVarA9, zofVarC7, zofVarB33), new zof[]{zofVarB33}, 8);
                    }
                }
                return hh4Var;
            case 9:
                if (!i()) {
                    if (hh4Var.i()) {
                        return u();
                    }
                    if (!zofVar2.y()) {
                        zof zofVar31 = hh4Var.b;
                        zof zofVarG9 = hh4Var.g();
                        if (zofVar31.y() || !zofVarG9.v()) {
                            return u().a(hh4Var);
                        }
                        zof zofVar32 = zofVarArr[0];
                        zof zofVar33 = hh4Var.c;
                        zof zofVarM37 = zofVar2.M();
                        zof zofVarM38 = zofVar.M();
                        zof zofVarM39 = zofVar32.M();
                        zof zofVarB34 = zofVar.B(zofVar32);
                        pg4 pg4Var10 = this.a;
                        zof zofVarA10 = pg4Var10.b.B(zofVarM39).a(zofVarM38).a(zofVarB34);
                        zof zofVarC8 = zofVar33.c();
                        zof zofVarD10 = pg4Var10.b.a(zofVarC8).B(zofVarM39).a(zofVarM38).D(zofVarA10, zofVarM37, zofVarM39);
                        zof zofVarB35 = zofVar31.B(zofVarM39);
                        zof zofVarM40 = zofVarB35.a(zofVarA10).M();
                        if (zofVarM40.y()) {
                            return zofVarD10.y() ? hh4Var.u() : pg4Var10.m();
                        }
                        if (zofVarD10.y()) {
                            return new gh4(pg4Var10, zofVarD10, pg4Var10.c.L(), i3);
                        }
                        zof zofVarB36 = zofVarD10.M().B(zofVarB35);
                        zof zofVarB37 = zofVarD10.B(zofVarM40).B(zofVarM39);
                        return new gh4(pg4Var10, zofVarB36, zofVarD10.a(zofVarM40).M().D(zofVarA10, zofVarC8, zofVarB37), new zof[]{zofVarB37}, 9);
                    }
                }
                return hh4Var;
            case 10:
                if (!i()) {
                    if (hh4Var.i()) {
                        return u();
                    }
                    if (!zofVar2.y()) {
                        zof zofVar34 = hh4Var.b;
                        zof zofVarG10 = hh4Var.g();
                        if (zofVar34.y() || !zofVarG10.v()) {
                            return u().a(hh4Var);
                        }
                        zof zofVar35 = zofVarArr[0];
                        zof zofVar36 = hh4Var.c;
                        zof zofVarM41 = zofVar2.M();
                        zof zofVarM42 = zofVar.M();
                        zof zofVarM43 = zofVar35.M();
                        zof zofVarA11 = zofVarM42.a(zofVar.B(zofVar35));
                        zof zofVarC9 = zofVar36.c();
                        zof zofVarD11 = zofVarC9.B(zofVarM43).a(zofVarM42).D(zofVarA11, zofVarM41, zofVarM43);
                        zof zofVarB38 = zofVar34.B(zofVarM43);
                        zof zofVarM44 = zofVarB38.a(zofVarA11).M();
                        boolean zY5 = zofVarM44.y();
                        pg4 pg4Var11 = this.a;
                        boolean zY6 = zofVarD11.y();
                        if (zY5) {
                            return zY6 ? hh4Var.u() : pg4Var11.m();
                        }
                        if (zY6) {
                            return new gh4(pg4Var11, zofVarD11, pg4Var11.c, 10);
                        }
                        zof zofVarB39 = zofVarD11.M().B(zofVarB38);
                        zof zofVarB40 = zofVarD11.B(zofVarM44).B(zofVarM43);
                        return new gh4(pg4Var11, zofVarB39, zofVarD11.a(zofVarM44).M().D(zofVarA11, zofVarC9, zofVarB40), new zof[]{zofVarB40}, 10);
                    }
                }
                return hh4Var;
            case 11:
                if (!i()) {
                    if (hh4Var.i()) {
                        return u();
                    }
                    if (!zofVar2.y()) {
                        zof zofVar37 = hh4Var.b;
                        zof zofVarG11 = hh4Var.g();
                        if (zofVar37.y() || !zofVarG11.v()) {
                            return u().a(hh4Var);
                        }
                        zof zofVar38 = zofVarArr[0];
                        zof zofVar39 = hh4Var.c;
                        zof zofVarM45 = zofVar2.M();
                        zof zofVarM46 = zofVar.M();
                        zof zofVarM47 = zofVar38.M();
                        zof zofVarA12 = zofVarM47.a(zofVarM46).a(zofVar.B(zofVar38));
                        zof zofVarD12 = zofVar39.B(zofVarM47).a(zofVarM46).D(zofVarA12, zofVarM45, zofVarM47);
                        zof zofVarB41 = zofVar37.B(zofVarM47);
                        zof zofVarM48 = zofVarB41.a(zofVarA12).M();
                        boolean zY7 = zofVarM48.y();
                        pg4 pg4Var12 = this.a;
                        boolean zY8 = zofVarD12.y();
                        if (zY7) {
                            return zY8 ? hh4Var.u() : pg4Var12.m();
                        }
                        if (zY8) {
                            return new gh4(pg4Var12, zofVarD12, pg4Var12.c.L(), 11);
                        }
                        zof zofVarB42 = zofVarD12.M().B(zofVarB41);
                        zof zofVarB43 = zofVarD12.B(zofVarM48).B(zofVarM47);
                        return new gh4(pg4Var12, zofVarB42, zofVarD12.a(zofVarM48).M().D(zofVarA12, zofVar39.c(), zofVarB43), new zof[]{zofVarB43}, 11);
                    }
                }
                return hh4Var;
            case 12:
                if (!i()) {
                    if (hh4Var.i()) {
                        return u();
                    }
                    if (!zofVar2.y()) {
                        zof zofVar40 = hh4Var.b;
                        zof zofVarG12 = hh4Var.g();
                        if (zofVar40.y() || !zofVarG12.v()) {
                            return u().a(hh4Var);
                        }
                        zof zofVar41 = zofVarArr[0];
                        zof zofVar42 = hh4Var.c;
                        zof zofVarM49 = zofVar2.M();
                        zof zofVarM50 = zofVar.M();
                        zof zofVarM51 = zofVar41.M();
                        zof zofVarA13 = zofVarM50.a(zofVar.B(zofVar41));
                        zof zofVarC10 = zofVar42.c();
                        zof zofVarD13 = zofVarC10.B(zofVarM51).a(zofVarM50).D(zofVarA13, zofVarM49, zofVarM51);
                        zof zofVarB44 = zofVar40.B(zofVarM51);
                        zof zofVarM52 = zofVarB44.a(zofVarA13).M();
                        boolean zY9 = zofVarM52.y();
                        pg4 pg4Var13 = this.a;
                        boolean zY10 = zofVarD13.y();
                        if (zY9) {
                            return zY10 ? hh4Var.u() : pg4Var13.m();
                        }
                        if (zY10) {
                            return new gh4(pg4Var13, zofVarD13, pg4Var13.c, 12);
                        }
                        zof zofVarB45 = zofVarD13.M().B(zofVarB44);
                        zof zofVarB46 = zofVarD13.B(zofVarM52).B(zofVarM51);
                        return new gh4(pg4Var13, zofVarB45, zofVarD13.a(zofVarM52).M().D(zofVarA13, zofVarC10, zofVarB46), new zof[]{zofVarB46}, 12);
                    }
                }
                return hh4Var;
            case 13:
                if (!i()) {
                    if (hh4Var.i()) {
                        return u();
                    }
                    if (!zofVar2.y()) {
                        zof zofVar43 = hh4Var.b;
                        zof zofVarG13 = hh4Var.g();
                        if (zofVar43.y() || !zofVarG13.v()) {
                            return u().a(hh4Var);
                        }
                        zof zofVar44 = zofVarArr[0];
                        zof zofVar45 = hh4Var.c;
                        zof zofVarM53 = zofVar2.M();
                        zof zofVarM54 = zofVar.M();
                        zof zofVarM55 = zofVar44.M();
                        zof zofVarA14 = zofVarM54.a(zofVar.B(zofVar44));
                        zof zofVarC11 = zofVar45.c();
                        zof zofVarD14 = zofVarC11.B(zofVarM55).a(zofVarM54).D(zofVarA14, zofVarM53, zofVarM55);
                        zof zofVarB47 = zofVar43.B(zofVarM55);
                        zof zofVarM56 = zofVarB47.a(zofVarA14).M();
                        boolean zY11 = zofVarM56.y();
                        pg4 pg4Var14 = this.a;
                        boolean zY12 = zofVarD14.y();
                        if (zY11) {
                            return zY12 ? hh4Var.u() : pg4Var14.m();
                        }
                        if (zY12) {
                            return new gh4(pg4Var14, zofVarD14, pg4Var14.c, 13);
                        }
                        zof zofVarB48 = zofVarD14.M().B(zofVarB47);
                        zof zofVarB49 = zofVarD14.B(zofVarM56).B(zofVarM55);
                        return new gh4(pg4Var14, zofVarB48, zofVarD14.a(zofVarM56).M().D(zofVarA14, zofVarC11, zofVarB49), new zof[]{zofVarB49}, 13);
                    }
                }
                return hh4Var;
            case 14:
                if (!i()) {
                    if (hh4Var.i()) {
                        return u();
                    }
                    if (!zofVar2.y()) {
                        zof zofVar46 = hh4Var.b;
                        zof zofVarG14 = hh4Var.g();
                        if (zofVar46.y() || !zofVarG14.v()) {
                            return u().a(hh4Var);
                        }
                        zof zofVar47 = zofVarArr[0];
                        zof zofVar48 = hh4Var.c;
                        zof zofVarM57 = zofVar2.M();
                        zof zofVarM58 = zofVar.M();
                        zof zofVarM59 = zofVar47.M();
                        zof zofVarA15 = zofVarM59.a(zofVarM58).a(zofVar.B(zofVar47));
                        zof zofVarD15 = zofVar48.B(zofVarM59).a(zofVarM58).D(zofVarA15, zofVarM57, zofVarM59);
                        zof zofVarB50 = zofVar46.B(zofVarM59);
                        zof zofVarM60 = zofVarB50.a(zofVarA15).M();
                        boolean zY13 = zofVarM60.y();
                        pg4 pg4Var15 = this.a;
                        boolean zY14 = zofVarD15.y();
                        if (zY13) {
                            return zY14 ? hh4Var.u() : pg4Var15.m();
                        }
                        if (zY14) {
                            return new gh4(pg4Var15, zofVarD15, pg4Var15.c.L(), 14);
                        }
                        zof zofVarB51 = zofVarD15.M().B(zofVarB50);
                        zof zofVarB52 = zofVarD15.B(zofVarM60).B(zofVarM59);
                        return new gh4(pg4Var15, zofVarB51, zofVarD15.a(zofVarM60).M().D(zofVarA15, zofVar48.c(), zofVarB52), new zof[]{zofVarB52}, 14);
                    }
                }
                return hh4Var;
            case 15:
                if (!i()) {
                    if (hh4Var.i()) {
                        return u();
                    }
                    if (!zofVar2.y()) {
                        zof zofVar49 = hh4Var.b;
                        zof zofVarG15 = hh4Var.g();
                        if (zofVar49.y() || !zofVarG15.v()) {
                            return u().a(hh4Var);
                        }
                        zof zofVar50 = zofVarArr[0];
                        zof zofVar51 = hh4Var.c;
                        zof zofVarM61 = zofVar2.M();
                        zof zofVarM62 = zofVar.M();
                        zof zofVarM63 = zofVar50.M();
                        zof zofVarA16 = zofVarM62.a(zofVar.B(zofVar50));
                        zof zofVarC12 = zofVar51.c();
                        zof zofVarD16 = zofVarC12.B(zofVarM63).a(zofVarM62).D(zofVarA16, zofVarM61, zofVarM63);
                        zof zofVarB53 = zofVar49.B(zofVarM63);
                        zof zofVarM64 = zofVarB53.a(zofVarA16).M();
                        boolean zY15 = zofVarM64.y();
                        pg4 pg4Var16 = this.a;
                        boolean zY16 = zofVarD16.y();
                        if (zY15) {
                            return zY16 ? hh4Var.u() : pg4Var16.m();
                        }
                        if (zY16) {
                            return new gh4(pg4Var16, zofVarD16, pg4Var16.c, 15);
                        }
                        zof zofVarB54 = zofVarD16.M().B(zofVarB53);
                        zof zofVarB55 = zofVarD16.B(zofVarM64).B(zofVarM63);
                        return new gh4(pg4Var16, zofVarB54, zofVarD16.a(zofVarM64).M().D(zofVarA16, zofVarC12, zofVarB55), new zof[]{zofVarB55}, 15);
                    }
                }
                return hh4Var;
            case 16:
                if (!i()) {
                    if (hh4Var.i()) {
                        return u();
                    }
                    if (!zofVar2.y()) {
                        zof zofVar52 = hh4Var.b;
                        zof zofVarG16 = hh4Var.g();
                        if (zofVar52.y() || !zofVarG16.v()) {
                            return u().a(hh4Var);
                        }
                        zof zofVar53 = zofVarArr[0];
                        zof zofVar54 = hh4Var.c;
                        zof zofVarM65 = zofVar2.M();
                        zof zofVarM66 = zofVar.M();
                        zof zofVarM67 = zofVar53.M();
                        zof zofVarA17 = zofVarM67.a(zofVarM66).a(zofVar.B(zofVar53));
                        zof zofVarD17 = zofVar54.B(zofVarM67).a(zofVarM66).D(zofVarA17, zofVarM65, zofVarM67);
                        zof zofVarB56 = zofVar52.B(zofVarM67);
                        zof zofVarM68 = zofVarB56.a(zofVarA17).M();
                        boolean zY17 = zofVarM68.y();
                        pg4 pg4Var17 = this.a;
                        boolean zY18 = zofVarD17.y();
                        if (zY17) {
                            return zY18 ? hh4Var.u() : pg4Var17.m();
                        }
                        if (zY18) {
                            return new gh4(pg4Var17, zofVarD17, pg4Var17.c.L(), 16);
                        }
                        zof zofVarB57 = zofVarD17.M().B(zofVarB56);
                        zof zofVarB58 = zofVarD17.B(zofVarM68).B(zofVarM67);
                        return new gh4(pg4Var17, zofVarB57, zofVarD17.a(zofVarM68).M().D(zofVarA17, zofVar54.c(), zofVarB58), new zof[]{zofVarB58}, 16);
                    }
                }
                return hh4Var;
            case 17:
                if (!i()) {
                    if (hh4Var.i()) {
                        return u();
                    }
                    if (!zofVar2.y()) {
                        zof zofVar55 = hh4Var.b;
                        zof zofVarG17 = hh4Var.g();
                        if (zofVar55.y() || !zofVarG17.v()) {
                            return u().a(hh4Var);
                        }
                        zof zofVar56 = zofVarArr[0];
                        zof zofVar57 = hh4Var.c;
                        zof zofVarM69 = zofVar2.M();
                        zof zofVarM70 = zofVar.M();
                        zof zofVarM71 = zofVar56.M();
                        zof zofVarA18 = zofVarM70.a(zofVar.B(zofVar56));
                        zof zofVarC13 = zofVar57.c();
                        zof zofVarD18 = zofVarC13.B(zofVarM71).a(zofVarM70).D(zofVarA18, zofVarM69, zofVarM71);
                        zof zofVarB59 = zofVar55.B(zofVarM71);
                        zof zofVarM72 = zofVarB59.a(zofVarA18).M();
                        boolean zY19 = zofVarM72.y();
                        pg4 pg4Var18 = this.a;
                        boolean zY20 = zofVarD18.y();
                        if (zY19) {
                            return zY20 ? hh4Var.u() : pg4Var18.m();
                        }
                        if (zY20) {
                            return new gh4(pg4Var18, zofVarD18, pg4Var18.c, 17);
                        }
                        zof zofVarB60 = zofVarD18.M().B(zofVarB59);
                        zof zofVarB61 = zofVarD18.B(zofVarM72).B(zofVarM71);
                        return new gh4(pg4Var18, zofVarB60, zofVarD18.a(zofVarM72).M().D(zofVarA18, zofVarC13, zofVarB61), new zof[]{zofVarB61}, 17);
                    }
                }
                return hh4Var;
            default:
                if (!i()) {
                    if (hh4Var.i()) {
                        return u();
                    }
                    tna tnaVar = (tna) zofVar2;
                    if (!tkf.d(tnaVar.d)) {
                        tna tnaVar2 = (tna) hh4Var.b;
                        tna tnaVar3 = (tna) hh4Var.g();
                        if (tkf.d(tnaVar2.d) || !tnaVar3.v()) {
                            return u().a(hh4Var);
                        }
                        tna tnaVar4 = (tna) zofVar;
                        tna tnaVar5 = (tna) zofVarArr[0];
                        tna tnaVar6 = (tna) hh4Var.c;
                        long[] jArr = new long[9];
                        long[] jArr2 = new long[9];
                        long[] jArr3 = new long[9];
                        long[] jArr4 = new long[9];
                        qlf.p(tnaVar.d, jArr);
                        qlf.p(tnaVar4.d, jArr2);
                        qlf.p(tnaVar5.d, jArr3);
                        qlf.k(tnaVar4.d, tnaVar5.d, jArr4);
                        qlf.c(jArr3, jArr2, jArr4);
                        long[] jArrN = qlf.n(jArr3);
                        qlf.m(tnaVar6.d, jArrN, jArr3);
                        qlf.a(jArr3, jArr2, jArr3);
                        int i6 = 18;
                        long[] jArr5 = new long[18];
                        qlf.l(jArr3, jArr4, jArr5);
                        long[] jArr6 = new long[18];
                        qlf.g(jArr, jArrN, jArr6);
                        qlf.d(jArr5, jArr6, jArr5);
                        qlf.o(jArr5, jArr3);
                        qlf.m(tnaVar2.d, jArrN, jArr);
                        qlf.a(jArr, jArr4, jArr2);
                        qlf.p(jArr2, jArr2);
                        boolean zD = tkf.d(jArr2);
                        pg4 pg4Var19 = this.a;
                        boolean zD2 = tkf.d(jArr3);
                        if (zD) {
                            return zD2 ? hh4Var.u() : pg4Var19.m();
                        }
                        if (zD2) {
                            return new gh4(pg4Var19, new tna(jArr3), xna.m, i6);
                        }
                        tna tnaVar7 = new tna();
                        long[] jArr7 = new long[9];
                        tnaVar7.d = jArr7;
                        qlf.p(jArr3, jArr7);
                        qlf.k(jArr7, jArr, jArr7);
                        tna tnaVar8 = new tna(jArr);
                        qlf.k(jArr3, jArr2, jArr);
                        qlf.m(jArr, jArrN, jArr);
                        tna tnaVar9 = new tna(jArr2);
                        qlf.a(jArr3, jArr2, jArr2);
                        qlf.p(jArr2, jArr2);
                        for (int i7 = 0; i7 < 18; i7++) {
                            jArr5[i7] = 0;
                        }
                        qlf.l(tnaVar9.d, jArr4, jArr5);
                        long[] jArr8 = tnaVar6.d;
                        jArr4[0] = jArr8[0] ^ 1;
                        for (int i8 = 1; i8 < 9; i8++) {
                            jArr4[i8] = jArr8[i8];
                        }
                        qlf.l(jArr4, tnaVar8.d, jArr5);
                        qlf.o(jArr5, tnaVar9.d);
                        return new gh4(pg4Var19, tnaVar7, tnaVar9, new zof[]{tnaVar8}, 18);
                    }
                }
                return hh4Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gh4(pg4 pg4Var, zof zofVar, zof zofVar2, zof[] zofVarArr, int i) {
        super(pg4Var, zofVar, zofVar2, zofVarArr);
        this.g = i;
    }
}
