package defpackage;

import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c37 extends j27 {
    public final boolean b;
    public gx4 c;
    public h27 d;
    public final WeakReference e;
    public int f;
    public boolean g;
    public boolean h;
    public final ArrayList i;
    public final clb j;

    public c37(a37 a37Var, boolean z) {
        this.a = new pm7(8);
        this.b = z;
        this.c = new gx4();
        h27 h27Var = h27.b;
        this.d = h27Var;
        this.i = new ArrayList();
        this.e = new WeakReference(a37Var);
        this.j = anf.a(h27Var);
    }

    @Override // defpackage.j27
    public final void a(z27 z27Var) {
        v27 fu3Var;
        a37 a37Var;
        z27Var.getClass();
        f("addObserver");
        h27 h27Var = this.d;
        h27 h27Var2 = h27.a;
        if (h27Var != h27Var2) {
            h27Var2 = h27.b;
        }
        b37 b37Var = new b37();
        HashMap map = l37.a;
        boolean z = z27Var instanceof v27;
        boolean z2 = z27Var instanceof du3;
        Object obj = null;
        int i = 0;
        if (z && z2) {
            fu3Var = new fu3(i, (du3) z27Var, (v27) z27Var);
        } else if (z2) {
            fu3Var = new fu3(i, (du3) z27Var, obj);
        } else if (z) {
            fu3Var = (v27) z27Var;
        } else {
            Class<?> cls = z27Var.getClass();
            int i2 = 2;
            if (l37.b(cls) == 2) {
                Object obj2 = l37.b.get(cls);
                obj2.getClass();
                List list = (List) obj2;
                if (list.size() == 1) {
                    l37.a((Constructor) list.get(0), z27Var);
                    throw null;
                }
                int size = list.size();
                ad5[] ad5VarArr = new ad5[size];
                if (size > 0) {
                    l37.a((Constructor) list.get(0), z27Var);
                    throw null;
                }
                fu3Var = new en9(ad5VarArr, i2);
            } else {
                fu3Var = new fu3(z27Var);
            }
        }
        b37Var.b = fu3Var;
        b37Var.a = h27Var2;
        gx4 gx4Var = this.c;
        m8a m8aVarA = gx4Var.a(z27Var);
        if (m8aVarA != null) {
            obj = m8aVarA.b;
        } else {
            HashMap map2 = gx4Var.e;
            m8a m8aVar = new m8a(z27Var, b37Var);
            gx4Var.d++;
            m8a m8aVar2 = gx4Var.b;
            if (m8aVar2 == null) {
                gx4Var.a = m8aVar;
                gx4Var.b = m8aVar;
            } else {
                m8aVar2.c = m8aVar;
                m8aVar.d = m8aVar2;
                gx4Var.b = m8aVar;
            }
            map2.put(z27Var, m8aVar);
        }
        if (((b37) obj) == null && (a37Var = (a37) this.e.get()) != null) {
            i = (this.f != 0 || this.g) ? 1 : 0;
            h27 h27VarE = e(z27Var);
            this.f++;
            while (b37Var.a.compareTo(h27VarE) < 0 && this.c.e.containsKey(z27Var)) {
                h27 h27Var3 = b37Var.a;
                ArrayList arrayList = this.i;
                arrayList.add(h27Var3);
                e27 e27Var = g27.Companion;
                h27 h27Var4 = b37Var.a;
                e27Var.getClass();
                g27 g27VarB = e27.b(h27Var4);
                if (g27VarB == null) {
                    lb8.v(b37Var.a, "no event up from ");
                    return;
                } else {
                    b37Var.a(a37Var, g27VarB);
                    arrayList.remove(arrayList.size() - 1);
                    h27VarE = e(z27Var);
                }
            }
            if (i == 0) {
                j();
            }
            this.f--;
        }
    }

    @Override // defpackage.j27
    public final h27 b() {
        return this.d;
    }

    @Override // defpackage.j27
    public final am9 c() {
        return qj1.c(this.j);
    }

    @Override // defpackage.j27
    public final void d(z27 z27Var) {
        z27Var.getClass();
        f("removeObserver");
        this.c.c(z27Var);
    }

    public final h27 e(z27 z27Var) {
        HashMap map = this.c.e;
        m8a m8aVar = map.containsKey(z27Var) ? ((m8a) map.get(z27Var)).d : null;
        h27 h27Var = m8aVar != null ? ((b37) m8aVar.b).a : null;
        ArrayList arrayList = this.i;
        h27 h27Var2 = arrayList.isEmpty() ? null : (h27) ih1.f(1, arrayList);
        h27 h27Var3 = this.d;
        h27Var3.getClass();
        if (h27Var == null || h27Var.compareTo(h27Var3) >= 0) {
            h27Var = h27Var3;
        }
        return (h27Var2 == null || h27Var2.compareTo(h27Var) >= 0) ? h27Var : h27Var2;
    }

    public final void f(String str) {
        if (!this.b || v30.e().f()) {
            return;
        }
        lb8.h(oe9.m("Method ", str, " must be called on the main thread"));
    }

    public final void g(g27 g27Var) {
        g27Var.getClass();
        f("handleLifecycleEvent");
        h(g27Var.a());
    }

    public final void h(h27 h27Var) {
        if (this.d == h27Var) {
            return;
        }
        a37 a37Var = (a37) this.e.get();
        h27 h27Var2 = this.d;
        h27Var2.getClass();
        h27Var.getClass();
        h27 h27Var3 = h27.b;
        h27 h27Var4 = h27.a;
        if (h27Var2 == h27Var3 && h27Var == h27Var4) {
            throw new IllegalStateException(("State must be at least '" + h27.c + "' to be moved to '" + h27Var + "' in component " + a37Var).toString());
        }
        if (h27Var2 == h27Var4 && h27Var2 != h27Var) {
            throw new IllegalStateException(("State is '" + h27Var4 + "' and cannot be moved to `" + h27Var + "` in component " + a37Var).toString());
        }
        this.d = h27Var;
        if (this.g || this.f != 0) {
            this.h = true;
            return;
        }
        this.g = true;
        j();
        this.g = false;
        if (this.d == h27Var4) {
            this.c = new gx4();
        }
    }

    public final void i(h27 h27Var) {
        h27Var.getClass();
        f("setCurrentState");
        h(h27Var);
    }

    public final void j() {
        a37 a37Var = (a37) this.e.get();
        if (a37Var == null) {
            oq3.j("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            gx4 gx4Var = this.c;
            if (gx4Var.d != 0) {
                m8a m8aVar = gx4Var.a;
                m8aVar.getClass();
                h27 h27Var = ((b37) m8aVar.b).a;
                m8a m8aVar2 = this.c.b;
                m8aVar2.getClass();
                h27 h27Var2 = ((b37) m8aVar2.b).a;
                if (h27Var == h27Var2 && this.d == h27Var2) {
                    break;
                }
                this.h = false;
                h27 h27Var3 = this.d;
                m8a m8aVar3 = this.c.a;
                m8aVar3.getClass();
                int iCompareTo = h27Var3.compareTo(((b37) m8aVar3.b).a);
                ArrayList arrayList = this.i;
                if (iCompareTo < 0) {
                    gx4 gx4Var2 = this.c;
                    l8a l8aVar = new l8a(gx4Var2.b, gx4Var2.a, 1);
                    gx4Var2.c.put(l8aVar, Boolean.FALSE);
                    while (l8aVar.hasNext() && !this.h) {
                        Map.Entry entry = (Map.Entry) l8aVar.next();
                        entry.getClass();
                        z27 z27Var = (z27) entry.getKey();
                        b37 b37Var = (b37) entry.getValue();
                        while (b37Var.a.compareTo(this.d) > 0 && !this.h && this.c.e.containsKey(z27Var)) {
                            e27 e27Var = g27.Companion;
                            h27 h27Var4 = b37Var.a;
                            e27Var.getClass();
                            g27 g27VarA = e27.a(h27Var4);
                            if (g27VarA == null) {
                                lb8.v(b37Var.a, "no event down from ");
                                return;
                            } else {
                                arrayList.add(g27VarA.a());
                                b37Var.a(a37Var, g27VarA);
                                arrayList.remove(arrayList.size() - 1);
                            }
                        }
                    }
                }
                m8a m8aVar4 = this.c.b;
                if (!this.h && m8aVar4 != null && this.d.compareTo(((b37) m8aVar4.b).a) > 0) {
                    gx4 gx4Var3 = this.c;
                    gx4Var3.getClass();
                    n8a n8aVar = new n8a(gx4Var3);
                    gx4Var3.c.put(n8aVar, Boolean.FALSE);
                    while (n8aVar.hasNext() && !this.h) {
                        Map.Entry entry2 = (Map.Entry) n8aVar.next();
                        z27 z27Var2 = (z27) entry2.getKey();
                        b37 b37Var2 = (b37) entry2.getValue();
                        while (b37Var2.a.compareTo(this.d) < 0 && !this.h && this.c.e.containsKey(z27Var2)) {
                            arrayList.add(b37Var2.a);
                            e27 e27Var2 = g27.Companion;
                            h27 h27Var5 = b37Var2.a;
                            e27Var2.getClass();
                            g27 g27VarB = e27.b(h27Var5);
                            if (g27VarB == null) {
                                lb8.v(b37Var2.a, "no event up from ");
                                return;
                            } else {
                                b37Var2.a(a37Var, g27VarB);
                                arrayList.remove(arrayList.size() - 1);
                            }
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.h = false;
        this.j.setValue(this.d);
    }
}
