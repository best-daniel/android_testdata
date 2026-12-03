package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kva
public final class bk3 {
    public static final ak3 Companion = new ak3();
    public final yj3 a;

    public /* synthetic */ bk3(int i, yj3 yj3Var) {
        if (1 == (i & 1)) {
            this.a = yj3Var;
        } else {
            zpf.b(i, 1, zj3.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bk3) && rg6.d(this.a, ((bk3) obj).a);
    }

    public final int hashCode() {
        yj3 yj3Var = this.a;
        if (yj3Var == null) {
            return 0;
        }
        return yj3Var.hashCode();
    }

    public final String toString() {
        return "CreditsValues(state=" + this.a + ")";
    }

    public bk3(yj3 yj3Var) {
        this.a = yj3Var;
    }
}
