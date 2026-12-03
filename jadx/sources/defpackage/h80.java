package defpackage;

import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h80 implements Runnable {
    public static final ThreadPoolExecutor X;
    public static q08 Y;
    public final d84 a;
    public final o08 b;
    public volatile int c = 1;
    public final AtomicBoolean d = new AtomicBoolean();
    public final AtomicBoolean e = new AtomicBoolean();
    public final CountDownLatch f;
    public final /* synthetic */ v8d g;

    static {
        de1 de1Var = new de1(3);
        X = new ThreadPoolExecutor(5, 128, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(10), de1Var);
    }

    public h80(v8d v8dVar) {
        this.g = v8dVar;
        d84 d84Var = new d84(this, 1);
        this.a = d84Var;
        this.b = new o08(this, d84Var);
        this.f = new CountDownLatch(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Object obj) {
        q08 q08Var;
        synchronized (h80.class) {
            try {
                q08Var = Y;
                if (q08Var == null) {
                    q08Var = new q08(Looper.getMainLooper(), 0, (boolean) (0 == true ? 1 : 0));
                    Y = q08Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        q08Var.obtainMessage(1, new p08(this, obj)).sendToTarget();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.g.a();
    }
}
