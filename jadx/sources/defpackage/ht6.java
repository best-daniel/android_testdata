package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ht6 {
    public final Float a;
    public nh4 b;

    public ht6(Float f, nh4 nh4Var) {
        this.a = f;
        this.b = nh4Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ht6)) {
            return false;
        }
        ht6 ht6Var = (ht6) obj;
        return ht6Var.a.equals(this.a) && rg6.d(ht6Var.b, this.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + px3.c(0, this.a.hashCode() * 31, 31);
    }
}
