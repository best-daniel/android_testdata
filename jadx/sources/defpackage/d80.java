package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d80 {
    public final Object a;
    public final s70 b;
    public final im9 c;

    public d80(Object obj, s70 s70Var, im9 im9Var) {
        this.a = obj;
        this.b = s70Var;
        this.c = im9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d80)) {
            return false;
        }
        d80 d80Var = (d80) obj;
        s70 s70Var = d80Var.b;
        s70 s70Var2 = this.b;
        return rg6.d(s70Var2, s70Var) && s70Var2.a(this.a, d80Var.a) && this.c == d80Var.c;
    }

    public final int hashCode() {
        s70 s70Var = this.b;
        return this.c.hashCode() + ((s70Var.b(this.a) + (s70Var.hashCode() * 31)) * 31);
    }
}
