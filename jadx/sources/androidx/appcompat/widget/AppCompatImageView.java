package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import defpackage.dd4;
import defpackage.dmd;
import defpackage.jn;
import defpackage.jt2;
import defpackage.o8c;
import defpackage.t6c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class AppCompatImageView extends ImageView {
    public final AppCompatBackgroundHelper a;
    public final jn b;
    public boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        o8c.a(context);
        this.c = false;
        t6c.a(getContext(), this);
        AppCompatBackgroundHelper appCompatBackgroundHelper = new AppCompatBackgroundHelper(this);
        this.a = appCompatBackgroundHelper;
        appCompatBackgroundHelper.d(attributeSet, i);
        jn jnVar = new jn(this);
        this.b = jnVar;
        jnVar.t(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.a();
        }
        jn jnVar = this.b;
        if (jnVar != null) {
            jnVar.f();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.a;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.a;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        jt2 jt2Var;
        jn jnVar = this.b;
        if (jnVar == null || (jt2Var = (jt2) jnVar.d) == null) {
            return null;
        }
        return (ColorStateList) jt2Var.d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        jt2 jt2Var;
        jn jnVar = this.b;
        if (jnVar == null || (jt2Var = (jt2) jnVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) jt2Var.e;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.b.c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.f(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        jn jnVar = this.b;
        if (jnVar != null) {
            jnVar.f();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        jn jnVar = this.b;
        if (jnVar != null && drawable != null && !this.c) {
            jnVar.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (jnVar != null) {
            jnVar.f();
            if (this.c) {
                return;
            }
            ImageView imageView = (ImageView) jnVar.c;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(jnVar.b);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        jn jnVar = this.b;
        if (jnVar != null) {
            ImageView imageView = (ImageView) jnVar.c;
            if (i != 0) {
                Drawable drawableO = dmd.o(imageView.getContext(), i);
                if (drawableO != null) {
                    dd4.a(drawableO);
                }
                imageView.setImageDrawable(drawableO);
            } else {
                imageView.setImageDrawable(null);
            }
            jnVar.f();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        jn jnVar = this.b;
        if (jnVar != null) {
            jnVar.f();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.i(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        jn jnVar = this.b;
        if (jnVar != null) {
            jt2 jt2Var = (jt2) jnVar.d;
            if (jt2Var == null) {
                jt2Var = new jt2(3);
                jnVar.d = jt2Var;
            }
            jt2Var.d = colorStateList;
            jt2Var.c = true;
            jnVar.f();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        jn jnVar = this.b;
        if (jnVar != null) {
            jt2 jt2Var = (jt2) jnVar.d;
            if (jt2Var == null) {
                jt2Var = new jt2(3);
                jnVar.d = jt2Var;
            }
            jt2Var.e = mode;
            jt2Var.b = true;
            jnVar.f();
        }
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppCompatImageView(Context context) {
        this(context, null);
    }
}
