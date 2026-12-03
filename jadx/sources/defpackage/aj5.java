package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class aj5 implements js7 {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public aj5(float f, float f2, int i, boolean z) {
        this.a = f;
        this.b = f2;
        this.c = i;
        this.d = z;
    }

    @Override // defpackage.js7
    public final ks7 d(final ls7 ls7Var, List list, long j) {
        int i;
        list.getClass();
        final int iZ0 = ls7Var.z0(this.a);
        int iZ1 = ls7Var.z0(this.b);
        int i2 = 0;
        int iH = bd3.d(j) ? bd3.h(j) : 0;
        int i3 = this.c;
        final int iMax = Math.max(0, (iH - ((i3 - 1) * iZ0)) / i3);
        final int size = list.size();
        final p09[] p09VarArr = new p09[size];
        int[] iArr = new int[size];
        final mo9 mo9Var = new mo9();
        int i4 = 0;
        int iMax2 = 0;
        while (i4 < size) {
            fs7 fs7Var = (fs7) list.get(i4);
            Object objV = pd6.v(fs7Var.C());
            int[] iArr2 = iArr;
            int i5 = i3;
            p09 p09VarZ = fs7Var.z(dd3.b(0, ppb.k(objV instanceof tw9 ? (tw9) objV : null, iMax), 0, 0, 13));
            p09VarArr[i4] = p09VarZ;
            iMax2 = Math.max(iMax2, p09VarZ.Y());
            if (pd6.q(p09VarZ.C())) {
                i = -1;
            } else {
                i = mo9Var.a;
                mo9Var.a = i + 1;
            }
            iArr2[i4] = i;
            i4++;
            i2 = 0;
            i3 = i5;
            iArr = iArr2;
        }
        final int[] iArr3 = iArr;
        int i6 = i2;
        int i7 = i3;
        final int i8 = ((mo9Var.a + i7) - 1) / i7;
        int iH2 = iMax2;
        final int[] iArr4 = new int[i8];
        for (int i9 = i6; i9 < size; i9++) {
            int i10 = iArr3[i9];
            if (i10 >= 0) {
                int i11 = i10 / i7;
                int i12 = iArr4[i11];
                p09 p09Var = p09VarArr[i9];
                if (p09Var == null) {
                    oq3.n("Required value was null.");
                    return null;
                }
                iArr4[i11] = Math.max(i12, p09Var.U());
            }
        }
        final int[] iArr5 = new int[i8];
        int i13 = i6;
        int i14 = i13;
        while (i13 < i8) {
            iArr5[i13] = i14;
            i14 += iArr4[i13] + iZ1;
            i13++;
        }
        if (i8 != 0) {
            i6 = i14 - iZ1;
        }
        if (bd3.d(j)) {
            iH2 = bd3.h(j);
        }
        final int i15 = iH2;
        int iMax3 = Math.max(i6, bd3.i(j));
        final int i16 = this.c;
        final boolean z = this.d;
        return ls7Var.w(i15, iMax3, cn4.a, new Function1() { // from class: zi5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                o09 o09Var = (o09) obj;
                o09Var.getClass();
                int i17 = 0;
                while (true) {
                    int i18 = size;
                    int[] iArr6 = iArr3;
                    p09[] p09VarArr2 = p09VarArr;
                    if (i17 >= i18) {
                        for (int i19 = 0; i19 < i18; i19++) {
                            if (iArr6[i19] < 0) {
                                p09 p09Var2 = p09VarArr2[i19];
                                if (p09Var2 == null) {
                                    oq3.n("Required value was null.");
                                    return null;
                                }
                                ppb.g(o09Var, p09Var2, 0, 0);
                            }
                        }
                        return iic.a;
                    }
                    int i20 = iArr6[i17];
                    if (i20 >= 0) {
                        p09 p09Var3 = p09VarArr2[i17];
                        if (p09Var3 == null) {
                            oq3.n("Required value was null.");
                            return null;
                        }
                        int i21 = i16;
                        int i22 = i20 / i21;
                        int i23 = i20 % i21;
                        int i24 = i22 == i8 + (-1) ? mo9Var.a - (i22 * i21) : i21;
                        int i25 = iArr5[i22];
                        boolean z2 = z;
                        int i26 = iMax;
                        int i27 = iZ0;
                        int iY = ((i27 + i26) * i23) + (z2 ? (i26 + i27) * (i21 - i24) : 0);
                        if (z2) {
                            iY = (iY + i26) - p09Var3.Y();
                        }
                        int iU = z2 ? 0 : (iArr4[i22] - p09Var3.U()) / 2;
                        if (ls7Var.getLayoutDirection() == vv6.b) {
                            iY = (i15 - iY) - p09Var3.Y();
                        }
                        ppb.g(o09Var, p09Var3, iY, i25 + iU);
                    }
                    i17++;
                }
            }
        });
    }
}
