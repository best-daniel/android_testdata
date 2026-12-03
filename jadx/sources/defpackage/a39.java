package defpackage;

import android.os.SystemClock;
import androidx.media3.exoplayer.ExoPlaybackException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a39 {
    public static final mu7 u = new mu7(new Object());
    public final b8c a;
    public final mu7 b;
    public final long c;
    public final long d;
    public final int e;
    public final ExoPlaybackException f;
    public final boolean g;
    public final gbc h;
    public final rbc i;
    public final List j;
    public final mu7 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final b39 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public a39(b8c b8cVar, mu7 mu7Var, long j, long j2, int i, ExoPlaybackException exoPlaybackException, boolean z, gbc gbcVar, rbc rbcVar, List list, mu7 mu7Var2, boolean z2, int i2, int i3, b39 b39Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = b8cVar;
        this.b = mu7Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = exoPlaybackException;
        this.g = z;
        this.h = gbcVar;
        this.i = rbcVar;
        this.j = list;
        this.k = mu7Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = b39Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static a39 k(rbc rbcVar) {
        y7c y7cVar = b8c.a;
        gbc gbcVar = gbc.d;
        f45 f45Var = b66.b;
        up9 up9Var = up9.e;
        b39 b39Var = b39.d;
        mu7 mu7Var = u;
        return new a39(y7cVar, mu7Var, -9223372036854775807L, 0L, 1, null, false, gbcVar, rbcVar, up9Var, mu7Var, false, 1, 0, b39Var, 0L, 0L, 0L, 0L, false);
    }

    public final a39 a() {
        return new a39(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final a39 b(boolean z) {
        return new a39(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final a39 c(mu7 mu7Var) {
        return new a39(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, mu7Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final a39 d(mu7 mu7Var, long j, long j2, long j3, long j4, gbc gbcVar, rbc rbcVar, List list) {
        return new a39(this.a, mu7Var, j2, j3, this.e, this.f, this.g, gbcVar, rbcVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final a39 e(int i, int i2, boolean z) {
        return new a39(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final a39 f(ExoPlaybackException exoPlaybackException) {
        return new a39(this.a, this.b, this.c, this.d, this.e, exoPlaybackException, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final a39 g(b39 b39Var) {
        return new a39(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, b39Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final a39 h(int i) {
        return new a39(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final a39 i(boolean z) {
        return new a39(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final a39 j(b8c b8cVar) {
        return new a39(b8cVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final long l() {
        long j;
        long j2;
        if (!m()) {
            return this.s;
        }
        do {
            j = this.t;
            j2 = this.s;
        } while (j != this.t);
        return mmc.I(mmc.T(j2) + ((long) ((SystemClock.elapsedRealtime() - j) * this.o.a)));
    }

    public final boolean m() {
        return this.e == 3 && this.l && this.n == 0;
    }
}
