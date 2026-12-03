package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cz5 implements jz5 {
    public final uu5 a;

    public cz5(uu5 uu5Var) {
        uu5Var.getClass();
        this.a = uu5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cz5) && rg6.d(this.a, ((cz5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Read(result=" + this.a + ")";
    }
}
