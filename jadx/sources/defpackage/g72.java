package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g72 {
    public final int a;
    public final Integer b;
    public final Boolean c;
    public final String d;

    public g72(int i, Integer num, Boolean bool, String str) {
        str.getClass();
        this.a = i;
        this.b = num;
        this.c = bool;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g72)) {
            return false;
        }
        g72 g72Var = (g72) obj;
        return this.a == g72Var.a && rg6.d(this.b, g72Var.b) && rg6.d(this.c, g72Var.c) && rg6.d(this.d, g72Var.d);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.c;
        return this.d.hashCode() + ((iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ChatMarkdownListItem(depth=" + this.a + ", number=" + this.b + ", checked=" + this.c + ", text=" + this.d + ")";
    }
}
