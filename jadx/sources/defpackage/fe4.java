package defpackage;

import android.os.Looper;
import androidx.media3.common.b;
import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import androidx.media3.exoplayer.drm.UnsupportedDrmException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fe4 implements ge4 {
    @Override // defpackage.ge4
    public final vz9 b(de4 de4Var, b bVar) {
        if (bVar.t == null) {
            return null;
        }
        return new vz9(new DrmSession$DrmSessionException(new UnsupportedDrmException(), 6001), 24);
    }

    @Override // defpackage.ge4
    public final int d(b bVar) {
        return bVar.t != null ? 1 : 0;
    }

    @Override // defpackage.ge4
    public final void c(Looper looper, h49 h49Var) {
    }
}
