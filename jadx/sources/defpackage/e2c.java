package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class e2c extends w08 {
    public final u5c b;
    public final Function1 c;
    public final Function1 d;
    public final Function1 e;

    public e2c(u5c u5cVar, Function1 function1, Function1 function2, Function1 function3) {
        this.b = u5cVar;
        this.c = function1;
        this.d = function2;
        this.e = function3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e2c)) {
            return false;
        }
        e2c e2cVar = (e2c) obj;
        return this.b == e2cVar.b && this.c == e2cVar.c && this.d == e2cVar.d && this.e == e2cVar.e;
    }

    @Override // defpackage.w08
    public final t08 f() {
        return new f2c(this.b, this.c, this.d, this.e);
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        f2c f2cVar = (f2c) t08Var;
        f2cVar.E1.b = null;
        u5c u5cVar = this.b;
        f2cVar.E1 = u5cVar;
        u5cVar.b = f2cVar;
        u5cVar.c = f2cVar.B1 ? m9c.c : m9c.b;
        f2cVar.F1 = this.c;
        f2cVar.G1 = this.d;
        f2cVar.H1 = this.e;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + (this.b.hashCode() * 31)) * 31;
        Function1 function1 = this.d;
        return this.e.hashCode() + ((iHashCode + (function1 != null ? function1.hashCode() : 0)) * 31);
    }
}
