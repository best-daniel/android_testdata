package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fqb implements List, zp6 {
    public final SnapshotStateList a;
    public final int b;
    public int c;
    public int d;

    public fqb(SnapshotStateList snapshotStateList, int i, int i2) {
        this.a = snapshotStateList;
        this.b = i;
        this.c = omf.d(snapshotStateList);
        this.d = i2 - i;
    }

    public final void a() {
        if (omf.d(this.a) == this.c) {
            return;
        }
        oq3.e();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        a();
        int i = this.b + this.d;
        SnapshotStateList snapshotStateList = this.a;
        snapshotStateList.add(i, obj);
        this.d++;
        this.c = omf.d(snapshotStateList);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        a();
        int i2 = i + this.b;
        SnapshotStateList snapshotStateList = this.a;
        boolean zAddAll = snapshotStateList.addAll(i2, collection);
        if (zAddAll) {
            this.d = collection.size() + this.d;
            this.c = omf.d(snapshotStateList);
        }
        return zAddAll;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        if (this.d > 0) {
            a();
            int i = this.d;
            int i2 = this.b;
            SnapshotStateList snapshotStateList = this.a;
            snapshotStateList.a(i2, i + i2);
            this.d = 0;
            this.c = omf.d(snapshotStateList);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        a();
        omf.k(i, this.d);
        return this.a.get(this.b + i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        a();
        int i = this.d;
        int i2 = this.b;
        Iterator it = pj1.m(i2, i + i2).iterator();
        while (((ra6) it).d) {
            int iNextInt = ((xp1) it).nextInt();
            if (rg6.d(obj, this.a.get(iNextInt))) {
                return iNextInt - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.d == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        a();
        int i = this.d;
        int i2 = this.b;
        for (int i3 = (i + i2) - 1; i3 >= i2; i3--) {
            if (rg6.d(obj, this.a.get(i3))) {
                return i3 - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        a();
        mo9 mo9Var = new mo9();
        mo9Var.a = i - 1;
        return new iw9(mo9Var, this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        a();
        int i2 = this.b + i;
        SnapshotStateList snapshotStateList = this.a;
        Object objRemove = snapshotStateList.remove(i2);
        this.d--;
        this.c = omf.d(snapshotStateList);
        return objRemove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i;
        v3 v3Var;
        abb abbVarH;
        boolean zA;
        a();
        SnapshotStateList snapshotStateList = this.a;
        int i2 = this.b;
        int i3 = this.d + i2;
        int size = snapshotStateList.size();
        do {
            synchronized (omf.a) {
                klb klbVar = snapshotStateList.a;
                klbVar.getClass();
                klb klbVar2 = (klb) hbb.f(klbVar);
                i = klbVar2.d;
                v3Var = klbVar2.c;
            }
            v3Var.getClass();
            tx8 tx8VarI = v3Var.i();
            tx8VarI.subList(i2, i3).retainAll(collection);
            v3 v3VarF = tx8VarI.f();
            if (rg6.d(v3VarF, v3Var)) {
                break;
            }
            klb klbVar3 = snapshotStateList.a;
            klbVar3.getClass();
            synchronized (hbb.c) {
                abbVarH = hbb.h();
                zA = omf.a((klb) hbb.w(klbVar3, snapshotStateList, abbVarH), i, v3VarF, true);
            }
            hbb.l(abbVarH, snapshotStateList);
        } while (!zA);
        int size2 = size - snapshotStateList.size();
        if (size2 > 0) {
            this.c = omf.d(this.a);
            this.d -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        omf.k(i, this.d);
        a();
        int i2 = i + this.b;
        SnapshotStateList snapshotStateList = this.a;
        Object obj2 = snapshotStateList.set(i2, obj);
        this.c = omf.d(snapshotStateList);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.d;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (i < 0 || i > i2 || i2 > this.d) {
            h69.a("fromIndex or toIndex are out of bounds");
        }
        a();
        int i3 = this.b;
        return new fqb(this.a, i + i3, i2 + i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return use.k(this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return use.l(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        a();
        int i2 = this.b + i;
        SnapshotStateList snapshotStateList = this.a;
        snapshotStateList.add(i2, obj);
        this.d++;
        this.c = omf.d(snapshotStateList);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.d, collection);
    }
}
