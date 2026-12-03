package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d12 {
    public final m12 a;
    public final t42 b;

    public d12(m12 m12Var, t42 t42Var) {
        this.a = m12Var;
        this.b = t42Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d12)) {
            return false;
        }
        d12 d12Var = (d12) obj;
        return rg6.d(this.a, d12Var.a) && rg6.d(this.b, d12Var.b);
    }

    public final int hashCode() {
        m12 m12Var = this.a;
        int iHashCode = (m12Var == null ? 0 : m12Var.hashCode()) * 31;
        t42 t42Var = this.b;
        return iHashCode + (t42Var != null ? t42Var.hashCode() : 0);
    }

    public final String toString() {
        return "Decoded(feed=" + this.a + ", live=" + this.b + ")";
    }
}
