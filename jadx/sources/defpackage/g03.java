package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class g03 extends r03 {
    public final iz2 a;

    public g03(iz2 iz2Var) {
        iz2Var.getClass();
        this.a = iz2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g03) && rg6.d(this.a, ((g03) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Node(value=" + this.a + ")";
    }
}
