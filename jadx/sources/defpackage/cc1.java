package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cc1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ rh1 b;
    public final /* synthetic */ CameraCaptureSession c;
    public final /* synthetic */ CaptureRequest d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;

    public /* synthetic */ cc1(rh1 rh1Var, CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2, int i) {
        this.a = i;
        this.b = rh1Var;
        this.c = cameraCaptureSession;
        this.d = captureRequest;
        this.e = j;
        this.f = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        rh1 rh1Var = this.b;
        switch (i) {
            case 0:
                rh1Var.a.onCaptureStarted(this.c, this.d, this.e, this.f);
                break;
            default:
                rh1Var.a.onReadoutStarted(this.c, this.d, this.e, this.f);
                break;
        }
    }
}
