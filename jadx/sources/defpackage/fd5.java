package defpackage;

import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.e;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fd5 implements Cloneable {
    public final e a;
    public e b;

    public fd5(e eVar) {
        this.a = eVar;
        if (eVar.j()) {
            oq3.n("Default instance must be immutable.");
            throw null;
        }
        this.b = eVar.n();
    }

    public static void b(Iterable iterable, List list) {
        Charset charset = vb6.a;
        iterable.getClass();
        if (iterable instanceof b17) {
            List listB = ((b17) iterable).b();
            b17 b17Var = (b17) list;
            int size = list.size();
            for (Object obj : listB) {
                if (obj == null) {
                    String str = "Element at index " + (b17Var.size() - size) + " is null.";
                    for (int size2 = b17Var.size() - 1; size2 >= size; size2--) {
                        b17Var.remove(size2);
                    }
                    s16.u(str);
                    return;
                }
                if (obj instanceof d51) {
                    b17Var.m((d51) obj);
                } else {
                    b17Var.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof s99) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
        }
        int size3 = list.size();
        for (Object obj2 : iterable) {
            if (obj2 == null) {
                String str2 = "Element at index " + (list.size() - size3) + " is null.";
                for (int size4 = list.size() - 1; size4 >= size3; size4--) {
                    list.remove(size4);
                }
                s16.u(str2);
                return;
            }
            list.add(obj2);
        }
    }

    public static void h(Object obj, Object obj2) {
        me9 me9Var = me9.c;
        me9Var.getClass();
        me9Var.a(obj.getClass()).a(obj, obj2);
    }

    public final Object clone() {
        fd5 fd5Var = (fd5) this.a.f(5);
        fd5Var.b = e();
        return fd5Var;
    }

    public final e d() {
        e eVarE = e();
        eVarE.getClass();
        if (e.i(eVarE, true)) {
            return eVarE;
        }
        throw new UninitializedMessageException();
    }

    public final e e() {
        boolean zJ = this.b.j();
        e eVar = this.b;
        if (!zJ) {
            return eVar;
        }
        eVar.k();
        return this.b;
    }

    public final void g() {
        if (this.b.j()) {
            return;
        }
        e eVarN = this.a.n();
        h(eVarN, this.b);
        this.b = eVarN;
    }
}
