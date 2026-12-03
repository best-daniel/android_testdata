package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import androidx.concurrent.futures.b;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.function.BiConsumer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ec1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ec1(xv3 xv3Var, of4 of4Var, b bVar) {
        this.a = 2;
        Map map = Collections.EMPTY_MAP;
        this.b = xv3Var;
        this.c = of4Var;
        this.d = map;
        this.e = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Object obj = this.d;
        Object obj2 = this.e;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (i) {
            case 0:
                ((rh1) obj4).a.onCaptureCompleted((CameraCaptureSession) obj3, (CaptureRequest) obj, (TotalCaptureResult) obj2);
                break;
            case 1:
                ((rh1) obj4).a.onCaptureFailed((CameraCaptureSession) obj3, (CaptureRequest) obj, (CaptureFailure) obj2);
                break;
            case 2:
                xv3 xv3Var = (xv3) obj4;
                of4 of4Var = (of4) obj3;
                Map map = Collections.EMPTY_MAP;
                b bVar = (b) obj2;
                try {
                    xv3Var.a.j(of4Var);
                    bVar.a(null);
                } catch (RuntimeException e) {
                    bVar.c(e);
                    return;
                }
                break;
            case 3:
                ve4 ve4Var = (ve4) obj4;
                of4 of4Var2 = (of4) obj3;
                Map map2 = Collections.EMPTY_MAP;
                b bVar2 = (b) obj2;
                try {
                    ve4Var.a.j(of4Var2);
                    bVar2.a(null);
                } catch (RuntimeException e2) {
                    bVar2.c(e2);
                    return;
                }
                break;
            case 4:
                fr5 fr5Var = (fr5) obj4;
                CompletableFuture completableFuture = (CompletableFuture) obj3;
                Function1 function1 = (Function1) obj;
                tr5 tr5Var = (tr5) obj2;
                int i2 = 1;
                int i3 = fr5Var.k + 1;
                fr5Var.k = i3;
                if (i3 == 1) {
                    fr5Var.c.invoke(new ew5(true));
                }
                final br5 br5Var = new br5(i2, fr5Var, tr5Var);
                completableFuture.whenComplete(new BiConsumer() { // from class: dr5
                    @Override // java.util.function.BiConsumer
                    public final void accept(Object obj5, Object obj6) {
                        br5Var.invoke(obj5, obj6);
                    }
                });
                function1.invoke(completableFuture);
                break;
            case 5:
                tj6.g((ma5) obj4, (tj6) obj3, (jo9) obj, (CountDownLatch) obj2);
                break;
            default:
                r6c r6cVar = (r6c) obj4;
                Surface surface = (Surface) obj3;
                q91 q91Var = (q91) obj;
                ktb ktbVar = (ktb) obj2;
                s9f.g("TextureViewImpl", "Safe to release surface.");
                ev3 ev3Var = r6cVar.l;
                if (ev3Var != null) {
                    ev3Var.b();
                    r6cVar.l = null;
                }
                surface.release();
                if (r6cVar.g == q91Var) {
                    r6cVar.g = null;
                }
                if (r6cVar.h == ktbVar) {
                    r6cVar.h = null;
                }
                break;
        }
    }

    public /* synthetic */ ec1(ve4 ve4Var, of4 of4Var, b bVar) {
        this.a = 3;
        Map map = Collections.EMPTY_MAP;
        this.b = ve4Var;
        this.c = of4Var;
        this.d = map;
        this.e = bVar;
    }

    public /* synthetic */ ec1(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
