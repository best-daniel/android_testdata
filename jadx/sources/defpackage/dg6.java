package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class dg6 {
    public final float a;
    public final float b;
    public final Object c;

    public dg6(float f, float f2, Object obj) {
        this.a = f;
        this.b = f2;
        this.c = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            dg6 dg6Var = (dg6) obj;
            return this.a == dg6Var.a && this.b == dg6Var.b && rg6.d(this.c, dg6Var.c);
        }
        return false;
    }

    public final int hashCode() {
        int iF = ksb.f(Float.hashCode(this.a) * 31, this.b, 31);
        Object obj = this.c;
        return iF + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        return "Interval(start=" + this.a + ", end=" + this.b + ", data=" + this.c + ')';
    }
}
