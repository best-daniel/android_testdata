package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class b13 {
    public final List a;
    public final az2 b;

    public b13(List list, az2 az2Var) {
        this.a = list;
        this.b = az2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b13)) {
            return false;
        }
        b13 b13Var = (b13) obj;
        return rg6.d(this.a, b13Var.a) && rg6.d(this.b, b13Var.b);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        az2 az2Var = this.b;
        return iHashCode + (az2Var != null ? az2Var.hashCode() : 0);
    }

    public final String toString() {
        return "CompiledStageObjectTemplate(onTap=" + this.a + ", visible=" + this.b + ")";
    }
}
