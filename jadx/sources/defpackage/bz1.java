package defpackage;

import androidx.compose.runtime.j;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bz1 {
    public final xh3 a;
    public final yr b;
    public final y68 c;

    public bz1(xh3 xh3Var) {
        xh3Var.getClass();
        this.a = xh3Var;
        this.b = yl3.a(0.0f);
        this.c = j.f(Boolean.FALSE);
    }

    public final void a(ma5 ma5Var) {
        ma5Var.getClass();
        if (b()) {
            return;
        }
        ((tbb) this.c).setValue(Boolean.TRUE);
        wye.e(this.a, null, null, new gk1(this, ma5Var, null, 7), 3);
    }

    public final boolean b() {
        return ((Boolean) ((tbb) this.c).getValue()).booleanValue();
    }
}
