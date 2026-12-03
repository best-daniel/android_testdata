package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dge extends z8e {
    public static final Object[] Y;
    public static final dge Z;
    public final transient int X;
    public final transient Object[] d;
    public final transient int e;
    public final transient Object[] f;
    public final transient int g;

    static {
        Object[] objArr = new Object[0];
        Y = objArr;
        Z = new dge(0, 0, 0, objArr, objArr);
    }

    public dge(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        this.d = objArr;
        this.e = i;
        this.f = objArr2;
        this.g = i2;
        this.X = i3;
    }

    @Override // defpackage.k1e
    public final int a(Object[] objArr) {
        Object[] objArr2 = this.d;
        int i = this.X;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.k1e
    public final int c() {
        return this.X;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        Object[] objArr = this.f;
        if (objArr.length == 0) {
            return false;
        }
        int iH = qof.h(obj.hashCode());
        while (true) {
            int i = iH & this.g;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iH = i + 1;
        }
    }

    @Override // defpackage.k1e
    public final int f() {
        return 0;
    }

    @Override // defpackage.z8e, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return h().listIterator(0);
    }

    @Override // defpackage.k1e
    public final Object[] j() {
        return this.d;
    }

    @Override // defpackage.z8e
    public final l4e n() {
        return l4e.n(this.X, this.d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.X;
    }
}
