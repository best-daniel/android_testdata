package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d4 extends imc {
    public final AtomicReferenceFieldUpdater e;
    public final AtomicReferenceFieldUpdater f;
    public final AtomicReferenceFieldUpdater g;
    public final AtomicReferenceFieldUpdater h;
    public final AtomicReferenceFieldUpdater i;

    public d4(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.e = atomicReferenceFieldUpdater;
        this.f = atomicReferenceFieldUpdater2;
        this.g = atomicReferenceFieldUpdater3;
        this.h = atomicReferenceFieldUpdater4;
        this.i = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.imc
    public final boolean g(g4 g4Var, c4 c4Var, c4 c4Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.h;
            if (atomicReferenceFieldUpdater.compareAndSet(g4Var, c4Var, c4Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(g4Var) == c4Var);
        return false;
    }

    @Override // defpackage.imc
    public final boolean h(g4 g4Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.i;
            if (atomicReferenceFieldUpdater.compareAndSet(g4Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(g4Var) == obj);
        return false;
    }

    @Override // defpackage.imc
    public final boolean i(g4 g4Var, f4 f4Var, f4 f4Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.g;
            if (atomicReferenceFieldUpdater.compareAndSet(g4Var, f4Var, f4Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(g4Var) == f4Var);
        return false;
    }

    @Override // defpackage.imc
    public final void q(f4 f4Var, f4 f4Var2) {
        this.f.lazySet(f4Var, f4Var2);
    }

    @Override // defpackage.imc
    public final void r(f4 f4Var, Thread thread) {
        this.e.lazySet(f4Var, thread);
    }
}
