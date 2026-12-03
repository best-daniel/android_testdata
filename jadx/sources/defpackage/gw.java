package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.appbar.AppBarLayout;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gw implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gw(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                AppBarLayout appBarLayout = (AppBarLayout) obj;
                kr7 kr7Var = (kr7) this.c;
                int i2 = AppBarLayout.P1;
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kr7Var.f(fFloatValue);
                Drawable drawable = appBarLayout.L1;
                if (drawable instanceof kr7) {
                    ((kr7) drawable).f(fFloatValue);
                }
                Iterator it = appBarLayout.H1.iterator();
                if (it.hasNext()) {
                    throw hh3.h(it);
                }
                return;
            default:
                ((View) ((hzc) ((lpc) obj).b).d.getParent()).invalidate();
                return;
        }
    }
}
