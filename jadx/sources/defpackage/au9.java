package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class au9 {
    public final az2 a;
    public final r28 b;

    public au9(az2 az2Var, r28 r28Var) {
        this.a = az2Var;
        this.b = r28Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof au9)) {
            return false;
        }
        au9 au9Var = (au9) obj;
        return rg6.d(this.a, au9Var.a) && this.b.equals(au9Var.b);
    }

    public final int hashCode() {
        az2 az2Var = this.a;
        return this.b.hashCode() + ((az2Var == null ? 0 : az2Var.hashCode()) * 31);
    }

    public final String toString() {
        return "DirectionalTransition(when=" + this.a + ", atom=" + this.b + ")";
    }
}
