package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fsa extends w08 {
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
    public final tsa l;
    public final ph0 m;

    public fsa(su suVar, i6c i6cVar, v55 v55Var, Function1 function1, int i, boolean z, int i2, int i3, List list, Function1 function2, tsa tsaVar, ph0 ph0Var) {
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
        this.l = tsaVar;
        this.m = ph0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fsa)) {
            return false;
        }
        fsa fsaVar = (fsa) obj;
        return rg6.d(this.b, fsaVar.b) && rg6.d(this.c, fsaVar.c) && rg6.d(this.j, fsaVar.j) && rg6.d(this.d, fsaVar.d) && rg6.d(this.m, fsaVar.m) && this.e == fsaVar.e && this.f == fsaVar.f && this.g == fsaVar.g && this.h == fsaVar.h && this.i == fsaVar.i && this.k == fsaVar.k && rg6.d(this.l, fsaVar.l);
    }

    @Override // defpackage.w08
    public final t08 f() {
        return new gsa(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m);
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        boolean z;
        gsa gsaVar = (gsa) t08Var;
        i1c i1cVar = gsaVar.F1;
        i6c i6cVar = i1cVar.D1;
        i6c i6cVar2 = this.c;
        if (i6cVar2 != i6cVar) {
            if (!i6cVar2.a.b(i6cVar.a)) {
                z = true;
            }
            boolean zF1 = i1cVar.f1(this.b);
            boolean zE1 = gsaVar.F1.e1(i6cVar2, this.j, this.i, this.h, this.g, this.d, this.f, this.m);
            Function1 function1 = this.e;
            Function1 function2 = this.k;
            tsa tsaVar = this.l;
            i1cVar.a1(z, zF1, zE1, i1cVar.d1(function1, function2, tsaVar, null));
            gsaVar.E1 = tsaVar;
            v3f.e(gsaVar);
        }
        i6cVar2.getClass();
        z = false;
        boolean zF2 = i1cVar.f1(this.b);
        boolean zE2 = gsaVar.F1.e1(i6cVar2, this.j, this.i, this.h, this.g, this.d, this.f, this.m);
        Function1 function3 = this.e;
        Function1 function4 = this.k;
        tsa tsaVar2 = this.l;
        i1cVar.a1(z, zF2, zE2, i1cVar.d1(function3, function4, tsaVar2, null));
        gsaVar.E1 = tsaVar2;
        v3f.e(gsaVar);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + oe9.f(this.c, this.b.hashCode() * 31, 31)) * 31;
        Function1 function1 = this.e;
        int i = (((ksb.i(px3.c(this.f, (iHashCode + (function1 != null ? function1.hashCode() : 0)) * 31, 31), 31, this.g) + this.h) * 31) + this.i) * 31;
        List list = this.j;
        int iHashCode2 = (i + (list != null ? list.hashCode() : 0)) * 31;
        Function1 function2 = this.k;
        int iHashCode3 = (iHashCode2 + (function2 != null ? function2.hashCode() : 0)) * 31;
        tsa tsaVar = this.l;
        int iHashCode4 = (iHashCode3 + (tsaVar != null ? tsaVar.hashCode() : 0)) * 31;
        ph0 ph0Var = this.m;
        return (iHashCode4 + (ph0Var != null ? ph0Var.hashCode() : 0)) * 31;
    }
}
