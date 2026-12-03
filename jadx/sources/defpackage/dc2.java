package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dc2 {
    public static final Set f = x40.O(new String[]{"not_found", "not_agent_page", "unknown_screen"});
    public final cf3 a;
    public s73 b;
    public final clb c;
    public final am9 d;
    public final LinkedHashMap e;

    public dc2(cf3 cf3Var) {
        this.a = cf3Var;
        clb clbVarA = anf.a(0L);
        this.c = clbVarA;
        this.d = qj1.c(clbVarA);
        this.e = new LinkedHashMap(64, 0.75f, true);
    }

    public final void a() {
        clb clbVar = this.c;
        clbVar.k(null, Long.valueOf(((Number) clbVar.getValue()).longValue() + 1));
    }

    public final void b(String str, cc2 cc2Var) {
        LinkedHashMap linkedHashMap = this.e;
        linkedHashMap.put(str, cc2Var);
        if (linkedHashMap.size() <= 256) {
            return;
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (linkedHashMap.size() > 256 && it.hasNext()) {
            if (!rg6.d(((Map.Entry) it.next()).getValue(), ac2.a)) {
                it.remove();
            }
        }
    }
}
