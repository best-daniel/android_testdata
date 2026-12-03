package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.customview.view.AbsSavedState;
import defpackage.acf;
import defpackage.d1;
import defpackage.dmd;
import defpackage.f3b;
import defpackage.fof;
import defpackage.fr7;
import defpackage.gr7;
import defpackage.hh3;
import defpackage.ji0;
import defpackage.mw;
import defpackage.oq3;
import defpackage.pj1;
import defpackage.rsc;
import defpackage.skf;
import defpackage.v3b;
import defpackage.w8f;
import defpackage.xbf;
import defpackage.xi9;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class MaterialButton extends mw implements Checkable, v3b {
    public static final int[] H1 = {R.attr.state_checkable};
    public static final int[] I1 = {R.attr.state_checked};
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public boolean E1;
    public boolean F1;
    public int G1;
    public final gr7 d;
    public final LinkedHashSet e;
    public PorterDuff.Mode f;
    public ColorStateList g;
    public Drawable y1;
    public String z1;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public boolean c;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            this.c = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.c ? 1 : 0);
        }
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        int resourceId;
        Drawable drawableO;
        super(w8f.h(context, attributeSet, com.pickle.client.R.attr.materialButtonStyle, com.pickle.client.R.style.Widget_MaterialComponents_Button), attributeSet, com.pickle.client.R.attr.materialButtonStyle);
        this.e = new LinkedHashSet();
        this.E1 = false;
        this.F1 = false;
        Context context2 = getContext();
        fof.a(context2, attributeSet, com.pickle.client.R.attr.materialButtonStyle, com.pickle.client.R.style.Widget_MaterialComponents_Button);
        int[] iArr = xi9.h;
        fof.b(context2, attributeSet, iArr, com.pickle.client.R.attr.materialButtonStyle, com.pickle.client.R.style.Widget_MaterialComponents_Button, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, com.pickle.client.R.attr.materialButtonStyle, com.pickle.client.R.style.Widget_MaterialComponents_Button);
        this.D1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        int i = typedArrayObtainStyledAttributes.getInt(15, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f = skf.c(i);
        this.g = xbf.f(getContext(), typedArrayObtainStyledAttributes, 14);
        this.y1 = (!typedArrayObtainStyledAttributes.hasValue(10) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(10, 0)) == 0 || (drawableO = dmd.o(getContext(), resourceId)) == null) ? typedArrayObtainStyledAttributes.getDrawable(10) : drawableO;
        this.G1 = typedArrayObtainStyledAttributes.getInteger(11, 1);
        this.A1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, 0);
        gr7 gr7Var = new gr7(this, f3b.a(context2, attributeSet, com.pickle.client.R.attr.materialButtonStyle, com.pickle.client.R.style.Widget_MaterialComponents_Button).c());
        this.d = gr7Var;
        gr7Var.c = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        gr7Var.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0);
        gr7Var.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0);
        gr7Var.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(4, 0);
        if (typedArrayObtainStyledAttributes.hasValue(8)) {
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, -1);
            gr7Var.g = dimensionPixelSize;
            float f = dimensionPixelSize;
            ji0 ji0VarD = gr7Var.b.d();
            ji0VarD.e = new d1(f);
            ji0VarD.f = new d1(f);
            ji0VarD.g = new d1(f);
            ji0VarD.h = new d1(f);
            gr7Var.c(ji0VarD.c());
            gr7Var.p = true;
        }
        gr7Var.h = typedArrayObtainStyledAttributes.getDimensionPixelSize(20, 0);
        gr7Var.i = skf.c(typedArrayObtainStyledAttributes.getInt(7, -1));
        gr7Var.j = xbf.f(getContext(), typedArrayObtainStyledAttributes, 6);
        gr7Var.k = xbf.f(getContext(), typedArrayObtainStyledAttributes, 19);
        gr7Var.l = xbf.f(getContext(), typedArrayObtainStyledAttributes, 16);
        gr7Var.q = typedArrayObtainStyledAttributes.getBoolean(5, false);
        gr7Var.t = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, 0);
        gr7Var.r = typedArrayObtainStyledAttributes.getBoolean(21, true);
        WeakHashMap weakHashMap = rsc.a;
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            gr7Var.o = true;
            setSupportBackgroundTintList(gr7Var.j);
            setSupportBackgroundTintMode(gr7Var.i);
        } else {
            gr7Var.e();
        }
        setPaddingRelative(paddingStart + gr7Var.c, paddingTop + gr7Var.e, paddingEnd + gr7Var.d, paddingBottom + gr7Var.f);
        typedArrayObtainStyledAttributes.recycle();
        setCompoundDrawablePadding(this.D1);
        c(this.y1 != null);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i = 0; i < lineCount; i++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i));
        }
        return (int) Math.ceil(fMax);
    }

    public final boolean a() {
        gr7 gr7Var = this.d;
        return (gr7Var == null || gr7Var.o) ? false : true;
    }

    public final void b() {
        int i = this.G1;
        if (i == 1 || i == 2) {
            setCompoundDrawablesRelative(this.y1, null, null, null);
            return;
        }
        if (i == 3 || i == 4) {
            setCompoundDrawablesRelative(null, null, this.y1, null);
        } else if (i == 16 || i == 32) {
            setCompoundDrawablesRelative(null, this.y1, null, null);
        }
    }

    public final void c(boolean z) {
        Drawable drawable = this.y1;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.y1 = drawableMutate;
            drawableMutate.setTintList(this.g);
            PorterDuff.Mode mode = this.f;
            if (mode != null) {
                this.y1.setTintMode(mode);
            }
            int intrinsicWidth = this.A1;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.y1.getIntrinsicWidth();
            }
            int intrinsicHeight = this.A1;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.y1.getIntrinsicHeight();
            }
            Drawable drawable2 = this.y1;
            int i = this.B1;
            int i2 = this.C1;
            drawable2.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
            this.y1.setVisible(true, z);
        }
        if (z) {
            b();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        int i3 = this.G1;
        if (((i3 == 1 || i3 == 2) && drawable3 != this.y1) || (((i3 == 3 || i3 == 4) && drawable5 != this.y1) || ((i3 == 16 || i3 == 32) && drawable4 != this.y1))) {
            b();
        }
    }

    public final void d(int i, int i2) {
        if (this.y1 == null || getLayout() == null) {
            return;
        }
        int i3 = this.G1;
        if (i3 != 1 && i3 != 2 && i3 != 3 && i3 != 4) {
            if (i3 == 16 || i3 == 32) {
                this.B1 = 0;
                if (i3 == 16) {
                    this.C1 = 0;
                    c(false);
                    return;
                }
                int intrinsicHeight = this.A1;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.y1.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i2 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.D1) - getPaddingBottom()) / 2);
                if (this.C1 != iMax) {
                    this.C1 = iMax;
                    c(false);
                    return;
                }
                return;
            }
            return;
        }
        this.C1 = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i4 = this.G1;
        if (i4 == 1 || i4 == 3 || ((i4 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i4 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.B1 = 0;
            c(false);
            return;
        }
        int intrinsicWidth = this.A1;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.y1.getIntrinsicWidth();
        }
        int textLayoutWidth = i - getTextLayoutWidth();
        WeakHashMap weakHashMap = rsc.a;
        int paddingEnd = (((textLayoutWidth - getPaddingEnd()) - intrinsicWidth) - this.D1) - getPaddingStart();
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            paddingEnd /= 2;
        }
        if ((getLayoutDirection() == 1) != (this.G1 == 4)) {
            paddingEnd = -paddingEnd;
        }
        if (this.B1 != paddingEnd) {
            this.B1 = paddingEnd;
            c(false);
        }
    }

    public String getA11yClassName() {
        if (!TextUtils.isEmpty(this.z1)) {
            return this.z1;
        }
        gr7 gr7Var = this.d;
        return ((gr7Var == null || !gr7Var.q) ? Button.class : CompoundButton.class).getName();
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (a()) {
            return this.d.g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.y1;
    }

    public int getIconGravity() {
        return this.G1;
    }

    public int getIconPadding() {
        return this.D1;
    }

    public int getIconSize() {
        return this.A1;
    }

    public ColorStateList getIconTint() {
        return this.g;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f;
    }

    public int getInsetBottom() {
        return this.d.f;
    }

    public int getInsetTop() {
        return this.d.e;
    }

    public ColorStateList getRippleColor() {
        if (a()) {
            return this.d.l;
        }
        return null;
    }

    public f3b getShapeAppearanceModel() {
        if (a()) {
            return this.d.b;
        }
        oq3.j("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
        return null;
    }

    public ColorStateList getStrokeColor() {
        if (a()) {
            return this.d.k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (a()) {
            return this.d.h;
        }
        return 0;
    }

    @Override // defpackage.mw
    public ColorStateList getSupportBackgroundTintList() {
        return a() ? this.d.j : super.getSupportBackgroundTintList();
    }

    @Override // defpackage.mw
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return a() ? this.d.i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.E1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (a()) {
            acf.f(this, this.d.b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        gr7 gr7Var = this.d;
        if (gr7Var != null && gr7Var.q) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, H1);
        }
        if (this.E1) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, I1);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // defpackage.mw, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.E1);
    }

    @Override // defpackage.mw, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        gr7 gr7Var = this.d;
        accessibilityNodeInfo.setCheckable(gr7Var != null && gr7Var.q);
        accessibilityNodeInfo.setChecked(this.E1);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // defpackage.mw, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a);
        setChecked(savedState.c);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.c = this.E1;
        return savedState;
    }

    @Override // defpackage.mw, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.d.r) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.y1 != null) {
            if (this.y1.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.z1 = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (!a()) {
            super.setBackgroundColor(i);
            return;
        }
        gr7 gr7Var = this.d;
        if (gr7Var.b(false) != null) {
            gr7Var.b(false).setTint(i);
        }
    }

    @Override // defpackage.mw, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!a()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
        gr7 gr7Var = this.d;
        gr7Var.o = true;
        MaterialButton materialButton = gr7Var.a;
        materialButton.setSupportBackgroundTintList(gr7Var.j);
        materialButton.setSupportBackgroundTintMode(gr7Var.i);
        super.setBackgroundDrawable(drawable);
    }

    @Override // defpackage.mw, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? dmd.o(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (a()) {
            this.d.q = z;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        gr7 gr7Var = this.d;
        if (gr7Var == null || !gr7Var.q || !isEnabled() || this.E1 == z) {
            return;
        }
        this.E1 = z;
        refreshDrawableState();
        getParent();
        if (this.F1) {
            return;
        }
        this.F1 = true;
        Iterator it = this.e.iterator();
        if (it.hasNext()) {
            throw hh3.h(it);
        }
        this.F1 = false;
    }

    public void setCornerRadius(int i) {
        if (a()) {
            gr7 gr7Var = this.d;
            if (gr7Var.p && gr7Var.g == i) {
                return;
            }
            gr7Var.g = i;
            gr7Var.p = true;
            float f = i;
            ji0 ji0VarD = gr7Var.b.d();
            ji0VarD.e = new d1(f);
            ji0VarD.f = new d1(f);
            ji0VarD.g = new d1(f);
            ji0VarD.h = new d1(f);
            gr7Var.c(ji0VarD.c());
        }
    }

    public void setCornerRadiusResource(int i) {
        if (a()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (a()) {
            this.d.b(false).f(f);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.y1 != drawable) {
            this.y1 = drawable;
            c(true);
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i) {
        if (this.G1 != i) {
            this.G1 = i;
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i) {
        if (this.D1 != i) {
            this.D1 = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? dmd.o(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i < 0) {
            oq3.n("iconSize cannot be less than 0");
        } else if (this.A1 != i) {
            this.A1 = i;
            c(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.g != colorStateList) {
            this.g = colorStateList;
            c(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f != mode) {
            this.f = mode;
            c(false);
        }
    }

    public void setIconTintResource(int i) {
        setIconTint(pj1.i(getContext(), i));
    }

    public void setInsetBottom(int i) {
        gr7 gr7Var = this.d;
        gr7Var.d(gr7Var.e, i);
    }

    public void setInsetTop(int i) {
        gr7 gr7Var = this.d;
        gr7Var.d(i, gr7Var.f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (a()) {
            gr7 gr7Var = this.d;
            MaterialButton materialButton = gr7Var.a;
            if (gr7Var.l != colorStateList) {
                gr7Var.l = colorStateList;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    RippleDrawable rippleDrawable = (RippleDrawable) materialButton.getBackground();
                    if (colorStateList == null) {
                        colorStateList = ColorStateList.valueOf(0);
                    }
                    rippleDrawable.setColor(colorStateList);
                }
            }
        }
    }

    public void setRippleColorResource(int i) {
        if (a()) {
            setRippleColor(pj1.i(getContext(), i));
        }
    }

    @Override // defpackage.v3b
    public void setShapeAppearanceModel(f3b f3bVar) {
        if (a()) {
            this.d.c(f3bVar);
        } else {
            oq3.j("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if (a()) {
            gr7 gr7Var = this.d;
            gr7Var.n = z;
            gr7Var.f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (a()) {
            gr7 gr7Var = this.d;
            if (gr7Var.k != colorStateList) {
                gr7Var.k = colorStateList;
                gr7Var.f();
            }
        }
    }

    public void setStrokeColorResource(int i) {
        if (a()) {
            setStrokeColor(pj1.i(getContext(), i));
        }
    }

    public void setStrokeWidth(int i) {
        if (a()) {
            gr7 gr7Var = this.d;
            if (gr7Var.h != i) {
                gr7Var.h = i;
                gr7Var.f();
            }
        }
    }

    public void setStrokeWidthResource(int i) {
        if (a()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // defpackage.mw
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!a()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        gr7 gr7Var = this.d;
        if (gr7Var.j != colorStateList) {
            gr7Var.j = colorStateList;
            if (gr7Var.b(false) != null) {
                gr7Var.b(false).setTintList(gr7Var.j);
            }
        }
    }

    @Override // defpackage.mw
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!a()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        gr7 gr7Var = this.d;
        if (gr7Var.i != mode) {
            gr7Var.i = mode;
            if (gr7Var.b(false) == null || gr7Var.i == null) {
                return;
            }
            gr7Var.b(false).setTintMode(gr7Var.i);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i) {
        super.setTextAlignment(i);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z) {
        this.d.r = z;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.E1);
    }

    public void setOnPressedChangeListenerInternal(fr7 fr7Var) {
    }

    public MaterialButton(Context context) {
        this(context, null);
    }
}
