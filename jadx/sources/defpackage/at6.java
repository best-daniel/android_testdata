package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.WindowInsetsAnimationController;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class at6 extends AnimatorListenerAdapter {
    public final /* synthetic */ ct6 a;
    public final /* synthetic */ ValueAnimator b;
    public final /* synthetic */ WindowInsetsAnimationController c;
    public final /* synthetic */ boolean d;

    public at6(ct6 ct6Var, ValueAnimator valueAnimator, WindowInsetsAnimationController windowInsetsAnimationController, boolean z) {
        this.a = ct6Var;
        this.b = valueAnimator;
        this.c = windowInsetsAnimationController;
        this.d = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        ct6 ct6Var = this.a;
        if (ct6Var.f != this.b) {
            return;
        }
        ct6Var.f = null;
        boolean zIsReady = this.c.isReady();
        boolean z = this.d;
        if (zIsReady) {
            this.c.finish(z);
        }
        if (!z) {
            ct6Var.c.invoke();
        }
        ct6Var.a();
    }
}
