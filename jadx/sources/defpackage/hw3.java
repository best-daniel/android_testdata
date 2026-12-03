package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.GLException;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ImageView;
import androidx.emoji2.emojipicker.EmojiView;
import androidx.media3.exoplayer.ExoPlaybackException;
import java.io.File;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import livekit.org.webrtc.GlUtil$GlOutOfMemoryException;
import livekit.org.webrtc.Logging;
import livekit.org.webrtc.VideoFrame;
import livekit.org.webrtc.g;
import livekit.org.webrtc.h;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hw3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hw3(ku4 ku4Var, int i) {
        this.a = 13;
        this.b = ku4Var;
    }

    private final void a() {
        boolean z;
        float f;
        float f2;
        float f3;
        bk4 bk4Var = (bk4) this.b;
        synchronized (bk4Var.C1) {
            try {
                VideoFrame videoFrame = bk4Var.D1;
                if (videoFrame == null) {
                    return;
                }
                bk4Var.D1 = null;
                h hVar = bk4Var.y1;
                if (hVar == null || !hVar.k()) {
                    bk4Var.c("Dropping frame - No surface");
                    videoFrame.release();
                    return;
                }
                try {
                    bk4Var.y1.g();
                    synchronized (bk4Var.X) {
                        try {
                            long j = bk4Var.Z;
                            if (j != Long.MAX_VALUE) {
                                if (j > 0) {
                                    long jNanoTime = System.nanoTime();
                                    long j2 = bk4Var.Y;
                                    if (jNanoTime < j2) {
                                        bk4Var.c("Skipping frame rendering - fps reduction is active.");
                                        z = false;
                                    } else {
                                        long j3 = j2 + bk4Var.Z;
                                        bk4Var.Y = j3;
                                        bk4Var.Y = Math.max(j3, jNanoTime);
                                    }
                                }
                                z = true;
                            } else {
                                z = false;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    long jNanoTime2 = System.nanoTime();
                    float fB = videoFrame.b() / videoFrame.a();
                    synchronized (bk4Var.E1) {
                        f = bk4Var.F1;
                        if (f == 0.0f) {
                            f = fB;
                        }
                    }
                    if (fB > f) {
                        f3 = f / fB;
                        f2 = 1.0f;
                    } else {
                        f2 = fB / f;
                        f3 = 1.0f;
                    }
                    bk4Var.B1.reset();
                    bk4Var.B1.preTranslate(0.5f, 0.5f);
                    bk4Var.B1.preScale(bk4Var.G1 ? -1.0f : 1.0f, 1.0f);
                    bk4Var.B1.preScale(f3, f2);
                    bk4Var.B1.preTranslate(-0.5f, -0.5f);
                    try {
                        if (z) {
                            try {
                                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                GLES20.glClear(16384);
                                bk4Var.z1.a(videoFrame, bk4Var.A1, bk4Var.B1, bk4Var.y1.a(), bk4Var.y1.i());
                                long jNanoTime3 = System.nanoTime();
                                bk4Var.g(videoFrame, jNanoTime3);
                                synchronized (bk4Var.H1) {
                                    bk4Var.K1++;
                                    bk4Var.M1 = (jNanoTime3 - jNanoTime2) + bk4Var.M1;
                                }
                            } catch (GlUtil$GlOutOfMemoryException e) {
                                Logging.a("EglRenderer", bk4Var.a + "Error while drawing frame", e);
                                bk4Var.A1.b();
                                bk4Var.z1.c();
                                bk4Var.O1.a();
                                videoFrame.release();
                                return;
                            }
                        }
                        bk4Var.d(z);
                        videoFrame.release();
                    } catch (Throwable th2) {
                        videoFrame.release();
                        throw th2;
                    }
                } catch (GLException e2) {
                    Logging.a("EglRenderer", bk4Var.a + "Error while eglMakeCurrent", e2);
                    videoFrame.release();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    private final void b() {
        g65 g65Var = (g65) this.b;
        synchronized (g65Var.c) {
            try {
                if (g65Var.g == null) {
                    return;
                }
                try {
                    z65 z65VarC = g65Var.c();
                    int i = z65VarC.f;
                    if (i == 2) {
                        synchronized (g65Var.c) {
                        }
                    }
                    if (i != 0) {
                        throw new RuntimeException("fetchFonts result is not OK. (" + i + ")");
                    }
                    try {
                        Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                        Typeface typefaceA = lfc.a(g65Var.a, new z65[]{z65VarC}, 0);
                        MappedByteBuffer mappedByteBufferK = gdf.k(g65Var.a, z65VarC.a);
                        if (mappedByteBufferK == null || typefaceA == null) {
                            throw new RuntimeException("Unable to open file.");
                        }
                        try {
                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                            ny7 ny7Var = new ny7(typefaceA, kdf.f(mappedByteBufferK));
                            Trace.endSection();
                            Trace.endSection();
                            synchronized (g65Var.c) {
                                try {
                                    tpf tpfVar = g65Var.g;
                                    if (tpfVar != null) {
                                        tpfVar.c(ny7Var);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            g65Var.a();
                        } catch (Throwable th2) {
                            Trace.endSection();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    synchronized (g65Var.c) {
                        try {
                            tpf tpfVar2 = g65Var.g;
                            if (tpfVar2 != null) {
                                tpfVar2.b(th4);
                            }
                            g65Var.a();
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                }
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }

    private final void c() {
        bh1 bh1Var = (bh1) this.b;
        if (((bi1) bh1Var.d) != null) {
            bh1Var.n();
            q27 q27Var = (q27) bh1Var.e;
            q27Var.getClass();
            HashSet<zi0> hashSet = (HashSet) bh1Var.h;
            synchronized (q27Var.a) {
                try {
                    for (zi0 zi0Var : hashSet) {
                        if (q27Var.b.containsKey(zi0Var)) {
                            q27Var.l((m27) q27Var.b.get(zi0Var));
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x005d A[Catch: all -> 0x0021, TryCatch #0 {, blocks: (B:6:0x0017, B:8:0x001b, B:15:0x0027, B:19:0x002d, B:25:0x003a, B:27:0x003e, B:29:0x0044, B:31:0x004e, B:33:0x0058, B:35:0x0069, B:34:0x005d, B:36:0x006b, B:38:0x007f, B:40:0x0087), top: B:48:0x0017 }] */
    private final void d() {
        String strI;
        TelephonyManager telephonyManager;
        xd8 xd8Var = (xd8) this.b;
        cs3 cs3Var = (cs3) xd8Var.a.get();
        if (cs3Var != null) {
            int iB = xd8Var.c.b();
            ds3 ds3Var = cs3Var.a;
            synchronized (ds3Var) {
                int i = ds3Var.n;
                if (i == 0 || ds3Var.e) {
                    if (i != iB || ds3Var.o == null) {
                        ds3Var.n = iB;
                        if (iB != 1 && iB != 0 && iB != 8) {
                            if (ds3Var.o == null) {
                                Context context = ds3Var.a;
                                String str = mmc.a;
                                if (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
                                    strI = fsd.i(Locale.getDefault().getCountry());
                                } else {
                                    String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                    if (TextUtils.isEmpty(networkCountryIso)) {
                                        strI = fsd.i(Locale.getDefault().getCountry());
                                    } else {
                                        strI = fsd.i(networkCountryIso);
                                    }
                                }
                                ds3Var.o = strI;
                            }
                            ds3Var.l = ds3Var.a(iB);
                            ds3Var.d.getClass();
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            ds3Var.b(ds3Var.i, ds3Var.g > 0 ? (int) (jElapsedRealtime - ds3Var.h) : 0, ds3Var.l);
                            ds3Var.h = jElapsedRealtime;
                            ds3Var.i = 0L;
                            ds3Var.k = 0L;
                            ds3Var.j = 0L;
                            s9b s9bVar = ds3Var.f;
                            ((ArrayList) s9bVar.f).clear();
                            s9bVar.b = -1;
                            s9bVar.c = 0;
                            s9bVar.d = 0;
                        }
                    }
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        m30 m30Var;
        ku4 ku4Var;
        EGLSurface eGLSurface;
        Object obj;
        boolean z = false;
        z = false;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                tw3 tw3Var = (tw3) this.b;
                if (!tw3Var.f.C || Build.VERSION.SDK_INT < 32 || (m30Var = tw3Var.h) == null || !m30Var.b || (ku4Var = tw3Var.a) == null) {
                    return;
                }
                ku4Var.g.d(10, null).b();
                return;
            case 1:
                ((ix3) this.b).h.o();
                return;
            case 2:
                ((gqc) this.b).s();
                return;
            case 3:
                ((lx3) this.b).i.e();
                return;
            case 4:
                ve4 ve4Var = (ve4) this.b;
                ve4Var.f = true;
                ve4Var.c();
                return;
            case 5:
                we4 we4Var = (we4) ((v7) this.b).e;
                if (we4Var != null) {
                    Iterator it = we4Var.values().iterator();
                    while (it.hasNext()) {
                        ((xsb) it.next()).b();
                    }
                    return;
                }
                return;
            case 6:
                g gVar = (g) this.b;
                synchronized (h.a) {
                    EGL10 egl10 = gVar.a;
                    EGLDisplay eGLDisplay = gVar.c;
                    eGLSurface = EGL10.EGL_NO_SURFACE;
                    egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
                    break;
                }
                gVar.a.eglDestroyContext(gVar.c, gVar.b);
                gVar.a.eglTerminate(gVar.c);
                gVar.f = eGLSurface;
                return;
            case 7:
                wj4 wj4Var = (wj4) this.b;
                synchronized (h.a) {
                    android.opengl.EGLDisplay eGLDisplay2 = wj4Var.b;
                    android.opengl.EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
                    EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface2, eGLSurface2, EGL14.EGL_NO_CONTEXT);
                    EGL14.eglDestroyContext(wj4Var.b, wj4Var.a);
                    break;
                }
                EGL14.eglReleaseThread();
                EGL14.eglTerminate(wj4Var.b);
                wj4Var.e = EGL14.EGL_NO_SURFACE;
                return;
            case 8:
                a();
                return;
            case 9:
                ((sj4) this.b).release();
                return;
            case 10:
                ((ImageView) this.b).sendAccessibilityEvent(128);
                return;
            case 11:
                ((EmojiView) this.b).sendAccessibilityEvent(128);
                return;
            case 12:
                cu4 cu4Var = (cu4) this.b;
                qc qcVar = cu4Var.Q1;
                Context context = cu4Var.e;
                String str = mmc.a;
                int iGenerateAudioSessionId = he0.c(context).generateAudioSessionId();
                if (iGenerateAudioSessionId == -1) {
                    iGenerateAudioSessionId = 0;
                }
                qcVar.getClass();
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper == ((hxb) qcVar.d).a.getLooper()) {
                    obj = qcVar.f;
                } else {
                    crf.q(looperMyLooper == ((hxb) qcVar.c).a.getLooper());
                    obj = qcVar.g;
                }
                if (((Integer) obj).intValue() != iGenerateAudioSessionId) {
                    Integer numValueOf = Integer.valueOf(iGenerateAudioSessionId);
                    qcVar.g = numValueOf;
                    to0 to0Var = new to0(qcVar, numValueOf, z ? 1 : 0);
                    hxb hxbVar = (hxb) qcVar.d;
                    if (hxbVar.a.getLooper().getThread().isAlive()) {
                        hxbVar.f(to0Var);
                    }
                    hxb hxbVar2 = cu4Var.z1.g;
                    gxb gxbVarB = hxbVar2.b(40, iGenerateAudioSessionId, 0);
                    Handler handler = hxbVar2.a;
                    Message message = gxbVarB.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    gxbVarB.a();
                    return;
                }
                return;
            case 13:
                ur3 ur3Var = ((ku4) this.b).K1;
                ur3Var.N(ur3Var.I(), 1034, new or3(7));
                return;
            case 14:
                j49 j49Var = (j49) this.b;
                try {
                    synchronized (j49Var) {
                    }
                    try {
                        j49Var.a.d(j49Var.c, j49Var.d);
                        return;
                    } finally {
                        j49Var.a(true);
                    }
                } catch (ExoPlaybackException e) {
                    q8f.q("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    ms4.l(e);
                    return;
                }
            case 15:
                sz4.h((File) this.b);
                return;
            case 16:
                ((nd3) this.b).accept(new x0d(bn4.a));
                return;
            case 17:
                hw4 hw4Var = (hw4) this.b;
                ((dqc) hw4Var.b).f(new fw4(hw4Var, 3), true);
                return;
            case 18:
                b();
                return;
            case 19:
                fr5 fr5Var = (fr5) this.b;
                int i = fr5Var.k - 1;
                fr5Var.k = i;
                if (i == 0) {
                    fr5Var.c.invoke(new ew5(false));
                    return;
                }
                return;
            case 20:
                u26 u26Var = (u26) this.b;
                synchronized (u26Var.K1) {
                    try {
                        u26Var.M1 = null;
                        h46 h46Var = u26Var.L1;
                        if (h46Var != null) {
                            u26Var.L1 = null;
                            u26Var.e(h46Var);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            case 21:
                pk6 pk6Var = (pk6) this.b;
                try {
                    pk6Var.b();
                    z = true;
                } catch (IOException e2) {
                    Log.e("JaumRenderer", "셰이더 자원 읽기 실패: " + e2.getMessage());
                } catch (IllegalStateException e3) {
                    Log.e("JaumRenderer", "GL 준비 실패: " + e3.getMessage());
                }
                pk6Var.z = z;
                return;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                if (rk6.e == ((b85) this.b)) {
                    rk6.e = null;
                    return;
                }
                return;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                ((VideoFrame.I420Buffer) this.b).release();
                return;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                c();
                return;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                x23 x23Var = (x23) this.b;
                File file = (File) x23Var.b;
                String absolutePath = file.getAbsolutePath();
                absolutePath.getClass();
                i14 i14Var = new i14(absolutePath, (ike) x23Var.e);
                try {
                    mz3 mz3Var = (mz3) x23Var.a;
                    String str2 = (String) ((t6) x23Var.c).invoke();
                    mz3Var.n(nmf.b(i14Var.h(str2), mz3Var.a, str2), i14Var, null, null);
                    Log.i("PickleDefinitions", "live definitions applied: " + file.getAbsolutePath());
                    break;
                } catch (Exception e4) {
                    Log.w("PickleDefinitions", "live definitions rejected (previous bundle kept): " + e4.getMessage());
                }
                x23Var.K();
                return;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                try {
                    ((i58) this.b).c.s(u2f.t());
                    return;
                } catch (Exception e5) {
                    q8f.q("MultiInputVG", "Error releasing GlObjectsProvider", e5);
                    return;
                }
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                i58 i58Var = (i58) ((o26) this.b).b;
                i58Var.d.e(i58Var.s);
                return;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                d();
                return;
            default:
                ((j39) this.b).u--;
                return;
        }
    }

    public /* synthetic */ hw3(ix3 ix3Var, kn1 kn1Var) {
        this.a = 1;
        this.b = ix3Var;
    }

    public /* synthetic */ hw3(ku4 ku4Var, j49 j49Var) {
        this.a = 14;
        this.b = j49Var;
    }

    public /* synthetic */ hw3(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }
}
