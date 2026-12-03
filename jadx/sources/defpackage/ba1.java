package defpackage;

import android.content.Context;
import android.graphics.ImageFormat;
import android.hardware.Camera;
import java.io.IOException;
import java.nio.ByteBuffer;
import livekit.org.webrtc.Histogram;
import livekit.org.webrtc.Logging;
import livekit.org.webrtc.d;
import livekit.org.webrtc.p;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ba1 extends vc1 {
    public final boolean v;

    public ba1(String str, be1 be1Var) {
        super(str, be1Var, new da1());
        this.v = true;
    }

    @Override // defpackage.vc1
    public final void f(pm7 pm7Var, yn7 yn7Var, Context context, p pVar, String str, int i, int i2, int i3) {
        boolean z = this.v;
        Histogram histogram = d.l;
        long jNanoTime = System.nanoTime();
        Logging.b(2, "Camera1Session", "Open camera " + str);
        yn7Var.E();
        try {
            int iF = da1.f(str);
            try {
                Camera cameraOpen = Camera.open(iF);
                if (cameraOpen == null) {
                    pm7Var.V(1, "Camera.open returned null for camera id = " + iF);
                    return;
                }
                try {
                    cameraOpen.setPreviewTexture(pVar.d);
                    Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                    Camera.getCameraInfo(iF, cameraInfo);
                    try {
                        Camera.Parameters parameters = cameraOpen.getParameters();
                        wd1 wd1VarD = d.d(parameters, i, i2, i3);
                        d.f(cameraOpen, parameters, wd1VarD, yd1.a(i, i2, da1.d(parameters.getSupportedPictureSizes())), z);
                        if (!z) {
                            int bitsPerPixel = (ImageFormat.getBitsPerPixel(17) * (wd1VarD.a * wd1VarD.b)) / 8;
                            for (int i4 = 0; i4 < 3; i4++) {
                                cameraOpen.addCallbackBuffer(ByteBuffer.allocateDirect(bitsPerPixel).array());
                            }
                        }
                        try {
                            cameraOpen.setDisplayOrientation(0);
                            pm7Var.U(new d(yn7Var, z, context, pVar, iF, cameraOpen, cameraInfo, wd1VarD, jNanoTime));
                        } catch (RuntimeException e) {
                            cameraOpen.release();
                            pm7Var.V(1, e.getMessage());
                        }
                    } catch (RuntimeException e2) {
                        cameraOpen.release();
                        pm7Var.V(1, e2.getMessage());
                    }
                } catch (IOException | RuntimeException e3) {
                    cameraOpen.release();
                    pm7Var.V(1, e3.getMessage());
                }
            } catch (RuntimeException e4) {
                pm7Var.V(1, e4.getMessage());
            }
        } catch (IllegalArgumentException e5) {
            pm7Var.V(1, e5.getMessage());
        }
    }
}
