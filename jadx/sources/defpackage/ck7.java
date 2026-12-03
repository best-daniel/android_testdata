package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ck7 implements fk7 {
    public final mh6 a;
    public final ht9 b;
    public final double c;

    public ck7(mh6 mh6Var, ht9 ht9Var, double d) {
        this.a = mh6Var;
        this.b = ht9Var;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ck7)) {
            return false;
        }
        ck7 ck7Var = (ck7) obj;
        return this.a.equals(ck7Var.a) && rg6.d(this.b, ck7Var.b) && Double.compare(this.c, ck7Var.c) == 0;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        ht9 ht9Var = this.b;
        return Double.hashCode(this.c) + ((iHashCode + (ht9Var == null ? 0 : ht9Var.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Issued(session=");
        sb.append(this.a);
        sb.append(", requestKey=");
        sb.append(this.b);
        sb.append(", sentAt=");
        return qq6.i(sb, this.c, ")");
    }
}
