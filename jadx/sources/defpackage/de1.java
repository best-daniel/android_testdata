package defpackage;

import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class de1 implements ThreadFactory {
    public final /* synthetic */ int a;
    public final Object b;

    public de1(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new AtomicInteger(0);
                break;
            case 2:
                this.b = new AtomicInteger(0);
                break;
            case 3:
                this.b = new AtomicInteger(1);
                break;
            case 4:
                this.b = new AtomicInteger(0);
                break;
            default:
                this.b = new AtomicInteger(0);
                break;
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int i = this.a;
        int i2 = 7;
        Object obj = this.b;
        switch (i) {
            case 0:
                Thread thread = new Thread(new b2(runnable, 16));
                thread.setPriority(7);
                Locale locale = Locale.US;
                thread.setName("CameraX-core_camera_" + ((AtomicInteger) obj).getAndIncrement());
                return thread;
            case 1:
                Thread thread2 = new Thread(runnable);
                thread2.setName("arch_disk_io_" + ((AtomicInteger) obj).getAndIncrement());
                return thread2;
            case 2:
                Thread thread3 = new Thread(runnable);
                Locale locale2 = Locale.US;
                thread3.setName("CameraX-camerax_io_" + ((AtomicInteger) obj).getAndIncrement());
                return thread3;
            case 3:
                return new Thread(runnable, "ModernAsyncTask #" + ((AtomicInteger) obj).getAndIncrement());
            case 4:
                runnable.getClass();
                Thread thread4 = new Thread(runnable);
                thread4.setName("LK_RTC_THREAD_" + ((AtomicInteger) obj).incrementAndGet());
                return thread4;
            default:
                return ((ThreadFactory) obj).newThread(new fb(i2, runnable));
        }
    }

    public /* synthetic */ de1(ThreadFactory threadFactory) {
        this.a = 5;
        this.b = threadFactory;
    }
}
