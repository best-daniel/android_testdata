package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ez2 {
    public final ty2 a;
    public final az2 b;
    public final az2 c;
    public final az2 d;
    public final boolean e;
    public final az2 f;
    public final ArrayList g;

    public ez2(ty2 ty2Var, az2 az2Var, az2 az2Var2, az2 az2Var3, boolean z, az2 az2Var4, ArrayList arrayList) {
        this.a = ty2Var;
        this.b = az2Var;
        this.c = az2Var2;
        this.d = az2Var3;
        this.e = z;
        this.f = az2Var4;
        this.g = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ez2)) {
            return false;
        }
        ez2 ez2Var = (ez2) obj;
        return this.a.equals(ez2Var.a) && rg6.d(this.b, ez2Var.b) && rg6.d(this.c, ez2Var.c) && rg6.d(this.d, ez2Var.d) && this.e == ez2Var.e && rg6.d(this.f, ez2Var.f) && this.g.equals(ez2Var.g);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        az2 az2Var = this.b;
        int iHashCode2 = (iHashCode + (az2Var == null ? 0 : az2Var.hashCode())) * 31;
        az2 az2Var2 = this.c;
        int iHashCode3 = (iHashCode2 + (az2Var2 == null ? 0 : az2Var2.hashCode())) * 31;
        az2 az2Var3 = this.d;
        int i = ksb.i((iHashCode3 + (az2Var3 == null ? 0 : az2Var3.hashCode())) * 31, 31, this.e);
        az2 az2Var4 = this.f;
        return this.g.hashCode() + ((i + (az2Var4 != null ? az2Var4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "CompiledMenuRow(label=" + this.a + ", iconAsset=" + this.b + ", iconSystem=" + this.c + ", checked=" + this.d + ", destructive=" + this.e + ", visible=" + this.f + ", onTap=" + this.g + ")";
    }
}
