package defpackage;

import java.util.Arrays;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bbe {
    public final int a;
    public final long b;
    public final i66 c;

    public bbe(int i, long j, Set set) {
        this.a = i;
        this.b = j;
        this.c = i66.p(set);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bbe.class != obj.getClass()) {
            return false;
        }
        bbe bbeVar = (bbe) obj;
        return this.a == bbeVar.a && this.b == bbeVar.b && jmf.a(this.c, bbeVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Long.valueOf(this.b), this.c});
    }

    public final String toString() {
        m30 m30VarG = fjf.g(this);
        m30VarG.g("maxAttempts", String.valueOf(this.a));
        m30VarG.b(this.b, "hedgingDelayNanos");
        m30VarG.f(this.c, "nonFatalStatusCodes");
        return m30VarG.toString();
    }
}
