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
import defpackage.ax6;
import defpackage.bkb;
import defpackage.bl4;
import defpackage.bo9;
import defpackage.ckb;
import defpackage.cs2;
import defpackage.i6;
import defpackage.ih1;
import defpackage.oq3;
import defpackage.r47;
import defpackage.rn9;
import defpackage.rsc;
import defpackage.s9b;
import defpackage.sn9;
import defpackage.tn9;
import defpackage.xud;
import defpackage.zr3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends sn9 implements ao9 {
    public final e B;
    public final int C;
    public boolean D;
    public boolean E;
    public SavedState F;
    public final Rect G;
    public final bkb H;
    public final boolean I;
    public int[] J;
    public final i6 K;
    public final int p;
    public final s9b[] q;
    public final bl4 r;
    public final bl4 s;
    public final int t;
    public int u;
    public final ax6 v;
    public boolean w;
    public final BitSet y;
    public boolean x = false;
    public int z = -1;
    public int A = Integer.MIN_VALUE;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new f();
        public boolean X;
        public boolean Y;
        public boolean Z;
        public int a;
        public int b;
        public int c;
        public int[] d;
        public int e;
        public int[] f;
        public ArrayList g;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.c);
            if (this.c > 0) {
                parcel.writeIntArray(this.d);
            }
            parcel.writeInt(this.e);
            if (this.e > 0) {
                parcel.writeIntArray(this.f);
            }
            parcel.writeInt(this.X ? 1 : 0);
            parcel.writeInt(this.Y ? 1 : 0);
            parcel.writeInt(this.Z ? 1 : 0);
            parcel.writeList(this.g);
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.p = -1;
        this.w = false;
        e eVar = new e();
        this.B = eVar;
        this.C = 2;
        this.G = new Rect();
        this.H = new bkb(this);
        this.I = true;
        this.K = new i6(this, 23);
        rn9 rn9VarI = sn9.I(context, attributeSet, i, i2);
        int i3 = rn9VarI.a;
        if (i3 != 0 && i3 != 1) {
            oq3.n("invalid orientation.");
            throw null;
        }
        c(null);
        if (i3 != this.t) {
            this.t = i3;
            bl4 bl4Var = this.r;
            this.r = this.s;
            this.s = bl4Var;
            o0();
        }
        int i4 = rn9VarI.b;
        c(null);
        if (i4 != this.p) {
            eVar.a();
            o0();
            this.p = i4;
            this.y = new BitSet(this.p);
            this.q = new s9b[this.p];
            for (int i5 = 0; i5 < this.p; i5++) {
                this.q[i5] = new s9b(this, i5);
            }
            o0();
        }
        boolean z = rn9VarI.c;
        c(null);
        SavedState savedState = this.F;
        if (savedState != null && savedState.X != z) {
            savedState.X = z;
        }
        this.w = z;
        o0();
        ax6 ax6Var = new ax6();
        ax6Var.a = true;
        ax6Var.f = 0;
        ax6Var.g = 0;
        this.v = ax6Var;
        this.r = bl4.a(this, this.t);
        this.s = bl4.a(this, 1 - this.t);
    }

    public static int d1(int i, int i2, int i3) {
        int mode;
        return (!(i2 == 0 && i3 == 0) && ((mode = View.MeasureSpec.getMode(i)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // defpackage.sn9
    public final void A0(RecyclerView recyclerView, int i) {
        r47 r47Var = new r47(recyclerView.getContext());
        r47Var.a = i;
        B0(r47Var);
    }

    @Override // defpackage.sn9
    public final boolean C0() {
        return this.F == null;
    }

    public final boolean D0() {
        int iK0;
        if (v() != 0 && this.C != 0 && this.g) {
            if (this.x) {
                iK0 = L0();
                K0();
            } else {
                iK0 = K0();
                L0();
            }
            if (iK0 == 0 && P0() != null) {
                this.B.a();
                this.f = true;
                o0();
                return true;
            }
        }
        return false;
    }

    public final int E0(bo9 bo9Var) {
        if (v() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return xud.f(bo9Var, this.r, H0(z), G0(z), this, this.I, this.x);
    }

    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [boolean, int] */
    public final int F0(zr3 zr3Var, ax6 ax6Var, bo9 bo9Var) {
        int i;
        int i2;
        s9b[] s9bVarArr;
        int iM0;
        BitSet bitSet;
        s9b[] s9bVarArr2;
        s9b s9bVar;
        ?? r5;
        int iK;
        int iC;
        int iC2;
        int iG;
        BitSet bitSet2;
        int i3;
        int i4;
        zr3 zr3Var2 = zr3Var;
        BitSet bitSet3 = this.y;
        int i5 = this.p;
        bitSet3.set(0, i5, true);
        ax6 ax6Var2 = this.v;
        if (ax6Var2.i) {
            i = ax6Var.e;
            i2 = i == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i = ax6Var.e;
            i2 = i == 1 ? ax6Var.g + ax6Var.b : ax6Var.f - ax6Var.b;
        }
        int i6 = 0;
        while (true) {
            s9bVarArr = this.q;
            if (i6 >= i5) {
                break;
            }
            if (!((ArrayList) s9bVarArr[i6].f).isEmpty()) {
                c1(s9bVarArr[i6], i, i2);
            }
            i6++;
        }
        boolean z = this.x;
        bl4 bl4Var = this.r;
        int iG2 = z ? bl4Var.g() : bl4Var.k();
        boolean z2 = false;
        while (true) {
            int i7 = ax6Var.c;
            if (i7 < 0 || i7 >= bo9Var.b() || (!ax6Var2.i && bitSet3.isEmpty())) {
                break;
            }
            View view = zr3Var2.m(ax6Var.c, Long.MAX_VALUE).a;
            ax6Var.c += ax6Var.d;
            ckb ckbVar = (ckb) view.getLayoutParams();
            int iB = ckbVar.a.b();
            e eVar = this.B;
            int[] iArr = eVar.a;
            int i8 = (iArr == null || iB >= iArr.length) ? -1 : iArr[iB];
            if (i8 == -1) {
                if (T0(ax6Var.e)) {
                    i4 = i5 - 1;
                    i5 = -1;
                    i3 = -1;
                } else {
                    i3 = 1;
                    i4 = 0;
                }
                s9b s9bVar2 = null;
                int i9 = i3;
                if (ax6Var.e == 1) {
                    int iK2 = bl4Var.k();
                    s9bVarArr2 = s9bVarArr;
                    int i10 = i4;
                    int i11 = Integer.MAX_VALUE;
                    while (i10 != i5) {
                        int i12 = i10;
                        s9b s9bVar3 = s9bVarArr2[i12];
                        BitSet bitSet4 = bitSet3;
                        int iH = s9bVar3.h(iK2);
                        if (iH < i11) {
                            i11 = iH;
                            s9bVar2 = s9bVar3;
                        }
                        i10 = i12 + i9;
                        bitSet3 = bitSet4;
                    }
                    bitSet = bitSet3;
                } else {
                    bitSet = bitSet3;
                    s9bVarArr2 = s9bVarArr;
                    int iG3 = bl4Var.g();
                    int i13 = i4;
                    int i14 = Integer.MIN_VALUE;
                    while (i13 != i5) {
                        s9b s9bVar4 = s9bVarArr2[i13];
                        int i15 = i5;
                        int iK3 = s9bVar4.k(iG3);
                        if (iK3 > i14) {
                            i14 = iK3;
                            s9bVar2 = s9bVar4;
                        }
                        i13 += i9;
                        i5 = i15;
                    }
                }
                s9bVar = s9bVar2;
                eVar.b(iB);
                eVar.a[iB] = s9bVar.e;
            } else {
                bitSet = bitSet3;
                i5 = i5;
                s9bVarArr2 = s9bVarArr;
                s9bVar = s9bVarArr2[i8];
            }
            ckbVar.e = s9bVar;
            if (ax6Var.e == 1) {
                r5 = 0;
                b(view, -1, false);
            } else {
                r5 = 0;
                b(view, 0, false);
            }
            int i16 = this.t;
            if (i16 == 1) {
                R0(view, sn9.w(r5, this.u, this.l, r5, ((ViewGroup.MarginLayoutParams) ckbVar).width), sn9.w(true, this.o, this.m, D() + G(), ((ViewGroup.MarginLayoutParams) ckbVar).height));
            } else {
                R0(view, sn9.w(true, this.n, this.l, F() + E(), ((ViewGroup.MarginLayoutParams) ckbVar).width), sn9.w(false, this.u, this.m, 0, ((ViewGroup.MarginLayoutParams) ckbVar).height));
            }
            if (ax6Var.e == 1) {
                iC = s9bVar.h(iG2);
                iK = bl4Var.c(view) + iC;
            } else {
                iK = s9bVar.k(iG2);
                iC = iK - bl4Var.c(view);
            }
            int i17 = ax6Var.e;
            s9b s9bVar5 = ckbVar.e;
            if (i17 == 1) {
                s9bVar5.getClass();
                ckb ckbVar2 = (ckb) view.getLayoutParams();
                ckbVar2.e = s9bVar5;
                ArrayList arrayList = (ArrayList) s9bVar5.f;
                arrayList.add(view);
                s9bVar5.c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    s9bVar5.b = Integer.MIN_VALUE;
                }
                if (ckbVar2.a.h() || ckbVar2.a.k()) {
                    s9bVar5.d = ((StaggeredGridLayoutManager) s9bVar5.g).r.c(view) + s9bVar5.d;
                }
            } else {
                s9bVar5.getClass();
                ckb ckbVar3 = (ckb) view.getLayoutParams();
                ckbVar3.e = s9bVar5;
                ArrayList arrayList2 = (ArrayList) s9bVar5.f;
                arrayList2.add(0, view);
                s9bVar5.b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    s9bVar5.c = Integer.MIN_VALUE;
                }
                if (ckbVar3.a.h() || ckbVar3.a.k()) {
                    s9bVar5.d = ((StaggeredGridLayoutManager) s9bVar5.g).r.c(view) + s9bVar5.d;
                }
            }
            boolean zQ0 = Q0();
            bl4 bl4Var2 = this.s;
            if (zQ0 && i16 == 1) {
                iG = bl4Var2.g() - (((i5 - 1) - s9bVar.e) * this.u);
                iC2 = iG - bl4Var2.c(view);
            } else {
                int iK4 = (s9bVar.e * this.u) + bl4Var2.k();
                int iC3 = bl4Var2.c(view) + iK4;
                iC2 = iK4;
                iG = iC3;
            }
            z2 = true;
            if (i16 == 1) {
                sn9.N(view, iC2, iC, iG, iK);
            } else {
                sn9.N(view, iC, iC2, iK, iG);
            }
            c1(s9bVar, ax6Var2.e, i2);
            zr3Var2 = zr3Var;
            V0(zr3Var2, ax6Var2);
            if (ax6Var2.h && view.hasFocusable()) {
                bitSet2 = bitSet;
                bitSet2.set(s9bVar.e, false);
            } else {
                bitSet2 = bitSet;
            }
            bitSet3 = bitSet2;
            i5 = i5;
            s9bVarArr = s9bVarArr2;
        }
        if (!z2) {
            V0(zr3Var2, ax6Var2);
        }
        if (ax6Var2.e == -1) {
            iM0 = bl4Var.k() - N0(bl4Var.k());
        } else {
            iM0 = M0(bl4Var.g()) - bl4Var.g();
        }
        if (iM0 > 0) {
            return Math.min(ax6Var.b, iM0);
        }
        return 0;
    }

    public final View G0(boolean z) {
        bl4 bl4Var = this.r;
        int iK = bl4Var.k();
        int iG = bl4Var.g();
        View view = null;
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            int iE = bl4Var.e(viewU);
            int iB = bl4Var.b(viewU);
            if (iB > iK && iE < iG) {
                if (iB <= iG || !z) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    public final View H0(boolean z) {
        bl4 bl4Var = this.r;
        int iK = bl4Var.k();
        int iG = bl4Var.g();
        int iV = v();
        View view = null;
        for (int i = 0; i < iV; i++) {
            View viewU = u(i);
            int iE = bl4Var.e(viewU);
            if (bl4Var.b(viewU) > iK && iE < iG) {
                if (iE >= iK || !z) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    public final void I0(zr3 zr3Var, bo9 bo9Var, boolean z) {
        int iG;
        int iM0 = M0(Integer.MIN_VALUE);
        if (iM0 != Integer.MIN_VALUE && (iG = this.r.g() - iM0) > 0) {
            int i = iG - (-Z0(-iG, zr3Var, bo9Var));
            if (!z || i <= 0) {
                return;
            }
            this.r.o(i);
        }
    }

    public final void J0(zr3 zr3Var, bo9 bo9Var, boolean z) {
        int iK;
        int iN0 = N0(Integer.MAX_VALUE);
        if (iN0 != Integer.MAX_VALUE && (iK = iN0 - this.r.k()) > 0) {
            int iZ0 = iK - Z0(iK, zr3Var, bo9Var);
            if (!z || iZ0 <= 0) {
                return;
            }
            this.r.o(-iZ0);
        }
    }

    public final int K0() {
        if (v() == 0) {
            return 0;
        }
        return sn9.H(u(0));
    }

    @Override // defpackage.sn9
    public final boolean L() {
        return this.C != 0;
    }

    public final int L0() {
        int iV = v();
        if (iV == 0) {
            return 0;
        }
        return sn9.H(u(iV - 1));
    }

    public final int M0(int i) {
        int iH = this.q[0].h(i);
        for (int i2 = 1; i2 < this.p; i2++) {
            int iH2 = this.q[i2].h(i);
            if (iH2 > iH) {
                iH = iH2;
            }
        }
        return iH;
    }

    public final int N0(int i) {
        int iK = this.q[0].k(i);
        for (int i2 = 1; i2 < this.p; i2++) {
            int iK2 = this.q[i2].k(i);
            if (iK2 < iK) {
                iK = iK2;
            }
        }
        return iK;
    }

    @Override // defpackage.sn9
    public final void O(int i) {
        super.O(i);
        for (int i2 = 0; i2 < this.p; i2++) {
            s9b s9bVar = this.q[i2];
            int i3 = s9bVar.b;
            if (i3 != Integer.MIN_VALUE) {
                s9bVar.b = i3 + i;
            }
            int i4 = s9bVar.c;
            if (i4 != Integer.MIN_VALUE) {
                s9bVar.c = i4 + i;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0031  */
    /* JADX WARN: Code duplicated, block: B:22:0x0033  */
    /* JADX WARN: Code duplicated, block: B:24:0x003a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0047 A[LOOP:0: B:23:0x0038->B:27:0x0047, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0068 A[LOOP:1: B:32:0x0059->B:36:0x0068, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0081  */
    /* JADX WARN: Code duplicated, block: B:43:0x0089  */
    /* JADX WARN: Code duplicated, block: B:45:0x0096  */
    /* JADX WARN: Code duplicated, block: B:47:0x0099 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x009c  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:61:0x004a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x004b A[EDGE_INSN: B:62:0x004b->B:29:0x004b BREAK  A[LOOP:0: B:23:0x0038->B:27:0x0047], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x006b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x006c A[EDGE_INSN: B:64:0x006c->B:38:0x006c BREAK  A[LOOP:1: B:32:0x0059->B:36:0x0068], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    public final void O0(int i, int i2, int i3) {
        int i4;
        int i5;
        e eVar;
        int[] iArr;
        int iL0;
        ArrayList arrayList;
        int size;
        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem;
        int size2;
        int i6;
        int i7;
        int[] iArr2;
        int iL1 = this.x ? L0() : K0();
        if (i3 == 8) {
            if (i < i2) {
                i4 = i2 + 1;
            } else {
                i4 = i + 1;
                i5 = i2;
            }
            eVar = this.B;
            iArr = eVar.a;
            if (iArr != null && i5 < iArr.length) {
                arrayList = eVar.b;
                if (arrayList == null) {
                    i7 = -1;
                } else {
                    size = arrayList.size() - 1;
                    while (true) {
                        if (size >= 0) {
                            staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = null;
                            break;
                        }
                        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) eVar.b.get(size);
                        if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.a == i5) {
                            break;
                        } else {
                            size--;
                        }
                    }
                    if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem != null) {
                        eVar.b.remove(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem);
                    }
                    size2 = eVar.b.size();
                    i6 = 0;
                    while (true) {
                        if (i6 < size2) {
                            i6 = -1;
                            break;
                        } else if (((StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) eVar.b.get(i6)).a >= i5) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                    if (i6 != -1) {
                        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2 = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) eVar.b.get(i6);
                        eVar.b.remove(i6);
                        i7 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2.a;
                    } else {
                        i7 = -1;
                    }
                }
                iArr2 = eVar.a;
                if (i7 == -1) {
                    Arrays.fill(iArr2, i5, iArr2.length, -1);
                    int length = eVar.a.length;
                } else {
                    Arrays.fill(eVar.a, i5, Math.min(i7 + 1, iArr2.length), -1);
                }
            }
            if (i3 != 1) {
                eVar.c(i, i2);
            } else if (i3 != 2) {
                eVar.d(i, i2);
            } else if (i3 == 8) {
                eVar.d(i, 1);
                eVar.c(i2, 1);
            }
            if (i4 <= iL1) {
                return;
            }
            if (this.x) {
                iL0 = K0();
            } else {
                iL0 = L0();
            }
            if (i5 <= iL0) {
                o0();
            }
        }
        i4 = i + i2;
        i5 = i;
        eVar = this.B;
        iArr = eVar.a;
        if (iArr != null) {
            arrayList = eVar.b;
            if (arrayList == null) {
                i7 = -1;
            } else {
                size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = null;
                        break;
                    }
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) eVar.b.get(size);
                    if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.a == i5) {
                        break;
                        break;
                    }
                    size--;
                }
                if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem != null) {
                    eVar.b.remove(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem);
                }
                size2 = eVar.b.size();
                i6 = 0;
                while (true) {
                    if (i6 < size2) {
                        i6 = -1;
                        break;
                    } else {
                        if (((StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) eVar.b.get(i6)).a >= i5) {
                            break;
                            break;
                        }
                        i6++;
                    }
                }
                if (i6 != -1) {
                    StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem3 = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) eVar.b.get(i6);
                    eVar.b.remove(i6);
                    i7 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem3.a;
                } else {
                    i7 = -1;
                }
            }
            iArr2 = eVar.a;
            if (i7 == -1) {
                Arrays.fill(iArr2, i5, iArr2.length, -1);
                int length2 = eVar.a.length;
            } else {
                Arrays.fill(eVar.a, i5, Math.min(i7 + 1, iArr2.length), -1);
            }
        }
        if (i3 != 1) {
            eVar.c(i, i2);
        } else if (i3 != 2) {
            eVar.d(i, i2);
        } else if (i3 == 8) {
            eVar.d(i, 1);
            eVar.c(i2, 1);
        }
        if (i4 <= iL1) {
            return;
        }
        if (this.x) {
            iL0 = K0();
        } else {
            iL0 = L0();
        }
        if (i5 <= iL0) {
            o0();
        }
    }

    @Override // defpackage.sn9
    public final void P(int i) {
        super.P(i);
        for (int i2 = 0; i2 < this.p; i2++) {
            s9b s9bVar = this.q[i2];
            int i3 = s9bVar.b;
            if (i3 != Integer.MIN_VALUE) {
                s9bVar.b = i3 + i;
            }
            int i4 = s9bVar.c;
            if (i4 != Integer.MIN_VALUE) {
                s9bVar.c = i4 + i;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x002a A[SYNTHETIC] */
    public final View P0() {
        boolean z;
        boolean z2;
        int iV = v();
        int i = iV - 1;
        int i2 = this.p;
        BitSet bitSet = new BitSet(i2);
        bitSet.set(0, i2, true);
        byte b = (this.t == 1 && Q0()) ? (byte) 1 : (byte) -1;
        if (this.x) {
            iV = -1;
        } else {
            i = 0;
        }
        int i3 = i < iV ? 1 : -1;
        while (i != iV) {
            View viewU = u(i);
            ckb ckbVar = (ckb) viewU.getLayoutParams();
            boolean z3 = bitSet.get(ckbVar.e.e);
            bl4 bl4Var = this.r;
            if (z3) {
                s9b s9bVar = ckbVar.e;
                if (this.x) {
                    int i4 = s9bVar.c;
                    if (i4 == Integer.MIN_VALUE) {
                        s9bVar.b();
                        i4 = s9bVar.c;
                    }
                    if (i4 < bl4Var.g()) {
                        ((ckb) ((View) ih1.f(1, (ArrayList) s9bVar.f)).getLayoutParams()).getClass();
                        return viewU;
                    }
                } else {
                    int i5 = s9bVar.b;
                    ArrayList arrayList = (ArrayList) s9bVar.f;
                    if (i5 == Integer.MIN_VALUE) {
                        View view = (View) arrayList.get(0);
                        ckb ckbVar2 = (ckb) view.getLayoutParams();
                        s9bVar.b = ((StaggeredGridLayoutManager) s9bVar.g).r.e(view);
                        ckbVar2.getClass();
                        i5 = s9bVar.b;
                    }
                    if (i5 > bl4Var.k()) {
                        ((ckb) ((View) arrayList.get(0)).getLayoutParams()).getClass();
                        return viewU;
                    }
                }
                bitSet.clear(ckbVar.e.e);
            }
            i += i3;
            if (i != iV) {
                View viewU2 = u(i);
                if (this.x) {
                    int iB = bl4Var.b(viewU);
                    int iB2 = bl4Var.b(viewU2);
                    if (iB >= iB2) {
                        if (iB == iB2) {
                            if (ckbVar.e.e - ((ckb) viewU2.getLayoutParams()).e.e < 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (b < 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z != z2) {
                            }
                        } else {
                            continue;
                        }
                    }
                    return viewU;
                }
                int iE = bl4Var.e(viewU);
                int iE2 = bl4Var.e(viewU2);
                if (iE <= iE2) {
                    if (iE == iE2) {
                        if (ckbVar.e.e - ((ckb) viewU2.getLayoutParams()).e.e < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (b < 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z != z2) {
                        }
                    } else {
                        continue;
                    }
                }
                return viewU;
            }
        }
        return null;
    }

    @Override // defpackage.sn9
    public final void Q() {
        this.B.a();
        for (int i = 0; i < this.p; i++) {
            this.q[i].c();
        }
    }

    public final boolean Q0() {
        return C() == 1;
    }

    public final void R0(View view, int i, int i2) {
        RecyclerView recyclerView = this.b;
        Rect rect = this.G;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.L(view));
        }
        ckb ckbVar = (ckb) view.getLayoutParams();
        int iD1 = d1(i, ((ViewGroup.MarginLayoutParams) ckbVar).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) ckbVar).rightMargin + rect.right);
        int iD2 = d1(i2, ((ViewGroup.MarginLayoutParams) ckbVar).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) ckbVar).bottomMargin + rect.bottom);
        if (x0(view, iD1, iD2, ckbVar)) {
            view.measure(iD1, iD2);
        }
    }

    @Override // defpackage.sn9
    public final void S(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.K);
        }
        for (int i = 0; i < this.p; i++) {
            this.q[i].c();
        }
        recyclerView.requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0189  */
    /* JADX WARN: Code duplicated, block: B:108:0x018b  */
    /* JADX WARN: Code duplicated, block: B:123:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:131:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:133:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:254:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:265:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x01de A[SYNTHETIC] */
    public final void S0(zr3 zr3Var, bo9 bo9Var, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        SavedState savedState;
        int iV;
        int i2;
        int iH;
        int iH2;
        int iV2;
        boolean z4;
        int i3;
        boolean z5;
        SavedState savedState2 = this.F;
        bkb bkbVar = this.H;
        if (!(savedState2 == null && this.z == -1) && bo9Var.b() == 0) {
            j0(zr3Var);
            bkbVar.a();
            return;
        }
        boolean z6 = bkbVar.e;
        StaggeredGridLayoutManager staggeredGridLayoutManager = bkbVar.g;
        boolean z7 = (z6 && this.z == -1 && this.F == null) ? false : true;
        s9b[] s9bVarArr = this.q;
        int i4 = this.p;
        e eVar = this.B;
        if (z7) {
            bkbVar.a();
            SavedState savedState3 = this.F;
            bl4 bl4Var = this.r;
            if (savedState3 != null) {
                int i5 = savedState3.c;
                if (i5 > 0) {
                    if (i5 == i4) {
                        for (int i6 = 0; i6 < i4; i6++) {
                            s9bVarArr[i6].c();
                            SavedState savedState4 = this.F;
                            int iG = savedState4.d[i6];
                            if (iG != Integer.MIN_VALUE) {
                                iG += savedState4.Y ? bl4Var.g() : bl4Var.k();
                            }
                            s9b s9bVar = s9bVarArr[i6];
                            s9bVar.b = iG;
                            s9bVar.c = iG;
                        }
                    } else {
                        savedState3.d = null;
                        savedState3.c = 0;
                        savedState3.e = 0;
                        savedState3.f = null;
                        savedState3.g = null;
                        savedState3.a = savedState3.b;
                    }
                }
                SavedState savedState5 = this.F;
                this.E = savedState5.Z;
                boolean z8 = savedState5.X;
                c(null);
                SavedState savedState6 = this.F;
                if (savedState6 != null && savedState6.X != z8) {
                    savedState6.X = z8;
                }
                this.w = z8;
                o0();
                Y0();
                SavedState savedState7 = this.F;
                int i7 = savedState7.a;
                if (i7 != -1) {
                    this.z = i7;
                    bkbVar.c = savedState7.Y;
                } else {
                    bkbVar.c = this.x;
                }
                if (savedState7.e > 1) {
                    eVar.a = savedState7.f;
                    eVar.b = savedState7.g;
                }
            } else {
                Y0();
                bkbVar.c = this.x;
            }
            if (bo9Var.g || (i3 = this.z) == -1) {
                if (this.D) {
                    int iB = bo9Var.b();
                    iV2 = v() - 1;
                    while (true) {
                        if (iV2 < 0) {
                            iH2 = 0;
                            break;
                        }
                        iH2 = sn9.H(u(iV2));
                        if (iH2 < 0 && iH2 < iB) {
                            break;
                        } else {
                            iV2--;
                        }
                    }
                } else {
                    int iB2 = bo9Var.b();
                    iV = v();
                    i2 = 0;
                    while (true) {
                        if (i2 >= iV) {
                            iH2 = 0;
                            break;
                        }
                        iH = sn9.H(u(i2));
                        if (iH < 0 && iH < iB2) {
                            iH2 = iH;
                            break;
                        }
                        i2++;
                    }
                }
                bkbVar.a = iH2;
                bkbVar.b = Integer.MIN_VALUE;
                z4 = true;
            } else if (i3 < 0 || i3 >= bo9Var.b()) {
                this.z = -1;
                this.A = Integer.MIN_VALUE;
                if (this.D) {
                    int iB3 = bo9Var.b();
                    iV2 = v() - 1;
                    while (true) {
                        if (iV2 < 0) {
                            iH2 = 0;
                            break;
                        } else {
                            iH2 = sn9.H(u(iV2));
                            if (iH2 < 0) {
                            }
                            iV2--;
                        }
                    }
                } else {
                    int iB4 = bo9Var.b();
                    iV = v();
                    i2 = 0;
                    while (true) {
                        if (i2 >= iV) {
                            iH2 = 0;
                            break;
                        } else {
                            iH = sn9.H(u(i2));
                            if (iH < 0) {
                            }
                            i2++;
                        }
                    }
                }
                bkbVar.a = iH2;
                bkbVar.b = Integer.MIN_VALUE;
                z4 = true;
            } else {
                SavedState savedState8 = this.F;
                if (savedState8 == null || savedState8.a == -1 || savedState8.c < 1) {
                    View viewQ = q(this.z);
                    if (viewQ != null) {
                        bkbVar.a = this.x ? L0() : K0();
                        if (this.A != Integer.MIN_VALUE) {
                            if (bkbVar.c) {
                                bkbVar.b = (bl4Var.g() - this.A) - bl4Var.b(viewQ);
                            } else {
                                bkbVar.b = (bl4Var.k() + this.A) - bl4Var.e(viewQ);
                            }
                        } else if (bl4Var.c(viewQ) > bl4Var.l()) {
                            bkbVar.b = bkbVar.c ? bl4Var.g() : bl4Var.k();
                        } else {
                            int iE = bl4Var.e(viewQ) - bl4Var.k();
                            if (iE < 0) {
                                bkbVar.b = -iE;
                            } else {
                                int iG2 = bl4Var.g() - bl4Var.b(viewQ);
                                if (iG2 < 0) {
                                    bkbVar.b = iG2;
                                } else {
                                    bkbVar.b = Integer.MIN_VALUE;
                                }
                            }
                        }
                    } else {
                        int i8 = this.z;
                        bkbVar.a = i8;
                        int i9 = this.A;
                        if (i9 == Integer.MIN_VALUE) {
                            if (v() != 0) {
                                if ((i8 < K0()) != this.x) {
                                    z5 = false;
                                } else {
                                    z5 = true;
                                }
                            } else if (this.x) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            bkbVar.c = z5;
                            bl4 bl4Var2 = staggeredGridLayoutManager.r;
                            bkbVar.b = z5 ? bl4Var2.g() : bl4Var2.k();
                        } else {
                            boolean z9 = bkbVar.c;
                            bl4 bl4Var3 = staggeredGridLayoutManager.r;
                            if (z9) {
                                bkbVar.b = bl4Var3.g() - i9;
                            } else {
                                bkbVar.b = bl4Var3.k() + i9;
                            }
                        }
                        z4 = true;
                        bkbVar.d = true;
                    }
                } else {
                    bkbVar.b = Integer.MIN_VALUE;
                    bkbVar.a = this.z;
                }
                z4 = true;
            }
            bkbVar.e = z4;
        }
        if (this.F == null && this.z == -1 && !(bkbVar.c == this.D && Q0() == this.E)) {
            eVar.a();
            i = 1;
            bkbVar.d = true;
        } else {
            i = 1;
        }
        if (v() > 0 && ((savedState = this.F) == null || savedState.c < i)) {
            if (bkbVar.d) {
                for (int i10 = 0; i10 < i4; i10++) {
                    s9bVarArr[i10].c();
                    int i11 = bkbVar.b;
                    if (i11 != Integer.MIN_VALUE) {
                        s9b s9bVar2 = s9bVarArr[i10];
                        s9bVar2.b = i11;
                        s9bVar2.c = i11;
                    }
                }
            } else if (z7 || bkbVar.f == null) {
                for (int i12 = 0; i12 < i4; i12++) {
                    s9b s9bVar3 = s9bVarArr[i12];
                    boolean z10 = this.x;
                    int i13 = bkbVar.b;
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = (StaggeredGridLayoutManager) s9bVar3.g;
                    int iH3 = z10 ? s9bVar3.h(Integer.MIN_VALUE) : s9bVar3.k(Integer.MIN_VALUE);
                    s9bVar3.c();
                    if (iH3 != Integer.MIN_VALUE && ((!z10 || iH3 >= staggeredGridLayoutManager2.r.g()) && (z10 || iH3 <= staggeredGridLayoutManager2.r.k()))) {
                        if (i13 != Integer.MIN_VALUE) {
                            iH3 += i13;
                        }
                        s9bVar3.c = iH3;
                        s9bVar3.b = iH3;
                    }
                }
                int length = s9bVarArr.length;
                int[] iArr = bkbVar.f;
                if (iArr == null || iArr.length < length) {
                    bkbVar.f = new int[staggeredGridLayoutManager.q.length];
                }
                for (int i14 = 0; i14 < length; i14++) {
                    bkbVar.f[i14] = s9bVarArr[i14].k(Integer.MIN_VALUE);
                }
            } else {
                for (int i15 = 0; i15 < i4; i15++) {
                    s9b s9bVar4 = s9bVarArr[i15];
                    s9bVar4.c();
                    int i16 = bkbVar.f[i15];
                    s9bVar4.b = i16;
                    s9bVar4.c = i16;
                }
            }
        }
        p(zr3Var);
        ax6 ax6Var = this.v;
        ax6Var.a = false;
        bl4 bl4Var4 = this.s;
        int iL = bl4Var4.l();
        this.u = iL / i4;
        View.MeasureSpec.makeMeasureSpec(iL, bl4Var4.i());
        b1(bkbVar.a, bo9Var);
        if (bkbVar.c) {
            a1(-1);
            F0(zr3Var, ax6Var, bo9Var);
            a1(1);
            ax6Var.c = bkbVar.a + ax6Var.d;
            F0(zr3Var, ax6Var, bo9Var);
        } else {
            a1(1);
            F0(zr3Var, ax6Var, bo9Var);
            a1(-1);
            ax6Var.c = bkbVar.a + ax6Var.d;
            F0(zr3Var, ax6Var, bo9Var);
        }
        if (bl4Var4.i() != 1073741824) {
            int iV3 = v();
            float fMax = 0.0f;
            for (int i17 = 0; i17 < iV3; i17++) {
                View viewU = u(i17);
                float fC = bl4Var4.c(viewU);
                if (fC >= fMax) {
                    ((ckb) viewU.getLayoutParams()).getClass();
                    fMax = Math.max(fMax, fC);
                }
            }
            int i18 = this.u;
            int iRound = Math.round(fMax * i4);
            if (bl4Var4.i() == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, bl4Var4.l());
            }
            this.u = iRound / i4;
            View.MeasureSpec.makeMeasureSpec(iRound, bl4Var4.i());
            if (this.u != i18) {
                for (int i19 = 0; i19 < iV3; i19++) {
                    View viewU2 = u(i19);
                    ckb ckbVar = (ckb) viewU2.getLayoutParams();
                    ckbVar.getClass();
                    boolean zQ0 = Q0();
                    int i20 = this.t;
                    if (zQ0 && i20 == 1) {
                        int i21 = -((i4 - 1) - ckbVar.e.e);
                        viewU2.offsetLeftAndRight((this.u * i21) - (i21 * i18));
                    } else {
                        int i22 = ckbVar.e.e;
                        int i23 = this.u * i22;
                        int i24 = i22 * i18;
                        if (i20 == 1) {
                            viewU2.offsetLeftAndRight(i23 - i24);
                        } else {
                            viewU2.offsetTopAndBottom(i23 - i24);
                        }
                    }
                }
            }
        }
        if (v() <= 0) {
            z2 = true;
        } else if (this.x) {
            z2 = true;
            I0(zr3Var, bo9Var, true);
            J0(zr3Var, bo9Var, false);
        } else {
            z2 = true;
            J0(zr3Var, bo9Var, true);
            I0(zr3Var, bo9Var, false);
        }
        if (!z || bo9Var.g || this.C == 0 || v() <= 0 || P0() == null) {
            z3 = false;
        } else {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.K);
            }
            if (D0()) {
                z3 = z2;
            } else {
                z3 = false;
            }
        }
        if (bo9Var.g) {
            bkbVar.a();
        }
        this.D = bkbVar.c;
        this.E = Q0();
        if (z3) {
            bkbVar.a();
            S0(zr3Var, bo9Var, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0048  */
    /* JADX WARN: Code duplicated, block: B:34:0x004f  */
    @Override // defpackage.sn9
    public final View T(View view, int i, zr3 zr3Var, bo9 bo9Var) {
        View viewC;
        int i2;
        if (v() != 0) {
            RecyclerView recyclerView = this.b;
            if (recyclerView == null || (viewC = recyclerView.C(view)) == null || ((ArrayList) this.a.e).contains(viewC)) {
                viewC = null;
            }
            if (viewC != null) {
                Y0();
                int i3 = this.t;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 17) {
                            if (i != 33) {
                                if (i == 66 ? i3 == 0 : !(i != 130 || i3 != 1)) {
                                    i2 = 1;
                                }
                            } else if (i3 == 1) {
                                i2 = -1;
                            }
                            i2 = Integer.MIN_VALUE;
                        } else if (i3 == 0) {
                            i2 = -1;
                        } else {
                            i2 = Integer.MIN_VALUE;
                        }
                    } else if (i3 != 1 && Q0()) {
                        i2 = -1;
                    } else {
                        i2 = 1;
                    }
                } else if (i3 != 1 && Q0()) {
                    i2 = 1;
                } else {
                    i2 = -1;
                }
                if (i2 != Integer.MIN_VALUE) {
                    ckb ckbVar = (ckb) viewC.getLayoutParams();
                    ckbVar.getClass();
                    s9b s9bVar = ckbVar.e;
                    int iL0 = i2 == 1 ? L0() : K0();
                    b1(iL0, bo9Var);
                    a1(i2);
                    ax6 ax6Var = this.v;
                    ax6Var.c = ax6Var.d + iL0;
                    ax6Var.b = (int) (this.r.l() * 0.33333334f);
                    ax6Var.h = true;
                    ax6Var.a = false;
                    F0(zr3Var, ax6Var, bo9Var);
                    this.D = this.x;
                    View viewI = s9bVar.i(iL0, i2);
                    if (viewI != null && viewI != viewC) {
                        return viewI;
                    }
                    boolean zT0 = T0(i2);
                    s9b[] s9bVarArr = this.q;
                    int i4 = this.p;
                    if (zT0) {
                        for (int i5 = i4 - 1; i5 >= 0; i5--) {
                            View viewI2 = s9bVarArr[i5].i(iL0, i2);
                            if (viewI2 != null && viewI2 != viewC) {
                                return viewI2;
                            }
                        }
                    } else {
                        for (int i6 = 0; i6 < i4; i6++) {
                            View viewI3 = s9bVarArr[i6].i(iL0, i2);
                            if (viewI3 != null && viewI3 != viewC) {
                                return viewI3;
                            }
                        }
                    }
                    boolean z = (this.w ^ true) == (i2 == -1);
                    View viewQ = q(z ? s9bVar.d() : s9bVar.e());
                    if (viewQ != null && viewQ != viewC) {
                        return viewQ;
                    }
                    if (T0(i2)) {
                        for (int i7 = i4 - 1; i7 >= 0; i7--) {
                            if (i7 != s9bVar.e) {
                                View viewQ2 = q(z ? s9bVarArr[i7].d() : s9bVarArr[i7].e());
                                if (viewQ2 != null && viewQ2 != viewC) {
                                    return viewQ2;
                                }
                            }
                        }
                    } else {
                        for (int i8 = 0; i8 < i4; i8++) {
                            View viewQ3 = q(z ? s9bVarArr[i8].d() : s9bVarArr[i8].e());
                            if (viewQ3 != null && viewQ3 != viewC) {
                                return viewQ3;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public final boolean T0(int i) {
        if (this.t == 0) {
            return (i == -1) != this.x;
        }
        return ((i == -1) == this.x) == Q0();
    }

    @Override // defpackage.sn9
    public final void U(AccessibilityEvent accessibilityEvent) {
        super.U(accessibilityEvent);
        if (v() > 0) {
            View viewH0 = H0(false);
            View viewG0 = G0(false);
            if (viewH0 == null || viewG0 == null) {
                return;
            }
            int iH = sn9.H(viewH0);
            int iH2 = sn9.H(viewG0);
            if (iH < iH2) {
                accessibilityEvent.setFromIndex(iH);
                accessibilityEvent.setToIndex(iH2);
            } else {
                accessibilityEvent.setFromIndex(iH2);
                accessibilityEvent.setToIndex(iH);
            }
        }
    }

    public final void U0(int i, bo9 bo9Var) {
        int iK0;
        int i2;
        if (i > 0) {
            iK0 = L0();
            i2 = 1;
        } else {
            iK0 = K0();
            i2 = -1;
        }
        ax6 ax6Var = this.v;
        ax6Var.a = true;
        b1(iK0, bo9Var);
        a1(i2);
        ax6Var.c = iK0 + ax6Var.d;
        ax6Var.b = Math.abs(i);
    }

    public final void V0(zr3 zr3Var, ax6 ax6Var) {
        if (!ax6Var.a || ax6Var.i) {
            return;
        }
        int i = ax6Var.b;
        int i2 = ax6Var.e;
        if (i == 0) {
            if (i2 == -1) {
                W0(zr3Var, ax6Var.g);
                return;
            } else {
                X0(zr3Var, ax6Var.f);
                return;
            }
        }
        int i3 = this.p;
        s9b[] s9bVarArr = this.q;
        int i4 = 1;
        if (i2 == -1) {
            int i5 = ax6Var.f;
            int iK = s9bVarArr[0].k(i5);
            while (i4 < i3) {
                int iK2 = s9bVarArr[i4].k(i5);
                if (iK2 > iK) {
                    iK = iK2;
                }
                i4++;
            }
            int i6 = i5 - iK;
            int iMin = ax6Var.g;
            if (i6 >= 0) {
                iMin -= Math.min(i6, ax6Var.b);
            }
            W0(zr3Var, iMin);
            return;
        }
        int i7 = ax6Var.g;
        int iH = s9bVarArr[0].h(i7);
        while (i4 < i3) {
            int iH2 = s9bVarArr[i4].h(i7);
            if (iH2 < iH) {
                iH = iH2;
            }
            i4++;
        }
        int i8 = iH - ax6Var.g;
        int iMin2 = ax6Var.f;
        if (i8 >= 0) {
            iMin2 += Math.min(i8, ax6Var.b);
        }
        X0(zr3Var, iMin2);
    }

    public final void W0(zr3 zr3Var, int i) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            bl4 bl4Var = this.r;
            if (bl4Var.e(viewU) < i || bl4Var.n(viewU) < i) {
                return;
            }
            ckb ckbVar = (ckb) viewU.getLayoutParams();
            ckbVar.getClass();
            if (((ArrayList) ckbVar.e.f).size() == 1) {
                return;
            }
            s9b s9bVar = ckbVar.e;
            ArrayList arrayList = (ArrayList) s9bVar.f;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            ckb ckbVar2 = (ckb) view.getLayoutParams();
            ckbVar2.e = null;
            if (ckbVar2.a.h() || ckbVar2.a.k()) {
                s9bVar.d -= ((StaggeredGridLayoutManager) s9bVar.g).r.c(view);
            }
            if (size == 1) {
                s9bVar.b = Integer.MIN_VALUE;
            }
            s9bVar.c = Integer.MIN_VALUE;
            l0(viewU, zr3Var);
        }
    }

    public final void X0(zr3 zr3Var, int i) {
        while (v() > 0) {
            View viewU = u(0);
            bl4 bl4Var = this.r;
            if (bl4Var.b(viewU) > i || bl4Var.m(viewU) > i) {
                return;
            }
            ckb ckbVar = (ckb) viewU.getLayoutParams();
            ckbVar.getClass();
            if (((ArrayList) ckbVar.e.f).size() == 1) {
                return;
            }
            s9b s9bVar = ckbVar.e;
            ArrayList arrayList = (ArrayList) s9bVar.f;
            View view = (View) arrayList.remove(0);
            ckb ckbVar2 = (ckb) view.getLayoutParams();
            ckbVar2.e = null;
            if (arrayList.size() == 0) {
                s9bVar.c = Integer.MIN_VALUE;
            }
            if (ckbVar2.a.h() || ckbVar2.a.k()) {
                s9bVar.d -= ((StaggeredGridLayoutManager) s9bVar.g).r.c(view);
            }
            s9bVar.b = Integer.MIN_VALUE;
            l0(viewU, zr3Var);
        }
    }

    @Override // defpackage.sn9
    public final void Y(int i, int i2) {
        O0(i, i2, 1);
    }

    public final void Y0() {
        if (this.t == 1 || !Q0()) {
            this.x = this.w;
        } else {
            this.x = !this.w;
        }
    }

    @Override // defpackage.sn9
    public final void Z() {
        this.B.a();
        o0();
    }

    public final int Z0(int i, zr3 zr3Var, bo9 bo9Var) {
        if (v() == 0 || i == 0) {
            return 0;
        }
        U0(i, bo9Var);
        ax6 ax6Var = this.v;
        int iF0 = F0(zr3Var, ax6Var, bo9Var);
        if (ax6Var.b >= iF0) {
            i = i < 0 ? -iF0 : iF0;
        }
        this.r.o(-i);
        this.D = this.x;
        ax6Var.b = 0;
        V0(zr3Var, ax6Var);
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000c  */
    @Override // defpackage.ao9
    public final PointF a(int i) {
        int i2 = -1;
        if (v() != 0) {
            if ((i < K0()) == this.x) {
                i2 = 1;
            }
        } else if (this.x) {
            i2 = 1;
        }
        PointF pointF = new PointF();
        if (i2 == 0) {
            return null;
        }
        if (this.t == 0) {
            pointF.x = i2;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = i2;
        return pointF;
    }

    @Override // defpackage.sn9
    public final void a0(int i, int i2) {
        O0(i, i2, 8);
    }

    public final void a1(int i) {
        ax6 ax6Var = this.v;
        ax6Var.e = i;
        ax6Var.d = this.x != (i == -1) ? -1 : 1;
    }

    @Override // defpackage.sn9
    public final void b0(int i, int i2) {
        O0(i, i2, 2);
    }

    public final void b1(int i, bo9 bo9Var) {
        int iL;
        int iL2;
        int i2;
        ax6 ax6Var = this.v;
        boolean z = false;
        ax6Var.b = 0;
        ax6Var.c = i;
        r47 r47Var = this.e;
        bl4 bl4Var = this.r;
        if (r47Var == null || !r47Var.e || (i2 = bo9Var.a) == -1) {
            iL = 0;
            iL2 = 0;
        } else {
            if (this.x == (i2 < i)) {
                iL = bl4Var.l();
                iL2 = 0;
            } else {
                iL2 = bl4Var.l();
                iL = 0;
            }
        }
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || !recyclerView.y1) {
            ax6Var.g = bl4Var.f() + iL;
            ax6Var.f = -iL2;
        } else {
            ax6Var.f = bl4Var.k() - iL2;
            ax6Var.g = bl4Var.g() + iL;
        }
        ax6Var.h = false;
        ax6Var.a = true;
        if (bl4Var.i() == 0 && bl4Var.f() == 0) {
            z = true;
        }
        ax6Var.i = z;
    }

    @Override // defpackage.sn9
    public final void c(String str) {
        if (this.F == null) {
            super.c(str);
        }
    }

    @Override // defpackage.sn9
    public final void c0(int i, int i2) {
        O0(i, i2, 4);
    }

    public final void c1(s9b s9bVar, int i, int i2) {
        int i3 = s9bVar.d;
        int i4 = s9bVar.e;
        BitSet bitSet = this.y;
        if (i != -1) {
            int i5 = s9bVar.c;
            if (i5 == Integer.MIN_VALUE) {
                s9bVar.b();
                i5 = s9bVar.c;
            }
            if (i5 - i3 >= i2) {
                bitSet.set(i4, false);
                return;
            }
            return;
        }
        int i6 = s9bVar.b;
        if (i6 == Integer.MIN_VALUE) {
            View view = (View) ((ArrayList) s9bVar.f).get(0);
            ckb ckbVar = (ckb) view.getLayoutParams();
            s9bVar.b = ((StaggeredGridLayoutManager) s9bVar.g).r.e(view);
            ckbVar.getClass();
            i6 = s9bVar.b;
        }
        if (i6 + i3 <= i2) {
            bitSet.set(i4, false);
        }
    }

    @Override // defpackage.sn9
    public final boolean d() {
        return this.t == 0;
    }

    @Override // defpackage.sn9
    public final void d0(zr3 zr3Var, bo9 bo9Var) {
        S0(zr3Var, bo9Var, true);
    }

    @Override // defpackage.sn9
    public final boolean e() {
        return this.t == 1;
    }

    @Override // defpackage.sn9
    public final void e0(bo9 bo9Var) {
        this.z = -1;
        this.A = Integer.MIN_VALUE;
        this.F = null;
        this.H.a();
    }

    @Override // defpackage.sn9
    public final boolean f(tn9 tn9Var) {
        return tn9Var instanceof ckb;
    }

    @Override // defpackage.sn9
    public final void f0(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.F = savedState;
            if (this.z != -1) {
                savedState.a = -1;
                savedState.b = -1;
                savedState.d = null;
                savedState.c = 0;
                savedState.e = 0;
                savedState.f = null;
                savedState.g = null;
            }
            o0();
        }
    }

    @Override // defpackage.sn9
    public final Parcelable g0() {
        int iK;
        int iK2;
        int[] iArr;
        SavedState savedState = this.F;
        if (savedState != null) {
            SavedState savedState2 = new SavedState();
            savedState2.c = savedState.c;
            savedState2.a = savedState.a;
            savedState2.b = savedState.b;
            savedState2.d = savedState.d;
            savedState2.e = savedState.e;
            savedState2.f = savedState.f;
            savedState2.X = savedState.X;
            savedState2.Y = savedState.Y;
            savedState2.Z = savedState.Z;
            savedState2.g = savedState.g;
            return savedState2;
        }
        SavedState savedState3 = new SavedState();
        savedState3.X = this.w;
        savedState3.Y = this.D;
        savedState3.Z = this.E;
        e eVar = this.B;
        if (eVar == null || (iArr = eVar.a) == null) {
            savedState3.e = 0;
        } else {
            savedState3.f = iArr;
            savedState3.e = iArr.length;
            savedState3.g = eVar.b;
        }
        if (v() <= 0) {
            savedState3.a = -1;
            savedState3.b = -1;
            savedState3.c = 0;
            return savedState3;
        }
        savedState3.a = this.D ? L0() : K0();
        View viewG0 = this.x ? G0(true) : H0(true);
        savedState3.b = viewG0 != null ? sn9.H(viewG0) : -1;
        int i = this.p;
        savedState3.c = i;
        savedState3.d = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            boolean z = this.D;
            bl4 bl4Var = this.r;
            s9b[] s9bVarArr = this.q;
            if (z) {
                iK = s9bVarArr[i2].h(Integer.MIN_VALUE);
                if (iK != Integer.MIN_VALUE) {
                    iK2 = bl4Var.g();
                    iK -= iK2;
                }
            } else {
                iK = s9bVarArr[i2].k(Integer.MIN_VALUE);
                if (iK != Integer.MIN_VALUE) {
                    iK2 = bl4Var.k();
                    iK -= iK2;
                }
            }
            savedState3.d[i2] = iK;
        }
        return savedState3;
    }

    @Override // defpackage.sn9
    public final void h(int i, int i2, bo9 bo9Var, cs2 cs2Var) {
        ax6 ax6Var;
        int iH;
        if (this.t != 0) {
            i = i2;
        }
        if (v() == 0 || i == 0) {
            return;
        }
        U0(i, bo9Var);
        int[] iArr = this.J;
        int i3 = this.p;
        if (iArr == null || iArr.length < i3) {
            this.J = new int[i3];
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            ax6Var = this.v;
            if (i4 >= i3) {
                break;
            }
            int i6 = ax6Var.d;
            s9b[] s9bVarArr = this.q;
            if (i6 == -1) {
                int i7 = ax6Var.f;
                iH = i7 - s9bVarArr[i4].k(i7);
            } else {
                iH = s9bVarArr[i4].h(ax6Var.g) - ax6Var.g;
            }
            if (iH >= 0) {
                this.J[i5] = iH;
                i5++;
            }
            i4++;
        }
        Arrays.sort(this.J, 0, i5);
        for (int i8 = 0; i8 < i5; i8++) {
            int i9 = ax6Var.c;
            if (i9 < 0 || i9 >= bo9Var.b()) {
                return;
            }
            cs2Var.b(ax6Var.c, this.J[i8]);
            ax6Var.c += ax6Var.d;
        }
    }

    @Override // defpackage.sn9
    public final void h0(int i) {
        if (i == 0) {
            D0();
        }
    }

    @Override // defpackage.sn9
    public final int j(bo9 bo9Var) {
        if (v() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return xud.e(bo9Var, this.r, H0(z), G0(z), this, this.I);
    }

    @Override // defpackage.sn9
    public final int k(bo9 bo9Var) {
        return E0(bo9Var);
    }

    @Override // defpackage.sn9
    public final int l(bo9 bo9Var) {
        if (v() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return xud.g(bo9Var, this.r, H0(z), G0(z), this, this.I);
    }

    @Override // defpackage.sn9
    public final int m(bo9 bo9Var) {
        if (v() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return xud.e(bo9Var, this.r, H0(z), G0(z), this, this.I);
    }

    @Override // defpackage.sn9
    public final int n(bo9 bo9Var) {
        return E0(bo9Var);
    }

    @Override // defpackage.sn9
    public final int o(bo9 bo9Var) {
        if (v() == 0) {
            return 0;
        }
        boolean z = !this.I;
        return xud.g(bo9Var, this.r, H0(z), G0(z), this, this.I);
    }

    @Override // defpackage.sn9
    public final int p0(int i, zr3 zr3Var, bo9 bo9Var) {
        return Z0(i, zr3Var, bo9Var);
    }

    @Override // defpackage.sn9
    public final void q0(int i) {
        SavedState savedState = this.F;
        if (savedState != null && savedState.a != i) {
            savedState.d = null;
            savedState.c = 0;
            savedState.a = -1;
            savedState.b = -1;
        }
        this.z = i;
        this.A = Integer.MIN_VALUE;
        o0();
    }

    @Override // defpackage.sn9
    public final tn9 r() {
        return this.t == 0 ? new ckb(-2, -1) : new ckb(-1, -2);
    }

    @Override // defpackage.sn9
    public final int r0(int i, zr3 zr3Var, bo9 bo9Var) {
        return Z0(i, zr3Var, bo9Var);
    }

    @Override // defpackage.sn9
    public final tn9 s(Context context, AttributeSet attributeSet) {
        return new ckb(context, attributeSet);
    }

    @Override // defpackage.sn9
    public final tn9 t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new ckb((ViewGroup.MarginLayoutParams) layoutParams) : new ckb(layoutParams);
    }

    @Override // defpackage.sn9
    public final void u0(Rect rect, int i, int i2) {
        int iG;
        int iG2;
        int iF = F() + E();
        int iD = D() + G();
        int i3 = this.t;
        int i4 = this.p;
        if (i3 == 1) {
            int iHeight = rect.height() + iD;
            RecyclerView recyclerView = this.b;
            WeakHashMap weakHashMap = rsc.a;
            iG2 = sn9.g(i2, iHeight, recyclerView.getMinimumHeight());
            iG = sn9.g(i, (this.u * i4) + iF, this.b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + iF;
            RecyclerView recyclerView2 = this.b;
            WeakHashMap weakHashMap2 = rsc.a;
            iG = sn9.g(i, iWidth, recyclerView2.getMinimumWidth());
            iG2 = sn9.g(i2, (this.u * i4) + iD, this.b.getMinimumHeight());
        }
        this.b.setMeasuredDimension(iG, iG2);
    }
}
