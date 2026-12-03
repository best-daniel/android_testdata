package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bj1 implements ss9, xh5 {
    public final long a;
    public final h90 b;
    public bi5 c;

    public bj1(long j) {
        this.a = j;
        if (j <= 0) {
            oq3.n("Failed requirement.");
            throw null;
        }
        h90 h90Var = new h90();
        h90Var.a = 0L;
        this.b = h90Var;
    }

    @Override // defpackage.ss9
    public final void C(mt9 mt9Var, long j, zm zmVar) {
        long j2;
        long j3;
        h90 h90Var = this.b;
        do {
            j2 = h90Var.a;
            j3 = j2 != -1 ? 1 + j2 : -1L;
        } while (!h90.b.compareAndSet(h90Var, j2, j3));
        if (j3 == this.a) {
            Log.w("CXCP", "Capture processing is now enabled for " + this.c + " after " + j3 + " frames.");
            bi5 bi5Var = this.c;
            bi5Var.getClass();
            bi5Var.u(true);
        }
    }

    @Override // defpackage.xh5
    public final void a() {
        long j;
        h90 h90Var = this.b;
        do {
            j = h90Var.a;
        } while (!h90.b.compareAndSet(h90Var, j, j != -1 ? 0L : -1L));
        bi5 bi5Var = this.c;
        bi5Var.getClass();
        bi5Var.u(false);
        StringBuilder sb = new StringBuilder("Capture processing has been disabled for ");
        bi5 bi5Var2 = this.c;
        bi5Var2.getClass();
        sb.append(bi5Var2);
        sb.append(" until ");
        sb.append(this.a);
        sb.append(" frames have been completed.");
        Log.w("CXCP", sb.toString());
    }

    @Override // defpackage.xh5
    public final void b() {
        this.b.a = -1L;
        bi5 bi5Var = this.c;
        bi5Var.getClass();
        bi5Var.u(false);
    }

    @Override // defpackage.xh5
    public final void d() {
    }
}
