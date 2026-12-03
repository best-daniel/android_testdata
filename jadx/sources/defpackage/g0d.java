package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class g0d extends f0d {
    public static final n0d w = n0d.g(WindowInsets.CONSUMED, null);

    public g0d(n0d n0dVar, WindowInsets windowInsets) {
        super(n0dVar, windowInsets);
    }

    @Override // defpackage.c0d, defpackage.k0d
    public r96 i(int i) {
        return r96.d(this.c.getInsets(l0d.a(i)));
    }

    @Override // defpackage.c0d, defpackage.k0d
    public r96 j(int i) {
        return r96.d(this.c.getInsetsIgnoringVisibility(l0d.a(i)));
    }

    @Override // defpackage.c0d, defpackage.k0d
    public boolean u(int i) {
        return this.c.isVisible(l0d.a(i));
    }

    public g0d(n0d n0dVar, g0d g0dVar) {
        super(n0dVar, g0dVar);
    }

    @Override // defpackage.c0d, defpackage.k0d
    public final void d(View view) {
    }
}
