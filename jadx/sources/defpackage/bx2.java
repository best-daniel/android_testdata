package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bx2 implements hj4 {
    public final su a;
    public final int b;

    public bx2(String str, int i) {
        this(new su(str), i);
    }

    @Override // defpackage.hj4
    public final void a(nk0 nk0Var) {
        int i = nk0Var.d;
        su suVar = this.a;
        if (i != -1) {
            nk0Var.j(i, nk0Var.e, suVar.b);
        } else {
            nk0Var.j(nk0Var.b, nk0Var.c, suVar.b);
        }
        int i2 = nk0Var.b;
        int i3 = nk0Var.c;
        int i4 = i2 == i3 ? i3 : -1;
        int i5 = this.b;
        int iD = pj1.d(i5 > 0 ? (i4 + i5) - 1 : (i4 + i5) - suVar.b.length(), 0, ((w0) nk0Var.f).u());
        nk0Var.m(iD, iD);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bx2)) {
            return false;
        }
        bx2 bx2Var = (bx2) obj;
        return rg6.d(this.a.b, bx2Var.a.b) && this.b == bx2Var.b;
    }

    public final int hashCode() {
        return (this.a.b.hashCode() * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommitTextCommand(text='");
        sb.append(this.a.b);
        sb.append("', newCursorPosition=");
        return oe9.n(sb, this.b, ')');
    }

    public bx2(su suVar, int i) {
        this.a = suVar;
        this.b = i;
    }
}
