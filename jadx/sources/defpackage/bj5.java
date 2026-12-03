package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bj5 implements kz6 {
    public final /* synthetic */ ix6 a;
    public final /* synthetic */ hy6 b;
    public final /* synthetic */ lia c;
    public final /* synthetic */ int d;
    public final /* synthetic */ float e;
    public final /* synthetic */ float f;
    public final /* synthetic */ int g;

    public bj5(ix6 ix6Var, hy6 hy6Var, lia liaVar, int i, float f, float f2, int i2) {
        this.a = ix6Var;
        this.b = hy6Var;
        this.c = liaVar;
        this.d = i;
        this.e = f;
        this.f = f2;
        this.g = i2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x025d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0263  */
    /* JADX WARN: Code duplicated, block: B:105:0x0279  */
    /* JADX WARN: Code duplicated, block: B:107:0x028d  */
    /* JADX WARN: Code duplicated, block: B:108:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:10:0x0039  */
    /* JADX WARN: Code duplicated, block: B:111:0x032c  */
    /* JADX WARN: Code duplicated, block: B:113:0x0359  */
    /* JADX WARN: Code duplicated, block: B:116:0x0364 A[LOOP:9: B:115:0x0362->B:116:0x0364, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:120:0x039f  */
    /* JADX WARN: Code duplicated, block: B:123:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:124:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:127:0x03c5 A[LOOP:10: B:126:0x03c3->B:127:0x03c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:130:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:135:0x0116 A[EDGE_INSN: B:135:0x0116->B:43:0x0116 BREAK  A[LOOP:1: B:27:0x00c0->B:41:0x010d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x010b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x010d A[LOOP:1: B:27:0x00c0->B:41:0x010d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x0193  */
    /* JADX WARN: Code duplicated, block: B:74:0x01af  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:90:0x0201  */
    /* JADX WARN: Code duplicated, block: B:92:0x0208  */
    /* JADX WARN: Code duplicated, block: B:95:0x0249  */
    /* JADX WARN: Code duplicated, block: B:98:0x024f  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.kz6
    public final ks7 a(lz6 lz6Var, long j) {
        int iIntValue;
        o58 o58Var;
        int i;
        hy6 hy6Var;
        int i2;
        int i3;
        int size;
        long j2;
        int i4;
        int i5;
        int i6;
        int i7;
        o58 o58Var2;
        hy6 hy6Var2;
        int i8;
        int i9;
        int i10;
        ArrayList arrayList;
        n58 n58Var;
        n58 n58Var2;
        ArrayList arrayList2;
        n58 n58Var3;
        c68 c68Var;
        mo9 mo9Var;
        int i11;
        mo9 mo9Var2;
        int i12;
        jo9 jo9Var;
        n58 n58Var4;
        int i13;
        boolean z;
        int size2;
        mo9 mo9Var3;
        int i14;
        n58 n58Var5;
        n58 n58Var6;
        mo9 mo9Var4;
        int i15;
        int i16;
        int size3;
        int i17;
        int iH;
        c68 c68Var2;
        c68 c68Var3;
        int i18;
        int i19;
        n58 n58Var7;
        n58 n58Var8;
        n58 n58Var9;
        int i20;
        int i21;
        mo9 mo9Var5;
        ArrayList arrayList3;
        int i22;
        int iE;
        int iE2;
        int i23;
        mo9 mo9Var6;
        n58 n58Var10;
        c68 c68Var4;
        List listF;
        int size4;
        int i24;
        p09 p09Var;
        int i25;
        n58 n58Var11;
        mo9 mo9Var7;
        int i26;
        n58 n58Var12;
        int i27;
        mo9 mo9Var8;
        int i28;
        int i29;
        String str;
        int iE3;
        long[] jArr;
        long[] jArr2;
        long j3;
        long j4;
        ArrayList arrayList4 = this.a.a;
        sqb sqbVar = lz6Var.b;
        int iZ0 = sqbVar.z0(this.e);
        int iZ1 = sqbVar.z0(this.f);
        tf6 tf6Var = this.c.a.b;
        if (tf6Var != null) {
            int iIntValue2 = ((Number) tf6Var.c.invoke()).intValue();
            Integer numValueOf = Integer.valueOf(iIntValue2);
            if (iIntValue2 <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = this.g;
            }
        } else {
            iIntValue = this.g;
        }
        int iIntValue3 = tf6Var != null ? ((Number) tf6Var.a.invoke()).intValue() : 0;
        hy6 hy6Var3 = this.b;
        td0 td0Var = hy6Var3.c;
        c68 c68Var5 = hy6Var3.b;
        c68 c68Var6 = hy6Var3.a;
        int i30 = iIntValue3 - td0Var.b;
        int iO = qr7.o(iIntValue * 0.5f);
        int i31 = i30 - iO;
        int i32 = i30 + iIntValue + iO;
        int iH2 = bd3.d(j) ? bd3.h(j) : 0;
        int i33 = this.d;
        int iMax = Math.max(0, (iH2 - ((i33 - 1) * iZ0)) / i33);
        o58 o58Var3 = new o58();
        if (c68Var6.e > (arrayList4.size() * 2) + 64) {
            HashSet hashSet = new HashSet();
            int size5 = arrayList4.size();
            int i34 = 0;
            while (i34 < size5) {
                Object obj = arrayList4.get(i34);
                i34++;
                hashSet.add(((gx6) obj).a);
            }
            long[] jArr3 = c68Var6.a;
            int length = jArr3.length - 2;
            o58Var = o58Var3;
            i = iMax;
            if (length >= 0) {
                int i35 = 0;
                while (true) {
                    long j5 = jArr3[i35];
                    hy6Var = hy6Var3;
                    long[] jArr4 = jArr3;
                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i35 != length) {
                            break;
                            break;
                        }
                        i35++;
                        hy6Var3 = hy6Var;
                        jArr3 = jArr4;
                    } else {
                        int i36 = 8 - ((~(i35 - length)) >>> 31);
                        for (int i37 = 0; i37 < i36; i37++) {
                            if ((j5 & 255) < 128) {
                                j4 = j5;
                                int i38 = (i35 << 3) + i37;
                                Object obj2 = c68Var6.b[i38];
                                int i39 = c68Var6.c[i38];
                                if (!hashSet.contains((String) obj2)) {
                                    c68Var6.g(i38);
                                }
                            } else {
                                j4 = j5;
                            }
                            j5 = j4 >> 8;
                        }
                        if (i36 != 8) {
                            break;
                        }
                        if (i35 != length) {
                            break;
                        }
                        i35++;
                        hy6Var3 = hy6Var;
                        jArr3 = jArr4;
                    }
                }
            } else {
                hy6Var = hy6Var3;
            }
            long[] jArr5 = c68Var5.a;
            int length2 = jArr5.length - 2;
            if (length2 >= 0) {
                int i40 = 0;
                while (true) {
                    long j6 = jArr5[i40];
                    i2 = i33;
                    i3 = iZ1;
                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i41 = 8 - ((~(i40 - length2)) >>> 31);
                        int i42 = 0;
                        while (i42 < i41) {
                            if ((j6 & 255) < 128) {
                                jArr2 = jArr5;
                                int i43 = (i40 << 3) + i42;
                                j3 = j6;
                                Object obj3 = c68Var5.b[i43];
                                int i44 = c68Var5.c[i43];
                                if (!hashSet.contains((String) obj3)) {
                                    c68Var5.g(i43);
                                }
                            } else {
                                jArr2 = jArr5;
                                j3 = j6;
                            }
                            j6 = j3 >> 8;
                            i42++;
                            jArr5 = jArr2;
                        }
                        jArr = jArr5;
                        if (i41 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr5;
                    }
                    if (i40 == length2) {
                        break;
                    }
                    i40++;
                    iZ1 = i3;
                    i33 = i2;
                    jArr5 = jArr;
                }
            }
            size = arrayList4.size();
            j2 = 0;
            i5 = 0;
            for (i4 = 0; i4 < size; i4++) {
                str = ((gx6) arrayList4.get(i4)).a;
                if (c68Var5.e(0, str) != 0 || (iE3 = c68Var6.e(-1, str)) < 0) {
                    i5 = i5;
                } else {
                    j2 += (long) iE3;
                    i5++;
                }
            }
            i6 = i5;
            if (i6 != 0 && !arrayList4.isEmpty()) {
                o58Var2 = o58Var;
                hy6Var2 = hy6Var;
                i8 = 0;
                i7 = i;
                List listF2 = c3f.f(lz6Var, o58Var2, i7, arrayList4, hy6Var2, 0);
                if (!listF2.isEmpty()) {
                    int size6 = listF2.size();
                    int iMax2 = 0;
                    for (int i45 = 0; i45 < size6; i45++) {
                        iMax2 = Math.max(iMax2, ((p09) listF2.get(i45)).b);
                    }
                    j2 = iMax2;
                    i9 = 1;
                }
                if (i9 > 0) {
                    i10 = (int) (j2 / ((long) i9));
                } else {
                    i10 = i8;
                }
                arrayList = new ArrayList();
                n58Var = new n58();
                n58Var2 = new n58();
                arrayList2 = new ArrayList();
                n58 n58Var13 = new n58();
                n58Var3 = new n58();
                mo9 mo9Var9 = new mo9();
                c68Var = c68Var5;
                mo9Var = new mo9();
                i11 = -1;
                mo9Var2 = new mo9();
                i12 = i3;
                jo9Var = new jo9();
                n58Var4 = n58Var13;
                i13 = mo9Var9.a;
                if (i13 <= i32 || i13 + i10 < i31) {
                    z = i8;
                } else {
                    z = 1;
                }
                jo9Var.a = z;
                size2 = arrayList4.size();
                mo9Var3 = mo9Var9;
                i14 = i8;
                while (i14 < size2) {
                    int i46 = size2;
                    if (jo9Var.a) {
                        mo9Var6 = mo9Var;
                        n58Var10 = n58Var4;
                        c68Var4 = c68Var6;
                        listF = c3f.f(lz6Var, o58Var2, i7, arrayList4, hy6Var2, i14);
                        size4 = listF.size();
                        i24 = i8;
                        while (i24 < size4) {
                            int i47 = size4;
                            p09Var = (p09) listF.get(i24);
                            if (pd6.q(p09Var.C())) {
                                arrayList2.add(p09Var);
                                i25 = i31;
                                n58Var11 = n58Var10;
                                mo9Var7 = mo9Var6;
                                i26 = i2;
                                n58Var12 = n58Var3;
                                i27 = i32;
                                mo9Var8 = mo9Var3;
                                i28 = i12;
                                i29 = i11;
                            } else {
                                arrayList.add(p09Var);
                                n58Var.a(mo9Var2.a);
                                n58Var2.a(n58Var10.b);
                                i25 = i31;
                                n58Var11 = n58Var10;
                                mo9Var7 = mo9Var6;
                                i26 = i2;
                                n58Var12 = n58Var3;
                                i27 = i32;
                                mo9Var8 = mo9Var3;
                                i28 = i12;
                                i29 = i11;
                                c3f.e(mo9Var7, mo9Var2, i26, n58Var11, mo9Var8, n58Var12, i28, jo9Var, i27, i10, i25, p09Var.U());
                            }
                            c68Var4 = c68Var4;
                            i24++;
                            i11 = i29;
                            i7 = i7;
                            i12 = i28;
                            arrayList2 = arrayList2;
                            mo9Var3 = mo9Var8;
                            i32 = i27;
                            n58Var3 = n58Var12;
                            n58Var2 = n58Var2;
                            i2 = i26;
                            listF = listF;
                            mo9Var6 = mo9Var7;
                            n58Var10 = n58Var11;
                            i31 = i25;
                            c68Var = c68Var;
                            size4 = i47;
                        }
                        c68Var3 = c68Var;
                        c68Var2 = c68Var4;
                        i18 = i2;
                        i20 = i7;
                        i19 = i31;
                        n58Var7 = n58Var2;
                        n58Var8 = n58Var3;
                        n58Var9 = n58Var10;
                        i21 = i32;
                        mo9Var5 = mo9Var3;
                        arrayList3 = arrayList2;
                        i22 = i12;
                        mo9Var = mo9Var6;
                    } else {
                        c68Var2 = c68Var6;
                        c68Var3 = c68Var;
                        i18 = i2;
                        i19 = i31;
                        n58Var7 = n58Var2;
                        n58Var8 = n58Var3;
                        n58Var9 = n58Var4;
                        i20 = i7;
                        i21 = i32;
                        mo9Var5 = mo9Var3;
                        arrayList3 = arrayList2;
                        i22 = i12;
                        String str2 = ((gx6) arrayList4.get(i14)).a;
                        iE = c68Var2.e(i11, str2);
                        if (iE < 0) {
                            iE = i10;
                        }
                        iE2 = c68Var3.e(1, str2);
                        for (i23 = i8; i23 < iE2; i23++) {
                            c3f.e(mo9Var, mo9Var2, i18, n58Var9, mo9Var5, n58Var8, i22, jo9Var, i21, i10, i19, iE);
                        }
                    }
                    i14++;
                    arrayList4 = arrayList4;
                    i7 = i20;
                    i11 = -1;
                    n58Var4 = n58Var9;
                    i12 = i22;
                    i31 = i19;
                    arrayList2 = arrayList3;
                    c68Var = c68Var3;
                    mo9Var3 = mo9Var5;
                    i32 = i21;
                    size2 = i46;
                    n58Var3 = n58Var8;
                    n58Var2 = n58Var7;
                    i2 = i18;
                    c68Var6 = c68Var2;
                    o58Var2 = o58Var2;
                }
                n58 n58Var14 = n58Var2;
                n58Var5 = n58Var3;
                n58Var6 = n58Var4;
                mo9Var4 = mo9Var3;
                int i48 = i7;
                ArrayList arrayList5 = arrayList2;
                i15 = i12;
                if (mo9Var2.a > 0) {
                    n58Var6.a(mo9Var4.a);
                    n58Var5.a(mo9Var.a);
                    mo9Var4.a = mo9Var.a + i15 + mo9Var4.a;
                }
                if (n58Var6.b == 0) {
                    i16 = i8;
                } else {
                    i16 = mo9Var4.a - i15;
                }
                size3 = arrayList.size();
                i17 = i8;
                iH = i17;
                while (i17 < size3) {
                    iH = Math.max(iH, ((p09) arrayList.get(i17)).Y());
                    i17++;
                }
                if (bd3.d(j)) {
                    iH = bd3.h(j);
                }
                int i49 = iH;
                return lz6Var.w(i49, Math.max(i16, bd3.i(j)), cn4.a, new yi5(arrayList, n58Var14, n58Var6, n58Var5, n58Var, i48, iZ0, i49, lz6Var, arrayList5));
            }
            i7 = i;
            o58Var2 = o58Var;
            hy6Var2 = hy6Var;
            i8 = 0;
            i9 = i6;
            if (i9 > 0) {
                i10 = (int) (j2 / ((long) i9));
            } else {
                i10 = i8;
            }
            arrayList = new ArrayList();
            n58Var = new n58();
            n58Var2 = new n58();
            arrayList2 = new ArrayList();
            n58 n58Var15 = new n58();
            n58Var3 = new n58();
            mo9 mo9Var10 = new mo9();
            c68Var = c68Var5;
            mo9Var = new mo9();
            i11 = -1;
            mo9Var2 = new mo9();
            i12 = i3;
            jo9Var = new jo9();
            n58Var4 = n58Var15;
            i13 = mo9Var10.a;
            if (i13 <= i32) {
                z = i8;
            } else {
                z = i8;
            }
            jo9Var.a = z;
            size2 = arrayList4.size();
            mo9Var3 = mo9Var10;
            i14 = i8;
            while (i14 < size2) {
                int i410 = size2;
                if (jo9Var.a) {
                    mo9Var6 = mo9Var;
                    n58Var10 = n58Var4;
                    c68Var4 = c68Var6;
                    listF = c3f.f(lz6Var, o58Var2, i7, arrayList4, hy6Var2, i14);
                    size4 = listF.size();
                    i24 = i8;
                    while (i24 < size4) {
                        int i411 = size4;
                        p09Var = (p09) listF.get(i24);
                        if (pd6.q(p09Var.C())) {
                            arrayList2.add(p09Var);
                            i25 = i31;
                            n58Var11 = n58Var10;
                            mo9Var7 = mo9Var6;
                            i26 = i2;
                            n58Var12 = n58Var3;
                            i27 = i32;
                            mo9Var8 = mo9Var3;
                            i28 = i12;
                            i29 = i11;
                        } else {
                            arrayList.add(p09Var);
                            n58Var.a(mo9Var2.a);
                            n58Var2.a(n58Var10.b);
                            i25 = i31;
                            n58Var11 = n58Var10;
                            mo9Var7 = mo9Var6;
                            i26 = i2;
                            n58Var12 = n58Var3;
                            i27 = i32;
                            mo9Var8 = mo9Var3;
                            i28 = i12;
                            i29 = i11;
                            c3f.e(mo9Var7, mo9Var2, i26, n58Var11, mo9Var8, n58Var12, i28, jo9Var, i27, i10, i25, p09Var.U());
                        }
                        c68Var4 = c68Var4;
                        i24++;
                        i11 = i29;
                        i7 = i7;
                        i12 = i28;
                        arrayList2 = arrayList2;
                        mo9Var3 = mo9Var8;
                        i32 = i27;
                        n58Var3 = n58Var12;
                        n58Var2 = n58Var2;
                        i2 = i26;
                        listF = listF;
                        mo9Var6 = mo9Var7;
                        n58Var10 = n58Var11;
                        i31 = i25;
                        c68Var = c68Var;
                        size4 = i411;
                    }
                    c68Var3 = c68Var;
                    c68Var2 = c68Var4;
                    i18 = i2;
                    i20 = i7;
                    i19 = i31;
                    n58Var7 = n58Var2;
                    n58Var8 = n58Var3;
                    n58Var9 = n58Var10;
                    i21 = i32;
                    mo9Var5 = mo9Var3;
                    arrayList3 = arrayList2;
                    i22 = i12;
                    mo9Var = mo9Var6;
                } else {
                    c68Var2 = c68Var6;
                    c68Var3 = c68Var;
                    i18 = i2;
                    i19 = i31;
                    n58Var7 = n58Var2;
                    n58Var8 = n58Var3;
                    n58Var9 = n58Var4;
                    i20 = i7;
                    i21 = i32;
                    mo9Var5 = mo9Var3;
                    arrayList3 = arrayList2;
                    i22 = i12;
                    String str3 = ((gx6) arrayList4.get(i14)).a;
                    iE = c68Var2.e(i11, str3);
                    if (iE < 0) {
                        iE = i10;
                    }
                    iE2 = c68Var3.e(1, str3);
                    while (i23 < iE2) {
                        c3f.e(mo9Var, mo9Var2, i18, n58Var9, mo9Var5, n58Var8, i22, jo9Var, i21, i10, i19, iE);
                    }
                }
                i14++;
                arrayList4 = arrayList4;
                i7 = i20;
                i11 = -1;
                n58Var4 = n58Var9;
                i12 = i22;
                i31 = i19;
                arrayList2 = arrayList3;
                c68Var = c68Var3;
                mo9Var3 = mo9Var5;
                i32 = i21;
                size2 = i410;
                n58Var3 = n58Var8;
                n58Var2 = n58Var7;
                i2 = i18;
                c68Var6 = c68Var2;
                o58Var2 = o58Var2;
            }
            n58 n58Var16 = n58Var2;
            n58Var5 = n58Var3;
            n58Var6 = n58Var4;
            mo9Var4 = mo9Var3;
            int i412 = i7;
            ArrayList arrayList6 = arrayList2;
            i15 = i12;
            if (mo9Var2.a > 0) {
                n58Var6.a(mo9Var4.a);
                n58Var5.a(mo9Var.a);
                mo9Var4.a = mo9Var.a + i15 + mo9Var4.a;
            }
            if (n58Var6.b == 0) {
                i16 = i8;
            } else {
                i16 = mo9Var4.a - i15;
            }
            size3 = arrayList.size();
            i17 = i8;
            iH = i17;
            while (i17 < size3) {
                iH = Math.max(iH, ((p09) arrayList.get(i17)).Y());
                i17++;
            }
            if (bd3.d(j)) {
                iH = bd3.h(j);
            }
            int i413 = iH;
            return lz6Var.w(i413, Math.max(i16, bd3.i(j)), cn4.a, new yi5(arrayList, n58Var16, n58Var6, n58Var5, n58Var, i412, iZ0, i413, lz6Var, arrayList6));
        }
        o58Var = o58Var3;
        i = iMax;
        hy6Var = hy6Var3;
        i2 = i33;
        i3 = iZ1;
        size = arrayList4.size();
        j2 = 0;
        i5 = 0;
        while (i4 < size) {
            str = ((gx6) arrayList4.get(i4)).a;
            if (c68Var5.e(0, str) != 0) {
                i5 = i5;
            } else {
                i5 = i5;
            }
        }
        i6 = i5;
        if (i6 != 0) {
            i7 = i;
            o58Var2 = o58Var;
            hy6Var2 = hy6Var;
            i8 = 0;
            i9 = i6;
        } else {
            i7 = i;
            o58Var2 = o58Var;
            hy6Var2 = hy6Var;
            i8 = 0;
            i9 = i6;
        }
        if (i9 > 0) {
            i10 = (int) (j2 / ((long) i9));
        } else {
            i10 = i8;
        }
        arrayList = new ArrayList();
        n58Var = new n58();
        n58Var2 = new n58();
        arrayList2 = new ArrayList();
        n58 n58Var17 = new n58();
        n58Var3 = new n58();
        mo9 mo9Var11 = new mo9();
        c68Var = c68Var5;
        mo9Var = new mo9();
        i11 = -1;
        mo9Var2 = new mo9();
        i12 = i3;
        jo9Var = new jo9();
        n58Var4 = n58Var17;
        i13 = mo9Var11.a;
        if (i13 <= i32) {
            z = i8;
        } else {
            z = i8;
        }
        jo9Var.a = z;
        size2 = arrayList4.size();
        mo9Var3 = mo9Var11;
        i14 = i8;
        while (i14 < size2) {
            int i414 = size2;
            if (jo9Var.a) {
                mo9Var6 = mo9Var;
                n58Var10 = n58Var4;
                c68Var4 = c68Var6;
                listF = c3f.f(lz6Var, o58Var2, i7, arrayList4, hy6Var2, i14);
                size4 = listF.size();
                i24 = i8;
                while (i24 < size4) {
                    int i415 = size4;
                    p09Var = (p09) listF.get(i24);
                    if (pd6.q(p09Var.C())) {
                        arrayList2.add(p09Var);
                        i25 = i31;
                        n58Var11 = n58Var10;
                        mo9Var7 = mo9Var6;
                        i26 = i2;
                        n58Var12 = n58Var3;
                        i27 = i32;
                        mo9Var8 = mo9Var3;
                        i28 = i12;
                        i29 = i11;
                    } else {
                        arrayList.add(p09Var);
                        n58Var.a(mo9Var2.a);
                        n58Var2.a(n58Var10.b);
                        i25 = i31;
                        n58Var11 = n58Var10;
                        mo9Var7 = mo9Var6;
                        i26 = i2;
                        n58Var12 = n58Var3;
                        i27 = i32;
                        mo9Var8 = mo9Var3;
                        i28 = i12;
                        i29 = i11;
                        c3f.e(mo9Var7, mo9Var2, i26, n58Var11, mo9Var8, n58Var12, i28, jo9Var, i27, i10, i25, p09Var.U());
                    }
                    c68Var4 = c68Var4;
                    i24++;
                    i11 = i29;
                    i7 = i7;
                    i12 = i28;
                    arrayList2 = arrayList2;
                    mo9Var3 = mo9Var8;
                    i32 = i27;
                    n58Var3 = n58Var12;
                    n58Var2 = n58Var2;
                    i2 = i26;
                    listF = listF;
                    mo9Var6 = mo9Var7;
                    n58Var10 = n58Var11;
                    i31 = i25;
                    c68Var = c68Var;
                    size4 = i415;
                }
                c68Var3 = c68Var;
                c68Var2 = c68Var4;
                i18 = i2;
                i20 = i7;
                i19 = i31;
                n58Var7 = n58Var2;
                n58Var8 = n58Var3;
                n58Var9 = n58Var10;
                i21 = i32;
                mo9Var5 = mo9Var3;
                arrayList3 = arrayList2;
                i22 = i12;
                mo9Var = mo9Var6;
            } else {
                c68Var2 = c68Var6;
                c68Var3 = c68Var;
                i18 = i2;
                i19 = i31;
                n58Var7 = n58Var2;
                n58Var8 = n58Var3;
                n58Var9 = n58Var4;
                i20 = i7;
                i21 = i32;
                mo9Var5 = mo9Var3;
                arrayList3 = arrayList2;
                i22 = i12;
                String str4 = ((gx6) arrayList4.get(i14)).a;
                iE = c68Var2.e(i11, str4);
                if (iE < 0) {
                    iE = i10;
                }
                iE2 = c68Var3.e(1, str4);
                while (i23 < iE2) {
                    c3f.e(mo9Var, mo9Var2, i18, n58Var9, mo9Var5, n58Var8, i22, jo9Var, i21, i10, i19, iE);
                }
            }
            i14++;
            arrayList4 = arrayList4;
            i7 = i20;
            i11 = -1;
            n58Var4 = n58Var9;
            i12 = i22;
            i31 = i19;
            arrayList2 = arrayList3;
            c68Var = c68Var3;
            mo9Var3 = mo9Var5;
            i32 = i21;
            size2 = i414;
            n58Var3 = n58Var8;
            n58Var2 = n58Var7;
            i2 = i18;
            c68Var6 = c68Var2;
            o58Var2 = o58Var2;
        }
        n58 n58Var18 = n58Var2;
        n58Var5 = n58Var3;
        n58Var6 = n58Var4;
        mo9Var4 = mo9Var3;
        int i416 = i7;
        ArrayList arrayList7 = arrayList2;
        i15 = i12;
        if (mo9Var2.a > 0) {
            n58Var6.a(mo9Var4.a);
            n58Var5.a(mo9Var.a);
            mo9Var4.a = mo9Var.a + i15 + mo9Var4.a;
        }
        if (n58Var6.b == 0) {
            i16 = i8;
        } else {
            i16 = mo9Var4.a - i15;
        }
        size3 = arrayList.size();
        i17 = i8;
        iH = i17;
        while (i17 < size3) {
            iH = Math.max(iH, ((p09) arrayList.get(i17)).Y());
            i17++;
        }
        if (bd3.d(j)) {
            iH = bd3.h(j);
        }
        int i417 = iH;
        return lz6Var.w(i417, Math.max(i16, bd3.i(j)), cn4.a, new yi5(arrayList, n58Var18, n58Var6, n58Var5, n58Var, i416, iZ0, i417, lz6Var, arrayList7));
    }
}
