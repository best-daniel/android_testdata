package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dxb {
    public static final dxb a = new dxb();

    public final hxb a(Looper looper, Handler.Callback callback) {
        return new hxb(new Handler(looper, callback));
    }
}
