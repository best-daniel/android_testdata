package defpackage;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gle extends PhantomReference {
    public final Set a;

    public /* synthetic */ gle(ss2 ss2Var, ReferenceQueue referenceQueue, Set set, il4 il4Var) {
        super(ss2Var, referenceQueue);
        this.a = set;
    }
}
