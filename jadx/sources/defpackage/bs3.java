package defpackage;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import androidx.media3.common.b;
import androidx.media3.exoplayer.audio.AudioOutput$WriteException;
import androidx.media3.exoplayer.audio.AudioOutputProvider$ConfigurationException;
import androidx.media3.exoplayer.audio.AudioOutputProvider$InitializationException;
import androidx.media3.exoplayer.audio.AudioSink$ConfigurationException;
import androidx.media3.exoplayer.audio.AudioSink$InitializationException;
import androidx.media3.exoplayer.audio.AudioSink$WriteException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bs3 {
    public long A;
    public long B;
    public long C;
    public int D;
    public int E;
    public long F;
    public boolean G;
    public boolean H;
    public long I;
    public long J;
    public float K;
    public ByteBuffer L;
    public int M;
    public ByteBuffer N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public int T;
    public boolean U;
    public mk0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final zr2 b;
    public boolean b0;
    public final ip1 c;
    public long c0;
    public final iec d;
    public long d0;
    public final s8c e;
    public Handler e0;
    public final s8c f;
    public final up9 g;
    public final ArrayDeque h;
    public int i;
    public yr3 j;
    public final sy0 k;
    public final sy0 l;
    public h49 m;
    public d26 n;
    public zr3 o;
    public zr3 p;
    public pe0 q;
    public bg0 r;
    public xr3 s;
    public zf0 t;
    public ad0 u;
    public as3 v;
    public as3 w;
    public b39 x;
    public boolean y;
    public long z;

    public bs3(xx1 xx1Var) {
        int deviceId;
        Context context = (Context) xx1Var.b;
        this.a = context == null ? null : context.getApplicationContext();
        this.u = ad0.d;
        this.b = (zr2) xx1Var.d;
        this.i = 0;
        this.r = (bg0) xx1Var.f;
        ip1 ip1Var = new ip1();
        this.c = ip1Var;
        iec iecVar = new iec();
        iecVar.m = mmc.b;
        this.d = iecVar;
        this.e = new s8c(1);
        this.f = new s8c(0);
        this.g = b66.v(iecVar, ip1Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new mk0();
        b39 b39Var = b39.d;
        this.w = new as3(b39Var, 0L, 0L);
        this.x = b39Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new sy0(this);
        this.l = new sy0(this);
        int i = -1;
        if (Build.VERSION.SDK_INT >= 34 && context != null && (deviceId = context.getDeviceId()) != 0 && deviceId != -1) {
            i = deviceId;
        }
        this.X = i;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00c0  */
    public static int i(int i, ByteBuffer byteBuffer) {
        int i2;
        int i3;
        byte b;
        int i4;
        byte b2;
        int i5;
        int i6;
        int i7;
        int i8;
        if (i == 20) {
            if ((byteBuffer.get(5) & 2) == 0) {
                i2 = 0;
            } else {
                byte b3 = byteBuffer.get(26);
                int i9 = 28;
                int i10 = 28;
                for (int i11 = 0; i11 < b3; i11++) {
                    i10 += byteBuffer.get(i11 + 27);
                }
                byte b4 = byteBuffer.get(i10 + 26);
                for (int i12 = 0; i12 < b4; i12++) {
                    i9 += byteBuffer.get(i10 + 27 + i12);
                }
                i2 = i10 + i9;
            }
            int i13 = byteBuffer.get(i2 + 26) + 27 + i2;
            return (int) ((knf.c(byteBuffer.get(i13), byteBuffer.limit() - i13 > 1 ? byteBuffer.get(i13 + 1) : (byte) 0) * 48000) / 1000000);
        }
        if (i != 30) {
            switch (i) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    break;
                case 9:
                    int iPosition = byteBuffer.position();
                    String str = mmc.a;
                    int iReverseBytes = byteBuffer.getInt(iPosition);
                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                        iReverseBytes = Integer.reverseBytes(iReverseBytes);
                    }
                    if ((iReverseBytes & (-2097152)) != -2097152 || (i6 = (iReverseBytes >>> 19) & 3) == 1 || (i7 = (iReverseBytes >>> 17) & 3) == 0) {
                        i5 = -1;
                    } else {
                        int i14 = (iReverseBytes >>> 12) & 15;
                        int i15 = (iReverseBytes >>> 10) & 3;
                        if (i14 == 0 || i14 == 15 || i15 == 3) {
                            i5 = -1;
                        } else {
                            i5 = 1152;
                            if (i7 != 1) {
                                if (i7 != 2) {
                                    if (i7 != 3) {
                                        g8a.b();
                                        return 0;
                                    }
                                    i5 = 384;
                                }
                            } else if (i6 != 3) {
                                i5 = 576;
                            }
                        }
                    }
                    if (i5 != -1) {
                        return i5;
                    }
                    g8a.b();
                    return 0;
                case 10:
                    return 1024;
                case 11:
                case 12:
                    return 2048;
                default:
                    switch (i) {
                        case 14:
                            int iPosition2 = byteBuffer.position();
                            int iLimit = byteBuffer.limit() - 10;
                            int i16 = iPosition2;
                            while (true) {
                                if (i16 <= iLimit) {
                                    String str2 = mmc.a;
                                    int iReverseBytes2 = byteBuffer.getInt(i16 + 4);
                                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                        iReverseBytes2 = Integer.reverseBytes(iReverseBytes2);
                                    }
                                    if ((iReverseBytes2 & (-2)) == -126718022) {
                                        i8 = i16 - iPosition2;
                                    } else {
                                        i16++;
                                    }
                                } else {
                                    i8 = -1;
                                }
                            }
                            if (i8 == -1) {
                                return 0;
                            }
                            return (40 << ((byteBuffer.get((byteBuffer.position() + i8) + (((byteBuffer.get((byteBuffer.position() + i8) + 7) & 255) == 187 ? (byte) 1 : (byte) 0) != 0 ? 9 : 8)) >> 4) & 7)) * 16;
                        case 15:
                            return 512;
                        case 16:
                            return 1024;
                        case 17:
                            byte[] bArr = new byte[16];
                            int iPosition3 = byteBuffer.position();
                            byteBuffer.get(bArr);
                            byteBuffer.position(iPosition3);
                            return fy0.h(new rn1(bArr, 16)).c;
                        case 18:
                            break;
                        default:
                            oq3.j(oe9.j(i, "Unexpected audio encoding: "));
                            return 0;
                    }
                    break;
            }
            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                return ro0.b[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
            }
            return 1536;
        }
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return 1024;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return 4096;
        }
        int iPosition4 = byteBuffer.position();
        byte b5 = byteBuffer.get(iPosition4);
        if (b5 != -2) {
            if (b5 == -1) {
                i3 = (byteBuffer.get(iPosition4 + 4) & 7) << 4;
                b2 = byteBuffer.get(iPosition4 + 7);
            } else if (b5 != 31) {
                i3 = (byteBuffer.get(iPosition4 + 4) & 1) << 6;
                b = byteBuffer.get(iPosition4 + 5);
            } else {
                i3 = (byteBuffer.get(iPosition4 + 5) & 7) << 4;
                b2 = byteBuffer.get(iPosition4 + 6);
            }
            i4 = b2 & 60;
            return (((i4 >> 2) | i3) + 1) * 32;
        }
        i3 = (byteBuffer.get(iPosition4 + 5) & 1) << 6;
        b = byteBuffer.get(iPosition4 + 4);
        i4 = b & 252;
        return (((i4 >> 2) | i3) + 1) * 32;
    }

    public final void a(long j) {
        b39 b39Var;
        boolean z;
        boolean zV = v();
        int i = 0;
        zr2 zr2Var = this.b;
        if (zV) {
            b39Var = b39.d;
        } else {
            if (this.Y || !this.p.e()) {
                b39Var = b39.d;
            } else {
                int i2 = ((b) this.p.c).M;
                b39Var = this.x;
                wgb wgbVar = (wgb) zr2Var.d;
                float f = b39Var.a;
                crf.f(f > 0.0f);
                if (wgbVar.d != f) {
                    wgbVar.d = f;
                    wgbVar.j = true;
                }
                float f2 = b39Var.b;
                crf.f(f2 > 0.0f);
                if (wgbVar.e != f2) {
                    wgbVar.e = f2;
                    wgbVar.j = true;
                }
            }
            this.x = b39Var;
        }
        b39 b39Var2 = b39Var;
        if (this.Y || !this.p.e()) {
            z = false;
        } else {
            int i3 = ((b) this.p.c).M;
            z = this.y;
            ((r6b) zr2Var.c).j = z;
        }
        this.y = z;
        this.h.add(new as3(b39Var2, Math.max(0L, j), mmc.N(((ne0) this.p.e).b, j())));
        u(j);
        d26 d26Var = this.n;
        if (d26Var != null) {
            boolean z2 = this.y;
            ze0 ze0Var = ((ys7) d26Var.b).W2;
            Handler handler = ze0Var.a;
            if (handler != null) {
                handler.post(new ye0(ze0Var, z2, i));
            }
        }
    }

    public final zf0 b(ne0 ne0Var) throws AudioSink$InitializationException {
        try {
            return this.r.a(ne0Var);
        } catch (AudioOutputProvider$InitializationException e) {
            AudioSink$InitializationException audioSink$InitializationException = new AudioSink$InitializationException(ne0Var.b, ne0Var.c, ne0Var.a, ne0Var.f, (b) this.p.c, ne0Var.e, e);
            d26 d26Var = this.n;
            if (d26Var == null) {
                throw audioSink$InitializationException;
            }
            d26Var.w(audioSink$InitializationException);
            throw audioSink$InitializationException;
        }
    }

    public final void c(if0 if0Var) {
        int i;
        int i2;
        pe0 pe0Var;
        b bVar;
        if (this.s == null && this.a != null) {
            xr3 xr3Var = new xr3(this);
            this.s = xr3Var;
            bg0 bg0Var = this.r;
            bg0Var.f();
            u67 u67Var = bg0Var.e;
            if (u67Var == null) {
                u67Var = new u67(Thread.currentThread());
                bg0Var.e = u67Var;
            }
            u67Var.a(xr3Var);
        }
        b bVar2 = if0Var.a;
        String str = bVar2.p;
        int i3 = bVar2.J;
        int i4 = bVar2.M;
        if ("audio/raw".equals(str)) {
            crf.f(mmc.D(i4));
            int iO = mmc.o(i4) * i3;
            x56 x56Var = new x56(4);
            x56Var.d(this.g);
            x56Var.b(this.e);
            te0[] te0VarArr = (te0[]) this.b.b;
            x56Var.c(te0VarArr.length, te0VarArr);
            pe0 pe0Var2 = new pe0(x56Var.g());
            if (pe0Var2.equals(this.q)) {
                pe0Var2 = this.q;
            }
            int i5 = bVar2.N;
            int i6 = bVar2.O;
            iec iecVar = this.d;
            iecVar.i = i5;
            iecVar.j = i6;
            this.c.i = if0Var.b;
            try {
                qe0 qe0VarA = pe0Var2.a(new qe0(bVar2));
                int i7 = qe0VarA.b;
                int i8 = qe0VarA.c;
                e75 e75VarA = bVar2.a();
                e75VarA.L = i8;
                e75VarA.K = qe0VarA.a;
                e75VarA.I = i7;
                e75VarA.J = i7 == i3 ? bVar2.K : -1;
                b bVar3 = new b(e75VarA);
                int iO2 = mmc.o(i8) * i7;
                i = iO;
                i2 = iO2;
                pe0Var = pe0Var2;
                bVar = bVar3;
            } catch (AudioProcessor$UnhandledAudioFormatException e) {
                throw new AudioSink$ConfigurationException(e, bVar2);
            }
        } else {
            f45 f45Var = b66.b;
            i = -1;
            i2 = -1;
            pe0Var = new pe0(up9.e);
            bVar = bVar2;
        }
        ke0 ke0VarG = g(bVar);
        b bVar4 = ke0VarG.a;
        try {
            ne0 ne0VarC = this.r.c(ke0VarG);
            boolean z = ne0VarC.e;
            if (ne0VarC.a == 0) {
                throw new AudioSink$ConfigurationException(bVar4, ih1.j("Invalid output encoding (isOffload=", ")", z));
            }
            if (ne0VarC.c == 0) {
                throw new AudioSink$ConfigurationException(bVar4, ih1.j("Invalid output channel config (isOffload=", ")", z));
            }
            this.a0 = false;
            b8c b8cVar = if0Var.c;
            mu7 mu7Var = if0Var.d;
            zr3 zr3Var = new zr3(bVar2, bVar, i, i2, ne0VarC, pe0Var, b8cVar, mu7Var != null ? mu7Var.a : null);
            if (m()) {
                this.o = zr3Var;
            } else {
                this.p = zr3Var;
            }
        } catch (AudioOutputProvider$ConfigurationException e2) {
            throw new AudioSink$ConfigurationException(e2, bVar2);
        }
    }

    public final void d(long j) throws Exception {
        d26 d26Var;
        fu4 fu4Var;
        boolean z;
        sy0 sy0Var = this.l;
        if (this.N == null) {
            return;
        }
        boolean z2 = false;
        if (((Exception) sy0Var.c) != null) {
            ((bs3) sy0Var.d).r.getClass();
            synchronized (zf0.p) {
                z = zf0.r > 0;
            }
            if (z || SystemClock.elapsedRealtime() < sy0Var.b) {
                return;
            }
        }
        int iRemaining = this.N.remaining();
        try {
            boolean zC = this.t.c(this.N, this.M, j);
            this.Z = SystemClock.elapsedRealtime();
            sy0Var.c = null;
            sy0Var.a = -9223372036854775807L;
            sy0Var.b = -9223372036854775807L;
            if (this.t.a.isOffloadedPlayback()) {
                if (this.C > 0) {
                    this.b0 = false;
                }
                if (this.R && (d26Var = this.n) != null && !zC && !this.b0 && (fu4Var = ((ys7) d26Var.b).V1) != null) {
                    fu4Var.a.g2 = true;
                }
            }
            int iRemaining2 = iRemaining - this.N.remaining();
            if (this.p.e()) {
                this.B += (long) iRemaining2;
            }
            zr3 zr3Var = this.p;
            if (zC) {
                if (!zr3Var.e()) {
                    crf.q(this.N == this.L);
                    this.C = ((((long) this.D) * ((long) this.M)) - this.F) + this.C;
                    this.F = 0L;
                }
                this.N = null;
                return;
            }
            if (zr3Var.e() || iRemaining2 <= 0) {
                return;
            }
            crf.q(this.E > 0);
            long jP = mmc.P(this.E - this.N.remaining(), ((long) this.M) * ((long) this.D), this.E, RoundingMode.CEILING);
            this.C += jP - this.F;
            this.F = jP;
        } catch (AudioOutput$WriteException e) {
            boolean z3 = e.b;
            if (z3) {
                if (j() > 0) {
                    z2 = true;
                } else if (this.t.a.isOffloadedPlayback()) {
                    if (((ne0) this.p.e).e) {
                        this.a0 = true;
                    }
                    z2 = true;
                }
            }
            AudioSink$WriteException audioSink$WriteException = new AudioSink$WriteException(e.a, (b) this.p.c, z2);
            d26 d26Var2 = this.n;
            if (d26Var2 != null) {
                d26Var2.w(audioSink$WriteException);
            }
            if (z3) {
                throw audioSink$WriteException;
            }
            sy0Var.n(audioSink$WriteException);
        }
    }

    public final boolean e() throws Exception {
        ByteBuffer byteBuffer;
        if (!this.q.f()) {
            d(Long.MIN_VALUE);
            return this.N == null;
        }
        this.q.h();
        p(Long.MIN_VALUE);
        return this.q.e() && ((byteBuffer = this.N) == null || !byteBuffer.hasRemaining());
    }

    public final void f() {
        if (m()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new as3(this.x, 0L, 0L);
            this.I = 0L;
            this.v = null;
            this.h.clear();
            this.L = null;
            this.M = 0;
            this.N = null;
            this.P = false;
            this.O = false;
            this.Q = false;
            this.d.o = 0L;
            u(-9223372036854775807L);
            this.j = null;
            zr3 zr3Var = this.o;
            if (zr3Var != null) {
                this.p = zr3Var;
                this.o = null;
            }
            zf0 zf0Var = this.t;
            if (zf0Var.e.d.getPlayState() == 3) {
                zf0Var.a.pause();
            }
            if (zf0Var.a.isOffloadedPlayback()) {
                b20 b20Var = zf0Var.h;
                b20Var.getClass();
                ((zf0) b20Var.c).a.unregisterStreamEventCallback((yf0) b20Var.b);
                ((Handler) b20Var.a).removeCallbacksAndMessages(null);
            }
            hxa hxaVar = zf0Var.d;
            if (hxaVar != null) {
                AudioTrack audioTrack = (AudioTrack) hxaVar.b;
                wf0 wf0Var = (wf0) hxaVar.e;
                wf0Var.getClass();
                audioTrack.removeOnRoutingChangedListener(wf0Var);
                hxaVar.e = null;
                zf0Var.d = null;
            }
            AudioTrack audioTrack2 = zf0Var.a;
            u67 u67Var = zf0Var.i;
            Handler handlerK = mmc.k(null);
            synchronized (zf0.p) {
                try {
                    ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = zf0.q;
                    int i = 2;
                    if (scheduledExecutorServiceNewSingleThreadScheduledExecutor == null) {
                        scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new m63("ExoPlayer:AudioTrackReleaseThread", 2));
                        zf0.q = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                    }
                    zf0.r++;
                    scheduledExecutorServiceNewSingleThreadScheduledExecutor.schedule(new l1(i, audioTrack2, handlerK, u67Var), 20L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.t = null;
        }
        sy0 sy0Var = this.l;
        sy0Var.c = null;
        sy0Var.a = -9223372036854775807L;
        sy0Var.b = -9223372036854775807L;
        sy0 sy0Var2 = this.k;
        sy0Var2.c = null;
        sy0Var2.a = -9223372036854775807L;
        sy0Var2.b = -9223372036854775807L;
        this.c0 = 0L;
        this.d0 = 0L;
        Handler handler = this.e0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public final ke0 g(b bVar) {
        ke0 ke0Var = new ke0(bVar);
        ke0Var.b = this.u;
        ke0Var.d = this.i != 0;
        ke0Var.c = this.W;
        ke0Var.e = this.T;
        ke0Var.g = this.Y;
        ke0Var.f = this.X;
        return new ke0(ke0Var);
    }

    public final int h(b bVar) {
        boolean z;
        if (!mmc.D(bVar.M) || bVar.M == 2) {
            z = false;
        } else {
            e75 e75VarA = bVar.a();
            e75VarA.L = 2;
            bVar = new b(e75VarA);
            z = true;
        }
        int i = this.r.b(g(bVar)).d;
        if (i != 1) {
            if (i != 2) {
                return 0;
            }
            if (!z) {
                return 2;
            }
        }
        return 1;
    }

    public final long j() {
        if (!this.p.e()) {
            return this.C;
        }
        long j = this.B;
        long j2 = this.p.b;
        return ((j + j2) - 1) / j2;
    }

    public final boolean k() {
        if (!m()) {
            return false;
        }
        if (this.t.a.isOffloadedPlayback() && this.Q) {
            return false;
        }
        long j = j();
        long jA = this.t.a();
        zf0 zf0Var = this.t;
        zf0Var.getClass();
        return j > mmc.l(zf0Var.a.getSampleRate(), jA);
    }

    public final boolean l() throws AudioSink$InitializationException {
        int iE;
        zf0 zf0VarB;
        b85 b85Var;
        boolean z;
        sy0 sy0Var = this.k;
        if (((Exception) sy0Var.c) != null) {
            ((bs3) sy0Var.d).r.getClass();
            synchronized (zf0.p) {
                z = zf0.r > 0;
            }
            if (z || SystemClock.elapsedRealtime() < sy0Var.b) {
                return false;
            }
        }
        try {
            zf0VarB = b((ne0) this.p.e);
        } catch (AudioSink$InitializationException e) {
            ne0 ne0Var = (ne0) this.p.e;
            int iMax = ne0Var.f;
            boolean zD = mmc.D(ne0Var.a);
            zr3 zr3Var = this.p;
            if (zD) {
                iE = ((ne0) zr3Var.e).b * zr3Var.b;
            } else {
                int i = ((b) zr3Var.c).k;
                if (i != -1) {
                    iE = i / 8;
                } else {
                    iE = irf.e(((ne0) zr3Var.e).a);
                    if (iE == -2147483647) {
                        iE = 1000000;
                    }
                }
            }
            ne0 ne0Var2 = (ne0) this.p.e;
            int iMax2 = Math.max(iE, AudioTrack.getMinBufferSize(ne0Var2.b, ne0Var2.c, ne0Var2.a));
            int i2 = this.p.b;
            if (i2 == -1) {
                i2 = 1;
            }
            while (true) {
                if (iMax <= iMax2) {
                    if (!((ne0) this.p.e).e) {
                        throw e;
                    }
                    this.a0 = true;
                    throw e;
                }
                iMax = Math.max(iMax2, iMax / 2);
                int i3 = iMax % i2;
                if (i3 != 0) {
                    iMax = (i2 - i3) + iMax;
                }
                me0 me0VarA = ((ne0) this.p.e).a();
                me0VarA.f = iMax;
                ne0 ne0Var3 = new ne0(me0VarA);
                try {
                    zf0 zf0VarB2 = b(ne0Var3);
                    this.p = this.p.c(ne0Var3);
                    zf0VarB = zf0VarB2;
                    break;
                } catch (AudioSink$InitializationException e2) {
                    e.addSuppressed(e2);
                }
            }
        }
        this.t = zf0VarB;
        yr3 yr3Var = new yr3(this, (ne0) this.p.e);
        this.j = yr3Var;
        zf0VarB.i.a(yr3Var);
        if (this.t.a.isOffloadedPlayback()) {
            zr3 zr3Var2 = this.p;
            if (((ne0) zr3Var2.e).k) {
                zf0 zf0Var = this.t;
                b bVar = (b) zr3Var2.c;
                zf0Var.a.setOffloadDelayPadding(bVar.N, bVar.O);
            }
        }
        h49 h49Var = this.m;
        if (h49Var != null) {
            zf0 zf0Var2 = this.t;
            zf0Var2.getClass();
            if (Build.VERSION.SDK_INT >= 31) {
                LogSessionId logSessionIdA = h49Var.a();
                LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
                if (!logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                    zf0Var2.a.setLogSessionId(logSessionIdA);
                }
            }
        }
        if (m()) {
            this.t.a.setVolume(this.K);
        }
        this.V.getClass();
        AudioDeviceInfo audioDeviceInfo = this.W;
        if (audioDeviceInfo != null) {
            this.t.a.setPreferredDevice(audioDeviceInfo);
        }
        this.H = true;
        int audioSessionId = this.t.a.getAudioSessionId();
        boolean z2 = audioSessionId != this.T;
        this.T = audioSessionId;
        d26 d26Var = this.n;
        if (d26Var != null) {
            Object obj = this.p.e;
            i08 i08Var = new i08();
            ze0 ze0Var = ((ys7) d26Var.b).W2;
            Handler handler = ze0Var.a;
            if (handler != null) {
                handler.post(new xe0(ze0Var, i08Var, 9));
            }
            if (z2) {
                this.U = true;
                zr3 zr3Var3 = this.p;
                me0 me0VarA2 = ((ne0) zr3Var3.e).a();
                me0VarA2.h = this.T;
                this.p = zr3Var3.c(new ne0(me0VarA2));
                zr3 zr3Var4 = this.o;
                if (zr3Var4 != null) {
                    me0 me0VarA3 = ((ne0) zr3Var4.e).a();
                    me0VarA3.h = this.T;
                    this.o = zr3Var4.c(new ne0(me0VarA3));
                }
                d26 d26Var2 = this.n;
                int i4 = this.T;
                ys7 ys7Var = (ys7) d26Var2.b;
                if (Build.VERSION.SDK_INT >= 35 && (b85Var = ys7Var.Y2) != null) {
                    b85Var.K(i4);
                }
                ze0 ze0Var2 = ys7Var.W2;
                Handler handler2 = ze0Var2.a;
                if (handler2 != null) {
                    handler2.post(new oq(ze0Var2, i4, 2));
                }
            }
        }
        return true;
    }

    public final boolean m() {
        return this.t != null;
    }

    public final void n() {
        this.R = true;
        if (m()) {
            zf0 zf0Var = this.t;
            AudioTrack audioTrack = zf0Var.a;
            cg0 cg0Var = zf0Var.e;
            if (cg0Var.u != -9223372036854775807L) {
                cg0Var.b.getClass();
                cg0Var.u = mmc.I(SystemClock.elapsedRealtime());
            }
            cg0Var.j = mmc.N(cg0Var.e, cg0Var.a());
            cg0Var.h.a(0);
            if (!zf0Var.j || audioTrack.isOffloadedPlayback()) {
                audioTrack.play();
            }
        }
    }

    public final void o() {
        if (this.P) {
            return;
        }
        this.P = true;
        if (this.t.a.isOffloadedPlayback()) {
            this.Q = false;
        }
        zf0 zf0Var = this.t;
        if (zf0Var.j) {
            return;
        }
        zf0Var.j = true;
        cg0 cg0Var = zf0Var.e;
        long jB = zf0Var.b();
        cg0Var.w = cg0Var.a();
        cg0Var.b.getClass();
        cg0Var.u = mmc.I(SystemClock.elapsedRealtime());
        cg0Var.x = jB;
        zf0Var.a.stop();
    }

    public final void p(long j) throws Exception {
        d(j);
        if (this.N != null) {
            return;
        }
        if (!this.q.f()) {
            ByteBuffer byteBuffer = this.L;
            if (byteBuffer != null) {
                t(byteBuffer);
                d(j);
                return;
            }
            return;
        }
        while (!this.q.e()) {
            do {
                ByteBuffer byteBufferD = this.q.d();
                if (byteBufferD.hasRemaining()) {
                    t(byteBufferD);
                    d(j);
                } else {
                    ByteBuffer byteBuffer2 = this.L;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.q.i(this.L);
                    }
                }
            } while (this.N == null);
            return;
        }
    }

    public final void q() {
        zr3 zr3Var = this.p;
        if (zr3Var != null) {
            zr3 zr3Var2 = this.o;
            if (zr3Var2 != null) {
                this.p = zr3Var2;
                this.o = null;
                zr3Var = zr3Var2;
            }
            try {
                this.p = this.p.c(this.r.c(g((b) zr3Var.d)));
            } catch (AudioOutputProvider$ConfigurationException e) {
                x21.q(new AudioSink$ConfigurationException(e, (b) this.p.c));
                return;
            }
        }
        f();
    }

    public final void r() {
        f();
        f45 f45VarListIterator = this.g.listIterator(0);
        while (f45VarListIterator.hasNext()) {
            ((te0) f45VarListIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        pe0 pe0Var = this.q;
        if (pe0Var != null) {
            pe0Var.j();
        }
        this.R = false;
        this.a0 = false;
    }

    public final void s() {
        if (m()) {
            zf0 zf0Var = this.t;
            b39 b39Var = this.x;
            AudioTrack audioTrack = zf0Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(mmc.f(b39Var.a, 0.1f, 8.0f)).setPitch(mmc.f(b39Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                q8f.C("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            cg0 cg0Var = zf0Var.e;
            cg0Var.i = audioTrack.getPlaybackParams().getSpeed();
            cg0Var.h.a(0);
            cg0Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new b39(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x023f  */
    /* JADX WARN: Code duplicated, block: B:101:0x024c  */
    /* JADX WARN: Code duplicated, block: B:102:0x0263  */
    /* JADX WARN: Code duplicated, block: B:103:0x0276 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x0278  */
    /* JADX WARN: Code duplicated, block: B:105:0x0280  */
    /* JADX WARN: Code duplicated, block: B:106:0x0287  */
    /* JADX WARN: Code duplicated, block: B:107:0x0290  */
    /* JADX WARN: Code duplicated, block: B:117:0x01e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x02a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x005b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0038  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bb A[PHI: r9
      0x00bb: PHI (r9v93 double) = (r9v88 double), (r9v100 double) binds: [B:49:0x00f3, B:37:0x00b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c1 A[PHI: r9
      0x00c1: PHI (r9v89 double) = (r9v88 double), (r9v100 double) binds: [B:49:0x00f3, B:37:0x00b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x00dc A[PHI: r9
      0x00dc: PHI (r9v64 float) = (r9v59 float), (r9v99 float) binds: [B:59:0x0185, B:44:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x00e2 A[PHI: r9
      0x00e2: PHI (r9v60 float) = (r9v59 float), (r9v99 float) binds: [B:59:0x0185, B:44:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:69:0x01af  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:75:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:77:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:85:0x01cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:87:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:93:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:95:0x0201 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0203  */
    /* JADX WARN: Code duplicated, block: B:97:0x020c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0214  */
    /* JADX WARN: Code duplicated, block: B:99:0x022c  */
    public final void t(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferOrder;
        int i;
        byte b;
        int i2;
        int i3;
        int i4;
        float f;
        double d;
        float f2;
        float f3;
        double dMax;
        double d2;
        crf.q(this.N == null);
        if (byteBuffer.hasRemaining()) {
            if (this.p.e()) {
                int iL = (int) mmc.l(((ne0) this.p.e).b, mmc.I(20L));
                long j = j();
                long j2 = iL;
                if (j >= j2) {
                    byteBufferOrder = byteBuffer;
                } else {
                    zr3 zr3Var = this.p;
                    int i5 = ((ne0) zr3Var.e).a;
                    int i6 = zr3Var.b;
                    int i7 = (int) j;
                    byteBufferOrder = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int iPosition = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i7 < iL) {
                        if (i5 != 2) {
                            if (i5 == 3) {
                                i3 = ((byteBuffer.get() & 255) - 128) << 24;
                            } else if (i5 == 4) {
                                f2 = mmc.f(byteBuffer.getFloat(), -1.0f, 1.0f);
                                if (f2 < 0.0f) {
                                    f3 = (-f2) * (-2.14748365E9f);
                                } else {
                                    f3 = f2 * 2.14748365E9f;
                                }
                                i3 = (int) f3;
                            } else if (i5 == 21) {
                                i = ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                b = byteBuffer.get();
                            } else if (i5 != 22) {
                                if (i5 == 268435456) {
                                    i = (byteBuffer.get() & 255) << 24;
                                    i2 = (byteBuffer.get() & 255) << 16;
                                } else if (i5 == 1342177280) {
                                    i = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16);
                                    i2 = (byteBuffer.get() & 255) << 8;
                                } else if (i5 != 1610612736) {
                                    if (i5 == 1879048192) {
                                        dMax = Math.max(-1.0d, Math.min(byteBuffer.getDouble(), 1.0d));
                                        if (dMax < 0.0d) {
                                            d2 = (-dMax) * (-2.147483648E9d);
                                        } else {
                                            d2 = dMax * 2.147483647E9d;
                                        }
                                    } else if (i5 == 1895825408) {
                                        f2 = mmc.f(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt())), -1.0f, 1.0f);
                                        if (f2 < 0.0f) {
                                            f3 = (-f2) * (-2.14748365E9f);
                                        } else {
                                            f3 = f2 * 2.14748365E9f;
                                        }
                                        i3 = (int) f3;
                                    } else {
                                        if (i5 != 1912602624) {
                                            g8a.p();
                                            return;
                                        }
                                        dMax = Math.max(-1.0d, Math.min(Double.longBitsToDouble(Long.reverseBytes(byteBuffer.getLong())), 1.0d));
                                        if (dMax < 0.0d) {
                                            d2 = (-dMax) * (-2.147483648E9d);
                                        } else {
                                            d2 = dMax * 2.147483647E9d;
                                        }
                                    }
                                    i3 = (int) d2;
                                } else {
                                    i = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16) | ((byteBuffer.get() & 255) << 8);
                                    i2 = byteBuffer.get() & 255;
                                }
                                i3 = i | i2;
                            } else {
                                i = (byteBuffer.get() & 255) | ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                b = byteBuffer.get();
                            }
                            i4 = (int) ((((long) i3) * ((long) i7)) / j2);
                            if (i5 != 2) {
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 24));
                            } else if (i5 != 3) {
                                byteBufferOrder.put((byte) ((i4 >> 24) + 128));
                            } else if (i5 != 4) {
                                if (i5 != 21) {
                                    byteBufferOrder.put((byte) (i4 >> 8));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                } else if (i5 != 22) {
                                    byteBufferOrder.put((byte) i4);
                                    byteBufferOrder.put((byte) (i4 >> 8));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                } else if (i5 != 268435456) {
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                } else if (i5 != 1342177280) {
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                    byteBufferOrder.put((byte) (i4 >> 8));
                                } else if (i5 != 1610612736) {
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                    byteBufferOrder.put((byte) (i4 >> 8));
                                    byteBufferOrder.put((byte) i4);
                                } else if (i5 != 1879048192) {
                                    if (i5 != 1895825408) {
                                        if (i4 < 0) {
                                            f = (-i4) / (-2.14748365E9f);
                                        } else {
                                            f = i4 / 2.14748365E9f;
                                        }
                                        byteBufferOrder.putInt(Integer.reverseBytes(Float.floatToIntBits(f)));
                                    } else {
                                        if (i5 == 1912602624) {
                                            g8a.p();
                                            return;
                                        }
                                        if (i4 < 0) {
                                            d = (-i4) / (-2.147483648E9d);
                                        } else {
                                            d = ((double) i4) / 2.147483647E9d;
                                        }
                                        byteBufferOrder.putLong(Long.reverseBytes(Double.doubleToLongBits(d)));
                                    }
                                } else if (i4 < 0) {
                                    byteBufferOrder.putDouble((-i4) / (-2.147483648E9d));
                                } else {
                                    byteBufferOrder.putDouble(((double) i4) / 2.147483647E9d);
                                }
                            } else if (i4 < 0) {
                                byteBufferOrder.putFloat((-i4) / (-2.14748365E9f));
                            } else {
                                byteBufferOrder.putFloat(i4 / 2.14748365E9f);
                            }
                            if (byteBuffer.position() == iPosition + i6) {
                                i7++;
                                iPosition = byteBuffer.position();
                            }
                        } else {
                            i = (byteBuffer.get() & 255) << 16;
                            b = byteBuffer.get();
                        }
                        i2 = (b & 255) << 24;
                        i3 = i | i2;
                        i4 = (int) ((((long) i3) * ((long) i7)) / j2);
                        if (i5 != 2) {
                            byteBufferOrder.put((byte) (i4 >> 16));
                            byteBufferOrder.put((byte) (i4 >> 24));
                        } else if (i5 != 3) {
                            byteBufferOrder.put((byte) ((i4 >> 24) + 128));
                        } else if (i5 != 4) {
                            if (i5 != 21) {
                                byteBufferOrder.put((byte) (i4 >> 8));
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 24));
                            } else if (i5 != 22) {
                                byteBufferOrder.put((byte) i4);
                                byteBufferOrder.put((byte) (i4 >> 8));
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 24));
                            } else if (i5 != 268435456) {
                                byteBufferOrder.put((byte) (i4 >> 24));
                                byteBufferOrder.put((byte) (i4 >> 16));
                            } else if (i5 != 1342177280) {
                                byteBufferOrder.put((byte) (i4 >> 24));
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 8));
                            } else if (i5 != 1610612736) {
                                byteBufferOrder.put((byte) (i4 >> 24));
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 8));
                                byteBufferOrder.put((byte) i4);
                            } else if (i5 != 1879048192) {
                                if (i5 != 1895825408) {
                                    if (i4 < 0) {
                                        f = (-i4) / (-2.14748365E9f);
                                    } else {
                                        f = i4 / 2.14748365E9f;
                                    }
                                    byteBufferOrder.putInt(Integer.reverseBytes(Float.floatToIntBits(f)));
                                } else {
                                    if (i5 == 1912602624) {
                                        g8a.p();
                                        return;
                                    }
                                    if (i4 < 0) {
                                        d = (-i4) / (-2.147483648E9d);
                                    } else {
                                        d = ((double) i4) / 2.147483647E9d;
                                    }
                                    byteBufferOrder.putLong(Long.reverseBytes(Double.doubleToLongBits(d)));
                                }
                            } else if (i4 < 0) {
                                byteBufferOrder.putDouble((-i4) / (-2.147483648E9d));
                            } else {
                                byteBufferOrder.putDouble(((double) i4) / 2.147483647E9d);
                            }
                        } else if (i4 < 0) {
                            byteBufferOrder.putFloat((-i4) / (-2.14748365E9f));
                        } else {
                            byteBufferOrder.putFloat(i4 / 2.14748365E9f);
                        }
                        if (byteBuffer.position() == iPosition + i6) {
                            i7++;
                            iPosition = byteBuffer.position();
                        }
                    }
                    byteBufferOrder.put(byteBuffer);
                    byteBufferOrder.flip();
                }
            } else {
                byteBufferOrder = byteBuffer;
            }
            this.N = byteBufferOrder;
        }
    }

    public final void u(long j) {
        long j2;
        zr3 zr3Var = this.p;
        this.q = (pe0) zr3Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((b8c) zr3Var.g) != b8c.a && zr3Var.h != null) {
                z7c z7cVar = new z7c();
                zr3 zr3Var2 = this.p;
                ((b8c) zr3Var2.g).g(zr3Var2.h, z7cVar);
                j2 += z7cVar.e;
            }
        }
        pe0 pe0Var = this.q;
        re0 re0Var = new re0(0);
        zr3 zr3Var3 = this.p;
        re0Var.b = (b8c) zr3Var3.g;
        re0Var.c = zr3Var3.h;
        re0Var.a = j2;
        pe0Var.b(re0Var.b());
    }

    public final boolean v() {
        zr3 zr3Var = this.p;
        return zr3Var != null && ((ne0) zr3Var.e).j;
    }
}
