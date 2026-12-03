package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ej0 extends fd8 {
    public final ed8 a;
    public final dd8 b;

    public ej0(ed8 ed8Var, dd8 dd8Var) {
        this.a = ed8Var;
        this.b = dd8Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fd8) {
            fd8 fd8Var = (fd8) obj;
            ed8 ed8Var = this.a;
            if (ed8Var != null ? ed8Var.equals(((ej0) fd8Var).a) : ((ej0) fd8Var).a == null) {
                dd8 dd8Var = this.b;
                if (dd8Var != null ? dd8Var.equals(((ej0) fd8Var).b) : ((ej0) fd8Var).b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        ed8 ed8Var = this.a;
        int iHashCode = ((ed8Var == null ? 0 : ed8Var.hashCode()) ^ 1000003) * 1000003;
        dd8 dd8Var = this.b;
        return iHashCode ^ (dd8Var != null ? dd8Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
