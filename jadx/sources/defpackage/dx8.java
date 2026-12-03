package defpackage;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.compat.quirk.CaptureIntentPreviewQuirk;
import androidx.camera.camera2.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dx8 implements z0c {
    public final boolean a;
    public final boolean b;

    public dx8(ui9 ui9Var) {
        ui9Var.getClass();
        ArrayList arrayListC = ui9Var.c(CaptureIntentPreviewQuirk.class);
        int size = arrayListC.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayListC.get(i);
            i++;
            if (((CaptureIntentPreviewQuirk) obj).a()) {
                z = true;
                break;
            }
        }
        this.a = z;
        this.b = ui9Var.a(ImageCaptureFailedForVideoSnapshotQuirk.class);
    }

    @Override // defpackage.z0c
    public Map h(qt9 qt9Var) {
        if (qt9Var != null && qt9Var.a == 3 && this.a) {
            Map mapSingletonMap = Collections.singletonMap(CaptureRequest.CONTROL_CAPTURE_INTENT, 1);
            mapSingletonMap.getClass();
            return mapSingletonMap;
        }
        if (qt9Var == null || qt9Var.a != 4 || !this.b) {
            return cn4.a;
        }
        Map mapSingletonMap2 = Collections.singletonMap(CaptureRequest.CONTROL_CAPTURE_INTENT, 2);
        mapSingletonMap2.getClass();
        return mapSingletonMap2;
    }

    public dx8(boolean z, boolean z2, boolean z3) {
        boolean z4 = z2 && z3;
        this.a = z4;
        this.b = z4 || !z;
    }
}
