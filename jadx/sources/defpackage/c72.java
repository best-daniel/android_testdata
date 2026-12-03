package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c72 implements js7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public c72(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override // defpackage.js7
    public final ks7 d(ls7 ls7Var, List list, long j) {
        int i;
        int[] iArr;
        int i2;
        int[] iArr2;
        list.getClass();
        cn4 cn4Var = cn4.a;
        int i3 = 0;
        int i4 = this.a;
        if (i4 <= 0 || (i = this.b) <= 0) {
            return ls7Var.w(0, 0, cn4Var, new i62(1));
        }
        int i5 = i4 * i;
        List listN0 = jv2.n0(list, i5);
        int iZ0 = ls7Var.z0(72.0f);
        int iZ1 = ls7Var.z0(260.0f);
        int[] iArr3 = new int[i4];
        int i6 = 0;
        while (i6 < i4) {
            Iterator it = pj1.m(i3, i).iterator();
            ra6 ra6Var = (ra6) it;
            if (!ra6Var.d) {
                g8a.t();
                return null;
            }
            xp1 xp1Var = (xp1) it;
            int iD = pj1.d(((fs7) listN0.get((xp1Var.nextInt() * i4) + i6)).u(Integer.MAX_VALUE), iZ0, iZ1);
            while (ra6Var.d) {
                int iD2 = pj1.d(((fs7) listN0.get((xp1Var.nextInt() * i4) + i6)).u(Integer.MAX_VALUE), iZ0, iZ1);
                if (iD < iD2) {
                    iD = iD2;
                }
            }
            iArr3[i6] = iD;
            i6++;
            i3 = 0;
        }
        int iZ2 = ls7Var.z0(140.0f);
        int iG = x40.G(iArr3);
        int[] iArr4 = new int[i4];
        for (int i7 = 0; i7 < i4; i7++) {
            iArr4[i7] = Math.min(iArr3[i7], iZ2);
        }
        int iG2 = x40.G(iArr4);
        int i8 = this.c;
        if (i8 == Integer.MAX_VALUE || i8 < iG2) {
            iArr = iArr3;
        } else {
            if (i8 >= iG) {
                iArr2 = new int[i4];
                int i9 = 0;
                while (i9 < i4) {
                    int i10 = i9;
                    iArr2[i10] = (int) ((((long) iArr3[i9]) * ((long) i8)) / ((long) iG));
                    i9 = i10 + 1;
                    i8 = i8;
                    iArr3 = iArr3;
                }
                i2 = i8;
            } else {
                i2 = i8;
                long j2 = iG - i2;
                int i11 = iG - iG2;
                iArr2 = new int[i4];
                int i12 = 0;
                while (i12 < i4) {
                    int i13 = iArr3[i12];
                    int i14 = i12;
                    iArr2[i14] = i13 - ((int) ((((long) (i13 - iArr4[i12])) * j2) / ((long) i11)));
                    i12 = i14 + 1;
                    iArr4 = iArr4;
                }
            }
            Iterator it2 = x40.x(iArr2).iterator();
            ra6 ra6Var2 = (ra6) it2;
            if (!ra6Var2.d) {
                g8a.t();
                return null;
            }
            xp1 xp1Var2 = (xp1) it2;
            int iNextInt = xp1Var2.nextInt();
            if (ra6Var2.d) {
                int i15 = iArr2[iNextInt];
                do {
                    int iNextInt2 = xp1Var2.nextInt();
                    int i16 = iArr2[iNextInt2];
                    if (i15 < i16) {
                        iNextInt = iNextInt2;
                        i15 = i16;
                    }
                } while (ra6Var2.d);
            }
            iArr2[iNextInt] = (i2 - x40.G(iArr2)) + iArr2[iNextInt];
            iArr = iArr2;
        }
        ArrayList arrayList = new ArrayList(kv2.d(listN0, 10));
        int i17 = 0;
        for (Object obj : listN0) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                kv2.s();
                throw null;
            }
            fs7 fs7Var = (fs7) obj;
            int i19 = iArr[i17 % i4];
            if (i19 < 0) {
                q86.a("width must be >= 0");
            }
            int i20 = i4;
            arrayList.add(fs7Var.z(dd3.h(i19, i19, 0, Integer.MAX_VALUE)));
            i17 = i18;
            i4 = i20;
        }
        int i21 = i4;
        int i22 = 0;
        int[] iArr5 = new int[i];
        int i23 = 0;
        while (i23 < i) {
            Iterator it3 = pj1.m(i22, i21).iterator();
            ra6 ra6Var3 = (ra6) it3;
            if (!ra6Var3.d) {
                g8a.t();
                return null;
            }
            xp1 xp1Var3 = (xp1) it3;
            int i24 = i23 * i21;
            int i25 = ((p09) arrayList.get(xp1Var3.nextInt() + i24)).b;
            while (ra6Var3.d) {
                int i26 = ((p09) arrayList.get(xp1Var3.nextInt() + i24)).b;
                if (i25 < i26) {
                    i25 = i26;
                }
            }
            iArr5[i23] = i25;
            i23++;
            i22 = 0;
        }
        int iG3 = x40.G(iArr);
        List<fs7> listJ = jv2.J(list, i5);
        ArrayList arrayList2 = new ArrayList(kv2.d(listJ, 10));
        for (fs7 fs7Var2 : listJ) {
            int iZ3 = ls7Var.z0(1.0f);
            if (!((iZ3 >= 0) & (iG3 >= 0))) {
                q86.a("width and height must be >= 0");
            }
            arrayList2.add(fs7Var2.z(dd3.h(iG3, iG3, iZ3, iZ3)));
        }
        int iG4 = x40.G(iArr5);
        int size = arrayList2.size();
        int i27 = 0;
        int i28 = 0;
        while (i27 < size) {
            Object obj2 = arrayList2.get(i27);
            i27++;
            i28 += ((p09) obj2).b;
        }
        return ls7Var.w(iG3, iG4 + i28, cn4Var, new ny0(this.b, this.a, arrayList, iArr, iArr5, arrayList2));
    }
}
