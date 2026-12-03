package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dlb extends j4 {
    public final AtomicReference a = new AtomicReference(null);

    @Override // defpackage.j4
    public final boolean a(i4 i4Var) {
        AtomicReference atomicReference = this.a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(anf.a);
        return true;
    }

    @Override // defpackage.j4
    public final jf3[] b(i4 i4Var) {
        this.a.set(null);
        return he0.b;
    }
}
