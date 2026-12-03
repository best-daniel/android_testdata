package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bx6 extends w08 {
    public final float b;
    public final boolean c;

    public bx6(float f, boolean z) {
        this.b = f;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        bx6 bx6Var = obj instanceof bx6 ? (bx6) obj : null;
        return bx6Var != null && this.b == bx6Var.b && this.c == bx6Var.c;
    }

    @Override // defpackage.w08
    public final t08 f() {
        cx6 cx6Var = new cx6();
        cx6Var.C1 = this.b;
        cx6Var.D1 = this.c;
        return cx6Var;
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        cx6 cx6Var = (cx6) t08Var;
        cx6Var.C1 = this.b;
        cx6Var.D1 = this.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (Float.hashCode(this.b) * 31);
    }
}
