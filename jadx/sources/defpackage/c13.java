package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c13 {
    public final ty2 a;

    public c13(ty2 ty2Var) {
        this.a = ty2Var;
    }

    public final String a(nr4 nr4Var) {
        nr4Var.getClass();
        return bv4.d(bv4.b(this.a, nr4Var));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c13) && this.a.equals(((c13) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CompiledTemplate(expression=" + this.a + ")";
    }
}
