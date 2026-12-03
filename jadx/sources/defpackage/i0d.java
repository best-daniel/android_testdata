package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class i0d extends h0d {
    public static final n0d x = n0d.g(WindowInsets.CONSUMED, null);

    public i0d(n0d n0dVar, WindowInsets windowInsets) {
        super(n0dVar, windowInsets);
    }

    @Override // defpackage.g0d, defpackage.c0d, defpackage.k0d
    public r96 i(int i) {
        return r96.d(this.c.getInsets(m0d.a(i)));
    }

    @Override // defpackage.g0d, defpackage.c0d, defpackage.k0d
    public r96 j(int i) {
        return r96.d(this.c.getInsetsIgnoringVisibility(m0d.a(i)));
    }

    @Override // defpackage.g0d, defpackage.c0d, defpackage.k0d
    public boolean u(int i) {
        return this.c.isVisible(m0d.a(i));
    }

    public i0d(n0d n0dVar, i0d i0dVar) {
        super(n0dVar, i0dVar);
    }

    @Override // defpackage.c0d, defpackage.k0d
    public void p(View view) {
    }
}
