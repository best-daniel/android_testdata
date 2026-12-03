package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class br6 extends w08 {
    public final Function1 b;
    public final Function1 c;

    public br6(Function1 function1, Function1 function2) {
        this.b = function1;
        this.c = function2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof br6)) {
            return false;
        }
        br6 br6Var = (br6) obj;
        return this.b == br6Var.b && this.c == br6Var.c;
    }

    @Override // defpackage.w08
    public final t08 f() {
        dr6 dr6Var = new dr6();
        dr6Var.C1 = this.b;
        dr6Var.D1 = this.c;
        return dr6Var;
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        dr6 dr6Var = (dr6) t08Var;
        dr6Var.C1 = this.b;
        dr6Var.D1 = this.c;
    }

    public final int hashCode() {
        Function1 function1 = this.b;
        int iHashCode = (function1 != null ? function1.hashCode() : 0) * 31;
        Function1 function2 = this.c;
        return iHashCode + (function2 != null ? function2.hashCode() : 0);
    }
}
