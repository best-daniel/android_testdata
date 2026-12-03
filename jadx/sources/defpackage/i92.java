package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class i92 {
    public final long a;
    public final j92 b;
    public final String c;
    public final String d;
    public final yo2 e;

    public i92(long j, j92 j92Var, String str, String str2, yo2 yo2Var) {
        this.a = j;
        this.b = j92Var;
        this.c = str;
        this.d = str2;
        this.e = yo2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i92)) {
            return false;
        }
        i92 i92Var = (i92) obj;
        return this.a == i92Var.a && this.b == i92Var.b && rg6.d(this.c, i92Var.c) && rg6.d(this.d, i92Var.d) && this.e.equals(i92Var.e);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return this.e.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChatMirrorMessageRow(localOrder=");
        sb.append(this.a);
        sb.append(", origin=");
        sb.append(this.b);
        qq6.o(sb, ", sendState=", this.c, ", sendError=", this.d);
        sb.append(", message=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
