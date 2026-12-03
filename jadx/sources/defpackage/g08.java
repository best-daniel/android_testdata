package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g08 extends s61 {
    @Override // defpackage.s61
    public final void f(Object obj, Object obj2) {
        h08 h08Var = (h08) obj;
        h08Var.getClass();
        ArrayDeque arrayDeque = h08.b;
        synchronized (arrayDeque) {
            arrayDeque.offer(h08Var);
        }
    }
}
