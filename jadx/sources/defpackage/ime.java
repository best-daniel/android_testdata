package defpackage;

import android.os.RemoteException;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ime extends wg7 {
    public final /* synthetic */ TaskCompletionSource a;
    public final /* synthetic */ toe b;

    public ime(toe toeVar, TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
        this.b = toeVar;
    }

    @Override // defpackage.wg7
    public final void a(LocationResult locationResult) {
        this.a.trySetResult(locationResult.a());
        try {
            this.b.u(g8f.a(this, "GetCurrentLocation"), false, new TaskCompletionSource());
        } catch (RemoteException unused) {
        }
    }
}
