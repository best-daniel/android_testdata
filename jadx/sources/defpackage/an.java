package defpackage;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class an implements ay7, jjc {
    public final CaptureResult a;
    public final String b;

    public an(CaptureResult captureResult, String str) {
        captureResult.getClass();
        str.getClass();
        this.a = captureResult;
        this.b = str;
    }

    @Override // defpackage.jjc
    public final Object l(ms2 ms2Var) {
        boolean zEquals = ms2Var.equals(yo9.a(CaptureResult.class));
        CaptureResult captureResult = this.a;
        if (zEquals) {
            captureResult.getClass();
            return captureResult;
        }
        if (!ms2Var.equals(yo9.a(TotalCaptureResult.class)) || captureResult == null) {
            return null;
        }
        return captureResult;
    }

    public final String toString() {
        return "FrameMetadata(camera: " + ((Object) te1.b(this.b)) + ", frameNumber: " + this.a.getFrameNumber() + ')';
    }
}
