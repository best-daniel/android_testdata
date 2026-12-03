package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraConstrainedHighSpeedCaptureSession;
import android.os.Handler;
import android.util.Log;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fk extends CameraCaptureSession.StateCallback {
    public final wj a;
    public final tk1 b;
    public final rb1 c;
    public final pz0 d;
    public final Handler e;
    public final i90 f;
    public final i90 g;

    public fk(wj wjVar, tk1 tk1Var, f2b f2bVar, rb1 rb1Var, pz0 pz0Var, Handler handler) {
        rb1Var.getClass();
        handler.getClass();
        this.a = wjVar;
        this.b = tk1Var;
        this.c = rb1Var;
        this.d = pz0Var;
        this.e = handler;
        this.f = xud.d(f2bVar);
        this.g = xud.d(null);
    }

    public final sc1 a(CameraCaptureSession cameraCaptureSession, rb1 rb1Var) {
        sc1 sc1Var = (sc1) this.g.a;
        if (sc1Var != null) {
            return sc1Var;
        }
        Handler handler = this.e;
        boolean z = cameraCaptureSession instanceof CameraConstrainedHighSpeedCaptureSession;
        wj wjVar = this.a;
        sc1 vjVar = z ? new vj(wjVar, (CameraConstrainedHighSpeedCaptureSession) cameraCaptureSession, rb1Var, handler) : new uj(wjVar, cameraCaptureSession, rb1Var, handler);
        if (this.g.a(null, vjVar)) {
            return vjVar;
        }
        Object obj = this.g.a;
        obj.getClass();
        return (sc1) obj;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onActive(CameraCaptureSession cameraCaptureSession) {
        cameraCaptureSession.getClass();
        a(cameraCaptureSession, this.c);
        tk1 tk1Var = this.b;
        a(cameraCaptureSession, this.c);
        Log.d("CXCP", tk1Var + " Active");
        pz0 pz0Var = this.d;
        if (pz0Var != null) {
            this.a.c.getClass();
            Iterator it = ((List) ((i90) pz0Var.c).a).iterator();
            while (it.hasNext()) {
                ((CameraCaptureSession.StateCallback) it.next()).onActive((dq9) pz0Var.b);
            }
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
        cameraCaptureSession.getClass();
        a(cameraCaptureSession, this.c);
        tk1 tk1Var = this.b;
        a(cameraCaptureSession, this.c);
        Log.d("CXCP", tk1Var + " CaptureQueueEmpty");
        pz0 pz0Var = this.d;
        if (pz0Var != null) {
            this.a.c.getClass();
            dq9 dq9Var = (dq9) pz0Var.b;
            Iterator it = ((List) ((i90) pz0Var.c).a).iterator();
            while (it.hasNext()) {
                ((CameraCaptureSession.StateCallback) it.next()).onCaptureQueueEmpty(dq9Var);
            }
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onClosed(CameraCaptureSession cameraCaptureSession) throws Exception {
        cameraCaptureSession.getClass();
        rb1 rb1Var = this.c;
        a(cameraCaptureSession, rb1Var);
        sc1 sc1VarA = a(cameraCaptureSession, rb1Var);
        tk1 tk1Var = this.b;
        tk1Var.h(sc1VarA);
        f2b f2bVar = (f2b) i90.b.getAndSet(this.f, null);
        if (f2bVar != null) {
            f2bVar.a();
        }
        tk1Var.a();
        pz0 pz0Var = this.d;
        if (pz0Var != null) {
            pz0Var.i(this.a.c);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) throws Exception {
        cameraCaptureSession.getClass();
        sc1 sc1VarA = a(cameraCaptureSession, this.c);
        tk1 tk1Var = this.b;
        tk1Var.i(sc1VarA);
        f2b f2bVar = (f2b) i90.b.getAndSet(this.f, null);
        if (f2bVar != null) {
            f2bVar.a();
        }
        tk1Var.a();
        pz0 pz0Var = this.d;
        if (pz0Var != null) {
            pz0Var.k(this.a.c);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        cameraCaptureSession.getClass();
        this.b.j(a(cameraCaptureSession, this.c));
        f2b f2bVar = (f2b) i90.b.getAndSet(this.f, null);
        if (f2bVar != null) {
            f2bVar.a();
        }
        pz0 pz0Var = this.d;
        if (pz0Var != null) {
            pz0Var.l(this.a.c);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onReady(CameraCaptureSession cameraCaptureSession) {
        cameraCaptureSession.getClass();
        a(cameraCaptureSession, this.c);
        tk1 tk1Var = this.b;
        a(cameraCaptureSession, this.c);
        Log.d("CXCP", tk1Var + " Ready");
        pz0 pz0Var = this.d;
        if (pz0Var != null) {
            this.a.c.getClass();
            Iterator it = ((List) ((i90) pz0Var.c).a).iterator();
            while (it.hasNext()) {
                ((CameraCaptureSession.StateCallback) it.next()).onReady((dq9) pz0Var.b);
            }
        }
    }
}
