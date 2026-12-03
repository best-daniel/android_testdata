package defpackage;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.params.SessionConfiguration;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gh {
    public final /* synthetic */ int a = 1;
    public final Object b;

    public gh(CameraManager cameraManager, String str) {
        this.b = cameraManager.getCameraDeviceSetup(str);
    }

    public final td0 a(SessionConfiguration sessionConfiguration) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    td0 td0VarA = ((gh) obj2).a(sessionConfiguration);
                    if (td0VarA.b != 0) {
                        return td0VarA;
                    }
                }
                return new td0(0, 4);
            default:
                int i3 = ((CameraDevice.CameraDeviceSetup) obj).isSessionConfigurationSupported(sessionConfiguration) ? 1 : 2;
                String property = System.getProperty("ro.build.date.utc");
                if (property != null) {
                    try {
                        Long.parseLong(property);
                        break;
                    } catch (NumberFormatException unused) {
                    }
                }
                return new td0(i3, 4);
        }
    }

    public gh(ArrayList arrayList) {
        this.b = arrayList;
    }
}
