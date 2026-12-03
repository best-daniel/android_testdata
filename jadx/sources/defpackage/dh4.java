package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dh4 implements d69 {
    public boolean a;
    public boolean b;
    public Object c;

    @Override // defpackage.d69
    public e69 e(e69 e69Var) {
        hh4 hh4Var = (hh4) this.c;
        nnc nncVar = e69Var instanceof nnc ? (nnc) e69Var : null;
        if (nncVar == null) {
            nncVar = new nnc();
            nncVar.a = false;
            nncVar.b = false;
            nncVar.c = false;
        }
        if (!nncVar.a) {
            if (!nncVar.b) {
                if (!this.a && !hh4Var.n()) {
                    nncVar.a = true;
                    return nncVar;
                }
                nncVar.b = true;
            }
            if (this.b && !nncVar.c) {
                if (!hh4Var.o()) {
                    nncVar.a = true;
                    return nncVar;
                }
                nncVar.c = true;
            }
        }
        return nncVar;
    }
}
