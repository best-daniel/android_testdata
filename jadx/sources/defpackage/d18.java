package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d18 extends o2 implements Runnable {
    public final Runnable X;

    public d18(Runnable runnable) {
        runnable.getClass();
        this.X = runnable;
    }

    @Override // defpackage.s2
    public final String k() {
        return "task=[" + this.X + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.X.run();
        } catch (Throwable th) {
            n(th);
            throw th;
        }
    }
}
