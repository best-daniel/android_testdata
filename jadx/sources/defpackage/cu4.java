package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import androidx.media3.common.IllegalSeekPositionException;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.ExoTimeoutException;
import androidx.media3.exoplayer.image.ImageOutput;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cu4 extends aq0 implements ExoPlayer {
    public final u67 A1;
    public au7 A2;
    public final CopyOnWriteArraySet B1;
    public a39 B2;
    public final z7c C1;
    public int C2;
    public final ArrayList D1;
    public long D2;
    public final boolean E1;
    public final lu7 F1;
    public final ur3 G1;
    public final Looper H1;
    public final ds3 I1;
    public final dxb J1;
    public final yt4 K1;
    public final zt4 L1;
    public final m30 M1;
    public final t53 N1;
    public final d76 O1;
    public final long P1;
    public final qc Q1;
    public final i9 R1;
    public final zr2 S1;
    public final hs3 T1;
    public final hs3 U1;
    public int V1;
    public boolean W1;
    public final dq0[] X;
    public int X1;
    public final tw3 Y;
    public int Y1;
    public final hxb Z;
    public boolean Z1;
    public boolean a2;
    public final rbc b;
    public i66 b2;
    public final l39 c;
    public final aka c2;
    public final q63 d;
    public q5b d2;
    public final Context e;
    public l39 e2;
    public final cu4 f;
    public au7 f2;
    public final dq0[] g;
    public Object g2;
    public Surface h2;
    public SurfaceHolder i2;
    public yhb j2;
    public boolean k2;
    public TextureView l2;
    public final int m2;
    public a8b n2;
    public ad0 o2;
    public float p2;
    public boolean q2;
    public xk3 r2;
    public final boolean s2;
    public boolean t2;
    public final int u2;
    public boolean v2;
    public jrc w2;
    public final long x2;
    public final tt4 y1;
    public final long y2;
    public final ku4 z1;
    public final long z2;

    static {
        yt7.a("media3.exoplayer");
    }

    public cu4(lt4 lt4Var) {
        zr2 zr2Var;
        super(1);
        this.d = new q63();
        try {
            q8f.r("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + mmc.a + "]");
            Context context = lt4Var.a;
            this.e = context.getApplicationContext();
            b31 b31Var = lt4Var.h;
            dxb dxbVar = lt4Var.b;
            b31Var.getClass();
            this.G1 = new ur3(dxbVar);
            this.u2 = lt4Var.j;
            this.o2 = lt4Var.k;
            this.m2 = lt4Var.l;
            this.q2 = false;
            this.P1 = lt4Var.u;
            yt4 yt4Var = new yt4(this);
            this.K1 = yt4Var;
            this.L1 = new zt4();
            Handler handler = new Handler(lt4Var.i);
            vr9 vr9Var = (vr9) lt4Var.c.get();
            dq0[] dq0VarArrB = vr9Var.b(handler, yt4Var, yt4Var, yt4Var, yt4Var);
            this.g = dq0VarArrB;
            crf.q(dq0VarArrB.length > 0);
            this.X = new dq0[dq0VarArrB.length];
            int i = 0;
            while (true) {
                dq0[] dq0VarArr = this.X;
                if (i >= dq0VarArr.length) {
                    break;
                }
                vr9Var.a(this.g[i]);
                dq0VarArr[i] = null;
                i++;
            }
            tw3 tw3Var = (tw3) lt4Var.e.get();
            this.Y = tw3Var;
            this.F1 = (lu7) lt4Var.d.get();
            ds3 ds3Var = (ds3) lt4Var.g.get();
            this.I1 = ds3Var;
            this.E1 = lt4Var.m;
            kqa kqaVar = lt4Var.n;
            this.x2 = lt4Var.p;
            this.y2 = lt4Var.q;
            this.z2 = lt4Var.r;
            this.c2 = lt4Var.o;
            Looper looper = lt4Var.i;
            this.H1 = looper;
            dxb dxbVar2 = lt4Var.b;
            this.J1 = dxbVar2;
            this.f = this;
            this.A1 = new u67(new CopyOnWriteArraySet(), looper, looper.getThread(), dxbVar2, new ms4(this, 3), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            this.B1 = copyOnWriteArraySet;
            this.D1 = new ArrayList();
            this.d2 = new q5b();
            dq0[] dq0VarArr2 = this.g;
            rbc rbcVar = new rbc(new tr9[dq0VarArr2.length], new mu4[dq0VarArr2.length], wbc.b, (Object) null);
            this.b = rbcVar;
            this.C1 = new z7c();
            k39 k39Var = new k39();
            k39Var.a.b(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            tw3Var.getClass();
            k39Var.a(29, true);
            l39 l39VarB = k39Var.b();
            this.c = l39VarB;
            k39 k39Var2 = new k39();
            lx0 lx0Var = k39Var2.a;
            SparseBooleanArray sparseBooleanArray = l39VarB.a.a;
            for (int i2 = 0; i2 < sparseBooleanArray.size(); i2++) {
                crf.j(i2, sparseBooleanArray.size());
                lx0Var.a(sparseBooleanArray.keyAt(i2));
            }
            lx0Var.a(4);
            lx0Var.a(10);
            this.e2 = k39Var2.b();
            this.Z = dxbVar2.a(looper, null);
            tt4 tt4Var = new tt4(this);
            this.y1 = tt4Var;
            this.B2 = a39.k(rbcVar);
            this.G1.O(this, looper);
            final h49 h49Var = new h49(lt4Var.B);
            ku4 ku4Var = new ku4(this.e, this.g, this.X, tw3Var, rbcVar, (iu3) lt4Var.f.get(), ds3Var, this.V1, this.W1, this.G1, kqaVar, lt4Var.s, lt4Var.t, lt4Var.C, looper, dxbVar2, tt4Var, h49Var, this.L1, lt4Var.D);
            hxb hxbVar = ku4Var.g;
            this.z1 = ku4Var;
            Looper looper2 = ku4Var.Y;
            this.p2 = 1.0f;
            this.V1 = 0;
            au7 au7Var = au7.C;
            this.f2 = au7Var;
            this.A2 = au7Var;
            this.C2 = -1;
            this.r2 = xk3.c;
            this.s2 = true;
            ur3 ur3Var = this.G1;
            u67 u67Var = this.A1;
            ur3Var.getClass();
            u67Var.a(ur3Var);
            Handler handler2 = new Handler(looper);
            ur3 ur3Var2 = this.G1;
            ur3Var2.getClass();
            ap0 ap0Var = ds3Var.c;
            ap0Var.getClass();
            CopyOnWriteArrayList<zo0> copyOnWriteArrayList = ap0Var.a;
            for (zo0 zo0Var : copyOnWriteArrayList) {
                if (zo0Var.b == ur3Var2) {
                    zo0Var.c = true;
                    copyOnWriteArrayList.remove(zo0Var);
                }
            }
            copyOnWriteArrayList.add(new zo0(handler2, ur3Var2));
            copyOnWriteArraySet.add(this.K1);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                final Context context2 = this.e;
                final boolean z = lt4Var.z;
                zr2Var = null;
                dxbVar2.a(ku4Var.Y, null).f(new Runnable() { // from class: wt4
                    @Override // java.lang.Runnable
                    public final void run() {
                        Context context3 = context2;
                        boolean z2 = z;
                        cu4 cu4Var = this;
                        h49 h49Var2 = h49Var;
                        MediaMetricsManager mediaMetricsManagerF = ke3.f(context3.getSystemService("media_metrics"));
                        cu7 cu7Var = mediaMetricsManagerF == null ? null : new cu7(context3, mediaMetricsManagerF.createPlaybackSession());
                        if (cu7Var == null) {
                            q8f.B("ExoPlayerImpl", "MediaMetricsService unavailable.");
                            return;
                        }
                        if (z2) {
                            ur3 ur3Var3 = cu4Var.G1;
                            ur3Var3.getClass();
                            ur3Var3.f.a(cu7Var);
                        }
                        LogSessionId sessionId = cu7Var.d.getSessionId();
                        synchronized (h49Var2) {
                            r26 r26Var = h49Var2.b;
                            r26Var.getClass();
                            LogSessionId logSessionId = (LogSessionId) r26Var.b;
                            LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
                            crf.q(logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE));
                            r26Var.b = sessionId;
                        }
                    }
                });
            } else {
                zr2Var = null;
            }
            qc qcVar = new qc(0, looper2, looper, dxbVar2, new tt4(this));
            this.Q1 = qcVar;
            qcVar.H(new hw3(this, 12));
            m30 m30Var = new m30(lt4Var.a, looper2, lt4Var.i, this.K1, dxbVar2);
            this.M1 = m30Var;
            m30Var.B();
            boolean z2 = (lt4Var.v == Integer.MAX_VALUE || lt4Var.w == Integer.MAX_VALUE || lt4Var.x == Integer.MAX_VALUE || lt4Var.y == Integer.MAX_VALUE) ? false : true;
            t53 t53Var = new t53(context, looper2, dxbVar2);
            this.N1 = t53Var;
            if (t53Var.e != z2) {
                t53Var.e = z2;
                t53Var.b(z2, t53Var.f);
            }
            this.O1 = new d76(context, looper2, dxbVar2);
            int i4 = m34.c;
            this.w2 = jrc.d;
            this.n2 = a8b.c;
            this.S1 = i3 >= 34 ? new zr2(this, context) : zr2Var;
            this.T1 = new hs3(25);
            this.U1 = new hs3(25);
            this.R1 = new i9(this, this.K1, this.J1, lt4Var.v, lt4Var.w, lt4Var.x, lt4Var.y);
            hxbVar.d(38, this.c2).b();
            hxbVar.c(31, 0, this.o2, 0).b();
            d1(1, this.o2, 3);
            d1(2, Integer.valueOf(this.m2), 4);
            d1(2, 0, 5);
            d1(1, Boolean.valueOf(this.q2), 9);
            d1(6, this.L1, 8);
            d1(-1, Integer.valueOf(this.u2), 16);
        } finally {
            this.d.e();
        }
    }

    public static long S0(a39 a39Var) {
        a8c a8cVar = new a8c();
        z7c z7cVar = new z7c();
        a39Var.a.g(a39Var.b.a, z7cVar);
        long j = a39Var.c;
        return j == -9223372036854775807L ? a39Var.a.m(z7cVar.c, a8cVar, 0L).j : z7cVar.e + j;
    }

    public static a39 V0(a39 a39Var, int i) {
        a39 a39VarH = a39Var.h(i);
        return (i == 1 || i == 4) ? a39VarH.b(false) : a39VarH;
    }

    public final au7 A0() {
        b8c b8cVarL0 = L0();
        if (b8cVarL0.p()) {
            return this.A2;
        }
        xt7 xt7Var = b8cVarL0.m(H0(), (a8c) this.a, 0L).b;
        io3 io3VarA = this.A2.a();
        au7 au7Var = xt7Var.d;
        if (au7Var != null) {
            b66 b66Var = au7Var.B;
            byte[] bArr = au7Var.f;
            CharSequence charSequence = au7Var.a;
            if (charSequence != null) {
                io3VarA.a = charSequence;
            }
            CharSequence charSequence2 = au7Var.b;
            if (charSequence2 != null) {
                io3VarA.b = charSequence2;
            }
            CharSequence charSequence3 = au7Var.c;
            if (charSequence3 != null) {
                io3VarA.c = charSequence3;
            }
            CharSequence charSequence4 = au7Var.d;
            if (charSequence4 != null) {
                io3VarA.d = charSequence4;
            }
            CharSequence charSequence5 = au7Var.e;
            if (charSequence5 != null) {
                io3VarA.e = charSequence5;
            }
            if (bArr != null) {
                Integer num = au7Var.g;
                io3VarA.f = bArr == null ? null : (byte[]) bArr.clone();
                io3VarA.g = num;
                au7 au7Var2 = au7.C;
            }
            Integer num2 = au7Var.h;
            if (num2 != null) {
                io3VarA.h = num2;
            }
            Integer num3 = au7Var.i;
            if (num3 != null) {
                io3VarA.i = num3;
            }
            Integer num4 = au7Var.j;
            if (num4 != null) {
                io3VarA.j = num4;
            }
            Boolean bool = au7Var.k;
            if (bool != null) {
                io3VarA.k = bool;
            }
            Integer num5 = au7Var.l;
            if (num5 != null) {
                io3VarA.l = num5;
            }
            Integer num6 = au7Var.m;
            if (num6 != null) {
                io3VarA.l = num6;
            }
            Integer num7 = au7Var.n;
            if (num7 != null) {
                io3VarA.m = num7;
            }
            Integer num8 = au7Var.o;
            if (num8 != null) {
                io3VarA.n = num8;
            }
            Integer num9 = au7Var.p;
            if (num9 != null) {
                io3VarA.o = num9;
            }
            Integer num10 = au7Var.q;
            if (num10 != null) {
                io3VarA.p = num10;
            }
            Integer num11 = au7Var.r;
            if (num11 != null) {
                io3VarA.q = num11;
            }
            CharSequence charSequence6 = au7Var.s;
            if (charSequence6 != null) {
                io3VarA.r = charSequence6;
            }
            CharSequence charSequence7 = au7Var.t;
            if (charSequence7 != null) {
                io3VarA.s = charSequence7;
            }
            CharSequence charSequence8 = au7Var.u;
            if (charSequence8 != null) {
                io3VarA.t = charSequence8;
            }
            CharSequence charSequence9 = au7Var.v;
            if (charSequence9 != null) {
                io3VarA.u = charSequence9;
            }
            Integer num12 = au7Var.w;
            if (num12 != null) {
                io3VarA.v = num12;
            }
            Integer num13 = au7Var.x;
            if (num13 != null) {
                io3VarA.w = num13;
            }
            CharSequence charSequence10 = au7Var.y;
            if (charSequence10 != null) {
                io3VarA.x = charSequence10;
            }
            CharSequence charSequence11 = au7Var.z;
            if (charSequence11 != null) {
                io3VarA.y = charSequence11;
            }
            Integer num14 = au7Var.A;
            if (num14 != null) {
                io3VarA.z = num14;
            }
            if (!b66Var.isEmpty()) {
                io3VarA.A = b66.q(b66Var);
            }
        }
        return new au7(io3VarA);
    }

    public final void B0() {
        t1();
        c1();
        k1(null);
        Y0(0, 0);
    }

    public final j49 C0(i49 i49Var) {
        int iN0 = N0(this.B2);
        b8c b8cVar = this.B2.a;
        if (iN0 == -1) {
            iN0 = 0;
        }
        ku4 ku4Var = this.z1;
        return new j49(ku4Var, i49Var, b8cVar, iN0, ku4Var.Y);
    }

    public final long D0() {
        t1();
        if (this.B2.a.p()) {
            return this.D2;
        }
        a39 a39Var = this.B2;
        long j = 0;
        if (a39Var.k.d != a39Var.b.d) {
            return mmc.T(a39Var.a.m(H0(), (a8c) this.a, 0L).k);
        }
        long j2 = a39Var.q;
        if (this.B2.k.c()) {
            a39 a39Var2 = this.B2;
            a39Var2.a.g(a39Var2.k.a, this.C1).d(this.B2.k.b);
        } else {
            j = j2;
        }
        a39 a39Var3 = this.B2;
        b8c b8cVar = a39Var3.a;
        Object obj = a39Var3.k.a;
        z7c z7cVar = this.C1;
        b8cVar.g(obj, z7cVar);
        return mmc.T(j + z7cVar.e);
    }

    public final long E0(a39 a39Var) {
        mu7 mu7Var = a39Var.b;
        long j = a39Var.c;
        b8c b8cVar = a39Var.a;
        if (!mu7Var.c()) {
            return mmc.T(K0(a39Var));
        }
        Object obj = a39Var.b.a;
        z7c z7cVar = this.C1;
        b8cVar.g(obj, z7cVar);
        if (j == -9223372036854775807L) {
            return mmc.T(b8cVar.m(N0(a39Var), (a8c) this.a, 0L).j);
        }
        return mmc.T(j) + mmc.T(z7cVar.e);
    }

    public final int F0() {
        t1();
        if (U0()) {
            return this.B2.b.b;
        }
        return -1;
    }

    public final int G0() {
        t1();
        if (U0()) {
            return this.B2.b.c;
        }
        return -1;
    }

    public final int H0() {
        t1();
        int iN0 = N0(this.B2);
        if (iN0 == -1) {
            return 0;
        }
        return iN0;
    }

    public final int I0() {
        t1();
        if (!this.B2.a.p()) {
            a39 a39Var = this.B2;
            return a39Var.a.b(a39Var.b.a);
        }
        int i = this.C2;
        if (i == -1) {
            return 0;
        }
        return i;
    }

    public final long J0() {
        t1();
        return mmc.T(K0(this.B2));
    }

    public final long K0(a39 a39Var) {
        if (a39Var.a.p()) {
            return mmc.I(this.D2);
        }
        long jL = a39Var.p ? a39Var.l() : a39Var.s;
        if (a39Var.b.c()) {
            return jL;
        }
        b8c b8cVar = a39Var.a;
        Object obj = a39Var.b.a;
        z7c z7cVar = this.C1;
        b8cVar.g(obj, z7cVar);
        return jL + z7cVar.e;
    }

    public final b8c L0() {
        t1();
        return this.B2.a;
    }

    public final wbc M0() {
        t1();
        return (wbc) this.B2.i.e;
    }

    public final int N0(a39 a39Var) {
        return a39Var.a.p() ? this.C2 : a39Var.a.g(a39Var.b.a, this.C1).c;
    }

    public final long O0() {
        t1();
        if (!U0()) {
            return s();
        }
        a39 a39Var = this.B2;
        mu7 mu7Var = a39Var.b;
        b8c b8cVar = a39Var.a;
        Object obj = mu7Var.a;
        z7c z7cVar = this.C1;
        b8cVar.g(obj, z7cVar);
        return mmc.T(z7cVar.a(mu7Var.b, mu7Var.c));
    }

    public final boolean P0() {
        t1();
        return this.B2.l;
    }

    public final int Q0() {
        t1();
        return this.B2.e;
    }

    public final int R0() {
        t1();
        return this.B2.n;
    }

    public final qbc T0() {
        t1();
        ow3 ow3Var = this.Y.e;
        if (!this.a2) {
            return ow3Var;
        }
        ow3Var.getClass();
        nw3 nw3Var = new nw3(ow3Var);
        nw3Var.j(this.b2);
        return new ow3(nw3Var);
    }

    @Override // defpackage.aq0
    public final void U(int i, long j, boolean z) {
        t1();
        if (i == -1) {
            return;
        }
        crf.f(i >= 0);
        b8c b8cVar = this.B2.a;
        if (b8cVar.p() || i < b8cVar.o()) {
            ur3 ur3Var = this.G1;
            if (!ur3Var.Y) {
                mi miVarI = ur3Var.I();
                ur3Var.Y = true;
                ur3Var.N(miVarI, -1, new rr3(7));
            }
            this.X1++;
            if (U0()) {
                q8f.B("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                hu4 hu4Var = new hu4(this.B2);
                hu4Var.e(1);
                cu4 cu4Var = this.y1.a;
                cu4Var.Z.f(new uv3(12, cu4Var, hu4Var));
                return;
            }
            a39 a39VarH = this.B2;
            int i2 = a39VarH.e;
            if (i2 == 3 || (i2 == 4 && !b8cVar.p())) {
                a39VarH = this.B2.h(2);
            }
            int iH0 = H0();
            a39 a39VarW0 = W0(a39VarH, b8cVar, X0(b8cVar, i, j));
            this.z1.g.d(3, new ju4(b8cVar, i, mmc.I(j))).b();
            r1(a39VarW0, 0, true, 1, K0(a39VarW0), iH0, z);
        }
    }

    public final boolean U0() {
        t1();
        return this.B2.b.c();
    }

    public final a39 W0(a39 a39Var, b8c b8cVar, Pair pair) {
        List list;
        crf.f(b8cVar.p() || pair != null);
        b8c b8cVar2 = a39Var.a;
        long jE0 = E0(a39Var);
        a39 a39VarJ = a39Var.j(b8cVar);
        if (b8cVar.p()) {
            mu7 mu7Var = a39.u;
            long jI = mmc.I(this.D2);
            gbc gbcVar = gbc.d;
            rbc rbcVar = this.b;
            f45 f45Var = b66.b;
            a39 a39VarC = a39VarJ.d(mu7Var, jI, jI, jI, 0L, gbcVar, rbcVar, up9.e).c(mu7Var);
            a39VarC.q = a39VarC.s;
            return a39VarC;
        }
        Object obj = a39VarJ.b.a;
        String str = mmc.a;
        boolean zEquals = obj.equals(pair.first);
        mu7 mu7Var2 = !zEquals ? new mu7(pair.first) : a39VarJ.b;
        long jLongValue = ((Long) pair.second).longValue();
        long jI2 = mmc.I(jE0);
        if (!b8cVar2.p()) {
            jI2 -= b8cVar2.g(obj, this.C1).e;
            if (zEquals && jI2 - jLongValue == 1 && jI2 == b8cVar2.g(obj, this.C1).d) {
                jI2--;
            }
        }
        if (!zEquals || jLongValue < jI2) {
            mu7 mu7Var3 = mu7Var2;
            crf.q(!mu7Var3.c());
            gbc gbcVar2 = !zEquals ? gbc.d : a39VarJ.h;
            rbc rbcVar2 = !zEquals ? this.b : a39VarJ.i;
            if (zEquals) {
                list = a39VarJ.j;
            } else {
                f45 f45Var2 = b66.b;
                list = up9.e;
            }
            a39 a39VarC2 = a39VarJ.d(mu7Var3, jLongValue, jLongValue, jLongValue, 0L, gbcVar2, rbcVar2, list).c(mu7Var3);
            a39VarC2.q = jLongValue;
            return a39VarC2;
        }
        if (jLongValue != jI2) {
            mu7 mu7Var4 = mu7Var2;
            crf.q(!mu7Var4.c());
            long jMax = Math.max(0L, a39VarJ.r - (jLongValue - jI2));
            long j = a39VarJ.q;
            if (a39VarJ.k.equals(a39VarJ.b)) {
                j = jLongValue + jMax;
            }
            a39 a39VarD = a39VarJ.d(mu7Var4, jLongValue, jLongValue, jLongValue, jMax, a39VarJ.h, a39VarJ.i, a39VarJ.j);
            a39VarD.q = j;
            return a39VarD;
        }
        int iB = b8cVar.b(a39VarJ.k.a);
        if (iB != -1 && b8cVar.f(iB, this.C1, false).c == b8cVar.g(mu7Var2.a, this.C1).c) {
            return a39VarJ;
        }
        b8cVar.g(mu7Var2.a, this.C1);
        boolean zC = mu7Var2.c();
        z7c z7cVar = this.C1;
        long jA = zC ? z7cVar.a(mu7Var2.b, mu7Var2.c) : z7cVar.d;
        mu7 mu7Var5 = mu7Var2;
        a39 a39VarC3 = a39VarJ.d(mu7Var5, a39VarJ.s, a39VarJ.s, a39VarJ.d, jA - a39VarJ.s, a39VarJ.h, a39VarJ.i, a39VarJ.j).c(mu7Var5);
        a39VarC3.q = jA;
        return a39VarC3;
    }

    public final Pair X0(b8c b8cVar, int i, long j) {
        a8c a8cVar = (a8c) this.a;
        if (b8cVar.p()) {
            this.C2 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.D2 = j;
            return null;
        }
        if (i == -1 || i >= b8cVar.o()) {
            i = b8cVar.a(this.W1);
            j = mmc.T(b8cVar.m(i, a8cVar, 0L).j);
        }
        return b8cVar.i(a8cVar, this.C1, i, mmc.I(j));
    }

    public final void Y0(final int i, final int i2) {
        a8b a8bVar = this.n2;
        if (i == a8bVar.a && i2 == a8bVar.b) {
            return;
        }
        this.n2 = new a8b(i, i2);
        this.A1.h(24, new r67() { // from class: ut4
            @Override // defpackage.r67
            public final void invoke(Object obj) {
                ((n39) obj).F(i, i2);
            }
        });
        d1(2, new a8b(i, i2), 14);
    }

    public final void Z0() {
        t1();
        a39 a39Var = this.B2;
        if (a39Var.e != 1) {
            return;
        }
        a39 a39VarF = a39Var.f(null);
        a39 a39VarV0 = V0(a39VarF, a39VarF.a.p() ? 4 : 2);
        this.X1++;
        this.z1.g.a(29).b();
        r1(a39VarV0, 1, false, 5, -9223372036854775807L, -1, false);
    }

    public final void a1() {
        String str;
        boolean zC;
        Context context;
        StringBuilder sb = new StringBuilder("Release ");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" [AndroidXMedia3/1.11.1] [");
        sb.append(mmc.a);
        sb.append("] [");
        HashSet hashSet = yt7.a;
        synchronized (yt7.class) {
            str = yt7.b;
        }
        sb.append(str);
        sb.append("]");
        q8f.r("ExoPlayerImpl", sb.toString());
        t1();
        this.M1.B();
        this.N1.c(false);
        this.O1.a(false);
        zr2 zr2Var = this.S1;
        if (zr2Var != null && Build.VERSION.SDK_INT >= 34 && (context = (Context) ((WeakReference) zr2Var.b).get()) != null) {
            context.unregisterDeviceIdChangeListener((ew0) zr2Var.c);
        }
        i9 i9Var = this.R1;
        ((hxb) i9Var.g).a.removeCallbacksAndMessages(null);
        ((cu4) i9Var.b).b1((dpb) i9Var.c);
        ku4 ku4Var = this.z1;
        if (ku4Var.X1 || !ku4Var.Y.getThread().isAlive()) {
            zC = true;
        } else {
            ku4Var.X1 = true;
            q63 q63Var = new q63(ku4Var.C1);
            ku4Var.g.d(7, q63Var).b();
            zC = q63Var.c(ku4Var.H1);
        }
        if (!zC) {
            this.A1.h(10, new ms4(4));
        }
        this.A1.g();
        this.Z.a.removeCallbacksAndMessages(null);
        ds3 ds3Var = this.I1;
        ur3 ur3Var = this.G1;
        CopyOnWriteArrayList<zo0> copyOnWriteArrayList = ds3Var.c.a;
        for (zo0 zo0Var : copyOnWriteArrayList) {
            if (zo0Var.b == ur3Var) {
                zo0Var.c = true;
                copyOnWriteArrayList.remove(zo0Var);
            }
        }
        a39 a39VarA = this.B2;
        if (a39VarA.p) {
            a39VarA = a39VarA.a();
            this.B2 = a39VarA;
        }
        a39 a39VarV0 = V0(a39VarA, 1);
        this.B2 = a39VarV0;
        a39 a39VarC = a39VarV0.c(a39VarV0.b);
        this.B2 = a39VarC;
        a39VarC.q = a39VarC.s;
        this.B2.r = 0L;
        ur3 ur3Var2 = this.G1;
        hxb hxbVar = ur3Var2.X;
        hxbVar.getClass();
        hxbVar.f(new b2(ur3Var2, 24));
        c1();
        Surface surface = this.h2;
        if (surface != null) {
            surface.release();
            this.h2 = null;
        }
        this.r2 = xk3.c;
        this.v2 = true;
        if (this.B2.a.p()) {
            return;
        }
        a39 a39Var = this.B2;
        boolean z = a39Var.a.b(a39Var.b.a) != -1;
        Locale locale = Locale.US;
        a39 a39Var2 = this.B2;
        crf.o(String.format(locale, "periodUid %s not found in timeline %s with size %d", a39Var2.b.a, a39Var2.a.getClass().getName(), Integer.valueOf(this.B2.a.o())), z);
    }

    public final void b1(n39 n39Var) {
        t1();
        n39Var.getClass();
        u67 u67Var = this.A1;
        if (u67Var.b) {
            crf.q(Thread.currentThread() == ((Thread) u67Var.c));
        }
        CopyOnWriteArraySet<t67> copyOnWriteArraySet = (CopyOnWriteArraySet) u67Var.f;
        for (t67 t67Var : copyOnWriteArraySet) {
            if (t67Var.a.equals(n39Var)) {
                s67 s67Var = (s67) u67Var.e;
                t67Var.d = true;
                if (s67Var != null && t67Var.c) {
                    t67Var.c = false;
                    s67Var.e(t67Var.a, t67Var.b.c());
                }
                copyOnWriteArraySet.remove(t67Var);
            }
        }
    }

    public final void c1() {
        yhb yhbVar = this.j2;
        yt4 yt4Var = this.K1;
        if (yhbVar != null) {
            j49 j49VarC0 = C0(this.L1);
            crf.q(!j49VarC0.f);
            j49VarC0.c = ModuleDescriptor.MODULE_VERSION;
            crf.q(!j49VarC0.f);
            j49VarC0.d = null;
            j49VarC0.b();
            this.j2.a.remove(yt4Var);
            this.j2 = null;
        }
        TextureView textureView = this.l2;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != yt4Var) {
                q8f.B("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.l2.setSurfaceTextureListener(null);
            }
            this.l2 = null;
        }
        SurfaceHolder surfaceHolder = this.i2;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(yt4Var);
            this.i2 = null;
        }
    }

    public final void d1(int i, Object obj, int i2) {
        for (dq0 dq0Var : this.g) {
            if (i == -1 || dq0Var.b == i) {
                j49 j49VarC0 = C0(dq0Var);
                crf.q(!j49VarC0.f);
                j49VarC0.c = i2;
                crf.q(!j49VarC0.f);
                j49VarC0.d = obj;
                j49VarC0.b();
            }
        }
        for (dq0 dq0Var2 : this.X) {
            if (dq0Var2 != null && (i == -1 || dq0Var2.b == i)) {
                j49 j49VarC1 = C0(dq0Var2);
                crf.q(!j49VarC1.f);
                j49VarC1.c = i2;
                crf.q(!j49VarC1.f);
                j49VarC1.d = obj;
                j49VarC1.b();
            }
        }
    }

    public final void e1(ad0 ad0Var, boolean z) {
        t1();
        if (this.v2) {
            return;
        }
        boolean zEquals = Objects.equals(this.o2, ad0Var);
        u67 u67Var = this.A1;
        if (!zEquals) {
            this.o2 = ad0Var;
            d1(1, ad0Var, 3);
            u67Var.e(20, new gh3(ad0Var, 19));
        }
        this.z1.g.c(31, z ? 1 : 0, this.o2, 0).b();
        u67Var.c();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x009c  */
    public final void f1(List list) {
        t1();
        N0(this.B2);
        J0();
        this.X1++;
        ArrayList arrayList = this.D1;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            av7 av7Var = new av7((bq0) list.get(i), this.E1);
            arrayList2.add(av7Var);
            arrayList.add(i, new au4(av7Var.b, av7Var.a));
        }
        q5b q5bVar = this.d2;
        int size = arrayList2.size();
        q5bVar.getClass();
        this.d2 = new q5b(new Random(q5bVar.a.nextLong())).a(size);
        r49 r49Var = new r49(arrayList, this.d2);
        boolean zP = r49Var.p();
        int i2 = r49Var.d;
        if (!zP && -1 >= i2) {
            throw new IllegalSeekPositionException();
        }
        int iA = r49Var.a(this.W1);
        a39 a39VarW0 = W0(this.B2, r49Var, X0(r49Var, iA, -9223372036854775807L));
        int i3 = a39VarW0.e;
        if (i3 == 1) {
            i3 = 1;
        } else if (r49Var.p()) {
            i3 = 4;
        } else if (iA != -1) {
            if (iA >= i2) {
                i3 = 4;
            } else {
                i3 = 2;
            }
        }
        a39 a39VarV0 = V0(a39VarW0, i3);
        this.z1.g.d(17, new gu4(arrayList2, this.d2, iA, mmc.I(-9223372036854775807L))).b();
        r1(a39VarV0, 0, (this.B2.b.a.equals(a39VarV0.b.a) || this.B2.a.p()) ? false : true, 4, K0(a39VarV0), -1, false);
    }

    public final void g1(SurfaceHolder surfaceHolder) {
        this.k2 = false;
        this.i2 = surfaceHolder;
        surfaceHolder.addCallback(this.K1);
        Surface surface = this.i2.getSurface();
        if (surface == null || !surface.isValid()) {
            Y0(0, 0);
        } else {
            Rect surfaceFrame = this.i2.getSurfaceFrame();
            Y0(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    public final void h1(boolean z) {
        t1();
        q1(1, z);
    }

    public final void i1(int i) {
        t1();
        if (this.V1 != i) {
            this.V1 = i;
            this.z1.g.b(11, i, 0).b();
            qr3 qr3Var = new qr3(i, 1);
            u67 u67Var = this.A1;
            u67Var.e(8, qr3Var);
            p1();
            u67Var.c();
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final boolean isScrubbingModeEnabled() {
        t1();
        return this.a2;
    }

    public final void j1(qbc qbcVar) {
        qbc qbcVarA;
        t1();
        tw3 tw3Var = this.Y;
        tw3Var.getClass();
        qbc qbcVarT0 = T0();
        if (this.a2) {
            this.b2 = qbcVar.x;
            i66 i66Var = this.c2.a;
            pbc pbcVarA = qbcVar.a();
            oic oicVarL = i66Var.iterator();
            while (oicVarL.hasNext()) {
                pbcVarA.i(((Integer) oicVarL.next()).intValue(), true);
            }
            qbcVarA = pbcVarA.a();
        } else {
            qbcVarA = qbcVar;
        }
        if (!qbcVarA.equals(tw3Var.e)) {
            tw3Var.l(qbcVarA);
        }
        if (qbcVarT0.equals(qbcVar)) {
            return;
        }
        this.A1.h(19, new gh3(qbcVar, 18));
    }

    public final void k1(Object obj) {
        Object obj2 = this.g2;
        boolean zC = true;
        boolean z = (obj2 == null || obj2 == obj) ? false : true;
        long j = z ? this.P1 : -9223372036854775807L;
        ku4 ku4Var = this.z1;
        if (!ku4Var.X1 && ku4Var.Y.getThread().isAlive()) {
            q63 q63Var = new q63(ku4Var.C1);
            ku4Var.g.d(30, new Pair(obj, q63Var)).b();
            if (j != -9223372036854775807L) {
                zC = q63Var.c(j);
            }
        }
        if (z) {
            Object obj3 = this.g2;
            Surface surface = this.h2;
            if (obj3 == surface) {
                surface.release();
                this.h2 = null;
            }
        }
        this.g2 = obj;
        if (zC) {
            return;
        }
        o1(new ExoPlaybackException(2, new ExoTimeoutException(3), 1003));
    }

    public final void l1(TextureView textureView) {
        t1();
        if (textureView == null) {
            B0();
            return;
        }
        c1();
        this.l2 = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            q8f.B("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.K1);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            k1(null);
            Y0(0, 0);
        } else {
            Surface surface = new Surface(surfaceTexture);
            k1(surface);
            this.h2 = surface;
            Y0(textureView.getWidth(), textureView.getHeight());
        }
    }

    public final void m1(float f) {
        t1();
        final float f2 = mmc.f(f, 0.0f, 1.0f);
        if (this.p2 == f2) {
            return;
        }
        this.p2 = f2;
        this.z1.g.d(32, Float.valueOf(f2)).b();
        this.A1.h(22, new r67() { // from class: st4
            @Override // defpackage.r67
            public final void invoke(Object obj) {
                ((n39) obj).j(f2);
            }
        });
    }

    public final void n1() {
        t1();
        o1(null);
        f45 f45Var = b66.b;
        up9 up9Var = up9.e;
        long j = this.B2.s;
        this.r2 = new xk3(up9Var);
    }

    public final void o1(ExoPlaybackException exoPlaybackException) {
        a39 a39Var = this.B2;
        a39 a39VarC = a39Var.c(a39Var.b);
        a39VarC.q = a39VarC.s;
        a39VarC.r = 0L;
        a39 a39VarV0 = V0(a39VarC, 1);
        if (exoPlaybackException != null) {
            a39VarV0 = a39VarV0.f(exoPlaybackException);
        }
        this.X1++;
        this.z1.g.a(6).b();
        r1(a39VarV0, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final void p1() {
        int iK;
        int iE;
        l39 l39Var = this.e2;
        String str = mmc.a;
        cu4 cu4Var = this.f;
        boolean zU0 = cu4Var.U0();
        boolean zN = cu4Var.N();
        b8c b8cVarL0 = cu4Var.L0();
        boolean z = false;
        if (b8cVarL0.p()) {
            iK = -1;
        } else {
            int iH0 = cu4Var.H0();
            cu4Var.t1();
            int i = cu4Var.V1;
            if (i == 1) {
                i = 0;
            }
            cu4Var.t1();
            iK = b8cVarL0.k(iH0, i, cu4Var.W1);
        }
        boolean z2 = iK != -1;
        b8c b8cVarL1 = cu4Var.L0();
        if (b8cVarL1.p()) {
            iE = -1;
        } else {
            int iH1 = cu4Var.H0();
            cu4Var.t1();
            int i2 = cu4Var.V1;
            if (i2 == 1) {
                i2 = 0;
            }
            cu4Var.t1();
            iE = b8cVarL1.e(iH1, i2, cu4Var.W1);
        }
        boolean z3 = iE != -1;
        boolean zM = cu4Var.M();
        boolean zL = cu4Var.L();
        boolean zP = cu4Var.L0().p();
        k39 k39Var = new k39();
        SparseBooleanArray sparseBooleanArray = this.c.a.a;
        for (int i3 = 0; i3 < sparseBooleanArray.size(); i3++) {
            crf.j(i3, sparseBooleanArray.size());
            k39Var.a.a(sparseBooleanArray.keyAt(i3));
        }
        boolean z4 = !zU0;
        k39Var.a(4, z4);
        k39Var.a(5, zN && !zU0);
        k39Var.a(6, z2 && !zU0);
        k39Var.a(7, !zP && (z2 || !zM || zN) && !zU0);
        k39Var.a(8, z3 && !zU0);
        k39Var.a(9, !zP && (z3 || (zM && zL)) && !zU0);
        k39Var.a(10, z4);
        k39Var.a(11, zN && !zU0);
        if (zN && !zU0) {
            z = true;
        }
        k39Var.a(12, z);
        l39 l39VarB = k39Var.b();
        this.e2 = l39VarB;
        if (l39VarB.equals(l39Var)) {
            return;
        }
        this.A1.e(13, new tt4(this));
    }

    public final void q1(int i, boolean z) {
        int i2;
        if (this.a2) {
            i2 = 4;
        } else {
            i2 = (this.B2.n != 1 || z) ? 0 : 1;
        }
        a39 a39VarA = this.B2;
        if (a39VarA.l == z && a39VarA.n == i2 && a39VarA.m == i) {
            return;
        }
        this.X1++;
        if (a39VarA.p) {
            a39VarA = a39VarA.a();
        }
        a39 a39VarE = a39VarA.e(i, i2, z);
        this.z1.g.b(1, z ? 1 : 0, i | (i2 << 4)).b();
        r1(a39VarE, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final void r1(final a39 a39Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        Pair pair;
        int i4;
        xt7 xt7Var;
        final int i5;
        int i6;
        int i7;
        Object obj;
        xt7 xt7Var2;
        Object obj2;
        long jS0;
        long jS1;
        Object obj3;
        xt7 xt7Var3;
        Object obj4;
        a39 a39Var2 = this.B2;
        this.B2 = a39Var;
        if (!a39Var.a.p()) {
            crf.o(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", a39Var.b.a, a39Var.a.getClass().getName(), Integer.valueOf(a39Var.a.o())), a39Var.a.b(a39Var.b.a) != -1);
        }
        boolean zEquals = a39Var2.a.equals(a39Var.a);
        a8c a8cVar = (a8c) this.a;
        z7c z7cVar = this.C1;
        b8c b8cVar = a39Var2.a;
        mu7 mu7Var = a39Var2.b;
        b8c b8cVar2 = a39Var.a;
        mu7 mu7Var2 = a39Var.b;
        int i8 = 2;
        if (b8cVar2.p() && b8cVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
        } else if (b8cVar2.p() != b8cVar.p()) {
            pair = new Pair(Boolean.TRUE, 3);
        } else if (!b8cVar.m(b8cVar.g(mu7Var.a, z7cVar).c, a8cVar, 0L).a.equals(b8cVar2.m(b8cVar2.g(mu7Var2.a, z7cVar).c, a8cVar, 0L).a)) {
            if (z && i2 == 0) {
                i4 = 1;
            } else if (z && i2 == 1) {
                i4 = 2;
            } else {
                if (zEquals) {
                    g8a.p();
                    return;
                }
                i4 = 3;
            }
            pair = new Pair(Boolean.TRUE, Integer.valueOf(i4));
        } else if (z && i2 == 0 && mu7Var.d < mu7Var2.d) {
            pair = new Pair(Boolean.TRUE, 0);
        } else {
            pair = (z && i2 == 1 && z2) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
        }
        boolean zBooleanValue = ((Boolean) pair.first).booleanValue();
        int iIntValue = ((Integer) pair.second).intValue();
        if (zBooleanValue) {
            xt7Var = a39Var.a.p() ? null : a39Var.a.m(a39Var.a.g(a39Var.b.a, this.C1).c, (a8c) this.a, 0L).b;
            this.A2 = au7.C;
        } else {
            xt7Var = null;
        }
        if (zBooleanValue || !a39Var2.j.equals(a39Var.j)) {
            io3 io3VarA = this.A2.a();
            List list = a39Var.j;
            for (int i9 = 0; i9 < list.size(); i9++) {
                zx7 zx7Var = (zx7) list.get(i9);
                int i10 = 0;
                while (true) {
                    xx7[] xx7VarArr = zx7Var.a;
                    if (i10 < xx7VarArr.length) {
                        xx7VarArr[i10].b(io3VarA);
                        i10++;
                    }
                }
            }
            this.A2 = new au7(io3VarA);
        }
        au7 au7VarA0 = A0();
        boolean zEquals2 = au7VarA0.equals(this.f2);
        this.f2 = au7VarA0;
        boolean z3 = a39Var2.l != a39Var.l;
        boolean z4 = a39Var2.e != a39Var.e;
        if (z4 || z3) {
            s1();
        }
        boolean z5 = a39Var2.g != a39Var.g;
        if (!zEquals) {
            this.A1.e(0, new vs3(a39Var, i, 1));
        }
        if (z) {
            z7c z7cVar2 = new z7c();
            if (a39Var2.a.p()) {
                i6 = i3;
                i7 = i6;
                obj = null;
                xt7Var2 = null;
                obj2 = null;
            } else {
                Object obj5 = a39Var2.b.a;
                a39Var2.a.g(obj5, z7cVar2);
                int i11 = z7cVar2.c;
                int iB = a39Var2.a.b(obj5);
                obj = a39Var2.a.m(i11, (a8c) this.a, 0L).a;
                xt7Var2 = ((a8c) this.a).b;
                obj2 = obj5;
                i6 = i11;
                i7 = iB;
            }
            mu7 mu7Var3 = a39Var2.b;
            if (i2 == 0) {
                boolean zC = mu7Var3.c();
                mu7 mu7Var4 = a39Var2.b;
                if (zC) {
                    jS0 = z7cVar2.a(mu7Var4.b, mu7Var4.c);
                    jS1 = S0(a39Var2);
                } else {
                    jS0 = mu7Var4.e != -1 ? S0(this.B2) : z7cVar2.e + z7cVar2.d;
                    jS1 = jS0;
                }
            } else if (mu7Var3.c()) {
                jS0 = a39Var2.s;
                jS1 = S0(a39Var2);
            } else {
                jS0 = z7cVar2.e + a39Var2.s;
                jS1 = jS0;
            }
            long jT = mmc.T(jS0);
            long jT2 = mmc.T(jS1);
            mu7 mu7Var5 = a39Var2.b;
            o39 o39Var = new o39(obj, i6, xt7Var2, obj2, i7, jT, jT2, mu7Var5.b, mu7Var5.c);
            a8c a8cVar2 = (a8c) this.a;
            int iH0 = H0();
            int iI0 = I0();
            if (this.B2.a.p()) {
                obj3 = null;
                xt7Var3 = null;
                obj4 = null;
            } else {
                a39 a39Var3 = this.B2;
                Object obj6 = a39Var3.b.a;
                a39Var3.a.g(obj6, this.C1);
                iI0 = this.B2.a.b(obj6);
                Object obj7 = this.B2.a.m(iH0, a8cVar2, 0L).a;
                xt7Var3 = a8cVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            }
            int i12 = iI0;
            long jT3 = mmc.T(j);
            long jT4 = this.B2.b.c() ? mmc.T(S0(this.B2)) : jT3;
            mu7 mu7Var6 = this.B2.b;
            this.A1.e(11, new vt4(i2, o39Var, new o39(obj3, iH0, xt7Var3, obj4, i12, jT3, jT4, mu7Var6.b, mu7Var6.c)));
        } else {
            z3 = z3;
            zEquals2 = zEquals2;
            zBooleanValue = zBooleanValue;
        }
        if (zBooleanValue) {
            this.A1.e(1, new vs3(xt7Var, iIntValue, i8));
        }
        if (a39Var2.f != a39Var.f) {
            final int i13 = 9;
            this.A1.e(10, new r67() { // from class: rt4
                @Override // defpackage.r67
                public final void invoke(Object obj8) {
                    int i14 = i13;
                    a39 a39Var4 = a39Var;
                    n39 n39Var = (n39) obj8;
                    switch (i14) {
                        case 0:
                            n39Var.E(a39Var4.f);
                            break;
                        case 1:
                            n39Var.r((wbc) a39Var4.i.e);
                            break;
                        case 2:
                            boolean z6 = a39Var4.g;
                            n39Var.getClass();
                            n39Var.g(a39Var4.g);
                            break;
                        case 3:
                            n39Var.z(a39Var4.e, a39Var4.l);
                            break;
                        case 4:
                            n39Var.m(a39Var4.e);
                            break;
                        case 5:
                            n39Var.i(a39Var4.m, a39Var4.l);
                            break;
                        case 6:
                            n39Var.b(a39Var4.n);
                            break;
                        case 7:
                            n39Var.H(a39Var4.m());
                            break;
                        case 8:
                            n39Var.A(a39Var4.o);
                            break;
                        default:
                            n39Var.C(a39Var4.f);
                            break;
                    }
                }
            });
            if (a39Var.f != null) {
                final int i14 = 0;
                this.A1.e(10, new r67() { // from class: rt4
                    @Override // defpackage.r67
                    public final void invoke(Object obj8) {
                        int i15 = i14;
                        a39 a39Var4 = a39Var;
                        n39 n39Var = (n39) obj8;
                        switch (i15) {
                            case 0:
                                n39Var.E(a39Var4.f);
                                break;
                            case 1:
                                n39Var.r((wbc) a39Var4.i.e);
                                break;
                            case 2:
                                boolean z6 = a39Var4.g;
                                n39Var.getClass();
                                n39Var.g(a39Var4.g);
                                break;
                            case 3:
                                n39Var.z(a39Var4.e, a39Var4.l);
                                break;
                            case 4:
                                n39Var.m(a39Var4.e);
                                break;
                            case 5:
                                n39Var.i(a39Var4.m, a39Var4.l);
                                break;
                            case 6:
                                n39Var.b(a39Var4.n);
                                break;
                            case 7:
                                n39Var.H(a39Var4.m());
                                break;
                            case 8:
                                n39Var.A(a39Var4.o);
                                break;
                            default:
                                n39Var.C(a39Var4.f);
                                break;
                        }
                    }
                });
            }
        }
        rbc rbcVar = a39Var2.i;
        rbc rbcVar2 = a39Var.i;
        if (rbcVar != rbcVar2) {
            tw3 tw3Var = this.Y;
            Object obj8 = rbcVar2.f;
            tw3Var.getClass();
            final int i15 = 1;
            this.A1.e(2, new r67() { // from class: rt4
                @Override // defpackage.r67
                public final void invoke(Object obj9) {
                    int i16 = i15;
                    a39 a39Var4 = a39Var;
                    n39 n39Var = (n39) obj9;
                    switch (i16) {
                        case 0:
                            n39Var.E(a39Var4.f);
                            break;
                        case 1:
                            n39Var.r((wbc) a39Var4.i.e);
                            break;
                        case 2:
                            boolean z6 = a39Var4.g;
                            n39Var.getClass();
                            n39Var.g(a39Var4.g);
                            break;
                        case 3:
                            n39Var.z(a39Var4.e, a39Var4.l);
                            break;
                        case 4:
                            n39Var.m(a39Var4.e);
                            break;
                        case 5:
                            n39Var.i(a39Var4.m, a39Var4.l);
                            break;
                        case 6:
                            n39Var.b(a39Var4.n);
                            break;
                        case 7:
                            n39Var.H(a39Var4.m());
                            break;
                        case 8:
                            n39Var.A(a39Var4.o);
                            break;
                        default:
                            n39Var.C(a39Var4.f);
                            break;
                    }
                }
            });
        }
        if (!zEquals2) {
            this.A1.e(14, new gh3(this.f2, 17));
        }
        if (z5) {
            u67 u67Var = this.A1;
            final int i16 = 2;
            r67 r67Var = new r67() { // from class: rt4
                @Override // defpackage.r67
                public final void invoke(Object obj9) {
                    int i17 = i16;
                    a39 a39Var4 = a39Var;
                    n39 n39Var = (n39) obj9;
                    switch (i17) {
                        case 0:
                            n39Var.E(a39Var4.f);
                            break;
                        case 1:
                            n39Var.r((wbc) a39Var4.i.e);
                            break;
                        case 2:
                            boolean z6 = a39Var4.g;
                            n39Var.getClass();
                            n39Var.g(a39Var4.g);
                            break;
                        case 3:
                            n39Var.z(a39Var4.e, a39Var4.l);
                            break;
                        case 4:
                            n39Var.m(a39Var4.e);
                            break;
                        case 5:
                            n39Var.i(a39Var4.m, a39Var4.l);
                            break;
                        case 6:
                            n39Var.b(a39Var4.n);
                            break;
                        case 7:
                            n39Var.H(a39Var4.m());
                            break;
                        case 8:
                            n39Var.A(a39Var4.o);
                            break;
                        default:
                            n39Var.C(a39Var4.f);
                            break;
                    }
                }
            };
            i5 = 3;
            u67Var.e(3, r67Var);
        } else {
            i5 = 3;
        }
        if (z4 || z3) {
            this.A1.e(-1, new r67() { // from class: rt4
                @Override // defpackage.r67
                public final void invoke(Object obj9) {
                    int i17 = i5;
                    a39 a39Var4 = a39Var;
                    n39 n39Var = (n39) obj9;
                    switch (i17) {
                        case 0:
                            n39Var.E(a39Var4.f);
                            break;
                        case 1:
                            n39Var.r((wbc) a39Var4.i.e);
                            break;
                        case 2:
                            boolean z6 = a39Var4.g;
                            n39Var.getClass();
                            n39Var.g(a39Var4.g);
                            break;
                        case 3:
                            n39Var.z(a39Var4.e, a39Var4.l);
                            break;
                        case 4:
                            n39Var.m(a39Var4.e);
                            break;
                        case 5:
                            n39Var.i(a39Var4.m, a39Var4.l);
                            break;
                        case 6:
                            n39Var.b(a39Var4.n);
                            break;
                        case 7:
                            n39Var.H(a39Var4.m());
                            break;
                        case 8:
                            n39Var.A(a39Var4.o);
                            break;
                        default:
                            n39Var.C(a39Var4.f);
                            break;
                    }
                }
            });
        }
        if (z4) {
            final int i17 = 4;
            this.A1.e(4, new r67() { // from class: rt4
                @Override // defpackage.r67
                public final void invoke(Object obj9) {
                    int i18 = i17;
                    a39 a39Var4 = a39Var;
                    n39 n39Var = (n39) obj9;
                    switch (i18) {
                        case 0:
                            n39Var.E(a39Var4.f);
                            break;
                        case 1:
                            n39Var.r((wbc) a39Var4.i.e);
                            break;
                        case 2:
                            boolean z6 = a39Var4.g;
                            n39Var.getClass();
                            n39Var.g(a39Var4.g);
                            break;
                        case 3:
                            n39Var.z(a39Var4.e, a39Var4.l);
                            break;
                        case 4:
                            n39Var.m(a39Var4.e);
                            break;
                        case 5:
                            n39Var.i(a39Var4.m, a39Var4.l);
                            break;
                        case 6:
                            n39Var.b(a39Var4.n);
                            break;
                        case 7:
                            n39Var.H(a39Var4.m());
                            break;
                        case 8:
                            n39Var.A(a39Var4.o);
                            break;
                        default:
                            n39Var.C(a39Var4.f);
                            break;
                    }
                }
            });
        }
        if (z3 || a39Var2.m != a39Var.m) {
            final int i18 = 5;
            this.A1.e(5, new r67() { // from class: rt4
                @Override // defpackage.r67
                public final void invoke(Object obj9) {
                    int i19 = i18;
                    a39 a39Var4 = a39Var;
                    n39 n39Var = (n39) obj9;
                    switch (i19) {
                        case 0:
                            n39Var.E(a39Var4.f);
                            break;
                        case 1:
                            n39Var.r((wbc) a39Var4.i.e);
                            break;
                        case 2:
                            boolean z6 = a39Var4.g;
                            n39Var.getClass();
                            n39Var.g(a39Var4.g);
                            break;
                        case 3:
                            n39Var.z(a39Var4.e, a39Var4.l);
                            break;
                        case 4:
                            n39Var.m(a39Var4.e);
                            break;
                        case 5:
                            n39Var.i(a39Var4.m, a39Var4.l);
                            break;
                        case 6:
                            n39Var.b(a39Var4.n);
                            break;
                        case 7:
                            n39Var.H(a39Var4.m());
                            break;
                        case 8:
                            n39Var.A(a39Var4.o);
                            break;
                        default:
                            n39Var.C(a39Var4.f);
                            break;
                    }
                }
            });
        }
        if (a39Var2.n != a39Var.n) {
            final int i19 = 6;
            this.A1.e(6, new r67() { // from class: rt4
                @Override // defpackage.r67
                public final void invoke(Object obj9) {
                    int i110 = i19;
                    a39 a39Var4 = a39Var;
                    n39 n39Var = (n39) obj9;
                    switch (i110) {
                        case 0:
                            n39Var.E(a39Var4.f);
                            break;
                        case 1:
                            n39Var.r((wbc) a39Var4.i.e);
                            break;
                        case 2:
                            boolean z6 = a39Var4.g;
                            n39Var.getClass();
                            n39Var.g(a39Var4.g);
                            break;
                        case 3:
                            n39Var.z(a39Var4.e, a39Var4.l);
                            break;
                        case 4:
                            n39Var.m(a39Var4.e);
                            break;
                        case 5:
                            n39Var.i(a39Var4.m, a39Var4.l);
                            break;
                        case 6:
                            n39Var.b(a39Var4.n);
                            break;
                        case 7:
                            n39Var.H(a39Var4.m());
                            break;
                        case 8:
                            n39Var.A(a39Var4.o);
                            break;
                        default:
                            n39Var.C(a39Var4.f);
                            break;
                    }
                }
            });
        }
        if (a39Var2.m() != a39Var.m()) {
            final int i20 = 7;
            this.A1.e(7, new r67() { // from class: rt4
                @Override // defpackage.r67
                public final void invoke(Object obj9) {
                    int i110 = i20;
                    a39 a39Var4 = a39Var;
                    n39 n39Var = (n39) obj9;
                    switch (i110) {
                        case 0:
                            n39Var.E(a39Var4.f);
                            break;
                        case 1:
                            n39Var.r((wbc) a39Var4.i.e);
                            break;
                        case 2:
                            boolean z6 = a39Var4.g;
                            n39Var.getClass();
                            n39Var.g(a39Var4.g);
                            break;
                        case 3:
                            n39Var.z(a39Var4.e, a39Var4.l);
                            break;
                        case 4:
                            n39Var.m(a39Var4.e);
                            break;
                        case 5:
                            n39Var.i(a39Var4.m, a39Var4.l);
                            break;
                        case 6:
                            n39Var.b(a39Var4.n);
                            break;
                        case 7:
                            n39Var.H(a39Var4.m());
                            break;
                        case 8:
                            n39Var.A(a39Var4.o);
                            break;
                        default:
                            n39Var.C(a39Var4.f);
                            break;
                    }
                }
            });
        }
        if (!a39Var2.o.equals(a39Var.o)) {
            final int i21 = 8;
            this.A1.e(12, new r67() { // from class: rt4
                @Override // defpackage.r67
                public final void invoke(Object obj9) {
                    int i110 = i21;
                    a39 a39Var4 = a39Var;
                    n39 n39Var = (n39) obj9;
                    switch (i110) {
                        case 0:
                            n39Var.E(a39Var4.f);
                            break;
                        case 1:
                            n39Var.r((wbc) a39Var4.i.e);
                            break;
                        case 2:
                            boolean z6 = a39Var4.g;
                            n39Var.getClass();
                            n39Var.g(a39Var4.g);
                            break;
                        case 3:
                            n39Var.z(a39Var4.e, a39Var4.l);
                            break;
                        case 4:
                            n39Var.m(a39Var4.e);
                            break;
                        case 5:
                            n39Var.i(a39Var4.m, a39Var4.l);
                            break;
                        case 6:
                            n39Var.b(a39Var4.n);
                            break;
                        case 7:
                            n39Var.H(a39Var4.m());
                            break;
                        case 8:
                            n39Var.A(a39Var4.o);
                            break;
                        default:
                            n39Var.C(a39Var4.f);
                            break;
                    }
                }
            });
        }
        p1();
        this.A1.c();
        if (a39Var2.p != a39Var.p) {
            Iterator it = this.B1.iterator();
            while (it.hasNext()) {
                ((yt4) it.next()).a.s1();
            }
        }
    }

    public final void s1() {
        int iQ0 = Q0();
        d76 d76Var = this.O1;
        t53 t53Var = this.N1;
        boolean z = false;
        if (iQ0 != 1) {
            if (iQ0 == 2 || iQ0 == 3) {
                t1();
                boolean z2 = this.B2.p;
                if (P0() && !z2) {
                    z = true;
                }
                t53Var.c(z);
                d76Var.a(P0());
                return;
            }
            if (iQ0 != 4) {
                g8a.p();
                return;
            }
        }
        t53Var.c(false);
        d76Var.a(false);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setImageOutput(ImageOutput imageOutput) {
        t1();
        d1(4, imageOutput, 15);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setScrubbingModeEnabled(boolean z) {
        qbc qbcVarA;
        t1();
        if (z == this.a2) {
            return;
        }
        this.a2 = z;
        aka akaVar = this.c2;
        if (!akaVar.a.isEmpty()) {
            tw3 tw3Var = this.Y;
            tw3Var.getClass();
            ow3 ow3Var = tw3Var.e;
            if (z) {
                this.b2 = ow3Var.x;
                i66 i66Var = akaVar.a;
                pbc pbcVarA = ow3Var.a();
                oic oicVarL = i66Var.iterator();
                while (oicVarL.hasNext()) {
                    pbcVarA.i(((Integer) oicVarL.next()).intValue(), true);
                }
                qbcVarA = pbcVarA.a();
            } else {
                ow3Var.getClass();
                nw3 nw3Var = new nw3(ow3Var);
                nw3Var.j(this.b2);
                ow3 ow3Var2 = new ow3(nw3Var);
                this.b2 = null;
                qbcVarA = ow3Var2;
            }
            if (!qbcVarA.equals(ow3Var)) {
                tw3Var.l(qbcVarA);
            }
        }
        this.z1.g.d(36, Boolean.valueOf(z)).b();
        a39 a39Var = this.B2;
        q1(a39Var.m, a39Var.l);
    }

    public final void t1() {
        this.d.b();
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.H1;
        if (threadCurrentThread != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            String str = mmc.a;
            Locale locale = Locale.US;
            String strJ = px3.j("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (this.s2) {
                oq3.j(strJ);
            } else {
                q8f.C("ExoPlayerImpl", strJ, this.t2 ? null : new IllegalStateException());
                this.t2 = true;
            }
        }
    }
}
