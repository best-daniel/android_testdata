package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c07 extends t08 implements tta {
    public ma5 C1;
    public wz6 D1;
    public an8 E1;
    public boolean F1;
    public boolean G1;
    public gia H1;
    public final a07 I1 = new a07(this, 0);
    public a07 J1;

    public c07(ma5 ma5Var, wz6 wz6Var, an8 an8Var, boolean z, boolean z2) {
        this.C1 = ma5Var;
        this.D1 = wz6Var;
        this.E1 = an8Var;
        this.F1 = z;
        this.G1 = z2;
        a1();
    }

    @Override // defpackage.tta
    public final void J0(eua euaVar) {
        fq6[] fq6VarArr;
        cua.k(euaVar);
        euaVar.a(aua.N, this.I1);
        an8 an8Var = this.E1;
        gia giaVar = this.H1;
        if (an8Var == an8.a) {
            if (giaVar == null) {
                rg6.l("scrollAxisRange");
                throw null;
            }
            dua duaVar = aua.w;
            fq6VarArr = cua.a;
            fq6 fq6Var = fq6VarArr[13];
            euaVar.a(duaVar, giaVar);
        } else {
            if (giaVar == null) {
                rg6.l("scrollAxisRange");
                throw null;
            }
            dua duaVar2 = aua.v;
            fq6VarArr = cua.a;
            fq6 fq6Var2 = fq6VarArr[12];
            euaVar.a(duaVar2, giaVar);
        }
        a07 a07Var = this.J1;
        if (a07Var != null) {
            euaVar.a(pta.f, new v4(null, a07Var));
        }
        euaVar.a(pta.C, new v4(null, new ej8(new b07(this, 2), 8)));
        av2 av2VarF = this.D1.f();
        dua duaVar3 = aua.f;
        fq6 fq6Var3 = fq6VarArr[24];
        euaVar.a(duaVar3, av2VarF);
    }

    @Override // defpackage.t08
    public final boolean P0() {
        return false;
    }

    public final void a1() {
        this.H1 = new gia(this.G1, new b07(this, 0), new b07(this, 1));
        this.J1 = this.F1 ? new a07(this, 1) : null;
    }
}
