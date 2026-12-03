package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class af0 {
    public final cf3 a;
    public final uf5 b;
    public final Object c;
    public final LinkedHashMap d;
    public final CopyOnWriteArrayList e;

    public af0(f7c f7cVar, wf1 wf1Var, dm6 dm6Var) {
        f7cVar.getClass();
        wf1Var.getClass();
        dm6Var.getClass();
        this.a = qkf.a(jkf.u(new xrb(dm6Var), jkf.u(f7cVar.f, new th3("CXCP-AudioRestrictionControllerImpl"))));
        this.b = new uf5(21);
        this.c = new Object();
        this.d = new LinkedHashMap();
        this.e = new CopyOnWriteArrayList();
        wf1Var.a(uf1.b, new b2(this, 8));
    }

    public final bf0 a() {
        LinkedHashMap linkedHashMap = this.d;
        if (linkedHashMap.containsValue(new bf0(3))) {
            return new bf0(3);
        }
        synchronized (this.c) {
        }
        if (linkedHashMap.containsValue(new bf0(1))) {
            return new bf0(1);
        }
        synchronized (this.c) {
        }
        if (linkedHashMap.containsValue(new bf0(0))) {
            return new bf0(0);
        }
        synchronized (this.c) {
        }
        return null;
    }
}
