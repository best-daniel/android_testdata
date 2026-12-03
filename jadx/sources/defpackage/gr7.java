package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.button.MaterialButton;
import com.pickle.client.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gr7 {
    public final MaterialButton a;
    public f3b b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public PorterDuff.Mode i;
    public ColorStateList j;
    public ColorStateList k;
    public ColorStateList l;
    public kr7 m;
    public boolean q;
    public RippleDrawable s;
    public int t;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public boolean r = true;

    public gr7(MaterialButton materialButton, f3b f3bVar) {
        this.a = materialButton;
        this.b = f3bVar;
    }

    public final v3b a() {
        RippleDrawable rippleDrawable = this.s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        int numberOfLayers = this.s.getNumberOfLayers();
        RippleDrawable rippleDrawable2 = this.s;
        return numberOfLayers > 2 ? (v3b) rippleDrawable2.getDrawable(2) : (v3b) rippleDrawable2.getDrawable(1);
    }

    public final kr7 b(boolean z) {
        RippleDrawable rippleDrawable = this.s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (kr7) ((LayerDrawable) ((InsetDrawable) this.s.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0);
    }

    public final void c(f3b f3bVar) {
        this.b = f3bVar;
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(f3bVar);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(f3bVar);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(f3bVar);
        }
    }

    public final void d(int i, int i2) {
        WeakHashMap weakHashMap = rsc.a;
        MaterialButton materialButton = this.a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i3 = this.e;
        int i4 = this.f;
        this.f = i2;
        this.e = i;
        if (!this.o) {
            e();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i) - i3, paddingEnd, (paddingBottom + i2) - i4);
    }

    public final void e() {
        kr7 kr7Var = new kr7(this.b);
        MaterialButton materialButton = this.a;
        kr7Var.e(materialButton.getContext());
        kr7Var.setTintList(this.j);
        PorterDuff.Mode mode = this.i;
        if (mode != null) {
            kr7Var.setTintMode(mode);
        }
        float f = this.h;
        ColorStateList colorStateList = this.k;
        kr7Var.a.j = f;
        kr7Var.invalidateSelf();
        jr7 jr7Var = kr7Var.a;
        if (jr7Var.d != colorStateList) {
            jr7Var.d = colorStateList;
            kr7Var.onStateChange(kr7Var.getState());
        }
        kr7 kr7Var2 = new kr7(this.b);
        kr7Var2.setTint(0);
        float f2 = this.h;
        int iC = this.n ? vbf.c(materialButton, R.attr.colorSurface) : 0;
        kr7Var2.a.j = f2;
        kr7Var2.invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iC);
        jr7 jr7Var2 = kr7Var2.a;
        if (jr7Var2.d != colorStateListValueOf) {
            jr7Var2.d = colorStateListValueOf;
            kr7Var2.onStateChange(kr7Var2.getState());
        }
        kr7 kr7Var3 = new kr7(this.b);
        this.m = kr7Var3;
        kr7Var3.setTint(-1);
        ColorStateList colorStateListValueOf2 = this.l;
        if (colorStateListValueOf2 == null) {
            colorStateListValueOf2 = ColorStateList.valueOf(0);
        }
        RippleDrawable rippleDrawable = new RippleDrawable(colorStateListValueOf2, new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{kr7Var2, kr7Var}), this.c, this.e, this.d, this.f), this.m);
        this.s = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        kr7 kr7VarB = b(false);
        if (kr7VarB != null) {
            kr7VarB.f(this.t);
            kr7VarB.setState(materialButton.getDrawableState());
        }
    }

    public final void f() {
        kr7 kr7VarB = b(false);
        kr7 kr7VarB2 = b(true);
        if (kr7VarB != null) {
            float f = this.h;
            ColorStateList colorStateList = this.k;
            kr7VarB.a.j = f;
            kr7VarB.invalidateSelf();
            jr7 jr7Var = kr7VarB.a;
            if (jr7Var.d != colorStateList) {
                jr7Var.d = colorStateList;
                kr7VarB.onStateChange(kr7VarB.getState());
            }
            if (kr7VarB2 != null) {
                float f2 = this.h;
                int iC = this.n ? vbf.c(this.a, R.attr.colorSurface) : 0;
                kr7VarB2.a.j = f2;
                kr7VarB2.invalidateSelf();
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(iC);
                jr7 jr7Var2 = kr7VarB2.a;
                if (jr7Var2.d != colorStateListValueOf) {
                    jr7Var2.d = colorStateListValueOf;
                    kr7VarB2.onStateChange(kr7VarB2.getState());
                }
            }
        }
    }
}
