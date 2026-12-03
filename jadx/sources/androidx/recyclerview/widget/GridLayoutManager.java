package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import defpackage.a5;
import defpackage.bo9;
import defpackage.ch0;
import defpackage.cs2;
import defpackage.ej5;
import defpackage.fj5;
import defpackage.g8a;
import defpackage.hu4;
import defpackage.le0;
import defpackage.n5;
import defpackage.oe9;
import defpackage.oq3;
import defpackage.q47;
import defpackage.rsc;
import defpackage.sn9;
import defpackage.tn9;
import defpackage.zr3;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public boolean E;
    public int F;
    public int[] G;
    public View[] H;
    public final SparseIntArray I;
    public final SparseIntArray J;
    public a5 K;
    public final Rect L;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new ej5(7);
        this.L = new Rect();
        o1(sn9.I(context, attributeSet, i, i2).b);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.sn9
    public final boolean C0() {
        return this.z == null && !this.E;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void E0(bo9 bo9Var, q47 q47Var, cs2 cs2Var) {
        int i;
        int iR = this.F;
        for (int i2 = 0; i2 < this.F && (i = q47Var.d) >= 0 && i < bo9Var.b() && iR > 0; i2++) {
            int i3 = q47Var.d;
            cs2Var.b(i3, Math.max(0, q47Var.g));
            iR -= this.K.r(i3);
            q47Var.d += q47Var.e;
        }
    }

    @Override // defpackage.sn9
    public final int J(zr3 zr3Var, bo9 bo9Var) {
        if (this.p == 0) {
            return this.F;
        }
        if (bo9Var.b() < 1) {
            return 0;
        }
        return k1(bo9Var.b() - 1, zr3Var, bo9Var) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View Q0(zr3 zr3Var, bo9 bo9Var, boolean z, boolean z2) {
        int i;
        int iV;
        int iV2 = v();
        int i2 = 1;
        if (z2) {
            iV = v() - 1;
            i = -1;
            i2 = -1;
        } else {
            i = iV2;
            iV = 0;
        }
        int iB = bo9Var.b();
        J0();
        int iK = this.r.k();
        int iG = this.r.g();
        View view = null;
        View view2 = null;
        while (iV != i) {
            View viewU = u(iV);
            int iH = sn9.H(viewU);
            if (iH >= 0 && iH < iB && l1(iH, zr3Var, bo9Var) == 0) {
                if (((tn9) viewU.getLayoutParams()).a.h()) {
                    if (view2 == null) {
                        view2 = viewU;
                    }
                } else {
                    if (this.r.e(viewU) < iG && this.r.b(viewU) >= iK) {
                        return viewU;
                    }
                    if (view == null) {
                        view = viewU;
                    }
                }
            }
            iV += i2;
        }
        return view != null ? view : view2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e2, code lost:
    
        if (r13 == (r2 > r15)) goto L57;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.sn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View T(android.view.View r23, int r24, defpackage.zr3 r25, defpackage.bo9 r26) {
        /*
            Method dump skipped, instruction units count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.T(android.view.View, int, zr3, bo9):android.view.View");
    }

    @Override // defpackage.sn9
    public final void V(zr3 zr3Var, bo9 bo9Var, n5 n5Var) {
        super.V(zr3Var, bo9Var, n5Var);
        n5Var.g("android.widget.GridView");
    }

    @Override // defpackage.sn9
    public final void W(zr3 zr3Var, bo9 bo9Var, View view, n5 n5Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = n5Var.a;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof fj5)) {
            X(view, n5Var);
            return;
        }
        fj5 fj5Var = (fj5) layoutParams;
        int iK1 = k1(fj5Var.a.b(), zr3Var, bo9Var);
        int i = this.p;
        int i2 = fj5Var.e;
        int i3 = fj5Var.f;
        if (i == 0) {
            accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i2, i3, iK1, 1, false, false));
        } else {
            accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(iK1, 1, i2, i3, false, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v31 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void W0(zr3 zr3Var, bo9 bo9Var, q47 q47Var, le0 le0Var) {
        int i;
        int i2;
        int i3;
        int iD;
        int iE;
        int iW;
        int iW2;
        ?? r12;
        int i4;
        View viewB;
        int iJ = this.r.j();
        boolean z = iJ != 1073741824;
        int i5 = v() > 0 ? this.G[this.F] : 0;
        if (z) {
            p1();
        }
        boolean z2 = q47Var.e == 1;
        int iL1 = this.F;
        if (!z2) {
            iL1 = l1(q47Var.d, zr3Var, bo9Var) + m1(q47Var.d, zr3Var, bo9Var);
        }
        int i6 = 0;
        while (i6 < this.F && (i4 = q47Var.d) >= 0 && i4 < bo9Var.b() && iL1 > 0) {
            int i7 = q47Var.d;
            int iM1 = m1(i7, zr3Var, bo9Var);
            if (iM1 > this.F) {
                oq3.n(ch0.h(this.F, " spans.", ch0.n("Item at position ", i7, " requires ", iM1, " spans but GridLayoutManager has only ")));
                return;
            }
            iL1 -= iM1;
            if (iL1 < 0 || (viewB = q47Var.b(zr3Var)) == null) {
                break;
            }
            this.H[i6] = viewB;
            i6++;
        }
        if (i6 == 0) {
            le0Var.a = true;
            return;
        }
        if (z2) {
            i3 = 1;
            i2 = i6;
            i = 0;
        } else {
            i = i6 - 1;
            i2 = -1;
            i3 = -1;
        }
        int i8 = 0;
        while (i != i2) {
            View view = this.H[i];
            fj5 fj5Var = (fj5) view.getLayoutParams();
            int iM2 = m1(sn9.H(view), zr3Var, bo9Var);
            fj5Var.f = iM2;
            fj5Var.e = i8;
            i8 += iM2;
            i += i3;
        }
        float f = 0.0f;
        int i9 = 0;
        for (int i10 = 0; i10 < i6; i10++) {
            View view2 = this.H[i10];
            if (q47Var.k != null) {
                r12 = 0;
                r12 = 0;
                if (z2) {
                    b(view2, -1, true);
                } else {
                    b(view2, 0, true);
                }
            } else if (z2) {
                r12 = 0;
                b(view2, -1, false);
            } else {
                r12 = 0;
                b(view2, 0, false);
            }
            RecyclerView recyclerView = this.b;
            Rect rect = this.L;
            if (recyclerView == null) {
                rect.set(r12, r12, r12, r12);
            } else {
                rect.set(recyclerView.L(view2));
            }
            n1(view2, iJ, r12);
            int iC = this.r.c(view2);
            if (iC > i9) {
                i9 = iC;
            }
            float fD = (this.r.d(view2) * 1.0f) / ((fj5) view2.getLayoutParams()).f;
            if (fD > f) {
                f = fD;
            }
        }
        if (z) {
            h1(Math.max(Math.round(f * this.F), i5));
            i9 = 0;
            for (int i11 = 0; i11 < i6; i11++) {
                View view3 = this.H[i11];
                n1(view3, 1073741824, true);
                int iC2 = this.r.c(view3);
                if (iC2 > i9) {
                    i9 = iC2;
                }
            }
        }
        for (int i12 = 0; i12 < i6; i12++) {
            View view4 = this.H[i12];
            if (this.r.c(view4) != i9) {
                fj5 fj5Var2 = (fj5) view4.getLayoutParams();
                Rect rect2 = fj5Var2.b;
                int i13 = rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) fj5Var2).topMargin + ((ViewGroup.MarginLayoutParams) fj5Var2).bottomMargin;
                int i14 = rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) fj5Var2).leftMargin + ((ViewGroup.MarginLayoutParams) fj5Var2).rightMargin;
                int iJ1 = j1(fj5Var2.e, fj5Var2.f);
                if (this.p == 1) {
                    iW2 = sn9.w(false, iJ1, 1073741824, i14, ((ViewGroup.MarginLayoutParams) fj5Var2).width);
                    iW = View.MeasureSpec.makeMeasureSpec(i9 - i13, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9 - i14, 1073741824);
                    iW = sn9.w(false, iJ1, 1073741824, i13, ((ViewGroup.MarginLayoutParams) fj5Var2).height);
                    iW2 = iMakeMeasureSpec;
                }
                if (z0(view4, iW2, iW, (tn9) view4.getLayoutParams())) {
                    view4.measure(iW2, iW);
                }
            }
        }
        int iG = 0;
        le0Var.d = i9;
        int i15 = this.p;
        int i16 = q47Var.f;
        int iD2 = q47Var.b;
        if (i15 != 1) {
            if (i16 == -1) {
                iE = iD2 - i9;
                iD = iD2;
            } else {
                iD = iD2 + i9;
                iE = iD2;
            }
            iD2 = iG;
        } else if (i16 == -1) {
            iG = iD2 - i9;
            iE = 0;
            iD = 0;
        } else {
            iD = 0;
            iG = iD2;
            iD2 += i9;
            iE = 0;
        }
        int i17 = 0;
        while (true) {
            View[] viewArr = this.H;
            if (i17 >= i6) {
                Arrays.fill(viewArr, (Object) null);
                return;
            }
            View view5 = viewArr[i17];
            fj5 fj5Var3 = (fj5) view5.getLayoutParams();
            if (this.p != 1) {
                iG = G() + this.G[fj5Var3.e];
                iD2 = this.r.d(view5) + iG;
            } else if (V0()) {
                int iE2 = E() + this.G[this.F - fj5Var3.e];
                iD = iE2;
                iE = iE2 - this.r.d(view5);
            } else {
                iE = E() + this.G[fj5Var3.e];
                iD = this.r.d(view5) + iE;
            }
            sn9.N(view5, iE, iG, iD, iD2);
            if (fj5Var3.a.h() || fj5Var3.a.k()) {
                le0Var.b = true;
            }
            le0Var.c = view5.hasFocusable() | le0Var.c;
            i17++;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void X0(zr3 zr3Var, bo9 bo9Var, hu4 hu4Var, int i) {
        p1();
        if (bo9Var.b() > 0 && !bo9Var.g) {
            boolean z = i == 1;
            int iL1 = l1(hu4Var.b, zr3Var, bo9Var);
            if (z) {
                while (iL1 > 0) {
                    int i2 = hu4Var.b;
                    if (i2 <= 0) {
                        break;
                    }
                    int i3 = i2 - 1;
                    hu4Var.b = i3;
                    iL1 = l1(i3, zr3Var, bo9Var);
                }
            } else {
                int iB = bo9Var.b() - 1;
                int i4 = hu4Var.b;
                while (i4 < iB) {
                    int i5 = i4 + 1;
                    int iL2 = l1(i5, zr3Var, bo9Var);
                    if (iL2 <= iL1) {
                        break;
                    }
                    i4 = i5;
                    iL1 = iL2;
                }
                hu4Var.b = i4;
            }
        }
        i1();
    }

    @Override // defpackage.sn9
    public final void Y(int i, int i2) {
        this.K.t();
        ((SparseIntArray) this.K.b).clear();
    }

    @Override // defpackage.sn9
    public final void Z() {
        this.K.t();
        ((SparseIntArray) this.K.b).clear();
    }

    @Override // defpackage.sn9
    public final void a0(int i, int i2) {
        this.K.t();
        ((SparseIntArray) this.K.b).clear();
    }

    @Override // defpackage.sn9
    public final void b0(int i, int i2) {
        this.K.t();
        ((SparseIntArray) this.K.b).clear();
    }

    @Override // defpackage.sn9
    public final void c0(int i, int i2) {
        this.K.t();
        ((SparseIntArray) this.K.b).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.sn9
    public final void d0(zr3 zr3Var, bo9 bo9Var) {
        boolean z = bo9Var.g;
        SparseIntArray sparseIntArray = this.J;
        SparseIntArray sparseIntArray2 = this.I;
        if (z) {
            int iV = v();
            for (int i = 0; i < iV; i++) {
                fj5 fj5Var = (fj5) u(i).getLayoutParams();
                int iB = fj5Var.a.b();
                sparseIntArray2.put(iB, fj5Var.f);
                sparseIntArray.put(iB, fj5Var.e);
            }
        }
        super.d0(zr3Var, bo9Var);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void d1(boolean z) {
        if (z) {
            g8a.r("GridLayoutManager does not support stack from end. Consider using reverse layout");
        } else {
            super.d1(false);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.sn9
    public final void e0(bo9 bo9Var) {
        super.e0(bo9Var);
        this.E = false;
    }

    @Override // defpackage.sn9
    public final boolean f(tn9 tn9Var) {
        return tn9Var instanceof fj5;
    }

    public final void h1(int i) {
        int i2;
        int[] iArr = this.G;
        int i3 = this.F;
        if (iArr == null || iArr.length != i3 + 1 || iArr[iArr.length - 1] != i) {
            iArr = new int[i3 + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i / i3;
        int i6 = i % i3;
        int i7 = 0;
        for (int i8 = 1; i8 <= i3; i8++) {
            i4 += i6;
            if (i4 <= 0 || i3 - i4 >= i6) {
                i2 = i5;
            } else {
                i2 = i5 + 1;
                i4 -= i3;
            }
            i7 += i2;
            iArr[i8] = i7;
        }
        this.G = iArr;
    }

    public final void i1() {
        View[] viewArr = this.H;
        if (viewArr == null || viewArr.length != this.F) {
            this.H = new View[this.F];
        }
    }

    public final int j1(int i, int i2) {
        if (this.p != 1 || !V0()) {
            int[] iArr = this.G;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.G;
        int i3 = this.F;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.sn9
    public final int k(bo9 bo9Var) {
        return G0(bo9Var);
    }

    public final int k1(int i, zr3 zr3Var, bo9 bo9Var) {
        if (!bo9Var.g) {
            return this.K.o(i, this.F);
        }
        int iB = zr3Var.b(i);
        if (iB != -1) {
            return this.K.o(iB, this.F);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.sn9
    public final int l(bo9 bo9Var) {
        return H0(bo9Var);
    }

    public final int l1(int i, zr3 zr3Var, bo9 bo9Var) {
        if (!bo9Var.g) {
            return this.K.q(i, this.F);
        }
        int i2 = this.J.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int iB = zr3Var.b(i);
        if (iB != -1) {
            return this.K.q(iB, this.F);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    public final int m1(int i, zr3 zr3Var, bo9 bo9Var) {
        if (!bo9Var.g) {
            return this.K.r(i);
        }
        int i2 = this.I.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int iB = zr3Var.b(i);
        if (iB != -1) {
            return this.K.r(iB);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.sn9
    public final int n(bo9 bo9Var) {
        return G0(bo9Var);
    }

    public final void n1(View view, int i, boolean z) {
        int iW;
        int iW2;
        fj5 fj5Var = (fj5) view.getLayoutParams();
        Rect rect = fj5Var.b;
        int i2 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) fj5Var).topMargin + ((ViewGroup.MarginLayoutParams) fj5Var).bottomMargin;
        int i3 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) fj5Var).leftMargin + ((ViewGroup.MarginLayoutParams) fj5Var).rightMargin;
        int iJ1 = j1(fj5Var.e, fj5Var.f);
        if (this.p == 1) {
            iW2 = sn9.w(false, iJ1, i, i3, ((ViewGroup.MarginLayoutParams) fj5Var).width);
            iW = sn9.w(true, this.r.l(), this.m, i2, ((ViewGroup.MarginLayoutParams) fj5Var).height);
        } else {
            int iW3 = sn9.w(false, iJ1, i, i2, ((ViewGroup.MarginLayoutParams) fj5Var).height);
            int iW4 = sn9.w(true, this.r.l(), this.l, i3, ((ViewGroup.MarginLayoutParams) fj5Var).width);
            iW = iW3;
            iW2 = iW4;
        }
        tn9 tn9Var = (tn9) view.getLayoutParams();
        if (z ? z0(view, iW2, iW, tn9Var) : x0(view, iW2, iW, tn9Var)) {
            view.measure(iW2, iW);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.sn9
    public final int o(bo9 bo9Var) {
        return H0(bo9Var);
    }

    public final void o1(int i) {
        if (i == this.F) {
            return;
        }
        this.E = true;
        if (i < 1) {
            oq3.n(oe9.j(i, "Span count should be at least 1. Provided "));
            return;
        }
        this.F = i;
        this.K.t();
        o0();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.sn9
    public final int p0(int i, zr3 zr3Var, bo9 bo9Var) {
        p1();
        i1();
        return super.p0(i, zr3Var, bo9Var);
    }

    public final void p1() {
        int iD;
        int iG;
        if (this.p == 1) {
            iD = this.n - F();
            iG = E();
        } else {
            iD = this.o - D();
            iG = G();
        }
        h1(iD - iG);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.sn9
    public final tn9 r() {
        return this.p == 0 ? new fj5(-2, -1) : new fj5(-1, -2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, defpackage.sn9
    public final int r0(int i, zr3 zr3Var, bo9 bo9Var) {
        p1();
        i1();
        return super.r0(i, zr3Var, bo9Var);
    }

    @Override // defpackage.sn9
    public final tn9 s(Context context, AttributeSet attributeSet) {
        fj5 fj5Var = new fj5(context, attributeSet);
        fj5Var.e = -1;
        fj5Var.f = 0;
        return fj5Var;
    }

    @Override // defpackage.sn9
    public final tn9 t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            fj5 fj5Var = new fj5((ViewGroup.MarginLayoutParams) layoutParams);
            fj5Var.e = -1;
            fj5Var.f = 0;
            return fj5Var;
        }
        fj5 fj5Var2 = new fj5(layoutParams);
        fj5Var2.e = -1;
        fj5Var2.f = 0;
        return fj5Var2;
    }

    @Override // defpackage.sn9
    public final void u0(Rect rect, int i, int i2) {
        int iG;
        int iG2;
        if (this.G == null) {
            super.u0(rect, i, i2);
        }
        int iF = F() + E();
        int iD = D() + G();
        if (this.p == 1) {
            int iHeight = rect.height() + iD;
            RecyclerView recyclerView = this.b;
            WeakHashMap weakHashMap = rsc.a;
            iG2 = sn9.g(i2, iHeight, recyclerView.getMinimumHeight());
            int[] iArr = this.G;
            iG = sn9.g(i, iArr[iArr.length - 1] + iF, this.b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + iF;
            RecyclerView recyclerView2 = this.b;
            WeakHashMap weakHashMap2 = rsc.a;
            iG = sn9.g(i, iWidth, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.G;
            iG2 = sn9.g(i2, iArr2[iArr2.length - 1] + iD, this.b.getMinimumHeight());
        }
        this.b.setMeasuredDimension(iG, iG2);
    }

    @Override // defpackage.sn9
    public final int x(zr3 zr3Var, bo9 bo9Var) {
        if (this.p == 1) {
            return this.F;
        }
        if (bo9Var.b() < 1) {
            return 0;
        }
        return k1(bo9Var.b() - 1, zr3Var, bo9Var) + 1;
    }

    public GridLayoutManager(int i) {
        super(1);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new ej5(7);
        this.L = new Rect();
        o1(i);
    }
}
