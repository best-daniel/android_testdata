package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class f0d extends e0d {
    public r96 t;
    public r96 u;
    public r96 v;

    public f0d(n0d n0dVar, WindowInsets windowInsets) {
        super(n0dVar, windowInsets);
        this.t = null;
        this.u = null;
        this.v = null;
    }

    @Override // defpackage.k0d
    public r96 k() {
        r96 r96Var = this.u;
        if (r96Var != null) {
            return r96Var;
        }
        r96 r96VarD = r96.d(this.c.getMandatorySystemGestureInsets());
        this.u = r96VarD;
        return r96VarD;
    }

    @Override // defpackage.k0d
    public r96 m() {
        r96 r96Var = this.t;
        if (r96Var != null) {
            return r96Var;
        }
        r96 r96VarD = r96.d(this.c.getSystemGestureInsets());
        this.t = r96VarD;
        return r96VarD;
    }

    @Override // defpackage.k0d
    public r96 o() {
        r96 r96Var = this.v;
        if (r96Var != null) {
            return r96Var;
        }
        r96 r96VarD = r96.d(this.c.getTappableElementInsets());
        this.v = r96VarD;
        return r96VarD;
    }

    @Override // defpackage.c0d, defpackage.k0d
    public n0d r(int i, int i2, int i3, int i4) {
        return n0d.g(this.c.inset(i, i2, i3, i4), null);
    }

    public f0d(n0d n0dVar, f0d f0dVar) {
        super(n0dVar, f0dVar);
        this.t = null;
        this.u = null;
        this.v = null;
    }
}
