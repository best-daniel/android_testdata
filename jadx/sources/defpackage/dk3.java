package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dk3 extends ykf {
    public final ds0 b;

    public dk3(ds0 ds0Var) {
        this.b = ds0Var;
    }

    @Override // defpackage.ykf
    public final int b(int i, int i2, vv6 vv6Var, p09 p09Var, int i3) {
        return this.b.a(i2, i, vv6Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dk3) && rg6.d(this.b, ((dk3) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "HorizontalCrossAxisAlignment(horizontal=" + this.b + ')';
    }
}
