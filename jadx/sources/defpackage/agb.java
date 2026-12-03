package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class agb {
    public final gv9 a;
    public final gv9 b;
    public final gv9 c;
    public final gv9 d;
    public final gv9 e;

    public agb(gv9 gv9Var, gv9 gv9Var2, gv9 gv9Var3, gv9 gv9Var4, gv9 gv9Var5) {
        this.a = gv9Var;
        this.b = gv9Var2;
        this.c = gv9Var3;
        this.d = gv9Var4;
        this.e = gv9Var5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof agb)) {
            return false;
        }
        agb agbVar = (agb) obj;
        return rg6.d(this.a, agbVar.a) && rg6.d(this.b, agbVar.b) && rg6.d(this.c, agbVar.c) && rg6.d(this.d, agbVar.d) && rg6.d(this.e, agbVar.e);
    }

    public final int hashCode() {
        gv9 gv9Var = this.a;
        int iB = (gv9Var == null ? 0 : gv9.b(gv9Var.a)) * 31;
        gv9 gv9Var2 = this.b;
        int iB2 = (iB + (gv9Var2 == null ? 0 : gv9.b(gv9Var2.a))) * 31;
        gv9 gv9Var3 = this.c;
        int iB3 = (iB2 + (gv9Var3 == null ? 0 : gv9.b(gv9Var3.a))) * 31;
        gv9 gv9Var4 = this.d;
        int iB4 = (iB3 + (gv9Var4 == null ? 0 : gv9.b(gv9Var4.a))) * 31;
        gv9 gv9Var5 = this.e;
        return iB4 + (gv9Var5 != null ? gv9.b(gv9Var5.a) : 0);
    }

    public final String toString() {
        return "SocialSnapshot(friends=" + this.a + ", blocked=" + this.b + ", invite=" + this.c + ", activity=" + this.d + ", requests=" + this.e + ")";
    }
}
