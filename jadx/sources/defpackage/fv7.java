package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class fv7 extends t58 {
    public final p8a l = new p8a();

    @Override // defpackage.e77
    public void g() {
        Iterator it = this.l.iterator();
        while (true) {
            l8a l8aVar = (l8a) it;
            if (!l8aVar.hasNext()) {
                return;
            }
            ev7 ev7Var = (ev7) ((Map.Entry) l8aVar.next()).getValue();
            ev7Var.a.f(ev7Var);
        }
    }

    @Override // defpackage.e77
    public void h() {
        Iterator it = this.l.iterator();
        while (true) {
            l8a l8aVar = (l8a) it;
            if (!l8aVar.hasNext()) {
                return;
            }
            ev7 ev7Var = (ev7) ((Map.Entry) l8aVar.next()).getValue();
            ev7Var.a.i(ev7Var);
        }
    }

    public final void l(t58 t58Var, hh8 hh8Var) {
        Object obj;
        if (t58Var == null) {
            s16.u("source cannot be null");
            return;
        }
        ev7 ev7Var = new ev7(t58Var, hh8Var);
        p8a p8aVar = this.l;
        m8a m8aVarA = p8aVar.a(t58Var);
        if (m8aVarA != null) {
            obj = m8aVarA.b;
        } else {
            m8a m8aVar = new m8a(t58Var, ev7Var);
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
        ev7 ev7Var2 = (ev7) obj;
        if (ev7Var2 != null && ev7Var2.b != hh8Var) {
            oq3.n("This source was already added with the different observer");
        } else if (ev7Var2 == null && this.c > 0) {
            t58Var.f(ev7Var);
        }
    }

    public final void m(t58 t58Var) {
        ev7 ev7Var = (ev7) this.l.c(t58Var);
        if (ev7Var != null) {
            ev7Var.a.i(ev7Var);
        }
    }
}
