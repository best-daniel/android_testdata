package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g3d extends i0 {
    public final vm3 a;
    public final pg4 b;
    public hh4 c;

    public g3d(hh4 hh4Var) {
        this.c = hh4Var.l();
        this.a = new vm3(hh4Var.e());
    }

    @Override // defpackage.i0, defpackage.a0
    public final q0 c() {
        return this.a;
    }

    public final synchronized hh4 l() {
        hh4 hh4VarL;
        hh4VarL = this.c;
        if (hh4VarL == null) {
            hh4VarL = this.b.g(this.a.a).l();
            this.c = hh4VarL;
        }
        return hh4VarL;
    }

    public g3d(pg4 pg4Var, byte[] bArr) {
        this.b = pg4Var;
        this.a = new vm3(hrd.e(bArr));
    }
}
