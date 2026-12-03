package defpackage;

import android.animation.ValueAnimator;
import android.app.PendingIntent;
import android.os.CancellationSignal;
import android.view.ActionMode;
import android.view.Window;
import android.view.WindowInsetsAnimationController;
import com.pickle.client.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import kotlinx.coroutines.DispatchException;
import livekit.org.webrtc.VideoFrame;
import livekit.org.webrtc.i;
import livekit.org.webrtc.o;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fc implements a94 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fc(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.a94
    public final void a() throws PendingIntent.CanceledException, DispatchException {
        switch (this.a) {
            case 0:
                cc ccVar = ((yb) this.b).a;
                if (ccVar != null) {
                    ccVar.b();
                    return;
                } else {
                    oq3.j("Launcher has not been initialized");
                    return;
                }
            case 1:
                ((v7) this.b).e = null;
                return;
            case 2:
                p44 p44Var = (p44) this.b;
                p44Var.dismiss();
                p44Var.X.e();
                return;
            case 3:
                y59 y59Var = (y59) this.b;
                y59Var.e();
                y59Var.setTag(R.id.view_tree_lifecycle_owner, null);
                y59Var.G1.removeViewImmediate(y59Var);
                return;
            case 4:
                fq fqVar = (fq) this.b;
                bcb bcbVar = fqVar.e;
                x95 x95Var = bcbVar.h;
                if (x95Var != null) {
                    x95Var.c();
                }
                bcbVar.a();
                ActionMode actionMode = fqVar.h;
                if (actionMode != null) {
                    actionMode.finish();
                }
                fqVar.h = null;
                return;
            case 5:
                qq0 qq0Var = (qq0) ((tbb) ((rq0) this.b).c).getValue();
                if (qq0Var != null) {
                    qq0Var.close();
                    return;
                }
                return;
            case 6:
                ji1 ji1Var = ((x9c) this.b).c;
                if (ji1Var != null) {
                    ji1Var.n(null);
                    return;
                }
                return;
            case 7:
                s6c s6cVar = ((s6c[]) this.b)[0];
                if (s6cVar != null) {
                    s6cVar.z1 = false;
                    o oVar = s6cVar.c;
                    oVar.c("Releasing.");
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    synchronized (oVar.c) {
                        try {
                            i iVar = oVar.d;
                            if (iVar == null) {
                                oVar.c("Already released");
                            } else {
                                iVar.b.removeCallbacks(oVar.P1);
                                i iVar2 = oVar.d;
                                zj4 zj4Var = oVar.e;
                                ck4 ck4Var = iVar2.b;
                                synchronized (ck4Var.a) {
                                    ck4Var.b.remove(zj4Var);
                                    break;
                                }
                                oVar.d.b.postAtFrontOfQueue(new uv3(9, oVar, countDownLatch));
                                i iVar3 = oVar.d;
                                rr3 rr3Var = iVar3.a;
                                ck4 ck4Var2 = iVar3.b;
                                sj4 sj4Var = iVar3.c;
                                Objects.requireNonNull(sj4Var);
                                ck4Var2.post(new hw3(sj4Var, 9));
                                ck4Var2.getLooper().quitSafely();
                                oVar.d = null;
                                waf.b(countDownLatch);
                                synchronized (oVar.C1) {
                                    try {
                                        VideoFrame videoFrame = oVar.D1;
                                        if (videoFrame != null) {
                                            videoFrame.release();
                                            oVar.D1 = null;
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                    break;
                                }
                                oVar.c("Releasing done.");
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                ((s6c[]) this.b)[0] = null;
                return;
            case 8:
                Window window = (Window) this.b;
                if (window != null) {
                    gl1.a.remove(window);
                    return;
                }
                return;
            case 9:
                oh2 oh2Var = (oh2) this.b;
                if (oh2Var.a()) {
                    ((tbb) oh2Var.a).setValue(Boolean.FALSE);
                    return;
                }
                return;
            case 10:
                ((rf2) this.b).c.invoke();
                return;
            case 11:
                id0 id0Var = (id0) this.b;
                id0Var.a = true;
                xx1 xx1Var = (xx1) id0Var.k;
                xx1Var.a = true;
                try {
                    la9 la9Var = (la9) xx1Var.b;
                    if (la9Var != null) {
                        la9Var.a.n();
                    }
                    break;
                } catch (Throwable unused) {
                }
                xx1Var.c = null;
                xx1Var.d = null;
                xx1Var.e = null;
                xx1Var.g = null;
                return;
            case 12:
                ArrayList arrayList = z28.a;
                cl2 cl2Var = (cl2) this.b;
                cl2Var.getClass();
                z28.a.remove(cl2Var);
                return;
            case 13:
                ((e94) this.b).b.invoke();
                return;
            case 14:
                ((h53) this.b).a = null;
                return;
            case 15:
                ((l3c) this.b).m();
                return;
            case 16:
                zd4 zd4Var = (zd4) this.b;
                ekb ekbVar = zd4Var.l;
                if (ekbVar != null) {
                    ekbVar.cancel(null);
                }
                zd4Var.l = null;
                zd4Var.m = false;
                lha lhaVar = zd4Var.a;
                if (lhaVar.w == zd4Var) {
                    lhaVar.w = null;
                    return;
                }
                return;
            case 17:
                z95 z95Var = (z95) this.b;
                z95Var.getClass();
                try {
                    la9 la9Var2 = z95Var.d;
                    if (la9Var2 != null) {
                        la9Var2.a.n();
                    }
                    break;
                } catch (Throwable unused2) {
                }
                z95Var.d = null;
                z95Var.a.shutdown();
                z95Var.b.close();
                return;
            case 18:
                qkf.c((xh3) this.b, null);
                return;
            case 19:
                oo5 oo5Var = (oo5) this.b;
                ekb ekbVar2 = oo5Var.d;
                if (ekbVar2 != null) {
                    ekbVar2.cancel(null);
                }
                oo5Var.d = null;
                return;
            case 20:
                ((vu4) this.b).b();
                return;
            case 21:
                jl5 jl5Var = (jl5) this.b;
                jl5Var.c = false;
                ekb ekbVar3 = jl5Var.b;
                if (ekbVar3 != null) {
                    ekbVar3.cancel(null);
                }
                jl5Var.b = null;
                return;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                rd6 rd6Var = (rd6) this.b;
                if (rd6Var.y) {
                    rd6Var.y = false;
                    return;
                }
                return;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                cc8 cc8Var = (cc8) this.b;
                cc8Var.b.b.c();
                qkf.c(cc8Var.a, null);
                return;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                ((gda) this.b).a();
                return;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                gda gdaVar = (gda) ((bra) this.b).a;
                if (gdaVar != null) {
                    gdaVar.a();
                    return;
                }
                return;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                ((q34) this.b).b = 0;
                return;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                ct6 ct6Var = (ct6) this.b;
                ct6Var.g = false;
                WindowInsetsAnimationController windowInsetsAnimationController = ct6Var.e;
                if (windowInsetsAnimationController != null) {
                    ValueAnimator valueAnimator = ct6Var.f;
                    ct6Var.f = null;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (windowInsetsAnimationController.isReady()) {
                        windowInsetsAnimationController.finish(ct6Var.i > ((float) (windowInsetsAnimationController.getShownStateInsets().bottom + windowInsetsAnimationController.getHiddenStateInsets().bottom)) / 2.0f);
                    }
                    ct6Var.a();
                    return;
                }
                CancellationSignal cancellationSignal = ct6Var.d;
                if (cancellationSignal == null) {
                    return;
                }
                ct6Var.d = null;
                WeakReference weakReference = ct6.j;
                if ((weakReference != null ? (ct6) weakReference.get() : null) == ct6Var) {
                    ct6.j = null;
                }
                cancellationSignal.cancel();
                return;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                ((gz6) this.b).d = null;
                return;
            default:
                uz6 uz6Var = (uz6) this.b;
                m30 m30Var = uz6Var.c;
                if (m30Var != null) {
                    m30Var.b = false;
                }
                uz6Var.c = null;
                return;
        }
    }
}
