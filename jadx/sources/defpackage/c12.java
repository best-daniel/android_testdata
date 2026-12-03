package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c12 {
    public final List a;
    public final Integer b;
    public final int c;
    public final int d;
    public final boolean e;
    public final int f;
    public final Double g;

    public c12(List list, Integer num, int i, int i2, boolean z, int i3, Double d) {
        this.a = list;
        this.b = num;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = i3;
        this.g = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c12)) {
            return false;
        }
        c12 c12Var = (c12) obj;
        return this.a.equals(c12Var.a) && rg6.d(this.b, c12Var.b) && this.c == c12Var.c && this.d == c12Var.d && this.e == c12Var.e && this.f == c12Var.f && rg6.d(this.g, c12Var.g);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iC = px3.c(this.f, ksb.i(px3.c(this.d, px3.c(this.c, (iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31), 31), 31, this.e), 31);
        Double d = this.g;
        return iC + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChatFeedWindow(entries=");
        sb.append(this.a);
        sb.append(", maxSeq=");
        sb.append(this.b);
        sb.append(", readSeq=");
        px3.t(sb, this.c, ", unreadCount=", this.d, ", hasOlder=");
        sb.append(this.e);
        sb.append(", peerReadSeq=");
        sb.append(this.f);
        sb.append(", peerReadAt=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }
}
