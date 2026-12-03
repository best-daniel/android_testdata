package defpackage;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f6d extends a6d implements Set {
    public static final Object[] Z;
    public static final f6d y1;
    public final transient Object[] X;
    public final transient Object[] Y;
    public transient e6d g;

    static {
        Object[] objArr = new Object[0];
        Z = objArr;
        y1 = new f6d(objArr, objArr);
    }

    public f6d(Object[] objArr, Object[] objArr2) {
        super(0);
        this.X = objArr;
        this.Y = objArr2;
    }

    @Override // defpackage.a6d
    public final int a(Object[] objArr) {
        System.arraycopy(this.X, 0, objArr, 0, 0);
        return 0;
    }

    @Override // defpackage.a6d
    public final int c() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                return set.size() == 0 && containsAll(set);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // defpackage.a6d
    public final int f() {
        return 0;
    }

    @Override // defpackage.a6d
    public final Object[] h() {
        return this.X;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        e6d e6dVar = this.g;
        if (e6dVar == null) {
            b6d b6dVar = d6d.g;
            e6dVar = e6d.Y;
            this.g = e6dVar;
        }
        return e6dVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 0;
    }
}
