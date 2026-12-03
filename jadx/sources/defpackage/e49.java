package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e49 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ g49 b;

    public /* synthetic */ e49(g49 g49Var, int i) {
        this.a = i;
        this.b = g49Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        int i = this.a;
        g49 g49Var = this.b;
        switch (i) {
            case 0:
                View view = g49Var.b;
                if (view != null) {
                    view.setVisibility(4);
                }
                ViewGroup viewGroup = g49Var.c;
                if (viewGroup != null) {
                    viewGroup.setVisibility(4);
                }
                ViewGroup viewGroup2 = g49Var.d;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(4);
                }
                ViewGroup viewGroup3 = g49Var.f;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(4);
                }
                break;
            case 1:
            default:
                super.onAnimationEnd(animator);
                break;
            case 2:
                g49Var.i(0);
                break;
            case 3:
                g49Var.i(0);
                break;
            case 4:
                ViewGroup viewGroup4 = g49Var.g;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(4);
                }
                break;
            case 5:
                ViewGroup viewGroup5 = g49Var.i;
                if (viewGroup5 != null) {
                    viewGroup5.setVisibility(4);
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i = this.a;
        g49 g49Var = this.b;
        switch (i) {
            case 0:
                View view = g49Var.k;
                if ((view instanceof fw3) && !g49Var.B) {
                    fw3 fw3Var = (fw3) view;
                    ValueAnimator valueAnimator = fw3Var.V1;
                    if (valueAnimator.isStarted()) {
                        valueAnimator.cancel();
                    }
                    valueAnimator.setFloatValues(fw3Var.W1, 0.0f);
                    valueAnimator.setDuration(250L);
                    valueAnimator.start();
                    break;
                }
                break;
            case 1:
                View view2 = g49Var.b;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                ViewGroup viewGroup = g49Var.c;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                ViewGroup viewGroup2 = g49Var.d;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(0);
                }
                ViewGroup viewGroup3 = g49Var.f;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(g49Var.B ? 0 : 4);
                }
                View view3 = g49Var.k;
                if ((view3 instanceof fw3) && !g49Var.B) {
                    fw3 fw3Var2 = (fw3) view3;
                    ValueAnimator valueAnimator2 = fw3Var2.V1;
                    if (valueAnimator2.isStarted()) {
                        valueAnimator2.cancel();
                    }
                    fw3Var2.X1 = false;
                    valueAnimator2.setFloatValues(fw3Var2.W1, 1.0f);
                    valueAnimator2.setDuration(250L);
                    valueAnimator2.start();
                    break;
                }
                break;
            case 2:
                g49Var.i(4);
                break;
            case 3:
                g49Var.i(4);
                break;
            case 4:
                ViewGroup viewGroup4 = g49Var.i;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(0);
                    viewGroup4.setTranslationX(viewGroup4.getWidth());
                    viewGroup4.scrollTo(viewGroup4.getWidth(), 0);
                }
                break;
            default:
                ViewGroup viewGroup5 = g49Var.g;
                if (viewGroup5 != null) {
                    viewGroup5.setVisibility(0);
                }
                break;
        }
    }
}
