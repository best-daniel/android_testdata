package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f80 implements Executor {
    public static volatile f80 c;
    public final /* synthetic */ int a;
    public final Object b;

    public f80(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new Handler(Looper.getMainLooper());
                break;
            case 5:
                this.b = Executors.newFixedThreadPool(2, new de1(2));
                break;
            default:
                this.b = new Handler(Looper.getMainLooper());
                break;
        }
    }

    public static Executor a() {
        if (c != null) {
            return c;
        }
        synchronized (f80.class) {
            try {
                if (c == null) {
                    c = new f80(5);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((Handler) obj).post(runnable);
                return;
            case 1:
                ((Handler) obj).post(runnable);
                return;
            case 2:
                runnable.getClass();
                Handler handler = (Handler) obj;
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            case 3:
                Handler handler2 = (Handler) obj;
                runnable.getClass();
                if (handler2.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler2 + " is shutting down");
            case 4:
                ((Handler) obj).post(runnable);
                return;
            default:
                ((ExecutorService) obj).execute(runnable);
                return;
        }
    }

    public f80(Handler handler) {
        this.a = 2;
        handler.getClass();
        this.b = handler;
    }

    public /* synthetic */ f80(Handler handler, int i) {
        this.a = i;
        this.b = handler;
    }
}
