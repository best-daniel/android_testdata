package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d7b implements ye9 {
    public static final Object c = new Object();
    public volatile ye9 a;
    public volatile Object b;

    public static ye9 a(ye9 ye9Var) {
        if ((ye9Var instanceof d7b) || (ye9Var instanceof y94)) {
            return ye9Var;
        }
        d7b d7bVar = new d7b();
        d7bVar.b = c;
        d7bVar.a = ye9Var;
        return d7bVar;
    }

    @Override // defpackage.ze9
    public final Object get() {
        Object obj = this.b;
        if (obj != c) {
            return obj;
        }
        ye9 ye9Var = this.a;
        if (ye9Var == null) {
            return this.b;
        }
        Object obj2 = ye9Var.get();
        this.b = obj2;
        this.a = null;
        return obj2;
    }
}
