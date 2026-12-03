package defpackage;

import android.os.Build;
import android.util.Log;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ci5 {
    public final me1 a;
    public final ge1 b;
    public final bi5 c;
    public final List d;
    public final clb e;

    public ci5(f7c f7cVar, me1 me1Var, ge1 ge1Var, o67 o67Var, List list, vb1 vb1Var) {
        f7cVar.getClass();
        o67Var.getClass();
        list.getClass();
        vb1Var.getClass();
        this.a = me1Var;
        this.b = ge1Var;
        this.d = ge1Var.k;
        Map map = ge1Var.i;
        Map map2 = ge1Var.l;
        yx7 yx7Var = sf1.c;
        Object obj = map.get(yx7Var);
        Boolean bool = Boolean.TRUE;
        if (rg6.d(obj, bool) || rg6.d(map2.get(yx7Var), bool)) {
            Log.i("CXCP", yx7Var + " is set to true, ignoring GraphState3A parameters.");
        }
        ie1 ie1Var = ge1Var.n;
        vb1Var.b.getClass();
        td0 td0Var = ie1Var.b;
        Set set = (Set) vb1.c.get(Build.MANUFACTURER);
        int iMax = Math.max((set == null || !set.contains(Build.DEVICE) || Build.VERSION.SDK_INT >= 34) ? 0 : Math.max(0, 10), td0Var.b);
        bj1 bj1Var = iMax != 0 ? new bj1(iMax) : null;
        bi5 bi5Var = new bi5(me1Var, map, map2, jv2.e0(list, kv2.o(bj1Var)), x40.v(new Object[]{o67Var, bj1Var}), f7cVar.a, f7cVar.f);
        this.c = bi5Var;
        if (bj1Var != null) {
            if (bj1Var.c != null) {
                oq3.j("GraphLoop has already been set!");
                throw null;
            }
            bj1Var.c = bi5Var;
            bi5Var.u(false);
            Log.w("CXCP", "Capture processing has been disabled for " + bi5Var + " until " + bj1Var.a + " frames have been completed.");
        }
        this.e = anf.a(ii5.b);
    }

    public final void a(gi5 gi5Var) {
        clb clbVar;
        Object value;
        li5 li5Var;
        Log.d("CXCP", this + " onGraphError(" + gi5Var + ')');
        do {
            clbVar = this.e;
            value = clbVar.getValue();
            li5Var = (li5) value;
        } while (!clbVar.a(value, ((li5Var instanceof ji5) || (li5Var instanceof ii5)) ? ii5.b : gi5Var));
        for (mi5 mi5Var : this.d) {
            mi5Var.getClass();
            mi5Var.a.b(mi5Var.a(), gi5Var);
        }
    }

    public final void b(rbc rbcVar) {
        Log.d("CXCP", this + " onGraphStarted");
        hi5 hi5Var = hi5.b;
        this.e.setValue(hi5Var);
        this.c.z(rbcVar);
        for (mi5 mi5Var : this.d) {
            mi5Var.a.b(mi5Var.a(), hi5Var);
        }
    }

    public final void c() {
        Log.d("CXCP", this + " onGraphStopped");
        clb clbVar = this.e;
        ii5 ii5Var = ii5.b;
        clbVar.setValue(ii5Var);
        this.c.z(null);
        for (mi5 mi5Var : this.d) {
            mi5Var.a.b(mi5Var.a(), ii5Var);
        }
    }

    public final void d(us9 us9Var) {
        bi5 bi5Var = this.c;
        synchronized (bi5Var.X) {
            try {
                us9 us9Var2 = bi5Var.y1;
                bi5Var.y1 = us9Var;
                if (us9Var2 != null || us9Var != null) {
                    v7 v7Var = bi5Var.g;
                    if (us9Var != null) {
                        v7Var.U(new sh5(us9Var));
                    } else {
                        v7Var.U(oh5.d);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (us9Var == null) {
            int size = bi5Var.d.size();
            for (int i = 0; i < size; i++) {
                ((xh5) bi5Var.d.get(i)).d();
            }
        }
    }

    public final boolean e(Map map) {
        map.getClass();
        bi5 bi5Var = this.c;
        if (bi5Var.f() != null) {
            return bi5Var.g.U(new uh5(map));
        }
        oq3.j("Cannot submit parameters without an active repeating request!");
        return false;
    }

    public final void f(LinkedHashMap linkedHashMap) {
        bi5 bi5Var = this.c;
        synchronized (bi5Var.X) {
            bi5Var.g.U(new rh5(bi5Var.z1, linkedHashMap));
        }
    }

    public final String toString() {
        return "GraphProcessor(cameraGraph: " + this.a + ')';
    }
}
