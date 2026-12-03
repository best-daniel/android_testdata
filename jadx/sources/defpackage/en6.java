package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class en6 extends sn6 implements Iterable {
    public final ArrayList a = new ArrayList();

    @Override // defpackage.sn6
    public final long a() {
        return f().a();
    }

    @Override // defpackage.sn6
    public final String c() {
        return f().c();
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof en6) && ((en6) obj).a.equals(this.a);
        }
        return true;
    }

    public final sn6 f() {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        if (size == 1) {
            return (sn6) arrayList.get(0);
        }
        oq3.j(oe9.j(size, "Array must have size 1, but has size "));
        return null;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.a.iterator();
    }
}
