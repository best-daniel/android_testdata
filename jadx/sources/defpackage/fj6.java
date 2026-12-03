package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fj6 {
    public final f25 a;
    public final f25 b;
    public final float c;
    public final i25 d;

    public fj6(f25 f25Var, f25 f25Var2, float f, i25 i25Var) {
        this.a = f25Var;
        this.b = f25Var2;
        this.c = f;
        this.d = i25Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fj6)) {
            return false;
        }
        fj6 fj6Var = (fj6) obj;
        return this.a.equals(fj6Var.a) && this.b.equals(fj6Var.b) && Float.compare(this.c, fj6Var.c) == 0 && this.d.equals(fj6Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ksb.f((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, this.c, 31);
    }

    public final String toString() {
        return "Eye(center=" + this.a + ", size=" + this.b + ", tilt=" + this.c + ", highlight=" + this.d + ")";
    }
}
