package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Insets;
import android.os.CancellationSignal;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimationController;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ct6 {
    public static WeakReference j;
    public final View a;
    public ws6 b;
    public ma5 c;
    public CancellationSignal d;
    public WindowInsetsAnimationController e;
    public ValueAnimator f;
    public boolean g;
    public float h;
    public float i;

    public ct6(View view) {
        view.getClass();
        this.a = view;
        this.c = new vn6(3);
    }

    public final void a() {
        ws6 ws6Var;
        boolean z = this.e != null;
        this.e = null;
        this.d = null;
        WeakReference weakReference = j;
        if ((weakReference != null ? (ct6) weakReference.get() : null) == this) {
            j = null;
        }
        ValueAnimator valueAnimator = this.f;
        this.f = null;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z || (ws6Var = this.b) == null) {
            return;
        }
        View view = this.a;
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        double dDoubleValue = 0.0d;
        if (rootWindowInsets != null && rootWindowInsets.isVisible(WindowInsets.Type.ime())) {
            dDoubleValue = ((double) rootWindowInsets.getInsets(WindowInsets.Type.ime()).bottom) / ((double) view.getResources().getDisplayMetrics().density);
        }
        ws6Var.j = false;
        ws6Var.l = dDoubleValue;
        Double d = ws6Var.k;
        if (d != null) {
            dDoubleValue = d.doubleValue();
        }
        ws6Var.f(dDoubleValue);
    }

    public final void b() {
        final WindowInsetsAnimationController windowInsetsAnimationController = this.e;
        if (windowInsetsAnimationController != null && this.f == null) {
            if (!windowInsetsAnimationController.isReady()) {
                a();
                return;
            }
            float f = windowInsetsAnimationController.getShownStateInsets().bottom;
            final float f2 = windowInsetsAnimationController.getHiddenStateInsets().bottom;
            boolean z = this.i > ((float) (windowInsetsAnimationController.getShownStateInsets().bottom + windowInsetsAnimationController.getHiddenStateInsets().bottom)) / 2.0f;
            final float f3 = z ? f : f2;
            final float f4 = this.i;
            float f5 = f - f2;
            final float f6 = f5 < 1.0f ? 1.0f : f5;
            final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(pj1.e((long) ((Math.abs(f3 - f4) * 285.0f) / f6), 100L, 285L));
            valueAnimatorOfFloat.setInterpolator(xs6.a);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zs6
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    WindowInsetsAnimationController windowInsetsAnimationController2 = windowInsetsAnimationController;
                    valueAnimator.getClass();
                    ct6 ct6Var = this.a;
                    if (ct6Var.f != valueAnimatorOfFloat) {
                        return;
                    }
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    float f7 = f3;
                    float f8 = f4;
                    float fC = hh3.c(f7, f8, animatedFraction, f8);
                    ct6Var.i = fC;
                    if (windowInsetsAnimationController2.isReady()) {
                        windowInsetsAnimationController2.setInsetsAndAlpha(Insets.of(0, 0, 0, qr7.o(fC)), 1.0f, (fC - f2) / f6);
                    }
                    ws6 ws6Var = ct6Var.b;
                    if (ws6Var != null) {
                        double d = ((double) fC) / ((double) ct6Var.a.getResources().getDisplayMetrics().density);
                        ((tbb) ws6Var.e).setValue(Double.valueOf(d));
                        tbb tbbVar = (tbb) ws6Var.c;
                        ys6 ys6Var = (ys6) tbbVar.getValue();
                        if (ys6Var == null) {
                            return;
                        }
                        tbbVar.setValue(new ys6(ys6Var.a, ys6Var.b, animatedFraction));
                    }
                }
            });
            valueAnimatorOfFloat.addListener(new at6(this, valueAnimatorOfFloat, windowInsetsAnimationController, z));
            ws6 ws6Var = this.b;
            if (ws6Var != null && !z) {
                ws6Var.b(0.0d);
            }
            this.f = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
        }
    }

    public final void c(WindowInsetsAnimationController windowInsetsAnimationController) {
        if (windowInsetsAnimationController.isReady()) {
            float f = windowInsetsAnimationController.getShownStateInsets().bottom;
            float f2 = windowInsetsAnimationController.getHiddenStateInsets().bottom;
            if (f <= f2) {
                return;
            }
            float fC = pj1.c(this.h, f2, f);
            this.i = fC;
            windowInsetsAnimationController.setInsetsAndAlpha(Insets.of(0, 0, 0, qr7.o(fC)), 1.0f, (fC - f2) / (f - f2));
            ws6 ws6Var = this.b;
            if (ws6Var != null) {
                ((tbb) ws6Var.e).setValue(Double.valueOf(((double) fC) / ((double) this.a.getResources().getDisplayMetrics().density)));
            }
        }
    }
}
