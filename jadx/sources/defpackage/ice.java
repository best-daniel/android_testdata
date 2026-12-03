package defpackage;

import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ice extends a9e implements NavigableSet, Iterable {
    public final transient Comparator Y;
    public transient ice Z;

    public ice(Comparator comparator) {
        super(4);
        this.Y = comparator;
    }

    public static qke y(Comparator comparator) {
        if (vge.b == comparator) {
            return qke.z1;
        }
        v2e v2eVar = n6e.g;
        return new qke(kje.Z, comparator);
    }

    public final void addFirst(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final void addLast(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return this.Y;
    }

    @Override // java.util.SortedSet
    public abstract Object first();

    public final Object getFirst() {
        return first();
    }

    public final Object getLast() {
        return last();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        obj.getClass();
        qke qkeVar = (qke) this;
        return qkeVar.B(0, qkeVar.z(obj, false));
    }

    @Override // java.util.SortedSet
    public abstract Object last();

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    public final Object removeFirst() {
        throw new UnsupportedOperationException();
    }

    public final Object removeLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final /* bridge */ /* synthetic */ SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        obj.getClass();
        qke qkeVar = (qke) this;
        return qkeVar.B(qkeVar.A(obj, true), qkeVar.y1.size());
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final ice descendingSet() {
        ice iceVarY = this.Z;
        if (iceVarY == null) {
            qke qkeVar = (qke) this;
            Comparator comparatorReverseOrder = Collections.reverseOrder(qkeVar.Y);
            iceVarY = qkeVar.isEmpty() ? y(comparatorReverseOrder) : new qke(qkeVar.y1.s(), comparatorReverseOrder);
            this.Z = iceVarY;
            iceVarY.Z = this;
        }
        return iceVarY;
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final qke subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.Y.compare(obj, obj2) > 0) {
            g8a.b();
            return null;
        }
        qke qkeVar = (qke) this;
        qke qkeVarB = qkeVar.B(qkeVar.A(obj, z), qkeVar.y1.size());
        return qkeVarB.B(0, qkeVarB.z(obj2, z2));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        qke qkeVar = (qke) this;
        return qkeVar.B(0, qkeVar.z(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        qke qkeVar = (qke) this;
        return qkeVar.B(qkeVar.A(obj, z), qkeVar.y1.size());
    }
}
