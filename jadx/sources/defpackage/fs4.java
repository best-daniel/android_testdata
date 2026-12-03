package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fs4 implements mzc {
    public final mzc a;
    public final mzc b;

    public fs4(mzc mzcVar, mzc mzcVar2) {
        this.a = mzcVar;
        this.b = mzcVar2;
    }

    @Override // defpackage.mzc
    public final int a(p24 p24Var) {
        int iA = this.a.a(p24Var) - this.b.a(p24Var);
        if (iA < 0) {
            return 0;
        }
        return iA;
    }

    @Override // defpackage.mzc
    public final int b(p24 p24Var, vv6 vv6Var) {
        int iB = this.a.b(p24Var, vv6Var) - this.b.b(p24Var, vv6Var);
        if (iB < 0) {
            return 0;
        }
        return iB;
    }

    @Override // defpackage.mzc
    public final int c(p24 p24Var) {
        int iC = this.a.c(p24Var) - this.b.c(p24Var);
        if (iC < 0) {
            return 0;
        }
        return iC;
    }

    @Override // defpackage.mzc
    public final int d(p24 p24Var, vv6 vv6Var) {
        int iD = this.a.d(p24Var, vv6Var) - this.b.d(p24Var, vv6Var);
        if (iD < 0) {
            return 0;
        }
        return iD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fs4)) {
            return false;
        }
        fs4 fs4Var = (fs4) obj;
        return rg6.d(fs4Var.a, this.a) && rg6.d(fs4Var.b, this.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.a + " - " + this.b + ')';
    }
}
