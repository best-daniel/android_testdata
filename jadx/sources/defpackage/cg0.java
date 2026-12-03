package defpackage;

import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cg0 {
    public boolean A;
    public long B;
    public final vz9 a;
    public final dxb b;
    public final long[] c;
    public final AudioTrack d;
    public final int e;
    public final long f;
    public final boolean g;
    public final uf0 h;
    public float i;
    public long j;
    public long k;
    public long l;
    public Method m;
    public long n;
    public long o;
    public long p;
    public long q;
    public long r;
    public int s;
    public int t;
    public long u;
    public long v;
    public long w;
    public long x;
    public long y;
    public long z;

    public cg0(vz9 vz9Var, dxb dxbVar, AudioTrack audioTrack, int i, int i2, int i3) {
        this.a = vz9Var;
        this.b = dxbVar;
        this.d = audioTrack;
        try {
            this.m = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.c = new long[10];
        this.z = -9223372036854775807L;
        this.y = -9223372036854775807L;
        this.h = new uf0(audioTrack, vz9Var);
        int sampleRate = audioTrack.getSampleRate();
        this.e = sampleRate;
        boolean zD = mmc.D(i);
        this.g = zD;
        this.f = zD ? mmc.N(sampleRate, i3 / i2) : -9223372036854775807L;
        this.q = 0L;
        this.r = 0L;
        this.A = false;
        this.B = 0L;
        this.u = -9223372036854775807L;
        this.v = -9223372036854775807L;
        this.o = 0L;
        this.n = 0L;
        this.i = 1.0f;
        this.j = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0064  */
    /* JADX WARN: Code duplicated, block: B:27:0x0068  */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    public final long a() {
        long j;
        if (this.u != -9223372036854775807L) {
            return Math.min(this.x, c());
        }
        this.b.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.p >= 5) {
            AudioTrack audioTrack = this.d;
            int playState = audioTrack.getPlayState();
            if (playState != 1) {
                long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
                if (Build.VERSION.SDK_INT > 29) {
                    j = this.q;
                    if (j > playbackHeadPosition) {
                        if (this.A) {
                            this.B += j;
                            this.A = false;
                        } else {
                            this.r++;
                        }
                    }
                    this.q = playbackHeadPosition;
                } else if (playbackHeadPosition != 0 || this.q <= 0 || playState != 3) {
                    this.v = -9223372036854775807L;
                    j = this.q;
                    if (j > playbackHeadPosition) {
                        if (this.A) {
                            this.B += j;
                            this.A = false;
                        } else {
                            this.r++;
                        }
                    }
                    this.q = playbackHeadPosition;
                } else if (this.v == -9223372036854775807L) {
                    this.v = jElapsedRealtime;
                }
            }
            this.p = jElapsedRealtime;
        }
        return this.q + this.B + (this.r << 32);
    }

    public final long b(long j) {
        long jT;
        int i = this.t;
        int i2 = this.e;
        if (i == 0) {
            jT = this.u != -9223372036854775807L ? mmc.N(i2, c()) : mmc.N(i2, a());
        } else {
            jT = mmc.t(this.i, j + this.k);
        }
        long jMax = Math.max(0L, jT - this.n);
        return this.u != -9223372036854775807L ? Math.min(mmc.N(i2, this.x), jMax) : jMax;
    }

    public final long c() {
        if (this.d.getPlayState() == 2) {
            return this.w;
        }
        this.b.getClass();
        return this.w + mmc.l(this.e, mmc.t(this.i, mmc.I(SystemClock.elapsedRealtime()) - this.u));
    }

    public final void d(long j) {
        long j2 = this.j;
        if (j2 == -9223372036854775807L || j < j2) {
            return;
        }
        long jV = mmc.v(this.i, j - j2);
        this.b.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis() - mmc.T(jV);
        this.j = -9223372036854775807L;
        u67 u67Var = ((zf0) this.a.b).i;
        u67Var.getClass();
        if (Thread.currentThread() == ((Thread) u67Var.c)) {
            u67Var.h(-1, new r67() { // from class: xf0
                @Override // defpackage.r67
                public final void invoke(Object obj) {
                    d26 d26Var;
                    yr3 yr3Var = (yr3) obj;
                    bs3 bs3Var = yr3Var.a;
                    if (yr3Var == bs3Var.j && (d26Var = bs3Var.n) != null) {
                        ys7 ys7Var = (ys7) d26Var.b;
                        ys7Var.i3 = true;
                        ze0 ze0Var = ys7Var.W2;
                        Handler handler = ze0Var.a;
                        if (handler != null) {
                            handler.post(new xe0(ze0Var, jCurrentTimeMillis));
                        }
                    }
                }
            });
        }
    }

    public final void e() {
        this.k = 0L;
        this.t = 0;
        this.s = 0;
        this.l = 0L;
        this.y = -9223372036854775807L;
        this.z = -9223372036854775807L;
    }
}
