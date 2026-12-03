package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f8e extends nae {
    public final f9e a;
    public final AtomicInteger b = new AtomicInteger(-2147483647);
    public volatile f7e c;

    public f8e(g8e g8eVar, f9e f9eVar, String str) {
        crf.l(f9eVar, "delegate");
        this.a = f9eVar;
    }

    @Override // defpackage.nae, defpackage.r8e
    public final o8e a(z71 z71Var, y5e y5eVar, u1e u1eVar, e2e[] e2eVarArr) {
        return this.b.get() >= 0 ? new hae(this.c, p8e.a, e2eVarArr) : this.a.a(z71Var, y5eVar, u1eVar, e2eVarArr);
    }

    @Override // defpackage.nae, defpackage.fde
    public final void b(f7e f7eVar) {
        crf.l(f7eVar, "status");
        synchronized (this) {
            try {
                AtomicInteger atomicInteger = this.b;
                if (atomicInteger.get() < 0) {
                    this.c = f7eVar;
                    atomicInteger.addAndGet(Integer.MAX_VALUE);
                    if (atomicInteger.get() != 0) {
                        return;
                    }
                    super.b(f7eVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.nae
    public final f9e d() {
        return this.a;
    }
}
