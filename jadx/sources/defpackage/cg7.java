package defpackage;

import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cg7 {
    public final clb a;
    public snc b;
    public z86 c;

    public cg7(b bVar) {
        bVar.getClass();
        this.a = anf.a(bVar);
    }

    public final b a() {
        z86 z86Var = this.c;
        if (z86Var != null) {
            ((obb) ((q58) z86Var.a)).k();
        }
        return (b) this.a.getValue();
    }

    public final void b(b bVar) {
        bVar.getClass();
        c(null, bVar);
    }

    public final void c(snc sncVar, b bVar) {
        bVar.getClass();
        clb clbVar = this.a;
        if (frf.l((b) clbVar.getValue(), bVar)) {
            return;
        }
        this.b = sncVar;
        clbVar.k(null, bVar);
        z86 z86Var = this.c;
        if (z86Var != null) {
            oe9.q((obb) ((q58) z86Var.a), 1);
        }
    }
}
