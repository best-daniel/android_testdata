package defpackage;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bc1 {
    public final Map a;
    public final Object b = new Object();
    public final LinkedHashMap c = new LinkedHashMap();
    public final ha1 d;

    public bc1(String str, Map map, Context context, f7c f7cVar, wf1 wf1Var) {
        this.a = map;
        wf1Var.a(uf1.a, new b2(this, 15));
        ha1 ha1VarA = a(str);
        if (ha1VarA != null) {
            this.d = ha1VarA;
            return;
        }
        StringBuilder sb = new StringBuilder("Failed to load the default backend for ");
        sb.append((Object) ac1.a(str));
        x21.o(sb, "! Available backends are ", map.keySet());
        throw null;
    }

    public final ha1 a(String str) {
        str.getClass();
        synchronized (this.b) {
            try {
                ha1 ha1Var = (ha1) this.c.get(new ac1(str));
                if (ha1Var != null) {
                    return ha1Var;
                }
                xf1 xf1Var = (xf1) this.a.get(new ac1(str));
                ha1 ha1Var2 = xf1Var != null ? xf1Var.a : null;
                if (ha1Var2 != null) {
                    if (!str.equals("CXCP-Camera2")) {
                        throw new IllegalStateException(("Unexpected backend id! Expected " + ((Object) ac1.a(str)) + " but it was actually " + ((Object) ac1.a("CXCP-Camera2"))).toString());
                    }
                    this.c.put(new ac1(str), ha1Var2);
                }
                return ha1Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
