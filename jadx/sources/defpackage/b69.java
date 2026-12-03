package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b69 {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;

    public b69(boolean z, bpa bpaVar, boolean z2, int i) {
        nf4 nf4Var = bp.a;
        int i2 = !z ? 262152 : 262144;
        i2 = bpaVar == bpa.b ? i2 | 8192 : i2;
        i2 = z2 ? i2 : i2 | 512;
        boolean z3 = bpaVar == bpa.a;
        this.a = i2;
        this.b = z3;
        this.c = true;
        this.d = true;
        this.e = true;
        this.f = 1002;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b69)) {
            return false;
        }
        b69 b69Var = (b69) obj;
        return this.a == b69Var.a && this.b == b69Var.b && this.c == b69Var.c && this.d == b69Var.d && this.e == b69Var.e && this.f == b69Var.f;
    }

    public final int hashCode() {
        return (ksb.i(ksb.i(ksb.i(ksb.i(ksb.i(this.a * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, false) + this.f) * 31;
    }

    public b69(boolean z, int i) {
        this((i & 1) != 0 ? false : z, bpa.a, (i & 8) != 0, 0);
    }
}
