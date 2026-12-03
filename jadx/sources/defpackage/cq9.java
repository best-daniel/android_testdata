package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cq9 extends k66 {
    public static final cq9 g;
    public final transient b66 f;

    static {
        f45 f45Var = b66.b;
        g = new cq9(up9.e, h98.b);
    }

    public cq9(b66 b66Var, Comparator comparator) {
        super(comparator);
        this.f = b66Var;
    }

    @Override // defpackage.i66, defpackage.u56
    public final b66 a() {
        return this.f;
    }

    @Override // defpackage.u56
    public final int c(int i, Object[] objArr) {
        return this.f.c(i, objArr);
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        int iZ = z(obj, true);
        b66 b66Var = this.f;
        if (iZ == b66Var.size()) {
            return null;
        }
        return b66Var.get(iZ);
    }

    @Override // defpackage.u56, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (Collections.binarySearch(this.f, obj, this.d) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        if (collection instanceof aq9) {
            collection = ((aq9) collection).n();
        }
        Comparator comparator = this.d;
        if (!v0f.b(comparator, collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        oic it = iterator();
        Iterator it2 = collection.iterator();
        t2 t2Var = (t2) it;
        if (!t2Var.hasNext()) {
            return false;
        }
        Object next = it2.next();
        Object next2 = t2Var.next();
        while (true) {
            try {
                int iCompare = comparator.compare(next2, next);
                if (iCompare < 0) {
                    if (!t2Var.hasNext()) {
                        return false;
                    }
                    next2 = t2Var.next();
                } else if (iCompare == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (iCompare > 0) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return this.f.y().listIterator(0);
    }

    @Override // defpackage.i66, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        Object next;
        Object next2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (this.f.size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        Comparator comparator = this.d;
        if (!v0f.b(comparator, set)) {
            return containsAll(set);
        }
        Iterator it = set.iterator();
        try {
            oic it2 = iterator();
            do {
                t2 t2Var = (t2) it2;
                if (!t2Var.hasNext()) {
                    return true;
                }
                next = t2Var.next();
                next2 = it.next();
                if (next2 == null) {
                    return false;
                }
            } while (comparator.compare(next, next2) == 0);
            return false;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // defpackage.u56
    public final Object[] f() {
        return this.f.f();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        if (!isEmpty()) {
            return this.f.get(0);
        }
        g8a.t();
        return null;
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        int iY = y(obj, true) - 1;
        if (iY == -1) {
            return null;
        }
        return this.f.get(iY);
    }

    @Override // defpackage.u56
    public final int h() {
        return this.f.h();
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        int iZ = z(obj, false);
        b66 b66Var = this.f;
        if (iZ == b66Var.size()) {
            return null;
        }
        return b66Var.get(iZ);
    }

    @Override // defpackage.u56
    public final int i() {
        return this.f.i();
    }

    @Override // defpackage.u56
    public final boolean j() {
        return this.f.j();
    }

    @Override // defpackage.u56
    /* JADX INFO: renamed from: l */
    public final oic iterator() {
        return this.f.listIterator(0);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        if (isEmpty()) {
            g8a.t();
            return null;
        }
        b66 b66Var = this.f;
        return b66Var.get(b66Var.size() - 1);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        int iY = y(obj, false) - 1;
        if (iY == -1) {
            return null;
        }
        return this.f.get(iY);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f.size();
    }

    public final cq9 x(int i, int i2) {
        b66 b66Var = this.f;
        if (i == 0 && i2 == b66Var.size()) {
            return this;
        }
        Comparator comparator = this.d;
        return i < i2 ? new cq9(b66Var.subList(i, i2), comparator) : k66.v(comparator);
    }

    public final int y(Object obj, boolean z) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.f, obj, this.d);
        if (iBinarySearch >= 0) {
            return z ? iBinarySearch + 1 : iBinarySearch;
        }
        return ~iBinarySearch;
    }

    public final int z(Object obj, boolean z) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.f, obj, this.d);
        if (iBinarySearch >= 0) {
            return z ? iBinarySearch : iBinarySearch + 1;
        }
        return ~iBinarySearch;
    }
}
