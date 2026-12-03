package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ff9 implements hf9 {
    public final ae1 a;

    public ff9(ae1 ae1Var) {
        this.a = ae1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ff9) && rg6.d(this.a, ((ff9) obj).a);
    }

    public final int hashCode() {
        ae1 ae1Var = this.a;
        if (ae1Var == null) {
            return 0;
        }
        return Integer.hashCode(ae1Var.a);
    }

    public final String toString() {
        return "Error(lastCameraError=" + this.a + ')';
    }
}
