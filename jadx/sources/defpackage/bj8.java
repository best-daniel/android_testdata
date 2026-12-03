package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class bj8 extends w08 {
    public final Function1 b;

    public bj8(Function1 function1) {
        this.b = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bj8) {
            return this.b == ((bj8) obj).b;
        }
        return false;
    }

    @Override // defpackage.w08
    public final t08 f() {
        cj8 cj8Var = new cj8();
        cj8Var.C1 = this.b;
        cj8Var.D1 = -9223372034707292160L;
        return cj8Var;
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        cj8 cj8Var = (cj8) t08Var;
        cj8Var.C1 = this.b;
        cj8Var.D1 = -9223372034707292160L;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
