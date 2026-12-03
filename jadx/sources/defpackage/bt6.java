package defpackage;

import android.animation.ValueAnimator;
import android.os.CancellationSignal;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsAnimationController;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bt6 implements WindowInsetsAnimationControlListener {
    public final /* synthetic */ ct6 a;
    public final /* synthetic */ CancellationSignal b;

    public bt6(ct6 ct6Var, CancellationSignal cancellationSignal) {
        this.a = ct6Var;
        this.b = cancellationSignal;
    }

    public final void onCancelled(WindowInsetsAnimationController windowInsetsAnimationController) {
        ct6 ct6Var = this.a;
        if (ct6Var.d == this.b) {
            ct6Var.a();
        }
    }

    public final void onFinished(WindowInsetsAnimationController windowInsetsAnimationController) {
        windowInsetsAnimationController.getClass();
        ct6 ct6Var = this.a;
        if (ct6Var.d == this.b) {
            ct6Var.a();
        }
    }

    public final void onReady(WindowInsetsAnimationController windowInsetsAnimationController, int i) {
        windowInsetsAnimationController.getClass();
        ct6 ct6Var = this.a;
        if (ct6Var.d != this.b) {
            windowInsetsAnimationController.finish(true);
            return;
        }
        ct6Var.e = windowInsetsAnimationController;
        ct6Var.i = windowInsetsAnimationController.getCurrentInsets().bottom;
        ws6 ws6Var = ct6Var.b;
        if (ws6Var != null) {
            ws6Var.j = true;
            ValueAnimator valueAnimator = ws6Var.i;
            if (valueAnimator != null) {
                ws6Var.i = null;
                valueAnimator.cancel();
            }
            ((tbb) ws6Var.c).setValue(null);
        }
        if (ct6Var.g) {
            ct6Var.c(windowInsetsAnimationController);
        } else {
            ct6Var.b();
        }
    }
}
