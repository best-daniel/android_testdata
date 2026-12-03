package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class dj8 extends w08 {
    public final Function1 b;

    public dj8(Function1 function1) {
        this.b = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && dj8.class == obj.getClass() && this.b == ((dj8) obj).b;
    }

    @Override // defpackage.w08
    public final t08 f() {
        return new fj8(this.b);
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        fj8 fj8Var = (fj8) t08Var;
        fj8Var.getClass();
        fj8Var.C1 = this.b;
        hq9 hq9Var = fj8Var.H1;
        if (hq9Var != null) {
            fj8Var.a1(hq9Var);
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + ksb.f(Long.hashCode(0L) * 31, 0.01f, 961);
    }
}
