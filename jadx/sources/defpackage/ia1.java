package defpackage;

import android.hardware.camera2.CameraManager;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ia1 extends CameraManager.AvailabilityCallback {
    public final /* synthetic */ wa9 a;

    public ia1(wa9 wa9Var) {
        this.a = wa9Var;
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAvailable(String str) {
        str.getClass();
        te1.a(str);
        e4f.e(this.a, new te1(str));
    }
}
