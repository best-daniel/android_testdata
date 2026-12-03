package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import defpackage.dd4;
import defpackage.hj9;
import defpackage.jt2;
import defpackage.kx;
import defpackage.osc;
import defpackage.rsc;
import defpackage.ru9;
import defpackage.yaa;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class AppCompatBackgroundHelper {
    public final View a;
    public jt2 d;
    public jt2 e;
    public jt2 f;
    public int c = -1;
    public final kx b = kx.a();

    public AppCompatBackgroundHelper(View view) {
        this.a = view;
    }

    public final void a() {
        View view = this.a;
        Drawable background = view.getBackground();
        if (background != null) {
            if (this.d != null) {
                jt2 jt2Var = this.f;
                if (jt2Var == null) {
                    jt2Var = new jt2(3);
                    this.f = jt2Var;
                }
                jt2Var.d = null;
                jt2Var.c = false;
                jt2Var.e = null;
                jt2Var.b = false;
                WeakHashMap weakHashMap = rsc.a;
                ColorStateList backgroundTintList = view.getBackgroundTintList();
                if (backgroundTintList != null) {
                    jt2Var.c = true;
                    jt2Var.d = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = view.getBackgroundTintMode();
                if (backgroundTintMode != null) {
                    jt2Var.b = true;
                    jt2Var.e = backgroundTintMode;
                }
                if (jt2Var.c || jt2Var.b) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = kx.b;
                    ru9.i(background, jt2Var, drawableState);
                    return;
                }
            }
            jt2 jt2Var2 = this.e;
            if (jt2Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = kx.b;
                ru9.i(background, jt2Var2, drawableState2);
            } else {
                jt2 jt2Var3 = this.d;
                if (jt2Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = kx.b;
                    ru9.i(background, jt2Var3, drawableState3);
                }
            }
        }
    }

    public final ColorStateList b() {
        jt2 jt2Var = this.e;
        if (jt2Var != null) {
            return (ColorStateList) jt2Var.d;
        }
        return null;
    }

    public final PorterDuff.Mode c() {
        jt2 jt2Var = this.e;
        if (jt2Var != null) {
            return (PorterDuff.Mode) jt2Var.e;
        }
        return null;
    }

    public final void d(AttributeSet attributeSet, int i) {
        ColorStateList colorStateListG;
        View view = this.a;
        Context context = view.getContext();
        int[] iArr = hj9.y;
        yaa yaaVarY = yaa.y(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) yaaVarY.c;
        View view2 = this.a;
        Context context2 = view2.getContext();
        TypedArray typedArray2 = (TypedArray) yaaVarY.c;
        WeakHashMap weakHashMap = rsc.a;
        osc.b(view2, context2, iArr, attributeSet, typedArray2, i, 0);
        try {
            if (typedArray.hasValue(0)) {
                this.c = typedArray.getResourceId(0, -1);
                kx kxVar = this.b;
                Context context3 = view.getContext();
                int i2 = this.c;
                synchronized (kxVar) {
                    colorStateListG = kxVar.a.g(context3, i2);
                }
                if (colorStateListG != null) {
                    g(colorStateListG);
                }
            }
            if (typedArray.hasValue(1)) {
                view.setBackgroundTintList(yaaVarY.n(1));
            }
            if (typedArray.hasValue(2)) {
                view.setBackgroundTintMode(dd4.b(typedArray.getInt(2, -1), null));
            }
            yaaVarY.C();
        } catch (Throwable th) {
            yaaVarY.C();
            throw th;
        }
    }

    public final void e() {
        this.c = -1;
        g(null);
        a();
    }

    public final void f(int i) {
        ColorStateList colorStateListG;
        this.c = i;
        kx kxVar = this.b;
        if (kxVar != null) {
            Context context = this.a.getContext();
            synchronized (kxVar) {
                colorStateListG = kxVar.a.g(context, i);
            }
        } else {
            colorStateListG = null;
        }
        g(colorStateListG);
        a();
    }

    public final void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            jt2 jt2Var = this.d;
            if (jt2Var == null) {
                jt2Var = new jt2(3);
                this.d = jt2Var;
            }
            jt2Var.d = colorStateList;
            jt2Var.c = true;
        } else {
            this.d = null;
        }
        a();
    }

    public final void h(ColorStateList colorStateList) {
        jt2 jt2Var = this.e;
        if (jt2Var == null) {
            jt2Var = new jt2(3);
            this.e = jt2Var;
        }
        jt2Var.d = colorStateList;
        jt2Var.c = true;
        a();
    }

    public final void i(PorterDuff.Mode mode) {
        jt2 jt2Var = this.e;
        if (jt2Var == null) {
            jt2Var = new jt2(3);
            this.e = jt2Var;
        }
        jt2Var.e = mode;
        jt2Var.b = true;
        a();
    }
}
