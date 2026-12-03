package androidx.compose.runtime.snapshots;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.abb;
import defpackage.cq6;
import defpackage.hbb;
import defpackage.jv2;
import defpackage.olb;
import defpackage.oq3;
import defpackage.px8;
import defpackage.qx8;
import defpackage.rlb;
import defpackage.slb;
import defpackage.tlb;
import defpackage.tmf;
import defpackage.use;
import defpackage.xbb;
import java.util.Collection;
import java.util.Iterator;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class SnapshotStateSet<T> implements Parcelable, olb, Set<T>, RandomAccess, cq6 {
    public static final Parcelable.Creator<SnapshotStateSet<Object>> CREATOR = new xbb(6);
    public tlb a;

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        int i;
        px8 px8Var;
        abb abbVarH;
        boolean zA;
        do {
            synchronized (tmf.a) {
                tlb tlbVar = this.a;
                tlbVar.getClass();
                tlb tlbVar2 = (tlb) hbb.f(tlbVar);
                i = tlbVar2.d;
                px8Var = tlbVar2.c;
            }
            px8Var.getClass();
            px8 px8VarC = px8Var.c(obj);
            if (px8VarC.equals(px8Var)) {
                return false;
            }
            tlb tlbVar3 = this.a;
            tlbVar3.getClass();
            synchronized (hbb.c) {
                abbVarH = hbb.h();
                zA = tmf.a((tlb) hbb.w(tlbVar3, this, abbVarH), i, px8VarC);
            }
            hbb.l(abbVarH, this);
        } while (!zA);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i;
        px8 px8Var;
        abb abbVarH;
        boolean zA;
        do {
            synchronized (tmf.a) {
                tlb tlbVar = this.a;
                tlbVar.getClass();
                tlb tlbVar2 = (tlb) hbb.f(tlbVar);
                i = tlbVar2.d;
                px8Var = tlbVar2.c;
            }
            px8Var.getClass();
            qx8 qx8Var = new qx8(px8Var);
            qx8Var.addAll(collection);
            px8 px8VarC = qx8Var.c();
            if (px8VarC.equals(px8Var)) {
                return false;
            }
            tlb tlbVar3 = this.a;
            tlbVar3.getClass();
            synchronized (hbb.c) {
                abbVarH = hbb.h();
                zA = tmf.a((tlb) hbb.w(tlbVar3, this, abbVarH), i, px8VarC);
            }
            hbb.l(abbVarH, this);
        } while (!zA);
        return true;
    }

    @Override // defpackage.olb
    public final rlb c() {
        return this.a;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        abb abbVarH;
        tlb tlbVar = this.a;
        tlbVar.getClass();
        synchronized (hbb.c) {
            abbVarH = hbb.h();
            tlb tlbVar2 = (tlb) hbb.w(tlbVar, this, abbVarH);
            synchronized (tmf.a) {
                tlbVar2.c = px8.d;
                tlbVar2.d++;
            }
        }
        hbb.l(abbVarH, this);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return tmf.b(this).c.contains(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return tmf.b(this).c.containsAll(collection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return tmf.b(this).c.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new slb(this, tmf.b(this).c.iterator());
    }

    @Override // defpackage.olb
    public final void l(rlb rlbVar) {
        rlbVar.b = this.a;
        this.a = (tlb) rlbVar;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        int i;
        px8 px8Var;
        abb abbVarH;
        boolean zA;
        do {
            synchronized (tmf.a) {
                tlb tlbVar = this.a;
                tlbVar.getClass();
                tlb tlbVar2 = (tlb) hbb.f(tlbVar);
                i = tlbVar2.d;
                px8Var = tlbVar2.c;
            }
            px8Var.getClass();
            px8 px8VarF = px8Var.f(obj);
            if (px8VarF.equals(px8Var)) {
                return false;
            }
            tlb tlbVar3 = this.a;
            tlbVar3.getClass();
            synchronized (hbb.c) {
                abbVarH = hbb.h();
                zA = tmf.a((tlb) hbb.w(tlbVar3, this, abbVarH), i, px8VarF);
            }
            hbb.l(abbVarH, this);
        } while (!zA);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i;
        px8 px8Var;
        abb abbVarH;
        boolean zA;
        do {
            synchronized (tmf.a) {
                tlb tlbVar = this.a;
                tlbVar.getClass();
                tlb tlbVar2 = (tlb) hbb.f(tlbVar);
                i = tlbVar2.d;
                px8Var = tlbVar2.c;
            }
            px8Var.getClass();
            qx8 qx8Var = new qx8(px8Var);
            qx8Var.removeAll(collection);
            px8 px8VarC = qx8Var.c();
            if (px8VarC.equals(px8Var)) {
                return false;
            }
            tlb tlbVar3 = this.a;
            tlbVar3.getClass();
            synchronized (hbb.c) {
                abbVarH = hbb.h();
                zA = tmf.a((tlb) hbb.w(tlbVar3, this, abbVarH), i, px8VarC);
            }
            hbb.l(abbVarH, this);
        } while (!zA);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i;
        px8 px8Var;
        boolean zRetainAll;
        abb abbVarH;
        boolean zA;
        do {
            synchronized (tmf.a) {
                tlb tlbVar = this.a;
                tlbVar.getClass();
                tlb tlbVar2 = (tlb) hbb.f(tlbVar);
                i = tlbVar2.d;
                px8Var = tlbVar2.c;
            }
            if (px8Var == null) {
                oq3.j("No set to mutate");
                return false;
            }
            qx8 qx8Var = new qx8(px8Var);
            zRetainAll = qx8Var.retainAll(jv2.A0(collection));
            px8 px8VarC = qx8Var.c();
            if (px8VarC.equals(px8Var)) {
                break;
            }
            tlb tlbVar3 = this.a;
            tlbVar3.getClass();
            synchronized (hbb.c) {
                abbVarH = hbb.h();
                zA = tmf.a((tlb) hbb.w(tlbVar3, this, abbVarH), i, px8VarC);
            }
            hbb.l(abbVarH, this);
        } while (!zA);
        return zRetainAll;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return tmf.b(this).c.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return use.k(this);
    }

    public final String toString() {
        tlb tlbVar = this.a;
        tlbVar.getClass();
        return "SnapshotStateSet(value=" + ((tlb) hbb.f(tlbVar)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        px8 px8Var = tmf.b(this).c;
        parcel.writeInt(size());
        Iterator it = px8Var.iterator();
        if (it.hasNext()) {
            parcel.writeValue(it.next());
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return use.l(this, objArr);
    }
}
