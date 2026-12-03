package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c2d {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b;
    public static final /* synthetic */ AtomicIntegerFieldUpdater c;
    public static final /* synthetic */ long d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    public final AtomicReferenceArray a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    static {
        Unsafe unsafe = b50.a;
        f = unsafe.objectFieldOffset(c2d.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(c2d.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(c2d.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(c2d.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(c2d.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(c2d.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final pzb a(pzb pzbVar) {
        if (b() == 127) {
            return pzbVar;
        }
        if (pzbVar.b) {
            c.incrementAndGet(this);
        }
        int intVolatile = b50.a.getIntVolatile(this, g) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.a;
            if (atomicReferenceArray.get(intVolatile) == null) {
                atomicReferenceArray.lazySet(intVolatile, pzbVar);
                b.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    public final int b() {
        return b50.a.getIntVolatile(this, g) - b50.a.getIntVolatile(this, e);
    }

    public final pzb c() {
        pzb pzbVar;
        while (true) {
            Unsafe unsafe = b50.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            c2d c2dVar = this;
            if (unsafe.compareAndSwapInt(c2dVar, j, intVolatile, intVolatile + 1) && (pzbVar = (pzb) c2dVar.a.getAndSet(i, null)) != null) {
                if (pzbVar.b) {
                    c.decrementAndGet(c2dVar);
                }
                return pzbVar;
            }
            this = c2dVar;
        }
    }

    public final pzb d(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        pzb pzbVar = (pzb) atomicReferenceArray.get(i2);
        if (pzbVar != null && pzbVar.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, pzbVar, null)) {
                if (atomicReferenceArray.get(i2) != pzbVar) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return pzbVar;
        }
        return null;
    }
}
