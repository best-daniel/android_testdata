package defpackage;

import android.hardware.Camera;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import livekit.org.webrtc.Logging;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class da1 implements zd1 {
    public static ArrayList a;

    public static ArrayList d(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Camera.Size size = (Camera.Size) it.next();
            arrayList.add(new c8b(size.width, size.height));
        }
        return arrayList;
    }

    public static ArrayList e(int i) {
        int i2;
        Logging.b(2, "Camera1Enumerator", "Get supported formats for camera index " + i + ".");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Camera cameraOpen = null;
        try {
            try {
                Logging.b(2, "Camera1Enumerator", "Opening camera with index " + i);
                cameraOpen = Camera.open(i);
                Camera.Parameters parameters = cameraOpen.getParameters();
                cameraOpen.release();
                ArrayList arrayList = new ArrayList();
                try {
                    List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
                    int i3 = 0;
                    if (supportedPreviewFpsRange != null) {
                        int[] iArr = supportedPreviewFpsRange.get(supportedPreviewFpsRange.size() - 1);
                        i3 = iArr[0];
                        i2 = iArr[1];
                    } else {
                        i2 = 0;
                    }
                    for (Camera.Size size : parameters.getSupportedPreviewSizes()) {
                        arrayList.add(new wd1(size.width, size.height, i3, i2));
                    }
                } catch (Exception e) {
                    Logging.a("Camera1Enumerator", "getSupportedFormats() failed on camera index " + i, e);
                }
                Logging.b(2, "Camera1Enumerator", "Get supported formats for camera index " + i + " done. Time spent: " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms.");
                return arrayList;
            } catch (RuntimeException e2) {
                Logging.a("Camera1Enumerator", "Open camera failed on camera index " + i, e2);
                ArrayList arrayList2 = new ArrayList();
                if (cameraOpen != null) {
                    cameraOpen.release();
                }
                return arrayList2;
            }
        } catch (Throwable th) {
            if (cameraOpen != null) {
                cameraOpen.release();
            }
            throw th;
        }
    }

    public static int f(String str) {
        Logging.b(2, "Camera1Enumerator", "getCameraIndex: " + str);
        for (int i = 0; i < Camera.getNumberOfCameras(); i++) {
            if (str.equals(h(i))) {
                return i;
            }
        }
        oq3.n(ch0.i("No such camera: ", str));
        return 0;
    }

    public static Camera.CameraInfo g(int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        try {
            Camera.getCameraInfo(i, cameraInfo);
            return cameraInfo;
        } catch (Exception e) {
            Logging.a("Camera1Enumerator", "getCameraInfo failed on index " + i, e);
            return null;
        }
    }

    public static String h(int i) {
        Camera.CameraInfo cameraInfoG = g(i);
        if (cameraInfoG == null) {
            return null;
        }
        String str = cameraInfoG.facing == 1 ? "front" : "back";
        int i2 = cameraInfoG.orientation;
        StringBuilder sbQ = hh3.q(i, "Camera ", ", Facing ", str, ", Orientation ");
        sbQ.append(i2);
        return sbQ.toString();
    }

    @Override // defpackage.zd1
    public final String[] a() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < Camera.getNumberOfCameras(); i++) {
            String strH = h(i);
            if (strH != null) {
                arrayList.add(strH);
                Logging.b(2, "Camera1Enumerator", "Index: " + i + ". " + strH);
            } else {
                Logging.b(4, "Camera1Enumerator", "Index: " + i + ". Failed to query camera name.");
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    @Override // defpackage.zd1
    public final boolean b(String str) {
        Camera.CameraInfo cameraInfoG = g(f(str));
        return cameraInfoG != null && cameraInfoG.facing == 1;
    }

    @Override // defpackage.zd1
    public final boolean c(String str) {
        Camera.CameraInfo cameraInfoG = g(f(str));
        return cameraInfoG != null && cameraInfoG.facing == 0;
    }
}
