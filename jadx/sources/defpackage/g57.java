package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g57 extends AbstractSet {
    public final /* synthetic */ int a;
    public final /* synthetic */ i57 b;

    public /* synthetic */ g57(i57 i57Var, int i) {
        this.a = i;
        this.b = i57Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        int i = this.a;
        i57 i57Var = this.b;
        switch (i) {
            case 0:
                i57Var.clear();
                break;
            default:
                i57Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        h57 h57VarA;
        Object obj2;
        Object value;
        int i = this.a;
        i57 i57Var = this.b;
        switch (i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                h57 h57Var = null;
                if (key != null) {
                    try {
                        h57VarA = i57Var.a(key, false);
                    } catch (ClassCastException unused) {
                        h57VarA = null;
                    }
                    break;
                } else {
                    h57VarA = null;
                }
                if (h57VarA != null && ((obj2 = h57VarA.X) == (value = entry.getValue()) || (obj2 != null && obj2.equals(value)))) {
                    h57Var = h57VarA;
                }
                return h57Var != null;
            default:
                return i57Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.a;
        i57 i57Var = this.b;
        switch (i) {
            case 0:
                return new f57(i57Var, 0);
            default:
                return new f57(i57Var, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        h57 h57VarA;
        Object obj2;
        Object value;
        int i = this.a;
        h57 h57VarA2 = null;
        i57 i57Var = this.b;
        switch (i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                if (key != null) {
                    try {
                        h57VarA = i57Var.a(key, false);
                    } catch (ClassCastException unused) {
                        h57VarA = null;
                    }
                    break;
                } else {
                    h57VarA = null;
                }
                if (h57VarA != null && ((obj2 = h57VarA.X) == (value = entry.getValue()) || (obj2 != null && obj2.equals(value)))) {
                    h57VarA2 = h57VarA;
                }
                if (h57VarA2 == null) {
                    return false;
                }
                i57Var.c(h57VarA2, true);
                return true;
            default:
                if (obj != null) {
                    try {
                        h57VarA2 = i57Var.a(obj, false);
                        break;
                    } catch (ClassCastException unused2) {
                    }
                }
                if (h57VarA2 != null) {
                    i57Var.c(h57VarA2, true);
                }
                return h57VarA2 != null;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i = this.a;
        i57 i57Var = this.b;
        switch (i) {
            case 0:
                break;
        }
        return i57Var.d;
    }
}
