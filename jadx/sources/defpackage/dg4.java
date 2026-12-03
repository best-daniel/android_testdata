package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public final class dg4 extends prf {
    public final BigInteger a;

    public dg4(BigInteger bigInteger) {
        this.a = bigInteger;
    }

    @Override // defpackage.prf
    public final hh4 d(hh4 hh4Var, BigInteger bigInteger) {
        int i;
        pg4 pg4Var = hh4Var.a;
        BigInteger bigInteger2 = this.a;
        if (bigInteger2 == null) {
            bigInteger2 = pg4Var.d;
        }
        if (bigInteger2 == null) {
            oq3.j("constant-time multiplier requires a known group order");
            return null;
        }
        int i2 = 0;
        if (!bigInteger2.testBit(0)) {
            oq3.j("constant-time multiplier requires an odd group order");
            return null;
        }
        if (bigInteger.bitLength() > bigInteger2.bitLength()) {
            oq3.j("constant-time multiplier doesn't support scalars larger than the curve order");
            return null;
        }
        int iBitLength = bigInteger2.bitLength();
        int i3 = iBitLength >= 384 ? 6 : iBitLength >= 192 ? 5 : 4;
        int iBitLength2 = bigInteger2.bitLength();
        int i4 = iBitLength2 + 1;
        char c = ' ';
        int i5 = (iBitLength2 + 32) >>> 5;
        int i6 = i5 << 5;
        int[] iArrL = ukf.l(i6, bigInteger);
        int[] iArrL2 = ukf.l(i6, bigInteger2);
        int[] iArr = new int[i5];
        ukf.a(i5, iArrL, iArrL2, iArr);
        int i7 = 1;
        int i8 = -(iArrL[0] & 1);
        for (int i9 = 0; i9 < i5; i9++) {
            iArrL[i9] = (iArrL[i9] & i8) | (iArr[i9] & (~i8));
        }
        int i10 = ((i4 + i3) - 1) / i3;
        int[] iArr2 = new int[i10];
        int i11 = (1 << (i3 + 1)) - 1;
        int i12 = 1 << i3;
        int i13 = 0;
        while (true) {
            i = i10 - 1;
            if (i13 >= i) {
                break;
            }
            int i14 = (iArrL[i2] & i11) - i12;
            iArr2[i13] = i14;
            int i15 = -i14;
            char c2 = c;
            int[] iArr3 = iArrL;
            long j = ((long) (i15 >> 31)) & 4294967295L;
            int i16 = i2;
            long j2 = (((long) iArr3[i2]) & 4294967295L) + (((long) i15) & 4294967295L);
            iArr3[i16] = (int) j2;
            long j3 = j2 >>> c2;
            int i17 = i7;
            while (i17 < i5) {
                int i18 = i7;
                long j4 = (((long) iArr3[i17]) & 4294967295L) + j + j3;
                iArr3[i17] = (int) j4;
                j3 = j4 >>> c2;
                i17++;
                i7 = i18;
                i12 = i12;
            }
            int i19 = i7;
            int i20 = i12;
            int i21 = i5;
            int i22 = i16;
            while (true) {
                i21--;
                if (i21 >= 0) {
                    int i23 = iArr3[i21];
                    iArr3[i21] = (i22 << (-i3)) | (i23 >>> i3);
                    i22 = i23;
                }
            }
            i13++;
            c = c2;
            iArrL = iArr3;
            i2 = i16;
            i7 = i19;
            i12 = i20;
        }
        int i24 = i2;
        int i25 = i7;
        iArr2[i] = iArrL[i24];
        int i26 = i3 - 1;
        int i27 = i25 << i26;
        int i28 = i27 << 1;
        hh4[] hh4VarArr = new hh4[i28];
        hh4VarArr[i24] = hh4Var;
        if (i27 > i25) {
            hh4 hh4VarU = hh4Var.u();
            for (int i29 = 1; i29 < i27; i29++) {
                hh4VarArr[i29] = hh4VarArr[i29 - 1].a(hh4VarU);
            }
        }
        int i30 = i24;
        pg4Var.p(hh4VarArr, i30, i27, null);
        while (i30 < i27) {
            hh4VarArr[i27 + i30] = hh4VarArr[i30].k();
            i30++;
        }
        orf orfVarB = pg4Var.b(hh4VarArr, i28);
        int i31 = iArr2[i];
        int i32 = i31 >> 31;
        hh4 hh4VarD = orfVarB.d((((i31 ^ i32) - i32) >>> 1) | ((i32 & 1) << i26));
        for (int i33 = i10 - 2; i33 >= 0; i33--) {
            hh4 hh4VarT = hh4VarD.t(i3);
            int i34 = iArr2[i33];
            int i35 = i34 >> 31;
            hh4VarD = hh4VarT.a(orfVarB.d((((i34 ^ i35) - i35) >>> 1) | ((i35 & 1) << i26)));
        }
        return hh4VarD;
    }
}
