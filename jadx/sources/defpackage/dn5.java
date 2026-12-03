package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dn5 implements Executor {
    public static volatile dn5 c;
    public final /* synthetic */ int a;
    public final Object b;

    public dn5() {
        this.a = 0;
        this.b = Executors.newSingleThreadExecutor(new gb(2));
    }

    public static Executor a() {
        if (c != null) {
            return c;
        }
        synchronized (dn5.class) {
            try {
                if (c == null) {
                    c = new dn5();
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
        int i2 = 1;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((ExecutorService) obj).execute(runnable);
                break;
            case 1:
                ((q08) obj).post(runnable);
                break;
            case 2:
                wye.e(((q77) obj).c, null, null, new n77(runnable, null, i2), 3);
                break;
            default:
                ((Executor) obj).execute(new fb(1, runnable));
                break;
        }
    }

    public dn5(Looper looper) {
        this.a = 1;
        this.b = new q08(looper, 3);
    }

    public /* synthetic */ dn5(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }
}
