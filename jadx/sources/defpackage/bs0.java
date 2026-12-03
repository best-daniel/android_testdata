package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bs0 {
    public final boolean a;
    public final String b;
    public final int c;
    public final boolean d;
    public final String e;
    public final Integer f;
    public final String g;

    public bs0(boolean z, String str, int i, boolean z2, String str2, Integer num, String str3) {
        this.a = z;
        this.b = str;
        this.c = i;
        this.d = z2;
        this.e = str2;
        this.f = num;
        this.g = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bs0)) {
            return false;
        }
        bs0 bs0Var = (bs0) obj;
        return this.a == bs0Var.a && rg6.d(this.b, bs0Var.b) && this.c == bs0Var.c && this.d == bs0Var.d && rg6.d(this.e, bs0Var.e) && rg6.d(this.f, bs0Var.f) && rg6.d(this.g, bs0Var.g);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        String str = this.b;
        int i = ksb.i(px3.c(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.d);
        String str2 = this.e;
        int iHashCode2 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.g;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BgmWidgetState(playing=");
        sb.append(this.a);
        sb.append(", track=");
        sb.append(this.b);
        sb.append(", volume=");
        sb.append(this.c);
        sb.append(", muted=");
        sb.append(this.d);
        sb.append(", requestedTrack=");
        sb.append(this.e);
        sb.append(", requestedBytes=");
        sb.append(this.f);
        sb.append(", requestedSha256=");
        return ch0.l(sb, this.g, ")");
    }
}
