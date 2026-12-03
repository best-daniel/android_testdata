package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hnd extends Thread {
    public final WeakReference a;
    public final long b;
    public final CountDownLatch c;

    public hnd(od odVar, long j) {
        super("AdIdClientAutoDisconnectThread");
        this.a = new WeakReference(odVar);
        this.b = j;
        this.c = new CountDownLatch(1);
        start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        od odVar;
        WeakReference weakReference = this.a;
        try {
            if (this.c.await(this.b, TimeUnit.MILLISECONDS) || (odVar = (od) weakReference.get()) == null) {
                return;
            }
            odVar.b();
        } catch (InterruptedException unused) {
            od odVar2 = (od) weakReference.get();
            if (odVar2 != null) {
                odVar2.b();
            }
        }
    }
}
