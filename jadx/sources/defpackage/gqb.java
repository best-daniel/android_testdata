package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gqb extends rv7 implements SubMenu {
    public final rv7 N1;
    public final zv7 O1;

    public gqb(Context context, rv7 rv7Var, zv7 zv7Var) {
        super(context);
        this.N1 = rv7Var;
        this.O1 = zv7Var;
    }

    @Override // defpackage.rv7
    public final boolean d(zv7 zv7Var) {
        return this.N1.d(zv7Var);
    }

    @Override // defpackage.rv7
    public final boolean e(rv7 rv7Var, MenuItem menuItem) {
        return super.e(rv7Var, menuItem) || this.N1.e(rv7Var, menuItem);
    }

    @Override // defpackage.rv7
    public final boolean f(zv7 zv7Var) {
        return this.N1.f(zv7Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.O1;
    }

    @Override // defpackage.rv7
    public final String j() {
        int i = this.O1.a;
        if (i == 0) {
            return null;
        }
        return oe9.j(i, "android:menu:actionviewstates:");
    }

    @Override // defpackage.rv7
    public final rv7 k() {
        return this.N1.k();
    }

    @Override // defpackage.rv7
    public final boolean m() {
        return this.N1.m();
    }

    @Override // defpackage.rv7
    public final boolean n() {
        return this.N1.n();
    }

    @Override // defpackage.rv7
    public final boolean o() {
        return this.N1.o();
    }

    @Override // defpackage.rv7, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.N1.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.O1.setIcon(drawable);
        return this;
    }

    @Override // defpackage.rv7, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.N1.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.O1.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        u(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        u(i, null, 0, null, null);
        return this;
    }
}
