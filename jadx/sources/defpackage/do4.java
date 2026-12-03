package defpackage;

import okhttp3.HttpUrl;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class do4 {
    public final HttpUrl a;
    public final HttpUrl b;
    public final HttpUrl c;
    public final String d;
    public final double e;

    public do4(HttpUrl httpUrl, HttpUrl httpUrl2, HttpUrl httpUrl3, String str, double d) {
        this.a = httpUrl;
        this.b = httpUrl2;
        this.c = httpUrl3;
        this.d = str;
        this.e = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof do4)) {
            return false;
        }
        do4 do4Var = (do4) obj;
        return this.a.equals(do4Var.a) && this.b.equals(do4Var.b) && rg6.d(this.c, do4Var.c) && rg6.d(this.d, do4Var.d) && Double.compare(this.e, do4Var.e) == 0;
    }

    public final int hashCode() {
        int iH = ksb.h(this.a.i.hashCode() * 31, 31, this.b.i);
        HttpUrl httpUrl = this.c;
        int iHashCode = (iH + (httpUrl == null ? 0 : httpUrl.i.hashCode())) * 31;
        String str = this.d;
        return Double.hashCode(this.e) + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Endpoints(prodApiBaseUrl=");
        sb.append(this.a);
        sb.append(", devApiBaseUrl=");
        sb.append(this.b);
        sb.append(", alphaApiBaseUrl=");
        sb.append(this.c);
        sb.append(", prodReleasedAndroidBuild=");
        sb.append(this.d);
        sb.append(", ttlSec=");
        return qq6.i(sb, this.e, ")");
    }
}
