package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b3b {
    public static final b3b d = new b3b(tcf.d(4278190080L), 0, 0.0f);
    public final long a;
    public final long b;
    public final float c;

    public b3b(long j, long j2, float f) {
        this.a = j;
        this.b = j2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b3b)) {
            return false;
        }
        b3b b3bVar = (b3b) obj;
        long j = b3bVar.a;
        int i = qv2.k;
        return ngc.a(this.a, j) && nh8.c(this.b, b3bVar.b) && this.c == b3bVar.c;
    }

    public final int hashCode() {
        int i = qv2.k;
        return Float.hashCode(this.c) + hh3.e(Long.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shadow(color=");
        qq6.n(this.a, ", offset=", sb);
        sb.append((Object) nh8.i(this.b));
        sb.append(", blurRadius=");
        return ksb.q(sb, this.c, ')');
    }
}
