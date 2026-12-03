package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kva
public final class b19 {
    public static final a19 Companion = new a19();
    public final String a;
    public final int b;

    public /* synthetic */ b19(int i, int i2, String str) {
        if (3 != (i & 3)) {
            zpf.b(i, 3, z09.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b19)) {
            return false;
        }
        b19 b19Var = (b19) obj;
        return rg6.d(this.a, b19Var.a) && this.b == b19Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return oe9.k(this.b, "PlanValues(plan=", this.a, ", planRank=", ")");
    }

    public b19(String str, int i) {
        str.getClass();
        this.a = str;
        this.b = i;
    }
}
