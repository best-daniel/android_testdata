package defpackage;

import android.os.SystemClock;
import androidx.media3.common.util.StuckPlayerException;
import androidx.media3.exoplayer.ExoPlaybackException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gpb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final /* synthetic */ i9 g;

    public gpb(i9 i9Var, int i) {
        this.g = i9Var;
        this.a = i;
    }

    public final void a() {
        long jO0;
        i9 i9Var = this.g;
        z7c z7cVar = (z7c) i9Var.f;
        hxb hxbVar = (hxb) i9Var.g;
        cu4 cu4Var = (cu4) i9Var.b;
        b8c b8cVarL0 = cu4Var.L0();
        Object objL = b8cVarL0.p() ? null : b8cVarL0.l(cu4Var.I0());
        int iF0 = cu4Var.F0();
        int iG0 = cu4Var.G0();
        long jJ0 = cu4Var.J0();
        if (objL == null || iF0 != -1) {
            jO0 = iF0 != -1 ? cu4Var.O0() : -9223372036854775807L;
        } else {
            b8cVarL0.g(objL, z7cVar);
            jJ0 -= mmc.T(z7cVar.e);
            jO0 = mmc.T(z7cVar.d);
        }
        boolean zO = cu4Var.O();
        if (!zO || jO0 == -9223372036854775807L || jJ0 < jO0) {
            hxbVar.g(3);
            if (zO && jO0 != -9223372036854775807L) {
                cu4Var.t1();
                hxbVar.i(3, (int) Math.ceil((jO0 - jJ0) / cu4Var.B2.o.a));
            }
            this.e = false;
            return;
        }
        ((dxb) i9Var.e).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.e;
        int i = this.a;
        if (z && Objects.equals(objL, this.b) && iF0 == this.c && iG0 == this.d) {
            if (jElapsedRealtime - this.f >= i) {
                ((yt4) i9Var.d).a.o1(new ExoPlaybackException(2, new StuckPlayerException(3, i), 1003));
                return;
            }
            return;
        }
        this.e = true;
        this.f = jElapsedRealtime;
        this.b = objL;
        this.c = iF0;
        this.d = iG0;
        hxbVar.g(3);
        hxbVar.i(3, i);
    }
}
