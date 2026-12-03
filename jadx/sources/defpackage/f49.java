package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f49 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ b49 b;
    public final /* synthetic */ g49 c;

    public /* synthetic */ f49(g49 g49Var, b49 b49Var, int i) {
        this.a = i;
        this.c = g49Var;
        this.b = b49Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        b49 b49Var = this.b;
        g49 g49Var = this.c;
        switch (i) {
            case 0:
                g49Var.i(1);
                if (g49Var.C) {
                    b49Var.post(g49Var.t);
                    g49Var.C = false;
                }
                break;
            case 1:
                g49Var.i(2);
                if (g49Var.C) {
                    b49Var.post(g49Var.t);
                    g49Var.C = false;
                }
                break;
            default:
                g49Var.i(2);
                if (g49Var.C) {
                    b49Var.post(g49Var.t);
                    g49Var.C = false;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i = this.a;
        g49 g49Var = this.c;
        switch (i) {
            case 0:
                g49Var.i(3);
                break;
            case 1:
                g49Var.i(3);
                break;
            default:
                g49Var.i(3);
                break;
        }
    }
}
