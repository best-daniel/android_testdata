package defpackage;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gzc extends ya implements pv7 {
    public final Context c;
    public final rv7 d;
    public c96 e;
    public WeakReference f;
    public final /* synthetic */ hzc g;

    public gzc(hzc hzcVar, Context context, c96 c96Var) {
        this.g = hzcVar;
        this.c = context;
        this.e = c96Var;
        rv7 rv7Var = new rv7(context);
        rv7Var.z1 = 1;
        this.d = rv7Var;
        rv7Var.e = this;
    }

    @Override // defpackage.ya
    public final void a() {
        hzc hzcVar = this.g;
        if (hzcVar.i != this) {
            return;
        }
        boolean z = hzcVar.p;
        boolean z2 = hzcVar.q;
        if (z || z2) {
            hzcVar.j = this;
            hzcVar.k = this.e;
        } else {
            this.e.x(this);
        }
        this.e = null;
        hzcVar.a(false);
        ActionBarContextView actionBarContextView = hzcVar.f;
        if (actionBarContextView.B1 == null) {
            actionBarContextView.e();
        }
        hzcVar.c.setHideOnContentScrollEnabled(hzcVar.v);
        hzcVar.i = null;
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
        return this.d;
    }

    @Override // defpackage.ya
    public final MenuInflater d() {
        return new fsb(this.c);
    }

    @Override // defpackage.ya
    public final CharSequence e() {
        return this.g.f.getSubtitle();
    }

    @Override // defpackage.ya
    public final CharSequence f() {
        return this.g.f.getTitle();
    }

    @Override // defpackage.pv7
    public final boolean g(rv7 rv7Var, MenuItem menuItem) {
        c96 c96Var = this.e;
        if (c96Var != null) {
            return ((ny7) c96Var.b).A(this, menuItem);
        }
        return false;
    }

    @Override // defpackage.ya
    public final void h() {
        if (this.g.i != this) {
            return;
        }
        rv7 rv7Var = this.d;
        rv7Var.w();
        try {
            this.e.y(this, rv7Var);
        } finally {
            rv7Var.v();
        }
    }

    @Override // defpackage.ya
    public final boolean i() {
        return this.g.f.J1;
    }

    @Override // defpackage.ya
    public final void j(View view) {
        this.g.f.setCustomView(view);
        this.f = new WeakReference(view);
    }

    @Override // defpackage.ya
    public final void k(int i) {
        l(this.g.a.getResources().getString(i));
    }

    @Override // defpackage.ya
    public final void l(CharSequence charSequence) {
        this.g.f.setSubtitle(charSequence);
    }

    @Override // defpackage.ya
    public final void m(int i) {
        n(this.g.a.getResources().getString(i));
    }

    @Override // defpackage.ya
    public final void n(CharSequence charSequence) {
        this.g.f.setTitle(charSequence);
    }

    @Override // defpackage.ya
    public final void o(boolean z) {
        this.b = z;
        this.g.f.setTitleOptional(z);
    }

    @Override // defpackage.pv7
    public final void r(rv7 rv7Var) {
        if (this.e == null) {
            return;
        }
        h();
        ua uaVar = this.g.f.d;
        if (uaVar != null) {
            uaVar.l();
        }
    }
}
