package com.google.android.material.theme;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.checkbox.b;
import com.pickle.client.R;
import defpackage.fof;
import defpackage.ir7;
import defpackage.lw;
import defpackage.mw;
import defpackage.nr7;
import defpackage.ow;
import defpackage.qx;
import defpackage.ry;
import defpackage.sbf;
import defpackage.w8f;
import defpackage.xbf;
import defpackage.xi9;
import defpackage.yq7;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class MaterialComponentsViewInflater extends ry {
    @Override // defpackage.ry
    public final lw a(Context context, AttributeSet attributeSet) {
        return new yq7(context, attributeSet);
    }

    @Override // defpackage.ry
    public final mw b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // defpackage.ry
    public final ow c(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // defpackage.ry
    public final qx d(Context context, AttributeSet attributeSet) {
        ir7 ir7Var = new ir7(w8f.h(context, attributeSet, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet);
        Context context2 = ir7Var.getContext();
        fof.a(context2, attributeSet, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton);
        int[] iArr = xi9.j;
        fof.b(context2, attributeSet, iArr, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            ir7Var.setButtonTintList(xbf.f(context2, typedArrayObtainStyledAttributes, 0));
        }
        ir7Var.f = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        return ir7Var;
    }

    @Override // defpackage.ry
    public final AppCompatTextView e(Context context, AttributeSet attributeSet) {
        nr7 nr7Var = new nr7(w8f.h(context, attributeSet, android.R.attr.textViewStyle, 0), attributeSet, android.R.attr.textViewStyle);
        Context context2 = nr7Var.getContext();
        if (sbf.c(context2, R.attr.textAppearanceLineHeightEnabled, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = xi9.m;
            TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
            int iD = nr7.d(context2, typedArrayObtainStyledAttributes, 1, 2);
            typedArrayObtainStyledAttributes.recycle();
            if (iD == -1) {
                TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
                int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
                typedArrayObtainStyledAttributes2.recycle();
                if (resourceId != -1) {
                    TypedArray typedArrayObtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, xi9.l);
                    int iD2 = nr7.d(nr7Var.getContext(), typedArrayObtainStyledAttributes3, 1, 2);
                    typedArrayObtainStyledAttributes3.recycle();
                    if (iD2 >= 0) {
                        nr7Var.setLineHeight(iD2);
                    }
                }
            }
        }
        return nr7Var;
    }
}
