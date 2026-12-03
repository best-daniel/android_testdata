package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class aae extends oic {
    public final Object b;
    public boolean c;

    public aae(Object obj) {
        super(6);
        this.b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.c;
    }

    @Override // defpackage.oic, java.util.Iterator
    public final Object next() {
        if (this.c) {
            g8a.t();
            return null;
        }
        this.c = true;
        return this.b;
    }
}
