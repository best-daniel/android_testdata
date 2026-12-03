package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c5f extends tpf {
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;
    public final AtomicReferenceFieldUpdater f;
    public final AtomicReferenceFieldUpdater g;
    public final AtomicReferenceFieldUpdater h;

    public c5f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.d = atomicReferenceFieldUpdater;
        this.e = atomicReferenceFieldUpdater2;
        this.f = atomicReferenceFieldUpdater3;
        this.g = atomicReferenceFieldUpdater4;
        this.h = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.tpf
    public final void e(bef befVar, bef befVar2) {
        this.e.lazySet(befVar, befVar2);
    }

    @Override // defpackage.tpf
    public final void f(bef befVar, Thread thread) {
        this.d.lazySet(befVar, thread);
    }

    @Override // defpackage.tpf
    public final boolean g(qhf qhfVar, fye fyeVar, fye fyeVar2) {
        return mrf.d(this.g, qhfVar, fyeVar, fyeVar2);
    }

    @Override // defpackage.tpf
    public final boolean h(qhf qhfVar, Object obj, Object obj2) {
        return mrf.d(this.h, qhfVar, obj, obj2);
    }

    @Override // defpackage.tpf
    public final boolean i(qhf qhfVar, bef befVar, bef befVar2) {
        return mrf.d(this.f, qhfVar, befVar, befVar2);
    }
}
