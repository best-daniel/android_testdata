package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class haa {
    public final float a;
    public final long b;
    public final f05 c;

    public haa(float f, long j, f05 f05Var) {
        this.a = f;
        this.b = j;
        this.c = f05Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof haa)) {
            return false;
        }
        haa haaVar = (haa) obj;
        return Float.compare(this.a, haaVar.a) == 0 && icc.a(this.b, haaVar.b) && this.c.equals(haaVar.c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.a) * 31;
        int i = icc.c;
        return this.c.hashCode() + hh3.e(iHashCode, this.b, 31);
    }

    public final String toString() {
        return "Scale(scale=" + this.a + ", transformOrigin=" + ((Object) icc.b(this.b)) + ", animationSpec=" + this.c + ')';
    }
}
