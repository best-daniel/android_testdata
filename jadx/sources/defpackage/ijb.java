package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ijb implements kz6 {
    public final /* synthetic */ ix6 a;
    public final /* synthetic */ w07 b;
    public final /* synthetic */ lia c;
    public final /* synthetic */ float d;
    public final /* synthetic */ ds0 e;
    public final /* synthetic */ int f;

    public ijb(ix6 ix6Var, w07 w07Var, lia liaVar, float f, ds0 ds0Var, int i) {
        this.a = ix6Var;
        this.b = w07Var;
        this.c = liaVar;
        this.d = f;
        this.e = ds0Var;
        this.f = i;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0268  */
    /* JADX WARN: Code duplicated, block: B:109:0x0285  */
    /* JADX WARN: Code duplicated, block: B:10:0x0033  */
    /* JADX WARN: Code duplicated, block: B:110:0x028c  */
    /* JADX WARN: Code duplicated, block: B:114:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:115:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:118:0x02be  */
    /* JADX WARN: Code duplicated, block: B:122:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:127:0x00f8 A[EDGE_INSN: B:127:0x00f8->B:38:0x00f8 BREAK  A[LOOP:1: B:22:0x009f->B:36:0x00eb], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00eb A[LOOP:1: B:22:0x009f->B:36:0x00eb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x016e  */
    /* JADX WARN: Code duplicated, block: B:79:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:89:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:92:0x0206  */
    /* JADX WARN: Code duplicated, block: B:94:0x020a  */
    @Override // defpackage.kz6
    public final ks7 a(lz6 lz6Var, long j) {
        int iIntValue;
        o58 o58Var;
        w07 w07Var;
        int i;
        sqb sqbVar;
        int size;
        long jE;
        int i2;
        int i3;
        o58 o58Var2;
        int i4;
        w07 w07Var2;
        int i5;
        int i6;
        ArrayList arrayList;
        n58 n58Var;
        int size2;
        int i7;
        int i8;
        int iU;
        int i9;
        int i10;
        int iJ;
        int iH;
        int i11;
        String str;
        int i12;
        o58 o58Var3;
        int iE;
        sqb sqbVar2;
        int i13;
        ArrayList arrayList2;
        o58 o58Var4;
        boolean z;
        int i14;
        c68 c68Var;
        n58 n58Var2;
        int i15;
        int i16;
        int iE2;
        long[] jArr;
        long[] jArr2;
        long j2;
        int i17;
        ArrayList arrayList3 = this.a.a;
        sqb sqbVar3 = lz6Var.b;
        int iZ0 = sqbVar3.z0(this.d);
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
                iIntValue = this.f;
            }
        } else {
            iIntValue = this.f;
        }
        int iIntValue3 = tf6Var != null ? ((Number) tf6Var.a.invoke()).intValue() : 0;
        w07 w07Var3 = this.b;
        td0 td0Var = w07Var3.c;
        c68 c68Var2 = w07Var3.b;
        c68 c68Var3 = w07Var3.a;
        int i18 = iIntValue3 - td0Var.b;
        int iO = qr7.o(iIntValue * 0.5f);
        int i19 = i18 - iO;
        int i20 = i18 + iIntValue + iO;
        o58 o58Var5 = new o58();
        if (c68Var3.e > (arrayList3.size() * 2) + 64) {
            HashSet hashSet = new HashSet();
            int size3 = arrayList3.size();
            int i21 = 0;
            while (i21 < size3) {
                Object obj = arrayList3.get(i21);
                i21++;
                hashSet.add(((gx6) obj).a);
            }
            long[] jArr3 = c68Var3.a;
            int length = jArr3.length - 2;
            int i22 = 8;
            o58Var = o58Var5;
            if (length >= 0) {
                int i23 = 0;
                while (true) {
                    long j3 = jArr3[i23];
                    w07Var = w07Var3;
                    i = iZ0;
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i23 != length) {
                            break;
                            break;
                        }
                        i23++;
                        iZ0 = i;
                        w07Var3 = w07Var;
                        i22 = 8;
                    } else {
                        int i24 = 8 - ((~(i23 - length)) >>> 31);
                        int i25 = 0;
                        while (i25 < i24) {
                            if ((j3 & 255) < 128) {
                                i17 = i22;
                                int i26 = (i23 << 3) + i25;
                                j2 = j3;
                                Object obj2 = c68Var3.b[i26];
                                int i27 = c68Var3.c[i26];
                                if (!hashSet.contains((String) obj2)) {
                                    c68Var3.g(i26);
                                }
                            } else {
                                j2 = j3;
                                i17 = i22;
                            }
                            j3 = j2 >> i17;
                            i25++;
                            i22 = i17;
                        }
                        if (i24 != i22) {
                            break;
                        }
                        if (i23 != length) {
                            break;
                        }
                        i23++;
                        iZ0 = i;
                        w07Var3 = w07Var;
                        i22 = 8;
                    }
                }
            } else {
                w07Var = w07Var3;
                i = iZ0;
            }
            long[] jArr4 = c68Var2.a;
            int length2 = jArr4.length - 2;
            if (length2 >= 0) {
                int i28 = 0;
                while (true) {
                    long j4 = jArr4[i28];
                    sqbVar = sqbVar3;
                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i29 = 8 - ((~(i28 - length2)) >>> 31);
                        int i30 = 0;
                        while (i30 < i29) {
                            if ((j4 & 255) < 128) {
                                int i31 = (i28 << 3) + i30;
                                jArr2 = jArr4;
                                Object obj3 = c68Var2.b[i31];
                                int i32 = c68Var2.c[i31];
                                if (!hashSet.contains((String) obj3)) {
                                    c68Var2.g(i31);
                                }
                            } else {
                                jArr2 = jArr4;
                            }
                            j4 >>= 8;
                            i30++;
                            jArr4 = jArr2;
                        }
                        jArr = jArr4;
                        if (i29 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr4;
                    }
                    if (i28 == length2) {
                        break;
                    }
                    i28++;
                    sqbVar3 = sqbVar;
                    jArr4 = jArr;
                }
            }
            size = arrayList3.size();
            jE = 0;
            i3 = 0;
            for (i2 = 0; i2 < size; i2++) {
                String str2 = ((gx6) arrayList3.get(i2)).a;
                iE2 = c68Var3.e(-1, str2);
                if (iE2 < 0 && c68Var2.e(-1, str2) != 0) {
                    jE += (long) iE2;
                    i3++;
                }
            }
            if (i3 != 0 && !arrayList3.isEmpty()) {
                o58Var2 = o58Var;
                i4 = i;
                w07Var2 = w07Var;
                if (!ljb.g(lz6Var, o58Var2, j, arrayList3, w07Var2, i4, 0).isEmpty()) {
                    i5 = 0;
                    jE = c68Var3.e(0, ((gx6) arrayList3.get(0)).a);
                    i3 = 1;
                }
                if (i3 > 0) {
                    i6 = (int) (jE / ((long) i3));
                } else {
                    i6 = i5;
                }
                arrayList = new ArrayList();
                n58Var = new n58();
                size2 = arrayList3.size();
                i7 = i5;
                i8 = i7;
                iU = i8;
                i9 = iU;
                while (i8 < size2) {
                    str = ((gx6) arrayList3.get(i8)).a;
                    if (i9 != 0) {
                        i12 = iU + i4;
                    } else {
                        i12 = iU;
                    }
                    o58Var3 = o58Var2;
                    iE = c68Var3.e(-1, str);
                    if (iE < 0) {
                        iE = i6;
                    }
                    if (i12 <= i20 || i12 + iE < i19) {
                        sqbVar2 = sqbVar;
                        i13 = i19;
                        arrayList2 = arrayList;
                        o58Var4 = o58Var3;
                        z = false;
                        i14 = i12;
                        c68Var = c68Var3;
                        n58Var2 = n58Var;
                        i15 = size2;
                        i16 = i7;
                        if (c68Var2.e(-1, str) != 0) {
                            iU = i14 + iE;
                            i7 = i16;
                            i9 = 1;
                        } else {
                            i7 = i16;
                        }
                    } else {
                        int iMax = i7;
                        sqbVar2 = sqbVar;
                        i13 = i19;
                        arrayList2 = arrayList;
                        o58 o58Var6 = o58Var3;
                        z = false;
                        c68Var = c68Var3;
                        n58Var2 = n58Var;
                        i15 = size2;
                        List listG = ljb.g(lz6Var, o58Var6, j, arrayList3, w07Var2, i4, i8);
                        int size4 = listG.size();
                        int i33 = 0;
                        while (i33 < size4) {
                            o58 o58Var7 = o58Var6;
                            p09 p09Var = (p09) listG.get(i33);
                            boolean zQ = pd6.q(p09Var.C());
                            if (i9 != 0 && !zQ) {
                                iU += i4;
                            }
                            arrayList2.add(p09Var);
                            n58Var2.a(iU);
                            iU = p09Var.U() + iU;
                            if (!zQ) {
                                i9 = 1;
                            }
                            iMax = Math.max(iMax, p09Var.Y());
                            i33++;
                            o58Var6 = o58Var7;
                        }
                        o58Var4 = o58Var6;
                        i7 = iMax;
                    }
                    i8++;
                    arrayList = arrayList2;
                    i6 = i6;
                    sqbVar = sqbVar2;
                    size2 = i15;
                    i19 = i13;
                    o58Var2 = o58Var4;
                    n58Var = n58Var2;
                    c68Var3 = c68Var;
                }
                i10 = i7;
                sqb sqbVar4 = sqbVar;
                ArrayList arrayList4 = arrayList;
                n58 n58Var3 = n58Var;
                if (bd3.d(j)) {
                    iH = bd3.h(j);
                } else {
                    iJ = bd3.j(j);
                    if (i10 >= iJ) {
                        iJ = i10;
                    }
                    iH = iJ;
                }
                i11 = bd3.i(j);
                if (iU < i11) {
                    iU = i11;
                }
                return lz6Var.w(iH, iU, cn4.a, new ve2(arrayList4, this.e, iH, sqbVar4.getLayoutDirection(), n58Var3));
            }
            o58Var2 = o58Var;
            i4 = i;
            w07Var2 = w07Var;
            i5 = 0;
            if (i3 > 0) {
                i6 = (int) (jE / ((long) i3));
            } else {
                i6 = i5;
            }
            arrayList = new ArrayList();
            n58Var = new n58();
            size2 = arrayList3.size();
            i7 = i5;
            i8 = i7;
            iU = i8;
            i9 = iU;
            while (i8 < size2) {
                str = ((gx6) arrayList3.get(i8)).a;
                if (i9 != 0) {
                    i12 = iU + i4;
                } else {
                    i12 = iU;
                }
                o58Var3 = o58Var2;
                iE = c68Var3.e(-1, str);
                if (iE < 0) {
                    iE = i6;
                }
                if (i12 <= i20) {
                    sqbVar2 = sqbVar;
                    i13 = i19;
                    arrayList2 = arrayList;
                    o58Var4 = o58Var3;
                    z = false;
                    i14 = i12;
                    c68Var = c68Var3;
                    n58Var2 = n58Var;
                    i15 = size2;
                    i16 = i7;
                    if (c68Var2.e(-1, str) != 0) {
                        iU = i14 + iE;
                        i7 = i16;
                        i9 = 1;
                    } else {
                        i7 = i16;
                    }
                } else {
                    sqbVar2 = sqbVar;
                    i13 = i19;
                    arrayList2 = arrayList;
                    o58Var4 = o58Var3;
                    z = false;
                    i14 = i12;
                    c68Var = c68Var3;
                    n58Var2 = n58Var;
                    i15 = size2;
                    i16 = i7;
                    if (c68Var2.e(-1, str) != 0) {
                        iU = i14 + iE;
                        i7 = i16;
                        i9 = 1;
                    } else {
                        i7 = i16;
                    }
                }
                i8++;
                arrayList = arrayList2;
                i6 = i6;
                sqbVar = sqbVar2;
                size2 = i15;
                i19 = i13;
                o58Var2 = o58Var4;
                n58Var = n58Var2;
                c68Var3 = c68Var;
            }
            i10 = i7;
            sqb sqbVar5 = sqbVar;
            ArrayList arrayList5 = arrayList;
            n58 n58Var4 = n58Var;
            if (bd3.d(j)) {
                iH = bd3.h(j);
            } else {
                iJ = bd3.j(j);
                if (i10 >= iJ) {
                    iJ = i10;
                }
                iH = iJ;
            }
            i11 = bd3.i(j);
            if (iU < i11) {
                iU = i11;
            }
            return lz6Var.w(iH, iU, cn4.a, new ve2(arrayList5, this.e, iH, sqbVar5.getLayoutDirection(), n58Var4));
        }
        o58Var = o58Var5;
        w07Var = w07Var3;
        i = iZ0;
        sqbVar = sqbVar3;
        size = arrayList3.size();
        jE = 0;
        i3 = 0;
        while (i2 < size) {
            String str3 = ((gx6) arrayList3.get(i2)).a;
            iE2 = c68Var3.e(-1, str3);
            if (iE2 < 0) {
            }
        }
        if (i3 != 0) {
            o58Var2 = o58Var;
            i4 = i;
            w07Var2 = w07Var;
            i5 = 0;
        } else {
            o58Var2 = o58Var;
            i4 = i;
            w07Var2 = w07Var;
            i5 = 0;
        }
        if (i3 > 0) {
            i6 = (int) (jE / ((long) i3));
        } else {
            i6 = i5;
        }
        arrayList = new ArrayList();
        n58Var = new n58();
        size2 = arrayList3.size();
        i7 = i5;
        i8 = i7;
        iU = i8;
        i9 = iU;
        while (i8 < size2) {
            str = ((gx6) arrayList3.get(i8)).a;
            if (i9 != 0) {
                i12 = iU + i4;
            } else {
                i12 = iU;
            }
            o58Var3 = o58Var2;
            iE = c68Var3.e(-1, str);
            if (iE < 0) {
                iE = i6;
            }
            if (i12 <= i20) {
                sqbVar2 = sqbVar;
                i13 = i19;
                arrayList2 = arrayList;
                o58Var4 = o58Var3;
                z = false;
                i14 = i12;
                c68Var = c68Var3;
                n58Var2 = n58Var;
                i15 = size2;
                i16 = i7;
                if (c68Var2.e(-1, str) != 0) {
                    iU = i14 + iE;
                    i7 = i16;
                    i9 = 1;
                } else {
                    i7 = i16;
                }
            } else {
                sqbVar2 = sqbVar;
                i13 = i19;
                arrayList2 = arrayList;
                o58Var4 = o58Var3;
                z = false;
                i14 = i12;
                c68Var = c68Var3;
                n58Var2 = n58Var;
                i15 = size2;
                i16 = i7;
                if (c68Var2.e(-1, str) != 0) {
                    iU = i14 + iE;
                    i7 = i16;
                    i9 = 1;
                } else {
                    i7 = i16;
                }
            }
            i8++;
            arrayList = arrayList2;
            i6 = i6;
            sqbVar = sqbVar2;
            size2 = i15;
            i19 = i13;
            o58Var2 = o58Var4;
            n58Var = n58Var2;
            c68Var3 = c68Var;
        }
        i10 = i7;
        sqb sqbVar6 = sqbVar;
        ArrayList arrayList6 = arrayList;
        n58 n58Var5 = n58Var;
        if (bd3.d(j)) {
            iH = bd3.h(j);
        } else {
            iJ = bd3.j(j);
            if (i10 >= iJ) {
                iJ = i10;
            }
            iH = iJ;
        }
        i11 = bd3.i(j);
        if (iU < i11) {
            iU = i11;
        }
        return lz6Var.w(iH, iU, cn4.a, new ve2(arrayList6, this.e, iH, sqbVar6.getLayoutDirection(), n58Var5));
    }
}
