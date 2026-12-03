package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fka {
    public final long a;
    public final String b;
    public final Long c;
    public final String d;

    public fka(long j, String str, Long l, String str2) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = l;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fka)) {
            return false;
        }
        fka fkaVar = (fka) obj;
        return this.a == fkaVar.a && rg6.d(this.b, fkaVar.b) && rg6.d(this.c, fkaVar.c) && rg6.d(this.d, fkaVar.d);
    }

    public final int hashCode() {
        int iH = ksb.h(Long.hashCode(this.a) * 31, 31, this.b);
        Long l = this.c;
        int iHashCode = (iH + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.d;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SdpRtp(payload=");
        sb.append(this.a);
        sb.append(", codec=");
        sb.append(this.b);
        sb.append(", rate=");
        sb.append(this.c);
        sb.append(", encoding=");
        return px3.l(sb, this.d, ')');
    }
}
