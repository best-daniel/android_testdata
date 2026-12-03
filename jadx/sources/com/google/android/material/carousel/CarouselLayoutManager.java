package com.google.android.material.carousel;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.pickle.client.R;
import defpackage.a21;
import defpackage.a50;
import defpackage.ao9;
import defpackage.bo9;
import defpackage.ih1;
import defpackage.oe9;
import defpackage.oq3;
import defpackage.sn9;
import defpackage.tn9;
import defpackage.um1;
import defpackage.vm1;
import defpackage.wm1;
import defpackage.xi9;
import defpackage.xm1;
import defpackage.zr3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class CarouselLayoutManager extends sn9 implements ao9 {
    public final a50 p;
    public a21 q;
    public final View.OnLayoutChangeListener r;

    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        new wm1();
        this.r = new um1(this, 0);
        this.p = new a50(2);
        o0();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xi9.d);
            typedArrayObtainStyledAttributes.getInt(0, 0);
            o0();
            F0(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // defpackage.sn9
    public final void A0(RecyclerView recyclerView, int i) {
        vm1 vm1Var = new vm1(recyclerView.getContext());
        vm1Var.a = i;
        B0(vm1Var);
    }

    public final boolean D0() {
        return this.q.b == 0;
    }

    public final boolean E0() {
        return D0() && C() == 1;
    }

    public final void F0(int i) {
        xm1 xm1Var;
        if (i != 0 && i != 1) {
            oq3.n(oe9.j(i, "invalid orientation:"));
            return;
        }
        c(null);
        a21 a21Var = this.q;
        if (a21Var == null || i != a21Var.b) {
            if (i == 0) {
                xm1Var = new xm1(this, 1);
            } else {
                if (i != 1) {
                    oq3.n("invalid orientation");
                    return;
                }
                xm1Var = new xm1(this, 0);
            }
            this.q = xm1Var;
            o0();
        }
    }

    @Override // defpackage.sn9
    public final boolean L() {
        return true;
    }

    @Override // defpackage.sn9
    public final void R(RecyclerView recyclerView) {
        Context context = recyclerView.getContext();
        a50 a50Var = this.p;
        float dimension = a50Var.a;
        if (dimension <= 0.0f) {
            dimension = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_min);
        }
        a50Var.a = dimension;
        float dimension2 = a50Var.b;
        if (dimension2 <= 0.0f) {
            dimension2 = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_max);
        }
        a50Var.b = dimension2;
        o0();
        recyclerView.addOnLayoutChangeListener(this.r);
    }

    @Override // defpackage.sn9
    public final void S(RecyclerView recyclerView) {
        recyclerView.removeOnLayoutChangeListener(this.r);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002d  */
    /* JADX WARN: Code duplicated, block: B:20:0x0031  */
    /* JADX WARN: Code duplicated, block: B:24:0x003b  */
    @Override // defpackage.sn9
    public final View T(View view, int i, zr3 zr3Var, bo9 bo9Var) {
        byte b;
        if (v() != 0) {
            int i2 = this.q.b;
            if (i == 1) {
                b = -1;
            } else if (i == 2) {
                b = 1;
            } else if (i != 17) {
                if (i != 33) {
                    if (i != 66) {
                        if (i != 130) {
                            ih1.p(i, "Unknown focus request:", "CarouselLayoutManager");
                        } else if (i2 == 1) {
                            b = 1;
                        }
                        b = -2147483648;
                    } else if (i2 != 0) {
                        b = -2147483648;
                    } else if (E0()) {
                        b = -1;
                    } else {
                        b = 1;
                    }
                } else if (i2 == 1) {
                    b = -1;
                } else {
                    b = -2147483648;
                }
            } else if (i2 != 0) {
                b = -2147483648;
            } else if (E0()) {
                b = 1;
            } else {
                b = -1;
            }
            if (b != -2147483648) {
                if (b == -1) {
                    if (sn9.H(view) != 0) {
                        int iH = sn9.H(u(0)) - 1;
                        if (iH < 0 || iH >= B()) {
                            return u(E0() ? v() - 1 : 0);
                        }
                        this.q.k();
                        throw null;
                    }
                } else if (sn9.H(view) != B() - 1) {
                    int iH2 = sn9.H(u(v() - 1)) + 1;
                    if (iH2 < 0 || iH2 >= B()) {
                        return u(E0() ? 0 : v() - 1);
                    }
                    this.q.k();
                    throw null;
                }
            }
        }
        return null;
    }

    @Override // defpackage.sn9
    public final void U(AccessibilityEvent accessibilityEvent) {
        super.U(accessibilityEvent);
        if (v() > 0) {
            accessibilityEvent.setFromIndex(sn9.H(u(0)));
            accessibilityEvent.setToIndex(sn9.H(u(v() - 1)));
        }
    }

    @Override // defpackage.sn9
    public final void Y(int i, int i2) {
        B();
    }

    @Override // defpackage.ao9
    public final PointF a(int i) {
        return null;
    }

    @Override // defpackage.sn9
    public final void b0(int i, int i2) {
        B();
    }

    @Override // defpackage.sn9
    public final boolean d() {
        return D0();
    }

    @Override // defpackage.sn9
    public final void d0(zr3 zr3Var, bo9 bo9Var) {
        if (bo9Var.b() > 0) {
            if ((D0() ? this.n : this.o) > 0.0f) {
                E0();
                View view = zr3Var.m(0, Long.MAX_VALUE).a;
                oq3.j("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
                return;
            }
        }
        j0(zr3Var);
    }

    @Override // defpackage.sn9
    public final boolean e() {
        return !D0();
    }

    @Override // defpackage.sn9
    public final void e0(bo9 bo9Var) {
        if (v() == 0) {
            return;
        }
        sn9.H(u(0));
    }

    @Override // defpackage.sn9
    public final int j(bo9 bo9Var) {
        v();
        return 0;
    }

    @Override // defpackage.sn9
    public final int k(bo9 bo9Var) {
        return 0;
    }

    @Override // defpackage.sn9
    public final int l(bo9 bo9Var) {
        return 0;
    }

    @Override // defpackage.sn9
    public final int m(bo9 bo9Var) {
        v();
        return 0;
    }

    @Override // defpackage.sn9
    public final int n(bo9 bo9Var) {
        return 0;
    }

    @Override // defpackage.sn9
    public final boolean n0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        return false;
    }

    @Override // defpackage.sn9
    public final int o(bo9 bo9Var) {
        return 0;
    }

    @Override // defpackage.sn9
    public final int p0(int i, zr3 zr3Var, bo9 bo9Var) {
        if (!D0() || v() == 0 || i == 0) {
            return 0;
        }
        View view = zr3Var.m(0, Long.MAX_VALUE).a;
        oq3.j("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        return 0;
    }

    @Override // defpackage.sn9
    public final tn9 r() {
        return new tn9(-2, -2);
    }

    @Override // defpackage.sn9
    public final int r0(int i, zr3 zr3Var, bo9 bo9Var) {
        if (!e() || v() == 0 || i == 0) {
            return 0;
        }
        View view = zr3Var.m(0, Long.MAX_VALUE).a;
        oq3.j("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        return 0;
    }

    @Override // defpackage.sn9
    public final void y(View view, Rect rect) {
        super.y(view, rect);
        rect.centerY();
        if (D0()) {
            rect.centerX();
        }
        throw null;
    }

    @Override // defpackage.sn9
    public final void q0(int i) {
    }

    public CarouselLayoutManager() {
        a50 a50Var = new a50(2);
        new wm1();
        this.r = new um1(this, 0);
        this.p = a50Var;
        o0();
        F0(0);
    }
}
