package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ds0 {
    public final float a;

    public ds0(float f) {
        this.a = f;
    }

    public final int a(int i, int i2, vv6 vv6Var) {
        float f = (i2 - i) / 2.0f;
        vv6 vv6Var2 = vv6.a;
        float f2 = this.a;
        if (vv6Var != vv6Var2) {
            f2 *= -1.0f;
        }
        return Math.round((1.0f + f2) * f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ds0) && Float.compare(this.a, ((ds0) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return ksb.q(new StringBuilder("Horizontal(bias="), this.a, ')');
    }
}
