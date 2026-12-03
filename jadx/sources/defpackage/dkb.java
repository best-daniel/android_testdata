package defpackage;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dkb extends ya implements pv7 {
    public rv7 X;
    public Context c;
    public ActionBarContextView d;
    public c96 e;
    public WeakReference f;
    public boolean g;

    @Override // defpackage.ya
    public final void a() {
        if (this.g) {
            return;
        }
        this.g = true;
        this.e.x(this);
    }

    @Override // defpackage.ya
    public final View b() {
        WeakReference weakReference = this.f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // defpackage.ya
    public final rv7 c() {
        return this.X;
    }

    @Override // defpackage.ya
    public final MenuInflater d() {
        return new fsb(this.d.getContext());
    }

    @Override // defpackage.ya
    public final CharSequence e() {
        return this.d.getSubtitle();
    }

    @Override // defpackage.ya
    public final CharSequence f() {
        return this.d.getTitle();
    }

    @Override // defpackage.pv7
    public final boolean g(rv7 rv7Var, MenuItem menuItem) {
        return ((ny7) this.e.b).A(this, menuItem);
    }

    @Override // defpackage.ya
    public final void h() {
        this.e.y(this, this.X);
    }

    @Override // defpackage.ya
    public final boolean i() {
        return this.d.J1;
    }

    @Override // defpackage.ya
    public final void j(View view) {
        this.d.setCustomView(view);
        this.f = view != null ? new WeakReference(view) : null;
    }

    @Override // defpackage.ya
    public final void k(int i) {
        l(this.c.getString(i));
    }

    @Override // defpackage.ya
    public final void l(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override // defpackage.ya
    public final void m(int i) {
        n(this.c.getString(i));
    }

    @Override // defpackage.ya
    public final void n(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override // defpackage.ya
    public final void o(boolean z) {
        this.b = z;
        this.d.setTitleOptional(z);
    }

    @Override // defpackage.pv7
    public final void r(rv7 rv7Var) {
        h();
        ua uaVar = this.d.d;
        if (uaVar != null) {
            uaVar.l();
        }
    }
}
