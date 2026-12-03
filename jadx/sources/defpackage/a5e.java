package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a5e {
    public final List a;
    public final r1e b;
    public final Object c;

    public /* synthetic */ a5e(List list, r1e r1eVar, Object obj) {
        crf.l(list, "addresses");
        this.a = Collections.unmodifiableList(new ArrayList(list));
        crf.l(r1eVar, "attributes");
        this.b = r1eVar;
        this.c = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a5e)) {
            return false;
        }
        a5e a5eVar = (a5e) obj;
        return jmf.a(this.a, a5eVar.a) && jmf.a(this.b, a5eVar.b) && jmf.a(this.c, a5eVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c});
    }

    public final String toString() {
        m30 m30VarG = fjf.g(this);
        m30VarG.f(this.a, "addresses");
        m30VarG.f(this.c, "loadBalancingPolicyConfig");
        m30VarG.f(this.b, "attributes");
        return m30VarG.toString();
    }
}
