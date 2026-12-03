package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gb8 extends qlf {
    public final xa8 b;

    public gb8(xa8 xa8Var) {
        xa8Var.getClass();
        this.b = xa8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && gb8.class == obj.getClass() && rg6.d(this.b, ((gb8) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode() - 31;
    }

    public final String toString() {
        return "InProgress(latestEvent=" + this.b + ", direction=-1)";
    }
}
