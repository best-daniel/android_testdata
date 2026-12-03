package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h61 extends q40 {
    public int g;

    @Override // defpackage.t6b, java.util.Map
    public final void clear() {
        this.g = 0;
        super.clear();
    }

    @Override // defpackage.t6b
    public final void g(q40 q40Var) {
        this.g = 0;
        super.g(q40Var);
    }

    @Override // defpackage.t6b
    public final Object h(int i) {
        this.g = 0;
        return super.h(i);
    }

    @Override // defpackage.t6b, java.util.Map
    public final int hashCode() {
        int i = this.g;
        if (i != 0) {
            return i;
        }
        int iHashCode = super.hashCode();
        this.g = iHashCode;
        return iHashCode;
    }

    @Override // defpackage.t6b
    public final Object i(int i, Object obj) {
        this.g = 0;
        return super.i(i, obj);
    }

    @Override // defpackage.t6b, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.g = 0;
        return super.put(obj, obj2);
    }
}
