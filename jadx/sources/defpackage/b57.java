package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class b57 extends AbstractSet {
    public final /* synthetic */ int a;
    public final /* synthetic */ e57 b;

    public /* synthetic */ b57(e57 e57Var, int i) {
        this.a = i;
        this.b = e57Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        int i = this.a;
        e57 e57Var = this.b;
        switch (i) {
            case 0:
                e57Var.clear();
                break;
            default:
                e57Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        d57 d57VarA;
        Object obj2;
        Object value;
        int i = this.a;
        e57 e57Var = this.b;
        switch (i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                d57 d57Var = null;
                if (key != null) {
                    try {
                        d57VarA = e57Var.a(key, false);
                    } catch (ClassCastException unused) {
                        d57VarA = null;
                    }
                    break;
                } else {
                    d57VarA = null;
                }
                if (d57VarA != null && ((obj2 = d57VarA.X) == (value = entry.getValue()) || (obj2 != null && obj2.equals(value)))) {
                    d57Var = d57VarA;
                }
                return d57Var != null;
            default:
                return e57Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.a;
        e57 e57Var = this.b;
        switch (i) {
            case 0:
                return new a57(e57Var, 0);
            default:
                return new a57(e57Var, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        d57 d57VarA;
        Object obj2;
        Object value;
        int i = this.a;
        d57 d57VarA2 = null;
        e57 e57Var = this.b;
        switch (i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                if (key != null) {
                    try {
                        d57VarA = e57Var.a(key, false);
                    } catch (ClassCastException unused) {
                        d57VarA = null;
                    }
                    break;
                } else {
                    d57VarA = null;
                }
                if (d57VarA != null && ((obj2 = d57VarA.X) == (value = entry.getValue()) || (obj2 != null && obj2.equals(value)))) {
                    d57VarA2 = d57VarA;
                }
                if (d57VarA2 == null) {
                    return false;
                }
                e57Var.c(d57VarA2, true);
                return true;
            default:
                if (obj != null) {
                    try {
                        d57VarA2 = e57Var.a(obj, false);
                        break;
                    } catch (ClassCastException unused2) {
                    }
                }
                if (d57VarA2 != null) {
                    e57Var.c(d57VarA2, true);
                }
                return d57VarA2 != null;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i = this.a;
        e57 e57Var = this.b;
        switch (i) {
            case 0:
                break;
        }
        return e57Var.d;
    }
}
