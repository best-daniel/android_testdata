package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
final class f18 extends w08 {
    public final l5c b;
    public final String c;
    public final int d;
    public final i6c e;
    public final jhb f;
    public final String g;
    public final int h;
    public final fs0 i;

    public f18(l5c l5cVar, String str, int i, i6c i6cVar, jhb jhbVar, String str2, int i2, fs0 fs0Var) {
        l5cVar.getClass();
        str2.getClass();
        this.b = l5cVar;
        this.c = str;
        this.d = i;
        this.e = i6cVar;
        this.f = jhbVar;
        this.g = str2;
        this.h = i2;
        this.i = fs0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f18)) {
            return false;
        }
        f18 f18Var = (f18) obj;
        return rg6.d(this.b, f18Var.b) && this.c.equals(f18Var.c) && this.d == f18Var.d && this.e.equals(f18Var.e) && this.f.equals(f18Var.f) && rg6.d(this.g, f18Var.g) && this.h == f18Var.h && this.i.equals(f18Var.i);
    }

    @Override // defpackage.w08
    public final t08 f() {
        h18 h18Var = new h18();
        h18Var.C1 = this;
        h18Var.D1 = -1;
        h18Var.G1 = 0L;
        return h18Var;
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        h18 h18Var = (h18) t08Var;
        h18Var.getClass();
        if (equals(h18Var.C1)) {
            return;
        }
        h18Var.C1 = this;
        h18Var.D1 = -1;
        v3f.e(h18Var);
    }

    public final int hashCode() {
        return this.i.hashCode() + px3.c(this.h, ksb.h((this.f.hashCode() + oe9.f(this.e, px3.c(this.d, ksb.h(this.b.hashCode() * 31, 31, this.c), 31), 31)) * 31, 31, this.g), 31);
    }

    public final String toString() {
        return "MoreLabelElement(measurer=" + this.b + ", content=" + this.c + ", lineLimit=" + this.d + ", textStyle=" + this.e + ", labelSpan=" + this.f + ", label=" + this.g + ", slack=" + this.h + ", alignment=" + this.i + ")";
    }
}
