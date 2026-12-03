package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fic implements mzc {
    public final mzc a;
    public final mzc b;

    public fic(mzc mzcVar, mzc mzcVar2) {
        this.a = mzcVar;
        this.b = mzcVar2;
    }

    @Override // defpackage.mzc
    public final int a(p24 p24Var) {
        return Math.max(this.a.a(p24Var), this.b.a(p24Var));
    }

    @Override // defpackage.mzc
    public final int b(p24 p24Var, vv6 vv6Var) {
        return Math.max(this.a.b(p24Var, vv6Var), this.b.b(p24Var, vv6Var));
    }

    @Override // defpackage.mzc
    public final int c(p24 p24Var) {
        return Math.max(this.a.c(p24Var), this.b.c(p24Var));
    }

    @Override // defpackage.mzc
    public final int d(p24 p24Var, vv6 vv6Var) {
        return Math.max(this.a.d(p24Var, vv6Var), this.b.d(p24Var, vv6Var));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fic)) {
            return false;
        }
        fic ficVar = (fic) obj;
        return rg6.d(ficVar.a, this.a) && rg6.d(ficVar.b, this.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public final String toString() {
        return "(" + this.a + " ∪ " + this.b + ')';
    }
}
