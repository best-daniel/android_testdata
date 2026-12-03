package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.view.Surface;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ic1 implements ss9 {
    public final LinkedHashMap a = new LinkedHashMap();
    public final xub b = new xub(new t6(28));
    public volatile Map c = cn4.a;

    public static int d(mt9 mt9Var) {
        myb mybVar = (myb) mt9Var.c(nyb.a);
        Object obj = mybVar != null ? mybVar.a.get("CAPTURE_CONFIG_ID_KEY") : null;
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    @Override // defpackage.ss9
    public final void B(mt9 mt9Var, long j, gt9 gt9Var) {
        for (Map.Entry entry : this.c.entrySet()) {
            jc1 jc1Var = (jc1) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (jc1Var instanceof rh1) {
                CameraCaptureSession cameraCaptureSessionB = b(mt9Var);
                CaptureRequest captureRequest = (CaptureRequest) mt9Var.l(yo9.a(CaptureRequest.class));
                CaptureFailure captureFailure = (CaptureFailure) gt9Var.l(yo9.a(CaptureFailure.class));
                if (cameraCaptureSessionB != null && captureRequest != null && captureFailure != null) {
                    executor.execute(new ec1((rh1) jc1Var, cameraCaptureSessionB, captureRequest, captureFailure, 1));
                }
            } else {
                executor.execute(new l1(jc1Var, this, mt9Var, new ike(17), 4));
            }
        }
    }

    @Override // defpackage.ss9
    public final void C(mt9 mt9Var, long j, zm zmVar) {
        for (Map.Entry entry : this.c.entrySet()) {
            jc1 jc1Var = (jc1) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (jc1Var instanceof rh1) {
                CameraCaptureSession cameraCaptureSessionB = b(mt9Var);
                CaptureRequest captureRequest = (CaptureRequest) mt9Var.l(yo9.a(CaptureRequest.class));
                TotalCaptureResult totalCaptureResult = (TotalCaptureResult) zmVar.l(yo9.a(TotalCaptureResult.class));
                if (cameraCaptureSessionB != null && captureRequest != null && totalCaptureResult != null) {
                    executor.execute(new ec1((rh1) jc1Var, cameraCaptureSessionB, captureRequest, totalCaptureResult, 0));
                }
            } else {
                executor.execute(new l1(jc1Var, this, mt9Var, new lk1(mt9Var, zmVar), 3));
            }
        }
    }

    @Override // defpackage.ss9
    public final void D(us9 us9Var) {
        us9Var.getClass();
        for (Map.Entry entry : this.c.entrySet()) {
            jc1 jc1Var = (jc1) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            Object obj = us9Var.c.get(nyb.a);
            myb mybVar = obj instanceof myb ? (myb) obj : null;
            Object obj2 = mybVar != null ? mybVar.a.get("CAPTURE_CONFIG_ID_KEY") : null;
            Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
            executor.execute(new oq(jc1Var, num != null ? num.intValue() : -1, 3));
        }
    }

    public final void a(jc1 jc1Var, Executor executor) {
        jc1Var.getClass();
        executor.getClass();
        if (this.c.containsKey(jc1Var)) {
            throw new IllegalStateException((jc1Var + " was already registered!").toString());
        }
        synchronized (this.a) {
            this.a.put(jc1Var, executor);
            this.c = jq7.p(this.a);
        }
    }

    public final CameraCaptureSession b(mt9 mt9Var) {
        CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) mt9Var.l(yo9.a(CameraCaptureSession.class));
        if (cameraCaptureSession != null) {
            return cameraCaptureSession;
        }
        if (Build.VERSION.SDK_INT < 31 || jd0.d(mt9Var.l(yo9.a(jd0.B()))) == null) {
            return null;
        }
        return (CameraCaptureSession) this.b.getValue();
    }

    @Override // defpackage.ss9
    public final void c(mt9 mt9Var, final long j, int i, int i2) {
        for (Map.Entry entry : this.c.entrySet()) {
            jc1 jc1Var = (jc1) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (jc1Var instanceof rh1) {
                final CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) mt9Var.l(yo9.a(CameraCaptureSession.class));
                final CaptureRequest captureRequest = (CaptureRequest) mt9Var.l(yo9.a(CaptureRequest.class));
                final Surface surface = (Surface) mt9Var.D().get(new lnb(i));
                if (cameraCaptureSession != null && captureRequest != null && surface != null) {
                    final rh1 rh1Var = (rh1) jc1Var;
                    executor.execute(new Runnable() { // from class: gc1
                        @Override // java.lang.Runnable
                        public final void run() {
                            rh1Var.a.onCaptureBufferLost(cameraCaptureSession, captureRequest, surface, j);
                        }
                    });
                }
            }
        }
    }

    @Override // defpackage.ss9
    public final void f(mt9 mt9Var, long j, long j2) {
        mt9Var.getClass();
        if (Build.VERSION.SDK_INT < 34) {
            return;
        }
        for (Map.Entry entry : this.c.entrySet()) {
            jc1 jc1Var = (jc1) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (jc1Var instanceof rh1) {
                CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) mt9Var.l(yo9.a(CameraCaptureSession.class));
                CaptureRequest captureRequest = (CaptureRequest) mt9Var.l(yo9.a(CaptureRequest.class));
                if (cameraCaptureSession != null && captureRequest != null) {
                    executor.execute(new cc1((rh1) jc1Var, cameraCaptureSession, captureRequest, j2, j, 1));
                }
            }
        }
    }

    @Override // defpackage.ss9
    public final void i(mt9 mt9Var, long j) {
        mt9Var.getClass();
        for (Map.Entry entry : this.c.entrySet()) {
            jc1 jc1Var = (jc1) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (jc1Var instanceof rh1) {
                CameraCaptureSession cameraCaptureSessionB = b(mt9Var);
                CaptureRequest captureRequest = (CaptureRequest) mt9Var.l(yo9.a(CaptureRequest.class));
                if (cameraCaptureSessionB != null && captureRequest != null) {
                    executor.execute(new hc1((rh1) jc1Var, cameraCaptureSessionB, j, 0));
                }
            }
        }
    }

    @Override // defpackage.ss9
    public final void l(mt9 mt9Var) {
        mt9Var.getClass();
        for (Map.Entry entry : this.c.entrySet()) {
            jc1 jc1Var = (jc1) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (jc1Var instanceof rh1) {
                CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) mt9Var.l(yo9.a(CameraCaptureSession.class));
                CaptureRequest captureRequest = (CaptureRequest) mt9Var.l(yo9.a(CaptureRequest.class));
                if (cameraCaptureSession != null && captureRequest != null) {
                    executor.execute(new ql(11, (rh1) jc1Var, cameraCaptureSession));
                }
            } else {
                executor.execute(new dc1(jc1Var, this, mt9Var, 1));
            }
        }
    }

    @Override // defpackage.ss9
    public final void p(mt9 mt9Var, long j, long j2) {
        mt9Var.getClass();
        for (Map.Entry entry : this.c.entrySet()) {
            jc1 jc1Var = (jc1) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (jc1Var instanceof rh1) {
                CameraCaptureSession cameraCaptureSessionB = b(mt9Var);
                CaptureRequest captureRequest = (CaptureRequest) mt9Var.l(yo9.a(CaptureRequest.class));
                if (cameraCaptureSessionB != null && captureRequest != null) {
                    executor.execute(new cc1((rh1) jc1Var, cameraCaptureSessionB, captureRequest, j2, j, 0));
                }
            } else {
                executor.execute(new dc1(jc1Var, this, mt9Var, 0));
            }
        }
    }

    @Override // defpackage.ss9
    public final void s(mt9 mt9Var, int i) {
        mt9Var.getClass();
        for (Map.Entry entry : this.c.entrySet()) {
            jc1 jc1Var = (jc1) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (jc1Var instanceof rh1) {
                CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) mt9Var.l(yo9.a(CameraCaptureSession.class));
                CaptureRequest captureRequest = (CaptureRequest) mt9Var.l(yo9.a(CaptureRequest.class));
                CaptureResult captureResult = (CaptureResult) mt9Var.l(yo9.a(CaptureResult.class));
                if (cameraCaptureSession != null && captureRequest != null && captureResult != null) {
                    executor.execute(new fc1((rh1) jc1Var, cameraCaptureSession, captureRequest, captureResult, 0));
                }
            } else {
                executor.execute(new gt0(jc1Var, this, mt9Var, i));
            }
        }
    }

    @Override // defpackage.ss9
    public final void z(mt9 mt9Var, long j, an anVar) {
        mt9Var.getClass();
        for (Map.Entry entry : this.c.entrySet()) {
            jc1 jc1Var = (jc1) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (jc1Var instanceof rh1) {
                CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) mt9Var.l(yo9.a(CameraCaptureSession.class));
                CaptureRequest captureRequest = (CaptureRequest) mt9Var.l(yo9.a(CaptureRequest.class));
                CaptureResult captureResult = (CaptureResult) anVar.l(yo9.a(CaptureResult.class));
                if (cameraCaptureSession != null && captureRequest != null && captureResult != null) {
                    executor.execute(new fc1((rh1) jc1Var, cameraCaptureSession, captureRequest, captureResult, 1));
                }
            }
        }
    }
}
