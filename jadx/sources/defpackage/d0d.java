package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class d0d extends c0d {
    public r96 s;

    public d0d(n0d n0dVar, d0d d0dVar) {
        super(n0dVar, d0dVar);
        this.s = null;
        this.s = d0dVar.s;
    }

    @Override // defpackage.k0d
    public n0d b() {
        return n0d.g(this.c.consumeStableInsets(), null);
    }

    @Override // defpackage.k0d
    public n0d c() {
        return n0d.g(this.c.consumeSystemWindowInsets(), null);
    }

    @Override // defpackage.k0d
    public final r96 l() {
        r96 r96Var = this.s;
        if (r96Var != null) {
            return r96Var;
        }
        WindowInsets windowInsets = this.c;
        r96 r96VarC = r96.c(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.s = r96VarC;
        return r96VarC;
    }

    @Override // defpackage.k0d
    public boolean s() {
        return this.c.isConsumed();
    }

    public d0d(n0d n0dVar, WindowInsets windowInsets) {
        super(n0dVar, windowInsets);
        this.s = null;
    }
}
