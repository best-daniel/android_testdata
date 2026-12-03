package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f3b {
    public hkf a;
    public hkf b;
    public hkf c;
    public hkf d;
    public eh3 e;
    public eh3 f;
    public eh3 g;
    public eh3 h;
    public gj4 i;
    public gj4 j;
    public gj4 k;
    public gj4 l;

    public static ji0 a(Context context, AttributeSet attributeSet, int i, int i2) {
        d1 d1Var = new d1(0.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xi9.k, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, resourceId);
        if (resourceId2 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, resourceId2);
        }
        TypedArray typedArrayObtainStyledAttributes2 = contextThemeWrapper.obtainStyledAttributes(xi9.o);
        try {
            int i3 = typedArrayObtainStyledAttributes2.getInt(0, 0);
            int i4 = typedArrayObtainStyledAttributes2.getInt(3, i3);
            int i5 = typedArrayObtainStyledAttributes2.getInt(4, i3);
            int i6 = typedArrayObtainStyledAttributes2.getInt(2, i3);
            int i7 = typedArrayObtainStyledAttributes2.getInt(1, i3);
            eh3 eh3VarB = b(typedArrayObtainStyledAttributes2, 5, d1Var);
            eh3 eh3VarB2 = b(typedArrayObtainStyledAttributes2, 8, eh3VarB);
            eh3 eh3VarB3 = b(typedArrayObtainStyledAttributes2, 9, eh3VarB);
            eh3 eh3VarB4 = b(typedArrayObtainStyledAttributes2, 7, eh3VarB);
            eh3 eh3VarB5 = b(typedArrayObtainStyledAttributes2, 6, eh3VarB);
            ji0 ji0Var = new ji0();
            ji0Var.a = acf.c(i4);
            ji0Var.e = eh3VarB2;
            ji0Var.b = acf.c(i5);
            ji0Var.f = eh3VarB3;
            ji0Var.c = acf.c(i6);
            ji0Var.g = eh3VarB4;
            ji0Var.d = acf.c(i7);
            ji0Var.h = eh3VarB5;
            return ji0Var;
        } finally {
            typedArrayObtainStyledAttributes2.recycle();
        }
    }

    public static eh3 b(TypedArray typedArray, int i, eh3 eh3Var) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue != null) {
            int i2 = typedValuePeekValue.type;
            if (i2 == 5) {
                return new d1(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i2 == 6) {
                return new fq9(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return eh3Var;
    }

    public final boolean c(RectF rectF) {
        boolean z = this.l.getClass().equals(gj4.class) && this.j.getClass().equals(gj4.class) && this.i.getClass().equals(gj4.class) && this.k.getClass().equals(gj4.class);
        float fA = this.e.a(rectF);
        return z && ((this.f.a(rectF) > fA ? 1 : (this.f.a(rectF) == fA ? 0 : -1)) == 0 && (this.h.a(rectF) > fA ? 1 : (this.h.a(rectF) == fA ? 0 : -1)) == 0 && (this.g.a(rectF) > fA ? 1 : (this.g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.b instanceof r1a) && (this.a instanceof r1a) && (this.c instanceof r1a) && (this.d instanceof r1a));
    }

    public final ji0 d() {
        ji0 ji0Var = new ji0();
        ji0Var.a = this.a;
        ji0Var.b = this.b;
        ji0Var.c = this.c;
        ji0Var.d = this.d;
        ji0Var.e = this.e;
        ji0Var.f = this.f;
        ji0Var.g = this.g;
        ji0Var.h = this.h;
        ji0Var.i = this.i;
        ji0Var.j = this.j;
        ji0Var.k = this.k;
        ji0Var.l = this.l;
        return ji0Var;
    }
}
