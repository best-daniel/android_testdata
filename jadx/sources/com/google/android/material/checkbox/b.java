package com.google.android.material.checkbox;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import com.pickle.client.R;
import defpackage.d9;
import defpackage.dmd;
import defpackage.fof;
import defpackage.hh3;
import defpackage.hr7;
import defpackage.ot;
import defpackage.ow;
import defpackage.pj1;
import defpackage.pt;
import defpackage.qt;
import defpackage.rsc;
import defpackage.rt;
import defpackage.sbf;
import defpackage.skf;
import defpackage.vbf;
import defpackage.w8f;
import defpackage.wr;
import defpackage.xi9;
import defpackage.xu9;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends ow {
    public static final int[] P1 = {R.attr.state_indeterminate};
    public static final int[] Q1 = {R.attr.state_error};
    public static final int[][] R1 = {new int[]{android.R.attr.state_enabled, R.attr.state_error}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public static final int S1 = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    public boolean A1;
    public CharSequence B1;
    public Drawable C1;
    public Drawable D1;
    public boolean E1;
    public ColorStateList F1;
    public ColorStateList G1;
    public PorterDuff.Mode H1;
    public int I1;
    public int[] J1;
    public boolean K1;
    public CharSequence L1;
    public CompoundButton.OnCheckedChangeListener M1;
    public final rt N1;
    public final hr7 O1;
    public final LinkedHashSet e;
    public final LinkedHashSet f;
    public ColorStateList g;
    public boolean y1;
    public boolean z1;

    public b(Context context, AttributeSet attributeSet) {
        ColorStateList colorStateList;
        int resourceId;
        int resourceId2;
        int resourceId3;
        super(w8f.h(context, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet);
        this.e = new LinkedHashSet();
        this.f = new LinkedHashSet();
        Context context2 = getContext();
        rt rtVar = new rt(context2);
        Resources resources = context2.getResources();
        Resources.Theme theme = context2.getTheme();
        ThreadLocal threadLocal = xu9.a;
        Drawable drawable = resources.getDrawable(R.drawable.mtrl_checkbox_button_checked_unchecked, theme);
        drawable.setCallback(rtVar.f);
        new pt(drawable.getConstantState(), 0);
        rtVar.a = drawable;
        this.N1 = rtVar;
        this.O1 = new hr7(this);
        Context context3 = getContext();
        this.C1 = getButtonDrawable();
        this.F1 = getSuperButtonTintList();
        setSupportButtonTintList(null);
        fof.a(context3, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        int[] iArr = xi9.i;
        fof.b(context3, attributeSet, iArr, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context3.obtainStyledAttributes(attributeSet, iArr, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        this.D1 = (!typedArrayObtainStyledAttributes.hasValue(2) || (resourceId3 = typedArrayObtainStyledAttributes.getResourceId(2, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(2) : dmd.o(context3, resourceId3);
        if (this.C1 != null && sbf.c(context3, R.attr.isMaterial3Theme, false)) {
            int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            if (resourceId4 == S1 && resourceId5 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.C1 = dmd.o(context3, R.drawable.mtrl_checkbox_button);
                this.E1 = true;
                if (this.D1 == null) {
                    this.D1 = dmd.o(context3, R.drawable.mtrl_checkbox_button_icon);
                }
            }
        }
        if ((!typedArrayObtainStyledAttributes.hasValue(3) || (resourceId2 = typedArrayObtainStyledAttributes.getResourceId(3, 0)) == 0 || (colorStateList = pj1.i(context3, resourceId2)) == null) && (!typedArrayObtainStyledAttributes.hasValue(3) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0)) == 0 || (colorStateList = pj1.i(context3, resourceId)) == null)) {
            colorStateList = typedArrayObtainStyledAttributes.getColorStateList(3);
        }
        this.G1 = colorStateList;
        int i = typedArrayObtainStyledAttributes.getInt(4, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.H1 = skf.c(i);
        this.y1 = typedArrayObtainStyledAttributes.getBoolean(10, false);
        this.z1 = typedArrayObtainStyledAttributes.getBoolean(6, true);
        this.A1 = typedArrayObtainStyledAttributes.getBoolean(9, false);
        this.B1 = typedArrayObtainStyledAttributes.getText(8);
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            setCheckedState(typedArrayObtainStyledAttributes.getInt(7, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
        a();
    }

    private String getButtonStateDescription() {
        int i = this.I1;
        if (i == 1) {
            return getResources().getString(R.string.mtrl_checkbox_state_description_checked);
        }
        return i == 0 ? getResources().getString(R.string.mtrl_checkbox_state_description_unchecked) : getResources().getString(R.string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        ColorStateList colorStateList = this.g;
        if (colorStateList != null) {
            return colorStateList;
        }
        int iC = vbf.c(this, R.attr.colorControlActivated);
        int iC2 = vbf.c(this, R.attr.colorError);
        int iC3 = vbf.c(this, R.attr.colorSurface);
        int iC4 = vbf.c(this, R.attr.colorOnSurface);
        ColorStateList colorStateList2 = new ColorStateList(R1, new int[]{vbf.e(iC3, 1.0f, iC2), vbf.e(iC3, 1.0f, iC), vbf.e(iC3, 0.54f, iC4), vbf.e(iC3, 0.38f, iC4), vbf.e(iC3, 0.38f, iC4)});
        this.g = colorStateList2;
        return colorStateList2;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.F1;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    public final void a() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        d9 d9Var;
        Drawable drawableMutate = this.C1;
        ColorStateList colorStateList3 = this.F1;
        PorterDuff.Mode buttonTintMode = getButtonTintMode();
        if (drawableMutate == null) {
            drawableMutate = null;
        } else if (colorStateList3 != null) {
            drawableMutate = drawableMutate.mutate();
            if (buttonTintMode != null) {
                drawableMutate.setTintMode(buttonTintMode);
            }
        }
        this.C1 = drawableMutate;
        Drawable drawableMutate2 = this.D1;
        ColorStateList colorStateList4 = this.G1;
        PorterDuff.Mode mode = this.H1;
        if (drawableMutate2 == null) {
            drawableMutate2 = null;
        } else if (colorStateList4 != null) {
            drawableMutate2 = drawableMutate2.mutate();
            if (mode != null) {
                drawableMutate2.setTintMode(mode);
            }
        }
        this.D1 = drawableMutate2;
        if (this.E1) {
            rt rtVar = this.N1;
            if (rtVar != null) {
                ot otVar = rtVar.b;
                hr7 hr7Var = this.O1;
                if (hr7Var != null) {
                    Drawable drawable = rtVar.a;
                    if (drawable != null) {
                        AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                        wr wrVar = hr7Var.a;
                        if (wrVar == null) {
                            wrVar = new wr(hr7Var);
                            hr7Var.a = wrVar;
                        }
                        qt.c(animatedVectorDrawable, wrVar);
                    }
                    ArrayList arrayList = rtVar.e;
                    if (arrayList != null) {
                        arrayList.remove(hr7Var);
                        if (rtVar.e.size() == 0 && (d9Var = rtVar.d) != null) {
                            otVar.b.removeListener(d9Var);
                            rtVar.d = null;
                        }
                    }
                }
                if (hr7Var != null) {
                    Drawable drawable2 = rtVar.a;
                    if (drawable2 != null) {
                        AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) drawable2;
                        wr wrVar2 = hr7Var.a;
                        if (wrVar2 == null) {
                            wrVar2 = new wr(hr7Var);
                            hr7Var.a = wrVar2;
                        }
                        qt.b(animatedVectorDrawable2, wrVar2);
                    } else {
                        ArrayList arrayList2 = rtVar.e;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            rtVar.e = arrayList2;
                        }
                        if (!arrayList2.contains(hr7Var)) {
                            rtVar.e.add(hr7Var);
                            d9 d9Var2 = rtVar.d;
                            if (d9Var2 == null) {
                                d9Var2 = new d9(rtVar, 1);
                                rtVar.d = d9Var2;
                            }
                            otVar.b.addListener(d9Var2);
                        }
                    }
                }
            }
            Drawable drawable3 = this.C1;
            if ((drawable3 instanceof AnimatedStateListDrawable) && rtVar != null) {
                ((AnimatedStateListDrawable) drawable3).addTransition(R.id.checked, R.id.unchecked, rtVar, false);
                ((AnimatedStateListDrawable) this.C1).addTransition(R.id.indeterminate, R.id.unchecked, rtVar, false);
            }
        }
        Drawable drawable4 = this.C1;
        if (drawable4 != null && (colorStateList2 = this.F1) != null) {
            drawable4.setTintList(colorStateList2);
        }
        Drawable drawable5 = this.D1;
        if (drawable5 != null && (colorStateList = this.G1) != null) {
            drawable5.setTintList(colorStateList);
        }
        Drawable drawable6 = this.C1;
        Drawable drawable7 = this.D1;
        if (drawable6 == null) {
            drawable6 = drawable7;
        } else if (drawable7 != null) {
            int intrinsicWidth = drawable7.getIntrinsicWidth();
            if (intrinsicWidth == -1) {
                intrinsicWidth = drawable6.getIntrinsicWidth();
            }
            int intrinsicHeight = drawable7.getIntrinsicHeight();
            if (intrinsicHeight == -1) {
                intrinsicHeight = drawable6.getIntrinsicHeight();
            }
            if (intrinsicWidth > drawable6.getIntrinsicWidth() || intrinsicHeight > drawable6.getIntrinsicHeight()) {
                float f = intrinsicWidth / intrinsicHeight;
                if (f >= drawable6.getIntrinsicWidth() / drawable6.getIntrinsicHeight()) {
                    int intrinsicWidth2 = drawable6.getIntrinsicWidth();
                    intrinsicHeight = (int) (intrinsicWidth2 / f);
                    intrinsicWidth = intrinsicWidth2;
                } else {
                    intrinsicHeight = drawable6.getIntrinsicHeight();
                    intrinsicWidth = (int) (f * intrinsicHeight);
                }
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable6, drawable7});
            layerDrawable.setLayerSize(1, intrinsicWidth, intrinsicHeight);
            layerDrawable.setLayerGravity(1, 17);
            drawable6 = layerDrawable;
        }
        super.setButtonDrawable(drawable6);
        refreshDrawableState();
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.C1;
    }

    public Drawable getButtonIconDrawable() {
        return this.D1;
    }

    public ColorStateList getButtonIconTintList() {
        return this.G1;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.H1;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.F1;
    }

    public int getCheckedState() {
        return this.I1;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.B1;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.I1 == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.y1 && this.F1 == null && this.G1 == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrCopyOf;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, P1);
        }
        if (this.A1) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, Q1);
        }
        for (int i2 = 0; i2 < iArrOnCreateDrawableState.length; i2++) {
            int i3 = iArrOnCreateDrawableState[i2];
            if (i3 == 16842912) {
                iArrCopyOf = iArrOnCreateDrawableState;
            } else if (i3 == 0) {
                iArrCopyOf = (int[]) iArrOnCreateDrawableState.clone();
                iArrCopyOf[i2] = 16842912;
            }
            this.J1 = iArrCopyOf;
            return iArrOnCreateDrawableState;
        }
        iArrCopyOf = Arrays.copyOf(iArrOnCreateDrawableState, iArrOnCreateDrawableState.length + 1);
        iArrCopyOf[iArrOnCreateDrawableState.length] = 16842912;
        this.J1 = iArrCopyOf;
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable buttonDrawable;
        if (!this.z1 || !TextUtils.isEmpty(getText()) || (buttonDrawable = getButtonDrawable()) == null) {
            super.onDraw(canvas);
            return;
        }
        WeakHashMap weakHashMap = rsc.a;
        int width = ((getWidth() - buttonDrawable.getIntrinsicWidth()) / 2) * (getLayoutDirection() == 1 ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = buttonDrawable.getBounds();
            getBackground().setHotspotBounds(bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.A1) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.B1));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof MaterialCheckBox$SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        MaterialCheckBox$SavedState materialCheckBox$SavedState = (MaterialCheckBox$SavedState) parcelable;
        super.onRestoreInstanceState(materialCheckBox$SavedState.getSuperState());
        setCheckedState(materialCheckBox$SavedState.a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        MaterialCheckBox$SavedState materialCheckBox$SavedState = new MaterialCheckBox$SavedState(super.onSaveInstanceState());
        materialCheckBox$SavedState.a = getCheckedState();
        return materialCheckBox$SavedState;
    }

    @Override // defpackage.ow, android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(dmd.o(getContext(), i));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.D1 = drawable;
        a();
    }

    public void setButtonIconDrawableResource(int i) {
        setButtonIconDrawable(dmd.o(getContext(), i));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.G1 == colorStateList) {
            return;
        }
        this.G1 = colorStateList;
        a();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.H1 == mode) {
            return;
        }
        this.H1 = mode;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.F1 == colorStateList) {
            return;
        }
        this.F1 = colorStateList;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        a();
    }

    public void setCenterIfNoTextEnabled(boolean z) {
        this.z1 = z;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        setCheckedState(z ? 1 : 0);
    }

    public void setCheckedState(int i) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.I1 != i) {
            this.I1 = i;
            super.setChecked(i == 1);
            refreshDrawableState();
            if (Build.VERSION.SDK_INT >= 30 && this.L1 == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (this.K1) {
                return;
            }
            this.K1 = true;
            LinkedHashSet linkedHashSet = this.f;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw hh3.h(it);
                }
            }
            if (this.I1 != 2 && (onCheckedChangeListener = this.M1) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
            if (autofillManager != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.K1 = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.B1 = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i) {
        setErrorAccessibilityLabel(i != 0 ? getResources().getText(i) : null);
    }

    public void setErrorShown(boolean z) {
        if (this.A1 == z) {
            return;
        }
        this.A1 = z;
        refreshDrawableState();
        Iterator it = this.e.iterator();
        if (it.hasNext()) {
            throw hh3.h(it);
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.M1 = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.L1 = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else {
            if (Build.VERSION.SDK_INT < 30 || charSequence != null) {
                return;
            }
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.y1 = z;
        if (z) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // defpackage.ow, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.C1 = drawable;
        this.E1 = false;
        a();
    }
}
