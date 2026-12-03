package defpackage;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class g3 extends AbstractMap {
    public final /* synthetic */ int a;
    public transient AbstractSet b;
    public transient AbstractCollection c;
    public final transient Map d;
    public final /* synthetic */ Serializable e;

    public /* synthetic */ g3(Serializable serializable, Map map, int i) {
        this.a = i;
        this.e = serializable;
        this.d = map;
    }

    public v56 a(Map.Entry entry) {
        Object key = entry.getKey();
        c3 c3Var = (c3) this.e;
        List list = (List) ((Collection) entry.getValue());
        return new v56(key, list instanceof RandomAccess ? new k3(c3Var, key, list, null) : new o3(c3Var, key, list, (o3) null));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        int i = this.a;
        Map map = this.d;
        Serializable serializable = this.e;
        switch (i) {
            case 0:
                c3 c3Var = (c3) serializable;
                if (map != c3Var.d) {
                    f3 f3Var = new f3(this);
                    while (f3Var.hasNext()) {
                        f3Var.next();
                        f3Var.remove();
                    }
                } else {
                    c3Var.d();
                }
                break;
            default:
                r0e r0eVar = (r0e) serializable;
                if (((px2) map) != r0eVar.c) {
                    f3 f3Var2 = new f3(this, (byte) 0);
                    while (f3Var2.hasNext()) {
                        f3Var2.next();
                        f3Var2.remove();
                    }
                } else {
                    px2 px2Var = r0eVar.c;
                    Iterator it = px2Var.values().iterator();
                    while (it.hasNext()) {
                        ((Collection) it.next()).clear();
                    }
                    px2Var.clear();
                }
                break;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        int i = this.a;
        Map map = this.d;
        switch (i) {
            case 0:
                map.getClass();
                try {
                    return map.containsKey(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            default:
                try {
                    return ((px2) map).containsKey(obj);
                } catch (ClassCastException | NullPointerException unused2) {
                    return false;
                }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                e3 e3Var = (e3) this.b;
                if (e3Var != null) {
                    return e3Var;
                }
                e3 e3Var2 = new e3(this);
                this.b = e3Var2;
                return e3Var2;
            default:
                qqd qqdVar = (qqd) this.b;
                if (qqdVar != null) {
                    return qqdVar;
                }
                qqd qqdVar2 = new qqd(this);
                this.b = qqdVar2;
                return qqdVar2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        int i = this.a;
        Map map = this.d;
        switch (i) {
            case 0:
                return this == obj || map.equals(obj);
            default:
                return this == obj || ((px2) map).equals(obj);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Object obj3;
        int i = this.a;
        Serializable serializable = this.e;
        Map map = this.d;
        switch (i) {
            case 0:
                map.getClass();
                try {
                    obj2 = map.get(obj);
                    break;
                } catch (ClassCastException | NullPointerException unused) {
                    obj2 = null;
                }
                Collection collection = (Collection) obj2;
                if (collection == null) {
                    return null;
                }
                c3 c3Var = (c3) serializable;
                List list = (List) collection;
                return list instanceof RandomAccess ? new k3(c3Var, obj, list, null) : new o3(c3Var, obj, list, (o3) null);
            default:
                try {
                    obj3 = ((px2) map).get(obj);
                    break;
                } catch (ClassCastException | NullPointerException unused2) {
                    obj3 = null;
                }
                Collection collection2 = (Collection) obj3;
                if (collection2 == null) {
                    return null;
                }
                r0e r0eVar = (r0e) serializable;
                List list2 = (List) collection2;
                return list2 instanceof RandomAccess ? new gud(r0eVar, obj, list2, null) : new o3(r0eVar, obj, list2, (o3) null);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i = this.a;
        Map map = this.d;
        switch (i) {
            case 0:
                return map.hashCode();
            default:
                return ((px2) map).hashCode();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        int i = this.a;
        Serializable serializable = this.e;
        switch (i) {
            case 0:
                c3 c3Var = (c3) serializable;
                Set set = c3Var.a;
                if (set != null) {
                    return set;
                }
                Set setC = c3Var.c();
                c3Var.a = setC;
                return setC;
            default:
                return ((r0e) serializable).b();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        int i = this.a;
        Map map = this.d;
        switch (i) {
            case 0:
                c3 c3Var = (c3) this.e;
                Collection collection = (Collection) map.remove(obj);
                if (collection == null) {
                    return null;
                }
                Collection collectionE = c3Var.e();
                collectionE.addAll(collection);
                c3Var.e -= collection.size();
                collection.clear();
                return collectionE;
            default:
                Collection collection2 = (Collection) ((px2) map).remove(obj);
                if (collection2 == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(3);
                arrayList.addAll(collection2);
                collection2.size();
                collection2.clear();
                return arrayList;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        int i = this.a;
        Map map = this.d;
        switch (i) {
            case 0:
                return map.size();
            default:
                return ((px2) map).size();
        }
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        int i = this.a;
        Map map = this.d;
        switch (i) {
            case 0:
                return map.toString();
            default:
                return ((px2) map).toString();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        switch (this.a) {
            case 0:
                q3 q3Var = (q3) this.c;
                if (q3Var != null) {
                    return q3Var;
                }
                q3 q3Var2 = new q3(this, 2);
                this.c = q3Var2;
                return q3Var2;
            default:
                q3 q3Var3 = (q3) this.c;
                if (q3Var3 != null) {
                    return q3Var3;
                }
                q3 q3Var4 = new q3(this, 4);
                this.c = q3Var4;
                return q3Var4;
        }
    }
}
