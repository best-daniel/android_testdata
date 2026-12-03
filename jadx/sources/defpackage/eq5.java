package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class eq5 {
    public final boolean a;
    public final long b;
    public final Integer c;

    public eq5(boolean z, long j, Integer num) {
        this.a = z;
        this.b = j;
        this.c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eq5)) {
            return false;
        }
        eq5 eq5Var = (eq5) obj;
        return this.a == eq5Var.a && this.b == eq5Var.b && rg6.d(this.c, eq5Var.c);
    }

    public final int hashCode() {
        int iE = hh3.e(Boolean.hashCode(this.a) * 31, this.b, 31);
        Integer num = this.c;
        return iE + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "HtmlArtifactBackendRules(enabled=" + this.a + ", timeoutMs=" + this.b + ", requestLimit=" + this.c + ")";
    }
}
