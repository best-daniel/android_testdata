package defpackage;

import android.net.Uri;
import android.os.Looper;
import androidx.media3.common.b;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fd9 extends bq0 {
    public final ip3 i;
    public final x95 j;
    public final ge4 k;
    public final gj4 l;
    public final b m;
    public boolean n = true;
    public long o = -9223372036854775807L;
    public boolean p;
    public boolean q;
    public boolean r;
    public ds3 s;
    public xt7 t;

    public fd9(xt7 xt7Var, ip3 ip3Var, x95 x95Var, ge4 ge4Var, gj4 gj4Var, b bVar) {
        this.t = xt7Var;
        this.i = ip3Var;
        this.j = x95Var;
        this.k = ge4Var;
        this.l = gj4Var;
        this.m = bVar;
    }

    @Override // defpackage.bq0
    public final eu7 a(mu7 mu7Var, zr2 zr2Var, long j) {
        kp3 kp3VarB = this.i.B();
        ds3 ds3Var = this.s;
        if (ds3Var != null) {
            kp3VarB.A(ds3Var);
        }
        ut7 ut7Var = g().b;
        ut7Var.getClass();
        Uri uri = ut7Var.a;
        this.g.getClass();
        return new cd9(uri, kp3VarB, new b20((lw4) this.j.b), this.k, new de4(this.d.c, 0, mu7Var), this.l, new de4(this.c.c, 0, mu7Var), this, zr2Var, this.m, mmc.I(ut7Var.e), null);
    }

    @Override // defpackage.bq0
    public final synchronized xt7 g() {
        return this.t;
    }

    @Override // defpackage.bq0
    public final void k(ds3 ds3Var) {
        this.s = ds3Var;
        Looper.myLooper().getClass();
        this.g.getClass();
        s();
    }

    @Override // defpackage.bq0
    public final void m(eu7 eu7Var) {
        cd9 cd9Var = (cd9) eu7Var;
        if (cd9Var.L1) {
            for (x8a x8aVar : cd9Var.I1) {
                x8aVar.i();
                vz9 vz9Var = x8aVar.h;
                if (vz9Var != null) {
                    vz9Var.E(x8aVar.e);
                    x8aVar.h = null;
                    x8aVar.g = null;
                }
            }
        }
        b20 b20Var = cd9Var.z1;
        a18 a18Var = (a18) b20Var.a;
        zd7 zd7Var = (zd7) b20Var.b;
        if (zd7Var != null) {
            zd7Var.a(true);
        }
        a18Var.execute(new i6(cd9Var, 19));
        ((s16) a18Var.c).accept((Executor) a18Var.b);
        cd9Var.E1.removeCallbacksAndMessages(null);
        cd9Var.F1 = null;
        cd9Var.g2 = true;
    }

    @Override // defpackage.bq0
    public final synchronized void r(xt7 xt7Var) {
        this.t = xt7Var;
    }

    public final void s() {
        b8c h7bVar = new h7b(this.o, this.p, this.q, g());
        if (this.n) {
            h7bVar = new dd9(h7bVar);
        }
        l(h7bVar);
    }

    public final void t(long j, jqa jqaVar, boolean z) {
        if (this.r && jqaVar.d()) {
            return;
        }
        this.r = !jqaVar.d();
        if (j == -9223372036854775807L) {
            j = this.o;
        }
        boolean zB = jqaVar.b();
        if (!this.n && this.o == j && this.p == zB && this.q == z) {
            return;
        }
        this.o = j;
        this.p = zB;
        this.q = z;
        this.n = false;
        s();
    }

    @Override // defpackage.bq0
    public final void i() {
    }

    @Override // defpackage.bq0
    public final void o() {
    }
}
