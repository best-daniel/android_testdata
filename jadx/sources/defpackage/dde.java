package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dde {
    public final bde a;
    public final Map b;
    public final Map c;
    public final lfe d;
    public final Object e;
    public final Map f;

    public dde(bde bdeVar, HashMap map, HashMap map2, lfe lfeVar, Object obj, Map map3) {
        this.a = bdeVar;
        this.b = ch0.r(map);
        this.c = ch0.r(map2);
        this.d = lfeVar;
        this.e = obj;
        this.f = map3 != null ? Collections.unmodifiableMap(new HashMap(map3)) : null;
    }

    public final cde a() {
        if (this.c.isEmpty() && this.b.isEmpty() && this.a == null) {
            return null;
        }
        return new cde(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dde.class == obj.getClass()) {
            dde ddeVar = (dde) obj;
            if (jmf.a(this.a, ddeVar.a) && jmf.a(this.b, ddeVar.b) && jmf.a(this.c, ddeVar.c) && jmf.a(this.d, ddeVar.d) && jmf.a(this.e, ddeVar.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        m30 m30VarG = fjf.g(this);
        m30VarG.f(this.a, "defaultMethodConfig");
        m30VarG.f(this.b, "serviceMethodMap");
        m30VarG.f(this.c, "serviceMap");
        m30VarG.f(this.d, "retryThrottling");
        m30VarG.f(this.e, "loadBalancingConfig");
        return m30VarG.toString();
    }
}
