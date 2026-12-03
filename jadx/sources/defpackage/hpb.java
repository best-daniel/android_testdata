package defpackage;

import android.os.SystemClock;
import androidx.media3.common.util.StuckPlayerException;
import androidx.media3.exoplayer.ExoPlaybackException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hpb {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final /* synthetic */ i9 e;

    public hpb(i9 i9Var, int i) {
        this.e = i9Var;
        this.a = i;
    }

    public final void a() {
        i9 i9Var = this.e;
        hxb hxbVar = (hxb) i9Var.g;
        cu4 cu4Var = (cu4) i9Var.b;
        int iR0 = cu4Var.R0();
        if (!cu4Var.P0() || cu4Var.Q0() == 1 || cu4Var.Q0() == 4 || iR0 == 0 || iR0 == 1) {
            if (this.c) {
                hxbVar.g(4);
            }
            this.c = false;
            return;
        }
        ((dxb) i9Var.e).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.c;
        int i = this.a;
        if (z && this.b == iR0) {
            if (jElapsedRealtime - this.d >= i) {
                ((yt4) i9Var.d).a.o1(new ExoPlaybackException(2, new StuckPlayerException(4, i), 1003));
                return;
            }
            return;
        }
        this.c = true;
        this.d = jElapsedRealtime;
        this.b = iR0;
        hxbVar.g(4);
        hxbVar.i(4, i);
    }
}
