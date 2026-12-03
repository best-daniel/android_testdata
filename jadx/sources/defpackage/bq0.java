package defpackage;

import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bq0 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final de4 c = new de4(new CopyOnWriteArrayList(), 0, null);
    public final de4 d = new de4(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public b8c f;
    public h49 g;
    public ds3 h;

    public abstract eu7 a(mu7 mu7Var, zr2 zr2Var, long j);

    public final void b(nu7 nu7Var) {
        HashSet hashSet = this.b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.remove(nu7Var);
        if (zIsEmpty || !hashSet.isEmpty()) {
            return;
        }
        c();
    }

    public final void d(nu7 nu7Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(nu7Var);
        if (zIsEmpty) {
            e();
        }
    }

    public b8c f() {
        return null;
    }

    public abstract xt7 g();

    public boolean h() {
        return true;
    }

    public abstract void i();

    public final void j(nu7 nu7Var, h49 h49Var, ds3 ds3Var) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.e;
        crf.f(looper == null || looper == looperMyLooper);
        this.g = h49Var;
        this.h = ds3Var;
        b8c b8cVar = this.f;
        this.a.add(nu7Var);
        if (this.e == null) {
            this.e = looperMyLooper;
            this.b.add(nu7Var);
            ds3Var.getClass();
            k(ds3Var);
            return;
        }
        if (b8cVar != null) {
            d(nu7Var);
            nu7Var.a(this, b8cVar);
        }
    }

    public abstract void k(ds3 ds3Var);

    public final void l(b8c b8cVar) {
        this.f = b8cVar;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((nu7) obj).a(this, b8cVar);
        }
    }

    public abstract void m(eu7 eu7Var);

    public final void n(nu7 nu7Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(nu7Var);
        if (!arrayList.isEmpty()) {
            b(nu7Var);
            return;
        }
        this.e = null;
        this.f = null;
        this.g = null;
        this.b.clear();
        o();
    }

    public abstract void o();

    public final void p(ee4 ee4Var) {
        CopyOnWriteArrayList<ce4> copyOnWriteArrayList = this.d.c;
        for (ce4 ce4Var : copyOnWriteArrayList) {
            if (ce4Var.a == ee4Var) {
                copyOnWriteArrayList.remove(ce4Var);
            }
        }
    }

    public final void q(su7 su7Var) {
        CopyOnWriteArrayList<ru7> copyOnWriteArrayList = this.c.c;
        for (ru7 ru7Var : copyOnWriteArrayList) {
            if (ru7Var.b == su7Var) {
                copyOnWriteArrayList.remove(ru7Var);
            }
        }
    }

    public abstract void r(xt7 xt7Var);

    public void c() {
    }

    public void e() {
    }
}
