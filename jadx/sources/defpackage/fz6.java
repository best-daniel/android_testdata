package defpackage;

import androidx.compose.foundation.lazy.layout.c;
import androidx.compose.ui.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fz6 {
    public final q68 a;
    public c b;
    public int c;
    public final r68 d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;
    public final ArrayList h;
    public final ArrayList i;
    public cz6 j;
    public final Modifier k;

    public fz6() {
        long[] jArr = qaa.a;
        this.a = new q68();
        r68 r68Var = taa.a;
        this.d = new r68();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.k = new bz6(this);
    }

    public static void c(mz6 mz6Var, int i, dz6 dz6Var) {
        int i2 = 0;
        long jI = mz6Var.i(0);
        long jA = mz6Var.g() ? pa6.a(0, i, 1, jI) : pa6.a(i, 0, 2, jI);
        zy6[] zy6VarArr = dz6Var.a;
        int length = zy6VarArr.length;
        int i3 = 0;
        while (i2 < length) {
            zy6 zy6Var = zy6VarArr[i2];
            int i4 = i3 + 1;
            if (zy6Var != null) {
                zy6Var.k = pa6.e(jA, pa6.d(mz6Var.i(i3), jI));
            }
            i2++;
            i3 = i4;
        }
    }

    public static int h(int[] iArr, mz6 mz6Var) {
        int iJ = mz6Var.j();
        int iD = mz6Var.d() + iJ;
        int iMax = 0;
        while (iJ < iD) {
            int iC = mz6Var.c() + iArr[iJ];
            iArr[iJ] = iC;
            iMax = Math.max(iMax, iC);
            iJ++;
        }
        return iMax;
    }

    public final zy6 a(int i, Object obj) {
        dz6 dz6Var = (dz6) this.a.g(obj);
        if (dz6Var != null) {
            return dz6Var.a[i];
        }
        return null;
    }

    public final long b() {
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            zy6 zy6Var = (zy6) arrayList.get(i);
            pi5 pi5Var = zy6Var.m;
            if (pi5Var != null) {
                int iMax = Math.max((int) (jMax >> 32), ((int) (zy6Var.k >> 32)) + ((int) (pi5Var.u >> 32)));
                jMax = (((long) Math.max((int) (jMax & 4294967295L), ((int) (zy6Var.k & 4294967295L)) + ((int) (pi5Var.u & 4294967295L)))) & 4294967295L) | (((long) iMax) << 32);
            }
        }
        return jMax;
    }

    /* JADX WARN: Code duplicated, block: B:175:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:177:0x03db  */
    /* JADX WARN: Code duplicated, block: B:179:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:204:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:252:0x00c6 A[EDGE_INSN: B:252:0x00c6->B:48:0x00c6 BREAK  A[LOOP:2: B:35:0x008a->B:47:0x00c1], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c1 A[LOOP:2: B:35:0x008a->B:47:0x00c1, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v26, types: [bi3, jf3, lh3] */
    /* JADX WARN: Type inference failed for: r15v32 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r6v23, types: [zy6[]] */
    /* JADX WARN: Type inference failed for: r6v28, types: [zy6[]] */
    public final void d(int i, int i2, int i3, ArrayList arrayList, c cVar, aq0 aq0Var, boolean z, boolean z2, int i4, boolean z3, int i5, int i6, xh3 xh3Var, ni5 ni5Var) {
        q68 q68Var;
        qy6 qy6Var;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int[] iArr;
        ArrayList arrayList5;
        ArrayList arrayList6;
        boolean z4;
        q68 q68Var2;
        ArrayList arrayList7;
        ArrayList arrayList8;
        r68 r68Var;
        c cVar2;
        int[] iArr2;
        q68 q68Var3;
        int i7;
        long[] jArr;
        int i8;
        qy6 qy6Var2;
        int i9;
        long[] jArr2;
        ArrayList arrayList9;
        boolean z5;
        q68 q68Var4;
        int i10;
        int i11;
        ArrayList arrayList10;
        ArrayList arrayList11;
        int[] iArr3;
        r68 r68Var2;
        ?? r16;
        zy6[] zy6VarArr;
        cz6 cz6Var;
        int i12;
        int i13;
        int i14;
        qy6 qy6Var3;
        int i15;
        int i16;
        qy6 qy6Var4;
        c cVar3 = this.b;
        this.b = cVar;
        int size = arrayList.size();
        int i17 = 0;
        loop0: while (true) {
            q68Var = this.a;
            if (i17 >= size) {
                qy6Var = null;
                if (!q68Var.i()) {
                    break;
                }
                e();
                return;
            }
            mz6 mz6Var = (mz6) arrayList.get(i17);
            int iB = mz6Var.b();
            for (int i18 = 0; i18 < iB; i18++) {
                qy6Var = null;
                Object objE = mz6Var.e(i18);
                if ((objE instanceof qy6 ? (qy6) objE : null) != null) {
                    break loop0;
                }
            }
            i17++;
        }
        int i19 = this.c;
        mz6 mz6Var2 = (mz6) jv2.P(arrayList);
        this.c = mz6Var2 != null ? mz6Var2.getIndex() : 0;
        long j = z ? ((long) i) & 4294967295L : ((long) i) << 32;
        boolean z6 = z2 || !z3;
        Object[] objArr = q68Var.b;
        long[] jArr3 = q68Var.a;
        int length = jArr3.length - 2;
        r68 r68Var3 = this.d;
        if (length >= 0) {
            int i20 = 0;
            while (true) {
                long j2 = jArr3[i20];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i20 != length) {
                        break;
                        break;
                    }
                    i20++;
                } else {
                    int i21 = 8 - ((~(i20 - length)) >>> 31);
                    for (int i22 = 0; i22 < i21; i22++) {
                        if ((j2 & 255) < 128) {
                            r68Var3.a(objArr[(i20 << 3) + i22]);
                        }
                        j2 >>= 8;
                    }
                    if (i21 != 8) {
                        break;
                    } else if (i20 != length) {
                        break;
                    } else {
                        i20++;
                    }
                }
            }
        }
        int size2 = arrayList.size();
        int i23 = 0;
        while (true) {
            arrayList2 = this.i;
            arrayList3 = this.f;
            arrayList4 = this.e;
            if (i23 >= size2) {
                break;
            }
            mz6 mz6Var3 = (mz6) arrayList.get(i23);
            r68Var3.l(mz6Var3.getKey());
            int iB2 = mz6Var3.b();
            int i24 = size2;
            int i25 = 0;
            while (true) {
                if (i25 >= iB2) {
                    i13 = i23;
                    i14 = i19;
                    f(mz6Var3.getKey());
                    break;
                }
                i13 = i23;
                Object objE2 = mz6Var3.e(i25);
                int i26 = i25;
                if (objE2 instanceof qy6) {
                    qy6Var4 = (qy6) objE2;
                } else {
                    qy6Var3 = qy6Var;
                }
                if (qy6Var3 != null) {
                    qy6Var3 = qy6Var4;
                    dz6 dz6Var = (dz6) q68Var.g(mz6Var3.getKey());
                    int iA = cVar3 != null ? cVar3.a(mz6Var3.getKey()) : -1;
                    boolean z7 = iA == -1 && cVar3 != null;
                    if (dz6Var == null) {
                        dz6 dz6Var2 = new dz6(this);
                        dz6.b(dz6Var2, mz6Var3, xh3Var, ni5Var, i5, i6);
                        q68Var.m(mz6Var3.getKey(), dz6Var2);
                        if (mz6Var3.getIndex() == iA || iA == -1) {
                            long jI = mz6Var3.i(0);
                            c(mz6Var3, (int) (mz6Var3.g() ? jI & 4294967295L : jI >> 32), dz6Var2);
                            if (z7) {
                                zy6[] zy6VarArr2 = dz6Var2.a;
                                for (zy6 zy6Var : zy6VarArr2) {
                                    if (zy6Var != null) {
                                        zy6Var.a();
                                    }
                                }
                            }
                        } else if (iA < i19) {
                            arrayList4.add(mz6Var3);
                        } else {
                            arrayList3.add(mz6Var3);
                        }
                    } else if (z6) {
                        dz6.b(dz6Var, mz6Var3, xh3Var, ni5Var, i5, i6);
                        zy6[] zy6VarArr3 = dz6Var.a;
                        int length2 = zy6VarArr3.length;
                        int i27 = 0;
                        while (i27 < length2) {
                            boolean z8 = z7;
                            zy6 zy6Var2 = zy6VarArr3[i27];
                            zy6[] zy6VarArr4 = zy6VarArr3;
                            int i28 = length2;
                            if (zy6Var2 != null) {
                                i15 = i19;
                                i16 = i27;
                                if (!pa6.c(zy6Var2.k, 9223372034707292159L)) {
                                    zy6Var2.k = pa6.e(zy6Var2.k, j);
                                }
                            } else {
                                i15 = i19;
                                i16 = i27;
                            }
                            i27 = i16 + 1;
                            z7 = z8;
                            zy6VarArr3 = zy6VarArr4;
                            length2 = i28;
                            i19 = i15;
                        }
                        i14 = i19;
                        if (z7) {
                            for (zy6 zy6Var3 : dz6Var.a) {
                                if (zy6Var3 != null) {
                                    if (zy6Var3.b()) {
                                        arrayList2.remove(zy6Var3);
                                        cz6 cz6Var2 = this.j;
                                        if (cz6Var2 != null) {
                                            pof.b(cz6Var2);
                                        }
                                    }
                                    zy6Var3.a();
                                }
                            }
                        }
                        g(mz6Var3, false);
                        break;
                    }
                    i14 = i19;
                    break;
                }
                qy6Var3 = qy6Var4;
                i25 = i26 + 1;
                i23 = i13;
            }
            i23 = i13 + 1;
            i19 = i14;
            size2 = i24;
        }
        int i29 = i4;
        int[] iArr4 = new int[i29];
        if (z6 && cVar3 != null) {
            if (arrayList4.isEmpty()) {
                i12 = 0;
            } else {
                if (arrayList4.size() > 1) {
                    nv2.y(arrayList4, new ez6(cVar3, 2));
                }
                int size3 = arrayList4.size();
                for (int i30 = 0; i30 < size3; i30++) {
                    mz6 mz6Var4 = (mz6) arrayList4.get(i30);
                    int iH = i5 - h(iArr4, mz6Var4);
                    Object objG = q68Var.g(mz6Var4.getKey());
                    objG.getClass();
                    c(mz6Var4, iH, (dz6) objG);
                    g(mz6Var4, false);
                }
                i12 = 0;
                Arrays.fill(iArr4, 0, i29, 0);
            }
            if (!arrayList3.isEmpty()) {
                if (arrayList3.size() > 1) {
                    nv2.y(arrayList3, new ez6(cVar3, i12));
                }
                int size4 = arrayList3.size();
                for (int i31 = 0; i31 < size4; i31++) {
                    mz6 mz6Var5 = (mz6) arrayList3.get(i31);
                    int iH2 = (h(iArr4, mz6Var5) + i6) - mz6Var5.c();
                    Object objG2 = q68Var.g(mz6Var5.getKey());
                    objG2.getClass();
                    c(mz6Var5, iH2, (dz6) objG2);
                    g(mz6Var5, false);
                }
                Arrays.fill(iArr4, 0, i29, 0);
            }
        }
        Object[] objArr2 = r68Var3.b;
        long[] jArr4 = r68Var3.a;
        int length3 = jArr4.length - 2;
        ArrayList arrayList12 = this.h;
        r68 r68Var4 = r68Var3;
        ArrayList arrayList13 = this.g;
        if (length3 >= 0) {
            ArrayList arrayList14 = arrayList12;
            ArrayList arrayList15 = arrayList13;
            int i32 = 0;
            qy6 qy6Var5 = qy6Var;
            while (true) {
                long j3 = jArr4[i32];
                Object[] objArr3 = objArr2;
                arrayList5 = arrayList3;
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i33 = 8 - ((~(i32 - length3)) >>> 31);
                    long j4 = j3;
                    int i34 = 0;
                    while (i34 < i33) {
                        if ((j4 & 255) < 128) {
                            Object obj = objArr3[(i32 << 3) + i34];
                            dz6 dz6Var3 = (dz6) q68Var.g(obj);
                            if (dz6Var3 == null) {
                                qy6Var2 = qy6Var5;
                                qy6Var2 = qy6Var5;
                                i9 = i34;
                                jArr2 = jArr4;
                                arrayList9 = arrayList4;
                                z5 = z6;
                                q68Var4 = q68Var;
                                i10 = length3;
                                i11 = i32;
                                arrayList10 = arrayList15;
                                arrayList11 = arrayList14;
                                iArr3 = iArr4;
                                r68Var2 = r68Var4;
                            } else {
                                i9 = i34;
                                int i35 = i32;
                                int iA2 = cVar.a(obj);
                                jArr2 = jArr4;
                                int iMin = Math.min(i29, dz6Var3.e);
                                dz6Var3.e = iMin;
                                arrayList9 = arrayList4;
                                dz6Var3.d = Math.min(i29 - iMin, dz6Var3.d);
                                if (iA2 == -1) {
                                    zy6[] zy6VarArr5 = dz6Var3.a;
                                    int length4 = zy6VarArr5.length;
                                    int i36 = 0;
                                    boolean z9 = false;
                                    int i37 = 0;
                                    while (i36 < length4) {
                                        int i38 = length3;
                                        zy6 zy6Var4 = zy6VarArr5[i36];
                                        int i39 = i37 + 1;
                                        if (zy6Var4 != null) {
                                            if (zy6Var4.b()) {
                                                qy6Var2 = qy6Var5;
                                                r16 = qy6Var2;
                                                zy6VarArr = zy6VarArr5;
                                                z9 = true;
                                                r68Var4 = r68Var4;
                                                length4 = length4;
                                                arrayList15 = arrayList15;
                                                iArr4 = iArr4;
                                            } else {
                                                zy6VarArr = zy6VarArr5;
                                                if (((Boolean) ((tbb) zy6Var4.j).getValue()).booleanValue()) {
                                                    zy6Var4.c();
                                                    dz6Var3.a[i37] = r16;
                                                    arrayList2.remove(zy6Var4);
                                                    cz6 cz6Var3 = this.j;
                                                    if (cz6Var3 != null) {
                                                        qy6Var2 = qy6Var5;
                                                        r16 = qy6Var2;
                                                        pof.b(cz6Var3);
                                                    }
                                                } else {
                                                    dz6Var3 = dz6Var3;
                                                    pi5 pi5Var = zy6Var4.m;
                                                    if (pi5Var != null) {
                                                        Object obj2 = obj;
                                                        f05 f05Var = zy6Var4.e;
                                                        if (zy6Var4.b() || f05Var == null) {
                                                            qy6Var2 = qy6Var5;
                                                            r16 = qy6Var2;
                                                            obj = obj2;
                                                        } else {
                                                            i36 = i36;
                                                            ((tbb) zy6Var4.i).setValue(Boolean.TRUE);
                                                            ?? r15 = r16;
                                                            q68Var = q68Var;
                                                            z6 = z6;
                                                            arrayList14 = arrayList14;
                                                            i35 = i35;
                                                            i38 = i38;
                                                            obj = obj2;
                                                            dz6Var3 = dz6Var3;
                                                            wye.e(zy6Var4.a, r15, r15, new ib3(zy6Var4, f05Var, pi5Var, (jf3) r15, 25), 3);
                                                            r16 = r15;
                                                        }
                                                        if (zy6Var4.b()) {
                                                            arrayList2.add(zy6Var4);
                                                            cz6Var = this.j;
                                                            if (cz6Var != null) {
                                                                pof.b(cz6Var);
                                                            }
                                                            z9 = true;
                                                        } else {
                                                            zy6Var4.c();
                                                            dz6Var3.a[i37] = r16;
                                                        }
                                                    } else {
                                                        qy6Var2 = qy6Var5;
                                                        r16 = qy6Var2;
                                                        obj = obj;
                                                    }
                                                    r16 = r16;
                                                    if (zy6Var4.b()) {
                                                        arrayList2.add(zy6Var4);
                                                        cz6Var = this.j;
                                                        if (cz6Var != null) {
                                                            pof.b(cz6Var);
                                                        }
                                                        z9 = true;
                                                    } else {
                                                        zy6Var4.c();
                                                        dz6Var3.a[i37] = r16;
                                                    }
                                                }
                                            }
                                            dz6Var3 = dz6Var3;
                                            obj = obj;
                                            r16 = r16;
                                            iArr4 = iArr4;
                                            length3 = i38;
                                            i37 = i39;
                                            q68Var = q68Var;
                                            arrayList15 = arrayList15;
                                            i35 = i35;
                                            length4 = length4;
                                            r68Var4 = r68Var4;
                                            z6 = z6;
                                            arrayList14 = arrayList14;
                                            i36++;
                                            zy6VarArr5 = zy6VarArr;
                                        } else {
                                            qy6Var2 = qy6Var5;
                                            r16 = qy6Var2;
                                            zy6VarArr = zy6VarArr5;
                                        }
                                        qy6Var2 = qy6Var5;
                                        r16 = qy6Var2;
                                        r68Var4 = r68Var4;
                                        length4 = length4;
                                        arrayList15 = arrayList15;
                                        iArr4 = iArr4;
                                        dz6Var3 = dz6Var3;
                                        obj = obj;
                                        r16 = r16;
                                        iArr4 = iArr4;
                                        length3 = i38;
                                        i37 = i39;
                                        q68Var = q68Var;
                                        arrayList15 = arrayList15;
                                        i35 = i35;
                                        length4 = length4;
                                        r68Var4 = r68Var4;
                                        z6 = z6;
                                        arrayList14 = arrayList14;
                                        i36++;
                                        zy6VarArr5 = zy6VarArr;
                                    }
                                    qy6Var2 = qy6Var5;
                                    r16 = qy6Var2;
                                    z5 = z6;
                                    q68Var4 = q68Var;
                                    Object obj3 = obj;
                                    arrayList10 = arrayList15;
                                    arrayList11 = arrayList14;
                                    i11 = i35;
                                    iArr3 = iArr4;
                                    i10 = length3;
                                    r68Var2 = r68Var4;
                                    if (!z9) {
                                        f(obj3);
                                    }
                                } else {
                                    z5 = z6;
                                    q68Var4 = q68Var;
                                    arrayList10 = arrayList15;
                                    arrayList11 = arrayList14;
                                    i11 = i35;
                                    iArr3 = iArr4;
                                    i10 = length3;
                                    r68Var2 = r68Var4;
                                    bd3 bd3Var = dz6Var3.b;
                                    bd3Var.getClass();
                                    mz6 mz6VarO = aq0Var.o(iA2, dz6Var3.d, dz6Var3.e, bd3Var.a);
                                    mz6VarO.h();
                                    zy6[] zy6VarArr6 = dz6Var3.a;
                                    int length5 = zy6VarArr6.length;
                                    int i40 = 0;
                                    while (true) {
                                        if (i40 < length5) {
                                            zy6 zy6Var5 = zy6VarArr6[i40];
                                            if (zy6Var5 == null || !((Boolean) ((tbb) zy6Var5.g).getValue()).booleanValue()) {
                                                qy6Var2 = qy6Var5;
                                                i40++;
                                            } else {
                                                qy6Var2 = qy6Var5;
                                            }
                                        } else if (cVar3 != null && iA2 == cVar3.a(obj)) {
                                            qy6Var2 = qy6Var5;
                                            f(obj);
                                        }
                                        qy6Var2 = qy6Var5;
                                        qy6Var2 = qy6Var5;
                                        dz6Var3.a(mz6VarO, xh3Var, ni5Var, i5, i6, dz6Var3.c);
                                        if (iA2 < this.c) {
                                            arrayList10.add(mz6VarO);
                                        } else {
                                            arrayList11.add(mz6VarO);
                                        }
                                    }
                                }
                            }
                        } else {
                            qy6Var2 = qy6Var5;
                            qy6Var2 = qy6Var5;
                            i9 = i34;
                            jArr2 = jArr4;
                            arrayList9 = arrayList4;
                            z5 = z6;
                            q68Var4 = q68Var;
                            i10 = length3;
                            i11 = i32;
                            arrayList10 = arrayList15;
                            arrayList11 = arrayList14;
                            iArr3 = iArr4;
                            r68Var2 = r68Var4;
                        }
                        j4 >>= 8;
                        i34 = i9 + 1;
                        i29 = i4;
                        i32 = i11;
                        iArr4 = iArr3;
                        r68Var4 = r68Var2;
                        length3 = i10;
                        q68Var = q68Var4;
                        qy6Var2 = null;
                        z6 = z5;
                        arrayList14 = arrayList11;
                        arrayList15 = arrayList10;
                        jArr4 = jArr2;
                        arrayList4 = arrayList9;
                    }
                    qy6Var2 = qy6Var5;
                    jArr = jArr4;
                    arrayList6 = arrayList4;
                    z4 = z6;
                    q68Var2 = q68Var;
                    int i41 = length3;
                    i8 = i32;
                    arrayList8 = arrayList15;
                    arrayList7 = arrayList14;
                    iArr = iArr4;
                    r68Var = r68Var4;
                    if (i33 != 8) {
                        break;
                    } else {
                        length3 = i41;
                    }
                } else {
                    jArr = jArr4;
                    arrayList6 = arrayList4;
                    z4 = z6;
                    q68Var2 = q68Var;
                    i8 = i32;
                    arrayList8 = arrayList15;
                    arrayList7 = arrayList14;
                    iArr = iArr4;
                    r68Var = r68Var4;
                }
                if (i8 == length3) {
                    break;
                }
                i32 = i8 + 1;
                i29 = i4;
                z6 = z4;
                iArr4 = iArr;
                r68Var4 = r68Var;
                arrayList3 = arrayList5;
                objArr2 = objArr3;
                q68Var = q68Var2;
                qy6Var5 = null;
                arrayList14 = arrayList7;
                arrayList15 = arrayList8;
                jArr4 = jArr;
                arrayList4 = arrayList6;
            }
        } else {
            iArr = iArr4;
            arrayList5 = arrayList3;
            arrayList6 = arrayList4;
            z4 = z6;
            q68Var2 = q68Var;
            arrayList7 = arrayList12;
            arrayList8 = arrayList13;
            r68Var = r68Var4;
        }
        if (arrayList8.isEmpty()) {
            cVar2 = cVar;
            iArr2 = iArr;
            q68Var3 = q68Var2;
        } else {
            if (arrayList8.size() > 1) {
                cVar2 = cVar;
                nv2.y(arrayList8, new ez6(cVar2, 3));
            } else {
                cVar2 = cVar;
            }
            int size5 = arrayList8.size();
            int i42 = 0;
            while (i42 < size5) {
                mz6 mz6Var6 = (mz6) arrayList8.get(i42);
                q68 q68Var5 = q68Var2;
                Object objG3 = q68Var5.g(mz6Var6.getKey());
                objG3.getClass();
                dz6 dz6Var4 = (dz6) objG3;
                int[] iArr5 = iArr;
                int iH3 = h(iArr5, mz6Var6);
                if (z2) {
                    mz6 mz6Var7 = (mz6) jv2.N(arrayList);
                    long jI2 = mz6Var7.i(0);
                    i7 = (int) (mz6Var7.g() ? jI2 & 4294967295L : jI2 >> 32);
                } else {
                    i7 = dz6Var4.f;
                }
                mz6Var6.k(i7 - iH3, dz6Var4.c, i2, i3);
                if (z4) {
                    g(mz6Var6, true);
                }
                i42++;
                q68Var2 = q68Var5;
                iArr = iArr5;
            }
            iArr2 = iArr;
            q68Var3 = q68Var2;
            Arrays.fill(iArr2, 0, i4, 0);
        }
        if (!arrayList7.isEmpty()) {
            if (arrayList7.size() > 1) {
                nv2.y(arrayList7, new ez6(cVar2, 1));
            }
            int size6 = arrayList7.size();
            for (int i43 = 0; i43 < size6; i43++) {
                mz6 mz6Var8 = (mz6) arrayList7.get(i43);
                Object objG4 = q68Var3.g(mz6Var8.getKey());
                objG4.getClass();
                dz6 dz6Var5 = (dz6) objG4;
                mz6Var8.k((dz6Var5.g - mz6Var8.c()) + h(iArr2, mz6Var8), dz6Var5.c, i2, i3);
                if (z4) {
                    g(mz6Var8, true);
                }
            }
        }
        Collections.reverse(arrayList8);
        arrayList.addAll(0, arrayList8);
        arrayList.addAll(arrayList7);
        arrayList6.clear();
        arrayList5.clear();
        arrayList8.clear();
        arrayList7.clear();
        r68Var.b();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0057 A[LOOP:0: B:7:0x0013->B:22:0x0057, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x005a A[EDGE_INSN: B:26:0x005a->B:23:0x005a BREAK  A[LOOP:0: B:7:0x0013->B:22:0x0057], SYNTHETIC] */
    public final void e() {
        q68 q68Var = this.a;
        if (q68Var.j()) {
            Object[] objArr = q68Var.c;
            long[] jArr = q68Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                for (zy6 zy6Var : ((dz6) objArr[(i << 3) + i3]).a) {
                                    if (zy6Var != null) {
                                        zy6Var.c();
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
            q68Var.a();
        }
    }

    public final void f(Object obj) {
        dz6 dz6Var = (dz6) this.a.k(obj);
        if (dz6Var != null) {
            for (zy6 zy6Var : dz6Var.a) {
                if (zy6Var != null) {
                    zy6Var.c();
                }
            }
        }
    }

    public final void g(mz6 mz6Var, boolean z) {
        Object objG = this.a.g(mz6Var.getKey());
        objG.getClass();
        zy6[] zy6VarArr = ((dz6) objG).a;
        int length = zy6VarArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            zy6 zy6Var = zy6VarArr[i];
            int i3 = i2 + 1;
            if (zy6Var != null) {
                long jI = mz6Var.i(i2);
                long j = zy6Var.k;
                if (!pa6.c(j, 9223372034707292159L) && !pa6.c(j, jI)) {
                    long jD = pa6.d(jI, j);
                    f05 f05Var = zy6Var.d;
                    if (f05Var != null) {
                        long jD2 = pa6.d(((pa6) ((tbb) zy6Var.p).getValue()).a, jD);
                        zy6Var.d(jD2);
                        ((tbb) zy6Var.g).setValue(Boolean.TRUE);
                        zy6Var.f = z;
                        wye.e(zy6Var.a, null, null, new s1(zy6Var, f05Var, jD2, (jf3) null, 4), 3);
                    }
                }
                zy6Var.k = jI;
            }
            i++;
            i2 = i3;
        }
    }
}
