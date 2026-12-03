package defpackage;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.pickle.client.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i56 implements jzb {
    public final View a;
    public final huc b;
    public Animatable c;

    public i56(View view) {
        this.a = view;
        this.b = new huc(view);
    }

    @Override // defpackage.jzb
    public final ts9 a() {
        Object tag = this.a.getTag(R.id.glide_custom_view_target_tag);
        if (tag != null) {
            if (tag instanceof ts9) {
                return (ts9) tag;
            }
            oq3.n("You must not call setTag() on a view Glide is targeting");
        }
        return null;
    }

    @Override // defpackage.jzb
    public final void b(ts9 ts9Var) {
        this.a.setTag(R.id.glide_custom_view_target_tag, ts9Var);
    }

    @Override // defpackage.jzb
    public final void c(l7b l7bVar) {
        this.b.b.remove(l7bVar);
    }

    @Override // defpackage.jzb
    public final void d(l7b l7bVar) throws Throwable {
        huc hucVar = this.b;
        ArrayList arrayList = hucVar.b;
        View view = hucVar.a;
        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int iA = hucVar.a(view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        int iA2 = hucVar.a(view.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
        if ((iA > 0 || iA == Integer.MIN_VALUE) && (iA2 > 0 || iA2 == Integer.MIN_VALUE)) {
            l7bVar.m(iA, iA2);
            return;
        }
        if (!arrayList.contains(l7bVar)) {
            arrayList.add(l7bVar);
        }
        if (hucVar.c == null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            ng3 ng3Var = new ng3(hucVar);
            hucVar.c = ng3Var;
            viewTreeObserver.addOnPreDrawListener(ng3Var);
        }
    }

    @Override // defpackage.y27
    public final void f() {
        Animatable animatable = this.c;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // defpackage.jzb
    public final void g(Object obj) {
        l(obj);
        if (!(obj instanceof Animatable)) {
            this.c = null;
            return;
        }
        Animatable animatable = (Animatable) obj;
        this.c = animatable;
        animatable.start();
    }

    @Override // defpackage.jzb
    public void h(Drawable drawable) {
        l(null);
        this.c = null;
        ((ImageView) this.a).setImageDrawable(drawable);
    }

    @Override // defpackage.jzb
    public final void i(Drawable drawable) {
        l(null);
        this.c = null;
        ((ImageView) this.a).setImageDrawable(drawable);
    }

    @Override // defpackage.jzb
    public final void j(Drawable drawable) {
        huc hucVar = this.b;
        ViewTreeObserver viewTreeObserver = hucVar.a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(hucVar.c);
        }
        hucVar.c = null;
        hucVar.b.clear();
        Animatable animatable = this.c;
        if (animatable != null) {
            animatable.stop();
        }
        l(null);
        this.c = null;
        ((ImageView) this.a).setImageDrawable(drawable);
    }

    @Override // defpackage.y27
    public final void k() {
        Animatable animatable = this.c;
        if (animatable != null) {
            animatable.start();
        }
    }

    public abstract void l(Object obj);

    public final String toString() {
        return "Target for: " + this.a;
    }

    @Override // defpackage.y27
    public final void e() {
    }
}
