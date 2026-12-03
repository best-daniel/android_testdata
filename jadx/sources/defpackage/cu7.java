package defpackage;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.ParserException;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.b;
import androidx.media3.datasource.FileDataSource$FileDataSourceException;
import androidx.media3.datasource.HttpDataSource$HttpDataSourceException;
import androidx.media3.datasource.HttpDataSource$InvalidContentTypeException;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import androidx.media3.datasource.UdpDataSource$UdpDataSourceException;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.audio.AudioSink$InitializationException;
import androidx.media3.exoplayer.audio.AudioSink$WriteException;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager$MissingSchemeDataException;
import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import androidx.media3.exoplayer.drm.UnsupportedDrmException;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$DecoderInitializationException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cu7 implements ni {
    public int A;
    public boolean B;
    public final Context a;
    public final av3 c;
    public final PlaybackSession d;
    public String j;
    public PlaybackMetrics.Builder k;
    public int l;
    public PlaybackException o;
    public b85 p;
    public b85 q;
    public b85 r;
    public b s;
    public b t;
    public b u;
    public boolean v;
    public int w;
    public boolean x;
    public int y;
    public int z;
    public final Executor b = ro0.c();
    public final a8c f = new a8c();
    public final z7c g = new z7c();
    public final HashMap i = new HashMap();
    public final HashMap h = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public int m = 0;
    public int n = 0;

    public cu7(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        av3 av3Var = new av3();
        this.c = av3Var;
        av3Var.d = this;
    }

    public final boolean a(b85 b85Var) {
        String str;
        if (b85Var == null) {
            return false;
        }
        String str2 = (String) b85Var.c;
        av3 av3Var = this.c;
        synchronized (av3Var) {
            str = av3Var.f;
        }
        return str2.equals(str);
    }

    public final void b() {
        PlaybackMetrics.Builder builder = this.k;
        if (builder != null && this.B) {
            builder.setAudioUnderrunCount(this.A);
            this.k.setVideoFramesDropped(this.y);
            this.k.setVideoFramesPlayed(this.z);
            Long l = (Long) this.h.get(this.j);
            this.k.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = (Long) this.i.get(this.j);
            this.k.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.k.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            this.b.execute(new dn7(4, this, this.k.build()));
        }
        this.k = null;
        this.j = null;
        this.A = 0;
        this.y = 0;
        this.z = 0;
        this.s = null;
        this.t = null;
        this.u = null;
        this.B = false;
    }

    public final void c(b8c b8cVar, mu7 mu7Var) {
        int iB;
        PlaybackMetrics.Builder builder = this.k;
        if (mu7Var == null || (iB = b8cVar.b(mu7Var.a)) == -1) {
            return;
        }
        z7c z7cVar = this.g;
        int i = 0;
        b8cVar.f(iB, z7cVar, false);
        int i2 = z7cVar.c;
        a8c a8cVar = this.f;
        b8cVar.n(i2, a8cVar);
        ut7 ut7Var = a8cVar.b.b;
        if (ut7Var != null) {
            int iA = mmc.A(ut7Var.a, ut7Var.b);
            if (iA == 0) {
                i = 3;
            } else if (iA != 1) {
                i = iA != 2 ? 1 : 4;
            } else {
                i = 5;
            }
        }
        builder.setStreamType(i);
        if (a8cVar.k != -9223372036854775807L && !a8cVar.i && !a8cVar.g && !a8cVar.a()) {
            builder.setMediaDurationMillis(mmc.T(a8cVar.k));
        }
        builder.setPlaybackType(a8cVar.a() ? 2 : 1);
        this.B = true;
    }

    /* JADX WARN: Code duplicated, block: B:336:0x05a2 A[PHI: r2
      0x05a2: PHI (r2v9 int) = (r2v7 int), (r2v6 int) binds: [B:345:0x05b8, B:335:0x05a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:355:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:358:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:362:0x060c A[Catch: all -> 0x061b, TryCatch #2 {all -> 0x061b, blocks: (B:360:0x0608, B:362:0x060c, B:365:0x061d, B:366:0x0627, B:368:0x062d, B:370:0x063a, B:372:0x063e), top: B:383:0x0608 }] */
    /* JADX WARN: Code duplicated, block: B:368:0x062d A[Catch: all -> 0x061b, TryCatch #2 {all -> 0x061b, blocks: (B:360:0x0608, B:362:0x060c, B:365:0x061d, B:366:0x0627, B:368:0x062d, B:370:0x063a, B:372:0x063e), top: B:383:0x0608 }] */
    /* JADX WARN: Code duplicated, block: B:378:0x0648 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:383:0x0608 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void d(p39 p39Var, c96 c96Var) {
        int i;
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        in0 in0Var;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z2;
        int i17;
        av3 av3Var;
        String str;
        Iterator it;
        zu3 zu3Var;
        cu7 cu7Var;
        b bVar;
        DrmInitData drmInitData;
        int i18;
        if (((t15) c96Var.b).a.size() == 0) {
            return;
        }
        int i19 = 0;
        while (true) {
            boolean z3 = true;
            if (i19 >= ((t15) c96Var.b).a.size()) {
                break;
            }
            SparseBooleanArray sparseBooleanArray = ((t15) c96Var.b).a;
            crf.j(i19, sparseBooleanArray.size());
            int iKeyAt = sparseBooleanArray.keyAt(i19);
            mi miVar = (mi) ((SparseArray) c96Var.c).get(iKeyAt);
            miVar.getClass();
            av3 av3Var2 = this.c;
            if (iKeyAt == 0) {
                synchronized (av3Var2) {
                    try {
                        av3Var2.d.getClass();
                        b8c b8cVar = av3Var2.e;
                        av3Var2.e = miVar.b;
                        Iterator it2 = av3Var2.c.values().iterator();
                        while (it2.hasNext()) {
                            zu3 zu3Var2 = (zu3) it2.next();
                            if (!zu3Var2.b(b8cVar, av3Var2.e) || zu3Var2.a(miVar)) {
                                it2.remove();
                                if (zu3Var2.a.equals(av3Var2.f)) {
                                    av3Var2.a(zu3Var2);
                                }
                                if (zu3Var2.e) {
                                    av3Var2.d.f(miVar, zu3Var2.a);
                                }
                            }
                        }
                        av3Var2.d(miVar);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else if (iKeyAt == 11) {
                int i20 = this.l;
                synchronized (av3Var2) {
                    try {
                        av3Var2.d.getClass();
                        if (i20 != 0) {
                            z3 = false;
                        }
                        Iterator it3 = av3Var2.c.values().iterator();
                        while (it3.hasNext()) {
                            zu3 zu3Var3 = (zu3) it3.next();
                            if (zu3Var3.a(miVar)) {
                                it3.remove();
                                boolean zEquals = zu3Var3.a.equals(av3Var2.f);
                                if (zEquals) {
                                    av3Var2.a(zu3Var3);
                                }
                                if (zu3Var3.e) {
                                    if (z3 && zEquals) {
                                        boolean z4 = zu3Var3.f;
                                    }
                                    av3Var2.d.f(miVar, zu3Var3.a);
                                }
                            }
                        }
                        av3Var2.d(miVar);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } else {
                av3Var2.e(miVar);
            }
            i19++;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (c96Var.g(0)) {
            mi miVar2 = (mi) ((SparseArray) c96Var.c).get(0);
            miVar2.getClass();
            if (this.k != null) {
                c(miVar2.b, miVar2.d);
            }
        }
        if (c96Var.g(2) && this.k != null) {
            f45 f45VarListIterator = ((cu4) p39Var).M0().a.listIterator(0);
            loop3: while (true) {
                if (!f45VarListIterator.hasNext()) {
                    drmInitData = null;
                    break;
                }
                vbc vbcVar = (vbc) f45VarListIterator.next();
                for (int i21 = 0; i21 < vbcVar.a; i21++) {
                    if (vbcVar.e[i21] && (drmInitData = vbcVar.b.d[i21].t) != null) {
                        break loop3;
                    }
                }
            }
            if (drmInitData != null) {
                PlaybackMetrics.Builder builder = this.k;
                String str2 = mmc.a;
                int i22 = 0;
                while (true) {
                    if (i22 >= drmInitData.d) {
                        i18 = 1;
                        break;
                    }
                    UUID uuid = drmInitData.a[i22].b;
                    if (uuid.equals(g51.d)) {
                        i18 = 3;
                        break;
                    } else if (uuid.equals(g51.e)) {
                        i18 = 2;
                        break;
                    } else {
                        if (uuid.equals(g51.c)) {
                            i18 = 6;
                            break;
                        }
                        i22++;
                    }
                }
                builder.setDrmType(i18);
            }
        }
        if (c96Var.g(1011)) {
            this.A++;
        }
        PlaybackException playbackException = this.o;
        int i23 = 5;
        if (playbackException == null) {
            i13 = 2;
            i11 = 3;
            i2 = 8;
            i3 = 7;
            i4 = 6;
            i5 = 9;
            i12 = 1;
            i6 = 13;
        } else {
            int i24 = playbackException.a;
            Context context = this.a;
            boolean z5 = this.w == 4;
            if (i24 == 1001) {
                in0Var = new in0(20, 0);
            } else {
                if (playbackException instanceof ExoPlaybackException) {
                    ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
                    z = exoPlaybackException.c == 1;
                    i = exoPlaybackException.g;
                } else {
                    i = 0;
                    z = false;
                }
                Throwable cause = playbackException.getCause();
                cause.getClass();
                int i25 = 27;
                if (!(cause instanceof IOException)) {
                    i2 = 8;
                    i3 = 7;
                    i4 = 6;
                    i5 = 9;
                    if (z && (i == 0 || i == 1)) {
                        in0Var = new in0(35, 0);
                    } else if (z && i == 3) {
                        in0Var = new in0(15, 0);
                    } else if (z && i == 2) {
                        in0Var = new in0(23, 0);
                    } else if (cause instanceof MediaCodecRenderer$DecoderInitializationException) {
                        i6 = 13;
                        in0Var = new in0(13, mmc.r(((MediaCodecRenderer$DecoderInitializationException) cause).d));
                    } else {
                        i6 = 13;
                        if (cause instanceof MediaCodecDecoderException) {
                            in0Var = new in0(14, ((MediaCodecDecoderException) cause).a);
                        } else if (cause instanceof OutOfMemoryError) {
                            in0Var = new in0(14, 0);
                        } else if (cause instanceof AudioSink$InitializationException) {
                            in0Var = new in0(17, 0);
                        } else if (cause instanceof AudioSink$WriteException) {
                            in0Var = new in0(18, ((AudioSink$WriteException) cause).a);
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (mmc.q(errorCode)) {
                                case 6002:
                                    i25 = 24;
                                    break;
                                case 6003:
                                    i25 = 28;
                                    break;
                                case 6004:
                                    i25 = 25;
                                    break;
                                case 6005:
                                    i25 = 26;
                                    break;
                            }
                            in0Var = new in0(i25, errorCode);
                        } else {
                            in0Var = new in0(22, 0);
                        }
                    }
                    i6 = 13;
                } else if (cause instanceof HttpDataSource$InvalidResponseCodeException) {
                    in0Var = new in0(5, ((HttpDataSource$InvalidResponseCodeException) cause).c);
                } else {
                    if ((cause instanceof HttpDataSource$InvalidContentTypeException) || (cause instanceof ParserException)) {
                        i7 = 9;
                        i8 = 7;
                        i9 = 8;
                        i10 = 6;
                        in0Var = new in0(z5 ? 10 : 11, 0);
                    } else {
                        boolean z6 = cause instanceof HttpDataSource$HttpDataSourceException;
                        if (z6 || (cause instanceof UdpDataSource$UdpDataSourceException)) {
                            i7 = 9;
                            if (yd8.a(context).b() == 1) {
                                in0Var = new in0(3, 0);
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    in0Var = new in0(6, 0);
                                    i5 = 9;
                                    i4 = 6;
                                    i6 = 13;
                                    i2 = 8;
                                    i3 = 7;
                                } else {
                                    i10 = 6;
                                    if (cause2 instanceof SocketTimeoutException) {
                                        i8 = 7;
                                        in0Var = new in0(7, 0);
                                    } else {
                                        i8 = 7;
                                        if (z6 && ((HttpDataSource$HttpDataSourceException) cause).b == 1) {
                                            in0Var = new in0(4, 0);
                                        } else {
                                            i9 = 8;
                                            in0Var = new in0(8, 0);
                                        }
                                    }
                                    i5 = 9;
                                    i3 = i8;
                                    i4 = 6;
                                    i6 = 13;
                                    i2 = 8;
                                }
                            }
                        } else if (i24 == 1002) {
                            in0Var = new in0(21, 0);
                        } else if (cause instanceof DrmSession$DrmSessionException) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                int iR = mmc.r(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (mmc.q(iR)) {
                                    case 6002:
                                        i25 = 24;
                                        break;
                                    case 6003:
                                        i25 = 28;
                                        break;
                                    case 6004:
                                        i25 = 25;
                                        break;
                                    case 6005:
                                        i25 = 26;
                                        break;
                                }
                                in0Var = new in0(i25, iR);
                            } else if (cause3 instanceof MediaDrmResetException) {
                                in0Var = new in0(27, 0);
                            } else if (cause3 instanceof NotProvisionedException) {
                                in0Var = new in0(24, 0);
                            } else if (cause3 instanceof DeniedByServerException) {
                                in0Var = new in0(29, 0);
                            } else if (cause3 instanceof UnsupportedDrmException) {
                                in0Var = new in0(23, 0);
                            } else {
                                in0Var = cause3 instanceof DefaultDrmSessionManager$MissingSchemeDataException ? new in0(28, 0) : new in0(30, 0);
                            }
                        } else if ((cause instanceof FileDataSource$FileDataSourceException) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            in0Var = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new in0(32, 0) : new in0(31, 0);
                        } else {
                            i7 = 9;
                            in0Var = new in0(9, 0);
                        }
                        i5 = i7;
                        i6 = 13;
                        i2 = 8;
                        i3 = 7;
                        i4 = 6;
                    }
                    i5 = i7;
                    i3 = i8;
                    i2 = i9;
                    i4 = i10;
                    i6 = 13;
                }
                i11 = 3;
                this.b.execute(new dn7(i11, this, new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(jElapsedRealtime - this.e).setErrorCode(in0Var.a).setSubErrorCode(in0Var.b).setException(playbackException).build()));
                i12 = 1;
                this.B = true;
                this.o = null;
                i13 = 2;
            }
            i6 = 13;
            i2 = 8;
            i3 = 7;
            i4 = 6;
            i5 = 9;
            i11 = 3;
            this.b.execute(new dn7(i11, this, new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(jElapsedRealtime - this.e).setErrorCode(in0Var.a).setSubErrorCode(in0Var.b).setException(playbackException).build()));
            i12 = 1;
            this.B = true;
            this.o = null;
            i13 = 2;
        }
        if (c96Var.g(i13)) {
            wbc wbcVarM0 = ((cu4) p39Var).M0();
            boolean zA = wbcVarM0.a(i13);
            boolean zA2 = wbcVarM0.a(i12);
            boolean zA3 = wbcVarM0.a(i11);
            if (zA || zA2 || zA3) {
                if (zA) {
                    bVar = null;
                } else {
                    bVar = null;
                    if (!Objects.equals(this.s, null)) {
                        this.s = null;
                        g(1, jElapsedRealtime, null);
                    }
                }
                if (!zA2 && !Objects.equals(this.t, bVar)) {
                    this.t = bVar;
                    g(0, jElapsedRealtime, bVar);
                }
                if (!zA3 && !Objects.equals(this.u, bVar)) {
                    this.u = bVar;
                    g(2, jElapsedRealtime, bVar);
                }
            }
        }
        if (a(this.p)) {
            b bVar2 = (b) this.p.b;
            if (bVar2.x != -1) {
                if (!Objects.equals(this.s, bVar2)) {
                    this.s = bVar2;
                    g(1, jElapsedRealtime, bVar2);
                }
                this.p = null;
            }
        }
        if (a(this.q)) {
            b bVar3 = (b) this.q.b;
            if (!Objects.equals(this.t, bVar3)) {
                this.t = bVar3;
                g(0, jElapsedRealtime, bVar3);
            }
            this.q = null;
        }
        if (a(this.r)) {
            b bVar4 = (b) this.r.b;
            if (!Objects.equals(this.u, bVar4)) {
                this.u = bVar4;
                g(2, jElapsedRealtime, bVar4);
            }
            this.r = null;
        }
        switch (yd8.a(this.a).b()) {
            case 0:
                i14 = 0;
                break;
            case 1:
                i14 = i5;
                break;
            case 2:
                i14 = 2;
                break;
            case 3:
                i14 = 4;
                break;
            case 4:
                i14 = 5;
                break;
            case 5:
                i14 = i4;
                break;
            case 6:
            case 8:
            default:
                i14 = 1;
                break;
            case 7:
                i14 = 3;
                break;
            case 9:
                i14 = i2;
                break;
            case 10:
                i14 = i3;
                break;
        }
        if (i14 != this.n) {
            this.n = i14;
            i15 = 2;
            this.b.execute(new dn7(i15, this, new NetworkEvent.Builder().setNetworkType(i14).setTimeSinceCreatedMillis(jElapsedRealtime - this.e).build()));
        } else {
            i15 = 2;
        }
        cu4 cu4Var = (cu4) p39Var;
        if (cu4Var.Q0() != i15) {
            this.v = false;
        }
        cu4Var.t1();
        if (cu4Var.B2.f == null) {
            this.x = false;
            i16 = 10;
        } else {
            i16 = 10;
            if (c96Var.g(10)) {
                this.x = true;
            }
        }
        int iQ0 = cu4Var.Q0();
        if (this.v) {
            i17 = 5;
        } else if (this.x) {
            i17 = i6;
        } else {
            if (iQ0 != 4) {
                if (iQ0 == 2) {
                    int i26 = this.m;
                    if (i26 == 0 || i26 == 2 || i26 == 12) {
                        i17 = 2;
                    } else if (!cu4Var.P0()) {
                        i17 = i3;
                    } else if (cu4Var.R0() != 0) {
                        i17 = i16;
                    } else {
                        i17 = i4;
                    }
                } else {
                    i16 = 3;
                    if (iQ0 != 3) {
                        z2 = true;
                        i17 = (iQ0 != 1 || this.m == 0) ? this.m : 12;
                    } else if (!cu4Var.P0()) {
                        i17 = 4;
                    } else if (cu4Var.R0() != 0) {
                        i17 = i5;
                    } else {
                        i17 = i16;
                    }
                }
                if (this.m != i17) {
                    this.m = i17;
                    this.B = z2;
                    this.b.execute(new dn7(i23, this, new PlaybackStateEvent.Builder().setState(this.m).setTimeSinceCreatedMillis(jElapsedRealtime - this.e).build()));
                }
                if (c96Var.g(1028)) {
                    av3Var = this.c;
                    mi miVar3 = (mi) ((SparseArray) c96Var.c).get(1028);
                    miVar3.getClass();
                    synchronized (av3Var) {
                        try {
                            str = av3Var.f;
                            if (str != null) {
                                zu3 zu3Var4 = (zu3) av3Var.c.get(str);
                                zu3Var4.getClass();
                                av3Var.a(zu3Var4);
                            }
                            it = av3Var.c.values().iterator();
                            while (it.hasNext()) {
                                zu3Var = (zu3) it.next();
                                it.remove();
                                if (!zu3Var.e && (cu7Var = av3Var.d) != null) {
                                    cu7Var.f(miVar3, zu3Var.a);
                                }
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            }
            i17 = 11;
        }
        z2 = true;
        if (this.m != i17) {
            this.m = i17;
            this.B = z2;
            this.b.execute(new dn7(i23, this, new PlaybackStateEvent.Builder().setState(this.m).setTimeSinceCreatedMillis(jElapsedRealtime - this.e).build()));
        }
        if (c96Var.g(1028)) {
            av3Var = this.c;
            mi miVar4 = (mi) ((SparseArray) c96Var.c).get(1028);
            miVar4.getClass();
            synchronized (av3Var) {
                str = av3Var.f;
                if (str != null) {
                    zu3 zu3Var5 = (zu3) av3Var.c.get(str);
                    zu3Var5.getClass();
                    av3Var.a(zu3Var5);
                }
                it = av3Var.c.values().iterator();
                while (it.hasNext()) {
                    zu3Var = (zu3) it.next();
                    it.remove();
                    if (!zu3Var.e) {
                    }
                }
            }
        }
    }

    public final void e(mi miVar, String str) {
        mu7 mu7Var = miVar.d;
        if (mu7Var == null || !mu7Var.c()) {
            b();
            this.j = str;
            this.k = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
            c(miVar.b, mu7Var);
        }
    }

    public final void f(mi miVar, String str) {
        mu7 mu7Var = miVar.d;
        if ((mu7Var == null || !mu7Var.c()) && str.equals(this.j)) {
            b();
        }
        this.h.remove(str);
        this.i.remove(str);
    }

    public final void g(int i, long j, b bVar) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        int i2 = 1;
        if (bVar != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(2);
            String str = bVar.o;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = bVar.p;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = bVar.l;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i3 = bVar.k;
            if (i3 != -1) {
                timeSinceCreatedMillis.setBitrate(i3);
            }
            int i4 = bVar.w;
            if (i4 != -1) {
                timeSinceCreatedMillis.setWidth(i4);
            }
            int i5 = bVar.x;
            if (i5 != -1) {
                timeSinceCreatedMillis.setHeight(i5);
            }
            int i6 = bVar.J;
            if (i6 != -1) {
                timeSinceCreatedMillis.setChannelCount(i6);
            }
            int i7 = bVar.L;
            if (i7 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i7);
            }
            String str4 = bVar.d;
            if (str4 != null) {
                String str5 = mmc.a;
                String[] strArrSplit = str4.split("-", -1);
                Pair pairCreate = Pair.create(strArrSplit[0], strArrSplit.length >= 2 ? strArrSplit[1] : null);
                timeSinceCreatedMillis.setLanguage((String) pairCreate.first);
                Object obj = pairCreate.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = bVar.B;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.B = true;
        this.b.execute(new dn7(i2, this, timeSinceCreatedMillis.build()));
    }
}
