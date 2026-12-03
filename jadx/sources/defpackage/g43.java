package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g43 implements ScrollCaptureCallback {
    public final vta a;
    public final ta6 b;
    public final jia c;
    public final zk d;
    public final cf3 e;
    public final ap5 f;

    public g43(vta vtaVar, ta6 ta6Var, cf3 cf3Var, jia jiaVar, zk zkVar) {
        this.a = vtaVar;
        this.b = ta6Var;
        this.c = jiaVar;
        this.d = zkVar;
        this.e = new cf3(cf3Var.a.plus(u74.b));
        this.f = new ap5(ta6Var.b(), new f43(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ScrollCaptureSession scrollCaptureSession, ta6 ta6Var, kf3 kf3Var) {
        d43 d43Var;
        int i;
        int i2;
        ScrollCaptureSession scrollCaptureSessionI;
        int i3;
        ta6 ta6Var2;
        int i4;
        int iD;
        int iD2;
        int i5;
        int i6;
        Canvas canvasLockHardwareCanvas;
        if (kf3Var instanceof d43) {
            d43Var = (d43) kf3Var;
            int i7 = d43Var.g;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                d43Var.g = i7 - Integer.MIN_VALUE;
            } else {
                d43Var = new d43(this, kf3Var);
            }
        } else {
            d43Var = new d43(this, kf3Var);
        }
        Object obj = d43Var.e;
        int i8 = d43Var.g;
        ap5 ap5Var = this.f;
        zh3 zh3Var = zh3.a;
        if (i8 == 0) {
            mwc.g(obj);
            i = ta6Var.b;
            i2 = ta6Var.d;
            d43Var.a = scrollCaptureSession;
            d43Var.b = ta6Var;
            d43Var.c = i;
            d43Var.d = i2;
            d43Var.g = 1;
            int i9 = ap5Var.a;
            if (i > i2) {
                oq3.m(qq6.h("Expected min=", i, i2, " ≤ max="));
                return null;
            }
            int i10 = i2 - i;
            if (i10 > i9) {
                oq3.m(qq6.h("Expected range (", i10, i9, ") to be ≤ viewportSize="));
                return null;
            }
            float f = i;
            float f2 = ap5Var.b;
            Object obj2 = iic.a;
            if (f < f2 || i2 > i9 + f2) {
                Object objB = ap5Var.b((((i10 / 2) + i) - (i9 / 2)) - f2, d43Var);
                if (objB != zh3Var) {
                    objB = obj2;
                }
                if (objB == zh3Var) {
                    obj2 = objB;
                }
            }
            if (obj2 != zh3Var) {
            }
            return zh3Var;
        }
        if (i8 == 1) {
            int i11 = d43Var.d;
            int i12 = d43Var.c;
            ta6 ta6Var3 = d43Var.b;
            ScrollCaptureSession scrollCaptureSessionI2 = jd0.i(d43Var.a);
            mwc.g(obj);
            i = i12;
            ta6Var = ta6Var3;
            i2 = i11;
            scrollCaptureSession = scrollCaptureSessionI2;
        } else {
            if (i8 != 2) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i3 = d43Var.d;
            i4 = d43Var.c;
            ta6Var2 = d43Var.b;
            scrollCaptureSessionI = jd0.i(d43Var.a);
            mwc.g(obj);
        }
        iD = pj1.d(i4 - qr7.o(ap5Var.b), 0, ap5Var.a);
        iD2 = pj1.d(i3 - qr7.o(ap5Var.b), 0, ap5Var.a);
        i5 = ta6Var2.a;
        i6 = ta6Var2.c;
        if (iD == iD2) {
            return ta6.e;
        }
        canvasLockHardwareCanvas = scrollCaptureSessionI.getSurface().lockHardwareCanvas();
        try {
            canvasLockHardwareCanvas.save();
            canvasLockHardwareCanvas.translate(-i5, -iD);
            ta6 ta6Var4 = this.b;
            canvasLockHardwareCanvas.translate(-ta6Var4.a, -ta6Var4.b);
            this.d.getRootView().draw(canvasLockHardwareCanvas);
            int iO = qr7.o(ap5Var.b);
            return new ta6(i5, iD + iO, i6, iD2 + iO);
        } finally {
            scrollCaptureSessionI.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
        }
        e43 e43Var = e43.b;
        d43Var.a = scrollCaptureSession;
        d43Var.b = ta6Var;
        d43Var.c = i;
        d43Var.d = i2;
        d43Var.g = 2;
        if (djf.g(d43Var.getContext()).a(e43Var, d43Var) != zh3Var) {
            scrollCaptureSessionI = scrollCaptureSession;
            i3 = i2;
            ta6Var2 = ta6Var;
            i4 = i;
            iD = pj1.d(i4 - qr7.o(ap5Var.b), 0, ap5Var.a);
            iD2 = pj1.d(i3 - qr7.o(ap5Var.b), 0, ap5Var.a);
            i5 = ta6Var2.a;
            i6 = ta6Var2.c;
            if (iD == iD2) {
                return ta6.e;
            }
            canvasLockHardwareCanvas = scrollCaptureSessionI.getSurface().lockHardwareCanvas();
            canvasLockHardwareCanvas.save();
            canvasLockHardwareCanvas.translate(-i5, -iD);
            ta6 ta6Var5 = this.b;
            canvasLockHardwareCanvas.translate(-ta6Var5.a, -ta6Var5.b);
            this.d.getRootView().draw(canvasLockHardwareCanvas);
            int iO2 = qr7.o(ap5Var.b);
            return new ta6(i5, iD + iO2, i6, iD2 + iO2);
        }
        return zh3Var;
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        wye.e(this.e, ef8.b, null, new gk1(this, runnable, null, 25), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        ekb ekbVarE = wye.e(this.e, null, null, new qn(this, scrollCaptureSession, rect, consumer, (jf3) null, 17), 3);
        ekbVarE.invokeOnCompletion(new i43(cancellationSignal, 0));
        cancellationSignal.setOnCancelListener(new h43(ekbVarE, 0));
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(to3.d(this.b));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f.b = 0.0f;
        ((tbb) this.c.a).setValue(Boolean.TRUE);
        runnable.run();
    }
}
