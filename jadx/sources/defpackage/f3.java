package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class f3 implements Iterator {
    public final /* synthetic */ int a = 0;
    public final Iterator b;
    public Object c;
    public final /* synthetic */ Object d;

    public f3(o3 o3Var, byte b) {
        this.d = o3Var;
        Collection collection = o3Var.c;
        this.c = collection;
        this.b = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public void a() {
        o3 o3Var = (o3) this.d;
        o3Var.c();
        if (o3Var.c == ((Collection) this.c)) {
            return;
        }
        oq3.e();
    }

    public void b() {
        o3 o3Var = (o3) this.d;
        o3Var.zzb();
        if (o3Var.c == ((Collection) this.c)) {
            return;
        }
        oq3.e();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                a();
                break;
            case 3:
                break;
            default:
                b();
                break;
        }
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.a;
        Object obj = this.d;
        Iterator it = this.b;
        switch (i) {
            case 0:
                Map.Entry entry = (Map.Entry) it.next();
                this.c = (Collection) entry.getValue();
                return ((g3) obj).a(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) it.next();
                this.c = entry2;
                return entry2.getKey();
            case 2:
                a();
                return it.next();
            case 3:
                Map.Entry entry3 = (Map.Entry) it.next();
                this.c = (Collection) entry3.getValue();
                Object key = entry3.getKey();
                Collection collection = (Collection) entry3.getValue();
                r0e r0eVar = (r0e) ((g3) obj).e;
                List list = (List) collection;
                return new gfe(key, list instanceof RandomAccess ? new gud(r0eVar, key, list, null) : new o3(r0eVar, key, list, (o3) null));
            default:
                b();
                return it.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i = this.a;
        Object obj = this.d;
        Iterator it = this.b;
        switch (i) {
            case 0:
                crf.o("no calls to next() since the last call to remove()", ((Collection) this.c) != null);
                it.remove();
                ((c3) ((g3) obj).e).e -= ((Collection) this.c).size();
                ((Collection) this.c).clear();
                this.c = null;
                break;
            case 1:
                crf.o("no calls to next() since the last call to remove()", ((Map.Entry) this.c) != null);
                Collection collection = (Collection) ((Map.Entry) this.c).getValue();
                it.remove();
                ((h3) obj).c.e -= collection.size();
                collection.clear();
                this.c = null;
                break;
            case 2:
                it.remove();
                o3 o3Var = (o3) obj;
                ((c3) o3Var.f).e--;
                o3Var.f();
                break;
            case 3:
                nnf.g("no calls to next() since the last call to remove()", ((Collection) this.c) != null);
                it.remove();
                ((Collection) this.c).size();
                ((Collection) this.c).clear();
                this.c = null;
                break;
            default:
                it.remove();
                ((o3) obj).i();
                break;
        }
    }

    public f3(g3 g3Var, byte b) {
        this.d = g3Var;
        this.b = ((px2) g3Var.d).entrySet().iterator();
    }

    public f3(o3 o3Var, ListIterator listIterator, byte b) {
        this.d = o3Var;
        this.c = o3Var.c;
        this.b = listIterator;
    }

    public f3(o3 o3Var) {
        Iterator it;
        this.d = o3Var;
        Collection collection = o3Var.c;
        this.c = collection;
        if (collection instanceof List) {
            it = ((List) collection).listIterator();
        } else {
            it = collection.iterator();
        }
        this.b = it;
    }

    public f3(o3 o3Var, ListIterator listIterator) {
        this.d = o3Var;
        this.c = o3Var.c;
        this.b = listIterator;
    }

    public f3(h3 h3Var, Iterator it) {
        this.b = it;
        this.d = h3Var;
    }

    public f3(g3 g3Var) {
        this.d = g3Var;
        this.b = g3Var.d.entrySet().iterator();
    }
}
