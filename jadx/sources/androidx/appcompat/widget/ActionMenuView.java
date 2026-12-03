package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import defpackage.cx7;
import defpackage.hh3;
import defpackage.mnf;
import defpackage.o47;
import defpackage.p47;
import defpackage.qv7;
import defpackage.ra;
import defpackage.rv7;
import defpackage.ta;
import defpackage.ua;
import defpackage.va;
import defpackage.wa;
import defpackage.xa;
import defpackage.yn7;
import defpackage.z86;
import defpackage.zv7;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends p47 implements qv7, cx7 {
    public rv7 G1;
    public Context H1;
    public int I1;
    public boolean J1;
    public ua K1;
    public z86 L1;
    public boolean M1;
    public int N1;
    public final int O1;
    public final int P1;
    public xa Q1;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.O1 = (int) (56.0f * f);
        this.P1 = (int) (f * 4.0f);
        this.H1 = context;
        this.I1 = 0;
    }

    public static wa i() {
        wa waVar = new wa(-2, -2);
        waVar.a = false;
        ((LinearLayout.LayoutParams) waVar).gravity = 16;
        return waVar;
    }

    public static wa j(ViewGroup.LayoutParams layoutParams) {
        wa waVar;
        if (layoutParams == null) {
            return i();
        }
        if (layoutParams instanceof wa) {
            wa waVar2 = (wa) layoutParams;
            waVar = new wa(waVar2);
            waVar.a = waVar2.a;
        } else {
            waVar = new wa(layoutParams);
        }
        if (((LinearLayout.LayoutParams) waVar).gravity <= 0) {
            ((LinearLayout.LayoutParams) waVar).gravity = 16;
        }
        return waVar;
    }

    @Override // defpackage.qv7
    public final boolean a(zv7 zv7Var) {
        return this.G1.q(zv7Var, null, 0);
    }

    @Override // defpackage.cx7
    public final void b(rv7 rv7Var) {
        this.G1 = rv7Var;
    }

    @Override // defpackage.p47, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof wa;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // defpackage.p47
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ o47 generateDefaultLayoutParams() {
        return i();
    }

    @Override // defpackage.p47
    /* JADX INFO: renamed from: f */
    public final o47 generateLayoutParams(AttributeSet attributeSet) {
        return new wa(getContext(), attributeSet);
    }

    @Override // defpackage.p47
    /* JADX INFO: renamed from: g */
    public final /* bridge */ /* synthetic */ o47 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return j(layoutParams);
    }

    @Override // defpackage.p47, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return i();
    }

    @Override // defpackage.p47, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new wa(getContext(), attributeSet);
    }

    public Menu getMenu() {
        rv7 rv7Var = this.G1;
        if (rv7Var != null) {
            return rv7Var;
        }
        Context context = getContext();
        rv7 rv7Var2 = new rv7(context);
        this.G1 = rv7Var2;
        rv7Var2.e = new yn7(this, 3);
        ua uaVar = new ua(context);
        this.K1 = uaVar;
        uaVar.z1 = true;
        uaVar.A1 = true;
        uaVar.e = new mnf(12);
        this.G1.b(uaVar, this.H1);
        ua uaVar2 = this.K1;
        uaVar2.X = this;
        rv7 rv7Var3 = uaVar2.c;
        this.G1 = rv7Var3;
        return rv7Var3;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        ua uaVar = this.K1;
        ta taVar = uaVar.Y;
        if (taVar != null) {
            return taVar.getDrawable();
        }
        if (uaVar.y1) {
            return uaVar.Z;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.I1;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public final boolean k(int i) {
        boolean zB = false;
        if (i == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i - 1);
        KeyEvent.Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof va)) {
            zB = ((va) childAt).b();
        }
        return (i <= 0 || !(childAt2 instanceof va)) ? zB : ((va) childAt2).c() | zB;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ua uaVar = this.K1;
        if (uaVar != null) {
            uaVar.i();
            if (this.K1.j()) {
                this.K1.f();
                this.K1.l();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ua uaVar = this.K1;
        if (uaVar != null) {
            uaVar.f();
            ra raVar = uaVar.H1;
            if (raVar == null || !raVar.b()) {
                return;
            }
            raVar.i.dismiss();
        }
    }

    @Override // defpackage.p47, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        int paddingLeft;
        if (!this.M1) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i5 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i6 = i3 - i;
        int paddingRight = (i6 - getPaddingRight()) - getPaddingLeft();
        boolean z2 = getLayoutDirection() == 1;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                wa waVar = (wa) childAt.getLayoutParams();
                if (waVar.a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (k(i9)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z2) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) waVar).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) waVar).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i10 = i5 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i10, width, measuredHeight + i10);
                    paddingRight -= measuredWidth;
                    i7 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) waVar).leftMargin) + ((LinearLayout.LayoutParams) waVar).rightMargin;
                    k(i9);
                    i8++;
                }
            }
        }
        if (childCount == 1 && i7 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i11 = (i6 / 2) - (measuredWidth2 / 2);
            int i12 = i5 - (measuredHeight2 / 2);
            childAt2.layout(i11, i12, measuredWidth2 + i11, measuredHeight2 + i12);
            return;
        }
        int i13 = i8 - (i7 ^ 1);
        int iMax = Math.max(0, i13 > 0 ? paddingRight / i13 : 0);
        if (z2) {
            int width2 = getWidth() - getPaddingRight();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt3 = getChildAt(i14);
                wa waVar2 = (wa) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !waVar2.a) {
                    int i15 = width2 - ((LinearLayout.LayoutParams) waVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i16 = i5 - (measuredHeight3 / 2);
                    childAt3.layout(i15 - measuredWidth3, i16, i15, measuredHeight3 + i16);
                    width2 = i15 - ((measuredWidth3 + ((LinearLayout.LayoutParams) waVar2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt4 = getChildAt(i17);
            wa waVar3 = (wa) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !waVar3.a) {
                int i18 = paddingLeft2 + ((LinearLayout.LayoutParams) waVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i19 = i5 - (measuredHeight4 / 2);
                childAt4.layout(i18, i19, i18 + measuredWidth4, measuredHeight4 + i19);
                paddingLeft2 = hh3.d(measuredWidth4, ((LinearLayout.LayoutParams) waVar3).rightMargin, iMax, i18);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v41 */
    @Override // defpackage.p47, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        ?? r11;
        int i5;
        int i6;
        rv7 rv7Var;
        boolean z = this.M1;
        boolean z2 = View.MeasureSpec.getMode(i) == 1073741824;
        this.M1 = z2;
        if (z != z2) {
            this.N1 = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.M1 && (rv7Var = this.G1) != null && size != this.N1) {
            this.N1 = size;
            rv7Var.p(true);
        }
        int childCount = getChildCount();
        if (!this.M1 || childCount <= 0) {
            for (int i7 = 0; i7 < childCount; i7++) {
                wa waVar = (wa) getChildAt(i7).getLayoutParams();
                ((LinearLayout.LayoutParams) waVar).rightMargin = 0;
                ((LinearLayout.LayoutParams) waVar).leftMargin = 0;
            }
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(i2);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingBottom, -2);
        int i8 = size2 - paddingRight;
        int i9 = this.O1;
        int i10 = i8 / i9;
        int i11 = i8 % i9;
        if (i10 == 0) {
            setMeasuredDimension(i8, 0);
            return;
        }
        int i12 = (i11 / i10) + i9;
        int childCount2 = getChildCount();
        int iMax = 0;
        int i13 = 0;
        int iMax2 = 0;
        int i14 = 0;
        boolean z3 = false;
        int i15 = 0;
        long j = 0;
        while (true) {
            i3 = this.P1;
            if (i14 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i14);
            int i16 = size3;
            int i17 = paddingBottom;
            if (childAt.getVisibility() == 8) {
                i5 = i12;
            } else {
                boolean z4 = childAt instanceof ActionMenuItemView;
                i13++;
                if (z4) {
                    childAt.setPadding(i3, 0, i3, 0);
                }
                wa waVar2 = (wa) childAt.getLayoutParams();
                waVar2.f = false;
                waVar2.c = 0;
                waVar2.b = 0;
                waVar2.d = false;
                ((LinearLayout.LayoutParams) waVar2).leftMargin = 0;
                ((LinearLayout.LayoutParams) waVar2).rightMargin = 0;
                waVar2.e = z4 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i18 = waVar2.a ? 1 : i10;
                wa waVar3 = (wa) childAt.getLayoutParams();
                int i19 = i10;
                i5 = i12;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i17, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z4 ? (ActionMenuItemView) childAt : null;
                boolean z5 = (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) ? false : true;
                boolean z6 = z5;
                if (i18 <= 0 || (z5 && i18 < 2)) {
                    i6 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i5 * i18, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i6 = measuredWidth / i5;
                    if (measuredWidth % i5 != 0) {
                        i6++;
                    }
                    if (z6 && i6 < 2) {
                        i6 = 2;
                    }
                }
                waVar3.d = !waVar3.a && z6;
                waVar3.b = i6;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i6 * i5, 1073741824), iMakeMeasureSpec);
                iMax2 = Math.max(iMax2, i6);
                if (waVar2.d) {
                    i15++;
                }
                if (waVar2.a) {
                    z3 = true;
                }
                i10 = i19 - i6;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (i6 == 1) {
                    j |= (long) (1 << i14);
                }
            }
            i14++;
            size3 = i16;
            paddingBottom = i17;
            i12 = i5;
        }
        int i20 = size3;
        int i21 = i10;
        int i22 = i12;
        boolean z7 = z3 && i13 == 2;
        int i23 = i21;
        boolean z8 = false;
        while (true) {
            if (i15 <= 0 || i23 <= 0) {
                i4 = iMax;
                break;
            }
            int i24 = Integer.MAX_VALUE;
            long j2 = 0;
            int i25 = 0;
            int i26 = 0;
            while (i26 < childCount2) {
                int i27 = iMax;
                wa waVar4 = (wa) getChildAt(i26).getLayoutParams();
                boolean z9 = z7;
                if (waVar4.d) {
                    int i28 = waVar4.b;
                    if (i28 < i24) {
                        j2 = 1 << i26;
                        i24 = i28;
                        i25 = 1;
                    } else if (i28 == i24) {
                        j2 |= 1 << i26;
                        i25++;
                    }
                }
                i26++;
                z7 = z9;
                iMax = i27;
            }
            i4 = iMax;
            boolean z10 = z7;
            j |= j2;
            if (i25 > i23) {
                break;
            }
            int i29 = i24 + 1;
            int i30 = 0;
            while (i30 < childCount2) {
                View childAt2 = getChildAt(i30);
                wa waVar5 = (wa) childAt2.getLayoutParams();
                boolean z11 = z3;
                long j3 = 1 << i30;
                if ((j2 & j3) != 0) {
                    if (z10 && waVar5.e) {
                        r11 = 1;
                        r11 = 1;
                        if (i23 == 1) {
                            childAt2.setPadding(i3 + i22, 0, i3, 0);
                        }
                    } else {
                        r11 = 1;
                    }
                    waVar5.b += r11;
                    waVar5.f = r11;
                    i23--;
                } else if (waVar5.b == i29) {
                    j |= j3;
                }
                i30++;
                z3 = z11;
            }
            z7 = z10;
            iMax = i4;
            z8 = true;
        }
        boolean z12 = !z3 && i13 == 1;
        if (i23 > 0 && j != 0 && (i23 < i13 - 1 || z12 || iMax2 > 1)) {
            float fBitCount = Long.bitCount(j);
            if (!z12) {
                if ((j & 1) != 0 && !((wa) getChildAt(0).getLayoutParams()).e) {
                    fBitCount -= 0.5f;
                }
                int i31 = childCount2 - 1;
                if ((j & ((long) (1 << i31))) != 0 && !((wa) getChildAt(i31).getLayoutParams()).e) {
                    fBitCount -= 0.5f;
                }
            }
            int i32 = fBitCount > 0.0f ? (int) ((i23 * i22) / fBitCount) : 0;
            boolean z13 = z8;
            for (int i33 = 0; i33 < childCount2; i33++) {
                if ((j & ((long) (1 << i33))) != 0) {
                    View childAt3 = getChildAt(i33);
                    wa waVar6 = (wa) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        waVar6.c = i32;
                        waVar6.f = true;
                        if (i33 == 0 && !waVar6.e) {
                            ((LinearLayout.LayoutParams) waVar6).leftMargin = (-i32) / 2;
                        }
                        z13 = true;
                    } else if (waVar6.a) {
                        waVar6.c = i32;
                        waVar6.f = true;
                        ((LinearLayout.LayoutParams) waVar6).rightMargin = (-i32) / 2;
                        z13 = true;
                    } else {
                        if (i33 != 0) {
                            ((LinearLayout.LayoutParams) waVar6).leftMargin = i32 / 2;
                        }
                        if (i33 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) waVar6).rightMargin = i32 / 2;
                        }
                    }
                }
            }
            z8 = z13;
        }
        if (z8) {
            for (int i34 = 0; i34 < childCount2; i34++) {
                View childAt4 = getChildAt(i34);
                wa waVar7 = (wa) childAt4.getLayoutParams();
                if (waVar7.f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((waVar7.b * i22) + waVar7.c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i8, mode != 1073741824 ? i4 : i20);
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.K1.E1 = z;
    }

    public void setOnMenuItemClickListener(xa xaVar) {
        this.Q1 = xaVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        ua uaVar = this.K1;
        ta taVar = uaVar.Y;
        if (taVar != null) {
            taVar.setImageDrawable(drawable);
        } else {
            uaVar.y1 = true;
            uaVar.Z = drawable;
        }
    }

    public void setOverflowReserved(boolean z) {
        this.J1 = z;
    }

    public void setPopupTheme(int i) {
        if (this.I1 != i) {
            this.I1 = i;
            if (i == 0) {
                this.H1 = getContext();
            } else {
                this.H1 = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPresenter(ua uaVar) {
        this.K1 = uaVar;
        uaVar.X = this;
        this.G1 = uaVar.c;
    }

    @Override // defpackage.p47, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return j(layoutParams);
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }
}
