package defpackage;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.pickle.client.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cmf extends bu3 {
    public final ArrayList s = new ArrayList();
    public final ArrayList t = new ArrayList();
    public final ArrayList u = new ArrayList();
    public final int v;

    public cmf(Resources resources) {
        this.v = resources.getDimensionPixelSize(R.dimen.places_autocomplete_vertical_dropdown);
    }

    @Override // defpackage.bu3, defpackage.pn9
    public final void e(fo9 fo9Var) {
        try {
            super.e(fo9Var);
            if (this.s.remove(fo9Var)) {
                View view = fo9Var.a;
                view.setAlpha(1.0f);
                view.setTranslationY(0.0f);
                c(fo9Var);
            }
            if (g()) {
                return;
            }
            d();
        } catch (Error | RuntimeException e) {
            pgf.b(e);
            throw e;
        }
    }

    @Override // defpackage.bu3, defpackage.pn9
    public final void f() {
        try {
            ArrayList arrayList = this.s;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                fo9 fo9Var = (fo9) arrayList.get(size);
                View view = fo9Var.a;
                view.setAlpha(1.0f);
                view.setTranslationY(0.0f);
                c(fo9Var);
                arrayList.remove(size);
            }
            ArrayList arrayList2 = this.u;
            int size2 = arrayList2.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    super.f();
                    return;
                }
                ((fo9) arrayList2.get(size2)).a.animate().cancel();
            }
        } catch (Error | RuntimeException e) {
            pgf.b(e);
            throw e;
        }
    }

    @Override // defpackage.bu3, defpackage.pn9
    public final boolean g() {
        try {
            return (!super.g() && this.t.isEmpty() && this.s.isEmpty() && this.u.isEmpty()) ? false : true;
        } catch (Error | RuntimeException e) {
            pgf.b(e);
            throw e;
        }
    }

    @Override // defpackage.bu3, defpackage.pn9
    public final void h() {
        try {
            ArrayList arrayList = this.t;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                super.i((fo9) obj);
            }
            arrayList.clear();
            super.h();
            ArrayList arrayList2 = this.s;
            if (arrayList2.isEmpty()) {
                return;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList2.clear();
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                fo9 fo9Var = (fo9) obj2;
                View view = fo9Var.a;
                this.u.add(fo9Var);
                long jB = (((long) fo9Var.b()) * 67) + this.e;
                view.setTranslationY(-this.v);
                view.setAlpha(0.0f);
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                viewPropertyAnimatorAnimate.cancel();
                viewPropertyAnimatorAnimate.translationY(0.0f).alpha(1.0f).setDuration(133L).setInterpolator(new fx4(1)).setStartDelay(jB);
                viewPropertyAnimatorAnimate.setListener(new wt3(this, view, fo9Var, viewPropertyAnimatorAnimate)).start();
            }
        } catch (Error | RuntimeException e) {
            pgf.b(e);
            throw e;
        }
    }

    @Override // defpackage.bu3
    public final void i(fo9 fo9Var) {
        try {
            e(fo9Var);
            fo9Var.a.setAlpha(0.0f);
            if (((joe) fo9Var).A) {
                this.s.add(fo9Var);
            } else {
                this.t.add(fo9Var);
            }
        } catch (Error | RuntimeException e) {
            pgf.b(e);
            throw e;
        }
    }
}
