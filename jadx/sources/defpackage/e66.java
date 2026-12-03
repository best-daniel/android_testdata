package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e66 implements Map, Serializable {
    public transient i66 a;
    public transient i66 b;
    public transient u56 c;

    public static jn a() {
        return new jn(4);
    }

    public static e66 b(Map map) {
        if ((map instanceof e66) && !(map instanceof SortedMap)) {
            e66 e66Var = (e66) map;
            if (!e66Var.g()) {
                return e66Var;
            }
        }
        Set setEntrySet = map.entrySet();
        jn jnVar = new jn(setEntrySet instanceof Collection ? setEntrySet.size() : 4);
        jnVar.C(setEntrySet);
        return jnVar.g(true);
    }

    public abstract i66 c();

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public abstract i66 d();

    public abstract u56 e();

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return saf.d(obj, this);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public i66 entrySet() {
        i66 i66Var = this.a;
        if (i66Var != null) {
            return i66Var;
        }
        i66 i66VarC = c();
        this.a = i66VarC;
        return i66VarC;
    }

    public abstract boolean g();

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public i66 keySet() {
        i66 i66Var = this.b;
        if (i66Var != null) {
            return i66Var;
        }
        i66 i66VarD = d();
        this.b = i66VarD;
        return i66VarD;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return pxe.g(entrySet());
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public u56 values() {
        u56 u56Var = this.c;
        if (u56Var != null) {
            return u56Var;
        }
        u56 u56VarE = e();
        this.c = u56VarE;
        return u56VarE;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        kcf.a(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb.append('{');
        boolean z = true;
        for (Map.Entry entry : entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }
}
