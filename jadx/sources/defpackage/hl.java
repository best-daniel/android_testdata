package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.media.metrics.MediaItemInfo;
import android.util.Size;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class hl {
    public static /* synthetic */ OutputConfiguration e(int i, Size size) {
        return new OutputConfiguration(i, size);
    }

    public static /* synthetic */ SessionConfiguration f(int i, List list) {
        return new SessionConfiguration(i, list);
    }

    public static /* synthetic */ MediaItemInfo.Builder h() {
        return new MediaItemInfo.Builder();
    }
}
