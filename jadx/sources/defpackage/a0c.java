package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a0c {
    public final String a;
    public final String b;
    public final boolean c;
    public final long d;
    public final tzb e;
    public final boolean f;
    public final long g;

    public a0c(String str, String str2, boolean z, long j, tzb tzbVar, boolean z2, long j2) {
        str2.getClass();
        tzbVar.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = j;
        this.e = tzbVar;
        this.f = z2;
        this.g = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0c)) {
            return false;
        }
        a0c a0cVar = (a0c) obj;
        return rg6.d(this.a, a0cVar.a) && rg6.d(this.b, a0cVar.b) && this.c == a0cVar.c && this.d == a0cVar.d && rg6.d(this.e, a0cVar.e) && this.f == a0cVar.f && this.g == a0cVar.g;
    }

    public final int hashCode() {
        String str = this.a;
        return Long.hashCode(this.g) + ksb.i((this.e.hashCode() + hh3.e(ksb.i(ksb.h((str == null ? 0 : str.hashCode()) * 31, 31, this.b), 31, this.c), this.d, 31)) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sbO = ch0.o("TaskProgressMessage(account=", this.a, ", displayId=", this.b, ", ended=");
        sbO.append(this.c);
        sbO.append(", stamp=");
        sbO.append(this.d);
        sbO.append(", content=");
        sbO.append(this.e);
        sbO.append(", alert=");
        sbO.append(this.f);
        sbO.append(", dismissAfterMs=");
        sbO.append(this.g);
        sbO.append(")");
        return sbO.toString();
    }
}
