package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class akb {
    public final double a;
    public final l77 b;

    public akb(double d, l77 l77Var) {
        this.a = d;
        this.b = l77Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof akb)) {
            return false;
        }
        akb akbVar = (akb) obj;
        return Double.compare(this.a, akbVar.a) == 0 && rg6.d(this.b, akbVar.b);
    }

    public final int hashCode() {
        int iHashCode = Double.hashCode(this.a) * 31;
        l77 l77Var = this.b;
        return iHashCode + (l77Var == null ? 0 : l77Var.hashCode());
    }

    public final String toString() {
        return "StageLength(value=" + this.a + ", live=" + this.b + ")";
    }
}
