package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fq1 implements Iterable, yp6 {
    public final char a;
    public final char b;

    static {
        new fq1((char) 1, (char) 0);
    }

    public fq1(char c, char c2) {
        this.a = c;
        this.b = (char) tg5.g(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fq1)) {
            return false;
        }
        char c = this.a;
        char c2 = this.b;
        if (c > c2) {
            fq1 fq1Var = (fq1) obj;
            if (fq1Var.a > fq1Var.b) {
                return true;
            }
        }
        fq1 fq1Var2 = (fq1) obj;
        return c == fq1Var2.a && c2 == fq1Var2.b;
    }

    public final int hashCode() {
        char c = this.a;
        char c2 = this.b;
        if (c > c2) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new eq1(this.a, this.b);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
