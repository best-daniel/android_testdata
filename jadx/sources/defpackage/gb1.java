package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraManager;
import livekit.org.webrtc.f;
import livekit.org.webrtc.p;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gb1 extends vc1 {
    public final CameraManager v;

    public gb1(Context context, String str, be1 be1Var) {
        super(str, be1Var, new qb1(context));
        this.v = (CameraManager) context.getSystemService("camera");
    }

    @Override // defpackage.vc1
    public final void f(pm7 pm7Var, yn7 yn7Var, Context context, p pVar, String str, int i, int i2, int i3) {
        new f(pm7Var, yn7Var, context, this.v, pVar, str, i, i2, i3);
    }
}
