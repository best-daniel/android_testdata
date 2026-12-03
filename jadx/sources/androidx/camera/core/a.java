package androidx.camera.core;

import android.view.Surface;
import defpackage.frf;
import defpackage.nd3;
import defpackage.q91;
import defpackage.rb5;
import defpackage.zj0;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements rb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.rb5
    public final void j(Throwable th) {
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                if (!(th instanceof SurfaceRequest$RequestCancelledException)) {
                    frf.e(null, ((androidx.concurrent.futures.b) obj2).a(null));
                } else {
                    frf.e(null, ((q91) obj).cancel(false));
                }
                break;
            default:
                frf.e("Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th, th instanceof SurfaceRequest$RequestCancelledException);
                ((nd3) obj2).accept(new zj0(1, (Surface) obj));
                break;
        }
    }

    @Override // defpackage.rb5
    public final void onSuccess(Object obj) {
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                frf.e(null, ((androidx.concurrent.futures.b) obj2).a(null));
                break;
            default:
                ((nd3) obj2).accept(new zj0(0, (Surface) this.c));
                break;
        }
    }
}
