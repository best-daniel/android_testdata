package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f15 implements mzc {
    public final int a;

    public f15(int i) {
        this.a = i;
    }

    @Override // defpackage.mzc
    public final int a(p24 p24Var) {
        return this.a;
    }

    @Override // defpackage.mzc
    public final int b(p24 p24Var, vv6 vv6Var) {
        return 0;
    }

    @Override // defpackage.mzc
    public final int c(p24 p24Var) {
        return 0;
    }

    @Override // defpackage.mzc
    public final int d(p24 p24Var, vv6 vv6Var) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f15) && this.a == ((f15) obj).a;
    }

    public final int hashCode() {
        return this.a * 961;
    }

    public final String toString() {
        return ch0.h(this.a, ", right=0, bottom=0)", new StringBuilder("Insets(left=0, top="));
    }
}
