package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class f50 extends w08 {
    public final float b;

    public f50(float f) {
        this.b = f;
        if (f > 0.0f) {
            return;
        }
        m86.a("aspectRatio " + f + " must be > 0");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        f50 f50Var = obj instanceof f50 ? (f50) obj : null;
        if (f50Var == null || this.b != f50Var.b) {
            return false;
        }
        ((f50) obj).getClass();
        return true;
    }

    @Override // defpackage.w08
    public final t08 f() {
        i50 i50Var = new i50();
        i50Var.C1 = this.b;
        return i50Var;
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        ((i50) t08Var).C1 = this.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (Float.hashCode(this.b) * 31);
    }
}
