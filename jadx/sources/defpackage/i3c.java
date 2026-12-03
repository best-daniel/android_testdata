package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i3c implements j2c {
    public final /* synthetic */ l3c a;

    public i3c(l3c l3cVar) {
        this.a = l3cVar;
    }

    @Override // defpackage.j2c
    public final void a(long j, ksa ksaVar) {
        g5c g5cVarD;
        l3c l3cVar = this.a;
        long jA = dta.a(l3cVar.j(true));
        t17 t17Var = l3cVar.d;
        if (t17Var == null || (g5cVarD = t17Var.d()) == null) {
            return;
        }
        long jE = g5cVarD.e(jA);
        l3cVar.o = jE;
        l3cVar.p(new nh8(jE));
        l3cVar.q = 0L;
        l3cVar.q(uk5.a);
        l3cVar.u(false);
    }

    @Override // defpackage.j2c
    public final void b() {
        l3c l3cVar = this.a;
        l3cVar.q(null);
        l3cVar.p(null);
    }

    @Override // defpackage.j2c
    public final void d(long j) {
        g5c g5cVarD;
        hl5 hl5Var;
        l3c l3cVar = this.a;
        l3cVar.q = nh8.g(l3cVar.q, j);
        t17 t17Var = l3cVar.d;
        if (t17Var == null || (g5cVarD = t17Var.d()) == null) {
            return;
        }
        l3cVar.p(new nh8(nh8.g(l3cVar.o, l3cVar.q)));
        qh8 qh8Var = l3cVar.b;
        nh8 nh8VarG = l3cVar.g();
        nh8VarG.getClass();
        int iTransformedToOriginal = qh8Var.transformedToOriginal(g5cVarD.b(nh8VarG.a, true));
        long jD = faf.d(iTransformedToOriginal, iTransformedToOriginal);
        if (p5c.b(jD, l3cVar.l().b)) {
            return;
        }
        t17 t17Var2 = l3cVar.d;
        if ((t17Var2 == null || ((Boolean) ((tbb) t17Var2.q).getValue()).booleanValue()) && (hl5Var = l3cVar.k) != null) {
            ((g19) hl5Var).a(9);
        }
        l3cVar.c.invoke(l3c.b(l3cVar.l().a, jD));
        l3cVar.w = new p5c(jD);
    }

    @Override // defpackage.j2c
    public final void f() {
        l3c l3cVar = this.a;
        l3cVar.q(null);
        l3cVar.p(null);
    }

    @Override // defpackage.j2c
    public final void c() {
    }

    @Override // defpackage.j2c
    public final void onCancel() {
    }
}
