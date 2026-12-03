package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class es6 {
    public final String a;
    public final ds6 b;
    public final cs6 c;

    public es6(String str, ds6 ds6Var, cs6 cs6Var) {
        str.getClass();
        this.a = str;
        this.b = ds6Var;
        this.c = cs6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof es6)) {
            return false;
        }
        es6 es6Var = (es6) obj;
        return rg6.d(this.a, es6Var.a) && this.b == es6Var.b && this.c.equals(es6Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Button(label=" + this.a + ", kind=" + this.b + ", action=" + this.c + ")";
    }
}
