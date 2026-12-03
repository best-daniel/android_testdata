package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hp4 {
    public final e26 a;
    public final boolean b;
    public final jp3 c;
    public final String d;

    public hp4(e26 e26Var, boolean z, jp3 jp3Var, String str) {
        this.a = e26Var;
        this.b = z;
        this.c = jp3Var;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hp4)) {
            return false;
        }
        hp4 hp4Var = (hp4) obj;
        return rg6.d(this.a, hp4Var.a) && this.b == hp4Var.b && this.c == hp4Var.c && rg6.d(this.d, hp4Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ksb.i(this.a.hashCode() * 31, 31, this.b)) * 31;
        String str = this.d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ExecuteResult(image=" + this.a + ", isSampled=" + this.b + ", dataSource=" + this.c + ", diskCacheKey=" + this.d + ")";
    }
}
