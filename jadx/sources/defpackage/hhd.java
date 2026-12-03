package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hhd {
    public final String a;
    public final int b;
    public final Exception c;

    public hhd(int i, Exception exc, String str) {
        this.a = str;
        this.b = i;
        this.c = exc;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hhd)) {
            return false;
        }
        hhd hhdVar = (hhd) obj;
        if (!this.a.equals(hhdVar.a) || this.b != hhdVar.b) {
            return false;
        }
        Exception exc = hhdVar.c;
        Exception exc2 = this.c;
        if (exc2 == null) {
            return exc == null;
        }
        return exc2.equals(exc);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        Exception exc = this.c;
        return ((this.b ^ (iHashCode * 1000003)) * 1000003) ^ (exc == null ? 0 : exc.hashCode());
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.c);
        int i = this.b;
        int length = String.valueOf(i).length();
        int length2 = strValueOf.length();
        String str = this.a;
        StringBuilder sb = new StringBuilder(str.length() + 35 + length + 12 + length2 + 1);
        sb.append("ReviewSearchResult{placeId=");
        sb.append(str);
        sb.append(", count=");
        sb.append(i);
        return hh3.j(sb, ", exception=", strValueOf, '}');
    }
}
