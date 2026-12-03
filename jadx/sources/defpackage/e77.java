package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e77 {
    public static final Object k = new Object();
    public final Object a;
    public final p8a b;
    public int c;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final i6 j;

    public e77() {
        this.a = new Object();
        this.b = new p8a();
        this.c = 0;
        Object obj = k;
        this.f = obj;
        this.j = new i6(this, 18);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        if (v30.e().f()) {
            return;
        }
        oq3.j(oe9.m("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(d77 d77Var) {
        if (d77Var.b) {
            if (!d77Var.d()) {
                d77Var.a(false);
                return;
            }
            int i = d77Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            d77Var.c = i2;
            d77Var.a.a(this.e);
        }
    }

    public final void c(d77 d77Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (d77Var != null) {
                b(d77Var);
                d77Var = null;
            } else {
                p8a p8aVar = this.b;
                n8a n8aVar = new n8a(p8aVar);
                p8aVar.c.put(n8aVar, Boolean.FALSE);
                while (n8aVar.hasNext()) {
                    b((d77) ((Map.Entry) n8aVar.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final Object d() {
        Object obj = this.e;
        if (obj != k) {
            return obj;
        }
        return null;
    }

    public final void e(a37 a37Var, hh8 hh8Var) {
        Object obj;
        a("observe");
        if (((c37) a37Var.getLifecycle()).d == h27.a) {
            return;
        }
        c77 c77Var = new c77(this, a37Var, hh8Var);
        p8a p8aVar = this.b;
        m8a m8aVarA = p8aVar.a(hh8Var);
        if (m8aVarA != null) {
            obj = m8aVarA.b;
        } else {
            m8a m8aVar = new m8a(hh8Var, c77Var);
            p8aVar.d++;
            m8a m8aVar2 = p8aVar.b;
            if (m8aVar2 == null) {
                p8aVar.a = m8aVar;
                p8aVar.b = m8aVar;
            } else {
                m8aVar2.c = m8aVar;
                m8aVar.d = m8aVar2;
                p8aVar.b = m8aVar;
            }
            obj = null;
        }
        d77 d77Var = (d77) obj;
        if (d77Var != null && !d77Var.c(a37Var)) {
            oq3.n("Cannot add the same observer with different lifecycles");
        } else {
            if (d77Var != null) {
                return;
            }
            a37Var.getLifecycle().a(c77Var);
        }
    }

    public final void f(hh8 hh8Var) {
        Object obj;
        a("observeForever");
        b77 b77Var = new b77(this, hh8Var);
        p8a p8aVar = this.b;
        m8a m8aVarA = p8aVar.a(hh8Var);
        if (m8aVarA != null) {
            obj = m8aVarA.b;
        } else {
            m8a m8aVar = new m8a(hh8Var, b77Var);
            p8aVar.d++;
            m8a m8aVar2 = p8aVar.b;
            if (m8aVar2 == null) {
                p8aVar.a = m8aVar;
                p8aVar.b = m8aVar;
            } else {
                m8aVar2.c = m8aVar;
                m8aVar.d = m8aVar2;
                p8aVar.b = m8aVar;
            }
            obj = null;
        }
        d77 d77Var = (d77) obj;
        if (d77Var instanceof c77) {
            oq3.n("Cannot add the same observer with different lifecycles");
        } else {
            if (d77Var != null) {
                return;
            }
            b77Var.a(true);
        }
    }

    public void i(hh8 hh8Var) {
        a("removeObserver");
        d77 d77Var = (d77) this.b.c(hh8Var);
        if (d77Var == null) {
            return;
        }
        d77Var.b();
        d77Var.a(false);
    }

    public abstract void j(Object obj);

    public void g() {
    }

    public void h() {
    }

    public e77(Object obj) {
        this.a = new Object();
        this.b = new p8a();
        this.c = 0;
        this.f = k;
        this.j = new i6(this, 18);
        this.e = obj;
        this.g = 0;
    }
}
