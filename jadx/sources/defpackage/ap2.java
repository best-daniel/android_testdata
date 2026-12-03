package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ap2 {
    public final vf2 a;
    public final Double b;
    public final Double c;
    public final String d;
    public final String e;

    public ap2(vf2 vf2Var, Double d, Double d2, String str, String str2) {
        this.a = vf2Var;
        this.b = d;
        this.c = d2;
        this.d = str;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ap2)) {
            return false;
        }
        ap2 ap2Var = (ap2) obj;
        return this.a.equals(ap2Var.a) && rg6.d(this.b, ap2Var.b) && rg6.d(this.c, ap2Var.c) && this.d.equals(ap2Var.d) && this.e.equals(ap2Var.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Double d = this.b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.c;
        return this.e.hashCode() + ksb.h((iHashCode2 + (d2 != null ? d2.hashCode() : 0)) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChatSocialUser(profile=");
        sb.append(this.a);
        sb.append(", requestedAt=");
        sb.append(this.b);
        sb.append(", sinceAt=");
        sb.append(this.c);
        sb.append(", relationLabel=");
        sb.append(this.d);
        sb.append(", speechStyle=");
        return ch0.l(sb, this.e, ")");
    }
}
