package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.view.Surface;
import androidx.camera.core.ImageCaptureException;
import androidx.media3.common.VideoFrameProcessingException;
import com.pickle.client.app.MainActivity;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dn7 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dn7(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:84:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:85:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:86:0x0200  */
    /* JADX WARN: Code duplicated, block: B:88:0x0207  */
    /* JADX WARN: Code duplicated, block: B:89:0x0209  */
    /* JADX WARN: Code duplicated, block: B:90:0x020b  */
    /* JADX WARN: Code duplicated, block: B:91:0x020d  */
    @Override // java.lang.Runnable
    public final void run() throws Exception {
        int i = this.a;
        int i2 = 5;
        int i3 = 0;
        int i4 = 3;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                MainActivity mainActivity = (MainActivity) obj;
                int i5 = MainActivity.g;
                ((zw9) ((nn6) obj2).a).K();
                wye.e(m7f.b(mainActivity), null, null, new m64(mainActivity, null, 20), 3);
                return;
            case 1:
                ((cu7) obj2).d.reportTrackChangeEvent((TrackChangeEvent) obj);
                return;
            case 2:
                ((cu7) obj2).d.reportNetworkEvent((NetworkEvent) obj);
                return;
            case 3:
                ((cu7) obj2).d.reportPlaybackErrorEvent((PlaybackErrorEvent) obj);
                return;
            case 4:
                ((cu7) obj2).d.reportPlaybackMetrics((PlaybackMetrics) obj);
                return;
            case 5:
                ((cu7) obj2).d.reportPlaybackStateEvent((PlaybackStateEvent) obj);
                return;
            case 6:
                ((md3) obj2).accept((su7) obj);
                return;
            case 7:
                ((l46) obj).g((ey7) obj2);
                return;
            case 8:
                ((Surface) obj2).release();
                ((SurfaceTexture) obj).release();
                return;
            case 9:
                ((i58) obj2).d.a((VideoFrameProcessingException) obj);
                return;
            case 10:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                ((Context) obj).registerReceiver(new dx((yd8) obj2, i4), intentFilter);
                return;
            case 11:
                Context context = (Context) obj;
                yd8 yd8Var = (yd8) ((dx) obj2).b;
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null) {
                    try {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        i3 = 1;
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                            int type = activeNetworkInfo.getType();
                            if (type == 0) {
                                switch (activeNetworkInfo.getSubtype()) {
                                    case 1:
                                    case 2:
                                        i3 = 3;
                                        break;
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 14:
                                    case 15:
                                    case 17:
                                        i3 = 4;
                                        break;
                                    case 13:
                                        i3 = 5;
                                        break;
                                    case 16:
                                    case 19:
                                    default:
                                        i3 = 6;
                                        break;
                                    case 18:
                                        i3 = 2;
                                        break;
                                    case 20:
                                        i3 = 9;
                                        break;
                                }
                            } else if (type == 1) {
                                i3 = 2;
                            } else if (type == 4 || type == 5) {
                                switch (activeNetworkInfo.getSubtype()) {
                                    case 1:
                                    case 2:
                                        i3 = 3;
                                        break;
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 14:
                                    case 15:
                                    case 17:
                                        i3 = 4;
                                        break;
                                    case 13:
                                        i3 = 5;
                                        break;
                                    case 16:
                                    case 19:
                                    default:
                                        i3 = 6;
                                        break;
                                    case 18:
                                        i3 = 2;
                                        break;
                                    case 20:
                                        i3 = 9;
                                        break;
                                }
                            } else if (type != 6) {
                                i3 = type != 9 ? 8 : 7;
                            } else {
                                i3 = 5;
                            }
                        }
                    } catch (SecurityException unused) {
                    }
                }
                if (Build.VERSION.SDK_INT < 31 || i3 != 5) {
                    yd8Var.c(i3);
                    return;
                }
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    telephonyManager.getClass();
                    wd8 wd8Var = new wd8(yd8Var);
                    telephonyManager.registerTelephonyCallback((Executor) yd8Var.c, wd8Var);
                    telephonyManager.unregisterTelephonyCallback(wd8Var);
                    return;
                } catch (RuntimeException unused2) {
                    yd8Var.c(5);
                    return;
                }
            case 12:
                ((grc) obj2).a((jrc) obj);
                return;
            case 13:
                ((p49) obj2).e((Bitmap) obj);
                return;
            case 14:
                ((q89) obj2).n((ktb) obj);
                return;
            case 15:
                ((b99) ((z86) obj2).a).C1.n((ktb) obj);
                return;
            case 16:
                ta9 ta9Var = (ta9) obj2;
                Bitmap bitmap = (Bitmap) obj;
                s9f.m("ProcessingRequest", "onPostviewBitmapAvailable: request ID = " + ta9Var.a);
                rt9 rt9Var = ta9Var.g;
                abf.b();
                if (rt9Var.g) {
                    return;
                }
                dk0 dk0Var = rt9Var.a;
                dk0Var.c.execute(new hh(i2, dk0Var, bitmap));
                return;
            case 17:
                ta9 ta9Var2 = (ta9) obj2;
                h46 h46Var = (h46) obj;
                s9f.m("ProcessingRequest", "onFinalResult(ImageProxy): request ID = " + ta9Var2.a);
                rt9 rt9Var2 = ta9Var2.g;
                abf.b();
                if (rt9Var2.g) {
                    h46Var.close();
                    return;
                }
                frf.e("onImageCaptured() must be called before onFinalResult()", rt9Var2.c.b.isDone());
                rt9Var2.a();
                dk0 dk0Var2 = rt9Var2.a;
                dk0Var2.c.execute(new dn7(29, dk0Var2, h46Var));
                return;
            case 18:
                ta9 ta9Var3 = (ta9) obj2;
                ImageCaptureException imageCaptureException = (ImageCaptureException) obj;
                s9f.s("ProcessingRequest", "onProcessFailure: request ID = " + ta9Var3.a, imageCaptureException);
                rt9 rt9Var3 = ta9Var3.g;
                abf.b();
                if (rt9Var3.g) {
                    return;
                }
                frf.e("onImageCaptured() must be called before onFinalResult()", rt9Var3.c.b.isDone());
                rt9Var3.a();
                abf.b();
                dk0 dk0Var3 = rt9Var3.a;
                dk0Var3.c.execute(new q39(dk0Var3, imageCaptureException));
                return;
            case 19:
                ((cd9) obj2).C((jqa) obj);
                return;
            case 20:
                al9 al9Var = (al9) obj2;
                ma5 ma5Var = (ma5) obj;
                al9Var.getClass();
                if (al9Var.a()) {
                    return;
                }
                ma5Var.invoke();
                return;
            case 21:
                ((w0) obj2).N((Typeface) obj);
                return;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                ((wua) obj2).i((Bitmap) obj);
                return;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                ((c6b) obj2).c.accept((x0d) obj);
                return;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                ((g7b) ((zq) obj2).c).d.a((VideoFrameProcessingException) obj);
                return;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                yhb yhbVar = (yhb) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                int i6 = yhb.C1;
                SurfaceTexture surfaceTexture2 = yhbVar.g;
                Surface surface = yhbVar.y1;
                Surface surface2 = new Surface(surfaceTexture);
                yhbVar.g = surfaceTexture;
                yhbVar.y1 = surface2;
                Iterator it = yhbVar.a.iterator();
                while (it.hasNext()) {
                    ((yt4) it.next()).a.k1(surface2);
                }
                if (surfaceTexture2 != null) {
                    surfaceTexture2.release();
                }
                if (surface != null) {
                    surface.release();
                    return;
                }
                return;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                nn6 nn6Var = (nn6) obj2;
                ((zw9) nn6Var.a).G().bringToFront();
                ((x95) obj).j(nn6Var);
                return;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                ((nd3) ((AtomicReference) obj).get()).accept(new yj0((ftb) obj2));
                return;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                ((ryb) obj2).e.remove((rt9) obj);
                return;
            default:
                h46 h46Var2 = (h46) obj;
                vx1 vx1Var = ((dk0) obj2).d;
                Objects.requireNonNull(h46Var2);
                ji1 ji1Var = vx1Var.b;
                try {
                    ByteBuffer byteBufferB = h46Var2.g()[0].b();
                    byteBufferB.getClass();
                    byte[] bArr = new byte[byteBufferB.remaining()];
                    byteBufferB.get(bArr);
                    h46Var2.close();
                    if (ji1Var.t() instanceof of8) {
                        ji1Var.resumeWith(bArr);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    h46Var2.close();
                    throw th;
                }
        }
    }
}
