package defpackage;

import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dce extends d3e {
    public final l3e a;
    public final v1e b;
    public final Executor c;
    public final z71 d;
    public final p2e e;
    public u1e f;
    public y1e g;

    public dce(l3e l3eVar, lce lceVar, Executor executor, z71 z71Var, u1e u1eVar) {
        this.a = l3eVar;
        this.b = lceVar;
        this.d = z71Var;
        Executor executor2 = u1eVar.b;
        executor = executor2 != null ? executor2 : executor;
        this.c = executor;
        s1e s1eVarD = u1e.d(u1eVar);
        s1eVarD.b = executor;
        this.f = new u1e(s1eVarD);
        Logger logger = p2e.a;
        p2e p2eVarC = n2e.a.c();
        this.e = p2eVarC == null ? p2e.b : p2eVarC;
    }

    @Override // defpackage.d3e, defpackage.y1e
    public final void a(x1e x1eVar, y5e y5eVar) {
        u1e u1eVar = this.f;
        zbe zbeVar = sce.h0;
        z71 z71Var = this.d;
        new cee(z71Var, y5eVar, u1eVar, zbeVar);
        u5c u5cVarA = this.a.a();
        f7e f7eVar = (f7e) u5cVarA.b;
        if (!f7eVar.g()) {
            this.c.execute(new l9e(this, x1eVar, abe.g(f7eVar)));
            this.g = sce.i0;
            return;
        }
        dde ddeVar = (dde) u5cVarA.c;
        bde bdeVar = (bde) ddeVar.b.get((String) z71Var.c);
        if (bdeVar == null) {
            bdeVar = (bde) ddeVar.c.get((String) z71Var.d);
        }
        if (bdeVar == null) {
            bdeVar = ddeVar.a;
        }
        if (bdeVar != null) {
            this.f = this.f.a(bde.g, bdeVar);
        }
        y1e y1eVarD = this.b.d(z71Var, this.f);
        this.g = y1eVarD;
        y1eVarD.a(x1eVar, y5eVar);
    }

    @Override // defpackage.x6e, defpackage.y1e
    public final void e(String str, Throwable th) {
        y1e y1eVar = this.g;
        if (y1eVar != null) {
            y1eVar.e(str, th);
        }
    }

    @Override // defpackage.x6e
    public final y1e f() {
        return this.g;
    }
}
