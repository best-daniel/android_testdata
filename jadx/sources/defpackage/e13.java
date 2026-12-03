package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class e13 {
    public final az2 a;
    public final d13 b;

    public e13(az2 az2Var, d13 d13Var) {
        this.a = az2Var;
        this.b = d13Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e13)) {
            return false;
        }
        e13 e13Var = (e13) obj;
        return rg6.d(this.a, e13Var.a) && this.b.equals(e13Var.b);
    }

    public final int hashCode() {
        az2 az2Var = this.a;
        return this.b.hashCode() + ((az2Var == null ? 0 : az2Var.hashCode()) * 31);
    }

    public final String toString() {
        return "CompiledTextRunCase(when=" + this.a + ", run=" + this.b + ")";
    }
}
