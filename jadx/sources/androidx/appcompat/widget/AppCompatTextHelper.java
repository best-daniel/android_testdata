package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import defpackage.dd4;
import defpackage.g8a;
import defpackage.gy;
import defpackage.hj9;
import defpackage.hy;
import defpackage.iy;
import defpackage.jt2;
import defpackage.kx;
import defpackage.m6c;
import defpackage.osc;
import defpackage.oy;
import defpackage.pj1;
import defpackage.rsc;
import defpackage.ru9;
import defpackage.w0;
import defpackage.yaa;
import defpackage.z4;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class AppCompatTextHelper {
    public final TextView a;
    public jt2 b;
    public jt2 c;
    public jt2 d;
    public jt2 e;
    public jt2 f;
    public jt2 g;
    public jt2 h;
    public final oy i;
    public int j = 0;
    public int k = -1;
    public Typeface l;
    public boolean m;

    public AppCompatTextHelper(TextView textView) {
        this.a = textView;
        this.i = new oy(textView);
    }

    public static jt2 c(Context context, kx kxVar, int i) {
        ColorStateList colorStateListG;
        synchronized (kxVar) {
            colorStateListG = kxVar.a.g(context, i);
        }
        if (colorStateListG == null) {
            return null;
        }
        jt2 jt2Var = new jt2(3);
        jt2Var.c = true;
        jt2Var.d = colorStateListG;
        return jt2Var;
    }

    public final void a(Drawable drawable, jt2 jt2Var) {
        if (drawable == null || jt2Var == null) {
            return;
        }
        int[] drawableState = this.a.getDrawableState();
        PorterDuff.Mode mode = kx.b;
        ru9.i(drawable, jt2Var, drawableState);
    }

    public final void b() {
        jt2 jt2Var = this.b;
        TextView textView = this.a;
        if (jt2Var != null || this.c != null || this.d != null || this.e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.b);
            a(compoundDrawables[1], this.c);
            a(compoundDrawables[2], this.d);
            a(compoundDrawables[3], this.e);
        }
        if (this.f == null && this.g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f);
        a(compoundDrawablesRelative[2], this.g);
    }

    public final ColorStateList d() {
        jt2 jt2Var = this.h;
        if (jt2Var != null) {
            return (ColorStateList) jt2Var.d;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        jt2 jt2Var = this.h;
        if (jt2Var != null) {
            return (PorterDuff.Mode) jt2Var.e;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:252:0x0451 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:253:0x0453  */
    /* JADX WARN: Code duplicated, block: B:254:0x0457  */
    /* JADX WARN: Code duplicated, block: B:257:0x045d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:258:0x045f  */
    /* JADX WARN: Code duplicated, block: B:260:0x046d  */
    /* JADX WARN: Code duplicated, block: B:261:0x0470  */
    /* JADX WARN: Code duplicated, block: B:264:0x0478  */
    /* JADX WARN: Code duplicated, block: B:265:0x0489  */
    /* JADX WARN: Code duplicated, block: B:269:0x0491 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:270:0x0493  */
    /* JADX WARN: Code duplicated, block: B:272:0x0498  */
    /* JADX WARN: Code duplicated, block: B:274:0x049e  */
    /* JADX WARN: Code duplicated, block: B:276:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:280:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void f(AttributeSet attributeSet, int i) {
        boolean z;
        boolean z2;
        String string;
        String string2;
        int i2;
        float dimensionPixelSize;
        int i3;
        Paint.FontMetricsInt fontMetricsInt;
        int i4;
        ColorStateList colorStateList;
        int resourceId;
        int resourceId2;
        TextView textView = this.a;
        Context context = textView.getContext();
        kx kxVarA = kx.a();
        int[] iArr = hj9.h;
        yaa yaaVarY = yaa.y(context, attributeSet, iArr, i);
        Context context2 = textView.getContext();
        TypedArray typedArray = (TypedArray) yaaVarY.c;
        WeakHashMap weakHashMap = rsc.a;
        osc.b(textView, context2, iArr, attributeSet, typedArray, i, 0);
        TypedArray typedArray2 = (TypedArray) yaaVarY.c;
        int resourceId3 = typedArray2.getResourceId(0, -1);
        if (typedArray2.hasValue(3)) {
            this.b = c(context, kxVarA, typedArray2.getResourceId(3, 0));
        }
        if (typedArray2.hasValue(1)) {
            this.c = c(context, kxVarA, typedArray2.getResourceId(1, 0));
        }
        if (typedArray2.hasValue(4)) {
            this.d = c(context, kxVarA, typedArray2.getResourceId(4, 0));
        }
        if (typedArray2.hasValue(2)) {
            this.e = c(context, kxVarA, typedArray2.getResourceId(2, 0));
        }
        if (typedArray2.hasValue(5)) {
            this.f = c(context, kxVarA, typedArray2.getResourceId(5, 0));
        }
        if (typedArray2.hasValue(6)) {
            this.g = c(context, kxVarA, typedArray2.getResourceId(6, 0));
        }
        yaaVarY.C();
        boolean z3 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = hj9.v;
        int i5 = 13;
        if (resourceId3 != -1) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId3, iArr2);
            yaa yaaVar = new yaa(context, typedArrayObtainStyledAttributes, i5);
            if (z3 || !typedArrayObtainStyledAttributes.hasValue(14)) {
                z = false;
                z2 = false;
            } else {
                z2 = typedArrayObtainStyledAttributes.getBoolean(14, false);
                z = true;
            }
            j(context, yaaVar);
            string2 = typedArrayObtainStyledAttributes.hasValue(15) ? typedArrayObtainStyledAttributes.getString(15) : null;
            string = typedArrayObtainStyledAttributes.hasValue(13) ? typedArrayObtainStyledAttributes.getString(13) : null;
            yaaVar.C();
        } else {
            z = false;
            z2 = false;
            string = null;
            string2 = null;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
        yaa yaaVar2 = new yaa(context, typedArrayObtainStyledAttributes2, i5);
        if (!z3 && typedArrayObtainStyledAttributes2.hasValue(14)) {
            z2 = typedArrayObtainStyledAttributes2.getBoolean(14, false);
            z = true;
        }
        boolean z4 = z2;
        if (typedArrayObtainStyledAttributes2.hasValue(15)) {
            string2 = typedArrayObtainStyledAttributes2.getString(15);
        }
        if (typedArrayObtainStyledAttributes2.hasValue(13)) {
            string = typedArrayObtainStyledAttributes2.getString(13);
        }
        if (typedArrayObtainStyledAttributes2.hasValue(0) && typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        j(context, yaaVar2);
        yaaVar2.C();
        if (!z3 && z) {
            textView.setAllCaps(z4);
        }
        Typeface typeface = this.l;
        if (typeface != null) {
            if (this.k == -1) {
                textView.setTypeface(typeface, this.j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (string != null) {
            hy.d(textView, string);
        }
        if (string2 != null) {
            gy.b(textView, gy.a(string2));
        }
        oy oyVar = this.i;
        Context context3 = oyVar.h;
        int[] iArr3 = hj9.i;
        TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, iArr3, i, 0);
        TextView textView2 = oyVar.g;
        osc.b(textView2, textView2.getContext(), iArr3, attributeSet, typedArrayObtainStyledAttributes3, i, 0);
        if (typedArrayObtainStyledAttributes3.hasValue(5)) {
            oyVar.a = typedArrayObtainStyledAttributes3.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes3.hasValue(4) ? typedArrayObtainStyledAttributes3.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes3.hasValue(2) ? typedArrayObtainStyledAttributes3.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes3.hasValue(1) ? typedArrayObtainStyledAttributes3.getDimension(1, -1.0f) : -1.0f;
        if (!typedArrayObtainStyledAttributes3.hasValue(3) || (resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(3, 0)) <= 0) {
            i2 = 0;
        } else {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                i2 = 0;
                for (int i6 = 0; i6 < length; i6++) {
                    iArr4[i6] = typedArrayObtainTypedArray.getDimensionPixelSize(i6, -1);
                }
                int[] iArrA = oy.a(iArr4);
                oyVar.e = iArrA;
                int length2 = iArrA.length;
                boolean z5 = length2 > 0;
                oyVar.f = z5;
                if (z5) {
                    oyVar.a = 1;
                    oyVar.c = iArrA[0];
                    oyVar.d = iArrA[length2 - 1];
                    oyVar.b = -1.0f;
                }
            } else {
                i2 = 0;
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes3.recycle();
        if (!oyVar.b()) {
            oyVar.a = i2;
        } else if (oyVar.a == 1) {
            if (!oyVar.f) {
                DisplayMetrics displayMetrics = context3.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                float f = dimension3;
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                if (dimension2 <= 0.0f) {
                    throw new IllegalArgumentException("Minimum auto-size text size (" + dimension2 + "px) is less or equal to (0px)");
                }
                if (f <= dimension2) {
                    throw new IllegalArgumentException("Maximum auto-size text size (" + f + "px) is less or equal to minimum auto-size text size (" + dimension2 + "px)");
                }
                if (dimension <= 0.0f) {
                    throw new IllegalArgumentException("The auto-size step granularity (" + dimension + "px) is less or equal to (0px)");
                }
                oyVar.a = 1;
                oyVar.c = dimension2;
                oyVar.d = f;
                oyVar.b = dimension;
                oyVar.f = i2;
            }
            if (oyVar.b() && oyVar.a == 1 && (!oyVar.f || oyVar.e.length == 0)) {
                int iFloor = ((int) Math.floor((oyVar.d - oyVar.c) / oyVar.b)) + 1;
                int[] iArr5 = new int[iFloor];
                for (int i7 = 0; i7 < iFloor; i7++) {
                    iArr5[i7] = Math.round((i7 * oyVar.b) + oyVar.c);
                }
                oyVar.e = oy.a(iArr5);
            }
        }
        if (oyVar.a != 0) {
            int[] iArr6 = oyVar.e;
            if (iArr6.length > 0) {
                if (hy.a(textView) != -1.0f) {
                    hy.b(textView, Math.round(oyVar.c), Math.round(oyVar.d), Math.round(oyVar.b), 0);
                } else {
                    hy.c(textView, iArr6, 0);
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr3);
        int resourceId4 = typedArrayObtainStyledAttributes4.getResourceId(8, -1);
        Drawable drawableB = resourceId4 != -1 ? kxVarA.b(context, resourceId4) : null;
        int resourceId5 = typedArrayObtainStyledAttributes4.getResourceId(13, -1);
        Drawable drawableB2 = resourceId5 != -1 ? kxVarA.b(context, resourceId5) : null;
        int resourceId6 = typedArrayObtainStyledAttributes4.getResourceId(9, -1);
        Drawable drawableB3 = resourceId6 != -1 ? kxVarA.b(context, resourceId6) : null;
        int resourceId7 = typedArrayObtainStyledAttributes4.getResourceId(6, -1);
        Drawable drawableB4 = resourceId7 != -1 ? kxVarA.b(context, resourceId7) : null;
        int resourceId8 = typedArrayObtainStyledAttributes4.getResourceId(10, -1);
        Drawable drawableB5 = resourceId8 != -1 ? kxVarA.b(context, resourceId8) : null;
        int resourceId9 = typedArrayObtainStyledAttributes4.getResourceId(7, -1);
        Drawable drawableB6 = resourceId9 != -1 ? kxVarA.b(context, resourceId9) : null;
        if (drawableB5 != null || drawableB6 != null) {
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            if (drawableB5 == null) {
                drawableB5 = compoundDrawablesRelative[0];
            }
            if (drawableB2 == null) {
                drawableB2 = compoundDrawablesRelative[1];
            }
            if (drawableB6 == null) {
                drawableB6 = compoundDrawablesRelative[2];
            }
            if (drawableB4 == null) {
                drawableB4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableB5, drawableB2, drawableB6, drawableB4);
        } else if (drawableB != null || drawableB2 != null || drawableB3 != null || drawableB4 != null) {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative2[0];
            if (drawable == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawableB == null) {
                    drawableB = compoundDrawables[0];
                }
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawables[1];
                }
                if (drawableB3 == null) {
                    drawableB3 = compoundDrawables[2];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawableB, drawableB2, drawableB3, drawableB4);
            } else {
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawablesRelative2[1];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawablesRelative2[3];
                }
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawableB2, compoundDrawablesRelative2[2], drawableB4);
            }
        }
        if (typedArrayObtainStyledAttributes4.hasValue(11)) {
            if (!typedArrayObtainStyledAttributes4.hasValue(11) || (resourceId = typedArrayObtainStyledAttributes4.getResourceId(11, 0)) == 0 || (colorStateList = pj1.i(context, resourceId)) == null) {
                colorStateList = typedArrayObtainStyledAttributes4.getColorStateList(11);
            }
            textView.setCompoundDrawableTintList(colorStateList);
        }
        if (typedArrayObtainStyledAttributes4.hasValue(12)) {
            textView.setCompoundDrawableTintMode(dd4.b(typedArrayObtainStyledAttributes4.getInt(12, -1), null));
        }
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(15, -1);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(18, -1);
        if (typedArrayObtainStyledAttributes4.hasValue(19)) {
            TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes4.peekValue(19);
            if (typedValuePeekValue == null || typedValuePeekValue.type != 5) {
                dimensionPixelSize = typedArrayObtainStyledAttributes4.getDimensionPixelSize(19, -1);
            } else {
                int i8 = typedValuePeekValue.data;
                i3 = i8 & 15;
                dimensionPixelSize = TypedValue.complexToFloat(i8);
            }
            typedArrayObtainStyledAttributes4.recycle();
            if (dimensionPixelSize2 != -1) {
                if (dimensionPixelSize2 >= 0) {
                    g8a.b();
                    return;
                }
                textView.setFirstBaselineToTopHeight(dimensionPixelSize2);
            }
            if (dimensionPixelSize3 != -1) {
                if (dimensionPixelSize3 >= 0) {
                    g8a.b();
                    return;
                }
                fontMetricsInt = textView.getPaint().getFontMetricsInt();
                if (textView.getIncludeFontPadding()) {
                    i4 = fontMetricsInt.bottom;
                } else {
                    i4 = fontMetricsInt.descent;
                }
                if (dimensionPixelSize3 > Math.abs(i4)) {
                    textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), dimensionPixelSize3 - i4);
                }
            }
            if (dimensionPixelSize != -1.0f) {
                if (i3 == -1) {
                    m6c.a(textView, (int) dimensionPixelSize);
                } else if (Build.VERSION.SDK_INT >= 34) {
                    z4.o(textView, i3, dimensionPixelSize);
                } else {
                    m6c.a(textView, Math.round(TypedValue.applyDimension(i3, dimensionPixelSize, textView.getResources().getDisplayMetrics())));
                }
            }
        }
        dimensionPixelSize = -1.0f;
        i3 = -1;
        typedArrayObtainStyledAttributes4.recycle();
        if (dimensionPixelSize2 != -1) {
            if (dimensionPixelSize2 >= 0) {
                g8a.b();
                return;
            }
            textView.setFirstBaselineToTopHeight(dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != -1) {
            if (dimensionPixelSize3 >= 0) {
                g8a.b();
                return;
            }
            fontMetricsInt = textView.getPaint().getFontMetricsInt();
            if (textView.getIncludeFontPadding()) {
                i4 = fontMetricsInt.bottom;
            } else {
                i4 = fontMetricsInt.descent;
            }
            if (dimensionPixelSize3 > Math.abs(i4)) {
                textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), dimensionPixelSize3 - i4);
            }
        }
        if (dimensionPixelSize != -1.0f) {
            if (i3 == -1) {
                m6c.a(textView, (int) dimensionPixelSize);
            } else if (Build.VERSION.SDK_INT >= 34) {
                z4.o(textView, i3, dimensionPixelSize);
            } else {
                m6c.a(textView, Math.round(TypedValue.applyDimension(i3, dimensionPixelSize, textView.getResources().getDisplayMetrics())));
            }
        }
    }

    public final void g(Context context, int i) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, hj9.v);
        yaa yaaVar = new yaa(context, typedArrayObtainStyledAttributes, 13);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        TextView textView = this.a;
        if (zHasValue) {
            textView.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(14, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(0) && typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        j(context, yaaVar);
        if (typedArrayObtainStyledAttributes.hasValue(13) && (string = typedArrayObtainStyledAttributes.getString(13)) != null) {
            hy.d(textView, string);
        }
        yaaVar.C();
        Typeface typeface = this.l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.j);
        }
    }

    public final void h(ColorStateList colorStateList) {
        jt2 jt2Var = this.h;
        if (jt2Var == null) {
            jt2Var = new jt2(3);
            this.h = jt2Var;
        }
        jt2 jt2Var2 = jt2Var;
        jt2Var.d = colorStateList;
        jt2Var.c = colorStateList != null;
        this.b = jt2Var2;
        this.c = jt2Var2;
        this.d = jt2Var2;
        this.e = jt2Var2;
        this.f = jt2Var2;
        this.g = jt2Var2;
    }

    public final void i(PorterDuff.Mode mode) {
        jt2 jt2Var = this.h;
        if (jt2Var == null) {
            jt2Var = new jt2(3);
            this.h = jt2Var;
        }
        jt2 jt2Var2 = jt2Var;
        jt2Var.e = mode;
        jt2Var.b = mode != null;
        this.b = jt2Var2;
        this.c = jt2Var2;
        this.d = jt2Var2;
        this.e = jt2Var2;
        this.f = jt2Var2;
        this.g = jt2Var2;
    }

    public final void j(Context context, yaa yaaVar) {
        String string;
        int i = this.j;
        TypedArray typedArray = (TypedArray) yaaVar.c;
        this.j = typedArray.getInt(2, i);
        int i2 = typedArray.getInt(11, -1);
        this.k = i2;
        if (i2 != -1) {
            this.j &= 2;
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.m = false;
                int i3 = typedArray.getInt(1, 1);
                if (i3 == 1) {
                    this.l = Typeface.SANS_SERIF;
                    return;
                } else if (i3 == 2) {
                    this.l = Typeface.SERIF;
                    return;
                } else {
                    if (i3 != 3) {
                        return;
                    }
                    this.l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.l = null;
        int i4 = typedArray.hasValue(12) ? 12 : 10;
        int i5 = this.k;
        int i6 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceQ = yaaVar.q(i4, this.j, new w0(this, i5, i6, new WeakReference(this.a)));
                if (typefaceQ != null) {
                    if (this.k != -1) {
                        this.l = iy.a(Typeface.create(typefaceQ, 0), this.k, (this.j & 2) != 0);
                    } else {
                        this.l = typefaceQ;
                    }
                }
                this.m = this.l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.l != null || (string = typedArray.getString(i4)) == null) {
            return;
        }
        if (this.k != -1) {
            this.l = iy.a(Typeface.create(string, 0), this.k, (this.j & 2) != 0);
        } else {
            this.l = Typeface.create(string, this.j);
        }
    }
}
