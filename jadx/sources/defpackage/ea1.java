package defpackage;

import android.hardware.Camera;
import livekit.org.webrtc.Logging;
import livekit.org.webrtc.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ea1 implements Camera.ErrorCallback {
    public final /* synthetic */ d a;

    public ea1(d dVar) {
        this.a = dVar;
    }

    @Override // android.hardware.Camera.ErrorCallback
    public final void onError(int i, Camera camera) {
        String strJ = i == 100 ? "Camera server died!" : oe9.j(i, "Camera error: ");
        Logging.b(4, "Camera1Session", strJ);
        d dVar = this.a;
        dVar.e();
        yn7 yn7Var = dVar.b;
        if (i == 2) {
            yn7Var.C(dVar);
        } else {
            yn7Var.D(dVar, strJ);
        }
    }
}
