package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c81 implements e81 {
    public final rc2 a;

    public c81(rc2 rc2Var) {
        this.a = rc2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c81) && this.a == ((c81) obj).a;
    }

    public final int hashCode() {
        rc2 rc2Var = this.a;
        if (rc2Var == null) {
            return 0;
        }
        return rc2Var.hashCode();
    }

    public final String toString() {
        return "Unanswered(outcome=" + this.a + ")";
    }
}
