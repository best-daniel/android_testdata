package defpackage;

import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dg1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ig1 b;

    public /* synthetic */ dg1(ig1 ig1Var, bh1 bh1Var) {
        this.a = 0;
        this.b = ig1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        ig1 ig1Var = this.b;
        switch (i) {
            case 0:
                jv2.A0(ig1Var.k).isEmpty();
                return;
            case 1:
                Iterator it = ig1Var.k.iterator();
                while (it.hasNext()) {
                    ig1Var.a(((ue1) it.next()).a());
                }
                return;
            default:
                synchronized (ig1Var.d) {
                    try {
                        ScheduledFuture scheduledFuture = ig1Var.e;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        s9f.g("CameraPresencePrvdr", "Starting new refresh-with-retries sequence.");
                        ig1Var.d(3, ig1Var.k);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    public /* synthetic */ dg1(ig1 ig1Var, int i) {
        this.a = i;
        this.b = ig1Var;
    }
}
