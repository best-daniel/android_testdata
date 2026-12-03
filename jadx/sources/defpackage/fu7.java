package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Pair;
import android.view.accessibility.CaptioningManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fu7 {
    public final pq7 a;
    public final Object b;
    public final y8a[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public gu7 g;
    public final boolean[] h;
    public final boolean[] i;
    public final dq0[] j;
    public final tw3 k;
    public final bv7 l;
    public fu7 m;
    public gbc n;
    public rbc o;
    public long p;

    public fu7(dq0[] dq0VarArr, long j, tw3 tw3Var, zr2 zr2Var, bv7 bv7Var, gu7 gu7Var, rbc rbcVar) {
        this.j = dq0VarArr;
        this.p = j;
        this.k = tw3Var;
        this.l = bv7Var;
        mu7 mu7Var = gu7Var.a;
        Object obj = mu7Var.a;
        this.b = obj;
        this.g = gu7Var;
        this.n = gbc.d;
        this.o = rbcVar;
        this.c = new y8a[dq0VarArr.length];
        this.h = new boolean[dq0VarArr.length];
        this.i = new boolean[dq0VarArr.length];
        long j2 = gu7Var.b;
        bv7Var.getClass();
        int i = r49.k;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        mu7 mu7VarA = mu7Var.a(pair.second);
        av7 av7Var = (av7) bv7Var.e.get(obj2);
        av7Var.getClass();
        bv7Var.h.add(av7Var);
        zu7 zu7Var = (zu7) bv7Var.g.get(av7Var);
        if (zu7Var != null) {
            zu7Var.a.d(zu7Var.b);
        }
        av7Var.c.add(mu7VarA);
        pq7 pq7VarA = av7Var.a.a(mu7VarA, zr2Var, j2);
        bv7Var.d.put(pq7VarA, av7Var);
        bv7Var.c();
        this.a = pq7VarA;
    }

    public final long a(rbc rbcVar, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        dq0[] dq0VarArr;
        boolean[] zArr3;
        y8a[] y8aVarArr;
        mu4[] mu4VarArr = (mu4[]) rbcVar.d;
        int i = 0;
        while (true) {
            int i2 = rbcVar.b;
            zArr2 = this.i;
            boolean z2 = true;
            if (i >= i2) {
                break;
            }
            if (z || !rbcVar.y(this.o, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        int i3 = 0;
        while (true) {
            dq0VarArr = this.j;
            int length = dq0VarArr.length;
            zArr3 = zArr2;
            y8aVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (dq0VarArr[i3].b == -2) {
                y8aVarArr[i3] = null;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = rbcVar;
        c();
        long jC = this.a.c(mu4VarArr, zArr3, y8aVarArr, zArr, j);
        for (int i4 = 0; i4 < dq0VarArr.length; i4++) {
            if (dq0VarArr[i4].b == -2 && this.o.z(i4)) {
                y8aVarArr[i4] = new i08();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < y8aVarArr.length; i5++) {
            if (y8aVarArr[i5] != null) {
                crf.q(rbcVar.z(i5));
                if (dq0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                crf.q(mu4VarArr[i5] == null);
            }
        }
        return jC;
    }

    public final void b() {
        if (this.m != null) {
            return;
        }
        int i = 0;
        while (true) {
            rbc rbcVar = this.o;
            if (i >= rbcVar.b) {
                return;
            }
            boolean z = rbcVar.z(i);
            mu4 mu4Var = ((mu4[]) this.o.d)[i];
            if (z && mu4Var != null) {
                mu4Var.f();
            }
            i++;
        }
    }

    public final void c() {
        if (this.m != null) {
            return;
        }
        int i = 0;
        while (true) {
            rbc rbcVar = this.o;
            if (i >= rbcVar.b) {
                return;
            }
            boolean z = rbcVar.z(i);
            mu4 mu4Var = ((mu4[]) this.o.d)[i];
            if (z && mu4Var != null) {
                mu4Var.d();
            }
            i++;
        }
    }

    public final long d() {
        if (!this.e) {
            return this.g.b;
        }
        long jQ = this.f ? this.a.q() : Long.MIN_VALUE;
        return jQ == Long.MIN_VALUE ? this.g.e : jQ;
    }

    public final long e() {
        return this.g.b + this.p;
    }

    public final void f(float f, b8c b8cVar, boolean z) {
        this.e = true;
        this.n = this.a.o();
        rbc rbcVarJ = j(f, b8cVar, z);
        gu7 gu7Var = this.g;
        long jMax = gu7Var.b;
        long j = gu7Var.e;
        if (j != -9223372036854775807L && jMax >= j) {
            jMax = Math.max(0L, j - 1);
        }
        long jA = a(rbcVarJ, jMax, false, new boolean[this.j.length]);
        long j2 = this.p;
        gu7 gu7Var2 = this.g;
        this.p = (gu7Var2.b - jA) + j2;
        this.g = gu7Var2.b(jA, gu7Var2.c);
    }

    public final boolean g() {
        if (this.e) {
            return !this.f || this.a.q() == Long.MIN_VALUE;
        }
        return false;
    }

    public final boolean h() {
        if (this.e) {
            return g() || d() - this.g.b >= -9223372036854775807L;
        }
        return false;
    }

    public final void i() {
        b();
        bv7 bv7Var = this.l;
        pq7 pq7Var = this.a;
        try {
            IdentityHashMap identityHashMap = bv7Var.d;
            av7 av7Var = (av7) identityHashMap.remove(pq7Var);
            av7Var.getClass();
            av7Var.a.m(pq7Var);
            av7Var.c.remove(pq7Var.a);
            if (!identityHashMap.isEmpty()) {
                bv7Var.c();
            }
            bv7Var.d(av7Var);
        } catch (RuntimeException e) {
            q8f.q("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x02ed  */
    public final rbc j(float f, b8c b8cVar, boolean z) {
        String str;
        String str2;
        up9 up9VarU;
        xc xcVar;
        int i;
        int[] iArr;
        int i2;
        int i3;
        int[] iArr2;
        String languageTag;
        CaptioningManager captioningManager;
        Locale locale;
        Pair pairK;
        final boolean z2;
        Context context;
        int[] iArr3;
        final tw3 tw3Var = this.k;
        dq0[] dq0VarArr = this.j;
        gbc gbcVar = this.n;
        tw3Var.getClass();
        int i4 = 1;
        int[] iArr4 = new int[dq0VarArr.length + 1];
        int length = dq0VarArr.length + 1;
        fbc[][] fbcVarArr = new fbc[length][];
        int[][][] iArr5 = new int[dq0VarArr.length + 1][][];
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = gbcVar.a;
            fbcVarArr[i5] = new fbc[i6];
            iArr5[i5] = new int[i6][];
        }
        int length2 = dq0VarArr.length;
        final int[] iArr6 = new int[length2];
        for (int i7 = 0; i7 < length2; i7++) {
            iArr6[i7] = dq0VarArr[i7].E();
        }
        int i8 = 0;
        while (i8 < gbcVar.a) {
            fbc fbcVarA = gbcVar.a(i8);
            int i9 = fbcVarA.c == 5 ? i4 : 0;
            int length3 = dq0VarArr.length;
            int i10 = i4;
            int i11 = 0;
            int i12 = 0;
            while (i11 < dq0VarArr.length) {
                dq0 dq0Var = dq0VarArr[i11];
                gbc gbcVar2 = gbcVar;
                int[] iArr7 = iArr4;
                int iMax = 0;
                for (int i13 = 0; i13 < fbcVarA.a; i13++) {
                    iMax = Math.max(iMax, dq0Var.D(fbcVarA.d[i13]) & 7);
                }
                int i14 = iArr7[i11] == 0 ? i10 : 0;
                if (iMax > i12 || (iMax == i12 && i9 != 0 && i10 == 0 && i14 != 0)) {
                    i12 = iMax;
                    i10 = i14;
                    length3 = i11;
                }
                i11++;
                gbcVar = gbcVar2;
                iArr4 = iArr7;
            }
            gbc gbcVar3 = gbcVar;
            int[] iArr8 = iArr4;
            if (length3 == dq0VarArr.length) {
                iArr3 = new int[fbcVarA.a];
            } else {
                dq0 dq0Var2 = dq0VarArr[length3];
                int[] iArr9 = new int[fbcVarA.a];
                for (int i15 = 0; i15 < fbcVarA.a; i15++) {
                    iArr9[i15] = dq0Var2.D(fbcVarA.d[i15]);
                }
                iArr3 = iArr9;
            }
            int i16 = iArr8[length3];
            fbcVarArr[length3][i16] = fbcVarA;
            iArr5[length3][i16] = iArr3;
            iArr8[length3] = i16 + 1;
            i8++;
            gbcVar = gbcVar3;
            iArr4 = iArr8;
            i4 = i10;
        }
        int[] iArr10 = iArr4;
        int i17 = i4;
        gbc[] gbcVarArr = new gbc[dq0VarArr.length];
        String[] strArr = new String[dq0VarArr.length];
        int[] iArr11 = new int[dq0VarArr.length];
        for (int i18 = 0; i18 < dq0VarArr.length; i18++) {
            int i19 = iArr10[i18];
            gbcVarArr[i18] = new gbc((fbc[]) mmc.K(i19, fbcVarArr[i18]));
            iArr5[i18] = (int[][]) mmc.K(i19, iArr5[i18]);
            strArr[i18] = dq0VarArr[i18].h();
            iArr11[i18] = dq0VarArr[i18].b;
        }
        int[] iArr12 = iArr11;
        gq7 gq7Var = new gq7(iArr12, gbcVarArr, iArr6, iArr5, new gbc((fbc[]) mmc.K(iArr10[dq0VarArr.length], fbcVarArr[dq0VarArr.length])));
        tw3Var.g = Thread.currentThread();
        Boolean boolValueOf = tw3Var.j;
        if (boolValueOf == null && (context = tw3Var.c) != null) {
            boolValueOf = Boolean.valueOf(mmc.G(context));
            tw3Var.j = boolValueOf;
        }
        if (tw3Var.f.C && Build.VERSION.SDK_INT >= 32 && tw3Var.h == null) {
            tw3Var.h = new m30(tw3Var.c, new hw3(tw3Var, 0), boolValueOf);
        }
        int i20 = gq7Var.a;
        lu4[] lu4VarArr = new lu4[i20];
        tw3.c(gq7Var, tw3Var.f, lu4VarArr);
        tw3.a(gq7Var, tw3Var.f, lu4VarArr);
        tw3.b(gq7Var, tw3Var.f, lu4VarArr);
        final ow3 ow3Var = tw3Var.f;
        Context context2 = tw3Var.c;
        int i21 = gq7Var.a;
        Pair pairE = tw3.e(lu4VarArr, i17);
        if (pairE == null) {
            int i22 = 0;
            while (true) {
                if (i22 >= i21) {
                    z2 = false;
                    break;
                }
                if (2 == iArr12[i22] && gbcVarArr[i22].a > 0) {
                    z2 = true;
                    break;
                }
                i22++;
            }
            pairE = tw3.k(1, gq7Var, iArr5, new qw3() { // from class: jw3
                @Override // defpackage.qw3
                public final up9 a(int i23, fbc fbcVar, int[] iArr13) {
                    tw3 tw3Var2 = tw3Var;
                    tw3Var2.getClass();
                    ow3 ow3Var2 = ow3Var;
                    gw3 gw3Var = new gw3(tw3Var2, ow3Var2);
                    int i24 = iArr6[i23];
                    x56 x56VarO = b66.o();
                    for (int i25 = 0; i25 < fbcVar.a; i25++) {
                        x56VarO.b(new kw3(i23, fbcVar, i25, ow3Var2, iArr13[i25], z2, gw3Var, i24));
                    }
                    return x56VarO.g();
                }
            }, new cp(7));
            if (pairE != null) {
                lu4VarArr[((Integer) pairE.second).intValue()] = (lu4) pairE.first;
            }
        }
        if (pairE == null) {
            str = null;
        } else {
            lu4 lu4Var = (lu4) pairE.first;
            str = lu4Var.a.d[lu4Var.b[0]].d;
        }
        Pair pairE2 = tw3.e(lu4VarArr, 2);
        Pair pairE3 = tw3.e(lu4VarArr, 4);
        if (pairE2 == null && pairE3 == null) {
            ow3Var.q.getClass();
            str2 = str;
            Pair pairK2 = tw3.k(2, gq7Var, iArr5, new o12(ow3Var, str, iArr6, (!ow3Var.g || context2 == null) ? null : mmc.p(context2), 3), new cp(6));
            if (pairK2 == null) {
                ow3Var.q.getClass();
                pairK = tw3.k(4, gq7Var, iArr5, new iw3(ow3Var), new cp(5));
            } else {
                pairK = null;
            }
            if (pairK != null) {
                lu4VarArr[((Integer) pairK.second).intValue()] = (lu4) pairK.first;
            } else if (pairK2 != null) {
                lu4VarArr[((Integer) pairK2.second).intValue()] = (lu4) pairK2.first;
            }
        } else {
            str2 = str;
        }
        if (tw3.e(lu4VarArr, 3) == null) {
            ow3Var.q.getClass();
            if (!ow3Var.t || context2 == null || (captioningManager = (CaptioningManager) context2.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                languageTag = null;
            } else {
                String str3 = mmc.a;
                languageTag = locale.toLanguageTag();
            }
            Pair pairK3 = tw3.k(3, gq7Var, iArr5, new ev3(1, ow3Var, str2, languageTag), new cp(8));
            if (pairK3 != null) {
                lu4VarArr[((Integer) pairK3.second).intValue()] = (lu4) pairK3.first;
            }
        }
        ow3Var.q.getClass();
        h66 h66Var = new h66(4);
        int iA = dq0.a(0, 0, 0, 0);
        int i23 = 0;
        while (i23 < i20) {
            lu4 lu4Var2 = lu4VarArr[i23];
            if (lu4Var2 != null) {
                fbc fbcVar = lu4Var2.a;
                if (ow3Var.G.get(i23)) {
                    i3 = i23;
                } else {
                    i3 = i23;
                    if (!ow3Var.x.contains(Integer.valueOf(fbcVar.c))) {
                        h66Var.g(fbcVar.b);
                        int i24 = 0;
                        while (true) {
                            int[] iArr13 = lu4Var2.b;
                            iArr2 = iArr12;
                            if (i24 < iArr13.length) {
                                String str4 = fbcVar.d[iArr13[i24]].n;
                                if (str4 != null) {
                                    h66Var.b(str4);
                                }
                                i24++;
                                iArr12 = iArr2;
                            }
                        }
                    }
                }
                iArr2 = iArr12;
            } else {
                i3 = i23;
                iArr2 = iArr12;
            }
            i23 = i3 + 1;
            iArr12 = iArr2;
        }
        int[] iArr14 = iArr12;
        i66 i66VarI = h66Var.i();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i25 = 0;
        while (i25 < i21) {
            if (iArr14[i25] != 5) {
                i2 = i25;
            } else {
                gbc gbcVar4 = gbcVarArr[i25];
                i2 = i25;
                int i26 = 0;
                while (i26 < gbcVar4.a) {
                    fbc fbcVarA2 = gbcVar4.a(i26);
                    arrayList.add(fbcVarA2);
                    gbc[] gbcVarArr2 = gbcVarArr;
                    int[] iArr15 = (int[]) iArr5[i2][i26].clone();
                    gbc gbcVar5 = gbcVar4;
                    int[][][] iArr16 = iArr5;
                    for (int i27 = 0; i27 < iArr15.length; i27++) {
                        String str5 = fbcVarA2.d[i27].n;
                        if (str5 != null && !i66VarI.contains(str5)) {
                            iArr15[i27] = iA;
                        }
                    }
                    arrayList2.add(iArr15);
                    i26++;
                    gbcVar4 = gbcVar5;
                    gbcVarArr = gbcVarArr2;
                    iArr5 = iArr16;
                }
            }
            i25 = i2 + 1;
            gbcVarArr = gbcVarArr;
            iArr5 = iArr5;
        }
        gbc[] gbcVarArr3 = gbcVarArr;
        int[][][] iArr17 = iArr5;
        int size = arrayList.size();
        fbc[] fbcVarArr2 = new fbc[size];
        crf.q(arrayList.size() == size);
        arrayList.toArray(fbcVarArr2);
        gbc gbcVar6 = new gbc(fbcVarArr2);
        int size2 = arrayList2.size();
        int[][] iArr18 = new int[size2][];
        crf.q(arrayList2.size() == size2);
        arrayList2.toArray(iArr18);
        for (int i28 = 0; i28 < i21; i28++) {
            if (iArr14[i28] == 5) {
                lu4 lu4VarJ = tw3.j(gbcVar6, iArr18, ow3Var);
                lu4VarArr[i28] = lu4VarJ;
                if (lu4VarJ == null) {
                    break;
                }
                int iIndexOf = gbcVar6.b.indexOf(lu4VarJ.a);
                Arrays.fill(iArr18[iIndexOf >= 0 ? iIndexOf : -1], iA);
            }
        }
        for (int i29 = 0; i29 < i21; i29++) {
            int i30 = iArr14[i29];
            if (i30 != 2 && i30 != 1) {
                if (i30 != 3 && i30 != 4) {
                    if (i30 != 5 && lu4VarArr[i29] == null) {
                        lu4VarArr[i29] = tw3.j(gbcVarArr3[i29], iArr17[i29], ow3Var);
                    }
                }
            }
        }
        tw3.c(gq7Var, tw3Var.f, lu4VarArr);
        tw3.a(gq7Var, tw3Var.f, lu4VarArr);
        tw3.b(gq7Var, tw3Var.f, lu4VarArr);
        tsf tsfVar = tw3Var.d;
        tw3Var.b.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (lu4 lu4Var3 : lu4VarArr) {
            if (lu4Var3 == null || lu4Var3.b.length <= 1) {
                arrayList3.add(null);
            } else {
                x56 x56VarO = b66.o();
                x56VarO.b(new wc(0L, 0L));
                arrayList3.add(x56VarO);
            }
        }
        int length4 = lu4VarArr.length;
        long[][] jArr = new long[length4][];
        for (int i31 = 0; i31 < lu4VarArr.length; i31++) {
            lu4 lu4Var4 = lu4VarArr[i31];
            if (lu4Var4 == null) {
                jArr[i31] = new long[0];
            } else {
                int[] iArr19 = lu4Var4.b;
                jArr[i31] = new long[iArr19.length];
                for (int i32 = 0; i32 < iArr19.length; i32++) {
                    long j = lu4Var4.a.d[iArr19[i32]].k;
                    long[] jArr2 = jArr[i31];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr2[i32] = j;
                }
                Arrays.sort(jArr[i31]);
            }
        }
        int[] iArr20 = new int[length4];
        long[] jArr3 = new long[length4];
        for (int i33 = 0; i33 < length4; i33++) {
            long[] jArr4 = jArr[i33];
            jArr3[i33] = jArr4.length == 0 ? 0L : jArr4[0];
        }
        xc.m(arrayList3, jArr3);
        kcf.a(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(h98.b);
        a58 a58Var = new a58();
        kcf.a(2, "expectedValuesPerKey");
        b58 b58Var = new b58(treeMap);
        b58Var.f = a58Var;
        int i34 = 0;
        while (i34 < length4) {
            long[] jArr5 = jArr[i34];
            if (jArr5.length <= 1) {
                i = length4;
                iArr = iArr20;
            } else {
                int length5 = jArr5.length;
                double[] dArr = new double[length5];
                int i35 = 0;
                while (true) {
                    long[] jArr6 = jArr[i34];
                    i = length4;
                    double dLog = 0.0d;
                    if (i35 >= jArr6.length) {
                        break;
                    }
                    int[] iArr21 = iArr20;
                    long j2 = jArr6[i35];
                    if (j2 != -1) {
                        dLog = Math.log(j2);
                    }
                    dArr[i35] = dLog;
                    i35++;
                    length4 = i;
                    iArr20 = iArr21;
                }
                iArr = iArr20;
                int i36 = length5 - 1;
                double d = dArr[i36] - dArr[0];
                int i37 = 0;
                while (i37 < i36) {
                    double d2 = dArr[i37];
                    i37++;
                    b58Var.f(Double.valueOf(d == 0.0d ? 1.0d : (((d2 + dArr[i37]) * 0.5d) - dArr[0]) / d), Integer.valueOf(i34));
                    d = d;
                }
            }
            i34++;
            length4 = i;
            iArr20 = iArr;
        }
        int[] iArr22 = iArr20;
        Collection q3Var = b58Var.b;
        if (q3Var == null) {
            q3Var = new q3(0, b58Var);
            b58Var.b = q3Var;
        }
        b66 b66VarQ = b66.q(q3Var);
        for (int i38 = 0; i38 < b66VarQ.size(); i38++) {
            int iIntValue = ((Integer) b66VarQ.get(i38)).intValue();
            int i39 = iArr22[iIntValue] + 1;
            iArr22[iIntValue] = i39;
            jArr3[iIntValue] = jArr[iIntValue][i39];
            xc.m(arrayList3, jArr3);
        }
        for (int i40 = 0; i40 < lu4VarArr.length; i40++) {
            if (arrayList3.get(i40) != null) {
                jArr3[i40] = jArr3[i40] * 2;
            }
        }
        xc.m(arrayList3, jArr3);
        x56 x56VarO2 = b66.o();
        for (int i41 = 0; i41 < arrayList3.size(); i41++) {
            x56 x56Var = (x56) arrayList3.get(i41);
            x56VarO2.b(x56Var == null ? up9.e : x56Var.g());
        }
        up9 up9VarG = x56VarO2.g();
        mu4[] mu4VarArr = new mu4[lu4VarArr.length];
        for (int i42 = 0; i42 < lu4VarArr.length; i42++) {
            lu4 lu4Var5 = lu4VarArr[i42];
            if (lu4Var5 != null) {
                int[] iArr23 = lu4Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    fbc fbcVar2 = lu4Var5.a;
                    if (length6 == 1) {
                        xcVar = new xc(1, fbcVar2, new int[]{iArr23[0]});
                    } else {
                        b66 b66Var = (b66) up9VarG.get(i42);
                        xc xcVar2 = new xc(0, fbcVar2, iArr23);
                        b66.q(b66Var);
                        xcVar = xcVar2;
                    }
                    mu4VarArr[i42] = xcVar;
                }
            }
        }
        tr9[] tr9VarArr = new tr9[i20];
        for (int i43 = 0; i43 < i20; i43++) {
            tr9VarArr[i43] = (tw3Var.f.G.get(i43) || tw3Var.f.x.contains(Integer.valueOf(gq7Var.b[i43])) || (gq7Var.b[i43] != -2 && mu4VarArr[i43] == null)) ? null : tr9.c;
        }
        tw3Var.f.getClass();
        tw3Var.f.q.getClass();
        Pair pairCreate = Pair.create(tr9VarArr, mu4VarArr);
        mu4[] mu4VarArr2 = (mu4[]) pairCreate.second;
        int length7 = mu4VarArr2.length;
        List[] listArr = new List[length7];
        for (int i44 = 0; i44 < mu4VarArr2.length; i44++) {
            mu4 mu4Var = mu4VarArr2[i44];
            if (mu4Var != null) {
                up9VarU = b66.u(mu4Var);
            } else {
                f45 f45Var = b66.b;
                up9VarU = up9.e;
            }
            listArr[i44] = up9VarU;
        }
        x56 x56Var2 = new x56(4);
        int i45 = 0;
        while (true) {
            int i46 = gq7Var.a;
            gbc[] gbcVarArr4 = gq7Var.c;
            if (i45 >= i46) {
                break;
            }
            gbc gbcVar7 = gbcVarArr4[i45];
            int i47 = 0;
            while (i47 < gbcVar7.a) {
                fbc fbcVarA3 = gbcVar7.a(i47);
                int i48 = gbcVarArr4[i45].a(i47).a;
                int[] iArr24 = new int[i48];
                int i49 = 0;
                int i50 = 0;
                while (i49 < i48) {
                    List[] listArr2 = listArr;
                    if ((gq7Var.e[i45][i47][i49] & 7) == 4) {
                        iArr24[i50] = i49;
                        i50++;
                    }
                    i49++;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                int[] iArrCopyOf = Arrays.copyOf(iArr24, i50);
                gbc gbcVar8 = gbcVar7;
                int iMin = 16;
                String str6 = null;
                int i51 = 0;
                boolean z3 = false;
                int i52 = 0;
                while (i51 < iArrCopyOf.length) {
                    int[] iArr25 = iArrCopyOf;
                    String str7 = gbcVarArr4[i45].a(i47).d[iArrCopyOf[i51]].p;
                    int i53 = i52 + 1;
                    if (i52 == 0) {
                        str6 = str7;
                    } else {
                        z3 = (!Objects.equals(str6, str7)) | z3;
                    }
                    iMin = Math.min(iMin, gq7Var.e[i45][i47][i51] & 24);
                    i51++;
                    i52 = i53;
                    iArrCopyOf = iArr25;
                }
                if (z3) {
                    iMin = Math.min(iMin, gq7Var.d[i45]);
                }
                boolean z4 = iMin != 0;
                int i54 = fbcVarA3.a;
                int[] iArr26 = new int[i54];
                boolean[] zArr = new boolean[i54];
                int i55 = 0;
                while (i55 < fbcVarA3.a) {
                    iArr26[i55] = gq7Var.e[i45][i47][i55] & 7;
                    int i56 = 0;
                    boolean z5 = false;
                    while (i56 < length7) {
                        List list = listArr3[i56];
                        int i57 = length7;
                        int i58 = i45;
                        int i59 = 0;
                        while (i59 < list.size()) {
                            mu4 mu4Var2 = (mu4) list.get(i59);
                            int i60 = i59;
                            if (mu4Var2.a().equals(fbcVarA3) && mu4Var2.l(i55) != -1) {
                                z5 = true;
                                break;
                            }
                            i59 = i60 + 1;
                        }
                        i56++;
                        length7 = i57;
                        i45 = i58;
                    }
                    zArr[i55] = z5;
                    i55++;
                    i45 = i45;
                }
                x56Var2.b(new vbc(fbcVarA3, z4, iArr26, zArr));
                i47++;
                listArr = listArr3;
                gbcVar7 = gbcVar8;
                length7 = length7;
                i45 = i45;
            }
            i45++;
            length7 = length7;
        }
        gbc gbcVar9 = gq7Var.f;
        for (int i61 = 0; i61 < gbcVar9.a; i61++) {
            fbc fbcVarA4 = gbcVar9.a(i61);
            int[] iArr27 = new int[fbcVarA4.a];
            Arrays.fill(iArr27, 0);
            x56Var2.b(new vbc(fbcVarA4, false, iArr27, new boolean[fbcVarA4.a]));
        }
        rbc rbcVar = new rbc((tr9[]) pairCreate.first, (mu4[]) pairCreate.second, new wbc(x56Var2.g()), gq7Var);
        for (int i62 = 0; i62 < rbcVar.b; i62++) {
            boolean z6 = rbcVar.z(i62);
            mu4[] mu4VarArr3 = (mu4[]) rbcVar.d;
            if (z6) {
                crf.q(mu4VarArr3[i62] != null || this.j[i62].b == -2);
            } else {
                crf.q(mu4VarArr3[i62] == null);
            }
        }
        for (mu4 mu4Var3 : (mu4[]) rbcVar.d) {
            if (mu4Var3 != null) {
                mu4Var3.i(f);
                mu4Var3.b(z);
            }
        }
        return rbcVar;
    }
}
