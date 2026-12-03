package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hta implements j2c {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public hta(l3c l3cVar, boolean z) {
        this.c = l3cVar;
        this.b = z;
    }

    @Override // defpackage.j2c
    public final void a(long j, ksa ksaVar) {
        switch (this.a) {
            case 0:
                ita itaVar = (ita) this.c;
                if (itaVar.e() != null) {
                    jsa jsaVarF = itaVar.f();
                    jsaVarF.getClass();
                    boolean z = this.b;
                    Object objE = itaVar.a.c.e((z ? jsaVarF.a : jsaVarF.b).c);
                    if (objE == null) {
                        r86.d("SelectionRegistrar should contain the current selection's selectableIds");
                        rr3.d();
                        break;
                    } else {
                        x48 x48Var = (x48) objE;
                        uv6 uv6VarC = x48Var.c();
                        if (uv6VarC == null) {
                            r86.d("Current selectable should have layout coordinates.");
                            rr3.d();
                            break;
                        } else {
                            long jA = x48Var.a(jsaVarF, z);
                            if ((9223372034707292159L & jA) != 9205357640488583168L) {
                                ((tbb) itaVar.n).setValue(new nh8(itaVar.j().I(uv6VarC, dta.a(jA))));
                                ((tbb) itaVar.o).setValue(new nh8(0L));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }

    @Override // defpackage.j2c
    public final void b() {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                ita itaVar = (ita) obj;
                itaVar.x = true;
                itaVar.o();
                ((tbb) itaVar.r).setValue(null);
                ((tbb) itaVar.s).setValue(null);
                break;
            default:
                l3c l3cVar = (l3c) obj;
                l3cVar.q(null);
                l3cVar.p(null);
                l3cVar.u(true);
                break;
        }
    }

    @Override // defpackage.j2c
    public final void c() {
        jsa jsaVarF;
        uv6 uv6VarC;
        g5c g5cVarD;
        int i = this.a;
        uk5 uk5Var = uk5.c;
        uk5 uk5Var2 = uk5.b;
        boolean z = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                ita itaVar = (ita) obj;
                if ((z ? (nh8) ((tbb) itaVar.p).getValue() : (nh8) ((tbb) itaVar.q).getValue()) != null && (jsaVarF = itaVar.f()) != null) {
                    x48 x48VarC = itaVar.c(z ? jsaVarF.a : jsaVarF.b);
                    if (x48VarC != null && (uv6VarC = x48VarC.c()) != null) {
                        long jA = x48VarC.a(jsaVarF, z);
                        if ((9223372034707292159L & jA) != 9205357640488583168L) {
                            ((tbb) itaVar.s).setValue(new nh8(itaVar.j().I(uv6VarC, dta.a(jA))));
                            if (z) {
                                uk5Var = uk5Var2;
                            }
                            ((tbb) itaVar.r).setValue(uk5Var);
                            itaVar.x = false;
                            itaVar.o();
                            break;
                        }
                    }
                }
                break;
            default:
                l3c l3cVar = (l3c) obj;
                if (z) {
                    uk5Var = uk5Var2;
                }
                l3cVar.q(uk5Var);
                long jA2 = dta.a(l3cVar.j(z));
                t17 t17Var = l3cVar.d;
                if (t17Var != null && (g5cVarD = t17Var.d()) != null) {
                    long jE = g5cVarD.e(jA2);
                    l3cVar.o = jE;
                    l3cVar.p(new nh8(jE));
                    l3cVar.q = 0L;
                    l3cVar.t = -1;
                    t17 t17Var2 = l3cVar.d;
                    if (t17Var2 != null) {
                        ((tbb) t17Var2.q).setValue(Boolean.TRUE);
                    }
                    l3cVar.u(false);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.j2c
    public final void d(long j) {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                ita itaVar = (ita) obj;
                y68 y68Var = itaVar.n;
                y68 y68Var2 = itaVar.o;
                if (itaVar.e() != null) {
                    ((tbb) y68Var2).setValue(new nh8(nh8.g(((nh8) ((tbb) y68Var2).getValue()).a, j)));
                    long jG = nh8.g(((nh8) ((tbb) y68Var).getValue()).a, ((nh8) ((tbb) y68Var2).getValue()).a);
                    if (itaVar.n(jG, ((nh8) ((tbb) itaVar.n).getValue()).a, this.b, uue.z1)) {
                        ((tbb) y68Var).setValue(new nh8(jG));
                        ((tbb) y68Var2).setValue(new nh8(0L));
                    }
                    break;
                }
                break;
            default:
                l3c l3cVar = (l3c) obj;
                long jG2 = nh8.g(l3cVar.q, j);
                l3cVar.q = jG2;
                l3cVar.p(new nh8(nh8.g(l3cVar.o, jG2)));
                t3c t3cVarL = l3cVar.l();
                nh8 nh8VarG = l3cVar.g();
                nh8VarG.getClass();
                l3cVar.v(t3cVarL, nh8VarG.a, false, this.b, uue.z1, true, new il5(9));
                l3cVar.u(false);
                break;
        }
    }

    @Override // defpackage.j2c
    public final void f() {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                ita itaVar = (ita) obj;
                itaVar.x = true;
                itaVar.o();
                ((tbb) itaVar.r).setValue(null);
                ((tbb) itaVar.s).setValue(null);
                break;
            default:
                l3c l3cVar = (l3c) obj;
                l3cVar.q(null);
                l3cVar.p(null);
                l3cVar.u(true);
                break;
        }
    }

    @Override // defpackage.j2c
    public final void onCancel() {
        switch (this.a) {
            case 0:
                ita itaVar = (ita) this.c;
                itaVar.x = true;
                itaVar.o();
                ((tbb) itaVar.r).setValue(null);
                ((tbb) itaVar.s).setValue(null);
                break;
        }
    }

    public hta(boolean z, ita itaVar) {
        this.b = z;
        this.c = itaVar;
    }

    private final void e() {
    }

    private final void g(long j, ksa ksaVar) {
    }
}
