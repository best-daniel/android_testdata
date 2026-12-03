package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bgd extends udd {
    public final transient thd X;
    public final transient Object[] Y;
    public final transient int Z;

    public bgd(thd thdVar, Object[] objArr, int i) {
        super(1);
        this.X = thdVar;
        this.Y = objArr;
        this.Z = i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.X.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.a6d
    public final int i(Object[] objArr) {
        nbd nfdVar = this.g;
        if (nfdVar == null) {
            nfdVar = new nfd(this);
            this.g = nfdVar;
        }
        return nfdVar.i(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        nbd nfdVar = this.g;
        if (nfdVar == null) {
            nfdVar = new nfd(this);
            this.g = nfdVar;
        }
        return nfdVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.Z;
    }
}
