package defpackage;

import android.content.res.TypedArray;
import android.media.Image;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e4b implements go8 {
    public final go8 a;
    public final yaa b;
    public final c90 c = xud.b(false);

    public e4b(go8 go8Var, yaa yaaVar) {
        this.a = go8Var;
        this.b = yaaVar;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0009  */
    public final e4b c() {
        int i;
        int i2;
        e4b e4bVar;
        if (this.c.b()) {
            e4bVar = null;
        } else {
            yaa yaaVar = this.b;
            f90 f90Var = (f90) yaaVar.c;
            do {
                i = f90Var.a;
                i2 = i == 0 ? 0 : i + 1;
            } while (!f90.b.compareAndSet(f90Var, i, i2));
            if ((i2 != 0 ? (go8) yaaVar.b : null) != null) {
                e4bVar = new e4b(this.a, this.b);
            } else {
                e4bVar = null;
            }
        }
        if (e4bVar != null) {
            return e4bVar;
        }
        oq3.j("Required value was null.");
        return null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        boolean zIsTerminated;
        if (this.c.a()) {
            yaa yaaVar = this.b;
            if (f90.b.decrementAndGet((f90) yaaVar.c) == 0) {
                ((xt2) i90.b.getAndSet((i90) yaaVar.d, null)).getClass();
                AutoCloseable autoCloseable = (go8) yaaVar.b;
                if (autoCloseable instanceof AutoCloseable) {
                    autoCloseable.close();
                    return;
                }
                if (!(autoCloseable instanceof ExecutorService)) {
                    if (autoCloseable instanceof TypedArray) {
                        ((TypedArray) autoCloseable).recycle();
                        return;
                    } else {
                        g8a.b();
                        return;
                    }
                }
                ExecutorService executorService = (ExecutorService) autoCloseable;
                if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
                    return;
                }
                executorService.shutdown();
                boolean z = false;
                while (!zIsTerminated) {
                    try {
                        zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                    } catch (InterruptedException unused) {
                        if (!z) {
                            executorService.shutdownNow();
                            z = true;
                        }
                    }
                }
                if (z) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override // defpackage.jjc
    public final Object l(ms2 ms2Var) {
        if (this.c.b()) {
            return null;
        }
        if (ms2Var.equals(yo9.a(e4b.class)) || ms2Var.equals(yo9.a(go8.class)) || ms2Var.equals(yo9.a(j56.class))) {
            return this;
        }
        if (!ms2Var.equals(yo9.a(Image.class))) {
            return this.a.l(ms2Var);
        }
        throw new UnsupportedOperationException("Cannot unwrap " + this + " as android.media.Image. Use setFinalizerinstead and close all outstanding references.");
    }

    public final String toString() {
        return this.a.toString();
    }
}
