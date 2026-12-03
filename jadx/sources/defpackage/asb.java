package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class asb implements yrb {
    public static final ag0 d = new ag0(6);
    public final Object a = new Object();
    public volatile yrb b;
    public Object c;

    public asb(yrb yrbVar) {
        this.b = yrbVar;
    }

    @Override // defpackage.yrb
    public final Object get() {
        yrb yrbVar = this.b;
        ag0 ag0Var = d;
        if (yrbVar != ag0Var) {
            synchronized (this.a) {
                try {
                    if (this.b != ag0Var) {
                        Object obj = this.b.get();
                        this.c = obj;
                        this.b = ag0Var;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.c;
    }

    public final String toString() {
        Object obj = this.b;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == d) {
            obj = "<supplier that returned " + this.c + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
