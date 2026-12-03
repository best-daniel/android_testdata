package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fkb implements us7 {
    public final dxb a;
    public boolean b;
    public long c;
    public long d;
    public b39 e = b39.d;

    public fkb(dxb dxbVar) {
        this.a = dxbVar;
    }

    public final void a(long j) {
        this.c = j;
        if (this.b) {
            this.a.getClass();
            this.d = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (this.b) {
            return;
        }
        this.a.getClass();
        this.d = SystemClock.elapsedRealtime();
        this.b = true;
    }

    @Override // defpackage.us7
    public final void g(b39 b39Var) {
        if (this.b) {
            a(l());
        }
        this.e = b39Var;
    }

    @Override // defpackage.us7
    public final long l() {
        long j = this.c;
        if (!this.b) {
            return j;
        }
        this.a.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.d;
        b39 b39Var = this.e;
        return (b39Var.a == 1.0f ? mmc.I(jElapsedRealtime) : jElapsedRealtime * ((long) b39Var.c)) + j;
    }

    @Override // defpackage.us7
    public final b39 w() {
        return this.e;
    }
}
