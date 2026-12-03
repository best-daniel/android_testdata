package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ckc implements ekc {
    public final int a;
    public final yl6 b;
    public final jl6 c;

    public ckc(int i, yl6 yl6Var, jl6 jl6Var) {
        this.a = i;
        this.b = yl6Var;
        this.c = jl6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ckc)) {
            return false;
        }
        ckc ckcVar = (ckc) obj;
        return this.a == ckcVar.a && rg6.d(this.b, ckcVar.b) && rg6.d(this.c, ckcVar.c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        yl6 yl6Var = this.b;
        int iHashCode2 = (iHashCode + (yl6Var == null ? 0 : yl6Var.hashCode())) * 31;
        jl6 jl6Var = this.c;
        return iHashCode2 + (jl6Var != null ? jl6Var.hashCode() : 0);
    }

    public final String toString() {
        return "Jelly(count=" + this.a + ", rewards=" + this.b + ", batch=" + this.c + ")";
    }
}
