package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class eh6 extends gm6 {
    public static final /* synthetic */ long f = b50.a.objectFieldOffset(eh6.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile;
    public final Function1 e;

    public eh6(Function1 function1) {
        this.e = function1;
    }

    @Override // defpackage.gm6
    public final boolean l() {
        return true;
    }

    @Override // defpackage.gm6
    public final void m(Throwable th) {
        if (b50.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
