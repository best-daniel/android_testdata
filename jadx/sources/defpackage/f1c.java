package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f1c extends w08 {
    public final su b;
    public final i6c c;
    public final v55 d;
    public final Function1 e;
    public final int f;
    public final boolean g;
    public final int h;
    public final int i;
    public final List j;
    public final Function1 k;
    public final ph0 l;
    public final Function1 m;

    public f1c(su suVar, i6c i6cVar, v55 v55Var, Function1 function1, int i, boolean z, int i2, int i3, List list, Function1 function2, ph0 ph0Var, Function1 function3) {
        this.b = suVar;
        this.c = i6cVar;
        this.d = v55Var;
        this.e = function1;
        this.f = i;
        this.g = z;
        this.h = i2;
        this.i = i3;
        this.j = list;
        this.k = function2;
        this.l = ph0Var;
        this.m = function3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1c)) {
            return false;
        }
        f1c f1cVar = (f1c) obj;
        return rg6.d(this.b, f1cVar.b) && rg6.d(this.c, f1cVar.c) && rg6.d(this.j, f1cVar.j) && rg6.d(this.d, f1cVar.d) && this.e == f1cVar.e && this.m == f1cVar.m && this.f == f1cVar.f && this.g == f1cVar.g && this.h == f1cVar.h && this.i == f1cVar.i && this.k == f1cVar.k;
    }

    @Override // defpackage.w08
    public final t08 f() {
        return new i1c(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, null, this.l, this.m);
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        boolean z;
        i1c i1cVar = (i1c) t08Var;
        i6c i6cVar = i1cVar.D1;
        i6c i6cVar2 = this.c;
        if (i6cVar2 != i6cVar) {
            if (!i6cVar2.a.b(i6cVar.a)) {
                z = true;
            }
            i1cVar.a1(z, i1cVar.f1(this.b), i1cVar.e1(this.c, this.j, this.i, this.h, this.g, this.d, this.f, this.l), i1cVar.d1(this.e, this.k, null, this.m));
        }
        i6cVar2.getClass();
        z = false;
        i1cVar.a1(z, i1cVar.f1(this.b), i1cVar.e1(this.c, this.j, this.i, this.h, this.g, this.d, this.f, this.l), i1cVar.d1(this.e, this.k, null, this.m));
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + oe9.f(this.c, this.b.hashCode() * 31, 31)) * 31;
        Function1 function1 = this.e;
        int i = (((ksb.i(px3.c(this.f, (iHashCode + (function1 != null ? function1.hashCode() : 0)) * 31, 31), 31, this.g) + this.h) * 31) + this.i) * 31;
        List list = this.j;
        int iHashCode2 = (i + (list != null ? list.hashCode() : 0)) * 31;
        Function1 function2 = this.k;
        int iHashCode3 = (iHashCode2 + (function2 != null ? function2.hashCode() : 0)) * 29791;
        Function1 function3 = this.m;
        return iHashCode3 + (function3 != null ? function3.hashCode() : 0);
    }
}
