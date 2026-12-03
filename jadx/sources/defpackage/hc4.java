package defpackage;

import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hc4 extends w08 {
    public static final bg3 g = new bg3(15);
    public final c96 b;
    public final boolean c;
    public final boolean d;
    public final Function3 e;
    public final Function3 f;

    public hc4(c96 c96Var, boolean z, boolean z2, Function3 function3, Function3 function4) {
        this.b = c96Var;
        this.c = z;
        this.d = z2;
        this.e = function3;
        this.f = function4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hc4.class != obj.getClass()) {
            return false;
        }
        hc4 hc4Var = (hc4) obj;
        return rg6.d(this.b, hc4Var.b) && this.c == hc4Var.c && this.d == hc4Var.d && rg6.d(this.e, hc4Var.e) && rg6.d(this.f, hc4Var.f);
    }

    @Override // defpackage.w08
    public final t08 f() {
        bg3 bg3Var = g;
        boolean z = this.c;
        an8 an8Var = an8.a;
        jc4 jc4Var = new jc4(bg3Var, z, null, an8Var);
        jc4Var.X1 = this.b;
        jc4Var.Y1 = an8Var;
        jc4Var.Z1 = this.d;
        jc4Var.a2 = this.e;
        jc4Var.b2 = this.f;
        return jc4Var;
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        boolean z;
        boolean z2;
        jc4 jc4Var = (jc4) t08Var;
        c96 c96Var = jc4Var.X1;
        c96 c96Var2 = this.b;
        if (rg6.d(c96Var, c96Var2)) {
            z = false;
        } else {
            jc4Var.X1 = c96Var2;
            z = true;
        }
        an8 an8Var = jc4Var.Y1;
        an8 an8Var2 = an8.a;
        if (an8Var != an8Var2) {
            jc4Var.Y1 = an8Var2;
            z2 = true;
        } else {
            z2 = z;
        }
        jc4Var.a2 = this.e;
        jc4Var.b2 = this.f;
        jc4Var.Z1 = this.d;
        jc4Var.u1(g, this.c, null, an8Var2, z2);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + ((this.f.hashCode() + ((this.e.hashCode() + ksb.i(ksb.i((an8.a.hashCode() + (this.b.hashCode() * 31)) * 31, 961, this.c), 31, this.d)) * 31)) * 31);
    }
}
