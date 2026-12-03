package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class em9 implements AutoCloseable {
    public final h84 a;

    public em9(h84 h84Var) {
        this.a = h84Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }
}
