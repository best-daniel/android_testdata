package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kva
public final class bm6 {
    public static final am6 Companion = new am6();
    public final yl6 a;

    public /* synthetic */ bm6(int i, yl6 yl6Var) {
        if (1 == (i & 1)) {
            this.a = yl6Var;
        } else {
            zpf.b(i, 1, zl6.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bm6) && rg6.d(this.a, ((bm6) obj).a);
    }

    public final int hashCode() {
        yl6 yl6Var = this.a;
        if (yl6Var == null) {
            return 0;
        }
        return yl6Var.hashCode();
    }

    public final String toString() {
        return "JellyRewardsValues(rewards=" + this.a + ")";
    }

    public bm6(yl6 yl6Var) {
        this.a = yl6Var;
    }
}
