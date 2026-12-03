package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hb extends WeakReference {
    public final rq6 a;
    public final boolean b;
    public fu9 c;

    public hb(rq6 rq6Var, sp4 sp4Var, ReferenceQueue referenceQueue) {
        super(sp4Var, referenceQueue);
        arf.c(rq6Var, "Argument must not be null");
        this.a = rq6Var;
        boolean z = sp4Var.a;
        this.c = null;
        this.b = z;
    }
}
