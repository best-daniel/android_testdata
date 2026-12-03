package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g6d implements i6d {
    public static final Object c = new Object();
    public volatile i6d a;
    public volatile Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public static g6d b(h6d h6dVar) {
        if (h6dVar instanceof g6d) {
            return (g6d) h6dVar;
        }
        g6d g6dVar = new g6d();
        g6dVar.b = c;
        g6dVar.a = h6dVar;
        return g6dVar;
    }

    @Override // defpackage.k6d
    public final Object a() {
        Object obj = this.b;
        Object obj2 = c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                Object obj3 = this.b;
                if (obj3 != obj2) {
                    return obj3;
                }
                Object objA = this.a.a();
                Object obj4 = this.b;
                if (obj4 != obj2 && obj4 != objA) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + objA + ". This is likely due to a circular dependency.");
                }
                this.b = objA;
                this.a = null;
                return objA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
