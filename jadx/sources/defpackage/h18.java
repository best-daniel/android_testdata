package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class h18 extends t08 implements dw6, oc4, tta {
    public f18 C1;
    public int D1;
    public su E1;
    public f5c F1;
    public long G1;

    @Override // defpackage.tta
    public final void J0(eua euaVar) {
        euaVar.getClass();
        su suVar = this.E1;
        if (suVar == null) {
            suVar = new su(this.C1.c);
        }
        fq6[] fq6VarArr = cua.a;
        euaVar.a(aua.C, kv2.m(suVar));
    }

    @Override // defpackage.dw6
    public final ks7 d(ls7 ls7Var, fs7 fs7Var, long j) {
        su suVarL;
        int iCeil;
        int iJ;
        fs7Var.getClass();
        boolean zD = bd3.d(j);
        int i = Integer.MAX_VALUE;
        int iH = zD ? bd3.h(j) : Integer.MAX_VALUE;
        int i2 = 1;
        int i3 = 0;
        if (iH != this.D1 || this.E1 == null) {
            if (zD && (i = iH - this.C1.h) < 0) {
                i = 0;
            }
            f18 f18Var = this.C1;
            String str = f18Var.c;
            int i4 = f18Var.d;
            jhb jhbVar = f18Var.f;
            String str2 = f18Var.g;
            g18 g18Var = new g18(this, i, i3);
            w65 w65Var = m1c.a;
            String string = null;
            if (i4 > 0 && i > 0 && !((Boolean) g18Var.invoke(new su(str), Integer.valueOf(i4))).booleanValue()) {
                char[] charArray = str.toCharArray();
                charArray.getClass();
                int length = charArray.length;
                int i5 = 0;
                while (i5 < length) {
                    int i6 = ((i5 + length) + i2) / 2;
                    String string2 = sob.k0(new String(charArray, 0, i6)).toString();
                    qu quVar = new qu();
                    quVar.e(string2 + "… ");
                    int iK = quVar.k(jhbVar);
                    try {
                        quVar.e(str2);
                        quVar.g(iK);
                        if (((Boolean) g18Var.invoke(quVar.l(), Integer.valueOf(i4))).booleanValue()) {
                            i5 = i6;
                        } else {
                            length = i6 - 1;
                        }
                        i2 = 1;
                    } catch (Throwable th) {
                        quVar.g(iK);
                        throw th;
                    }
                }
                string = sob.k0(new String(charArray, 0, i5)).toString();
            }
            if (string == null) {
                suVarL = new su(this.C1.c);
            } else {
                qu quVar2 = new qu();
                quVar2.e(string.concat("… "));
                int iK2 = quVar2.k(this.C1.f);
                try {
                    quVar2.e(this.C1.g);
                    quVar2.g(iK2);
                    suVarL = quVar2.l();
                } catch (Throwable th2) {
                    quVar2.g(iK2);
                    throw th2;
                }
            }
            if (!suVarL.equals(this.E1)) {
                this.E1 = suVarL;
                gwe.d(this);
            }
            this.D1 = iH;
        }
        su suVar = this.E1;
        if (suVar == null) {
            suVar = new su(this.C1.c);
        }
        su suVar2 = suVar;
        f18 f18Var2 = this.C1;
        f5c f5cVarB = l5c.b(f18Var2.b, suVar2, f18Var2.e, 2, false, f18Var2.d, dd3.b(0, iH, 0, 0, 13), null, null, null, 1960);
        long j2 = f5cVarB.c;
        if (f5cVarB != this.F1) {
            this.F1 = f5cVarB;
            pof.b(this);
        }
        int i7 = f5cVarB.b.f;
        float fMin = Float.POSITIVE_INFINITY;
        float fMax = Float.NEGATIVE_INFINITY;
        for (int i8 = 0; i8 < i7; i8++) {
            fMin = Math.min(fMin, f5cVarB.f(i8));
            fMax = Math.max(fMax, f5cVarB.g(i8));
        }
        int iFloor = Math.abs(fMin) <= Float.MAX_VALUE ? (int) Math.floor(fMin) : 0;
        if (Math.abs(fMax) <= Float.MAX_VALUE) {
            iCeil = ((int) Math.ceil(fMax)) - iFloor;
            if (iCeil < 0) {
                iCeil = 0;
            }
        } else {
            iCeil = (int) (j2 >> 32);
        }
        if (zD) {
            iJ = bd3.h(j);
        } else {
            iJ = bd3.j(j);
            if (iCeil >= iJ) {
                iJ = iCeil;
            }
        }
        int i9 = (int) (j2 & 4294967295L);
        int iD = pj1.d(i9, bd3.i(j), bd3.g(j));
        long jA = this.C1.i.a((((long) iCeil) << 32) | (((long) i9) & 4294967295L), (((long) iJ) << 32) | (((long) iD) & 4294967295L), ls7Var.getLayoutDirection());
        this.G1 = (((long) Float.floatToRawIntBits((int) (jA & 4294967295L))) & 4294967295L) | (((long) Float.floatToRawIntBits(((int) (jA >> 32)) - iFloor)) << 32);
        if (!((iJ >= 0) & (iD >= 0))) {
            q86.a("width and height must be >= 0");
        }
        return ls7Var.w(iJ, iD, cn4.a, new e2(fs7Var.z(dd3.h(iJ, iJ, iD, iD)), 21));
    }

    @Override // defpackage.oc4
    public final void w0(nw6 nw6Var) {
        nw6Var.a();
        f5c f5cVar = this.F1;
        if (f5cVar != null) {
            caf.c(nw6Var, f5cVar, this.G1);
        }
    }
}
