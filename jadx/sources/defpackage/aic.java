package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class aic extends oh3 {
    public static final aic c = new aic();

    @Override // defpackage.oh3
    public final void f(lh3 lh3Var, Runnable runnable) {
        x4d x4dVar = (x4d) lh3Var.get(x4d.c);
        if (x4dVar != null) {
            x4dVar.b = true;
        } else {
            g8a.r("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
    }

    @Override // defpackage.oh3
    public final oh3 t(int i) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // defpackage.oh3
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
