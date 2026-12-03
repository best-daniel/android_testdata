package defpackage;

import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cf1 implements af1 {
    public final int X;
    public final c90 Y;
    public final llc a;
    public final ye1 b;
    public final kd1 c;
    public final plc d;
    public final tg1 e;
    public final String f;
    public bd1 g;

    public cf1(wf wfVar, llc llcVar, ye1 ye1Var, kd1 kd1Var, plc plcVar, tg1 tg1Var) {
        wfVar.getClass();
        llcVar.getClass();
        ye1Var.getClass();
        kd1Var.getClass();
        plcVar.getClass();
        tg1Var.getClass();
        this.a = llcVar;
        this.b = ye1Var;
        this.c = kd1Var;
        this.d = plcVar;
        this.e = tg1Var;
        String str = wfVar.b;
        this.f = str;
        dd1 dd1Var = ed1.a;
        dd1Var.getClass();
        this.g = dd1Var;
        f90 f90Var = df1.a;
        f90Var.getClass();
        this.X = f90.b.incrementAndGet(f90Var);
        this.Y = xud.b(false);
        if (s9f.n(3, "CXCP")) {
            Log.d("CXCP", "Created " + this + " for " + ((Object) te1.b(str)));
        }
    }

    @Override // defpackage.af1
    public final fh8 b() {
        return this.e.b;
    }

    @Override // defpackage.af1
    public final void c() {
        if (s9f.n(3, "CXCP")) {
            Log.d("CXCP", this + " received removed signal. Cleaning up.");
        }
        if (this.Y.a()) {
            wye.e(this.d.a, null, null, new bf1(this, null, 0), 3);
        }
    }

    @Override // defpackage.fkc
    public final void d(gkc gkcVar) {
        llc llcVar = this.a;
        llcVar.getClass();
        synchronized (llcVar.k) {
            if (llcVar.l.contains(gkcVar)) {
                llcVar.j(llcVar.l);
            }
        }
    }

    @Override // defpackage.fkc
    public final void f(gkc gkcVar) {
        llc llcVar = this.a;
        llcVar.getClass();
        synchronized (llcVar.k) {
            if (llcVar.m.add(gkcVar)) {
                llcVar.k();
            }
        }
    }

    @Override // defpackage.af1
    public final kd1 g() {
        return this.c;
    }

    @Override // defpackage.af1
    public final bd1 h() {
        return this.g;
    }

    @Override // defpackage.fkc
    public final void i(gkc gkcVar) {
        llc llcVar = this.a;
        llcVar.getClass();
        synchronized (llcVar.k) {
            if (llcVar.l.contains(gkcVar)) {
                llcVar.k();
            }
        }
    }

    @Override // defpackage.af1
    public final void j(bd1 bd1Var) {
        bd1 bd1Var2;
        if (bd1Var == null) {
            bd1Var2 = ed1.a;
            bd1Var2.getClass();
        } else {
            bd1Var2 = bd1Var;
        }
        this.g = bd1Var2;
        if (bd1Var != null) {
            bd1Var.w();
        }
        synchronized (this.a.k) {
        }
    }

    @Override // defpackage.af1
    public final void k(boolean z) {
        llc llcVar = this.a;
        synchronized (llcVar.k) {
            llcVar.n = z;
            lkc lkcVarG = llcVar.g();
            if (lkcVarG != null) {
                wye.e(lkcVarG.b.e, null, null, new kr0(null, lkcVarG, z), 3);
            }
        }
    }

    @Override // defpackage.af1
    public final boolean l() {
        return this.Y.b();
    }

    @Override // defpackage.af1
    public final void m(ArrayList arrayList) {
        this.a.f(jv2.v0(arrayList));
    }

    @Override // defpackage.af1
    public final void n(ArrayList arrayList) {
        this.a.c(jv2.v0(arrayList));
    }

    @Override // defpackage.af1
    public final void p(boolean z) {
        llc llcVar = this.a;
        synchronized (llcVar.k) {
            llcVar.p = z;
        }
    }

    @Override // defpackage.af1
    public final ye1 q() {
        return this.b;
    }

    @Override // defpackage.fkc
    public final void r(gkc gkcVar) {
        llc llcVar = this.a;
        llcVar.getClass();
        synchronized (llcVar.k) {
            if (llcVar.m.remove(gkcVar)) {
                llcVar.k();
            }
        }
    }

    @Override // defpackage.af1
    public final n67 release() {
        return i0f.b(new gh3(wye.e(this.d.a, null, null, new bf1(this, null, 1), 3), 0));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CameraInternalAdapter<");
        sb.append((Object) te1.b(this.f));
        sb.append('(');
        return ch0.h(this.X, ")>", sb);
    }
}
