package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h08 {
    public static final ArrayDeque b = new ArrayDeque(0);
    public Object a;

    public static h08 a(Object obj) {
        h08 h08Var;
        ArrayDeque arrayDeque = b;
        synchronized (arrayDeque) {
            h08Var = (h08) arrayDeque.poll();
        }
        if (h08Var == null) {
            h08Var = new h08();
        }
        h08Var.a = obj;
        return h08Var;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof h08) && this.a.equals(((h08) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
