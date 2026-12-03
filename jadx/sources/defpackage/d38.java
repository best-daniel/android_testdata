package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d38 {
    public final long a;
    public final long b;
    public final boolean c;

    public d38(long j, long j2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = z;
    }

    public final d38 a(d38 d38Var) {
        return new d38(nh8.g(this.a, d38Var.a), Math.max(this.b, d38Var.b), this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d38)) {
            return false;
        }
        d38 d38Var = (d38) obj;
        return nh8.c(this.a, d38Var.a) && this.b == d38Var.b && this.c == d38Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + hh3.e(Long.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MouseWheelScrollDelta(value=");
        sb.append((Object) nh8.i(this.a));
        sb.append(", timeMillis=");
        sb.append(this.b);
        sb.append(", shouldApplyImmediately=");
        return oe9.o(sb, this.c, ')');
    }
}
