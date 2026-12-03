package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b8b {
    public static final b8b c;
    public final k74 a;
    public final k74 b;

    static {
        j74 j74Var = j74.a;
        c = new b8b(j74Var, j74Var);
    }

    public b8b(k74 k74Var, k74 k74Var2) {
        this.a = k74Var;
        this.b = k74Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b8b)) {
            return false;
        }
        b8b b8bVar = (b8b) obj;
        return this.a.equals(b8bVar.a) && this.b.equals(b8bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Size(width=" + this.a + ", height=" + this.b + ")";
    }
}
