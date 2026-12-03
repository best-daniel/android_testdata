package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a82 implements b82 {
    public final String a;
    public final d92 b;

    public a82(String str, d92 d92Var) {
        str.getClass();
        this.a = str;
        this.b = d92Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a82)) {
            return false;
        }
        a82 a82Var = (a82) obj;
        return rg6.d(this.a, a82Var.a) && this.b == a82Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Row(id=" + this.a + ", alignment=" + this.b + ")";
    }
}
