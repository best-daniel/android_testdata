package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e61 {
    public final ud8 a;

    public e61(ud8 ud8Var) {
        this.a = ud8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e61) {
            return rg6.d(this.a, ((e61) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        ud8 ud8Var = this.a;
        if (ud8Var != null) {
            return ud8Var.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "WriteResult(response=" + this.a + ')';
    }
}
