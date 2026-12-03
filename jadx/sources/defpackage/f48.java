package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f48 implements js7 {
    public final e48 a;

    public f48(e48 e48Var) {
        this.a = e48Var;
    }

    @Override // defpackage.js7
    public final int a(ig6 ig6Var, List list, int i) {
        return this.a.e(ig6Var, kv2.i(ig6Var), i);
    }

    @Override // defpackage.js7
    public final ks7 d(ls7 ls7Var, List list, long j) {
        return this.a.a(ls7Var, kv2.i(ls7Var), j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f48) && rg6.d(this.a, ((f48) obj).a);
    }

    @Override // defpackage.js7
    public final int f(ig6 ig6Var, List list, int i) {
        return this.a.b(ig6Var, kv2.i(ig6Var), i);
    }

    @Override // defpackage.js7
    public final int g(ig6 ig6Var, List list, int i) {
        return this.a.d(ig6Var, kv2.i(ig6Var), i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.js7
    public final int i(ig6 ig6Var, List list, int i) {
        return this.a.c(ig6Var, kv2.i(ig6Var), i);
    }

    public final String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.a + ')';
    }
}
