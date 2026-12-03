package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bu1 {
    public final uc2 a;
    public final td2 b;

    public bu1(uc2 uc2Var, td2 td2Var) {
        uc2Var.getClass();
        this.a = uc2Var;
        this.b = td2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bu1)) {
            return false;
        }
        bu1 bu1Var = (bu1) obj;
        return rg6.d(this.a, bu1Var.a) && this.b.equals(bu1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ChatArchivePhoto(photo=" + this.a + ", origin=" + this.b + ")";
    }
}
