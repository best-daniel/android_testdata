package defpackage;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.Trace;
import android.util.Log;
import android.view.ActionMode;
import android.webkit.WebView;
import androidx.concurrent.futures.b;
import androidx.credentials.exceptions.GetCredentialUnknownException;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.stytch.sdk.common.dfp.DFPProviderImpl$stytchDfpInterface$1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b2 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b2(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:145:0x0379  */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        k1 nf0Var;
        int i2 = 31;
        jf3 jf3Var = null;
        switch (this.a) {
            case 0:
                ((d2) this.b).b();
                return;
            case 1:
                fl flVar = (fl) this.b;
                Trace.beginSection("measureAndLayout");
                try {
                    flVar.d.s(true);
                    Trace.endSection();
                    Trace.beginSection("checkForSemanticsChanges");
                    try {
                        flVar.n();
                        Trace.endSection();
                        flVar.W1 = false;
                        return;
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            case 2:
                ul ulVar = (ul) this.b;
                boolean zE = ulVar.e();
                zk zkVar = ulVar.a;
                if (zE) {
                    Trace.beginSection("ContentCapture:changeChecker");
                    try {
                        zkVar.s(true);
                        o58 o58Var = ulVar.Z;
                        int[] iArr = o58Var.b;
                        long[] jArr = o58Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i3 = 0;
                            while (true) {
                                long j = jArr[i3];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i4 = 8 - ((~(i3 - length)) >>> i2);
                                    int i5 = 0;
                                    while (i5 < i4) {
                                        if ((255 & j) < 128) {
                                            int i6 = iArr[(i3 << 3) + i5];
                                            if (!ulVar.d().a(i6)) {
                                                ulVar.d.add(new zd3(i6, ulVar.Y, ae3.b, null));
                                                ulVar.g.m(iic.a);
                                            }
                                        }
                                        j >>= 8;
                                        i5++;
                                        i3 = i3;
                                    }
                                    int i7 = i3;
                                    if (i4 == 8) {
                                        i = i7;
                                    }
                                } else {
                                    i = i3;
                                }
                                if (i != length) {
                                    i3 = i + 1;
                                    i2 = 31;
                                }
                            }
                        }
                        Trace.beginSection("ContentCapture:sendAppearEvents");
                        try {
                            ulVar.g(zkVar.getSemanticsOwner().a(), ulVar.y1);
                            Trace.endSection();
                            ulVar.b(ulVar.d());
                            ulVar.j();
                            ulVar.z1 = false;
                            return;
                        } finally {
                            Trace.endSection();
                        }
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
                return;
            case 3:
                ActionMode actionMode = ((fq) this.b).h;
                if (actionMode != null) {
                    actionMode.finish();
                    return;
                }
                return;
            case 4:
                t80 t80Var = (t80) this.b;
                synchronized (t80Var.a) {
                    try {
                        if (t80Var.m) {
                            return;
                        }
                        long j2 = t80Var.l - 1;
                        t80Var.l = j2;
                        if (j2 > 0) {
                            return;
                        }
                        if (j2 >= 0) {
                            t80Var.a();
                            return;
                        }
                        IllegalStateException illegalStateException = new IllegalStateException();
                        synchronized (t80Var.a) {
                            t80Var.n = illegalStateException;
                            break;
                        }
                        return;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            case 5:
                m30 m30Var = (m30) this.b;
                ((Context) m30Var.c).unregisterReceiver((bd0) m30Var.d);
                return;
            case 6:
                bd0 bd0Var = (bd0) this.b;
                if (bd0Var.c.b) {
                    bd0Var.a.a.q1(3, false);
                    return;
                }
                return;
            case 7:
                ((id0) this.b).t();
                return;
            case 8:
                qkf.c(((af0) this.b).a, null);
                return;
            case 9:
                qf0 qf0Var = (qf0) this.b;
                ex6 ex6Var = qf0.n;
                if (Build.VERSION.SDK_INT >= 31) {
                    Context context = qf0Var.a;
                    AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = (AudioManager.OnAudioFocusChangeListener) qf0Var.e.getValue();
                    List list = (List) qf0.n.getValue();
                    context.getClass();
                    onAudioFocusChangeListener.getClass();
                    list.getClass();
                    jr6 jr6Var = new jr6();
                    Object systemService = context.getSystemService("audio");
                    systemService.getClass();
                    AudioManager audioManager = (AudioManager) systemService;
                    nf0Var = new zw2(context, onAudioFocusChangeListener, new ix2(audioManager, new Handler(Looper.getMainLooper()), jr6Var), jr6Var, list, new qd0(context, jr6Var, audioManager, onAudioFocusChangeListener));
                } else {
                    Context context2 = qf0Var.a;
                    AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener2 = (AudioManager.OnAudioFocusChangeListener) qf0Var.e.getValue();
                    List list2 = (List) qf0.n.getValue();
                    context2.getClass();
                    onAudioFocusChangeListener2.getClass();
                    list2.getClass();
                    jr6 jr6Var2 = new jr6();
                    Object systemService2 = context2.getSystemService("audio");
                    systemService2.getClass();
                    AudioManager audioManager2 = (AudioManager) systemService2;
                    nf0Var = new nf0(context2, onAudioFocusChangeListener2, new sd0(audioManager2, new Handler(Looper.getMainLooper())), jr6Var2, list2, new qd0(context2, jr6Var2, audioManager2, onAudioFocusChangeListener2));
                }
                nf0Var.i = qf0Var.f;
                int i8 = qf0Var.g;
                qd0 qd0Var = nf0Var.b;
                qd0Var.h = i8;
                qd0Var.i = qf0Var.h;
                qd0Var.j = qf0Var.i;
                qd0Var.k = qf0Var.j;
                qf0Var.k = nf0Var;
                of0 of0Var = (of0) qf0Var.c.getValue();
                of0Var.getClass();
                nf0Var.c = of0Var;
                if (j1.a[nf0Var.d.ordinal()] == 1) {
                    nf0Var.e.a(nf0Var);
                    nf0Var.d = i1.a;
                } else {
                    nf0Var.a.getClass();
                    Log.d("AS/".concat("AudioSwitch"), "Redundant start() invocation while already in the started or activated state");
                }
                nf0Var.a();
                return;
            case 10:
                i1 i1Var = i1.c;
                k1 k1Var = (k1) this.b;
                if (k1Var != null) {
                    oaa oaaVar = k1Var.e;
                    int iOrdinal = k1Var.d.ordinal();
                    if (iOrdinal == 0) {
                        oaaVar.stop();
                        k1Var.c = null;
                        k1Var.d = i1Var;
                        return;
                    }
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            return;
                        }
                        k1Var.a.getClass();
                        Log.d("AS/".concat("AudioSwitch"), "Redundant stop() invocation while already in the stopped state");
                        return;
                    }
                    if (k1Var.d.ordinal() == 1) {
                        k1Var.c();
                        qd0 qd0Var2 = k1Var.b;
                        AudioManager audioManager3 = qd0Var2.b;
                        audioManager3.setMode(qd0Var2.d);
                        audioManager3.setMicrophoneMute(qd0Var2.e);
                        audioManager3.setSpeakerphoneOn(qd0Var2.f);
                        AudioFocusRequest audioFocusRequest = qd0Var2.g;
                        if (audioFocusRequest != null) {
                            audioManager3.abandonAudioFocusRequest(audioFocusRequest);
                        }
                        qd0Var2.g = null;
                        k1Var.d = i1.a;
                    }
                    oaaVar.stop();
                    k1Var.c = null;
                    k1Var.d = i1Var;
                    return;
                }
                return;
            case 11:
                u67 u67Var = (u67) this.b;
                u67Var.getClass();
                if (Thread.currentThread() == ((Thread) u67Var.c)) {
                    u67Var.h(-1, new oq3(18));
                    return;
                }
                return;
            case 12:
                vt0 vt0Var = ((mt0) this.b).k2;
                pt0 st0Var = vt0Var.b;
                if (st0Var == null) {
                    st0Var = new st0();
                    vt0Var.b = st0Var;
                }
                st0Var.onAuthenticationFailed();
                return;
            case 13:
                w01 w01Var = (w01) this.b;
                if (w01Var.d) {
                    w01Var.c(true);
                    return;
                }
                return;
            case 14:
                qkf.c(((nb1) this.b).e, null);
                return;
            case 15:
                rye.d(new db((bc1) this.b, jf3Var, 10));
                return;
            case 16:
                Runnable runnable = (Runnable) this.b;
                Process.setThreadPriority(-3);
                runnable.run();
                return;
            case 17:
                ta9 ta9Var = (ta9) ((x7a) ((kc1) this.b).b).a;
                if (ta9Var != null) {
                    s9f.g("ProcessingRequest", "onCaptureStarted: request ID = " + ta9Var.a);
                    rt9 rt9Var = ta9Var.g;
                    abf.b();
                    if (rt9Var.g || rt9Var.h) {
                        return;
                    }
                    rt9Var.h = true;
                    return;
                }
                return;
            case 18:
                ((CarouselLayoutManager) this.b).o0();
                return;
            case 19:
                d23 d23Var = (d23) this.b;
                Runnable runnable2 = d23Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                    d23Var.b = null;
                    return;
                }
                return;
            case 20:
                m23.c((m23) this.b);
                return;
            case 21:
                ((bj3) this.b).e().a(new GetCredentialUnknownException("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context."));
                return;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                vi3 vi3Var = (vi3) this.b;
                vi3Var.getClass();
                vi3Var.onResult(null);
                return;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                DFPProviderImpl$stytchDfpInterface$1.reportTelemetryId$lambda$2$lambda$1$lambda$0((WebView) this.b);
                return;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                ur3 ur3Var = (ur3) this.b;
                ur3Var.N(ur3Var.I(), 1028, new or3(14));
                ur3Var.f.g();
                return;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                bs3 bs3Var = (bs3) this.b;
                if (bs3Var.d0 >= 300000) {
                    ((ys7) bs3Var.n.b).h3 = true;
                    bs3Var.d0 = 0L;
                    return;
                }
                return;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                ((b) this.b).c(new Exception("Failed to snapshot: OpenGLRenderer not ready."));
                return;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                ((ftb) this.b).close();
                return;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                xv3 xv3Var = (xv3) this.b;
                xv3Var.Z = true;
                xv3Var.c();
                return;
            default:
                ((fw3) this.b).d(false);
                return;
        }
    }
}
