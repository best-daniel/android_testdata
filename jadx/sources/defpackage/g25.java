package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class g25 {
    public final f25 a;
    public final f25 b;

    public g25(f25 f25Var, f25 f25Var2) {
        this.a = f25Var;
        this.b = f25Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g25)) {
            return false;
        }
        g25 g25Var = (g25) obj;
        return this.a.equals(g25Var.a) && this.b.equals(g25Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Float2x2(column0=" + this.a + ", column1=" + this.b + ")";
    }
}
