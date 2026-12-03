package defpackage;

import android.os.SystemClock;
import androidx.media3.common.util.StuckPlayerException;
import androidx.media3.exoplayer.ExoPlaybackException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fpb {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final /* synthetic */ i9 h;

    public fpb(i9 i9Var, int i) {
        this.h = i9Var;
        this.a = i;
    }

    public final void a() {
        i9 i9Var = this.h;
        hxb hxbVar = (hxb) i9Var.g;
        cu4 cu4Var = (cu4) i9Var.b;
        if (!cu4Var.O()) {
            if (this.f) {
                hxbVar.g(2);
            }
            this.f = false;
            return;
        }
        b8c b8cVarL0 = cu4Var.L0();
        Object objL = b8cVarL0.p() ? null : b8cVarL0.l(cu4Var.I0());
        int iF0 = cu4Var.F0();
        int iG0 = cu4Var.G0();
        long jJ0 = cu4Var.J0();
        if (objL != null && iF0 == -1) {
            jJ0 -= mmc.T(b8cVarL0.g(objL, (z7c) i9Var.f).e);
        }
        ((dxb) i9Var.e).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(objL, this.b) && iF0 == this.c && iG0 == this.d && jJ0 == this.e) {
            if (jElapsedRealtime - this.g >= i) {
                ((yt4) i9Var.d).a.o1(new ExoPlaybackException(2, new StuckPlayerException(2, i), 1003));
                return;
            }
            return;
        }
        this.f = true;
        this.g = jElapsedRealtime;
        this.b = objL;
        this.c = iF0;
        this.d = iG0;
        this.e = jJ0;
        hxbVar.g(2);
        hxbVar.i(2, i);
    }
}
