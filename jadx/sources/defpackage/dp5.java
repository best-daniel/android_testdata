package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dp5 implements bw6 {
    public final f3c b;
    public final int c;
    public final rcc d;
    public final ma5 e;

    public dp5(f3c f3cVar, int i, rcc rccVar, ma5 ma5Var) {
        this.b = f3cVar;
        this.c = i;
        this.d = rccVar;
        this.e = ma5Var;
    }

    @Override // defpackage.bw6
    public final ks7 d(ls7 ls7Var, fs7 fs7Var, long j) {
        long j2;
        if (fs7Var.u(bd3.g(j)) < bd3.h(j)) {
            j2 = j;
        } else {
            j2 = j;
            j = bd3.a(j2, 0, Integer.MAX_VALUE, 0, 0, 13);
        }
        p09 p09VarZ = fs7Var.z(j);
        int iMin = Math.min(p09VarZ.a, bd3.h(j2));
        return ls7Var.w(iMin, p09VarZ.b, cn4.a, new uh(this, ls7Var, p09VarZ, iMin));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof dp5) {
            dp5 dp5Var = (dp5) obj;
            if (this.b == dp5Var.b && this.c == dp5Var.c && this.d.equals(dp5Var.d) && rg6.d(this.e, dp5Var.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + px3.c(this.c, this.b.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.b + ", cursorOffset=" + this.c + ", transformedText=" + this.d + ", textLayoutResultProvider=" + this.e + ')';
    }
}
