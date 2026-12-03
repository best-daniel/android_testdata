package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d7c extends gm6 {
    public static final /* synthetic */ long g = b50.a.objectFieldOffset(d7c.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ int _state$volatile;
    public final Thread e = Thread.currentThread();
    public d94 f;

    public static void o(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override // defpackage.gm6
    public final boolean l() {
        return true;
    }

    @Override // defpackage.gm6
    public final void m(Throwable th) {
        while (true) {
            Unsafe unsafe = b50.a;
            long j = g;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1 || intVolatile == 2 || intVolatile == 3) {
                    return;
                }
                o(intVolatile);
                throw null;
            }
            d7c d7cVar = this;
            if (unsafe.compareAndSwapInt(d7cVar, g, intVolatile, 2)) {
                d7cVar.e.interrupt();
                unsafe.putIntVolatile(d7cVar, j, 3);
                return;
            }
            this = d7cVar;
        }
    }

    public final void n() {
        d7c d7cVar;
        while (true) {
            Unsafe unsafe = b50.a;
            long j = g;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == 0) {
                d7cVar = this;
                if (unsafe.compareAndSwapInt(d7cVar, j, intVolatile, 1)) {
                    d94 d94Var = d7cVar.f;
                    if (d94Var != null) {
                        d94Var.a();
                        return;
                    }
                    return;
                }
            } else {
                if (intVolatile != 2) {
                    if (intVolatile == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        o(intVolatile);
                        throw null;
                    }
                }
                d7cVar = this;
            }
            this = d7cVar;
        }
    }
}
