package androidx.camera.core;

import defpackage.frf;
import defpackage.n67;
import defpackage.o74;
import defpackage.p2f;
import defpackage.rb5;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements rb5 {
    public final /* synthetic */ n67 a;
    public final /* synthetic */ androidx.concurrent.futures.b b;
    public final /* synthetic */ String c;

    public b(n67 n67Var, androidx.concurrent.futures.b bVar, String str) {
        this.a = n67Var;
        this.b = bVar;
        this.c = str;
    }

    @Override // defpackage.rb5
    public final void j(Throwable th) {
        boolean z = th instanceof CancellationException;
        androidx.concurrent.futures.b bVar = this.b;
        if (z) {
            frf.e(null, bVar.c(new SurfaceRequest$RequestCancelledException(this.c.concat(" cancelled."), th)));
        } else {
            bVar.a(null);
        }
    }

    @Override // defpackage.rb5
    public final void onSuccess(Object obj) {
        p2f.h(true, this.a, this.b, o74.a());
    }
}
