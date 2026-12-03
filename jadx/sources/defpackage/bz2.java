package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bz2 {
    public final String a;
    public final az2 b;
    public final az2 c;
    public final az2 d;
    public final boolean e;
    public final String f;

    public bz2(String str, az2 az2Var, az2 az2Var2, az2 az2Var3, boolean z, String str2) {
        this.a = str;
        this.b = az2Var;
        this.c = az2Var2;
        this.d = az2Var3;
        this.e = z;
        this.f = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bz2)) {
            return false;
        }
        bz2 bz2Var = (bz2) obj;
        return this.a.equals(bz2Var.a) && rg6.d(this.b, bz2Var.b) && rg6.d(this.c, bz2Var.c) && rg6.d(this.d, bz2Var.d) && this.e == bz2Var.e && rg6.d(this.f, bz2Var.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        az2 az2Var = this.b;
        int iHashCode2 = (iHashCode + (az2Var == null ? 0 : az2Var.hashCode())) * 31;
        az2 az2Var2 = this.c;
        int iHashCode3 = (iHashCode2 + (az2Var2 == null ? 0 : az2Var2.hashCode())) * 31;
        az2 az2Var3 = this.d;
        int i = ksb.i((iHashCode3 + (az2Var3 == null ? 0 : az2Var3.hashCode())) * 31, 31, this.e);
        String str = this.f;
        return i + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "CompiledFormat(kind=" + this.a + ", anchor=" + this.b + ", prefix=" + this.c + ", suffix=" + this.d + ", bareSeconds=" + this.e + ", style=" + this.f + ")";
    }
}
