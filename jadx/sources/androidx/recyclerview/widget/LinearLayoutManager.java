package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import defpackage.ao9;
import defpackage.bl4;
import defpackage.bo9;
import defpackage.cs2;
import defpackage.fo9;
import defpackage.hu4;
import defpackage.le0;
import defpackage.oe9;
import defpackage.oq3;
import defpackage.q47;
import defpackage.r47;
import defpackage.rn9;
import defpackage.sn9;
import defpackage.tn9;
import defpackage.xud;
import defpackage.zr3;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends sn9 implements ao9 {
    public final hu4 A;
    public final le0 B;
    public final int C;
    public final int[] D;
    public int p;
    public q47 q;
    public bl4 r;
    public boolean s;
    public final boolean t;
    public boolean u;
    public boolean v;
    public final boolean w;
    public int x;
    public int y;
    public SavedState z;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int a;
        public int b;
        public boolean c;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.c ? 1 : 0);
        }
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.p = 1;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.z = null;
        this.A = new hu4();
        this.B = new le0();
        this.C = 2;
        this.D = new int[2];
        rn9 rn9VarI = sn9.I(context, attributeSet, i, i2);
        c1(rn9VarI.a);
        boolean z = rn9VarI.c;
        c(null);
        if (z != this.t) {
            this.t = z;
            o0();
        }
        d1(rn9VarI.d);
    }

    @Override // defpackage.sn9
    public final void A0(RecyclerView recyclerView, int i) {
        r47 r47Var = new r47(recyclerView.getContext());
        r47Var.a = i;
        B0(r47Var);
    }

    @Override // defpackage.sn9
    public boolean C0() {
        return this.z == null && this.s == this.v;
    }

    public void D0(bo9 bo9Var, int[] iArr) {
        int i;
        int iL = bo9Var.a != -1 ? this.r.l() : 0;
        if (this.q.f == -1) {
            i = 0;
        } else {
            i = iL;
            iL = 0;
        }
        iArr[0] = iL;
        iArr[1] = i;
    }

    public void E0(bo9 bo9Var, q47 q47Var, cs2 cs2Var) {
        int i = q47Var.d;
        if (i < 0 || i >= bo9Var.b()) {
            return;
        }
        cs2Var.b(i, Math.max(0, q47Var.g));
    }

    public final int F0(bo9 bo9Var) {
        if (v() == 0) {
            return 0;
        }
        J0();
        bl4 bl4Var = this.r;
        boolean z = !this.w;
        return xud.e(bo9Var, bl4Var, M0(z), L0(z), this, this.w);
    }

    public final int G0(bo9 bo9Var) {
        if (v() == 0) {
            return 0;
        }
        J0();
        bl4 bl4Var = this.r;
        boolean z = !this.w;
        return xud.f(bo9Var, bl4Var, M0(z), L0(z), this, this.w, this.u);
    }

    public final int H0(bo9 bo9Var) {
        if (v() == 0) {
            return 0;
        }
        J0();
        bl4 bl4Var = this.r;
        boolean z = !this.w;
        return xud.g(bo9Var, bl4Var, M0(z), L0(z), this, this.w);
    }

    public final int I0(int i) {
        if (i == 1) {
            return (this.p != 1 && V0()) ? 1 : -1;
        }
        if (i == 2) {
            return (this.p != 1 && V0()) ? -1 : 1;
        }
        if (i == 17) {
            return this.p == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 33) {
            return this.p == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i != 66) {
            return (i == 130 && this.p == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.p == 0 ? 1 : Integer.MIN_VALUE;
    }

    public final void J0() {
        if (this.q == null) {
            q47 q47Var = new q47();
            q47Var.a = true;
            q47Var.h = 0;
            q47Var.i = 0;
            q47Var.k = null;
            this.q = q47Var;
        }
    }

    public final int K0(zr3 zr3Var, q47 q47Var, bo9 bo9Var, boolean z) {
        int i;
        int i2 = q47Var.c;
        int i3 = q47Var.g;
        if (i3 != Integer.MIN_VALUE) {
            if (i2 < 0) {
                q47Var.g = i3 + i2;
            }
            Y0(zr3Var, q47Var);
        }
        int i4 = q47Var.c + q47Var.h;
        while (true) {
            if ((!q47Var.l && i4 <= 0) || (i = q47Var.d) < 0 || i >= bo9Var.b()) {
                break;
            }
            le0 le0Var = this.B;
            le0Var.d = 0;
            le0Var.a = false;
            le0Var.b = false;
            le0Var.c = false;
            W0(zr3Var, bo9Var, q47Var, le0Var);
            if (!le0Var.a) {
                int i5 = q47Var.b;
                int i6 = le0Var.d;
                q47Var.b = (q47Var.f * i6) + i5;
                if (!le0Var.b || q47Var.k != null || !bo9Var.g) {
                    q47Var.c -= i6;
                    i4 -= i6;
                }
                int i7 = q47Var.g;
                if (i7 != Integer.MIN_VALUE) {
                    int i8 = i7 + i6;
                    q47Var.g = i8;
                    int i9 = q47Var.c;
                    if (i9 < 0) {
                        q47Var.g = i8 + i9;
                    }
                    Y0(zr3Var, q47Var);
                }
                if (z && le0Var.c) {
                    break;
                }
            } else {
                break;
            }
        }
        return i2 - q47Var.c;
    }

    @Override // defpackage.sn9
    public final boolean L() {
        return true;
    }

    public final View L0(boolean z) {
        return this.u ? P0(0, v(), z, true) : P0(v() - 1, -1, z, true);
    }

    public final View M0(boolean z) {
        return this.u ? P0(v() - 1, -1, z, true) : P0(0, v(), z, true);
    }

    public final int N0() {
        View viewP0 = P0(0, v(), false, true);
        if (viewP0 == null) {
            return -1;
        }
        return sn9.H(viewP0);
    }

    public final View O0(int i, int i2) {
        int i3;
        int i4;
        J0();
        if (i2 <= i && i2 >= i) {
            return u(i);
        }
        if (this.r.e(u(i)) < this.r.k()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return this.p == 0 ? this.c.n(i, i2, i3, i4) : this.d.n(i, i2, i3, i4);
    }

    public final View P0(int i, int i2, boolean z, boolean z2) {
        J0();
        int i3 = z ? 24579 : 320;
        int i4 = z2 ? 320 : 0;
        return this.p == 0 ? this.c.n(i, i2, i3, i4) : this.d.n(i, i2, i3, i4);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:35:0x0079  */
    public View Q0(zr3 zr3Var, bo9 bo9Var, boolean z, boolean z2) {
        int i;
        int iV;
        int i2;
        J0();
        int iV2 = v();
        if (z2) {
            iV = v() - 1;
            i = -1;
            i2 = -1;
        } else {
            i = iV2;
            iV = 0;
            i2 = 1;
        }
        int iB = bo9Var.b();
        int iK = this.r.k();
        int iG = this.r.g();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iV != i) {
            View viewU = u(iV);
            int iH = sn9.H(viewU);
            int iE = this.r.e(viewU);
            int iB2 = this.r.b(viewU);
            if (iH >= 0 && iH < iB) {
                if (!((tn9) viewU.getLayoutParams()).a.h()) {
                    boolean z3 = iB2 <= iK && iE < iK;
                    boolean z4 = iE >= iG && iB2 > iG;
                    if (!z3 && !z4) {
                        return viewU;
                    }
                    if (z) {
                        if (z4) {
                            view2 = viewU;
                        } else if (view == null) {
                            view = viewU;
                        }
                    } else if (z3) {
                        view2 = viewU;
                    } else if (view == null) {
                        view = viewU;
                    }
                } else if (view3 == null) {
                    view3 = viewU;
                }
            }
            iV += i2;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    public final int R0(int i, zr3 zr3Var, bo9 bo9Var, boolean z) {
        int iG;
        int iG2 = this.r.g() - i;
        if (iG2 <= 0) {
            return 0;
        }
        int i2 = -b1(-iG2, zr3Var, bo9Var);
        int i3 = i + i2;
        if (!z || (iG = this.r.g() - i3) <= 0) {
            return i2;
        }
        this.r.o(iG);
        return iG + i2;
    }

    public final int S0(int i, zr3 zr3Var, bo9 bo9Var, boolean z) {
        int iK;
        int iK2 = i - this.r.k();
        if (iK2 <= 0) {
            return 0;
        }
        int i2 = -b1(iK2, zr3Var, bo9Var);
        int i3 = i + i2;
        if (!z || (iK = i3 - this.r.k()) <= 0) {
            return i2;
        }
        this.r.o(-iK);
        return i2 - iK;
    }

    @Override // defpackage.sn9
    public View T(View view, int i, zr3 zr3Var, bo9 bo9Var) {
        int iI0;
        View viewO0;
        a1();
        if (v() != 0 && (iI0 = I0(i)) != Integer.MIN_VALUE) {
            J0();
            e1(iI0, (int) (this.r.l() * 0.33333334f), false, bo9Var);
            q47 q47Var = this.q;
            q47Var.g = Integer.MIN_VALUE;
            q47Var.a = false;
            K0(zr3Var, q47Var, bo9Var, true);
            boolean z = this.u;
            if (iI0 == -1) {
                viewO0 = z ? O0(v() - 1, -1) : O0(0, v());
            } else {
                viewO0 = z ? O0(0, v()) : O0(v() - 1, -1);
            }
            View viewU0 = iI0 == -1 ? U0() : T0();
            if (!viewU0.hasFocusable()) {
                return viewO0;
            }
            if (viewO0 != null) {
                return viewU0;
            }
        }
        return null;
    }

    public final View T0() {
        return u(this.u ? 0 : v() - 1);
    }

    @Override // defpackage.sn9
    public final void U(AccessibilityEvent accessibilityEvent) {
        super.U(accessibilityEvent);
        if (v() > 0) {
            accessibilityEvent.setFromIndex(N0());
            View viewP0 = P0(v() - 1, -1, false, true);
            accessibilityEvent.setToIndex(viewP0 != null ? sn9.H(viewP0) : -1);
        }
    }

    public final View U0() {
        return u(this.u ? v() - 1 : 0);
    }

    public final boolean V0() {
        return C() == 1;
    }

    public void W0(zr3 zr3Var, bo9 bo9Var, q47 q47Var, le0 le0Var) {
        int i;
        int iD;
        int i2;
        int iD2;
        View viewB = q47Var.b(zr3Var);
        if (viewB == null) {
            le0Var.a = true;
            return;
        }
        tn9 tn9Var = (tn9) viewB.getLayoutParams();
        List list = q47Var.k;
        boolean z = this.u;
        int i3 = q47Var.f;
        if (list == null) {
            if (z == (i3 == -1)) {
                b(viewB, -1, false);
            } else {
                b(viewB, 0, false);
            }
        } else {
            if (z == (i3 == -1)) {
                b(viewB, -1, true);
            } else {
                b(viewB, 0, true);
            }
        }
        tn9 tn9Var2 = (tn9) viewB.getLayoutParams();
        Rect rectL = this.b.L(viewB);
        int i4 = rectL.left + rectL.right;
        int i5 = rectL.top + rectL.bottom;
        int iW = sn9.w(d(), this.n, this.l, F() + E() + ((ViewGroup.MarginLayoutParams) tn9Var2).leftMargin + ((ViewGroup.MarginLayoutParams) tn9Var2).rightMargin + i4, ((ViewGroup.MarginLayoutParams) tn9Var2).width);
        int iW2 = sn9.w(e(), this.o, this.m, D() + G() + ((ViewGroup.MarginLayoutParams) tn9Var2).topMargin + ((ViewGroup.MarginLayoutParams) tn9Var2).bottomMargin + i5, ((ViewGroup.MarginLayoutParams) tn9Var2).height);
        if (x0(viewB, iW, iW2, tn9Var2)) {
            viewB.measure(iW, iW2);
        }
        le0Var.d = this.r.c(viewB);
        if (this.p == 1) {
            if (V0()) {
                iD2 = this.n - F();
                iD = iD2 - this.r.d(viewB);
            } else {
                int iE = E();
                iD2 = this.r.d(viewB) + iE;
                iD = iE;
            }
            int i6 = q47Var.f;
            i2 = q47Var.b;
            int i7 = le0Var.d;
            if (i6 == -1) {
                int i8 = i2 - i7;
                i = i2;
                i2 = i8;
            } else {
                i = i7 + i2;
            }
        } else {
            int iG = G();
            int iD3 = this.r.d(viewB) + iG;
            int i9 = q47Var.f;
            int i10 = q47Var.b;
            int i11 = le0Var.d;
            if (i9 == -1) {
                int i12 = i10 - i11;
                iD2 = i10;
                i2 = iG;
                i = iD3;
                iD = i12;
            } else {
                int i13 = i10 + i11;
                i = iD3;
                iD = i10;
                i2 = iG;
                iD2 = i13;
            }
        }
        sn9.N(viewB, iD, i2, iD2, i);
        if (tn9Var.a.h() || tn9Var.a.k()) {
            le0Var.b = true;
        }
        le0Var.c = viewB.hasFocusable();
    }

    public final void Y0(zr3 zr3Var, q47 q47Var) {
        if (!q47Var.a || q47Var.l) {
            return;
        }
        int i = q47Var.g;
        int i2 = q47Var.i;
        if (q47Var.f == -1) {
            int iV = v();
            if (i < 0) {
                return;
            }
            int iF = (this.r.f() - i) + i2;
            if (this.u) {
                for (int i3 = 0; i3 < iV; i3++) {
                    View viewU = u(i3);
                    if (this.r.e(viewU) < iF || this.r.n(viewU) < iF) {
                        Z0(zr3Var, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = iV - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View viewU2 = u(i5);
                if (this.r.e(viewU2) < iF || this.r.n(viewU2) < iF) {
                    Z0(zr3Var, i4, i5);
                    return;
                }
            }
            return;
        }
        if (i < 0) {
            return;
        }
        int i6 = i - i2;
        int iV2 = v();
        if (!this.u) {
            for (int i7 = 0; i7 < iV2; i7++) {
                View viewU3 = u(i7);
                if (this.r.b(viewU3) > i6 || this.r.m(viewU3) > i6) {
                    Z0(zr3Var, 0, i7);
                    return;
                }
            }
            return;
        }
        int i8 = iV2 - 1;
        for (int i9 = i8; i9 >= 0; i9--) {
            View viewU4 = u(i9);
            if (this.r.b(viewU4) > i6 || this.r.m(viewU4) > i6) {
                Z0(zr3Var, i8, i9);
                return;
            }
        }
    }

    public final void Z0(zr3 zr3Var, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                View viewU = u(i);
                m0(i);
                zr3Var.j(viewU);
                i--;
            }
            return;
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            View viewU2 = u(i3);
            m0(i3);
            zr3Var.j(viewU2);
        }
    }

    @Override // defpackage.ao9
    public final PointF a(int i) {
        if (v() == 0) {
            return null;
        }
        int i2 = (i < sn9.H(u(0))) != this.u ? -1 : 1;
        return this.p == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    public final void a1() {
        if (this.p == 1 || !V0()) {
            this.u = this.t;
        } else {
            this.u = !this.t;
        }
    }

    public final int b1(int i, zr3 zr3Var, bo9 bo9Var) {
        if (v() != 0 && i != 0) {
            J0();
            this.q.a = true;
            int i2 = i > 0 ? 1 : -1;
            int iAbs = Math.abs(i);
            e1(i2, iAbs, true, bo9Var);
            q47 q47Var = this.q;
            int iK0 = K0(zr3Var, q47Var, bo9Var, false) + q47Var.g;
            if (iK0 >= 0) {
                if (iAbs > iK0) {
                    i = i2 * iK0;
                }
                this.r.o(-i);
                this.q.j = i;
                return i;
            }
        }
        return 0;
    }

    @Override // defpackage.sn9
    public final void c(String str) {
        if (this.z == null) {
            super.c(str);
        }
    }

    public final void c1(int i) {
        if (i != 0 && i != 1) {
            oq3.n(oe9.j(i, "invalid orientation:"));
            return;
        }
        c(null);
        if (i != this.p || this.r == null) {
            bl4 bl4VarA = bl4.a(this, i);
            this.r = bl4VarA;
            this.A.f = bl4VarA;
            this.p = i;
            o0();
        }
    }

    @Override // defpackage.sn9
    public final boolean d() {
        return this.p == 0;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:104:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:111:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:114:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:120:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:121:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:123:0x0206  */
    /* JADX WARN: Code duplicated, block: B:126:0x0212  */
    /* JADX WARN: Code duplicated, block: B:130:0x0232 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:132:0x0236  */
    /* JADX WARN: Code duplicated, block: B:134:0x0239 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:136:0x023d  */
    /* JADX WARN: Code duplicated, block: B:138:0x0240 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:139:0x0242  */
    /* JADX WARN: Code duplicated, block: B:141:0x0246  */
    /* JADX WARN: Code duplicated, block: B:143:0x024a  */
    /* JADX WARN: Code duplicated, block: B:145:0x0251  */
    /* JADX WARN: Code duplicated, block: B:146:0x0257  */
    /* JADX WARN: Code duplicated, block: B:95:0x018c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v14 */
    @Override // defpackage.sn9
    public void d0(zr3 zr3Var, bo9 bo9Var) {
        View focusedChild;
        int iB;
        RecyclerView recyclerView;
        View focusedChild2;
        boolean z;
        boolean z2;
        View viewQ0;
        boolean z3;
        bl4 bl4Var;
        int iE;
        int iB2;
        int iK;
        int iG;
        boolean z4;
        boolean z5;
        bl4 bl4Var2;
        int iL;
        tn9 tn9Var;
        int i;
        int iE2;
        int i2;
        int i3;
        ?? r4;
        List list;
        int i4;
        int i5;
        int iR0;
        int i6;
        View viewQ;
        int iE3;
        int iG2;
        int i7;
        int i8 = -1;
        if (!(this.z == null && this.x == -1) && bo9Var.b() == 0) {
            j0(zr3Var);
            return;
        }
        SavedState savedState = this.z;
        if (savedState != null && (i7 = savedState.a) >= 0) {
            this.x = i7;
        }
        J0();
        boolean z6 = false;
        this.q.a = false;
        a1();
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 == null || (focusedChild = recyclerView2.getFocusedChild()) == null || ((ArrayList) this.a.e).contains(focusedChild)) {
            focusedChild = null;
        }
        hu4 hu4Var = this.A;
        if (!hu4Var.e || this.x != -1 || this.z != null) {
            hu4Var.f();
            hu4Var.d = this.u ^ this.v;
            if (bo9Var.g || (i = this.x) == -1) {
                if (v() != 0) {
                    recyclerView = this.b;
                    if (recyclerView != null || (focusedChild2 = recyclerView.getFocusedChild()) == null || ((ArrayList) this.a.e).contains(focusedChild2)) {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        tn9Var = (tn9) focusedChild2.getLayoutParams();
                        if (!tn9Var.a.h() || tn9Var.a.b() < 0 || tn9Var.a.b() >= bo9Var.b()) {
                            z = this.s;
                            z2 = this.v;
                            if (z == z2 || (viewQ0 = Q0(zr3Var, bo9Var, hu4Var.d, z2)) == null) {
                                hu4Var.b();
                                if (this.v) {
                                    iB = bo9Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                hu4Var.b = iB;
                            } else {
                                int iH = sn9.H(viewQ0);
                                z3 = hu4Var.d;
                                bl4Var = (bl4) hu4Var.f;
                                if (z3) {
                                    int iB3 = bl4Var.b(viewQ0);
                                    bl4Var2 = (bl4) hu4Var.f;
                                    if (Integer.MIN_VALUE == bl4Var2.a) {
                                        iL = 0;
                                    } else {
                                        iL = bl4Var2.l() - bl4Var2.a;
                                    }
                                    hu4Var.c = iL + iB3;
                                } else {
                                    hu4Var.c = bl4Var.e(viewQ0);
                                }
                                hu4Var.b = iH;
                                if (!bo9Var.g && C0()) {
                                    iE = this.r.e(viewQ0);
                                    iB2 = this.r.b(viewQ0);
                                    iK = this.r.k();
                                    iG = this.r.g();
                                    if (iB2 <= iK || iE >= iK) {
                                        z4 = false;
                                    } else {
                                        z4 = true;
                                    }
                                    if (iE >= iG || iB2 <= iG) {
                                        z5 = false;
                                    } else {
                                        z5 = true;
                                    }
                                    if (z4 || z5) {
                                        if (hu4Var.d) {
                                            iK = iG;
                                        }
                                        hu4Var.c = iK;
                                    }
                                }
                            }
                        } else {
                            hu4Var.c(focusedChild2, sn9.H(focusedChild2));
                        }
                    } else {
                        z = this.s;
                        z2 = this.v;
                        if (z == z2) {
                            hu4Var.b();
                            if (this.v) {
                                iB = bo9Var.b() - 1;
                            } else {
                                iB = 0;
                            }
                            hu4Var.b = iB;
                        } else {
                            int iH2 = sn9.H(viewQ0);
                            z3 = hu4Var.d;
                            bl4Var = (bl4) hu4Var.f;
                            if (z3) {
                                int iB4 = bl4Var.b(viewQ0);
                                bl4Var2 = (bl4) hu4Var.f;
                                if (Integer.MIN_VALUE == bl4Var2.a) {
                                    iL = 0;
                                } else {
                                    iL = bl4Var2.l() - bl4Var2.a;
                                }
                                hu4Var.c = iL + iB4;
                            } else {
                                hu4Var.c = bl4Var.e(viewQ0);
                            }
                            hu4Var.b = iH2;
                            if (!bo9Var.g) {
                                iE = this.r.e(viewQ0);
                                iB2 = this.r.b(viewQ0);
                                iK = this.r.k();
                                iG = this.r.g();
                                if (iB2 <= iK) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                                if (iE >= iG) {
                                    z5 = false;
                                } else {
                                    z5 = false;
                                }
                                if (z4) {
                                    if (hu4Var.d) {
                                        iK = iG;
                                    }
                                    hu4Var.c = iK;
                                } else {
                                    if (hu4Var.d) {
                                        iK = iG;
                                    }
                                    hu4Var.c = iK;
                                }
                            }
                        }
                    }
                } else {
                    hu4Var.b();
                    if (this.v) {
                        iB = bo9Var.b() - 1;
                    } else {
                        iB = 0;
                    }
                    hu4Var.b = iB;
                }
            } else if (i < 0 || i >= bo9Var.b()) {
                this.x = -1;
                this.y = Integer.MIN_VALUE;
                if (v() != 0) {
                    recyclerView = this.b;
                    if (recyclerView != null) {
                        focusedChild2 = null;
                    } else {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        tn9Var = (tn9) focusedChild2.getLayoutParams();
                        if (tn9Var.a.h()) {
                            z = this.s;
                            z2 = this.v;
                            if (z == z2) {
                                hu4Var.b();
                                if (this.v) {
                                    iB = bo9Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                hu4Var.b = iB;
                            } else {
                                int iH3 = sn9.H(viewQ0);
                                z3 = hu4Var.d;
                                bl4Var = (bl4) hu4Var.f;
                                if (z3) {
                                    int iB5 = bl4Var.b(viewQ0);
                                    bl4Var2 = (bl4) hu4Var.f;
                                    if (Integer.MIN_VALUE == bl4Var2.a) {
                                        iL = 0;
                                    } else {
                                        iL = bl4Var2.l() - bl4Var2.a;
                                    }
                                    hu4Var.c = iL + iB5;
                                } else {
                                    hu4Var.c = bl4Var.e(viewQ0);
                                }
                                hu4Var.b = iH3;
                                if (!bo9Var.g) {
                                    iE = this.r.e(viewQ0);
                                    iB2 = this.r.b(viewQ0);
                                    iK = this.r.k();
                                    iG = this.r.g();
                                    if (iB2 <= iK) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                    if (iE >= iG) {
                                        z5 = false;
                                    } else {
                                        z5 = false;
                                    }
                                    if (z4) {
                                        if (hu4Var.d) {
                                            iK = iG;
                                        }
                                        hu4Var.c = iK;
                                    } else {
                                        if (hu4Var.d) {
                                            iK = iG;
                                        }
                                        hu4Var.c = iK;
                                    }
                                }
                            }
                        } else {
                            z = this.s;
                            z2 = this.v;
                            if (z == z2) {
                                hu4Var.b();
                                if (this.v) {
                                    iB = bo9Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                hu4Var.b = iB;
                            } else {
                                int iH4 = sn9.H(viewQ0);
                                z3 = hu4Var.d;
                                bl4Var = (bl4) hu4Var.f;
                                if (z3) {
                                    int iB6 = bl4Var.b(viewQ0);
                                    bl4Var2 = (bl4) hu4Var.f;
                                    if (Integer.MIN_VALUE == bl4Var2.a) {
                                        iL = 0;
                                    } else {
                                        iL = bl4Var2.l() - bl4Var2.a;
                                    }
                                    hu4Var.c = iL + iB6;
                                } else {
                                    hu4Var.c = bl4Var.e(viewQ0);
                                }
                                hu4Var.b = iH4;
                                if (!bo9Var.g) {
                                    iE = this.r.e(viewQ0);
                                    iB2 = this.r.b(viewQ0);
                                    iK = this.r.k();
                                    iG = this.r.g();
                                    if (iB2 <= iK) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                    if (iE >= iG) {
                                        z5 = false;
                                    } else {
                                        z5 = false;
                                    }
                                    if (z4) {
                                        if (hu4Var.d) {
                                            iK = iG;
                                        }
                                        hu4Var.c = iK;
                                    } else {
                                        if (hu4Var.d) {
                                            iK = iG;
                                        }
                                        hu4Var.c = iK;
                                    }
                                }
                            }
                        }
                    } else {
                        z = this.s;
                        z2 = this.v;
                        if (z == z2) {
                            hu4Var.b();
                            if (this.v) {
                                iB = bo9Var.b() - 1;
                            } else {
                                iB = 0;
                            }
                            hu4Var.b = iB;
                        } else {
                            int iH5 = sn9.H(viewQ0);
                            z3 = hu4Var.d;
                            bl4Var = (bl4) hu4Var.f;
                            if (z3) {
                                int iB7 = bl4Var.b(viewQ0);
                                bl4Var2 = (bl4) hu4Var.f;
                                if (Integer.MIN_VALUE == bl4Var2.a) {
                                    iL = 0;
                                } else {
                                    iL = bl4Var2.l() - bl4Var2.a;
                                }
                                hu4Var.c = iL + iB7;
                            } else {
                                hu4Var.c = bl4Var.e(viewQ0);
                            }
                            hu4Var.b = iH5;
                            if (!bo9Var.g) {
                                iE = this.r.e(viewQ0);
                                iB2 = this.r.b(viewQ0);
                                iK = this.r.k();
                                iG = this.r.g();
                                if (iB2 <= iK) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                                if (iE >= iG) {
                                    z5 = false;
                                } else {
                                    z5 = false;
                                }
                                if (z4) {
                                    if (hu4Var.d) {
                                        iK = iG;
                                    }
                                    hu4Var.c = iK;
                                } else {
                                    if (hu4Var.d) {
                                        iK = iG;
                                    }
                                    hu4Var.c = iK;
                                }
                            }
                        }
                    }
                } else {
                    hu4Var.b();
                    if (this.v) {
                        iB = bo9Var.b() - 1;
                    } else {
                        iB = 0;
                    }
                    hu4Var.b = iB;
                }
            } else {
                int i9 = this.x;
                hu4Var.b = i9;
                SavedState savedState2 = this.z;
                if (savedState2 != null && savedState2.a >= 0) {
                    boolean z7 = savedState2.c;
                    hu4Var.d = z7;
                    bl4 bl4Var3 = this.r;
                    if (z7) {
                        hu4Var.c = bl4Var3.g() - this.z.b;
                    } else {
                        hu4Var.c = bl4Var3.k() + this.z.b;
                    }
                } else if (this.y == Integer.MIN_VALUE) {
                    View viewQ2 = q(i9);
                    if (viewQ2 == null) {
                        if (v() > 0) {
                            hu4Var.d = (this.x < sn9.H(u(0))) == this.u;
                        }
                        hu4Var.b();
                    } else if (this.r.c(viewQ2) > this.r.l()) {
                        hu4Var.b();
                    } else {
                        int iE4 = this.r.e(viewQ2) - this.r.k();
                        bl4 bl4Var4 = this.r;
                        if (iE4 < 0) {
                            hu4Var.c = bl4Var4.k();
                            hu4Var.d = false;
                        } else if (bl4Var4.g() - this.r.b(viewQ2) < 0) {
                            hu4Var.c = this.r.g();
                            hu4Var.d = true;
                        } else {
                            boolean z8 = hu4Var.d;
                            bl4 bl4Var5 = this.r;
                            if (z8) {
                                int iB8 = bl4Var5.b(viewQ2);
                                bl4 bl4Var6 = this.r;
                                iE2 = (Integer.MIN_VALUE == bl4Var6.a ? 0 : bl4Var6.l() - bl4Var6.a) + iB8;
                            } else {
                                iE2 = bl4Var5.e(viewQ2);
                            }
                            hu4Var.c = iE2;
                        }
                    }
                } else {
                    boolean z9 = this.u;
                    hu4Var.d = z9;
                    bl4 bl4Var7 = this.r;
                    if (z9) {
                        hu4Var.c = bl4Var7.g() - this.y;
                    } else {
                        hu4Var.c = bl4Var7.k() + this.y;
                    }
                }
            }
            hu4Var.e = true;
        } else if (focusedChild != null && (this.r.e(focusedChild) >= this.r.g() || this.r.b(focusedChild) <= this.r.k())) {
            hu4Var.c(focusedChild, sn9.H(focusedChild));
        }
        q47 q47Var = this.q;
        q47Var.f = q47Var.j >= 0 ? 1 : -1;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        D0(bo9Var, iArr);
        int iK2 = this.r.k() + Math.max(0, iArr[0]);
        int iH6 = this.r.h() + Math.max(0, iArr[1]);
        if (bo9Var.g && (i6 = this.x) != -1 && this.y != Integer.MIN_VALUE && (viewQ = q(i6)) != null) {
            boolean z10 = this.u;
            bl4 bl4Var8 = this.r;
            if (z10) {
                iG2 = bl4Var8.g() - this.r.b(viewQ);
                iE3 = this.y;
            } else {
                iE3 = bl4Var8.e(viewQ) - this.r.k();
                iG2 = this.y;
            }
            int i10 = iG2 - iE3;
            if (i10 > 0) {
                iK2 += i10;
            } else {
                iH6 -= i10;
            }
        }
        boolean z11 = hu4Var.d;
        boolean z12 = this.u;
        if (!z11 ? !z12 : z12) {
            i8 = 1;
        }
        X0(zr3Var, bo9Var, hu4Var, i8);
        p(zr3Var);
        this.q.l = this.r.i() == 0 && this.r.f() == 0;
        this.q.getClass();
        this.q.i = 0;
        boolean z13 = hu4Var.d;
        int i11 = hu4Var.b;
        if (z13) {
            g1(i11, hu4Var.c);
            q47 q47Var2 = this.q;
            q47Var2.h = iK2;
            K0(zr3Var, q47Var2, bo9Var, false);
            q47 q47Var3 = this.q;
            i3 = q47Var3.b;
            int i12 = q47Var3.d;
            int i13 = q47Var3.c;
            if (i13 > 0) {
                iH6 += i13;
            }
            f1(hu4Var.b, hu4Var.c);
            q47 q47Var4 = this.q;
            q47Var4.h = iH6;
            q47Var4.d += q47Var4.e;
            K0(zr3Var, q47Var4, bo9Var, false);
            q47 q47Var5 = this.q;
            i2 = q47Var5.b;
            int i14 = q47Var5.c;
            if (i14 > 0) {
                g1(i12, i3);
                q47 q47Var6 = this.q;
                q47Var6.h = i14;
                K0(zr3Var, q47Var6, bo9Var, false);
                i3 = this.q.b;
            }
        } else {
            f1(i11, hu4Var.c);
            q47 q47Var7 = this.q;
            q47Var7.h = iH6;
            K0(zr3Var, q47Var7, bo9Var, false);
            q47 q47Var8 = this.q;
            i2 = q47Var8.b;
            int i15 = q47Var8.d;
            int i16 = q47Var8.c;
            if (i16 > 0) {
                iK2 += i16;
            }
            g1(hu4Var.b, hu4Var.c);
            q47 q47Var9 = this.q;
            q47Var9.h = iK2;
            q47Var9.d += q47Var9.e;
            K0(zr3Var, q47Var9, bo9Var, false);
            q47 q47Var10 = this.q;
            int i17 = q47Var10.b;
            int i18 = q47Var10.c;
            if (i18 > 0) {
                f1(i15, i2);
                q47 q47Var11 = this.q;
                q47Var11.h = i18;
                K0(zr3Var, q47Var11, bo9Var, false);
                i2 = this.q.b;
            }
            i3 = i17;
        }
        if (v() > 0) {
            if (this.u ^ this.v) {
                int iR1 = R0(i2, zr3Var, bo9Var, true);
                i4 = i3 + iR1;
                i5 = i2 + iR1;
                iR0 = S0(i4, zr3Var, bo9Var, false);
            } else {
                int iS0 = S0(i3, zr3Var, bo9Var, true);
                i4 = i3 + iS0;
                i5 = i2 + iS0;
                iR0 = R0(i5, zr3Var, bo9Var, false);
            }
            i3 = i4 + iR0;
            i2 = i5 + iR0;
        }
        if (bo9Var.k && v() != 0 && !bo9Var.g && C0()) {
            List list2 = (List) zr3Var.f;
            int size = list2.size();
            int iH7 = sn9.H(u(0));
            int i19 = 0;
            int iC = 0;
            int iC2 = 0;
            while (i19 < size) {
                fo9 fo9Var = (fo9) list2.get(i19);
                boolean zH = fo9Var.h();
                View view = fo9Var.a;
                if (!zH) {
                    boolean z14 = fo9Var.b() < iH7 ? true : z6;
                    boolean z15 = this.u;
                    bl4 bl4Var9 = this.r;
                    if (z14 != z15) {
                        iC += bl4Var9.c(view);
                    } else {
                        iC2 += bl4Var9.c(view);
                    }
                }
                i19++;
                z6 = false;
            }
            this.q.k = list2;
            if (iC > 0) {
                g1(sn9.H(U0()), i3);
                q47 q47Var12 = this.q;
                q47Var12.h = iC;
                r4 = 0;
                q47Var12.c = 0;
                q47Var12.a(null);
                K0(zr3Var, this.q, bo9Var, false);
            } else {
                r4 = 0;
            }
            if (iC2 > 0) {
                f1(sn9.H(T0()), i2);
                q47 q47Var13 = this.q;
                q47Var13.h = iC2;
                q47Var13.c = r4;
                list = null;
                q47Var13.a(null);
                K0(zr3Var, this.q, bo9Var, r4);
            } else {
                list = null;
            }
            this.q.k = list;
        }
        if (bo9Var.g) {
            hu4Var.f();
        } else {
            bl4 bl4Var10 = this.r;
            bl4Var10.a = bl4Var10.l();
        }
        this.s = this.v;
    }

    public void d1(boolean z) {
        c(null);
        if (this.v == z) {
            return;
        }
        this.v = z;
        o0();
    }

    @Override // defpackage.sn9
    public final boolean e() {
        return this.p == 1;
    }

    @Override // defpackage.sn9
    public void e0(bo9 bo9Var) {
        this.z = null;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.A.f();
    }

    public final void e1(int i, int i2, boolean z, bo9 bo9Var) {
        int iK;
        this.q.l = this.r.i() == 0 && this.r.f() == 0;
        this.q.f = i;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        D0(bo9Var, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        q47 q47Var = this.q;
        int i3 = z2 ? iMax2 : iMax;
        q47Var.h = i3;
        if (!z2) {
            iMax = iMax2;
        }
        q47Var.i = iMax;
        if (z2) {
            q47Var.h = this.r.h() + i3;
            View viewT0 = T0();
            q47 q47Var2 = this.q;
            q47Var2.e = this.u ? -1 : 1;
            int iH = sn9.H(viewT0);
            q47 q47Var3 = this.q;
            q47Var2.d = iH + q47Var3.e;
            q47Var3.b = this.r.b(viewT0);
            iK = this.r.b(viewT0) - this.r.g();
        } else {
            View viewU0 = U0();
            q47 q47Var4 = this.q;
            q47Var4.h = this.r.k() + q47Var4.h;
            q47 q47Var5 = this.q;
            q47Var5.e = this.u ? 1 : -1;
            int iH2 = sn9.H(viewU0);
            q47 q47Var6 = this.q;
            q47Var5.d = iH2 + q47Var6.e;
            q47Var6.b = this.r.e(viewU0);
            iK = (-this.r.e(viewU0)) + this.r.k();
        }
        q47 q47Var7 = this.q;
        q47Var7.c = i2;
        if (z) {
            q47Var7.c = i2 - iK;
        }
        q47Var7.g = iK;
    }

    @Override // defpackage.sn9
    public final void f0(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.z = savedState;
            if (this.x != -1) {
                savedState.a = -1;
            }
            o0();
        }
    }

    public final void f1(int i, int i2) {
        this.q.c = this.r.g() - i2;
        q47 q47Var = this.q;
        q47Var.e = this.u ? -1 : 1;
        q47Var.d = i;
        q47Var.f = 1;
        q47Var.b = i2;
        q47Var.g = Integer.MIN_VALUE;
    }

    @Override // defpackage.sn9
    public final Parcelable g0() {
        SavedState savedState = this.z;
        if (savedState != null) {
            SavedState savedState2 = new SavedState();
            savedState2.a = savedState.a;
            savedState2.b = savedState.b;
            savedState2.c = savedState.c;
            return savedState2;
        }
        SavedState savedState3 = new SavedState();
        if (v() <= 0) {
            savedState3.a = -1;
            return savedState3;
        }
        J0();
        boolean z = this.s ^ this.u;
        savedState3.c = z;
        if (z) {
            View viewT0 = T0();
            savedState3.b = this.r.g() - this.r.b(viewT0);
            savedState3.a = sn9.H(viewT0);
            return savedState3;
        }
        View viewU0 = U0();
        savedState3.a = sn9.H(viewU0);
        savedState3.b = this.r.e(viewU0) - this.r.k();
        return savedState3;
    }

    public final void g1(int i, int i2) {
        this.q.c = i2 - this.r.k();
        q47 q47Var = this.q;
        q47Var.d = i;
        q47Var.e = this.u ? 1 : -1;
        q47Var.f = -1;
        q47Var.b = i2;
        q47Var.g = Integer.MIN_VALUE;
    }

    @Override // defpackage.sn9
    public final void h(int i, int i2, bo9 bo9Var, cs2 cs2Var) {
        if (this.p != 0) {
            i = i2;
        }
        if (v() == 0 || i == 0) {
            return;
        }
        J0();
        e1(i > 0 ? 1 : -1, Math.abs(i), true, bo9Var);
        E0(bo9Var, this.q, cs2Var);
    }

    @Override // defpackage.sn9
    public final void i(int i, cs2 cs2Var) {
        boolean z;
        int i2;
        SavedState savedState = this.z;
        if (savedState == null || (i2 = savedState.a) < 0) {
            a1();
            z = this.u;
            i2 = this.x;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            z = savedState.c;
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.C && i2 >= 0 && i2 < i; i4++) {
            cs2Var.b(i2, 0);
            i2 += i3;
        }
    }

    @Override // defpackage.sn9
    public final int j(bo9 bo9Var) {
        return F0(bo9Var);
    }

    @Override // defpackage.sn9
    public int k(bo9 bo9Var) {
        return G0(bo9Var);
    }

    @Override // defpackage.sn9
    public int l(bo9 bo9Var) {
        return H0(bo9Var);
    }

    @Override // defpackage.sn9
    public final int m(bo9 bo9Var) {
        return F0(bo9Var);
    }

    @Override // defpackage.sn9
    public int n(bo9 bo9Var) {
        return G0(bo9Var);
    }

    @Override // defpackage.sn9
    public int o(bo9 bo9Var) {
        return H0(bo9Var);
    }

    @Override // defpackage.sn9
    public int p0(int i, zr3 zr3Var, bo9 bo9Var) {
        if (this.p == 1) {
            return 0;
        }
        return b1(i, zr3Var, bo9Var);
    }

    @Override // defpackage.sn9
    public final View q(int i) {
        int iV = v();
        if (iV == 0) {
            return null;
        }
        int iH = i - sn9.H(u(0));
        if (iH >= 0 && iH < iV) {
            View viewU = u(iH);
            if (sn9.H(viewU) == i) {
                return viewU;
            }
        }
        return super.q(i);
    }

    @Override // defpackage.sn9
    public final void q0(int i) {
        this.x = i;
        this.y = Integer.MIN_VALUE;
        SavedState savedState = this.z;
        if (savedState != null) {
            savedState.a = -1;
        }
        o0();
    }

    @Override // defpackage.sn9
    public tn9 r() {
        return new tn9(-2, -2);
    }

    @Override // defpackage.sn9
    public int r0(int i, zr3 zr3Var, bo9 bo9Var) {
        if (this.p == 0) {
            return 0;
        }
        return b1(i, zr3Var, bo9Var);
    }

    @Override // defpackage.sn9
    public final boolean y0() {
        if (this.m != 1073741824 && this.l != 1073741824) {
            int iV = v();
            for (int i = 0; i < iV; i++) {
                ViewGroup.LayoutParams layoutParams = u(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.sn9
    public final void S(RecyclerView recyclerView) {
    }

    public LinearLayoutManager(int i) {
        this.p = 1;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.x = -1;
        this.y = Integer.MIN_VALUE;
        this.z = null;
        this.A = new hu4();
        this.B = new le0();
        this.C = 2;
        this.D = new int[2];
        c1(i);
        c(null);
        if (this.t) {
            this.t = false;
            o0();
        }
    }

    public void X0(zr3 zr3Var, bo9 bo9Var, hu4 hu4Var, int i) {
    }
}
