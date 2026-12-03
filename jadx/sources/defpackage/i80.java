package defpackage;

import android.os.Process;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class i80 extends Thread {
    public final /* synthetic */ int a = 1;

    public /* synthetic */ i80(Runnable runnable) {
        super(runnable);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                Process.setThreadPriority(9);
                super.run();
                return;
            case 2:
                Process.setThreadPriority(10);
                super.run();
                return;
            default:
                Process.setThreadPriority(19);
                synchronized (this) {
                    while (true) {
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                            return;
                        }
                    }
                }
                break;
        }
        while (true) {
            try {
                ReentrantLock reentrantLock = l80.j;
                reentrantLock.lock();
                try {
                    l80 l80VarG = hud.g();
                    if (l80VarG == l80.i) {
                        l80.i = null;
                        reentrantLock.unlock();
                        return;
                    } else {
                        reentrantLock.unlock();
                        if (l80VarG != null) {
                            l80VarG.k();
                        }
                    }
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            } catch (InterruptedException unused2) {
                continue;
            }
        }
    }

    public /* synthetic */ i80(Runnable runnable, String str) {
        super(runnable, str);
    }

    public /* synthetic */ i80(String str) {
        super(str);
    }

    public /* synthetic */ i80(ThreadGroup threadGroup, String str) {
        super(threadGroup, str);
    }
}
