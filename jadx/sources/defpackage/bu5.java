package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bu5 implements du5 {
    public final vr5 a;
    public final boolean b;

    public bu5(vr5 vr5Var) {
        this.a = vr5Var;
        this.b = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bu5)) {
            return false;
        }
        bu5 bu5Var = (bu5) obj;
        return this.a == bu5Var.a && this.b == bu5Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Failed(failure=" + this.a + ", stated=" + this.b + ")";
    }

    public bu5(vr5 vr5Var, boolean z) {
        this.a = vr5Var;
        this.b = z;
    }
}
