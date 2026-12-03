package defpackage;

import android.os.SystemClock;
import androidx.media3.common.util.StuckPlayerException;
import androidx.media3.exoplayer.ExoPlaybackException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class epb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final /* synthetic */ i9 i;

    public epb(i9 i9Var, int i) {
        this.i = i9Var;
        this.a = i;
    }

    public final void a() {
        long jD0;
        if (((cu4) this.i.b).Q0() != 2 || !((cu4) this.i.b).P0() || ((cu4) this.i.b).R0() != 0) {
            if (this.g) {
                ((hxb) this.i.g).g(1);
            }
            this.g = false;
            return;
        }
        b8c b8cVarL0 = ((cu4) this.i.b).L0();
        Object objL = b8cVarL0.p() ? null : b8cVarL0.l(((cu4) this.i.b).I0());
        int iF0 = ((cu4) this.i.b).F0();
        int iG0 = ((cu4) this.i.b).G0();
        cu4 cu4Var = (cu4) this.i.b;
        cu4Var.t1();
        if (cu4Var.U0()) {
            a39 a39Var = cu4Var.B2;
            jD0 = a39Var.k.equals(a39Var.b) ? mmc.T(cu4Var.B2.q) : cu4Var.O0();
        } else {
            jD0 = cu4Var.D0();
        }
        long jMax = Math.max(0L, jD0 - ((cu4) this.i.b).J0());
        cu4 cu4Var2 = (cu4) this.i.b;
        cu4Var2.t1();
        long jMax2 = Math.max(0L, mmc.T(cu4Var2.B2.r) - jMax);
        if (objL != null && iF0 == -1) {
            jD0 -= mmc.T(b8cVarL0.g(objL, (z7c) this.i.f).e);
        }
        ((dxb) this.i.e).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.g && Objects.equals(objL, this.b) && iF0 == this.c && iG0 == this.d && jD0 == this.e && jMax2 == this.f) {
            long j = jElapsedRealtime - this.h;
            int i = this.a;
            if (j >= i) {
                ((yt4) this.i.d).a.o1(new ExoPlaybackException(2, new StuckPlayerException(1, i), 1003));
                return;
            }
            return;
        }
        this.g = true;
        this.h = jElapsedRealtime;
        this.b = objL;
        this.c = iF0;
        this.d = iG0;
        this.e = jD0;
        this.f = jMax2;
        ((hxb) this.i.g).g(1);
        ((hxb) this.i.g).i(1, this.a);
    }
}
