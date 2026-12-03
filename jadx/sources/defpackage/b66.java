package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b66 extends u56 implements List, RandomAccess {
    public static final f45 b = new f45(up9.e, 0);

    public static up9 n(int i, Object[] objArr) {
        return i == 0 ? up9.e : new up9(i, objArr);
    }

    public static x56 o() {
        return new x56(4);
    }

    public static x56 p(int i) {
        kcf.a(i, "expectedSize");
        return new x56(i);
    }

    public static b66 q(Collection collection) {
        if (!(collection instanceof u56)) {
            Object[] array = collection.toArray();
            hmf.c(array.length, array);
            return n(array.length, array);
        }
        b66 b66VarA = ((u56) collection).a();
        if (!b66VarA.j()) {
            return b66VarA;
        }
        Object[] array2 = b66VarA.toArray(u56.a);
        return n(array2.length, array2);
    }

    public static up9 r(Object[] objArr) {
        if (objArr.length == 0) {
            return up9.e;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        hmf.c(objArr2.length, objArr2);
        return n(objArr2.length, objArr2);
    }

    public static up9 t(Long l, Long l2, Long l3, Long l4, Long l5) {
        Object[] objArr = {l, l2, l3, l4, l5};
        hmf.c(5, objArr);
        return n(5, objArr);
    }

    public static up9 u(Object obj) {
        Object[] objArr = {obj};
        hmf.c(1, objArr);
        return n(1, objArr);
    }

    public static up9 v(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        hmf.c(2, objArr);
        return n(2, objArr);
    }

    public static up9 w(Object obj, Object obj2, Object obj3) {
        Object[] objArr = {obj, obj2, obj3};
        hmf.c(3, objArr);
        return n(3, objArr);
    }

    public static up9 x(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object... objArr) {
        crf.c("the total number of elements must fit in an int", objArr.length <= 2147483635);
        int length = objArr.length + 12;
        Object[] objArr2 = new Object[length];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        objArr2[6] = obj7;
        objArr2[7] = obj8;
        objArr2[8] = obj9;
        objArr2[9] = obj10;
        objArr2[10] = obj11;
        objArr2[11] = obj12;
        System.arraycopy(objArr, 0, objArr2, 12, objArr.length);
        hmf.c(length, objArr2);
        return n(length, objArr2);
    }

    public static up9 z(Iterable iterable, Comparator comparator) {
        comparator.getClass();
        Object[] array = (iterable instanceof Collection ? (Collection) iterable : q8f.s(iterable.iterator())).toArray();
        hmf.c(array.length, array);
        Arrays.sort(array, comparator);
        return n(array.length, array);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public b66 subList(int i, int i2) {
        crf.n(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        return i3 == 0 ? up9.e : new z56(this, i, i3);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.u56
    public int c(int i, Object[] objArr) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // defpackage.u56, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = size();
                if (size == list.size()) {
                    if (!(list instanceof RandomAccess)) {
                        Iterator it = iterator();
                        Iterator it2 = list.iterator();
                        while (it.hasNext()) {
                            if (it2.hasNext() && jmf.a(it.next(), it2.next())) {
                            }
                        }
                        return !it2.hasNext();
                    }
                    for (int i = 0; i < size; i++) {
                        if (jmf.a(get(i), list.get(i))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~(get(i2).hashCode() + (i * 31)));
        }
        return i;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (obj.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // defpackage.u56, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // defpackage.u56
    /* JADX INFO: renamed from: l */
    public final oic iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final f45 listIterator(int i) {
        crf.m(i, size());
        return isEmpty() ? b : new f45(this, i);
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    public b66 y() {
        return size() <= 1 ? this : new y56(this);
    }

    @Override // defpackage.u56
    public final b66 a() {
        return this;
    }
}
