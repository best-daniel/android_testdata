package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.Size;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c99 {
    public Size a;
    public final FrameLayout b;
    public final x89 c;
    public boolean d = false;

    public c99(FrameLayout frameLayout, x89 x89Var) {
        this.b = frameLayout;
        this.c = x89Var;
    }

    public abstract View a();

    public abstract Bitmap b();

    public abstract void c();

    public abstract void d();

    public abstract void e(ktb ktbVar, ev3 ev3Var);

    public final void f() {
        View viewA = a();
        if (viewA == null || !this.d) {
            return;
        }
        FrameLayout frameLayout = this.b;
        Size size = new Size(frameLayout.getWidth(), frameLayout.getHeight());
        int layoutDirection = frameLayout.getLayoutDirection();
        x89 x89Var = this.c;
        x89Var.getClass();
        if (size.getHeight() == 0 || size.getWidth() == 0) {
            s9f.r("PreviewTransform", "Transform not applied due to PreviewView size: " + size);
            return;
        }
        if (x89Var.f()) {
            if (viewA instanceof TextureView) {
                ((TextureView) viewA).setTransform(x89Var.d());
            } else {
                Display display = viewA.getDisplay();
                boolean z = false;
                boolean z2 = (!x89Var.g || display == null || display.getRotation() == x89Var.e) ? false : true;
                boolean z3 = x89Var.g;
                if (!z3) {
                    if ((!z3 ? x89Var.c : -a2f.j(x89Var.e)) != 0) {
                        z = true;
                    }
                }
                if (z2 || z) {
                    s9f.i("PreviewTransform", "Custom rotation not supported with SurfaceView/PERFORMANCE mode.");
                }
            }
            RectF rectFE = x89Var.e(layoutDirection, size);
            viewA.setPivotX(0.0f);
            viewA.setPivotY(0.0f);
            viewA.setScaleX(rectFE.width() / x89Var.a.getWidth());
            viewA.setScaleY(rectFE.height() / x89Var.a.getHeight());
            viewA.setTranslationX(rectFE.left - viewA.getLeft());
            viewA.setTranslationY(rectFE.top - viewA.getTop());
        }
    }

    public abstract n67 g();
}
