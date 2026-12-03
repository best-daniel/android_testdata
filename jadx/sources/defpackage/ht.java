package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ht implements cr3 {
    public final boolean a;

    public ht() {
        this.a = Build.VERSION.SDK_INT < 34;
    }

    @Override // defpackage.cr3
    public final dr3 a(bhb bhbVar, vm8 vm8Var) {
        q21 q21VarM0 = bhbVar.a.m0();
        if (!q21VarM0.n(0L, br3.b) && !q21VarM0.n(0L, br3.a) && (!q21VarM0.n(0L, br3.c) || !q21VarM0.n(8L, br3.d) || !q21VarM0.n(12L, br3.e) || !q21VarM0.W(21L) || ((byte) (q21VarM0.b().u(20L) & 2)) <= 0)) {
            if (Build.VERSION.SDK_INT < 30 || !q21VarM0.n(4L, br3.f)) {
                return null;
            }
            if (!q21VarM0.n(8L, br3.g) && !q21VarM0.n(8L, br3.h) && !q21VarM0.n(8L, br3.i)) {
                return null;
            }
        }
        return new mt(bhbVar.a, vm8Var, this.a);
    }
}
