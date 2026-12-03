package defpackage;

import android.hardware.camera2.CaptureFailure;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ek implements gt9 {
    public final CaptureFailure a;
    public final int b;
    public final boolean c;

    public ek(mt9 mt9Var, CaptureFailure captureFailure) {
        mt9Var.getClass();
        this.a = captureFailure;
        captureFailure.getFrameNumber();
        this.b = captureFailure.getReason();
        this.c = captureFailure.wasImageCaptured();
    }

    @Override // defpackage.gt9
    public final int C() {
        return this.b;
    }

    @Override // defpackage.jjc
    public final Object l(ms2 ms2Var) {
        if (ms2Var.equals(yo9.a(CaptureFailure.class))) {
            return this.a;
        }
        return null;
    }

    @Override // defpackage.gt9
    public final boolean z() {
        return this.c;
    }
}
