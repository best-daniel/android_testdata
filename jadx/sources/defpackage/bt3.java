package defpackage;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bt3 extends ur4 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final bt3 y1;
    public static final long z1;

    static {
        Long l;
        bt3 bt3Var = new bt3();
        y1 = bt3Var;
        bt3Var.B(false);
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        z1 = TimeUnit.MILLISECONDS.toNanos(l.longValue());
    }

    @Override // defpackage.ur4
    public final void J(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.J(runnable);
    }

    @Override // defpackage.m14
    public final d94 a(long j, Runnable runnable, lh3 lh3Var) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j2 >= 4611686018427387903L) {
            return hf8.a;
        }
        long jNanoTime = System.nanoTime();
        rr4 rr4Var = new rr4(runnable, j2 + jNanoTime);
        n0(jNanoTime, rr4Var);
        return rr4Var;
    }

    @Override // defpackage.ur4
    public final Thread c0() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(y1.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // defpackage.ur4
    public final void g0(long j, sr4 sr4Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    public final synchronized void r0() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            Unsafe unsafe = b50.a;
            unsafe.putObjectVolatile(this, ur4.Y, (Object) null);
            unsafe.putObjectVolatile(this, ur4.g, (Object) null);
            notifyAll();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        x6c.a.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i == 2 || i == 3) {
                    _thread = null;
                    r0();
                    if (f0()) {
                        return;
                    }
                    c0();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jC = C();
                    if (jC == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j == Long.MAX_VALUE) {
                            j = z1 + jNanoTime;
                        }
                        long j2 = j - jNanoTime;
                        if (j2 <= 0) {
                            _thread = null;
                            r0();
                            if (f0()) {
                                return;
                            }
                            c0();
                            return;
                        }
                        if (jC > j2) {
                            jC = j2;
                        }
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    if (jC > 0) {
                        int i2 = debugStatus;
                        if (i2 == 2 || i2 == 3) {
                            _thread = null;
                            r0();
                            if (f0()) {
                                return;
                            }
                            c0();
                            return;
                        }
                        LockSupport.parkNanos(this, jC);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            r0();
            if (!f0()) {
                c0();
            }
            throw th;
        }
    }

    @Override // defpackage.ur4, defpackage.pr4
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // defpackage.oh3
    public final String toString() {
        return "DefaultExecutor";
    }
}
