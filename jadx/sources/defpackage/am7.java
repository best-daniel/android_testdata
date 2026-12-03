package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class am7 implements p59 {
    public final bm7 a;
    public int b;
    public Class c;

    public am7(bm7 bm7Var) {
        this.a = bm7Var;
    }

    @Override // defpackage.p59
    public final void a() {
        this.a.P(this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof am7) {
            am7 am7Var = (am7) obj;
            if (this.b == am7Var.b && this.c == am7Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.b * 31;
        Class cls = this.c;
        return i + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "Key{size=" + this.b + "array=" + this.c + '}';
    }
}
