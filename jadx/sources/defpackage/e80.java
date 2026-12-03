package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e80 implements Runnable {
    public final /* synthetic */ List a;
    public final /* synthetic */ List b;
    public final /* synthetic */ int c;
    public final /* synthetic */ g80 d;

    public e80(g80 g80Var, List list, List list2, int i) {
        this.d = g80Var;
        this.a = list;
        this.b = list2;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        x64 x64Var;
        int i3;
        w64 w64Var;
        t64 t64Var;
        int i4;
        x64 x64Var2;
        x64 x64Var3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        h9d h9dVar = new h9d(this, 7);
        int size = this.a.size();
        int size2 = this.b.size();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        w64 w64Var2 = new w64();
        int i12 = 0;
        w64Var2.a = 0;
        w64Var2.b = size;
        w64Var2.c = 0;
        w64Var2.d = size2;
        arrayList2.add(w64Var2);
        int i13 = size + size2;
        int i14 = 1;
        int i15 = 2;
        int i16 = (((i13 + 1) / 2) * 2) + 1;
        int[] iArr = new int[i16];
        int i17 = i16 / 2;
        int[] iArr2 = new int[i16];
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            w64 w64Var3 = (w64) arrayList2.remove(arrayList2.size() - i14);
            if (w64Var3.b() >= i14 && w64Var3.a() >= i14) {
                int iA = ((w64Var3.a() + w64Var3.b()) + i14) / i15;
                int i18 = i14 + i17;
                iArr[i18] = w64Var3.a;
                iArr2[i18] = w64Var3.b;
                int i19 = i12;
                while (true) {
                    if (i19 >= iA) {
                        i = i15;
                        i2 = i17;
                        x64Var = null;
                        break;
                    }
                    int i20 = Math.abs(w64Var3.b() - w64Var3.a()) % i15 == i14 ? i14 : i12;
                    int iB = w64Var3.b() - w64Var3.a();
                    int i21 = -i19;
                    i = i15;
                    int i22 = i21;
                    while (true) {
                        if (i22 > i19) {
                            i2 = i17;
                            i4 = iA;
                            x64Var2 = null;
                            break;
                        }
                        if (i22 == i21 || (i22 != i19 && iArr[i22 + 1 + i17] > iArr[(i22 - 1) + i17])) {
                            i9 = iArr[i22 + 1 + i17];
                            i10 = i9;
                        } else {
                            i9 = iArr[(i22 - 1) + i17];
                            i10 = i9 + 1;
                        }
                        int i23 = i22;
                        int i24 = ((i10 - w64Var3.a) + w64Var3.c) - i23;
                        if (i19 != 0 && i10 == i9) {
                            i24--;
                        }
                        int i25 = i17;
                        int i26 = i10;
                        int i27 = i24;
                        i2 = i25;
                        i4 = iA;
                        while (i26 < w64Var3.b && i27 < w64Var3.d && h9dVar.j(i26, i27)) {
                            i26++;
                            i27++;
                        }
                        iArr[i23 + i2] = i26;
                        if (i20 != 0) {
                            int i28 = iB - i23;
                            i11 = i20;
                            if (i28 >= i21 + 1 && i28 <= i19 - 1 && iArr2[i28 + i2] <= i26) {
                                x64Var2 = new x64();
                                x64Var2.b = i9;
                                x64Var2.c = i24;
                                x64Var2.d = i26;
                                x64Var2.e = i27;
                                x64Var2.a = false;
                                break;
                            }
                        } else {
                            i11 = i20;
                        }
                        i22 = i23 + 2;
                        i17 = i2;
                        iA = i4;
                        i20 = i11;
                    }
                    if (x64Var2 != null) {
                        x64Var = x64Var2;
                        break;
                    }
                    boolean z = (w64Var3.b() - w64Var3.a()) % 2 == 0;
                    int iB2 = w64Var3.b() - w64Var3.a();
                    int i29 = i21;
                    while (true) {
                        if (i29 > i19) {
                            x64Var3 = null;
                            break;
                        }
                        if (i29 == i21 || (i29 != i19 && iArr2[i29 + 1 + i2] < iArr2[(i29 - 1) + i2])) {
                            i5 = iArr2[i29 + 1 + i2];
                            i6 = i5;
                        } else {
                            i5 = iArr2[(i29 - 1) + i2];
                            i6 = i5 - 1;
                        }
                        boolean z2 = z;
                        int i30 = w64Var3.d - ((w64Var3.b - i6) - i29);
                        int i31 = (i19 == 0 || i6 != i5) ? i30 : i30 + 1;
                        int i32 = iB2;
                        while (true) {
                            if (i6 > w64Var3.a && i30 > w64Var3.c) {
                                i7 = i29;
                                if (!h9dVar.j(i6 - 1, i30 - 1)) {
                                    break;
                                }
                                i6--;
                                i30--;
                                i29 = i7;
                            } else {
                                i7 = i29;
                                break;
                            }
                        }
                        iArr2[i7 + i2] = i6;
                        if (z2 && (i8 = i32 - i7) >= i21 && i8 <= i19 && iArr[i8 + i2] >= i6) {
                            x64Var3 = new x64();
                            x64Var3.b = i6;
                            x64Var3.c = i30;
                            x64Var3.d = i5;
                            x64Var3.e = i31;
                            x64Var3.a = true;
                            break;
                        }
                        i29 = i7 + 2;
                        z = z2;
                        iB2 = i32;
                    }
                    if (x64Var3 != null) {
                        x64Var = x64Var3;
                        break;
                    }
                    i19++;
                    i15 = i;
                    i17 = i2;
                    iA = i4;
                    i14 = 1;
                    i12 = 0;
                }
            } else {
                i = i15;
                i2 = i17;
                x64Var = null;
                break;
            }
            if (x64Var != null) {
                if (x64Var.a() > 0) {
                    int i33 = x64Var.e;
                    int i34 = x64Var.c;
                    int i35 = i33 - i34;
                    int i36 = x64Var.d;
                    int i37 = x64Var.b;
                    int i38 = i36 - i37;
                    if (i35 == i38) {
                        t64Var = new t64(i37, i34, i38);
                    } else if (x64Var.a) {
                        t64Var = new t64(i37, i34, x64Var.a());
                    } else {
                        t64Var = i35 > i38 ? new t64(i37, i34 + 1, x64Var.a()) : new t64(i37 + 1, i34, x64Var.a());
                    }
                    arrayList.add(t64Var);
                }
                if (arrayList3.isEmpty()) {
                    w64Var = new w64();
                    i3 = 1;
                } else {
                    i3 = 1;
                    w64Var = (w64) arrayList3.remove(arrayList3.size() - 1);
                }
                w64Var.a = w64Var3.a;
                w64Var.c = w64Var3.c;
                w64Var.b = x64Var.b;
                w64Var.d = x64Var.c;
                arrayList2.add(w64Var);
                w64Var3.b = w64Var3.b;
                w64Var3.d = w64Var3.d;
                w64Var3.a = x64Var.d;
                w64Var3.c = x64Var.e;
                arrayList2.add(w64Var3);
            } else {
                i3 = 1;
                arrayList3.add(w64Var3);
            }
            i15 = i;
            i14 = i3;
            i17 = i2;
            i12 = 0;
        }
        Collections.sort(arrayList, xxe.a);
        this.d.c.execute(new ub5(this, new u64(h9dVar, arrayList, iArr, iArr2), false, i15));
    }
}
