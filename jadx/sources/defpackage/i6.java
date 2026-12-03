package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.j;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.a;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.ref.ReferenceQueue;
import java.util.Objects;
import java.util.WeakHashMap;
import livekit.org.webrtc.Logging;
import livekit.org.webrtc.h;
import livekit.org.webrtc.p;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i6 implements Runnable {
    public final /* synthetic */ int a;
    public final Object b;

    public i6(r7d r7dVar) {
        this.a = 29;
        Objects.requireNonNull(r7dVar);
        this.b = r7dVar;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x003a A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if (r1 == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004a, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004b, code lost:
    
        r4.run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0051, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0052, code lost:
    
        defpackage.s9f.j("SequentialExecutor", "Exception while executing runnable " + r4, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a() {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            java.lang.Object r2 = r10.b     // Catch: java.lang.Throwable -> L4f
            eva r2 = (defpackage.eva) r2     // Catch: java.lang.Throwable -> L4f
            java.util.ArrayDeque r2 = r2.a     // Catch: java.lang.Throwable -> L4f
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L4f
            r3 = 1
            if (r0 != 0) goto L2c
            java.lang.Object r0 = r10.b     // Catch: java.lang.Throwable -> L20
            eva r0 = (defpackage.eva) r0     // Catch: java.lang.Throwable -> L20
            int r4 = r0.d     // Catch: java.lang.Throwable -> L20
            r5 = 4
            if (r4 != r5) goto L22
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L44
        L18:
            java.lang.Thread r10 = java.lang.Thread.currentThread()
            r10.interrupt()
            goto L44
        L20:
            r10 = move-exception
            goto L69
        L22:
            long r6 = r0.e     // Catch: java.lang.Throwable -> L20
            r8 = 1
            long r6 = r6 + r8
            r0.e = r6     // Catch: java.lang.Throwable -> L20
            r0.d = r5     // Catch: java.lang.Throwable -> L20
            r0 = r3
        L2c:
            java.lang.Object r4 = r10.b     // Catch: java.lang.Throwable -> L20
            eva r4 = (defpackage.eva) r4     // Catch: java.lang.Throwable -> L20
            java.util.ArrayDeque r4 = r4.a     // Catch: java.lang.Throwable -> L20
            java.lang.Object r4 = r4.poll()     // Catch: java.lang.Throwable -> L20
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.lang.Throwable -> L20
            if (r4 != 0) goto L45
            java.lang.Object r10 = r10.b     // Catch: java.lang.Throwable -> L20
            eva r10 = (defpackage.eva) r10     // Catch: java.lang.Throwable -> L20
            r10.d = r3     // Catch: java.lang.Throwable -> L20
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L44
            goto L18
        L44:
            return
        L45:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L4f
            r1 = r1 | r2
            r4.run()     // Catch: java.lang.Throwable -> L4f java.lang.RuntimeException -> L51
            goto L2
        L4f:
            r10 = move-exception
            goto L6b
        L51:
            r2 = move-exception
            java.lang.String r3 = "SequentialExecutor"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4f
            r5.<init>()     // Catch: java.lang.Throwable -> L4f
            java.lang.String r6 = "Exception while executing runnable "
            r5.append(r6)     // Catch: java.lang.Throwable -> L4f
            r5.append(r4)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Throwable -> L4f
            defpackage.s9f.j(r3, r4, r2)     // Catch: java.lang.Throwable -> L4f
            goto L2
        L69:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            throw r10     // Catch: java.lang.Throwable -> L4f
        L6b:
            if (r1 == 0) goto L74
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L74:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i6.a():void");
    }

    /* JADX INFO: Infinite loop detected, blocks: 8, insns: 0 */
    @Override // java.lang.Runnable
    public final void run() {
        int actionMasked;
        Object obj;
        ua uaVar;
        switch (this.a) {
            case 0:
                ((Response) this.b).close();
                return;
            case 1:
                b20 b20Var = (b20) this.b;
                while (true) {
                    try {
                        b20Var.u((hb) ((ReferenceQueue) b20Var.b).remove());
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                break;
            case 2:
                zk zkVar = (zk) this.b;
                zkVar.removeCallbacks(this);
                MotionEvent motionEvent = zkVar.K2;
                if (motionEvent == null || (actionMasked = motionEvent.getActionMasked()) == 10 || actionMasked == 1) {
                    return;
                }
                zkVar.G(motionEvent, (actionMasked == 7 || actionMasked == 9) ? 7 : 2, zkVar.L2, false);
                return;
            case 3:
                m67 m67Var = (m67) this.b;
                me4 me4Var = m67Var.c;
                oh0 oh0Var = m67Var.a;
                if (m67Var.B1) {
                    if (m67Var.z1) {
                        m67Var.z1 = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        oh0Var.e = jCurrentAnimationTimeMillis;
                        oh0Var.g = -1L;
                        oh0Var.f = jCurrentAnimationTimeMillis;
                        oh0Var.h = 0.5f;
                    }
                    if ((oh0Var.g > 0 && AnimationUtils.currentAnimationTimeMillis() > oh0Var.g + ((long) oh0Var.i)) || !m67Var.e()) {
                        m67Var.B1 = false;
                        return;
                    }
                    if (m67Var.A1) {
                        m67Var.A1 = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        me4Var.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (oh0Var.f == 0) {
                        ms4.h("Cannot compute scroll delta before calling start()");
                        return;
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fA = oh0Var.a(jCurrentAnimationTimeMillis2);
                    long j = jCurrentAnimationTimeMillis2 - oh0Var.f;
                    oh0Var.f = jCurrentAnimationTimeMillis2;
                    m67Var.D1.scrollListBy((int) (j * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * oh0Var.d));
                    WeakHashMap weakHashMap = rsc.a;
                    me4Var.postOnAnimation(this);
                    return;
                }
                return;
            case 4:
                j jVar = (j) this.b;
                jVar.c = false;
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) jVar.e;
                vsc vscVar = bottomSheetBehavior.M;
                if (vscVar != null && vscVar.f()) {
                    jVar.c(jVar.b);
                    return;
                } else {
                    if (bottomSheetBehavior.L == 2) {
                        bottomSheetBehavior.K(jVar.b);
                        return;
                    }
                    return;
                }
            case 5:
                Logging.b(2, "CameraStatistics", "Camera fps: " + Math.round((((zh1) this.b).a * 1000.0f) / 2000.0f) + ".");
                zh1 zh1Var = (zh1) this.b;
                if (zh1Var.a == 0) {
                    int i = zh1Var.b + 1;
                    zh1Var.b = i;
                    if (i * 2000 >= 4000) {
                        Logging.b(4, "CameraStatistics", "Camera freezed.");
                        boolean z = ((p) ((zh1) this.b).c).i;
                        be1 be1Var = (be1) ((zh1) this.b).d;
                        if (z) {
                            be1Var.d("Camera failure. Client must return video buffers.");
                            return;
                        } else {
                            be1Var.d("Camera failure.");
                            return;
                        }
                    }
                } else {
                    zh1Var.b = 0;
                }
                zh1Var.a = 0;
                ((p) zh1Var.c).b.postDelayed(this, 2000L);
                return;
            case 6:
                pv3 pv3Var = (pv3) this.b;
                pv3Var.b.endViewTransition(pv3Var.c);
                pv3Var.d.e();
                return;
            case 7:
                f44 f44Var = (f44) this.b;
                f44Var.n2.onDismiss(f44Var.v2);
                return;
            case 8:
                me4 me4Var2 = (me4) this.b;
                me4Var2.C1 = null;
                me4Var2.drawableStateChanged();
                return;
            case 9:
                try {
                    ao4.a.I((Context) this.b);
                    return;
                } catch (Exception e) {
                    Log.w("EncryptorHolder", "Encryptor pre-init failed", e);
                    return;
                }
            case 10:
                jx4 jx4Var = (jx4) this.b;
                ValueAnimator valueAnimator = jx4Var.z;
                int i2 = jx4Var.A;
                if (i2 == 1) {
                    valueAnimator.cancel();
                } else if (i2 != 2) {
                    return;
                }
                jx4Var.A = 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                valueAnimator.setDuration(500L);
                valueAnimator.start();
                return;
            case 11:
                Fragment fragment = (Fragment) this.b;
                if (fragment.W1 != null) {
                    fragment.f();
                    return;
                }
                return;
            case 12:
                ((j) this.b).y(true);
                return;
            case 13:
                u85 u85Var = (u85) this.b;
                u85Var.j = false;
                u85Var.m();
                return;
            case 14:
                ((n67) this.b).cancel(true);
                return;
            case 15:
                al5.c((ji1) this.b);
                return;
            case 16:
                zr2 zr2Var = (zr2) this.b;
                cl5 cl5Var = (cl5) zr2Var.d;
                if (cl5Var.a.getAndSet(null) != null) {
                    ((Handler) zr2Var.b).removeCallbacks(cl5Var);
                    return;
                }
                return;
            case 17:
                x57 x57Var = (x57) this.b;
                x57Var.b = null;
                x57Var.a = null;
                return;
            case 18:
                synchronized (((e77) this.b).a) {
                    obj = ((e77) this.b).f;
                    ((e77) this.b).f = e77.k;
                    break;
                }
                ((e77) this.b).j(obj);
                return;
            case 19:
                cd9 cd9Var = (cd9) this.b;
                for (x8a x8aVar : cd9Var.I1) {
                    x8aVar.p(true);
                    vz9 vz9Var = x8aVar.h;
                    if (vz9Var != null) {
                        vz9Var.E(x8aVar.e);
                        x8aVar.h = null;
                        x8aVar.g = null;
                    }
                }
                b20 b20Var2 = cd9Var.A1;
                iw4 iw4Var = (iw4) b20Var2.b;
                if (iw4Var != null) {
                    iw4Var.release();
                    b20Var2.b = null;
                }
                b20Var2.c = null;
                return;
            case 20:
                jt9 jt9Var = (jt9) this.b;
                jt9Var.c.c(jt9Var);
                return;
            case 21:
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) this.b;
                if (searchView$SearchAutoComplete.f) {
                    ((InputMethodManager) searchView$SearchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchView$SearchAutoComplete, 0);
                    searchView$SearchAutoComplete.f = false;
                    return;
                }
                return;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                try {
                    a();
                    return;
                } catch (Error e2) {
                    synchronized (((eva) this.b).a) {
                        ((eva) this.b).d = 1;
                        throw e2;
                    }
                }
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                ((StaggeredGridLayoutManager) this.b).D0();
                return;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                p pVar = (p) this.b;
                Logging.b(2, "SurfaceTextureHelper", "Setting listener to ".concat(String.valueOf(pVar.n)));
                pVar.g = pVar.n;
                pVar.n = null;
                if (pVar.h) {
                    synchronized (h.a) {
                        pVar.d.updateTexImage();
                        break;
                    }
                    pVar.h = false;
                    return;
                }
                return;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView == null || (uaVar = actionMenuView.K1) == null) {
                    return;
                }
                uaVar.l();
                return;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                ((vsc) this.b).n(0);
                return;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                ((g7d) this.b).a();
                return;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                a aVar = ((g7d) ((lpc) this.b).b).b;
                aVar.c(aVar.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            default:
                ((r7d) this.b).j.f(new ConnectionResult(4, null, null));
                return;
        }
    }

    public /* synthetic */ i6(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }
}
