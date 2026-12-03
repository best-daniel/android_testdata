package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class h2a {
    public final String a;
    public final String b;
    public final String c;
    public final long d;

    public h2a(String str, String str2, String str3, long j) {
        ih1.x(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h2a) {
            h2a h2aVar = (h2a) obj;
            if (rg6.d(this.a, h2aVar.a) && rg6.d(this.b, h2aVar.b) && rg6.d(this.c, h2aVar.c)) {
                long j = h2aVar.d;
                uue uueVar = ye4.b;
                return this.d == j;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iH = ksb.h(ksb.h(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        uue uueVar = ye4.b;
        return Long.hashCode(this.d) + iH;
    }

    public final String toString() {
        return "RpcInvocationData(requestId=" + this.a + ", callerIdentity=" + ((Object) ("Identity(value=" + this.b + ')')) + ", payload=" + this.c + ", responseTimeout=" + ((Object) ye4.i(this.d)) + ')';
    }
}
