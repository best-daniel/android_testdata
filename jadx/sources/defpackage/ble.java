package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ble extends a9e {
    public final transient Object Y;

    public ble(Object obj) {
        super(4);
        this.Y = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.Y.equals(obj);
    }

    @Override // defpackage.a9e, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.Y.hashCode();
    }

    @Override // defpackage.a6d
    public final int i(Object[] objArr) {
        objArr[0] = this.Y;
        return 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new tde(this.Y);
    }

    @Override // defpackage.a6d
    public final oic p() {
        return new tde(this.Y);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return oe9.m("[", this.Y.toString(), "]");
    }

    @Override // defpackage.a9e
    public final n6e u() {
        Object[] objArr = {this.Y};
        for (int i = 0; i < 1; i++) {
            v2e v2eVar = n6e.g;
            if (objArr[i] == null) {
                s16.u(oe9.j(i, "at index "));
                return null;
            }
        }
        return n6e.u(1, objArr);
    }
}
