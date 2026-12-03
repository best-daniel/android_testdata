package androidx.compose.runtime.snapshots;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.abb;
import defpackage.d91;
import defpackage.dab;
import defpackage.fqb;
import defpackage.h69;
import defpackage.hbb;
import defpackage.kg5;
import defpackage.klb;
import defpackage.olb;
import defpackage.omf;
import defpackage.rg6;
import defpackage.rlb;
import defpackage.tx8;
import defpackage.u3;
import defpackage.use;
import defpackage.v3;
import defpackage.wn5;
import defpackage.xbb;
import defpackage.zp6;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class SnapshotStateList<T> implements Parcelable, olb, List<T>, RandomAccess, zp6 {
    public static final Parcelable.Creator<SnapshotStateList<Object>> CREATOR = new xbb(0);
    public klb a;

    public SnapshotStateList(v3 v3Var) {
        abb abbVarH = hbb.h();
        klb klbVar = new klb(abbVarH.g(), v3Var);
        if (!(abbVarH instanceof kg5)) {
            klbVar.b = new klb(1L, v3Var);
        }
        this.a = klbVar;
    }

    public final void a(int i, int i2) {
        int i3;
        v3 v3Var;
        abb abbVarH;
        boolean zA;
        do {
            synchronized (omf.a) {
                klb klbVar = this.a;
                klbVar.getClass();
                klb klbVar2 = (klb) hbb.f(klbVar);
                i3 = klbVar2.d;
                v3Var = klbVar2.c;
            }
            v3Var.getClass();
            tx8 tx8VarI = v3Var.i();
            tx8VarI.subList(i, i2).clear();
            v3 v3VarF = tx8VarI.f();
            if (rg6.d(v3VarF, v3Var)) {
                return;
            }
            klb klbVar3 = this.a;
            klbVar3.getClass();
            synchronized (hbb.c) {
                abbVarH = hbb.h();
                zA = omf.a((klb) hbb.w(klbVar3, this, abbVarH), i3, v3VarF, true);
            }
            hbb.l(abbVarH, this);
        } while (!zA);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i;
        v3 v3Var;
        abb abbVarH;
        boolean zA;
        do {
            synchronized (omf.a) {
                klb klbVar = this.a;
                klbVar.getClass();
                klb klbVar2 = (klb) hbb.f(klbVar);
                i = klbVar2.d;
                v3Var = klbVar2.c;
            }
            v3Var.getClass();
            v3 v3VarF = v3Var.f(obj);
            if (v3VarF.equals(v3Var)) {
                return false;
            }
            klb klbVar3 = this.a;
            klbVar3.getClass();
            synchronized (hbb.c) {
                abbVarH = hbb.h();
                zA = omf.a((klb) hbb.w(klbVar3, this, abbVarH), i, v3VarF, true);
            }
            hbb.l(abbVarH, this);
        } while (!zA);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i;
        v3 v3Var;
        abb abbVarH;
        boolean zA;
        do {
            synchronized (omf.a) {
                klb klbVar = this.a;
                klbVar.getClass();
                klb klbVar2 = (klb) hbb.f(klbVar);
                i = klbVar2.d;
                v3Var = klbVar2.c;
            }
            v3Var.getClass();
            v3 v3VarH = v3Var.h(collection);
            if (rg6.d(v3VarH, v3Var)) {
                return false;
            }
            klb klbVar3 = this.a;
            klbVar3.getClass();
            synchronized (hbb.c) {
                abbVarH = hbb.h();
                zA = omf.a((klb) hbb.w(klbVar3, this, abbVarH), i, v3VarH, true);
            }
            hbb.l(abbVarH, this);
        } while (!zA);
        return true;
    }

    @Override // defpackage.olb
    public final rlb c() {
        return this.a;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        abb abbVarH;
        klb klbVar = this.a;
        klbVar.getClass();
        synchronized (hbb.c) {
            abbVarH = hbb.h();
            klb klbVar2 = (klb) hbb.w(klbVar, this, abbVarH);
            synchronized (omf.a) {
                klbVar2.c = dab.b;
                klbVar2.d++;
                klbVar2.e++;
            }
        }
        hbb.l(abbVarH, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return omf.c(this).c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return omf.c(this).c.containsAll(collection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return omf.c(this).c.get(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return omf.c(this).c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return omf.c(this).c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // defpackage.olb
    public final void l(rlb rlbVar) {
        rlbVar.b = this.a;
        this.a = (klb) rlbVar;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return omf.c(this).c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new wn5(this, 0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i;
        v3 v3Var;
        abb abbVarH;
        boolean zA;
        do {
            synchronized (omf.a) {
                klb klbVar = this.a;
                klbVar.getClass();
                klb klbVar2 = (klb) hbb.f(klbVar);
                i = klbVar2.d;
                v3Var = klbVar2.c;
            }
            v3Var.getClass();
            int iIndexOf = v3Var.indexOf(obj);
            v3 v3VarN = iIndexOf != -1 ? v3Var.n(iIndexOf) : v3Var;
            if (v3VarN.equals(v3Var)) {
                return false;
            }
            klb klbVar3 = this.a;
            klbVar3.getClass();
            synchronized (hbb.c) {
                abbVarH = hbb.h();
                zA = omf.a((klb) hbb.w(klbVar3, this, abbVarH), i, v3VarN, true);
            }
            hbb.l(abbVarH, this);
        } while (!zA);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i;
        v3 v3Var;
        abb abbVarH;
        boolean zA;
        do {
            synchronized (omf.a) {
                klb klbVar = this.a;
                klbVar.getClass();
                klb klbVar2 = (klb) hbb.f(klbVar);
                i = klbVar2.d;
                v3Var = klbVar2.c;
            }
            v3Var.getClass();
            v3 v3VarL = v3Var.l(new u3(0, collection));
            if (rg6.d(v3VarL, v3Var)) {
                return false;
            }
            klb klbVar3 = this.a;
            klbVar3.getClass();
            synchronized (hbb.c) {
                abbVarH = hbb.h();
                zA = omf.a((klb) hbb.w(klbVar3, this, abbVarH), i, v3VarL, true);
            }
            hbb.l(abbVarH, this);
        } while (!zA);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return omf.h(this, new u3(2, collection));
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        int i2;
        v3 v3Var;
        abb abbVarH;
        boolean zA;
        Object obj2 = get(i);
        do {
            synchronized (omf.a) {
                klb klbVar = this.a;
                klbVar.getClass();
                klb klbVar2 = (klb) hbb.f(klbVar);
                i2 = klbVar2.d;
                v3Var = klbVar2.c;
            }
            v3Var.getClass();
            v3 v3VarO = v3Var.o(i, obj);
            if (v3VarO.equals(v3Var)) {
                break;
            }
            klb klbVar3 = this.a;
            klbVar3.getClass();
            synchronized (hbb.c) {
                abbVarH = hbb.h();
                zA = omf.a((klb) hbb.w(klbVar3, this, abbVarH), i2, v3VarO, false);
            }
            hbb.l(abbVarH, this);
        } while (!zA);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return omf.c(this).c.a();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (!(i >= 0 && i <= i2 && i2 <= size())) {
            h69.a("fromIndex or toIndex are out of bounds");
        }
        return new fqb(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return use.k(this);
    }

    public final String toString() {
        klb klbVar = this.a;
        klbVar.getClass();
        return "SnapshotStateList(value=" + ((klb) hbb.f(klbVar)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        v3 v3Var = omf.c(this).c;
        int iA = v3Var.a();
        parcel.writeInt(iA);
        for (int i2 = 0; i2 < iA; i2++) {
            parcel.writeValue(v3Var.get(i2));
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return use.l(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new wn5(this, i);
    }

    public SnapshotStateList() {
        this(dab.b);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int i2;
        v3 v3Var;
        abb abbVarH;
        boolean zA;
        do {
            synchronized (omf.a) {
                klb klbVar = this.a;
                klbVar.getClass();
                klb klbVar2 = (klb) hbb.f(klbVar);
                i2 = klbVar2.d;
                v3Var = klbVar2.c;
            }
            v3Var.getClass();
            v3 v3VarC = v3Var.c(i, obj);
            if (v3VarC.equals(v3Var)) {
                return;
            }
            klb klbVar3 = this.a;
            klbVar3.getClass();
            synchronized (hbb.c) {
                abbVarH = hbb.h();
                zA = omf.a((klb) hbb.w(klbVar3, this, abbVarH), i2, v3VarC, true);
            }
            hbb.l(abbVarH, this);
        } while (!zA);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return omf.h(this, new d91(i, collection, 7));
    }

    @Override // java.util.List
    public final Object remove(int i) {
        int i2;
        v3 v3Var;
        abb abbVarH;
        boolean zA;
        Object obj = get(i);
        do {
            synchronized (omf.a) {
                klb klbVar = this.a;
                klbVar.getClass();
                klb klbVar2 = (klb) hbb.f(klbVar);
                i2 = klbVar2.d;
                v3Var = klbVar2.c;
            }
            v3Var.getClass();
            v3 v3VarN = v3Var.n(i);
            if (v3VarN.equals(v3Var)) {
                break;
            }
            klb klbVar3 = this.a;
            klbVar3.getClass();
            synchronized (hbb.c) {
                abbVarH = hbb.h();
                zA = omf.a((klb) hbb.w(klbVar3, this, abbVarH), i2, v3VarN, true);
            }
            hbb.l(abbVarH, this);
        } while (!zA);
        return obj;
    }
}
