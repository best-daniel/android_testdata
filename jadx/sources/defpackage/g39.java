package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.b;
import androidx.media3.common.util.GlUtil$GlException;
import androidx.media3.exoplayer.video.VideoSink$VideoSinkException;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g39 implements irc {
    public final int a;
    public b66 b;
    public b c;
    public int d;
    public long e;
    public long f;
    public int g;
    public grc h;
    public Executor i;
    public boolean j;
    public final /* synthetic */ j39 k;

    public g39(j39 j39Var, Context context) {
        this.k = j39Var;
        this.a = mmc.E(context) ? 1 : 5;
        f45 f45Var = b66.b;
        this.b = up9.e;
        this.f = -9223372036854775807L;
        this.h = grc.a;
        this.i = j39.B;
    }

    @Override // defpackage.irc
    public final void a() {
        long j = this.f;
        j39 j39Var = this.k;
        j39Var.x = j;
        if (j39Var.w >= j) {
            j39Var.e.a();
            j39Var.y = true;
        }
    }

    @Override // defpackage.irc
    public final boolean b() {
        if (!this.j) {
            return false;
        }
        j39 j39Var = this.k;
        return j39Var.u == 0 && j39Var.y && j39Var.e.b();
    }

    @Override // defpackage.irc
    public final void c() {
        if (this.j) {
            j39 j39Var = this.k;
            long j = j39Var.w;
            j39Var.f(false);
            qqc qqcVar = j39Var.p;
            qqcVar.getClass();
            qqcVar.c();
            j39Var.w = j;
        }
    }

    @Override // defpackage.irc
    public final boolean d() {
        return this.j;
    }

    @Override // defpackage.irc
    public final boolean e(long j, hrc hrcVar) {
        int i;
        crf.q(this.j);
        long j2 = j + this.e;
        j39 j39Var = this.k;
        jqc jqcVar = j39Var.j;
        long j3 = jqcVar.a;
        long j4 = j3 == -9223372036854775807L ? -9223372036854775807L : (long) (((j2 - j3) * jqcVar.c) + jqcVar.b);
        if (j4 != -9223372036854775807L) {
            long j5 = j39Var.i;
            if (j5 != -9223372036854775807L && j4 < j5 && (i = this.g) < 2) {
                this.g = i + 1;
                ((it7) hrcVar).b();
                return true;
            }
        }
        int i2 = j39Var.z;
        if (i2 != -1 && i2 == j39Var.A) {
            qqc qqcVar = j39Var.p;
            qqcVar.getClass();
            if (qqcVar.e(0) < this.a) {
                qqc qqcVar2 = j39Var.p;
                qqcVar2.getClass();
                if (qqcVar2.d(0)) {
                    this.f = j2;
                    ((it7) hrcVar).a(j2 * 1000);
                    this.g = 0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.irc
    public final void f() {
        j39 j39Var = this.k;
        if (j39Var.d) {
            j39Var.e.f();
        }
    }

    @Override // defpackage.irc
    public final void g() {
        j39 j39Var = this.k;
        if (j39Var.d) {
            j39Var.e.g();
        }
    }

    @Override // defpackage.irc
    public final Surface getInputSurface() {
        crf.q(this.j);
        qqc qqcVar = this.k.p;
        qqcVar.getClass();
        return qqcVar.j(0);
    }

    @Override // defpackage.irc
    public final void h(long j) {
        this.e = j;
    }

    @Override // defpackage.irc
    public final void i(int i) {
        this.k.e.i(i);
    }

    @Override // defpackage.irc
    public final void j(float f) {
        j39 j39Var = this.k;
        j39Var.j.c(f);
        j39Var.e.j(f);
    }

    @Override // defpackage.irc
    public final void k() {
        a8b a8bVar = a8b.c;
        int i = a8bVar.a;
        int i2 = a8bVar.b;
        j39 j39Var = this.k;
        j39Var.g(null, i, i2);
        j39Var.t = null;
    }

    @Override // defpackage.irc
    public final void l(ht7 ht7Var) {
        this.h = ht7Var;
        this.i = n74.a;
    }

    @Override // defpackage.irc
    public final void m(boolean z) {
        boolean z2 = this.j;
        j39 j39Var = this.k;
        if (z2) {
            qqc qqcVar = j39Var.p;
            qqcVar.getClass();
            qqcVar.flush();
        }
        this.f = -9223372036854775807L;
        j39Var.f(z);
    }

    @Override // defpackage.irc
    public final void n(List list) {
        if (this.b.equals(list)) {
            return;
        }
        this.b = b66.q(list);
        b bVar = this.c;
        if (bVar != null) {
            w(bVar);
        }
    }

    @Override // defpackage.irc
    public final void o(int i, long j, b bVar, List list) {
        crf.q(this.j);
        this.b = b66.q(list);
        this.d = 1;
        this.c = bVar;
        j39 j39Var = this.k;
        j39Var.x = -9223372036854775807L;
        j39Var.y = false;
        w(bVar);
        long j2 = this.f;
        boolean z = j2 == -9223372036854775807L;
        if (j39Var.d || z) {
            long j3 = z ? -4611686018427387904L : 1 + j2;
            j39Var.k.f(new i39(this.e + j, i, j3), j3);
        }
    }

    @Override // defpackage.irc
    public final void p(long j, long j2) {
        this.k.e.p(j + this.e, j2);
    }

    @Override // defpackage.irc
    public final void q(boolean z) {
        j39 j39Var = this.k;
        if (j39Var.d) {
            j39Var.e.q(z);
        }
    }

    @Override // defpackage.irc
    public final boolean r(boolean z) {
        boolean z2 = false;
        boolean z3 = z && this.j;
        j39 j39Var = this.k;
        lx3 lx3Var = j39Var.e;
        if (z3 && j39Var.u == 0) {
            z2 = true;
        }
        return lx3Var.a.b(z2);
    }

    @Override // defpackage.irc
    public final void release() {
        j39 j39Var = this.k;
        if (j39Var.v == 2) {
            return;
        }
        hxb hxbVar = j39Var.o;
        if (hxbVar != null) {
            hxbVar.a.removeCallbacksAndMessages(null);
        }
        qqc qqcVar = j39Var.p;
        if (qqcVar != null) {
            qqcVar.release();
        }
        j39Var.t = null;
        j39Var.v = 2;
    }

    @Override // defpackage.irc
    public final void s(ypc ypcVar) {
        j39 j39Var = this.k;
        j39Var.q = ypcVar;
        j39Var.e.k = ypcVar;
    }

    @Override // defpackage.irc
    public final void t(Surface surface, a8b a8bVar) {
        j39 j39Var = this.k;
        Pair pair = j39Var.t;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((a8b) j39Var.t.second).equals(a8bVar)) {
            return;
        }
        j39Var.t = Pair.create(surface, a8bVar);
        j39Var.g(surface, a8bVar.a, a8bVar.b);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0047 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0049 A[Catch: GlUtil$GlException -> 0x0043, TryCatch #0 {GlUtil$GlException -> 0x0043, blocks: (B:14:0x002b, B:16:0x0031, B:18:0x0037, B:23:0x0049, B:28:0x005a, B:33:0x007c, B:25:0x0050), top: B:52:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:24:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0050 A[Catch: GlUtil$GlException -> 0x0043, TryCatch #0 {GlUtil$GlException -> 0x0043, blocks: (B:14:0x002b, B:16:0x0031, B:18:0x0037, B:23:0x0049, B:28:0x005a, B:33:0x007c, B:25:0x0050), top: B:52:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    /* JADX WARN: Code duplicated, block: B:28:0x005a A[Catch: GlUtil$GlException -> 0x0043, TryCatch #0 {GlUtil$GlException -> 0x0043, blocks: (B:14:0x002b, B:16:0x0031, B:18:0x0037, B:23:0x0049, B:28:0x005a, B:33:0x007c, B:25:0x0050), top: B:52:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    /* JADX WARN: Code duplicated, block: B:33:0x007c A[Catch: GlUtil$GlException -> 0x0043, TRY_LEAVE, TryCatch #0 {GlUtil$GlException -> 0x0043, blocks: (B:14:0x002b, B:16:0x0031, B:18:0x0037, B:23:0x0049, B:28:0x005a, B:33:0x007c, B:25:0x0050), top: B:52:0x002b }] */
    /* JADX WARN: Instruction removed from duplicated block: B:28:0x005a, please report this as an issue */
    @Override // defpackage.irc
    public final boolean u(b bVar) throws VideoSink$VideoSinkException {
        boolean zW;
        crf.q(!this.j);
        j39 j39Var = this.k;
        lx3 lx3Var = j39Var.e;
        crf.q(j39Var.v == 0);
        tv2 tv2VarA = bVar.H;
        if (tv2VarA == null || !tv2VarA.f()) {
            tv2VarA = tv2.h;
        }
        int i = tv2VarA.c;
        if (i == 7) {
            try {
                if (Build.VERSION.SDK_INT >= 34 || !u2f.v()) {
                    if (i == 6) {
                        zW = u2f.v();
                    } else if (i == 7) {
                        zW = u2f.w("EGL_EXT_gl_colorspace_bt2020_hlg");
                    } else {
                        zW = true;
                    }
                    if (!zW) {
                        Locale locale = Locale.US;
                        q8f.B("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
                        tv2VarA = tv2.h;
                    } else if (i != 2 || i == 10) {
                        tv2VarA = tv2.h;
                    }
                } else {
                    sv2 sv2VarA = tv2VarA.a();
                    sv2VarA.c = 6;
                    tv2VarA = sv2VarA.a();
                }
            } catch (GlUtil$GlException e) {
                throw new VideoSink$VideoSinkException(e, bVar);
            }
        } else {
            if (i == 6) {
                zW = u2f.v();
            } else if (i == 7) {
                zW = u2f.w("EGL_EXT_gl_colorspace_bt2020_hlg");
            } else {
                zW = true;
            }
            if (!zW) {
                Locale locale2 = Locale.US;
                q8f.B("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
                tv2VarA = tv2.h;
            } else if (i != 2) {
                tv2VarA = tv2.h;
            } else {
                tv2VarA = tv2.h;
            }
        }
        tv2 tv2Var = tv2VarA;
        dxb dxbVar = j39Var.g;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        hxb hxbVarA = dxbVar.a(looperMyLooper, null);
        j39Var.o = hxbVarA;
        try {
            qqc qqcVarA = j39Var.b.a(j39Var.a, tv2Var, j39Var, new bu4(hxbVarA, 0), 0L, false);
            j39Var.p = qqcVarA;
            qqcVarA.g(j39Var.n);
            j39Var.p.h(j39Var.m);
            j39Var.p.b();
            Pair pair = j39Var.t;
            if (pair != null) {
                Surface surface = (Surface) pair.first;
                a8b a8bVar = (a8b) pair.second;
                j39Var.g(surface, a8bVar.a, a8bVar.b);
            }
            lx3Var.getClass();
            e39 e39Var = new e39(j39Var);
            hxb hxbVar = j39Var.o;
            Objects.requireNonNull(hxbVar);
            bu4 bu4Var = new bu4(hxbVar, 1);
            lx3Var.i = e39Var;
            lx3Var.j = bu4Var;
            j39Var.v = 1;
            try {
                qqc qqcVar = j39Var.p;
                qqcVar.getClass();
                qqcVar.i(0);
                j39Var.A++;
                this.j = true;
                return true;
            } catch (VideoFrameProcessingException e2) {
                throw new VideoSink$VideoSinkException(e2, bVar);
            }
        } catch (VideoFrameProcessingException e3) {
            throw new VideoSink$VideoSinkException(e3, bVar);
        }
    }

    @Override // defpackage.irc
    public final void v() {
        j39 j39Var = this.k;
        lx3 lx3Var = j39Var.e;
        if (j39Var.k.Y() == 0) {
            lx3Var.v();
            return;
        }
        w0 w0Var = new w0();
        boolean z = true;
        while (j39Var.k.Y() > 0) {
            i39 i39Var = (i39) j39Var.k.P();
            i39Var.getClass();
            if (z) {
                int i = i39Var.b;
                if (i == 0 || i == 1) {
                    i39Var = new i39(i39Var.a, 0, i39Var.c);
                } else {
                    lx3Var.v();
                }
                z = false;
            }
            w0Var.f(i39Var, i39Var.c);
        }
        j39Var.k = w0Var;
    }

    public final void w(b bVar) {
        e75 e75VarA = bVar.a();
        tv2 tv2Var = bVar.H;
        if (tv2Var == null || !tv2Var.f()) {
            tv2Var = tv2.h;
        }
        e75VarA.G = tv2Var;
        b bVar2 = new b(e75VarA);
        int i = this.d != 1 ? 2 : 1;
        qqc qqcVar = this.k.p;
        qqcVar.getClass();
        qqcVar.f(0, i, bVar2, this.b, 0L);
    }
}
