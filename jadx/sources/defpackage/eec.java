package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class eec {
    public static final eec e = new eec(0, 0, new Object[0], null);
    public int a;
    public int b;
    public final jr6 c;
    public Object[] d;

    public eec(int i, int i2, Object[] objArr, jr6 jr6Var) {
        this.a = i;
        this.b = i2;
        this.c = jr6Var;
        this.d = objArr;
    }

    public static eec j(int i, Object obj, Object obj2, int i2, Object obj3, Object obj4, int i3, jr6 jr6Var) {
        if (i3 > 30) {
            return new eec(0, 0, new Object[]{obj, obj2, obj3, obj4}, jr6Var);
        }
        int iH = tcf.h(i, i3);
        int iH2 = tcf.h(i2, i3);
        if (iH != iH2) {
            return new eec((1 << iH) | (1 << iH2), 0, iH < iH2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, jr6Var);
        }
        return new eec(0, 1 << iH, new Object[]{j(i, obj, obj2, i2, obj3, obj4, i3 + 5, jr6Var)}, jr6Var);
    }

    public final Object[] a(int i, int i2, int i3, Object obj, Object obj2, int i4, jr6 jr6Var) {
        Object obj3 = this.d[i];
        eec eecVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i), i3, obj, obj2, i4 + 5, jr6Var);
        int iT = t(i2);
        int i5 = iT + 1;
        Object[] objArr = this.d;
        Object[] objArr2 = new Object[objArr.length - 1];
        x40.p(0, i, 6, objArr, objArr2);
        x40.n(i, i + 2, i5, objArr, objArr2);
        objArr2[iT - 1] = eecVarJ;
        x40.n(iT, i5, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public final int b() {
        if (this.b == 0) {
            return this.d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.a);
        int length = this.d.length;
        for (int i = iBitCount * 2; i < length; i++) {
            iBitCount += s(i).b();
        }
        return iBitCount;
    }

    public final boolean c(Object obj) {
        qa6 qa6VarK = pj1.k(pj1.m(0, this.d.length), 2);
        int i = qa6VarK.a;
        int i2 = qa6VarK.b;
        int i3 = qa6VarK.c;
        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
            while (!rg6.d(obj, this.d[i])) {
                if (i != i2) {
                    i += i3;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(int i, Object obj, int i2) {
        int iH = 1 << tcf.h(i, i2);
        if (h(iH)) {
            return rg6.d(obj, this.d[f(iH)]);
        }
        if (!i(iH)) {
            return false;
        }
        eec eecVarS = s(t(iH));
        return i2 == 30 ? eecVarS.c(obj) : eecVarS.d(i, obj, i2 + 5);
    }

    public final boolean e(eec eecVar) {
        if (this == eecVar) {
            return true;
        }
        if (this.b == eecVar.b && this.a == eecVar.a) {
            int length = this.d.length;
            for (int i = 0; i < length; i++) {
                if (this.d[i] == eecVar.d[i]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(int i) {
        return Integer.bitCount(this.a & (i - 1)) * 2;
    }

    public final Object g(int i, Object obj, int i2) {
        int iH = 1 << tcf.h(i, i2);
        if (h(iH)) {
            int iF = f(iH);
            if (rg6.d(obj, this.d[iF])) {
                return x(iF);
            }
            return null;
        }
        if (!i(iH)) {
            return null;
        }
        eec eecVarS = s(t(iH));
        if (i2 != 30) {
            return eecVarS.g(i, obj, i2 + 5);
        }
        qa6 qa6VarK = pj1.k(pj1.m(0, eecVarS.d.length), 2);
        int i3 = qa6VarK.a;
        int i4 = qa6VarK.b;
        int i5 = qa6VarK.c;
        if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
            return null;
        }
        while (!rg6.d(obj, eecVarS.d[i3])) {
            if (i3 == i4) {
                return null;
            }
            i3 += i5;
        }
        return eecVarS.x(i3);
    }

    public final boolean h(int i) {
        return (this.a & i) != 0;
    }

    public final boolean i(int i) {
        return (this.b & i) != 0;
    }

    public final eec k(int i, jx8 jx8Var) {
        jx8Var.c(jx8Var.f - 1);
        jx8Var.d = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != jx8Var.b) {
            return new eec(0, 0, tcf.l(i, objArr), jx8Var.b);
        }
        this.d = tcf.l(i, objArr);
        return this;
    }

    public final eec l(int i, Object obj, Object obj2, int i2, jx8 jx8Var) {
        jx8 jx8Var2;
        eec eecVarL;
        int iH = 1 << tcf.h(i, i2);
        boolean zH = h(iH);
        jr6 jr6Var = this.c;
        if (zH) {
            int iF = f(iH);
            if (!rg6.d(obj, this.d[iF])) {
                jx8Var.c(jx8Var.f + 1);
                jr6 jr6Var2 = jx8Var.b;
                if (jr6Var != jr6Var2) {
                    return new eec(this.a ^ iH, this.b | iH, a(iF, iH, i, obj, obj2, i2, jr6Var2), jr6Var2);
                }
                this.d = a(iF, iH, i, obj, obj2, i2, jr6Var2);
                this.a ^= iH;
                this.b |= iH;
                return this;
            }
            jx8Var.d = x(iF);
            if (x(iF) == obj2) {
                return this;
            }
            if (jr6Var == jx8Var.b) {
                this.d[iF + 1] = obj2;
                return this;
            }
            jx8Var.e++;
            Object[] objArr = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            objArrCopyOf[iF + 1] = obj2;
            return new eec(this.a, this.b, objArrCopyOf, jx8Var.b);
        }
        if (!i(iH)) {
            jx8Var.c(jx8Var.f + 1);
            jr6 jr6Var3 = jx8Var.b;
            int iF2 = f(iH);
            Object[] objArr2 = this.d;
            if (jr6Var != jr6Var3) {
                return new eec(this.a | iH, this.b, tcf.i(objArr2, iF2, obj, obj2), jr6Var3);
            }
            this.d = tcf.i(objArr2, iF2, obj, obj2);
            this.a |= iH;
            return this;
        }
        int iT = t(iH);
        eec eecVarS = s(iT);
        if (i2 == 30) {
            qa6 qa6VarK = pj1.k(pj1.m(0, eecVarS.d.length), 2);
            int i3 = qa6VarK.a;
            int i4 = qa6VarK.b;
            int i5 = qa6VarK.c;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (!rg6.d(obj, eecVarS.d[i3])) {
                        if (i3 == i4) {
                            jx8Var.c(jx8Var.f + 1);
                            eecVarL = new eec(0, 0, tcf.i(eecVarS.d, 0, obj, obj2), jx8Var.b);
                            break;
                        }
                        i3 += i5;
                    } else {
                        jx8Var.d = eecVarS.x(i3);
                        if (eecVarS.c != jx8Var.b) {
                            jx8Var.e++;
                            Object[] objArr3 = eecVarS.d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length);
                            objArrCopyOf2[i3 + 1] = obj2;
                            eecVarL = new eec(0, 0, objArrCopyOf2, jx8Var.b);
                            break;
                        }
                        eecVarS.d[i3 + 1] = obj2;
                        eecVarL = eecVarS;
                        break;
                    }
                }
            } else {
                jx8Var.c(jx8Var.f + 1);
                eecVarL = new eec(0, 0, tcf.i(eecVarS.d, 0, obj, obj2), jx8Var.b);
                break;
            }
            jx8Var2 = jx8Var;
        } else {
            jx8Var2 = jx8Var;
            eecVarL = eecVarS.l(i, obj, obj2, i2 + 5, jx8Var2);
        }
        return eecVarS == eecVarL ? this : r(iT, eecVarL, jx8Var2.b);
    }

    public final eec m(eec eecVar, int i, o24 o24Var, jx8 jx8Var) {
        eec eecVar2;
        Object[] objArr;
        eec eecVarJ;
        if (this == eecVar) {
            o24Var.a += b();
            return this;
        }
        int i2 = 0;
        if (i > 30) {
            jr6 jr6Var = jx8Var.b;
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + eecVar.d.length);
            int length = this.d.length;
            qa6 qa6VarK = pj1.k(pj1.m(0, eecVar.d.length), 2);
            int i3 = qa6VarK.a;
            int i4 = qa6VarK.b;
            int i5 = qa6VarK.c;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (c(eecVar.d[i3])) {
                        o24Var.a++;
                    } else {
                        Object[] objArr3 = eecVar.d;
                        objArrCopyOf[length] = objArr3[i3];
                        objArrCopyOf[length + 1] = objArr3[i3 + 1];
                        length += 2;
                    }
                    if (i3 == i4) {
                        break;
                    }
                    i3 += i5;
                }
            }
            if (length != this.d.length) {
                if (length != eecVar.d.length) {
                    return length == objArrCopyOf.length ? new eec(0, 0, objArrCopyOf, jr6Var) : new eec(0, 0, Arrays.copyOf(objArrCopyOf, length), jr6Var);
                }
            }
            return this;
        }
        int i6 = this.b | eecVar.b;
        int i7 = this.a;
        int i8 = eecVar.a;
        int i9 = (i7 ^ i8) & (~i6);
        int i10 = i7 & i8;
        int i11 = i9;
        while (i10 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i10);
            if (rg6.d(this.d[f(iLowestOneBit)], eecVar.d[eecVar.f(iLowestOneBit)])) {
                i11 |= iLowestOneBit;
            } else {
                i6 |= iLowestOneBit;
            }
            i10 ^= iLowestOneBit;
        }
        if ((i6 & i11) != 0) {
            h69.b("Check failed.");
        }
        if (rg6.d(this.c, jx8Var.b) && this.a == i11 && this.b == i6) {
            eecVar2 = this;
        } else {
            eecVar2 = new eec(i11, i6, new Object[Integer.bitCount(i6) + (Integer.bitCount(i11) * 2)], null);
        }
        int i12 = i6;
        int i13 = 0;
        while (i12 != 0) {
            int iLowestOneBit2 = Integer.lowestOneBit(i12);
            Object[] objArr4 = eecVar2.d;
            int length2 = (objArr4.length - 1) - i13;
            if (i(iLowestOneBit2)) {
                eecVarJ = s(t(iLowestOneBit2));
                if (eecVar.i(iLowestOneBit2)) {
                    eecVarJ = eecVarJ.m(eecVar.s(eecVar.t(iLowestOneBit2)), i + 5, o24Var, jx8Var);
                    objArr = objArr4;
                } else if (eecVar.h(iLowestOneBit2)) {
                    int iF = eecVar.f(iLowestOneBit2);
                    Object obj = eecVar.d[iF];
                    Object objX = eecVar.x(iF);
                    int i14 = jx8Var.f;
                    objArr = objArr4;
                    eecVarJ = eecVarJ.l(obj != null ? obj.hashCode() : i2, obj, objX, i + 5, jx8Var);
                    if (jx8Var.f == i14) {
                        o24Var.a++;
                    }
                } else {
                    objArr = objArr4;
                }
            } else {
                objArr = objArr4;
                if (eecVar.i(iLowestOneBit2)) {
                    eec eecVarS = eecVar.s(eecVar.t(iLowestOneBit2));
                    if (h(iLowestOneBit2)) {
                        int iF2 = f(iLowestOneBit2);
                        Object obj2 = this.d[iF2];
                        int i15 = i + 5;
                        if (eecVarS.d(obj2 != null ? obj2.hashCode() : 0, obj2, i15)) {
                            o24Var.a++;
                            eecVarJ = eecVarS;
                        } else {
                            eecVarJ = eecVarS.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(iF2), i15, jx8Var);
                        }
                    } else {
                        eecVarJ = eecVarS;
                    }
                } else {
                    int iF3 = f(iLowestOneBit2);
                    Object obj3 = this.d[iF3];
                    Object objX2 = x(iF3);
                    int iF4 = eecVar.f(iLowestOneBit2);
                    Object obj4 = eecVar.d[iF4];
                    eecVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, objX2, obj4 != null ? obj4.hashCode() : 0, obj4, eecVar.x(iF4), i + 5, jx8Var.b);
                }
            }
            objArr[length2] = eecVarJ;
            i13++;
            i12 ^= iLowestOneBit2;
            i2 = 0;
        }
        int i16 = 0;
        while (i11 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i11);
            int i17 = i16 * 2;
            if (eecVar.h(iLowestOneBit3)) {
                int iF5 = eecVar.f(iLowestOneBit3);
                Object[] objArr5 = eecVar2.d;
                objArr5[i17] = eecVar.d[iF5];
                objArr5[i17 + 1] = eecVar.x(iF5);
                if (h(iLowestOneBit3)) {
                    o24Var.a++;
                }
            } else {
                int iF6 = f(iLowestOneBit3);
                Object[] objArr6 = eecVar2.d;
                objArr6[i17] = this.d[iF6];
                objArr6[i17 + 1] = x(iF6);
            }
            i16++;
            i11 ^= iLowestOneBit3;
        }
        if (!e(eecVar2)) {
            return eecVar.e(eecVar2) ? eecVar : eecVar2;
        }
        return this;
    }

    public final eec n(int i, Object obj, int i2, jx8 jx8Var) {
        eec eecVarN;
        int iH = 1 << tcf.h(i, i2);
        if (h(iH)) {
            int iF = f(iH);
            if (rg6.d(obj, this.d[iF])) {
                return p(iF, iH, jx8Var);
            }
        } else if (i(iH)) {
            int iT = t(iH);
            eec eecVarS = s(iT);
            if (i2 == 30) {
                qa6 qa6VarK = pj1.k(pj1.m(0, eecVarS.d.length), 2);
                int i3 = qa6VarK.a;
                int i4 = qa6VarK.b;
                int i5 = qa6VarK.c;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (true) {
                        if (!rg6.d(obj, eecVarS.d[i3])) {
                            if (i3 == i4) {
                                eecVarN = eecVarS;
                                break;
                            }
                            i3 += i5;
                        } else {
                            eecVarN = eecVarS.k(i3, jx8Var);
                            break;
                        }
                    }
                } else {
                    eecVarN = eecVarS;
                    break;
                }
            } else {
                eecVarN = eecVarS.n(i, obj, i2 + 5, jx8Var);
            }
            return q(eecVarS, eecVarN, iT, iH, jx8Var.b);
        }
        return this;
    }

    public final eec o(int i, Object obj, Object obj2, int i2, jx8 jx8Var) {
        jx8 jx8Var2;
        eec eecVarO;
        int iH = 1 << tcf.h(i, i2);
        if (h(iH)) {
            int iF = f(iH);
            return (rg6.d(obj, this.d[iF]) && rg6.d(obj2, x(iF))) ? p(iF, iH, jx8Var) : this;
        }
        if (!i(iH)) {
            return this;
        }
        int iT = t(iH);
        eec eecVarS = s(iT);
        if (i2 == 30) {
            qa6 qa6VarK = pj1.k(pj1.m(0, eecVarS.d.length), 2);
            int i3 = qa6VarK.a;
            int i4 = qa6VarK.b;
            int i5 = qa6VarK.c;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (!rg6.d(obj, eecVarS.d[i3]) || !rg6.d(obj2, eecVarS.x(i3))) {
                        if (i3 == i4) {
                            eecVarO = eecVarS;
                            break;
                        }
                        i3 += i5;
                    } else {
                        eecVarO = eecVarS.k(i3, jx8Var);
                        break;
                    }
                }
            } else {
                eecVarO = eecVarS;
                break;
            }
            jx8Var2 = jx8Var;
        } else {
            jx8Var2 = jx8Var;
            eecVarO = eecVarS.o(i, obj, obj2, i2 + 5, jx8Var2);
        }
        return q(eecVarS, eecVarO, iT, iH, jx8Var2.b);
    }

    public final eec p(int i, int i2, jx8 jx8Var) {
        jx8Var.c(jx8Var.f - 1);
        jx8Var.d = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != jx8Var.b) {
            return new eec(i2 ^ this.a, this.b, tcf.l(i, objArr), jx8Var.b);
        }
        this.d = tcf.l(i, objArr);
        this.a ^= i2;
        return this;
    }

    public final eec q(eec eecVar, eec eecVar2, int i, int i2, jr6 jr6Var) {
        jr6 jr6Var2 = this.c;
        if (eecVar2 != null) {
            return (jr6Var2 == jr6Var || eecVar != eecVar2) ? r(i, eecVar2, jr6Var) : this;
        }
        Object[] objArr = this.d;
        if (objArr.length == 1) {
            return null;
        }
        if (jr6Var2 != jr6Var) {
            return new eec(this.a, this.b ^ i2, tcf.m(i, objArr), jr6Var);
        }
        this.d = tcf.m(i, objArr);
        this.b ^= i2;
        return this;
    }

    public final eec r(int i, eec eecVar, jr6 jr6Var) {
        Object[] objArr = this.d;
        if (objArr.length == 1 && eecVar.d.length == 2 && eecVar.b == 0) {
            eecVar.a = this.b;
            return eecVar;
        }
        if (this.c == jr6Var) {
            objArr[i] = eecVar;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = eecVar;
        return new eec(this.a, this.b, objArrCopyOf, jr6Var);
    }

    public final eec s(int i) {
        Object obj = this.d[i];
        obj.getClass();
        return (eec) obj;
    }

    public final int t(int i) {
        return (this.d.length - 1) - Integer.bitCount(this.b & (i - 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c5, code lost:
    
        if (r14 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ce, code lost:
    
        if (r14 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d1, code lost:
    
        r14.c = w(r7, r2, (defpackage.eec) r14.c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00db, code lost:
    
        return r14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.the u(int r14, java.lang.Object r15, java.lang.Object r16, int r17) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eec.u(int, java.lang.Object, java.lang.Object, int):the");
    }

    public final eec v(int i, Object obj, int i2) {
        eec eecVarV;
        int iH = 1 << tcf.h(i, i2);
        if (h(iH)) {
            int iF = f(iH);
            if (!rg6.d(obj, this.d[iF])) {
                return this;
            }
            Object[] objArr = this.d;
            if (objArr.length != 2) {
                return new eec(this.a ^ iH, this.b, tcf.l(iF, objArr), null);
            }
        } else {
            if (!i(iH)) {
                return this;
            }
            int iT = t(iH);
            eec eecVarS = s(iT);
            if (i2 == 30) {
                qa6 qa6VarK = pj1.k(pj1.m(0, eecVarS.d.length), 2);
                int i3 = qa6VarK.a;
                int i4 = qa6VarK.b;
                int i5 = qa6VarK.c;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (true) {
                        if (!rg6.d(obj, eecVarS.d[i3])) {
                            if (i3 == i4) {
                                eecVarV = eecVarS;
                                break;
                            }
                            i3 += i5;
                        } else {
                            Object[] objArr2 = eecVarS.d;
                            if (objArr2.length != 2) {
                                eecVarV = new eec(0, 0, tcf.l(i3, objArr2), null);
                                break;
                            }
                            eecVarV = null;
                            break;
                        }
                    }
                } else {
                    eecVarV = eecVarS;
                    break;
                }
            } else {
                eecVarV = eecVarS.v(i, obj, i2 + 5);
            }
            if (eecVarV != null) {
                return eecVarS != eecVarV ? w(iT, iH, eecVarV) : this;
            }
            Object[] objArr3 = this.d;
            if (objArr3.length != 1) {
                return new eec(this.a, this.b ^ iH, tcf.m(iT, objArr3), null);
            }
        }
        return null;
    }

    public final eec w(int i, int i2, eec eecVar) {
        Object[] objArr = eecVar.d;
        if (objArr.length != 2 || eecVar.b != 0) {
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            objArrCopyOf[i] = eecVar;
            return new eec(this.a, this.b, objArrCopyOf, null);
        }
        if (this.d.length == 1) {
            eecVar.a = this.b;
            return eecVar;
        }
        int iF = f(i2);
        Object[] objArr3 = this.d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        x40.n(i + 2, i + 1, objArr3.length, objArrCopyOf2, objArrCopyOf2);
        x40.n(iF + 2, iF, i, objArrCopyOf2, objArrCopyOf2);
        objArrCopyOf2[iF] = obj;
        objArrCopyOf2[iF + 1] = obj2;
        return new eec(this.a ^ i2, this.b ^ i2, objArrCopyOf2, null);
    }

    public final Object x(int i) {
        return this.d[i + 1];
    }
}
