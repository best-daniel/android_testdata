package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fx5 {
    public final dx5 a;
    public final dx5 b;
    public final jp6 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final int h;
    public final boolean i;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ fx5(dx5 dx5Var, dx5 dx5Var2, jp6 jp6Var, boolean z, boolean z2, int i) {
        int i2 = 15;
        int i3 = 0;
        this((i & 1) != 0 ? new dx5(i3, i3, i2) : dx5Var, (i & 2) != 0 ? new dx5(i3, i3, i2) : dx5Var2, (i & 4) != 0 ? null : jp6Var, (i & 8) != 0 ? false : z, (i & 16) == 0, (i & 32) == 0, false, 8388608, (i & 256) != 0 ? false : z2);
    }

    public final boolean a() {
        ex5 ex5Var = this.a.a;
        ex5 ex5Var2 = ex5.KEPT;
        return ex5Var == ex5Var2 || this.b.a == ex5Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fx5)) {
            return false;
        }
        fx5 fx5Var = (fx5) obj;
        return rg6.d(this.a, fx5Var.a) && rg6.d(this.b, fx5Var.b) && rg6.d(this.c, fx5Var.c) && this.d == fx5Var.d && this.e == fx5Var.e && this.f == fx5Var.f && this.g == fx5Var.g && this.h == fx5Var.h && this.i == fx5Var.i;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        jp6 jp6Var = this.c;
        return Boolean.hashCode(this.i) + px3.c(this.h, ksb.i(ksb.i(ksb.i(ksb.i((iHashCode + (jp6Var == null ? 0 : jp6Var.hashCode())) * 31, 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HtmlArtifactRunSettings(local=");
        sb.append(this.a);
        sb.append(", session=");
        sb.append(this.b);
        sb.append(", initialData=");
        sb.append(this.c);
        sb.append(", links=");
        sb.append(this.d);
        sb.append(", files=");
        oe9.s(sb, this.e, ", exports=", this.f, ", backend=");
        sb.append(this.g);
        sb.append(", requestLimit=");
        sb.append(this.h);
        sb.append(", geolocation=");
        return hh3.m(sb, this.i, ")");
    }

    public fx5(dx5 dx5Var, dx5 dx5Var2, jp6 jp6Var, boolean z, boolean z2, boolean z3, boolean z4, int i, boolean z5) {
        dx5Var.getClass();
        dx5Var2.getClass();
        this.a = dx5Var;
        this.b = dx5Var2;
        this.c = jp6Var;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = z4;
        this.h = i;
        this.i = z5;
    }
}
