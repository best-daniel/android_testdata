package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hj1 {
    public final List a;
    public final int b;
    public final s63 c;

    public hj1(List list, int i, s63 s63Var) {
        s63Var.getClass();
        this.a = list;
        this.b = i;
        this.c = s63Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hj1)) {
            return false;
        }
        hj1 hj1Var = (hj1) obj;
        return this.a.equals(hj1Var.a) && this.b == hj1Var.b && rg6.d(this.c, hj1Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + px3.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "MainCaptureParams(configs=" + this.a + ", requestTemplate=" + ((Object) qt9.b(this.b)) + ", sessionConfigOptions=" + this.c + ')';
    }
}
