package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dp8 {
    public final long a;
    public final gq8 b;

    public dp8() {
        long jD = tcf.d(4284900966L);
        gq8 gq8VarA = xbf.a(3, 0.0f);
        this.a = jD;
        this.b = gq8VarA;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!dp8.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        dp8 dp8Var = (dp8) obj;
        long j = dp8Var.a;
        int i = qv2.k;
        return ngc.a(this.a, j) && this.b.equals(dp8Var.b);
    }

    public final int hashCode() {
        int i = qv2.k;
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverscrollConfiguration(glowColor=");
        qq6.n(this.a, ", drawPadding=", sb);
        sb.append(this.b);
        sb.append(')');
        return sb.toString();
    }
}
