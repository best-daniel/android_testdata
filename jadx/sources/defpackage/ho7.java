package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ho7 extends t3 {
    public final /* synthetic */ int a;
    public final go7 b;

    public /* synthetic */ ho7(go7 go7Var, int i) {
        this.a = i;
        this.b = go7Var;
    }

    @Override // defpackage.t3
    public final int a() {
        int i = this.a;
        go7 go7Var = this.b;
        switch (i) {
            case 0:
                break;
        }
        return go7Var.Y;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.a) {
            case 0:
                ((Map.Entry) obj).getClass();
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        int i = this.a;
        collection.getClass();
        switch (i) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        int i = this.a;
        go7 go7Var = this.b;
        switch (i) {
            case 0:
                go7Var.clear();
                break;
            default:
                go7Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int i = this.a;
        go7 go7Var = this.b;
        switch (i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                int iG = go7Var.g(entry.getKey());
                if (iG < 0) {
                    return false;
                }
                Object[] objArr = go7Var.b;
                objArr.getClass();
                return rg6.d(objArr[iG], entry.getValue());
            default:
                return go7Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.a) {
            case 0:
                collection.getClass();
                return this.b.e(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        int i = this.a;
        go7 go7Var = this.b;
        switch (i) {
            case 0:
                break;
        }
        return go7Var.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.a;
        go7 go7Var = this.b;
        switch (i) {
            case 0:
                return new do7(go7Var, 0);
            default:
                return new do7(go7Var, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i = this.a;
        go7 go7Var = this.b;
        switch (i) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    go7Var.c();
                    int iG = go7Var.g(entry.getKey());
                    if (iG >= 0) {
                        Object[] objArr = go7Var.b;
                        objArr.getClass();
                        if (rg6.d(objArr[iG], entry.getValue())) {
                            go7Var.l(iG);
                            return true;
                        }
                    }
                }
                return false;
            default:
                go7Var.c();
                int iG2 = go7Var.g(obj);
                if (iG2 < 0) {
                    return false;
                }
                go7Var.l(iG2);
                return true;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        int i = this.a;
        go7 go7Var = this.b;
        collection.getClass();
        switch (i) {
            case 0:
                go7Var.c();
                break;
            default:
                go7Var.c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        int i = this.a;
        go7 go7Var = this.b;
        collection.getClass();
        switch (i) {
            case 0:
                go7Var.c();
                break;
            default:
                go7Var.c();
                break;
        }
        return super.retainAll(collection);
    }
}
