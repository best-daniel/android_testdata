package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.pickle.client.R;
import defpackage.b0;
import defpackage.c9;
import defpackage.cuc;
import defpackage.cx7;
import defpackage.dmd;
import defpackage.hj9;
import defpackage.oq3;
import defpackage.ra;
import defpackage.rsc;
import defpackage.rv7;
import defpackage.ua;
import defpackage.ya;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends ViewGroup {
    public CharSequence A1;
    public View B1;
    public View C1;
    public View D1;
    public LinearLayout E1;
    public TextView F1;
    public TextView G1;
    public final int H1;
    public final int I1;
    public boolean J1;
    public final int K1;
    public final b0 a;
    public final Context b;
    public ActionMenuView c;
    public ua d;
    public int e;
    public cuc f;
    public boolean g;
    public boolean y1;
    public CharSequence z1;

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        int resourceId;
        super(context, attributeSet, R.attr.actionModeStyle);
        b0 b0Var = new b0();
        b0Var.c = this;
        b0Var.a = false;
        this.a = b0Var;
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.b = context;
        } else {
            this.b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hj9.d, R.attr.actionModeStyle, 0);
        setBackground((!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(0) : dmd.o(context, resourceId));
        this.H1 = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.I1 = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.e = typedArrayObtainStyledAttributes.getLayoutDimension(3, 0);
        this.K1 = typedArrayObtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static int f(View view, int i, int i2) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, i - view.getMeasuredWidth());
    }

    public static int g(View view, int i, int i2, int i3, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = ((i3 - measuredHeight) / 2) + i2;
        if (z) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
        } else {
            view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    public final void c(ya yaVar) {
        View view = this.B1;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.K1, (ViewGroup) this, false);
            this.B1 = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.B1);
        }
        View viewFindViewById = this.B1.findViewById(R.id.action_mode_close_button);
        this.C1 = viewFindViewById;
        viewFindViewById.setOnClickListener(new c9(yaVar, 0));
        rv7 rv7VarC = yaVar.c();
        ua uaVar = this.d;
        if (uaVar != null) {
            uaVar.f();
            ra raVar = uaVar.H1;
            if (raVar != null && raVar.b()) {
                raVar.i.dismiss();
            }
        }
        ua uaVar2 = new ua(getContext());
        this.d = uaVar2;
        uaVar2.z1 = true;
        uaVar2.A1 = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        rv7VarC.b(this.d, this.b);
        ua uaVar3 = this.d;
        cx7 cx7Var = uaVar3.X;
        if (cx7Var == null) {
            cx7 cx7Var2 = (cx7) uaVar3.d.inflate(uaVar3.f, (ViewGroup) this, false);
            uaVar3.X = cx7Var2;
            cx7Var2.b(uaVar3.c);
            uaVar3.i();
        }
        cx7 cx7Var3 = uaVar3.X;
        if (cx7Var != cx7Var3) {
            ((ActionMenuView) cx7Var3).setPresenter(uaVar3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) cx7Var3;
        this.c = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.c, layoutParams);
    }

    public final void d() {
        if (this.E1 == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.E1 = linearLayout;
            this.F1 = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.G1 = (TextView) this.E1.findViewById(R.id.action_bar_subtitle);
            int i = this.H1;
            if (i != 0) {
                this.F1.setTextAppearance(getContext(), i);
            }
            int i2 = this.I1;
            if (i2 != 0) {
                this.G1.setTextAppearance(getContext(), i2);
            }
        }
        this.F1.setText(this.z1);
        this.G1.setText(this.A1);
        boolean zIsEmpty = TextUtils.isEmpty(this.z1);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.A1);
        this.G1.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.E1.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.E1.getParent() == null) {
            addView(this.E1);
        }
    }

    public final void e() {
        removeAllViews();
        this.D1 = null;
        this.c = null;
        this.d = null;
        View view = this.C1;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return this.f != null ? this.a.b : getVisibility();
    }

    public int getContentHeight() {
        return this.e;
    }

    public CharSequence getSubtitle() {
        return this.A1;
    }

    public CharSequence getTitle() {
        return this.z1;
    }

    @Override // android.view.View
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i) {
        if (i != getVisibility()) {
            cuc cucVar = this.f;
            if (cucVar != null) {
                cucVar.b();
            }
            super.setVisibility(i);
        }
    }

    public final cuc i(int i, long j) {
        cuc cucVar = this.f;
        if (cucVar != null) {
            cucVar.b();
        }
        b0 b0Var = this.a;
        if (i != 0) {
            cuc cucVarA = rsc.a(this);
            cucVarA.a(0.0f);
            cucVarA.c(j);
            ((ActionBarContextView) b0Var.c).f = cucVarA;
            b0Var.b = i;
            cucVarA.d(b0Var);
            return cucVarA;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        cuc cucVarA2 = rsc.a(this);
        cucVarA2.a(1.0f);
        cucVarA2.c(j);
        ((ActionBarContextView) b0Var.c).f = cucVarA2;
        b0Var.b = i;
        cucVarA2.d(b0Var);
        return cucVarA2;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, hj9.a, R.attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        ua uaVar = this.d;
        if (uaVar != null) {
            Configuration configuration2 = uaVar.b.getResources().getConfiguration();
            int i2 = configuration2.screenWidthDp;
            int i3 = configuration2.screenHeightDp;
            if (configuration2.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
                i = 5;
            } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
                i = 4;
            } else {
                i = i2 >= 360 ? 3 : 2;
            }
            uaVar.D1 = i;
            rv7 rv7Var = uaVar.c;
            if (rv7Var != null) {
                rv7Var.p(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ua uaVar = this.d;
        if (uaVar != null) {
            uaVar.f();
            ra raVar = this.d.H1;
            if (raVar == null || !raVar.b()) {
                return;
            }
            raVar.i.dismiss();
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.y1 = false;
        }
        if (!this.y1) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.y1 = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.y1 = false;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2 = getLayoutDirection() == 1;
        int paddingRight = z2 ? (i3 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.B1;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.B1.getLayoutParams();
            int i5 = z2 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i6 = z2 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i7 = z2 ? paddingRight - i5 : paddingRight + i5;
            int iG = g(this.B1, i7, paddingTop, paddingTop2, z2) + i7;
            paddingRight = z2 ? iG - i6 : iG + i6;
        }
        LinearLayout linearLayout = this.E1;
        if (linearLayout != null && this.D1 == null && linearLayout.getVisibility() != 8) {
            paddingRight += g(this.E1, paddingRight, paddingTop, paddingTop2, z2);
        }
        View view2 = this.D1;
        if (view2 != null) {
            g(view2, paddingRight, paddingTop, paddingTop2, z2);
        }
        int paddingLeft = z2 ? getPaddingLeft() : (i3 - i) - getPaddingRight();
        ActionMenuView actionMenuView = this.c;
        if (actionMenuView != null) {
            g(actionMenuView, paddingLeft, paddingTop, paddingTop2, !z2);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            oq3.j(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
            return;
        }
        if (View.MeasureSpec.getMode(i2) == 0) {
            oq3.j(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = this.e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i2);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.B1;
        if (view != null) {
            int iF = f(view, paddingLeft, iMakeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.B1.getLayoutParams();
            paddingLeft = iF - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = f(this.c, paddingLeft, iMakeMeasureSpec);
        }
        LinearLayout linearLayout = this.E1;
        if (linearLayout != null && this.D1 == null) {
            if (this.J1) {
                this.E1.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.E1.getMeasuredWidth();
                boolean z = measuredWidth <= paddingLeft;
                if (z) {
                    paddingLeft -= measuredWidth;
                }
                this.E1.setVisibility(z ? 0 : 8);
            } else {
                paddingLeft = f(linearLayout, paddingLeft, iMakeMeasureSpec);
            }
        }
        View view2 = this.D1;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = i3 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i3 >= 0) {
                paddingLeft = Math.min(i3, paddingLeft);
            }
            int i5 = layoutParams.height;
            int i6 = i5 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i5 >= 0) {
                iMin = Math.min(i5, iMin);
            }
            this.D1.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i4), View.MeasureSpec.makeMeasureSpec(iMin, i6));
        }
        if (this.e > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            int measuredHeight = getChildAt(i8).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i7) {
                i7 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i7);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.g = false;
        }
        if (!this.g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.g = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.g = false;
        return true;
    }

    public void setContentHeight(int i) {
        this.e = i;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.D1;
        if (view2 != null) {
            removeView(view2);
        }
        this.D1 = view;
        if (view != null && (linearLayout = this.E1) != null) {
            removeView(linearLayout);
            this.E1 = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.A1 = charSequence;
        d();
    }

    public void setTitle(CharSequence charSequence) {
        this.z1 = charSequence;
        d();
        rsc.k(this, charSequence);
    }

    public void setTitleOptional(boolean z) {
        if (z != this.J1) {
            requestLayout();
        }
        this.J1 = z;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }
}
