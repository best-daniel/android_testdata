package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class anf {
    public static final ee a = new ee("NONE", 6);
    public static final ee b = new ee("PENDING", 6);

    public static final clb a(Object obj) {
        if (obj == null) {
            obj = kaf.a;
        }
        return new clb(obj);
    }

    public static final ArrayList b(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m6d m6dVar = (m6d) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", m6dVar.a);
            bundle.putLong("event_timestamp", m6dVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }

    public static final void c(d78 d78Var, t08 t08Var) {
        d78 d78VarA = j(t08Var).A();
        int i = d78VarA.c - 1;
        Object[] objArr = d78VarA.a;
        if (i < objArr.length) {
            while (i >= 0) {
                d78Var.b((t08) ((lw6) objArr[i]).T1.g);
                i--;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final dw6 d(t08 t08Var) {
        if ((t08Var.c & 2) != 0) {
            if (t08Var instanceof dw6) {
                return (dw6) t08Var;
            }
            if (t08Var instanceof u14) {
                t08 t08Var2 = ((u14) t08Var).D1;
                while (t08Var2 != 0) {
                    if (t08Var2 instanceof dw6) {
                        return (dw6) t08Var2;
                    }
                    t08Var2 = (!(t08Var2 instanceof u14) || (t08Var2.c & 2) == 0) ? t08Var2.f : ((u14) t08Var2).D1;
                }
            }
        }
        return null;
    }

    public static final boolean e(String str, Map map, boolean z) {
        Boolean boolF;
        jp6 jp6Var = (jp6) map.get(str);
        return (jp6Var == null || (boolF = jp6Var.f()) == null) ? z : boolF.booleanValue();
    }

    public static final t08 f(d78 d78Var) {
        int i;
        if (d78Var == null || (i = d78Var.c) == 0) {
            return null;
        }
        return (t08) d78Var.l(i - 1);
    }

    public static final void g(r14 r14Var) {
        tj tjVar;
        lw6 lw6VarJ = j(r14Var);
        if (lw6VarJ.H1 || (tjVar = ((zk) ow6.a(lw6VarJ)).e2) == null) {
            return;
        }
        tjVar.d.b.L(lw6VarJ.b, new sj(0, tjVar, lw6VarJ));
    }

    public static final we8 h(r14 r14Var, int i) {
        we8 we8Var = ((t08) r14Var).a.X;
        we8Var.getClass();
        if (we8Var.c1() != r14Var || !xe8.g(i)) {
            return we8Var;
        }
        we8 we8Var2 = we8Var.D1;
        we8Var2.getClass();
        return we8Var2;
    }

    public static final we8 i(r14 r14Var) {
        if (!((t08) r14Var).a.B1) {
            o86.b("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        we8 we8VarH = h(r14Var, 2);
        if (!we8VarH.c1().B1) {
            o86.b("LayoutCoordinates is not attached.");
        }
        return we8VarH;
    }

    public static final lw6 j(r14 r14Var) {
        we8 we8Var = ((t08) r14Var).a.X;
        if (we8Var != null) {
            return we8Var.C1;
        }
        throw hh3.s("Cannot obtain node coordinator. Is the Modifier.Node attached?");
    }

    public static final mp8 k(r14 r14Var) {
        mp8 mp8Var = j(r14Var).B1;
        if (mp8Var != null) {
            return mp8Var;
        }
        throw hh3.s("This node does not have an owner.");
    }
}
